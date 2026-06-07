using Microsoft.Playwright;
using PlaywrightNUnit.Fixtures;

namespace PlaywrightNUnit.Tests.Chapter01;

[TestFixture]
public sealed class CodegenTest : PlaywrightTestBase
{
    [Test]
    [Category("PlaywrightWithJenkins")]
    public async Task CodegenTestCase()
    {
        await Page.GotoAsync("https://www.youtube.com/");
        await Page.GetByPlaceholder("Search").First.ClickAsync();
        await Page.GetByPlaceholder("Search").First.FillAsync("playwright by testers talk ");
        await Page.GetByRole(AriaRole.Button, new() { Name = "Search", Exact = true }).ClickAsync();
        await Page.GetByRole(AriaRole.Link, new() { Name = "Playwright by Testers Talk" }).First.ClickAsync();
        await Page.Locator("video").ClickAsync();
        await Assertions.Expect(Page.GetByRole(AriaRole.Link, new() { Name = "Playwright by Testers Talk" }).First).ToBeVisibleAsync();
    }

    [Test]
    [Category("PlaywrightWithJenkins")]
    public async Task Test2WillFail()
    {
        await Page.GotoAsync("https://www.youtube.com/@testerstalk");
        Assert.Fail("Intentional failure");
    }
}
