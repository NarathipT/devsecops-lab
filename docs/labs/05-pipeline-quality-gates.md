# Lab 05: Pipeline Quality Gates

## เป้าหมาย

เรียนรู้วิธีเปลี่ยน security scanning จากแค่การมองเห็น finding ให้กลายเป็น CI quality gate ที่ enforce ได้จริง.

## เครื่องมือที่ใช้

Lab นี้ใช้ GitHub Actions ใน `.github/workflows/ci.yml`.

## ขั้นตอนทำตาม

เปิด workflow แล้วหา job ที่ตอนนี้ยังอนุญาตให้ pipeline ไปต่อแม้มี finding:

- `dependency-scan-node`
- `dependency-scan-java`
- `sast`
- `container-scan`

Push branch แล้วดูว่า job ไหนควรเป็น hard gate เพื่อความมั่นใจ และ job ไหนยังเป็นโหมดเรียนรู้/มองเห็น finding.

## ผลลัพธ์ที่ควรเห็น

Build และ test jobs ควรเป็น hard gate ส่วน security scan บางตัวใน phase แรกตั้งใจให้ permissive เพื่อให้ผู้เรียนศึกษา output ก่อนโดยยังไม่ block ทุก run.

## Challenge

ค่อย ๆ tighten gate ทีละจุด:

1. ลบ `continue-on-error: true` ออกจาก `dependency-scan-node`.
2. ลบ `continue-on-error: true` ออกจาก `sast`.
3. เปลี่ยน Trivy `exit-code` จาก `"0"` เป็น `"1"` สำหรับ finding ระดับ high และ critical.

## แนวทางแก้

ควรเพิ่ม quality gate แบบค่อยเป็นค่อยไป ถ้า scanner ใหม่ noisy มาก ทีมมักเริ่มจาก report-only mode ก่อน ปรับ rule และ allowlist ให้เหมาะ แล้วค่อย enforce threshold ที่ชัดเจน.

## คำถามทบทวน

- Job ไหนจำเป็นต้องผ่านก่อน merge?
- ต้องมีหลักฐานอะไรเพื่ออนุมัติ temporary exception?
- ทีมจะป้องกันไม่ให้ security gate กลายเป็น noise ที่ทุกคน ignore ได้อย่างไร?