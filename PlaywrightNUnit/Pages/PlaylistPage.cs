using Microsoft.Playwright;

namespace PlaywrightNUnit.Pages;

public sealed class PlaylistPage
{
    private readonly IPage _page;

    public PlaylistPage(IPage page) => _page = page;

    public async Task ValidatePageTitleAsync(string title) =>
        await Assertions.Expect(_page).ToHaveTitleAsync(title);
}
