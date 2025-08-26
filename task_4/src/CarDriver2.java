package PACKAGE_NAME;

public class CarDriver2 {
    public static void main(String[] args) {
        Car2 myCar;

        myCar = new Car2("Toyota Corolla");
        myCar.fillTank();

        for (int i = 0; i < 6; i++) {
            myCar.accelerate();
            System.out.println(myCar.getTypeName() + ": speed is " + myCar.getSpeed() + " km/h");
        }

        while (myCar.getSpeed() > 0) {
            myCar.decelerate(15);
            System.out.println(myCar.getTypeName() + ": speed is " + myCar.getSpeed() + " km/h");
        }

        System.out.println("\n--- Testing Cruise Control ---");

        if (!myCar.setCruiseSpeed(20)) {
            System.out.println("Cruise speed 20 km/h is not allowed.");
        }

        if (myCar.setCruiseSpeed(90)) {
            if (myCar.turnCruiseOn()) {
                System.out.println("Cruise control is ON at " + myCar.getCruiseSpeed() + " km/h");
                System.out.println("Current speed: " + myCar.getSpeed() + " km/h");
            } else {
                System.out.println("Cruise control could not be activated.");
            }
        }

        myCar.turnCruiseOff();
        System.out.println("Cruise control is OFF. Current speed: " + myCar.getSpeed() + " km/h");
    }
}
