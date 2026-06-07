using System.Text.Json;
using Microsoft.Playwright;
using PlaywrightNUnit.Configuration;
using PlaywrightNUnit.Models;

namespace PlaywrightNUnit.Helpers;

public static class CommonHelper
{
    public static string StringFormat(string template, params object[] args) =>
        System.Text.RegularExpressions.Regex.Replace(
            template,
            @"\{(\d+)\}",
            match =>
            {
                var index = int.Parse(match.Groups[1].Value);
                return index < args.Length ? args[index]?.ToString() ?? "" : match.Value;
            });

    public static async Task WaitUntilAppIdleAsync(IPage page)
    {
        try
        {
            await page.WaitForFunctionAsync("() => window.UCWorkBlockTracker?.isAppIdle()");
        }
        catch (Exception ex)
        {
            Console.WriteLine($"waitUntilIdle failed, ignoring.., error: {ex.Message}");
        }
    }

    public static async Task NavigateToAppsAsync(IPage page, string appId, string appName)
    {
        Console.WriteLine($"Navigate to {appName} - Start");
        await page.GotoAsync($"/main.aspx?appid={appId}");
        await page.GetByRole(AriaRole.Button, new() { Name = appName }).IsVisibleAsync();
        Console.WriteLine($"Navigated to {appName} - Success");
    }

    public static async Task UpdateTestCaseStatusInTestPlanAsync()
    {
        var azureDevOps = new AzureDevOpsHelper();
        var filePath = Path.Combine(EnvironmentConfig.ProjectRoot, "json-test-report.json");
        var env = EnvironmentConfig.GetEnvironmentConfig().Env;

        if (!EnvironmentConfig.ShouldUpdateAzureDevOps())
        {
            Console.WriteLine("Update test plan or pipeline conditions not met.");
            return;
        }

        await WaitForFileAsync(filePath);

        try
        {
            var json = await File.ReadAllTextAsync(filePath);
            var data = JsonSerializer.Deserialize<TestReport>(json)
                ?? throw new InvalidOperationException("Failed to deserialize test report.");

            foreach (var suite in data.Suites)
            {
                foreach (var spec in suite.Specs)
                {
                    foreach (var test in spec.Tests)
                    {
                        foreach (var result in test.Results)
                        {
                            var matches = System.Text.RegularExpressions.Regex.Match(spec.Title, @"\[(.*?)\]");
                            if (!matches.Success)
                                continue;

                            var numbers = matches.Groups[1].Value
                                .Split(',', StringSplitOptions.RemoveEmptyEntries | StringSplitOptions.TrimEntries)
                                .Select(int.Parse);

                            foreach (var testCaseId in numbers)
                            {
                                Console.WriteLine($"[{env.ToUpperInvariant()}] Test Case & Status : {testCaseId} : {result.Status}");
                                await azureDevOps.UpdateTestCaseStatusAsync(testCaseId.ToString(), result.Status);
                            }
                        }
                    }
                }
            }
        }
        catch (Exception ex)
        {
            Console.Error.WriteLine($"Error while reading JSON report: {ex}");
        }
    }

    public static async Task LoginToApplicationAsync(IPage page)
    {
        await page.GotoAsync("https://bakkappan.github.io/Testers-Talk-Practice-Site");
        await Assertions.Expect(page.Locator("#siteHeader"))
            .ToContainTextAsync("Testers Talk: A Practice Space for Passionate QA Minds");
        await page.GetByPlaceholder("Username").ClickAsync();
        await page.GetByPlaceholder("Username").FillAsync("TestersTalk");
        await page.GetByPlaceholder("Password").ClickAsync();
        await page.GetByPlaceholder("Password").FillAsync("TestersTalk");
        await page.GetByRole(AriaRole.Button, new() { Name = "Login" }).ClickAsync();
        await Assertions.Expect(page.GetByText("Welcome to Testers Talk!")).ToBeVisibleAsync();
        await Assertions.Expect(page.Locator("#welcomeMsg")).ToContainTextAsync("Welcome to Testers Talk!");
    }

    public static async Task DownloadAndValidateFileNameAsync(IPage page, string buttonName, string fileName)
    {
        var download = await page.RunAndWaitForDownloadAsync(async () =>
        {
            await page.GetByRole(AriaRole.Link, new() { Name = buttonName }).ClickAsync();
        });

        Console.WriteLine($"Downloaded filename : {download.SuggestedFilename}");
        Assert.That(download.SuggestedFilename, Is.EqualTo(fileName));

        var downloadsDir = Path.Combine(EnvironmentConfig.ProjectRoot, "downloads");
        Directory.CreateDirectory(downloadsDir);

        if (download.SuggestedFilename.Contains(".xlsx", StringComparison.Ordinal))
            await download.SaveAsAsync(Path.Combine(downloadsDir, "Downloaded_Excel_File.xlsx"));
        else if (download.SuggestedFilename.Contains(".docx", StringComparison.Ordinal))
            await download.SaveAsAsync(Path.Combine(downloadsDir, "Downloaded_Word_File.docx"));
        else if (download.SuggestedFilename.Contains(".xml", StringComparison.Ordinal))
            await download.SaveAsAsync(Path.Combine(downloadsDir, "Downloaded_XML_File.xml"));
        else if (download.SuggestedFilename.Contains(".pdf", StringComparison.Ordinal))
            await download.SaveAsAsync(Path.Combine(downloadsDir, "Downloaded_PDF_File.pdf"));
    }

    private static async Task WaitForFileAsync(string filePath)
    {
        while (!File.Exists(filePath))
        {
            Console.WriteLine("Waiting for the file to be available...");
            await Task.Delay(5000);
        }

        Console.WriteLine($"File {filePath} is now available!");
    }
}
