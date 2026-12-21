// 課題No.13 ラムダ式
import java.util.function.BiFunction;

public class LambdaPractice {
    public static void main(String[] args) {
        BiFunction<Integer, Integer, Integer> multiply = (a, b) -> a * b;

        int result = multiply.apply(10, 4);

        System.out.println(result);
    }
}
