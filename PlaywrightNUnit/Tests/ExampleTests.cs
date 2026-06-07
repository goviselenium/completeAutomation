using Microsoft.Playwright;
using PlaywrightNUnit.Fixtures;

namespace PlaywrightNUnit.Tests;

[TestFixture]
public sealed class ExampleTests : PlaywrightTestBase
{
    [Test]
    public async Task HasTitle()
    {
        await Page.GotoAsync("https://playwright.dev/");
        await Assertions.Expect(Page).ToHaveTitleAsync(new Regex("Playwright"));
    }

    [Test]
    public async Task GetStartedLink()
    {
        await Page.GotoAsync("https://playwright.dev/");
        await Page.GetByRole(AriaRole.Link, new() { Name = "Get started" }).ClickAsync();
        await Assertions.Expect(Page.GetByRole(AriaRole.Heading, new() { Name = "Installation" })).ToBeVisibleAsync();
    }
}
