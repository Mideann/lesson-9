interface Vehicle
{
    Void changeGear(int a);
    Void speedUp(int a);
    Void applyBrakes(int a);
}
class Bicycle implements Vehicle
{
    int speed;
    int gear;

    @Override
    public Void changeGear(int newGear) {
        gear = newGear;
        return null;
    }

    @Override
    public Void speedUp(int increment) {
        speed += increment;
        return null;
    }

    @Override
    public Void applyBrakes(int decrement) {
        speed -= decrement;
        return null;
    }

    public void printStates() {
        System.out.println("speed: " + speed + " gear: " + gear);
    }
}
class car implements Vehicle
{
    int speed;
    int gear;

    @Override
    public Void changeGear(int newGear) {
        gear = newGear;
        return null;
    }

    @Override
    public Void speedUp(int increment) {
        speed += increment;
        return null;
    }

    @Override
    public Void applyBrakes(int decrement) {
        speed -= decrement;
        return null;
    }

    public void printStates() {
        System.out.println("speed: " + speed + " gear: " + gear);
    }
}
    class Main
    {
        public static void main(String arg[])
        {
            Bicycle bicycle = new Bicycle();
            bicycle.changeGear(2);
            bicycle.speedUp(3);
            bicycle.applyBrakes(1);
            System.out.println("Bicycle present state :");
            bicycle.printStates();

            car car = new car();
            car.changeGear(1);
            car.speedUp(4);
            car.applyBrakes(3);
            System.out.println("car present state :");
            car.printStates();
        }
    }