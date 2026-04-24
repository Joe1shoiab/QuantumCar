public class MixedHybridEngine implements Engine {
    private int speed;
    private final GasolineEngine gas = new GasolineEngine();
    private final ElectronicEngine electric = new ElectronicEngine();

    public void increase() {
        speed++;
        if (speed < 50) {
            electric.increase();
        } else {
            gas.increase();
        }
    }

    public void decrease() {
        speed--;
        if (speed < 50) {
            electric.decrease();
        } else {
            gas.decrease();
        }
    }

    public int getSpeed() {
        return speed;
    }

    public int getGasSpeed() {
        return gas.getSpeed();
    }

    public int getElectricSpeed() {
        return electric.getSpeed();
    }
}
