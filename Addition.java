public class Addition {
    // int a = 10;
    // int b = 20;
    
    // void result()
    // {
    //     sum();
    // }

    // void sum()
    // {
    //     System.out.println(a+b);
    // }

    int result(int a, int b)
    {
   
        return a+b;
    }
    public static void main(String[] args) {
        Addition obj1=new Addition();
        int ans = obj1.result(10,20);
        System.out.println(ans);

    }
}
