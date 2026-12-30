package CAR;

public class CarManager {


    public void changePrice(Car car, int price) {
        if(price<=0) throw new IllegalArgumentException("error");
        car.setCarPrice(price);
    }

    public void showCarInfo(Car car) {
        car.getCarName();
        car.getCarPrice();
    }


}
