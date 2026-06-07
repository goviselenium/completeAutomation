using System.Text.Json;
using PlaywrightNUnit.Configuration;
using PlaywrightNUnit.Models;

namespace PlaywrightNUnit.Helpers;

public static class TestReportCollector
{
    private static readonly object Lock = new();
    private static readonly List<(string Title, string Status)> Results = [];

    public static void Record(string title, string status)
    {
        lock (Lock)
        {
            Results.Add((title, status));
        }
    }

    public static void WriteJsonReport()
    {
        lock (Lock)
        {
            var report = new TestReport
            {
                Suites =
                [
                    new TestSuite
                    {
                        Title = "Playwright NUnit",
                        File = "PlaywrightNUnit",
                        Specs = Results.Select(r => new TestSpec
                        {
                            Title = r.Title,
                            Tests =
                            [
                                new TestCase
                                {
                                    Results = [new TestCaseResult { Status = r.Status }]
                                }
                            ]
                        }).ToList()
                    }
                ]
            };

            var outputPath = Path.Combine(EnvironmentConfig.ProjectRoot, "json-test-report.json");
            File.WriteAllText(outputPath, JsonSerializer.Serialize(report, new JsonSerializerOptions { WriteIndented = true }));
            Console.WriteLine($"Wrote test report to {outputPath}");
        }
    }

    public static void Clear()
    {
        lock (Lock)
        {
            Results.Clear();
        }
    }
}
