public class ElectronicEngine implements Engine {
    private int speed;

    public void increase() {
        speed++;
    }

    public void decrease() {
        speed--;
    }

    public int getSpeed() {
        return speed;
    }
}
