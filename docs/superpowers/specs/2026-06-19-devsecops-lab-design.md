# DevSecOps Lab Design

Date: 2026-06-19
Project path: D:\ai

## Purpose

Build a hands-on DevSecOps lab that teaches foundational security practices through two small services: one Node.js/Express API and one Java/Spring Boot API. The lab should be practical enough for personal learning and polished enough to become a portfolio project.

## Scope

This first version focuses on the foundation layer:

- Secret scanning
- Dependency scanning for Node and Java
- Static application security testing
- Container image scanning
- Basic build and test automation
- GitHub Actions quality gates
- Hybrid learning docs with guided steps and follow-up challenges

Out of scope for the first version:

- Kubernetes deployment
- Helm charts
- Cloud registry promotion
- Runtime detection or SIEM integration
- Advanced policy-as-code gates

These can be added as later lab phases after the foundation is stable.

## Repository Structure

```text
devsecops-lab/
  apps/
    node-express-api/
    spring-boot-api/
  docs/
    labs/
      01-secret-scanning.md
      02-dependency-scanning.md
      03-sast.md
      04-container-scanning.md
      05-pipeline-quality-gates.md
    superpowers/
      specs/
        2026-06-19-devsecops-lab-design.md
  .github/
    workflows/
      ci.yml
  docker-compose.yml
  README.md
```

`D:\ai` will be the working project folder. If the folder itself becomes the repository root, the repo name can simply be represented by the README and remote name later.

## Applications

### Node Express API

The Node service should be intentionally small and readable. It will expose basic endpoints such as:

- `GET /health`
- `GET /profile/:id`
- `POST /login`

The service will include controlled learning targets such as an insecure placeholder config, a dependency that can be scanned, and simple code patterns that Semgrep can detect. Any intentionally insecure examples must be documented clearly and kept safe for local lab use only.

### Java Spring Boot API

The Spring Boot service should mirror the Node service at a high level so learners can compare DevSecOps patterns across stacks. It will expose similar endpoints:

- `GET /actuator/health` or `GET /health`
- `GET /profile/{id}`
- `POST /login`

The service will include Maven-based dependency scanning and simple SAST examples suitable for Semgrep or Java security rules. The project should stay lightweight, with no database required for the first phase.

## CI/CD Design

GitHub Actions will be the main automation platform. The first workflow should include these jobs:

- `build-test-node`: install dependencies, run tests, and build the Node app
- `build-test-java`: run Maven tests and package the Spring Boot app
- `secret-scan`: run Gitleaks against the repository
- `dependency-scan-node`: run npm audit or audit-ci
- `dependency-scan-java`: run OWASP Dependency-Check or an equivalent Maven-oriented scanner
- `sast`: run Semgrep rules for JavaScript and Java
- `container-scan`: build service images and scan them with Trivy

The workflow should start permissive enough for learning, then docs can guide the user to tighten failure thresholds as each lesson progresses.

## Local Developer Flow

The lab should run locally with Docker Compose and direct language tooling:

- Node service can run with `npm install` and `npm run dev`
- Spring service should include Maven Wrapper and run with `./mvnw` or `mvnw.cmd`
- Both services can run together with `docker compose up --build`
- Tests should be available through simple commands for both apps

Local commands should be documented in the root README.

## Learning Docs

The docs will use a hybrid style. Each lab contains:

- Goal
- What tool is being used
- Guided exercise with exact commands
- Expected result
- Challenge task
- Fix explanation
- Reflection questions for real-world use

Initial lab sequence:

1. Secret scanning with Gitleaks
2. Dependency scanning for npm and Maven
3. SAST with Semgrep
4. Container image scanning with Trivy
5. CI quality gates in GitHub Actions

## Error Handling And Safety

The apps should avoid real authentication, real secrets, or external paid services. Any sample secret must be fake and clearly marked. Vulnerable patterns should be isolated to lab examples and accompanied by fixes in the docs.

Pipeline failures should be intentional and explainable. Each failing scenario needs a documented remediation path so the learner can move from red pipeline to green pipeline.

## Testing Strategy

Testing should be deliberately modest in phase one:

- Node unit or endpoint tests for health and basic API behavior
- Java tests for health/controller behavior
- CI verification that both test suites run
- Scan jobs documented with expected pass/fail behavior

The aim is not exhaustive application testing. The aim is to make security automation visible and repeatable.

## Future Phases

Possible later additions:

- SBOM generation with Syft or Trivy
- Dockerfile hardening lessons
- OPA/Conftest policy checks
- Kubernetes manifests and misconfiguration scanning
- DAST against the running services
- GitHub branch protection and pull request review flow
- Release workflow with signed artifacts or provenance

## Acceptance Criteria

The design is ready for implementation when:

- The repository has two runnable demo services
- GitHub Actions runs build, test, and security scan jobs
- Docker Compose can start both services locally
- The root README explains setup and lab order
- Each initial lab guide includes a guided section and a challenge section
- Intentional vulnerabilities are fake, local-only, and documented

