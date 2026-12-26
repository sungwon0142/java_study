public class CarManager {
    private String carName_M;
    private int carPrice_M;


    public CarManager(String carName_M, int carPrice_M) {
        this.carPrice_M = carPrice_M;
        this.carName_M = carName_M;
    }

    public int getCarPrice() {
        return carPrice;
    }

    public String getCarName() {
        return carName;
    }
}
