public class Main {

    public static void main(String[] args) {
        CarFactory factory = new CarFactory();

        System.out.println("=== Gasoline Car ===");
        Car gasCar = factory.createCar(EngineType.GASOLINE);
        runBasicCycle(gasCar);

        System.out.println();
        System.out.println("=== Electronic Car ===");
        Car electricCar = factory.createCar(EngineType.ELECTRONIC);
        runBasicCycle(electricCar);

        System.out.println();
        System.out.println("=== Hybrid Car ===");
        Car hybridCar = factory.createCar(EngineType.MIXED_HYBRID);
        MixedHybridEngine hybrid = (MixedHybridEngine) hybridCar.getEngine();
        hybridCar.start();
        for (int i = 0; i < 4; i++) {
            hybridCar.accelerate();
            printHybridState(hybridCar, hybrid);
        }
        for (int i = 0; i < 4; i++) {
            hybridCar.brake();
            printHybridState(hybridCar, hybrid);
        }
        hybridCar.stop();

        System.out.println();
        System.out.println("=== Replace Hybrid's Engine With Gasoline ===");
        factory.replaceEngine(hybridCar, EngineType.GASOLINE);
        System.out.println("Engine is now: " + hybridCar.getEngine().getClass().getSimpleName());
        hybridCar.start();
        hybridCar.accelerate();
        System.out.println("Engine internal speed: " + hybridCar.getEngine().getSpeed());
        hybridCar.brake();
        hybridCar.stop();

        System.out.println();
        System.out.println("=== Edge Cases ===");
        Car edge = factory.createCar(EngineType.GASOLINE);
        edge.stop();
        edge.accelerate();
        edge.start();
        for (int i = 0; i < 12; i++) {
            edge.accelerate();
        }
        edge.stop();
        for (int i = 0; i < 12; i++) {
            edge.brake();
        }
        edge.stop();
    }

    private static void runBasicCycle(Car car) {
        car.start();
        car.accelerate();
        car.accelerate();
        car.accelerate();
        System.out.println("Engine internal speed: " + car.getEngine().getSpeed());
        car.brake();
        car.brake();
        car.brake();
        car.stop();
    }

    private static void printHybridState(Car car, MixedHybridEngine hybrid) {
        System.out.println("  car=" + car.getSpeed()
                + " | hybrid=" + hybrid.getSpeed()
                + " | electric=" + hybrid.getElectricSpeed()
                + " | gas=" + hybrid.getGasSpeed());
    }
}
