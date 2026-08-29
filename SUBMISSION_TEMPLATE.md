# SUBMISSION - Exit Exam MVC 1/2569 (เสาร์บ่าย)

## 1. วิธีเปิดโปรแกรม
- ภาษา/เฟรมเวิร์ก: Java
- Entry point / คำสั่งเปิดโปรแกรม: Javac Main.java
                                java Main
- หมายเหตุที่จำเป็น (ถ้ามี): 

## 2. ตารางเชื่อมโยง Requirements

| Requirement | Model / Domain | Controller / Action | View / Screen |
|---|---|---|---|
| R1 | ChangeRequest, Member, Vote |RequestController |View |
| R2 |Member, ChangeRequest,  | RequestController| View|
| R3 |Vote, Member | RequestController| View|
| R4 |Member, Vote, ChangeRequest |RequestController |View |
| R5 | Member, ChangeRequest|RequestController | View|

## 3. ผลการทดสอบ

| กรณี | ผ่าน/ไม่ผ่าน | หมายเหตุ (เฉพาะที่จำเป็น) |
|---|---|---|
| T1 | ผ่าน| |
| T2 | ผ่าน| |
| T3 | ผ่าน| |
| T4 | ผ่าน| |
| T5 | ผ่าน| |
| T6 | ผ่าน| |

## 4. ความแตกต่างระหว่างแบบที่ออกกับโปรแกรมจริง (ถ้ามี)
ระบุไม่เกิน 3 ข้อ
1. มี method ที่ต้องมีเพื่อใช้งานเพิ่มมากขึ้น
2. 
3. 

## 5. บันทึกการใช้ Generative AI
หากไม่ได้ใช้ ให้ระบุ **ไม่ได้ใช้ Generative AI**

| เวลาโดยประมาณ | เครื่องมือ | ใช้เพื่ออะไร | นำคำแนะนำไปใช้อย่างไร |
|---|---|---|---|
|13.30 |Gemini| วิธีการอ่านไฟล์ Json ใน java| เปลี่ยนไปใช้วิธีการสร้าง list แล้วเพิ่มข้อมูลเองจามที่โจทย์มีมาให้|
|14.00 | Gemini| ตรวจสอบวิธีการใช้ enum ใน java |เป็นตัวอย่างในการเขียน Enum สถานะคำขอ และ Comment |
| 14.30|Gemini | อธิบายวิธีการใช้  Map| นำมาใช้ในการ map comment กับผู้โหวต|
| 15.30|Gemini | วิธีปริ้นใน java ที่ทำให้ตัวอักษรมีระยะห่างในแต่ละบรรทัดเท่ากันเป็น column| นำมาใช้ในการปริ้นหน้า view|
| 16.00|Gemini |  สอบถาม Eror ตอน compile|  แก้ไขด้วยการลบคอมเม้นภาษาไทย|