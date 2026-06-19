# Lab 02: Dependency Scanning

## Goal

Learn how dependency scanners find vulnerable packages in JavaScript and Java projects.

## Tool

The Node API uses `npm audit`. The Spring Boot API uses OWASP Dependency-Check through Maven.

## Guided Exercise

Run the Node dependency scan:

```powershell
cd apps\node-express-api
npm.cmd install
npm.cmd audit --audit-level=high
```

Run the Java dependency scan:

```powershell
cd ..\spring-boot-api
mvn org.owasp:dependency-check-maven:check
```

## Expected Result

The scanner output lists known vulnerabilities when the local dependency set matches public advisories. The GitHub Actions workflow currently allows these scan jobs to continue so learners can inspect findings before enforcing gates.

## Challenge

Change the Node dependency scan in `.github/workflows/ci.yml` so high severity vulnerabilities fail the job. Remove `continue-on-error: true` from `dependency-scan-node`.

## Fix Explanation

A dependency scanner is useful only when the team has a policy for what blocks a merge. Common policies are:

- Fail on critical vulnerabilities immediately.
- Fail on high vulnerabilities unless a documented exception exists.
- Report medium and low vulnerabilities for backlog triage.

## Reflection

- Which severities should block a merge in your team?
- How long should exceptions be allowed?
- Who reviews transitive dependency risk?
