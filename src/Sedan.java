public class Sedan extends Vehicle implements Automobile{
    @Override
    public void  accelerate() {
        super.speed = speed +10;
        System.out.println("Speed of car is now " + speed);
    }
    public void accelerate(int a) {
        super.speed = speed + a;
        System.out.println("Speed of car is now " + speed);
    }
    public void stop() {

    }
    public void gas() {

    }
    public void reverse() {

    }
    public void onEngine() {

    }
    public void offEngine() {

    }
}
