// 課題No.8 コレクション（HashMap）の操作
import java.util.HashMap;

public class HashMapPractice {
    public static void main(String[] args) {
        HashMap<String, String> dictionary = new HashMap<>();

        dictionary.put("Java", "プログラミング言語");
        dictionary.put("Spring", "フレームワーク");
        dictionary.put("JUnit", "テストツール");

        // ループ処理でキーと値を1つずつ出力（keySetを使う方法）
        for (String key : dictionary.keySet()) {
            String value = dictionary.get(key);
            System.out.println(key + " : " + value);
        }
    }
}

