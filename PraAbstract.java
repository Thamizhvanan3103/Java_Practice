abstract class vehicle{

    abstract void speed();

    void brand()
    {
        System.out.println("xyz Brand");
    }
    
}

class Bike extends vehicle{

    void speed()
    {
        System.out.println("35km/hr");
    }
}

public class PraAbstract {
    public static void main(String[] args) {
        
    }
}
