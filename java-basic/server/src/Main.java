import java.util.Arrays;
public class Main {
  public static void main(String[] args) {
    // No.1
    String test1 = "hoge";
      System.out.println(test1);

    // No.2
    int test2 = 69;
      System.out.println(test2);

    // No.3
    boolean test3 = false;
      System.out.println(test3);

    // No.4
    double test4;
      test4 = 1;
      System.out.println(test4);

    // No.5
    String test5 = null;
      System.out.println(test5);

    // No.6
    String[] test6 = {"田中", "佐藤", "久保田", "鈴木", "河本"};
      System.out.println(Arrays.toString(test6));

    // No.7
    Person person = new Person(1, "佐藤", 30);
    person.info();

    greet("久保田");
    int result = add(1, 2);
    System.out.println(result);
    String answer = concat("Hello,", "JAVA!");
    System.out.println(answer);
    checkAge(20);

    // 配列を使った操作
    // No.1
    int[] num = {10, 20, 30, 40, 50};

    for(int num1 : num) {
      System.out.println(num1);
    }

    // No.2
    int[] num2 = {1, 2, 3, 4, 5};
    int sum = 0;

    for(int num3 : num2) {
      sum += num3;
    }
    System.out.println(sum);

    // No.3
    int[] num4 = {3, 5, 7, 2, 8};
    int max = num4[0];

    for(int num5 : num4) {
      if(num5 > max) {
        max = num5;
      }
    }
    System.out.println(max);

    // No.4
    int[][] matrix = {
      {1, 2, 3},
      {4, 5, 6},
      {7, 8, 9}
    };

    for(int[] row : matrix) {
      for(int num6 : row) {
        System.out.print(num6 + " ");
      }
      System.out.println();
    }
    // クラスとオブジェクト
    // No.4
    Car car = new Car("トヨタ", 100);
    car.drive();

    // ループと条件分岐
    // No.1
    for(int i = 1; i <= 20; i++) {
      if(i % 2 == 0) {
        System.out.println(i);
      }
    }

    // No.2
    for(int j = 1; j <= 30; j++) {
      if(j % 3 == 0 && j % 5 == 0) {
        System.out.println("FizzBuzz");
      } else if(j % 3 == 0) {
        System.out.println("Fizz");
      } else if(j % 5 == 0) {
        System.out.println("Buzz");
      } else {
        System.out.println(j);
      }
    }

    // No.3
    int[] numbers = {5, 10, 15, 20};

    for(int n = numbers.length - 1; n >= 0; n--) {
      System.out.println(numbers[n]);
    }

    // 例外処理
    int[] numbers1 = {1, 2, 3};

    try {
      System.out.println(numbers1[3]);
    } catch(ArrayIndexOutOfBoundsException e) {
      System.out.println("範囲外のアクセスです");
    }
  }

  // メソッド(関数を作ってみよう)
  // No.1
  public static void greet(){

  }
  // No.2
  public static void greet(String name){
    System.out.println(name);
  }
  // No.3
  public static int add(int a, int b){
    return a + b;
  }
  // No.4
  public static String concat(String str1, String str2){
    return str1 + str2;
  }
  // No.5
  public static void checkAge(int age){
    if(age < 20) {
      System.out.println("未成年");
    } else {
      System.out.println("成人");
    }
  }
}