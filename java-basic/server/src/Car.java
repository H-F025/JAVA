public class Car {
  // No.1
  String brand;
  int speed;

  // No.2
  public void drive() {
    System.out.println(this.brand + "車が走り出しました");
  }

  // No.3
  public Car(String brand, int speed) {
    this.brand = brand;
    this.speed = speed;
  }
}
