import java.util.Random;
import java.util.random.*;

public class jloop {
    public static void main(String args[]) {
        // int i = 1;

        // while (i < 5) {
        //     System.out.println(i);
        //     i++;
        // }

        Random rand =new Random();
        int num = rand.nextInt(11);
        System.out.println(num);
    }
}
