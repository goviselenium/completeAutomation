using PlaywrightNUnit.Configuration;
using PlaywrightNUnit.Helpers;

namespace PlaywrightNUnit.Tests;

[TestFixture]
[Category("AdoUpdate")]
public sealed class AdoUpdateTests
{
    [Test]
    public async Task SyncPlaywrightResultsToAzureDevOpsTestPlan()
    {
        EnvironmentConfig.LoadEnvironmentConfig();
        await CommonHelper.UpdateTestCaseStatusInTestPlanAsync();
    }
}
