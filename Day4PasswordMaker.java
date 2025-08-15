import java.util.Scanner;

public class Day4PasswordMaker {
    public static void main(String[] args) {
        Scanner userInput = new Scanner(System.in);
        String myPassword = "sam_is_cool";

        System.out.println("What is the password?");
        String guess = userInput.nextLine();



        while (guess.equals(myPassword) == false) {
            System.out.println("Try again!");
            guess = userInput.nextLine();
        }


        System.out.println("You got it right!");
    }
}