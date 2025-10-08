public class Main {
    public static void main(String[] args) {
        Dog dog = new Dog("Buddy", 3, "Golden Retriever");
        System.out.println("Nama : " + dog.getName());
        System.out.println("Usia: " + dog.age);
        System.out.println("Ras: " + dog.getBreed());
        dog.makeSound();

       Dog dog2 = new Dog("Max", 5, "Beagle");
       System.out.println("Nama : " + dog2.getName());
       System.out.println("Usia: " + dog2.getAge());
       System.out.println("Ras: " + dog2.getBreed());
       dog2.makeSound();
    }
    
}
