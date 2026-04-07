public class function {
    void greetings()
    {
        System.out.println("Vanakam");
        System.out.println("SUKRIYA");
        dummy();
    }

    void dummy(){
        System.out.println("poda Summa");
    }
    
    public static void main(String[]args)
    {
        function obj1 = new function();
        obj1.greetings();

    //     function obj2 = new function();
    //     obj2.dummy();
    // }
    }
}
