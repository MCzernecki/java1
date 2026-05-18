package Filmik23;

public class Polimorfizm {
    public static void main(String[] args) {
        Cat cat =  new Cat();
        Bird bird = new Bird();
        Dog dog = new Dog();

        Animal[] animals = {cat, bird, dog};

        System.out.println(dog.getType());
        System.out.println(dog.getType("isanfgvinaw"));

        //System.out.println("Cat");
        //cat.talk();
        //System.out.println(cat.getNumberOfLegs());
        //cat.sleep();
        //cat.wakeUp();
        //System.out.println("---------------------------");
        //System.out.println("Bird");
        //bird.talk();
        //System.out.println(bird.getNumberOfLegs());
        //bird.sleep();
        //bird.wakeUp();

        for (Animal animal : animals) {
            getInfo(animal);
        }
    }
    public static void getInfo(Animal animal) {
        System.out.println(animal.getType());
        animal.talk();
        System.out.println(animal.getNumberOfLegs());
        animal.sleep();
        animal.wakeUp();
        System.out.println("---------------------------");
    }
}
