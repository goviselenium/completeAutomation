param(
    [Parameter(Mandatory = $true)]
    [string]$RemoteUrl,

    [string]$Branch = "master"
)

# Example:
#   .\scripts\push-to-ado.ps1 -RemoteUrl "https://dev.azure.com/YourOrg/YourProject/_git/YourRepo"

if (-not (Test-Path ".git")) {
    Write-Error "Run this script from the repository root."
    exit 1
}

git remote remove origin 2>$null
git remote add origin $RemoteUrl
git push -u origin $Branch

Write-Host "Pushed $Branch to $RemoteUrl"
