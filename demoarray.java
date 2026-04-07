import java.util.Scanner;
public class demoarray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] sum = new int[10];

        for (int i=0;i<10;i++)
        {
            sum[i]=sc.nextInt();
        }    
        for (int i=0;i<10;i++)
        {
            System.out.println(sum[i]);
        }
    }
}
