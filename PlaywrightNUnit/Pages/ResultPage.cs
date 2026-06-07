using Microsoft.Playwright;

namespace PlaywrightNUnit.Pages;

public sealed class ResultPage
{
    private readonly IPage _page;

    public ResultPage(IPage page) => _page = page;

    public async Task ClickOnPlaylistAsync(string link) =>
        await _page.GetByRole(AriaRole.Link, new() { Name = link }).First.ClickAsync();
}
