package practise;

public class Vehicle {
    protected String brand;
    protected String model;
    protected int year;

    public Vehicle(String brand, String model, int year) {
        this.brand = brand;
        this.model = model;
        this.year = year;
    }
    Vehicle(){

    }

    public void display() {
        System.out.println(brand);
        System.out.println(model);
        System.out.println(year);
    }

    public static void main(String[] args) {
        new Vehicle().display();
    }
}
