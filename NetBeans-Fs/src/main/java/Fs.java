import java.util.Arrays;
import java.util.Scanner;

public class Fs {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] num = new int[3];
        for (int i = 0; i < 3; i++) {
            num[i] = sc.nextInt();
        }

        for (int value : num) {
            if (value < 1 || value > 100) {
                System.err.println("ตัวเลขต้องอยู่ระหว่าง 1 ถึง 100");
                sc.close();
                return;
            }
        }

        String order = sc.next();
        Arrays.sort(num);

        for (int i = 0; i < 3; i++) {
            int index = order.charAt(i) - 'A';
            System.out.print(num[index]);
            if (i < 2) {
                System.out.print(" ");
            }
        }

        sc.close();
    }
}
