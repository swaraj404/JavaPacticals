package practical1;

import java.util.*;

public class sum_avgg {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter how much no to be required:");
        int n = sc.nextInt();

        int sum = 0;
        for(int i = 1; i <= n; i++) {
            System.out.println("Enter the Number:");
            int num = sc.nextInt();
            sum = sum + num;
        }

        System.out.println("Sum: " + sum);

        float avg = (float) sum / n;
        System.out.println("Avg: " + avg);

        sc.close();
    }
}

