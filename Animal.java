class shelter {
    void breed() {
        System.out.println("Animal: Cat");
    }
}

class Cat extends shelter {
    void sound() {
        System.out.println("Sounds: Meowww");
    }
}

class Food extends Cat {
    void eats() {
        System.out.println("Eats: Fish");
    }
}

public class Animal {
    public static void main(String[] args) {
        Food c = new Food();
        c.breed();
        c.sound();
        c.eats();
    }
}