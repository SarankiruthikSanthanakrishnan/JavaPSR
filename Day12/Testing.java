package Day12;

class Animal {
    void sound() {
        System.out.println("Animal makes a sound");
    }
}

class Lion extends Animal {
    @Override
    void sound() {
        System.out.println("Lion roars");
    }
}

public class Testing {
    public static void main(String[] args) {
        Animal a1 = new Animal();
        a1.sound();

        Animal a2 = new Lion();
        a2.sound();
    }
}
