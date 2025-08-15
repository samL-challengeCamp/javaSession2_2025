public class Day7ReturnValues {
    public static void nameOfMethod(String name) {
        System.out.println("Hello, " + name);
    }

    public static int add(int a, int b) {
        return a + b;
    }

    public static String spongeBobCase(String enteredString) {
        String toReturn = "";

        for (char character : enteredString.toCharArray()) {
            
        }


        System.out.println();
//        code here


        return toReturn;

    }

    // 1 + 1 -> 2
    // spongeBobCase("hello") -> "HeLlO"

    public static void main(String[] args) {
        nameOfMethod("Sam");

        System.out.println(add(1, 7));
        System.out.println(spongeBobCase("Hwllo"));

//        System.out.println(spongeBobCase("Hello"));
        // program_name arg1 arg2 arg3
    }
}
