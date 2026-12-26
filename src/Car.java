public class Car {
   private String carName;
   private int carPrice;


    public Car(String carName, int carPrice){
        if(carPrice<=0) throw new IllegalArgumentException("error");
         this.carName = carName;
         this.carPrice = carPrice;

    }

    CarManager CM = new CarManager(carName, carPrice);

//
//    public void showInfo() {
//        System.out.println("자동차 명: "+carName+"\n"+"자동차 가격: "+carPrice);
//    }

}
