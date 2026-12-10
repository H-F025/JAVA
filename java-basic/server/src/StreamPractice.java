// No.11 ストリームの使用
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StreamPractice {
    public static void main(String[] args) {
        // 元となるリストを作成
        List<Integer> numbers = Arrays.asList(3, 5, 7, 2, 8);

        // Stream APIを使ってすべての要素を2倍に変換し、新しいリストにまとめる
        List<Integer> doubledNumbers = numbers.stream()
                .map(n -> n * 2)
                .collect(Collectors.toList());

        // 結果を出力
        System.out.println(doubledNumbers);
    }
}
