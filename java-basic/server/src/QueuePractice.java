// No.10 キューの操作
import java.util.LinkedList;
import java.util.Queue;

public class QueuePractice {
    public static void main(String[] args) {
        // 1. Queueの作成（LinkedListを使用）
        Queue<String> queue = new LinkedList<>();

        // 2. 要素の追加（offerメソッドで順番に並べる）
        queue.offer("A");
        queue.offer("B");
        queue.offer("C");
        queue.offer("D");
        queue.offer("E");

        // 3. キューが空になるまで先頭から順に取り出して出力（pollメソッド）
        while (!queue.isEmpty()) {
            String data = queue.poll();
            System.out.println(data);
        }
    }
}
