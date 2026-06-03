import java.util.Scanner;
public class Person {
    private String name;
    private int age;
    private double height;
    private int birthmonth;
    private int birthday;


    public Person() {

    }

    public void setInfo(Scanner input) {

        System.out.print("\nYou next, what is your name? ");
        String uname = input.nextLine();
        System.out.print("What is your age? ");
        int uage = Integer.parseInt(input.nextLine());
        System.out.print("What is your height? ");
        double uheight = Double.parseDouble(input.nextLine());
        System.out.printf("%s, when's your birthmonth? ", uname);
        int ubm = Integer.parseInt(input.nextLine());
        System.out.printf("How about your birthday, %s? ", uname);
        int ubd = Integer.parseInt(input.nextLine());    

        this.name = uname;
        this.age = uage;
        this.height = uheight;
        this.birthmonth = ubm;
        this.birthday = ubd;

    }

    public void introduce() {
        System.out.printf("\nHello, my name is %s, \nI am %d years old \nand %.2f meters tall.\n", this.name, this.age, this.height);
    }

    public  void greet() {
        System.out.printf("\nHello there, %s, \nyou are %d years old \nand %.2f meters tall.\n", this.name, this.age, this.height);
    }

    public void compbd(Person you) {
        if (this.birthday == you.birthday && this.birthmonth == you.birthmonth) {
            System.out.println("\nThat's cool, we were born on the same day!");
        } else {
            int ddiff = Math.abs(this.birthday - you.birthday);
            int mdiff = Math.abs(this.birthmonth - you.birthmonth);
            System.out.printf("\nWe were born %d months and %d days apart.", mdiff, ddiff);
        }
    }
}
