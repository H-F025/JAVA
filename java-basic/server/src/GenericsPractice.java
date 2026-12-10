// 課題No.20 ジェネリクスの利用
class Box<T> { // T は汎用的な型パラメータ（Typeの略）
    private T value;

    public void set(T value) {
        this.value = value;
    }

    public T get() {
        return value;
    }
}

public class GenericsPractice {
    public static void main(String[] args) {
        // 文字列専用のBoxを生成して値をセット・出力
        Box<String> stringBox = new Box<>();
        stringBox.set("Hello");
        System.out.println("文字列: " + stringBox.get());

        // 整数専用のBoxを生成して値をセット・出力
        Box<Integer> intBox = new Box<>();
        intBox.set(100);
        System.out.println("整数: " + intBox.get());
    }
}
