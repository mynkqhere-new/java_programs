interface Behaviour {
    void move();
    void eat();
    void shutdown();
    void land();
}
class Human implements Behaviour {
    public void move() {
        System.out.println("Walking");
    }
    public void eating() {
        System.out.println("eating");
    }
    public void land() {
        System.out.println("I did purchased this land its mine i am the owner of this property");
    }
     public void shutdown() {};
  public void eat() {
        System.out.println("eating");
    }
}
class Fish implements Behaviour {
    public void move() {
        System.out.println("Swimming");
    }
    public void eat() {
        System.out.println("eating");
    }
    public void shutdown() {};
    public void land() {};
}
class Drone implements Behaviour {
    public void move() {
        System.out.println("Flying...");
    }
    public void shutdown() {
        System.out.println("Shutting down...");
    }
    public void land() {
        System.out.println("Landing right now..............");
    }
    public void eat() {};
}

public class BehaviourInterfaceDemo {
    public static void main(String [] args) {
        Human h = new Human();
        Fish f = new Fish();
        Drone d = new Drone();

        h.move();
        h.eat();
        h.land();

        f.move();
        f.eat();

        d.move();
        d.shutdown();
        d.land();

    }
}
