// No.15 ファイルの存在確認
import java.io.File;

public class FileCheckPractice {
    public static void main(String[] args) {
        // 1. 確認したいファイル（test.txt）を表すFileオブジェクトを作成
        File file = new File("test.txt");

        // 2. exists()メソッドで存在確認し、結果を出力
        if (file.exists()) {
            System.out.println("ファイルは存在します。");
        } else {
            System.out.println("ファイルは存在しません。");
        }
    }
}
