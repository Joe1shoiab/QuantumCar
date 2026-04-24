public class CarFactory {

    public Car createCar(EngineType type) {
        return new Car(buildEngine(type));
    }

    public void replaceEngine(Car car, EngineType type) {
        car.setEngine(buildEngine(type));
    }

    private Engine buildEngine(EngineType type) {
        switch (type) {
            case GASOLINE:
                return new GasolineEngine();
            case ELECTRONIC:
                return new ElectronicEngine();
            case MIXED_HYBRID:
                return new MixedHybridEngine();
            default:
                throw new IllegalArgumentException("Unknown engine type: " + type);
        }
    }
}
