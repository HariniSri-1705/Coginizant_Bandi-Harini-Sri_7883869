class Car {

    String make;
    String model;
    int year;

    Car(String make, String model, int year) {
        this.make = make;
        this.model = model;
        this.year = year;
    }

    void displayDetails() {
        System.out.println(make + " " + model + " " + year);
    }
}

public class Exercise17{
    public static void main(String[] args) {

        Car c1 = new Car("Toyota", "Camry", 2024);
        c1.displayDetails();
    }
}