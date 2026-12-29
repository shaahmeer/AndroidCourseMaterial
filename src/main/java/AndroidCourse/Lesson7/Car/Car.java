package AndroidCourse.Lesson7.Car;

public class Car {
    String brand = "";
    int number;
    int fuel;
    int mileage =0;
    int maxfuel = 0;


    Car(String brand, int number, int fuel) {
        this.brand = brand;
        this.number = number;
        this.fuel = fuel;

    }
    public void drive(int km){
        int needfuel = km/10;
        if (needfuel >fuel){
            System.out.println("fuel is not enough");
            return;
        }
        fuel -= needfuel;
         mileage += km;


    }

    public static void main(String[] args){

        Car car1 = new Car("BMW",000-23451-00,60);
        if(car1.fuel < 10){
            System.out.println("you cant drive");
        }else{
            System.out.println("you can drive ");
        }

    }
}
