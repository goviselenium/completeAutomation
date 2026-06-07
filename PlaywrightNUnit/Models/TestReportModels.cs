using System.Text.Json.Serialization;

namespace PlaywrightNUnit.Models;

public sealed class TestReport
{
    [JsonPropertyName("suites")]
    public List<TestSuite> Suites { get; set; } = [];
}

public sealed class TestSuite
{
    [JsonPropertyName("title")]
    public string Title { get; set; } = "";

    [JsonPropertyName("file")]
    public string File { get; set; } = "";

    [JsonPropertyName("specs")]
    public List<TestSpec> Specs { get; set; } = [];
}

public sealed class TestSpec
{
    [JsonPropertyName("title")]
    public string Title { get; set; } = "";

    [JsonPropertyName("tests")]
    public List<TestCase> Tests { get; set; } = [];
}

public sealed class TestCase
{
    [JsonPropertyName("results")]
    public List<TestCaseResult> Results { get; set; } = [];
}

public sealed class TestCaseResult
{
    [JsonPropertyName("status")]
    public string Status { get; set; } = "";
}
