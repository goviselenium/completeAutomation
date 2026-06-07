using System.Net.Http.Headers;
using System.Text;
using System.Text.Json;
using PlaywrightNUnit.Configuration;

namespace PlaywrightNUnit.Helpers;

public sealed class AzureDevOpsHelper
{
    private readonly HttpClient _httpClient = new();

    public async Task UpdateTestCaseStatusAsync(string testCaseId, string testCaseStatus)
    {
        try
        {
            var ado = EnvironmentConfig.GetEnvironmentConfig().AzureDevOps;
            var testPointId = await GetTestPointAsync(ado.TestPlanId, ado.TestSuiteId, testCaseId);
            var outcome = char.ToUpper(testCaseStatus[0]) + testCaseStatus[1..];
            await UpdateTestPointStatusAsync(ado.TestPlanId, ado.TestSuiteId, testPointId, outcome);
            Console.WriteLine($"Updated Test Case ID {testCaseId} as {outcome} in Azure DevOps test plan");
        }
        catch (Exception ex)
        {
            Console.Error.WriteLine($"Error in updating test case status: {ex}");
        }
    }

    public async Task<string> GetTestPointAsync(string testPlanId, string testSuiteId, string testCaseId)
    {
        var getApiUrl = EnvironmentConfig.GetEnvironmentConfig().AzureDevOps.GetApiUrl;
        var values = new[] { testPlanId, testSuiteId, testCaseId };
        var url = ReplaceIndexedPlaceholders(getApiUrl, values);

        using var request = new HttpRequestMessage(HttpMethod.Get, url);
        request.Headers.Authorization = new AuthenticationHeaderValue("Basic", GetCredentials());

        var response = await _httpClient.SendAsync(request);
        response.EnsureSuccessStatusCode();

        await using var stream = await response.Content.ReadAsStreamAsync();
        using var document = await JsonDocument.ParseAsync(stream);
        return document.RootElement.GetProperty("value")[0].GetProperty("id").GetRawText().Trim('"');
    }

    public async Task UpdateTestPointStatusAsync(
        string testPlanId,
        string testSuiteId,
        string testPointId,
        string testCaseStatus)
    {
        var patchApiUrl = EnvironmentConfig.GetEnvironmentConfig().AzureDevOps.PatchApiUrl;
        var values = new[] { testPlanId, testSuiteId, testPointId };
        var url = ReplaceIndexedPlaceholders(patchApiUrl, values);

        using var request = new HttpRequestMessage(HttpMethod.Patch, url);
        request.Headers.Authorization = new AuthenticationHeaderValue("Basic", GetCredentials());
        request.Content = new StringContent(
            JsonSerializer.Serialize(new { outcome = testCaseStatus }),
            Encoding.UTF8,
            "application/json");

        var response = await _httpClient.SendAsync(request);
        response.EnsureSuccessStatusCode();
    }

    private static string GetCredentials()
    {
        var ado = EnvironmentConfig.GetEnvironmentConfig().AzureDevOps;
        return Convert.ToBase64String(Encoding.UTF8.GetBytes($"{ado.User}:{ado.Pass}"));
    }

    private static string ReplaceIndexedPlaceholders(string template, string[] values) =>
        System.Text.RegularExpressions.Regex.Replace(
            template,
            @"\{(\d+)\}",
            match => values[int.Parse(match.Groups[1].Value)]);
}
