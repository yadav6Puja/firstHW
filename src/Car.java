public class Car {

    int speed;
    String brand;

    public Car(int speed, String brand) {
        this.brand = brand;
        this.speed = speed;
    }

    public void displayInfo()
    {
        System.out.println("Brand: " + brand);
        System.out.println("Speed: " + speed);

        //return false;
    }
}
