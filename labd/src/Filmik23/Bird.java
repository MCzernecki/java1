package Filmik23;

public class Bird implements Animal {
    @Override
    public String getType() {
        return "Bird";
    }

    @Override
    public void talk() {
        System.out.println("Ćwir ćwir");
    }

    @Override
    public int getNumberOfLegs() {
        return 2;
    }
}
