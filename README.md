# DevSecOps Foundation Lab

Lab สำหรับฝึก DevSecOps แบบลงมือทำจริง โดยมี API เล็ก ๆ 2 ตัว:

- `apps/node-express-api`: Node.js และ Express
- `apps/spring-boot-api`: Java 17 และ Spring Boot

เป้าหมายคือฝึก workflow เดียวกันบน 2 stack ที่พบบ่อย: build, test, secret scan, dependency scan, SAST, container scan และ CI quality gates.

## สิ่งที่ต้องมีในเครื่อง

- Git
- Node.js และ npm
- Java 17
- Maven 3.9 ขึ้นไป
- Docker Desktop
- เครื่องมือเสริมถ้าจะลอง scan ในเครื่อง: Gitleaks, Semgrep, Trivy

บน Windows PowerShell ถ้าเรียก `npm` แล้วติด execution policy ให้ใช้ `npm.cmd` แทน.

## เริ่มใช้งานเร็ว

รัน test ของ Node API:

```powershell
cd apps\node-express-api
npm.cmd install
npm.cmd test
```

รัน test ของ Spring Boot API:

```powershell
cd apps\spring-boot-api
.\mvnw.cmd test
```

รันทั้งสอง service ด้วย Docker Compose:

```powershell
docker compose up --build
```

จากนั้นเปิดดู health endpoint:

- Node health: http://localhost:3000/health
- Spring health: http://localhost:8080/health

## ลำดับการทำ Lab

1. [Secret scanning](docs/labs/01-secret-scanning.md)
2. [Dependency scanning](docs/labs/02-dependency-scanning.md)
3. [SAST](docs/labs/03-sast.md)
4. [Container scanning](docs/labs/04-container-scanning.md)
5. [Pipeline quality gates](docs/labs/05-pipeline-quality-gates.md)

## หมายเหตุด้านความปลอดภัย

Repo นี้มี pattern ที่ตั้งใจทำให้เรียบง่ายและมีจุดเสี่ยงแบบควบคุมได้ เพื่อให้ security tool มีตัวอย่างที่ปลอดภัยสำหรับการเรียนรู้ ค่า secret ทั้งหมดเป็นของปลอมและใช้สำหรับ lab เท่านั้น ห้ามนำรูปแบบ authentication หรือ config ใน lab นี้ไปใช้กับ production ตรง ๆ.

## คำสั่งที่ใช้บ่อย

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