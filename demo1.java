import java.util.Scanner;
public class demo1 {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
        int n2 = sc.nextInt();


        String result = (n1>n2)? n1+"n1 is greater":n2 + "n2 is greater";
        System.out.println(result);
    }
}
