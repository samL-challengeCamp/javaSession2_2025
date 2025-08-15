import java.util.Scanner;

public class Day4IfStatements {

    public static void main(String[] args) {
        boolean yes = true;
        boolean no = false;

        boolean samIsHappy = true;
        boolean samIsTeaching = true;
        boolean charlieIsTheOfficialTeacher = false;

        System.out.println(samIsHappy);
        System.out.println(charlieIsTheOfficialTeacher);
        System.out.println(true);

        int myNum = 5;

        System.out.println(5 == myNum);

        System.out.println("String compare");
        System.out.println("Hello" == "Hello");
        System.out.println("Hello" == "Hi");

        System.out.println("enter Passowrd:");
        Scanner userInput = new Scanner(System.in);
        String guess = userInput.nextLine();
        System.out.println(guess.equals("banana split"));

        System.out.println(5 == 5 && 3 == 4);
        System.out.println(5 == 5 && "Hello".equals("Hello"));

//        if (guess.equals("banana split"))

    }
}
