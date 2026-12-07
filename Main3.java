class Dog { 
    public void speak() {   
        System.out.println("Woof!");
    }
}

public class Main3 {    
    public static void main(String [] args) {
        Dog animal = new Dog()
        {   
            public void speak() {   
                System.out.println("meow...");
            }
        };
        animal.speak();

    }
}