import java.util.Random;

public class Day2Randomness {
    public static void main(String[] args) {
        Random randomNumberGenerator = new Random();

        // Random number from 1 to (21 - 1), aka 1 to 20
        int myRandomNumber = randomNumberGenerator.nextInt(1, 21);

        System.out.println("You rolled a " + myRandomNumber);


    }
}
