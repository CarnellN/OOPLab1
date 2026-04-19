public class Bus extends Vehicle{
    @Override
    void accelerate() {
        super.speed = speed +5;
        System.out.println("Speed of bus is now " + speed);
    }
    void stop() {

    }
    void gas() {

    }
}
