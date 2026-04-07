class Animal {
    String name;
    int age;

    void makesound() {
        System.out.println("Animal Makes Sound");
    }
}

class Dog extends Animal {
    String breed;

    void makesound() {
        System.out.println("Dog Barks");
    }

    void fetching() {
        System.out.println("Dog is fetching");
    }
}

class cat extends Animal{
    String color;
    @Override
    void makesound() {
        System.out.println("Cat meows");
    }
    
    void climb()
    {
        System.out.println("Cat is Climbing");
    }
}

public class MainClass {

    public static void main(String[] args) {
        Animal a1 = new Animal();
        a1.name = "xyz";
        a1.age = 5;
        a1.makesound();

        Dog b1 = new Dog();
        b1.name = "jimmy";
        b1.age = 11;
        b1.makesound();
        b1.fetching();
        System.out.println(b1.name);

        cat c1 = new cat();
        c1.makesound();
        c1.climb();
    }
}
