import java.util.Scanner;

public class practice {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 1. Get size of array
        System.out.print("Enter size of array: ");
        int size = sc.nextInt();

        int[] nums = new int[size];

        // 2. Get input for each element
        System.out.println("Enter " + size + " elements:");
        for (int i = 0; i < size; i++) {
            nums[i] = sc.nextInt();
        }

        // 3. Find and print the middle element
        // We calculate the index, not the value divided by 2
        int middleIndex = size / 2; 
        System.out.println("The middle element is: " +nums[middleIndex]);
        
        sc.close();
    }
}