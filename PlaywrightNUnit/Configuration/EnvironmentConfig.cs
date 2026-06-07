namespace PlaywrightNUnit.Configuration;

public static class SupportedEnvironments
{
    public static readonly string[] All = ["dev", "uat", "staging"];
}

public sealed class Dyn365Settings
{
    public string Username { get; init; } = "";
    public string Password { get; init; } = "";
    public string OrgUrl { get; init; } = "";
    public string CshAppId { get; init; } = "";
    public string CswAppId { get; init; } = "";
}

public sealed class AzureDevOpsSettings
{
    public string Org { get; init; } = "";
    public string Project { get; init; } = "";
    public string User { get; init; } = "";
    public string Pass { get; init; } = "";
    public string TestPlanId { get; init; } = "";
    public string TestSuiteId { get; init; } = "";
    public string GetApiUrl { get; init; } = "";
    public string PatchApiUrl { get; init; } = "";
    public bool UpdateTestPlan { get; init; }
    public bool Pipeline { get; init; }
}

public sealed class EnvironmentSettings
{
    public string Env { get; init; } = "dev";
    public string GoogleUrl { get; init; } = "https://www.google.com/";
    public string SearchKeywords { get; init; } = "Playwright by Testers Talk";
    public Dyn365Settings Dyn365 { get; init; } = new();
    public AzureDevOpsSettings AzureDevOps { get; init; } = new();
}

public static class EnvironmentConfig
{
    private static readonly object Lock = new();
    private static bool _loaded;
    private static string _projectRoot = "";

    public static string ProjectRoot
    {
        get
        {
            if (!string.IsNullOrEmpty(_projectRoot))
                return _projectRoot;

            var dir = new DirectoryInfo(AppContext.BaseDirectory);
            while (dir is not null)
            {
                if (Directory.Exists(Path.Combine(dir.FullName, "config", "environments")))
                {
                    _projectRoot = dir.FullName;
                    return _projectRoot;
                }

                dir = dir.Parent;
            }

            _projectRoot = Directory.GetCurrentDirectory();
            return _projectRoot;
        }
    }

    public static string LoadEnvironmentConfig()
    {
        lock (Lock)
        {
            var requestedEnv = (Environment.GetEnvironmentVariable("TEST_EXECUTION_ENV") ?? "dev").ToLowerInvariant();

            if (!SupportedEnvironments.All.Contains(requestedEnv))
            {
                throw new InvalidOperationException(
                    $"Unsupported TEST_EXECUTION_ENV \"{requestedEnv}\". Use one of: {string.Join(", ", SupportedEnvironments.All)}");
            }

            LoadEnvFile(Path.Combine(ProjectRoot, ".env"), overwrite: false);
            LoadEnvFile(Path.Combine(ProjectRoot, "config", "environments", $"{requestedEnv}.env"), overwrite: true);
            Environment.SetEnvironmentVariable("TEST_EXECUTION_ENV", requestedEnv);
            _loaded = true;
            return requestedEnv;
        }
    }

    public static EnvironmentSettings GetEnvironmentConfig()
    {
        if (!_loaded)
            LoadEnvironmentConfig();

        var env = Environment.GetEnvironmentVariable("TEST_EXECUTION_ENV") ?? "dev";
        var org = Environment.GetEnvironmentVariable("AZURE_DEVOPS_ORG") ?? "";
        var project = Environment.GetEnvironmentVariable("AZURE_DEVOPS_PROJECT") ?? "";

        var getApiTemplate = Environment.GetEnvironmentVariable("TEST_PLAN_GET_API")
            ?? "https://dev.azure.com/{Organization}/{Project}/_apis/testplan/Plans/{0}/Suites/{1}/TestPoint?testCaseId={2}&api-version=7.2-preview.2";
        var patchApiTemplate = Environment.GetEnvironmentVariable("TEST_PLAN_PATCH_API")
            ?? "https://dev.azure.com/{Organization}/{Project}/_apis/test/Plans/{0}/Suites/{1}/points/{2}?api-version=7.2-preview.2";

        return new EnvironmentSettings
        {
            Env = env,
            GoogleUrl = Environment.GetEnvironmentVariable("GOOGLE_URL") ?? "https://www.google.com/",
            SearchKeywords = Environment.GetEnvironmentVariable("SEARCH_KEYWORDS") ?? "Playwright by Testers Talk",
            Dyn365 = new Dyn365Settings
            {
                Username = Environment.GetEnvironmentVariable("DYN365_USERNAME") ?? "",
                Password = Environment.GetEnvironmentVariable("DYN365_PASSWORD") ?? "",
                OrgUrl = Environment.GetEnvironmentVariable("DYN365_ORGURL") ?? "",
                CshAppId = Environment.GetEnvironmentVariable("CSH_APPID") ?? "",
                CswAppId = Environment.GetEnvironmentVariable("CSW_APPID") ?? "",
            },
            AzureDevOps = new AzureDevOpsSettings
            {
                Org = org,
                Project = project,
                User = Environment.GetEnvironmentVariable("AZURE_DEVOPS_USER") ?? "",
                Pass = Environment.GetEnvironmentVariable("AZURE_DEVOPS_PASS") ?? "",
                TestPlanId = Environment.GetEnvironmentVariable("TEST_PLAN_ID") ?? "",
                TestSuiteId = Environment.GetEnvironmentVariable("TEST_SUITE_ID") ?? "",
                GetApiUrl = ResolveAzureApiUrl(getApiTemplate, org, project),
                PatchApiUrl = ResolveAzureApiUrl(patchApiTemplate, org, project),
                UpdateTestPlan = Environment.GetEnvironmentVariable("UPDATE_TEST_PLAN") == "Yes",
                Pipeline = Environment.GetEnvironmentVariable("PIPELINE") == "Yes",
            },
        };
    }

    public static bool ShouldUpdateAzureDevOps()
    {
        var ado = GetEnvironmentConfig().AzureDevOps;
        return ado.UpdateTestPlan && ado.Pipeline;
    }

    public static string GetStorageStatePath()
    {
        var env = GetEnvironmentConfig().Env;
        return Path.Combine(ProjectRoot, "storage-state", $"StorageState-{env}.json");
    }

    private static string ResolveAzureApiUrl(string template, string org, string project) =>
        template
            .Replace("{Organization}", org, StringComparison.Ordinal)
            .Replace("{Project}", project, StringComparison.Ordinal);

    private static void LoadEnvFile(string path, bool overwrite)
    {
        if (!File.Exists(path))
            return;

        foreach (var rawLine in File.ReadAllLines(path))
        {
            var line = rawLine.Trim();
            if (line.Length == 0 || line.StartsWith('#'))
                continue;

            var separatorIndex = line.IndexOf('=');
            if (separatorIndex <= 0)
                continue;

            var key = line[..separatorIndex].Trim();
            var value = line[(separatorIndex + 1)..].Trim();

            if (!overwrite && Environment.GetEnvironmentVariable(key) is not null)
                continue;

            Environment.SetEnvironmentVariable(key, value);
        }
    }
}
