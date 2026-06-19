# Lab 04: Container Scanning

## เป้าหมาย

เรียนรู้ว่า container scanning ตรวจ base image และ package ภายใน image เพื่อหา known vulnerabilities ได้อย่างไร.

## เครื่องมือที่ใช้

Lab นี้ใช้ Trivy ใน GitHub Actions และสามารถรัน Trivy ในเครื่องได้ถ้าติดตั้งไว้.

## ขั้นตอนทำตาม

Build image ทั้งสองตัว:

```powershell
docker build -t devsecops-lab/node-express-api:local apps\node-express-api
docker build -t devsecops-lab/spring-boot-api:local apps\spring-boot-api
```

ถ้ามี Trivy ในเครื่อง ให้ scan image:

```powershell
trivy image --severity HIGH,CRITICAL devsecops-lab/node-express-api:local
trivy image --severity HIGH,CRITICAL devsecops-lab/spring-boot-api:local
```

## ผลลัพธ์ที่ควรเห็น

Trivy จะรายงาน vulnerability จาก base image และ package ที่ติดตั้งอยู่ ถ้ามี advisory ที่เกี่ยวข้อง ใน CI ตอนนี้ตั้ง `exit-code: "0"` เพื่อให้ผู้เรียนดู finding ก่อน.

## Challenge

เปลี่ยน `exit-code` ของ Trivy สำหรับ image ใด image หนึ่งเป็น `"1"` จากนั้น push branch แล้วสังเกตว่า pipeline เปลี่ยนพฤติกรรมอย่างไร.

## แนวทางแก้

Container policy ที่ดีควรรวมเรื่อง base image maintenance, runtime image ที่เล็ก, non-root user และการจัดการ exception ที่ชัดเจน Dockerfile ทั้งสองตัวใน lab นี้เริ่มต้นด้วยการใช้ non-root runtime user แล้ว.

## คำถามทบทวน

- ใครเป็นเจ้าของการ update base image?
- Vulnerability ที่ยังไม่มี fix ควร block deploy หรือไม่?
- Dev image และ production image ควรใช้ gate เดียวกันไหม?