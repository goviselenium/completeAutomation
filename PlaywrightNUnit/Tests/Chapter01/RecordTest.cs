using Microsoft.Playwright;
using PlaywrightNUnit.Fixtures;

namespace PlaywrightNUnit.Tests.Chapter01;

[TestFixture]
public sealed class RecordTest : PlaywrightTestBase
{
    [Test(Description = "[3] Record a test")]
    [Category("PlaywrightWithAzureDevOpsPipeline")]
    [Category("PlaywrightWithGitHubActions")]
    public async Task RecordATest()
    {
        Console.WriteLine("Test execution started...");

        await Page.GotoAsync("https://github.com/");
        await Page.GetByRole(AriaRole.Link, new() { Name = "Sign in" }).ClickAsync();

        await Page.GetByLabel("Username or email address").ClickAsync();
        await Page.GetByLabel("Username or email address").FillAsync("testerstalk");
        await Page.GetByLabel("Password").ClickAsync();
        await Page.GetByLabel("Password").FillAsync("test123");

        await Page.GetByRole(AriaRole.Button, new() { Name = "Sign in", Exact = true }).ClickAsync();

        await Assertions.Expect(Page.GetByRole(AriaRole.Alert))
            .ToContainTextAsync("Incorrect username or password.");
    }

    [Test(Description = "[8] Test 2 will fail")]
    [Category("PlaywrightWithAzureDevOpsPipeline")]
    [Category("PlaywrightWithGitHubActions")]
    public async Task Test2WillFail()
    {
        await Page.GotoAsync("https://www.youtube.com/@testerstalk");
        Assert.Fail("Intentional failure");
    }
}
