public class mobile {

    void iphone() {
        System.out.println("this is i phone");
        oppo();
        vivo();
    }
    void oppo() {
        System.out.println("i am oppo");
    }
    void vivo() {
        System.out.println("i am vivo");
    }
    public static void main(String[] args) {
        mobile obj1 = new mobile();
        obj1.iphone();
    }
}
