import java.util.Scanner;

public class Ds {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 1. รับตัวเลข 3 ตัว (ยังไม่รู้ว่าตัวไหนมากหรือน้อย)
        int n1 = sc.nextInt();
        int n2 = sc.nextInt();
        int n3 = sc.nextInt();

        if (n1 < 1 || n1 > 100 || n2 < 1 || n2 > 100 || n3 < 1 || n3 > 100) {
            System.err.println("The number must be between 1 and 100.");
            sc.close();
            return;
        }

        // 2. รับลำดับตัวอักษร (เช่น ABC หรือ CAB)
        String order = sc.next();

        // 3. สลับค่าเพื่อเรียงจากน้อยไปมาก (n1 น้อยสุด, n2 กลาง, n3 มากสุด)
        int temp;
        if (n1 > n2) {
            temp = n1;
            n1 = n2;
            n2 = temp;
        }
        if (n2 > n3) {
            temp = n2;
            n2 = n3;
            n3 = temp;
        }
        if (n1 > n2) {
            temp = n1;
            n1 = n2;
            n2 = temp;
        }

        // 4. กำหนดค่า A, B, C ตามเงื่อนไขโจทย์ (A < B < C)
        int A = n1;
        int B = n2;
        int C = n3;

        // 5. วนลูปเช็กตัวอักษรทีละตัว (ตำแหน่งที่ 0, 1, 2) แล้วแสดงผล
        for (int i = 0; i < 3; i++) {
            char ch = order.charAt(i);

            if (ch == 'A') {
                System.out.print(A);
            } else if (ch == 'B') {
                System.out.print(B);
            } else if (ch == 'C') {
                System.out.print(C);
            }

            // แสดงช่องว่างคั่นระหว่างตัวเลข (ไม่แสดงหลังตัวสุดท้าย)
            if (i < 2) {
                System.out.print(" ");
            }
        }

        sc.close();
    }
}