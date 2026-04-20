package LooseCoupling;

interface Engine{
    void start();
}

class PetrolEngine implements Engine {
    public void start() {
        System.out.println("Petrol Engine!");
    }
}

 class DieselEngine implements Engine{
     public void start()
     {
         System.out.println("Diesel Engine!");
     }
 }


 class Car
 {
     Engine engine;
     Car(Engine engine){
         this.engine=engine;
     }
     public void drive(){
         engine.start();
     }
 }
public class Main {
   public static void main(String[] args)
   {
       Engine engine=new PetrolEngine();// dependency injected
       Engine engine1=new DieselEngine();// dependency injected
       Car car = new Car(engine1);
       Car car1 = new Car(engine);
       car.drive();
       car1.drive();

   }

}
