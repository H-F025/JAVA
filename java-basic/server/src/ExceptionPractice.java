// 課題No.5 カスタム例外の作成
class InvalidAgeException extends Exception {
    public InvalidAgeException(String message) {
        super(message);
    }
}

public class ExceptionPractice {
    public static void checkAge(int age) throws InvalidAgeException {
        if (age < 18) {
            throw new InvalidAgeException("18歳未満はアクセスできません！入力された年齢: " + age + "歳");
        }
        System.out.println("アクセスが許可されました！");
    }
    public static void main(String[] args) {
        try {
            checkAge(15);
        } catch (InvalidAgeException e) {
            System.out.println("エラー発生：" + e.getMessage());
        }
    }
}
