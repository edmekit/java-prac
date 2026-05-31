/*
First practice in Java language.
Contains the very basics of programming like variables, if else statements,
function (methods in Java case), input and output. 

will add loops to this later

*/


import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        // variables
        String name = "Ed";
        int age = 18;
        double height = 160.0;
        Scanner input = new Scanner(System.in); // scanner object

        introduce(name, age, height);

        System.out.print("\nYou next, what is your name? ");
        String uname = input.nextLine();
        System.out.print("What is your age? ");
        int uage = input.nextInt();
        System.out.print("What is your height? ");
        double uheight = input.nextDouble();

        greet(uname, uage, uheight);

        System.out.printf("%s, when's your birthmonth? ", uname);
        int ubm = input.nextInt();
        System.out.printf("How about your birthday, %s? ", uname);
        int ubd = input.nextInt();

        compbd(ubm, ubd);

        input.close();

    }
    public static void introduce(String n, int a, double h) {
        System.out.printf("\nHello, my name is %s, \nI am %d years old \nand %.2f meters tall.\n", n, a, h);
    }
    public static void greet(String n, int a, double h) {
        System.out.printf("\nHello there, %s, \nyou are %d years old \nand %.2f meters tall.\n", n, a, h);
    }
    public static void compbd(int bm, int bd) {
        int mybm = 7;
        int mybd = 11;
        if (mybd == bd && mybm == bm) {
            System.out.println("\nThat's cool, we were born on the same day!");
        } else {
            int ddiff = Math.abs(mybd - bd);
            int mdiff = Math.abs(mybm - bm);
            System.out.printf("\nWe were born %d months and %d days apart.", mdiff, ddiff);
        }
    }
}
