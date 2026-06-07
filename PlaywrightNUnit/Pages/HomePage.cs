using Microsoft.Playwright;
using PlaywrightNUnit.Configuration;

namespace PlaywrightNUnit.Pages;

public sealed class HomePage
{
    private readonly IPage _page;
    private readonly ILocator _searchTextbox;

    public HomePage(IPage page)
    {
        _page = page;
        _searchTextbox = page.Locator("#APjFqb");
    }

    public async Task GoToUrlAsync()
    {
        var config = EnvironmentConfig.GetEnvironmentConfig();
        await _page.GotoAsync(config.GoogleUrl);
        Console.WriteLine($"Tests are running in {config.Env.ToUpperInvariant()} environment.");
    }

    public async Task SearchWithKeywordsAsync(string keyword)
    {
        await _searchTextbox.ClickAsync();
        await _searchTextbox.FillAsync(keyword);
        await _searchTextbox.PressAsync("Enter");
    }
}
