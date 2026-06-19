# Lab 03: SAST

## เป้าหมาย

เรียนรู้ว่า Static Application Security Testing ตรวจจับ pattern เสี่ยงใน source code ก่อน runtime ได้อย่างไร.

## เครื่องมือที่ใช้

Lab นี้ใช้ Semgrep พร้อม local rules ใน `.semgrep.yml`.

## ขั้นตอนทำตาม

ถ้ายังไม่มี Semgrep ให้ติดตั้งก่อน จากนั้นรัน:

```powershell
semgrep scan --config .semgrep.yml
```

ดู finding ที่เกี่ยวข้องกับไฟล์เหล่านี้:

- `apps/node-express-api/src/config.js`
- `apps/spring-boot-api/src/main/java/lab/devsecops/config/LabSecurityProperties.java`

## ผลลัพธ์ที่ควรเห็น

Semgrep จะ flag pattern ของ hardcoded demo password ตัวอย่างเหล่านี้ตั้งใจทำให้ง่ายสำหรับ lab และไม่ใช่รูปแบบ authentication ที่ปลอดภัยสำหรับ production.

## Challenge

Refactor ทั้งสอง service ให้ demo password อ่านจาก environment variable ชื่อ `LAB_DEMO_PASSWORD` แล้วปรับ `.semgrep.yml` ไม่ให้ match fixed string เดิม.

## แนวทางแก้

SAST rule ที่ดีควรอธิบาย risky pattern ได้ชัดและลด false positive ให้มากที่สุด ใน lab นี้ rule จงใจเขียนให้แคบเพื่ออ่านง่าย ส่วนงานจริงมักใช้ rule ที่เข้าใจ framework มากขึ้น และมี allowlist เฉพาะทีม.

## คำถามทบทวน

- Stack ที่คุณใช้มี risky pattern อะไรที่เจอบ่อย?
- ถ้า SAST เจอ warning เทียบกับ error ควรจัดการต่างกันอย่างไร?
- จะป้องกันไม่ให้ทีม ignore scanner output ที่ noisy ได้อย่างไร?