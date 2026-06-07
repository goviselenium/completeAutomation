using PlaywrightNUnit.Configuration;
using PlaywrightNUnit.Fixtures;

namespace PlaywrightNUnit.Tests;

[TestFixture]
public sealed class CountTestsReport : PlaywrightTestBase
{
    [Test]
    public async Task CountTotalTestsInPlaywrightReport()
    {
        var reportPath = Path.Combine(EnvironmentConfig.ProjectRoot, "playwright-report", "index.html");
        var reportUri = new Uri(reportPath).AbsoluteUri;

        await Page.GotoAsync(reportUri);

        var testStatusCounts = new Dictionary<string, (int Total, int Passed, int Failed, int Flaky, int Skipped)>();

        var chips = await Page.Locator(".chip").AllAsync();
        foreach (var chip in chips)
        {
            var filePath = await chip.Locator(".chip-header span").TextContentAsync();
            if (string.IsNullOrWhiteSpace(filePath))
                continue;

            var totalCount = 0;
            var passedCount = 0;
            var failedCount = 0;
            var flakyCount = 0;
            var skippedCount = 0;

            var testEntries = await chip.Locator(".test-file-test").AllAsync();
            foreach (var testEntry in testEntries)
            {
                totalCount++;
                var testStatusIcon = await testEntry.Locator(".test-file-test-status-icon svg").GetAttributeAsync("class") ?? "";

                if (testStatusIcon.Contains("color-icon-success", StringComparison.Ordinal))
                    passedCount++;
                else if (testStatusIcon.Contains("color-text-danger", StringComparison.Ordinal))
                    failedCount++;
                else if (testStatusIcon.Contains("octicon", StringComparison.Ordinal))
                    skippedCount++;
                else if (testStatusIcon.Contains("color-icon-warning", StringComparison.Ordinal))
                    flakyCount++;
            }

            testStatusCounts[filePath] = (totalCount, passedCount, failedCount, flakyCount, skippedCount);
        }

        Console.WriteLine(System.Text.Json.JsonSerializer.Serialize(testStatusCounts));
    }
}
