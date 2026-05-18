package Filmik23;

public class Dog implements Animal, Mammal {
    @Override
    public String getType() {
        return "Dog";
    }

    public String getType(String text) {
        return getType()+ " " + text;
    }

    @Override
    public void talk() {
        System.out.println("Hau hau");
    }

    @Override
    public int getNumberOfLegs() {
        return 4;
    }

    @Override
    public void sleep() {
        System.out.println("Dog sleeping");
    }

    @Override
    public void wakeUp(){
        System.out.println("Dog waking up");
    }
}
