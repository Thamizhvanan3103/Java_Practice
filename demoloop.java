import java.util.Scanner;

public class demoloop {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        // int b = sc.nextInt();
        int count = 0;

        for (int i = a; i <= 100; i++) {
            if (i%3==0 & i%5==0) {
                System.out.println(i);
            }
        }
        

    }
}
