import java.util.Scanner;

public class StringReverse {
  public static void main(String[] args) {
    // No.3 文字列の逆順
    Scanner scanner = new Scanner(System.in);
    System.out.print("文字を入力してください: ");

    String input = scanner.nextLine();
    StringBuilder sb = new StringBuilder(input);
    String reversed = sb.reverse().toString();

    System.out.println(reversed);

    scanner.close();
  }
}
