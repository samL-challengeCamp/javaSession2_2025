/*
Attndnce day 6:
Lucas
Emma
Bobette
 */


import java.util.Arrays;
import java.util.Comparator;

public class Day6Methods {

//    public static void cleanTeeth() {
//        putToothPasteOnToothbrush();
//        putToothBrushInMouth();
//        brushInCircles();
//    }

    public static void greetSam() {
        System.out.println("Hello, Sam!");
        System.out.println("Blah blah blah");
        System.out.println("I actually hate you, Sam!");
    }

    public static void greet(String name, int age) {
        System.out.println("Hello, " + name);
        System.out.println("I actually hate you, " + name + "!");
        System.out.println("You are " + age + " years old");
    }

    public static int find(String[] haystack, String needle) {
        for (int i = 0; i < haystack.length; ++i) {
            if (needle.equals(haystack[i])) {
                return i;
            }
        }
        return -1;
    }

//    public static void printSortedByNameAndAge(String[] names, int[] ages) {
//        String namesOriginal = Arrays.copyOf(names, names.length);
//
//        Arrays.sort(names);
//        System.out.println("Names sorted alphabetically");
//        for (String name : names) {
//            System.out.println("\t" + name);
//        }
//
//        Arrays.sort(names, Comparator.comparing(name -> Arrays.));
//    }

    // greet("Sam")
    // greet("Lucas")

    public static void main(String[] args) {
//        walkForward();
//        stop();
//        cleanTeeth();
        greet("Lucas", 11);
        greet("Sam", 20);
    }
}
