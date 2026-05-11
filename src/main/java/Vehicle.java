public class Vehicle {
    public static void main(String[] args) {
        String color;
        int numberOfPassengers;
        int cargoCapacity;
        int fuelCapacity;

        Moped slowRide = new Moped();
        slowRide.setColor("Red");
        slowRide.setFuelCapacity(5);







        Car slowRide = new Car();
        slowRide.setColor("Blue");
        slowRide.setFuelCapacity(10);

        SemiTruck slowRide = new SemiTruck();
        slowRide.setColor("Green");
        slowRide.setFuelCapacity(120);

        Hovercraft slowGlide = new Hovercraft();
        slowGlide.setColor("Orange");
        slowGlide.setFuelCapacity(15);


    }
}
