# Lab 03: SAST

## Goal

Learn how static application security testing detects risky source-code patterns before runtime.

## Tool

This lab uses Semgrep with local rules in `.semgrep.yml`.

## Guided Exercise

Install Semgrep if needed, then run:

```powershell
semgrep scan --config .semgrep.yml
```

Review findings in:

- `apps/node-express-api/src/config.js`
- `apps/spring-boot-api/src/main/java/lab/devsecops/config/LabSecurityProperties.java`

## Expected Result

Semgrep flags the hardcoded demo password patterns. These are intentionally simple lab examples and are not production-safe authentication.

## Challenge

Refactor both services so the demo password comes from an environment variable named `LAB_DEMO_PASSWORD`, then update `.semgrep.yml` so it no longer matches the fixed string.

## Fix Explanation

SAST rules should describe risky patterns clearly and avoid noisy matches. For this lab, the rule is intentionally narrow. Real rules often use framework-aware patterns and team-specific allowlists.

## Reflection

- Which risky patterns are common in your stack?
- What should happen when SAST finds a warning versus an error?
- How do you prevent teams from ignoring noisy scanner output?
