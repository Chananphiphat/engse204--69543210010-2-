import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

     
        int[] num = new int[3];
        for (int i = 0; i < 3; i++) {
            num[i] = sc.nextInt();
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