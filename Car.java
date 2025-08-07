public class Car {
    String brand;
    String color;
    int speed;


    void setCarDetails(String b, String c, int s) {
        brand = b;
        color = c;
        speed = s;
    }

    void displayDetails() {
        System.out.println("Car Brand: " + brand);
        System.out.println("Car Color: " + color);
        System.out.println("Car Speed: " + speed + " km/h");
        System.out.println("----------------------------");
    }

    public static void main(String[] args) {
        Car car1 = new Car();

        car1.setCarDetails("Toyota", "Red", 120);
        car1.displayDetails();
        Car car2 = new Car();
        car2.setCarDetails("Honda", "Blue", 150);
        car2.displayDetails();
    }
}
