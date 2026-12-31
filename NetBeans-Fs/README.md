# NetBeans-Fs

## เปิดโปรเจกต์ให้ถูกโฟลเดอร์

ใน NetBeans เลือก **File > Open Project** แล้วเลือกโฟลเดอร์ `NetBeans-Fs` ที่มี `pom.xml` อยู่ ห้ามเลือก `src` หรือเลือกไฟล์ `.java` แยกเดี่ยว

โครงสร้างโปรเจกต์:

```text
NetBeans-Fs/
├── pom.xml                         <- เปิดโปรเจกต์จากโฟลเดอร์นี้
└── src/main/java/Fs.java           <- แก้โค้ดและกด Run คลาสนี้
```

ไฟล์ที่ควรแก้คือ `NetBeans-Fs/src/main/java/Fs.java` เท่านั้นในโปรเจกต์ตัวอย่างนี้ โปรเจกต์เก่าอาจมีไฟล์ชื่อ `Fs.java` เหมือนกัน แต่คนละตำแหน่ง

## โครงโค้ด Java สำหรับเริ่มเขียน

ให้ชื่อไฟล์และชื่อคลาสตรงกัน เช่น `Fs.java` ต้องมี `public class Fs`:

```java
import java.util.Scanner;

public class Fs {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // เขียนโค้ดของเราในนี้
        System.out.println("เริ่มทำงาน");

        scanner.close();
    }
}
```

คลาสหลักที่ตั้งไว้สำหรับ Run คือ `Fs` พอเปิดโปรเจกต์จากโฟลเดอร์ที่มี `pom.xml` แล้ว ใช้ปุ่ม **Run Project** ใน NetBeans

โค้ดปัจจุบันรับตัวเลขสามจำนวน แล้วรับลำดับตัวอักษรสามตัว ตัวอย่างข้อมูล:

```text
1 5 3
ABC
```
