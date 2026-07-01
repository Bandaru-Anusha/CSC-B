import java.util.function.Supplier;

public class Demo {
    public static void main(String[] args) {
        Supplier<Double> pi = () -> 22 / 7.0;
        System.out.println("The value of pi: " + pi.get());
    }
}
