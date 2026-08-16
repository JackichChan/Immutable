public class Main {
    public static void main(String[] args) {
        Engine engine = new Engine(150);

        Car car = new Car("Niva", 2000, engine);
        System.out.println(car.getEngine().getPower());

        engine.setPower(500);

        System.out.println(car.getEngine().getPower());

        Engine engineFromCar = car.getEngine();
        engineFromCar.setPower(1500);
        System.out.println(car.getEngine().getPower());
    }
}