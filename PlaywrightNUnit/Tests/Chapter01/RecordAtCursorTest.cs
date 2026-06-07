using Microsoft.Playwright;
using PlaywrightNUnit.Fixtures;

namespace PlaywrightNUnit.Tests.Chapter01;

[TestFixture]
public sealed class RecordAtCursorTest : PlaywrightTestBase
{
    [Test]
    public async Task RecordAtCursorTestCase()
    {
        await Page.GotoAsync("https://www.youtube.com/results?search_query=playwright+by+testers+talk");

        await Page.GetByRole(AriaRole.Link, new() { Name = "Playwright by Testers Talk" }).First.ClickAsync();

        await Assertions.Expect(Page).ToHaveTitleAsync(new Regex("Playwright by Testers Talk", RegexOptions.IgnoreCase));

        await Assertions.Expect(Page.GetByRole(AriaRole.Link, new() { Name = "Playwright Tutorial Full" })).ToBeVisibleAsync();
        await Assertions.Expect(Page.GetByRole(AriaRole.Link, new() { Name = "Playwright API Testing Tutorial Crash Course" })).ToBeVisibleAsync();
        await Assertions.Expect(Page.GetByLabel("Playwright Tutorial Full Course 2024").Locator("#video-title"))
            .ToContainTextAsync("Playwright Tutorial Full Course 2024 | Playwright Testing Tutorial");
        await Assertions.Expect(Page.GetByLabel("Playwright API Testing Tutorial Crash Course 2024").Locator("#video-title"))
            .ToContainTextAsync("Playwright API Testing Tutorial Crash Course 2024");
    }
}
