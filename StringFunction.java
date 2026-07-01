interface StringFunction {
    String operate(String str);
}

public class ReverseStringLambda{
    public static void main(String[] args) {
        // Lambda expression to reverse a string
        StringFunction reverse = (s) -> {
            StringBuilder sb = new StringBuilder(s);
            return sb.reverse().toString();
        };

        // Example input
        String input = "hello";
        String output = reverse.operate(input);

        System.out.println("Original: " + input);
        System.out.println("Reversed: " + output);
    }
}
