package CAR;

public class Main {
    public static void main(String[] args) {
        Car car = new Car("현대", 3000);
        CarManager manager = new CarManager();
        manager.changePrice(car, 5000);
        System.out.println(car.getCarName() + car.getCarPrice());
    }

}