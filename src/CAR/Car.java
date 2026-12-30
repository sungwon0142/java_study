package CAR;

public class Car {
   private String carName;
   private int carPrice;


    public Car(String carName, int carPrice){
        if(carPrice<=0) throw new IllegalArgumentException("error");
         this.carName = carName;
         this.carPrice = carPrice;

    }

    public String getCarName() {
        return carName;
    }
    public int getCarPrice() {
        return carPrice;
    }

    public void setCarPrice(int CHprice) {
        this.carPrice = CHprice;
    }

}
