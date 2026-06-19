# Lab 01: Secret Scanning

## เป้าหมาย

เรียนรู้ว่า secret scanning ช่วยป้องกัน API key, token และ credential ไม่ให้หลุดเข้า git history ได้อย่างไร.

## เครื่องมือที่ใช้

Lab นี้ใช้ Gitleaks ใน GitHub Actions และมีไฟล์ `.gitleaks.toml` สำหรับ allowlist ค่า placeholder ปลอมที่ตั้งใจใส่ไว้ เพื่อให้ baseline pipeline เริ่มต้นแบบใช้งานได้.

## ขั้นตอนทำตาม

จาก repository root ให้สร้างไฟล์ชั่วคราวที่มี pattern คล้าย secret ความเสี่ยงสูง:

```powershell
Set-Content -LiteralPath .\tmp-secret.txt -Value 'AWS_SECRET_ACCESS_KEY=aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa'
```

ถ้ามี Gitleaks ในเครื่อง ให้รัน:

```powershell
gitleaks detect --config .gitleaks.toml --source . --no-git
```

ถ้ายังไม่ได้ติดตั้ง Gitleaks ให้ push branch ขึ้น GitHub แล้วดูผล job `secret-scan` ใน GitHub Actions.

## ผลลัพธ์ที่ควรเห็น

Gitleaks ควรรายงาน fake secret ในไฟล์ชั่วคราว ส่วน placeholder ที่ document ไว้ เช่น `LAB_ONLY_FAKE_TOKEN_CHANGE_ME` จะถูก allowlist เพื่อให้ baseline pipeline ยังใช้งานได้.

## Challenge

ลบ `tmp-secret.txt` แล้วลองสร้างตัวอย่าง config ที่ปลอดภัยกว่า โดยอ่าน secret จาก environment variable แทนการเก็บไว้ใน source code.

## แนวทางแก้

ลบไฟล์ที่มี secret ก่อน commit:

```powershell
Remove-Item -LiteralPath .\tmp-secret.txt
```

ในโปรเจกต์จริง ต้อง rotate credential ที่หลุดเสมอ แม้จะลบ commit แล้ว เพราะ git history หรือ CI logs อาจยังเก็บค่านั้นอยู่.

## คำถามทบทวน

- Repo จริงของคุณควร block ไฟล์ประเภทไหนไม่ให้ commit?
- ถ้า secret scan fail ใครเป็นเจ้าของการ rotate credential?
- Secret scanning ควรรันตอน pull request, push หรือทั้งสองอย่าง?