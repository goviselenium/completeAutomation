using Microsoft.Playwright;
using PlaywrightNUnit.Fixtures;

namespace PlaywrightNUnit.Tests.Chapter01;

[TestFixture]
public sealed class FirstTest : PlaywrightTestBase
{
    [Test]
    public async Task MyFirstPlaywrightTest()
    {
        await Page.GotoAsync("https://www.youtube.com/results?search_query=playwright+by+testers+talk");

        var playlistLink = Page.GetByRole(AriaRole.Link, new() { NameRegex = new Regex("Playwright by Testers Talk", RegexOptions.IgnoreCase) }).First;
        await playlistLink.ClickAsync();

        await Assertions.Expect(Page).ToHaveTitleAsync(new Regex("Playwright by Testers Talk", RegexOptions.IgnoreCase));
    }
}
