// 課題No.9 スタック操作
import java.util.Stack;

public class StackPractice {
    public static void main(String[] args) {
        Stack<Integer> stack = new Stack<>();

        stack.push(1);
        stack.push(2);
        stack.push(3);
        stack.push(4);
        stack.push(5);

        // スタックが空になるまで上から取り出して出力（popメソッド）
        while (!stack.isEmpty()) {
            int value = stack.pop();
            System.out.println(value);
        }
    }
}
