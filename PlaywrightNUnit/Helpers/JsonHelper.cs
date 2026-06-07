using System.Text.Json;
using PlaywrightNUnit.Configuration;

namespace PlaywrightNUnit.Helpers;

public static class JsonHelper
{
    public static async Task<Dictionary<string, JsonElement>> LoadTestDataAsync()
    {
        var environment = EnvironmentConfig.GetEnvironmentConfig().Env;
        var directoryPath = Path.Combine(EnvironmentConfig.ProjectRoot, "test-data", environment);

        if (!Directory.Exists(directoryPath))
        {
            throw new DirectoryNotFoundException(
                $"Test data folder not found for environment \"{environment}\": {directoryPath}");
        }

        var jsonData = new Dictionary<string, JsonElement>();

        foreach (var file in Directory.GetFiles(directoryPath, "*.json"))
        {
            await using var stream = File.OpenRead(file);
            using var document = await JsonDocument.ParseAsync(stream);
            foreach (var property in document.RootElement.EnumerateObject())
            {
                jsonData[property.Name] = property.Value.Clone();
            }
        }

        return jsonData;
    }
}
