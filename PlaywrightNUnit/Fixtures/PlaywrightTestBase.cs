using Microsoft.Playwright;
using Microsoft.Playwright.NUnit;
using PlaywrightNUnit.Configuration;
using PlaywrightNUnit.Helpers;

namespace PlaywrightNUnit.Fixtures;

[Parallelizable(ParallelScope.Self)]
public abstract class PlaywrightTestBase : PageTest
{
    [SetUp]
    public void LoadEnvironment() => EnvironmentConfig.LoadEnvironmentConfig();

    [TearDown]
    public void RecordTestResult()
    {
        var status = TestContext.CurrentContext.Result.Outcome.Status switch
        {
            TestStatus.Passed => "passed",
            TestStatus.Failed => "failed",
            TestStatus.Skipped => "skipped",
            TestStatus.Inconclusive => "skipped",
            _ => "failed",
        };

        var test = TestContext.CurrentContext.Test;
        var title = test.Properties.Get("Description")?.ToString();
        if (string.IsNullOrWhiteSpace(title))
            title = test.Name;

        TestReportCollector.Record(title, status);
    }

    public override BrowserNewContextOptions ContextOptions()
    {
        var config = EnvironmentConfig.GetEnvironmentConfig();
        var options = new BrowserNewContextOptions
        {
            BaseURL = !string.IsNullOrWhiteSpace(config.Dyn365.OrgUrl) ? config.Dyn365.OrgUrl : config.GoogleUrl,
            ViewportSize = new ViewportSize { Width = 1440, Height = 900 },
        };

        if (!string.IsNullOrWhiteSpace(config.Dyn365.OrgUrl))
        {
            var storageState = EnvironmentConfig.GetStorageStatePath();
            if (File.Exists(storageState))
                options.StorageStatePath = storageState;
        }

        return options;
    }
}
