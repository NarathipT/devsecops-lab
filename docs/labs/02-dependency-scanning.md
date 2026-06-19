# Lab 02: Dependency Scanning

## เป้าหมาย

เรียนรู้ว่า dependency scanner ช่วยหา package/library ที่มีช่องโหว่ใน JavaScript และ Java project ได้อย่างไร.

## เครื่องมือที่ใช้

Node API ใช้ `npm audit` ส่วน Spring Boot API ใช้ OWASP Dependency-Check ผ่าน Maven.

## ขั้นตอนทำตาม

รัน dependency scan ของ Node:

```powershell
cd apps\node-express-api
npm.cmd install
npm.cmd audit --audit-level=high
```

รัน dependency scan ของ Java:

```powershell
cd ..\spring-boot-api
mvn org.owasp:dependency-check-maven:check
```

## ผลลัพธ์ที่ควรเห็น

Scanner จะแสดงรายการช่องโหว่ที่พบ ถ้า dependency ในเครื่องตรงกับ advisory สาธารณะ ใน GitHub Actions ตอนนี้ job เหล่านี้ถูกตั้งให้ยังไปต่อได้ เพื่อให้ผู้เรียนอ่าน finding ก่อนค่อยเปลี่ยนเป็น gate ที่ enforce จริง.

## Challenge

แก้ Node dependency scan ใน `.github/workflows/ci.yml` ให้ vulnerability ระดับ high ทำให้ job fail โดยลบ `continue-on-error: true` ออกจาก job `dependency-scan-node`.

## แนวทางแก้

Dependency scanner จะมีประโยชน์จริงเมื่อทีมมี policy ว่าอะไรควร block merge ตัวอย่าง policy ที่พบบ่อย:

- Fail ทันทีเมื่อพบ critical vulnerability.
- Fail เมื่อพบ high vulnerability ยกเว้นมี exception ที่ document ชัดเจน.
- Report medium และ low vulnerability เพื่อเอาไปจัดลำดับใน backlog.

## คำถามทบทวน

- Severity ระดับไหนควร block merge ในทีมของคุณ?
- Exception ควรอนุญาตได้นานแค่ไหน?
- ใครเป็นคน review ความเสี่ยงจาก transitive dependency?