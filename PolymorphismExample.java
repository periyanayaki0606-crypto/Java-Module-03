class PolyAnimal {

    void sound() {
        System.out.println("Animal makes sound");
    }
}

class PolyDog extends PolyAnimal {

    @Override
    void sound() {
        System.out.println("Dog barks");
    }
}

class PolyCat extends PolyAnimal {

    @Override
    void sound() {
        System.out.println("Cat meows");
    }
}

public class PolymorphismExample {

    public static void main(String[] args) {

        PolyAnimal a;

        a = new PolyDog();
        a.sound();

        a = new PolyCat();
        a.sound();
    }
}
