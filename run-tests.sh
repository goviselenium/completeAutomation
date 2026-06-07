#!/usr/bin/env bash
set -euo pipefail
ENV="${1:-dev}"
export TEST_EXECUTION_ENV="$ENV"
dotnet test PlaywrightNUnit/PlaywrightNUnit.csproj --filter "Category!=AdoUpdate"
