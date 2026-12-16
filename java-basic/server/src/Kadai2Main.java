import java.util.Scanner;

public class Kadai2Main {
  // 課題No.1 メソッドのオーバーロード
  public static void main(String[] args) {
    CalculatePractice calc = new CalculatePractice();

    System.out.println(calc.calculate(5));
    System.out.println(calc.calculate(3, 4));

    // 課題No.2 文字列操作
    Scanner scanner = new Scanner(System.in);
    System.out.print("英語を入力してください");

    String input = scanner.nextLine();
    String upper  = input.toUpperCase();
    System.out.println(upper);

    scanner.close();
  }
}
