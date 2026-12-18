public class Car {
   private String carName;
   private int carPrice;


    public Car(String carName, int carPrice){
        if(carPrice<=0) throw new IllegalArgumentException("error");
         this.carName = carName;
         this.carPrice = carPrice;

    }

    public void setCarPrice(int carPrice) {
        if(carPrice<=0) throw new IllegalArgumentException("error");
        this.carPrice = carPrice;
    }

    public int getCarPrice() {
        return carPrice;
    }

    public String getCarName() {
        return carName;
    }
//
//    public void showInfo() {
//        System.out.println("자동차 명: "+carName+"\n"+"자동차 가격: "+carPrice);
//    }

}
