import java.util.Scanner;

class Human {
    private String name;
    private int age;
    private String country;

    public void setInfo(String name, int age, String country) {
        this.name = name;
        this.age = age;
        this.country = country;
    }

    public void showInformation() {
        System.out.println(name + " " + age + " " + country);
    }
}

public class HumanInformation {
    public static void main(String [] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter Name:");
        String namevalue = scan.nextLine();
        System.out.println("Enter Age:");
        int agevalue = scan.nextInt();
        scan.nextLine();
        System.out.println("Country: ");
        String countryvalue = scan.nextLine();


        Human person = new Human();
        person.setInfo(namevalue, agevalue, countryvalue);
        person.showInformation();


    }
}
