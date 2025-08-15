import java.util.Scanner;
import java.awt.Robot;

/*
Once upon a time, there was a [ADJECTIVE=a] [NOUN=n]. It liked to play with its [NOUN]
It also had a [BODY PART] that it was very proud of.
The [a] [n] was very happy in its [PLACE]

 */

public class Day3MadLibs {
    public static void main(String[] args) {
        Scanner userInput = new Scanner(System.in);

        System.out.println("Enter an adjective:");
        String adjectiveOfMainCharacter = userInput.nextLine();

        System.out.println("Enter a noun:");
        String nounOfMainCharacter = userInput.nextLine();

        System.out.println("Enter a noun:");
        String thingThatTheMainCharacterLikesToPlayWith = userInput.nextLine();

        System.out.println("Enter a body part:");
        String bodyPart = userInput.nextLine();

        System.out.println("Enter a place:");
        String place = userInput.nextLine();


        System.out.println("Once upon a time, there was a(n) " + adjectiveOfMainCharacter + " " + nounOfMainCharacter + ".");
        System.out.println("It liked to play with its " + thingThatTheMainCharacterLikesToPlayWith + ".");
        System.out.println("It also had a " + bodyPart + " that it was very proud of");
        System.out.println("The " + adjectiveOfMainCharacter + " " + nounOfMainCharacter + " was very happy in " + place);

    }
}
