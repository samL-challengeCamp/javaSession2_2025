









public class Day5ForLoops {

    public static void main(String[] args) {

//        {
//            int i = 0;
//            while (i < 50) {
//                System.out.println(i);
//                ++i;
//            }
//        }

        System.out.println(Long.MAX_VALUE);

//        for (long i = 0; i < Long.MAX_VALUE; ++i) {
//            System.out.println(Long.toBinaryString(i));
//        }
//
        String[] myStrings = {"Skibidi", "Toilet", "Is", "Da", "BEST"};

        for (int currentStringIndex = 0; currentStringIndex < myStrings.length; ++currentStringIndex) {
            String currentString = myStrings[currentStringIndex];
            System.out.println(currentString);
        }

        System.out.println(Long.toBinaryString(Long.MAX_VALUE).length());

        System.out.println(20 * Math.pow(2, 41) / 60 / 24 / 365 / 1000000);


        for (String currentString : myStrings) {
            System.out.println(currentString);
        }

    }

}
