# Lab 04: Container Scanning

## Goal

Learn how container scanning checks base images and installed packages for known vulnerabilities.

## Tool

This lab uses Trivy in GitHub Actions. You can also run Trivy locally.

## Guided Exercise

Build both images:

```powershell
docker build -t devsecops-lab/node-express-api:local apps\node-express-api
docker build -t devsecops-lab/spring-boot-api:local apps\spring-boot-api
```

Scan the images if Trivy is installed:

```powershell
trivy image --severity HIGH,CRITICAL devsecops-lab/node-express-api:local
trivy image --severity HIGH,CRITICAL devsecops-lab/spring-boot-api:local
```

## Expected Result

Trivy reports vulnerabilities from the base images and installed packages when advisories exist. The CI job currently uses `exit-code: "0"` so learners can inspect findings first.

## Challenge

Change the Trivy `exit-code` for one image to `"1"`, then push a branch and observe how the pipeline behaves.

## Fix Explanation

A good container policy combines base image maintenance, minimal runtime images, non-root users, and clear exception handling. Both Dockerfiles in this lab use non-root runtime users as a starting point.

## Reflection

- Who owns base image upgrades?
- Should unfixed vulnerabilities block deploys?
- Should dev and production images use the same gate?
