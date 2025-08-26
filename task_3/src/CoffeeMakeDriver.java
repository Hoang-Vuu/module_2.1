package PACKAGE_NAME;

public class CoffeeMakeDriver {
    public static void main(String[] args) {
        CoffeeMaker myCoffeeMaker = new CoffeeMaker();

        myCoffeeMaker.pressOnOff();
        if (myCoffeeMaker.isOn()) {
            System.out.println("Coffee maker is on");
        }

        myCoffeeMaker.setCoffeeType("espresso");
        System.out.println("Coffee type is " + myCoffeeMaker.getCoffeeType());

        myCoffeeMaker.setCoffeeAmount(50);
        System.out.println("Coffee amount is " + myCoffeeMaker.getCoffeeAmount() + " ml");

        myCoffeeMaker.pressOnOff();
        if (!myCoffeeMaker.isOn()) {
            System.out.println("Coffee maker is off");
        }
    }
}
