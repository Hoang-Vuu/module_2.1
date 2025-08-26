package PACKAGE_NAME;

public class CarDriver {
    public static void main(String[] args) {
        Car myCar = new Car("Toyota Corolla");
        myCar.fillTank();

        for (int i = 0; i < 6; i++) {
            myCar.accelerate();
            System.out.println(myCar.getTypeName() + ": speed is " + myCar.getSpeed() + " km/h");
        }

        while (myCar.getSpeed() > 0) {
            myCar.decelerate(15);
            System.out.println(myCar.getTypeName() + ": speed is " + myCar.getSpeed() + " km/h");
        }

        System.out.println();

        Car sportsCar = new Car("Porsche 911", 80, 50);
        System.out.println(sportsCar.getTypeName() + " created with speed "
                + sportsCar.getSpeed() + " km/h and fuel level "
                + sportsCar.getGasolineLevel());
    }
}
