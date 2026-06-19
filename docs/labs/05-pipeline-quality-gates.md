# Lab 05: Pipeline Quality Gates

## Goal

Learn how to turn security scanning from visibility into enforceable CI quality gates.

## Tool

This lab uses GitHub Actions in `.github/workflows/ci.yml`.

## Guided Exercise

Open the workflow and identify jobs that currently continue after findings:

- `dependency-scan-node`
- `dependency-scan-java`
- `sast`
- `container-scan`

Push a branch and inspect which jobs are required for confidence versus learning visibility.

## Expected Result

Build and test jobs should act as hard gates. Some security scan jobs are intentionally permissive in phase one so learners can study output without blocking every run.

## Challenge

Tighten one gate at a time:

1. Remove `continue-on-error: true` from `dependency-scan-node`.
2. Remove `continue-on-error: true` from `sast`.
3. Change Trivy `exit-code` from `"0"` to `"1"` for high and critical findings.

## Fix Explanation

Quality gates should be introduced gradually. If a new scanner is noisy, teams often start in report-only mode, tune rules and allowlists, then enforce clear severity thresholds.

## Reflection

- Which jobs must pass before merge?
- What evidence is needed to approve a temporary exception?
- How will the team prevent security gates from becoming ignored noise?
