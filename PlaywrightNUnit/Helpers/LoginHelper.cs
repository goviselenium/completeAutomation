using Microsoft.Playwright;

namespace PlaywrightNUnit.Helpers;

public static class LoginHelper
{
    public static async Task LoginAsync(IPage page, string orgUrl, string username, string password)
    {
        await page.GotoAsync(orgUrl);
        await page.Locator("input[placeholder=\"Email, phone, or Skype\"]").ClickAsync();
        await page.Locator("input[placeholder=\"Email, phone, or Skype\"]").FillAsync(username);
        await page.GetByRole(AriaRole.Button, new() { Name = "Next" }).ClickAsync();
        await page.Locator("input[placeholder=\"Password\"]").ClickAsync();
        await page.Locator("input[placeholder=\"Password\"]").FillAsync(password);

        await page.GetByRole(AriaRole.Button, new() { Name = "Sign in" }).ClickAsync();
        var yesButton = page.GetByRole(AriaRole.Button, new() { Name = "Yes" });
        if (await yesButton.IsVisibleAsync())
            await yesButton.ClickAsync();
        await page.WaitForLoadStateAsync(LoadState.NetworkIdle);
    }
}
