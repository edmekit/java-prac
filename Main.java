/*
First practice in Java language.
Contains the very basics of programming like variables, if else statements,
function (methods in Java case), input and output. 

will add loops to this later

Check out the person class for documentation of the methods used here

*/

import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        // variables
        Person me = new Person(); // creating a new object of Person class
        Person you = new Person(); // creating a new object of Person class
        Scanner input = new Scanner(System.in);

        me.setInfo(input); // setting my information
        me.introduce(); // introducing myself

        // getting ur info and greet u
        you.setInfo(input);
        you.greet();

        me.compbd(you); // comparing birthdates

        input.close(); 

    }
}
