import java.util.Arrays;
import java.util.Scanner;

public class Day6Chat {

    public static void sayHi(String name) {
        System.out.println("Hi, " + name + "!");
    }


    public static void main(String[] args) {
        Scanner myScanner = new Scanner(System.in);

        System.out.println("Enter your three best friends");
        String[] threeFriends = {myScanner.nextLine(), myScanner.nextLine(), myScanner.nextLine()};

        Arrays.sort(threeFriends);

        System.out.println("Your best friends in alphabetical order are:");
        for (String friend : threeFriends) {
            System.out.println(friend);
        }


    }


}
