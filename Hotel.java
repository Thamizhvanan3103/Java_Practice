public class Hotel {
    // int cofe = 10;
    // int tea = 20;
    // public static void main(String[] args) {
    //     Hotel server1 = new Hotel();
    //     System.out.println(server1.cofe);
    //     Hotel server2 = new Hotel();
    //     System.out.print(server2.tea);
    // }

    String name ="";
    String proc ="";
    int ram = 0;
    int price =0;

    public static void main(String []args)
    {
        Hotel lap1=new Hotel();

        lap1.name="dell";
        lap1.proc="i5";
        lap1.ram=4;
        lap1.price=25;
        
        System.out.println(lap1.name);
        System.out.println(lap1.proc);
        System.out.println(lap1.ram);
        System.out.println(lap1.price);
    }
}
