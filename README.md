# DevSecOps Foundation Lab

A hands-on DevSecOps lab with two small APIs:

- `apps/node-express-api`: Node.js and Express
- `apps/spring-boot-api`: Java 17 and Spring Boot

The lab is designed for learning the same security workflow across two common stacks: build, test, secret scan, dependency scan, SAST, container scan, and CI quality gates.

## Prerequisites

- Git
- Node.js and npm
- Java 17
- Maven 3.9 or later
- Docker Desktop
- Optional local tools: Gitleaks, Semgrep, Trivy

On Windows PowerShell, use `npm.cmd` if `npm` is blocked by execution policy.

## Quick Start

Run the Node API tests:

```powershell
cd apps\node-express-api
npm.cmd install
npm.cmd test
```

Run the Spring Boot API tests:

```powershell
cd apps\spring-boot-api
.\mvnw.cmd test
```

Run both services with Docker Compose:

```powershell
docker compose up --build
```

Then open:

- Node health: http://localhost:3000/health
- Spring health: http://localhost:8080/health

## Lab Order

1. [Secret scanning](docs/labs/01-secret-scanning.md)
2. [Dependency scanning](docs/labs/02-dependency-scanning.md)
3. [SAST](docs/labs/03-sast.md)
4. [Container scanning](docs/labs/04-container-scanning.md)
5. [Pipeline quality gates](docs/labs/05-pipeline-quality-gates.md)

## Safety Notes

This repository contains intentionally simple lab patterns. They are fake, local-only, and documented so security tools have safe examples to inspect. Do not copy the authentication or configuration style into production code.

## Useful Commands

```powershell
# Node
cd apps\node-express-api
npm.cmd test
npm.cmd audit --audit-level=high

# Java
cd apps\spring-boot-api
.\mvnw.cmd test
mvn org.owasp:dependency-check-maven:check

# Root
docker compose config
docker compose up --build
```
