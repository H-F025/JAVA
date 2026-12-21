// 課題No.14 現在の日付と時刻
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class DateTimePractice {
    public static void main(String[] args) {
        LocalDateTime now = LocalDateTime.now();

        // フォーマット指定
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

        // フォーマットして出力
        String formattedDateTime = now.format(formatter);
        System.out.println(formattedDateTime);
    }
}
