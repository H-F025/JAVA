// No.9 スタック操作
import java.util.Stack;

public class StackPractice {
    public static void main(String[] args) {
        // 1. Stackの作成
        Stack<Integer> stack = new Stack<>();

        // 2. 要素の追加
        stack.push(1);
        stack.push(2);
        stack.push(3);
        stack.push(4);
        stack.push(5);

        // 3. スタックが空になるまで上から取り出して出力（popメソッド）
        while (!stack.isEmpty()) {
            int value = stack.pop();
            System.out.println(value);
        }
    }
}
