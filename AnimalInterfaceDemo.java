interface Animal {
    void sound();
    void sleep();
}

class Dog implements Animal {
    public void sound() {
        System.out.println("woof woof");
    }
    public void sleep() {
        System.out.println("zzz");
    }
}

class Cat implements Animal {
    public void sound() {
        System.out.println("mewo");
    }
    public void sleep() {
        System.out.println("purr");
    }
}

class Cow implements Animal {
    public void sound() {
        System.out.println("mooo");
    }
    public void sleep() {
        System.out.println("zzz");
    }
}

public class AnimalInterfaceDemo {
    public static void main(String [] args) {
        Cat cat = new Cat();
        Dog dog = new Dog();
        Cow cow = new Cow();
        cat.sound();
        dog.sound();
        cow.sound();


    }
}
