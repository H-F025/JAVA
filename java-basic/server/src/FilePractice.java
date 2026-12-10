// 課題No.6 ファイルの読み書き
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class FilePractice {
    public static void main(String[] args) {
        String fileName = "example.txt";

        try (FileWriter writer = new FileWriter(fileName)) {
            writer.write("Hello, Java!\n");
            writer.write("This is a file example.\n");
        } catch (IOException e) {
            System.out.println("書き込み中にエラーが発生しました: " + e.getMessage());
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            // 次の行がなくなる（nullになる）まで1行ずつ読み込む
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println("読み込み中にエラーが発生しました: " + e.getMessage());
        }
    }
}
