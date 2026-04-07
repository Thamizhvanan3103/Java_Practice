import java.util.Scanner;
public class demo {
    public static void main(String args[]) {

        Scanner scan = new Scanner(System.in);
         int a = scan.nextInt();
         int b = scan.nextInt();
         int c = scan.nextInt();
         int d = scan.nextInt();
         int e = scan.nextInt();  
         
         int f = (a+b+c+d+e)/5;

        System.out.print(f < 35?"Additional mark":"you are good");
        
    }
}
