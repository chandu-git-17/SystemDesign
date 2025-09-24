package practise;
import practise.ElectricCar;
import practise.Car;
import practise.Vehicle;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String brand = sc.nextLine();
        String model = sc.nextLine();
        int year = sc.nextInt();
        sc.nextLine(); // clear newline
        String fuelType = sc.nextLine();
        int batteryCapacity = sc.nextInt();

        ElectricCar electricCar = new ElectricCar(brand, model, year, fuelType, batteryCapacity);
        electricCar.display();
        Car car = new Car(brand, model, year, fuelType);
        car.display();
        Vehicle vehicle = new Vehicle(brand, model, year);
        vehicle.display();
    }
}
