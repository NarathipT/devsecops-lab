# Lab 01: Secret Scanning

## Goal

Learn how secret scanning prevents API keys, tokens, and credentials from entering git history.

## Tool

This lab uses Gitleaks in GitHub Actions. The repository includes `.gitleaks.toml` to allow documented fake placeholders so the baseline starts clean.

## Guided Exercise

From the repository root, create a temporary file with a fake high-risk pattern:

```powershell
Set-Content -LiteralPath .\tmp-secret.txt -Value 'AWS_SECRET_ACCESS_KEY=aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa'
```

Run Gitleaks locally if you have it installed:

```powershell
gitleaks detect --config .gitleaks.toml --source . --no-git
```

If you do not have Gitleaks installed, push the branch and review the `secret-scan` job in GitHub Actions.

## Expected Result

Gitleaks should report the temporary fake secret. The documented lab placeholders such as `LAB_ONLY_FAKE_TOKEN_CHANGE_ME` are allowlisted so the baseline pipeline remains usable.

## Challenge

Remove `tmp-secret.txt`, then create a safer example configuration file that reads secrets from environment variables instead of storing them in source.

## Fix Explanation

Delete the leaked file before committing:

```powershell
Remove-Item -LiteralPath .\tmp-secret.txt
```

In real projects, rotate the exposed credential even if the commit is removed. Git history and CI logs can preserve leaked values.

## Reflection

- Which file types should your real repositories block from commits?
- Who owns credential rotation when a secret scan fails?
- Should secret scanning run on pull requests, pushes, or both?
