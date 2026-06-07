using Microsoft.Playwright;
using PlaywrightNUnit.Configuration;
using PlaywrightNUnit.Helpers;

namespace PlaywrightNUnit.Fixtures;

[SetUpFixture]
public sealed class GlobalSetup
{
    [OneTimeSetUp]
    public async Task RunBeforeAllTests()
    {
        EnvironmentConfig.LoadEnvironmentConfig();
        TestReportCollector.Clear();

        var dyn365 = EnvironmentConfig.GetEnvironmentConfig().Dyn365;
        if (string.IsNullOrWhiteSpace(dyn365.OrgUrl))
        {
            Console.WriteLine("DYN365_ORGURL is not set — skipping global login setup.");
            return;
        }

        var authFile = EnvironmentConfig.GetStorageStatePath();
        Directory.CreateDirectory(Path.GetDirectoryName(authFile)!);

        using var playwright = await Playwright.CreateAsync();
        var browser = await playwright.Chromium.LaunchAsync(new() { Headless = true });
        var page = await browser.NewPageAsync();
        await LoginHelper.LoginAsync(page, dyn365.OrgUrl, dyn365.Username, dyn365.Password);
        await page.Context.StorageStateAsync(new() { Path = authFile });
        await browser.CloseAsync();
        Console.WriteLine($"Saved authenticated storage state for {EnvironmentConfig.GetEnvironmentConfig().Env}: {authFile}");
    }

    [OneTimeTearDown]
    public async Task RunAfterAllTests()
    {
        EnvironmentConfig.LoadEnvironmentConfig();
        var env = EnvironmentConfig.GetEnvironmentConfig().Env;
        var ado = EnvironmentConfig.GetEnvironmentConfig().AzureDevOps;

        Console.WriteLine($"Global teardown running for {env.ToUpperInvariant()} environment...");
        TestReportCollector.WriteJsonReport();

        if (ado.UpdateTestPlan && ado.Pipeline)
            await CommonHelper.UpdateTestCaseStatusInTestPlanAsync();
        else
            Console.WriteLine("Azure DevOps test plan update skipped (UPDATE_TEST_PLAN or PIPELINE is not Yes).");
    }
}
