public class Car {
    private static final int MAX_SPEED = 200;
    private static final int STEP = 20;

    private Engine engine;
    private int speed;
    private boolean running;

    public Car(Engine engine) {
        this.engine = engine;
    }

    public void start() {
        if (running) {
            System.out.println("Car is already running.");
            return;
        }
        speed = 0;
        running = true;
        System.out.println("Car started. Speed: " + speed);
    }

    public void stop() {
        if (!running) {
            System.out.println("Car is already stopped.");
            return;
        }
        if (speed != 0) {
            System.out.println("Cannot stop: speed must be 0 first (current: " + speed + ").");
            return;
        }
        running = false;
        System.out.println("Car stopped.");
    }

    public void accelerate() {
        if (!running) {
            System.out.println("Cannot accelerate: car is not running.");
            return;
        }
        if (speed >= MAX_SPEED) {
            System.out.println("Already at max speed (" + MAX_SPEED + " km/h).");
            return;
        }
        int target = Math.min(speed + STEP, MAX_SPEED);
        while (speed < target) {
            speed++;
            engine.increase();
        }
        System.out.println("Accelerated. Speed: " + speed);
    }

    public void brake() {
        if (!running) {
            System.out.println("Cannot brake: car is not running.");
            return;
        }
        if (speed == 0) {
            System.out.println("Already at 0 km/h.");
            return;
        }
        int target = Math.max(speed - STEP, 0);
        while (speed > target) {
            speed--;
            engine.decrease();
        }
        System.out.println("Braked. Speed: " + speed);
    }

    public void setEngine(Engine engine) {
        this.engine = engine;
    }

    public Engine getEngine() {
        return engine;
    }

    public int getSpeed() {
        return speed;
    }
}
