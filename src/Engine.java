public class Engine {

    private int power;

    public Engine(int power) {
        this.power = power;
    }

    public Engine(Engine engine) {
        this.power = engine.power;
    }

    public int getPower() {
        return power;
    }

    public void setPower(int power) {
        this.power = power;
    }

}
