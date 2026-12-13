class MethodOverridingVehicle {

    void start() {
        System.out.println("Vehicle Starts");
    }
}

class Car extends MethodOverridingVehicle {

    @Override
    void start() {
        System.out.println("Car Starts with Push Button");
    }

    public static void main(String[] args) {

        Car c = new Car();

        c.start();
    }
}