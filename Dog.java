public class Dog {
          String name;
          String breed;
public Dog(String name, String breed) {
             this.name = name;
             this.breed = breed;
}
public void setName(String name) {
         this.name = name;
}
public void setBreed(String breed) {
         this.breed = breed;
}
void display() {
        System.out.println("\n");
        System.out.println("---- THE DOG'S INFORMATIONS: ----");
        System.out.println("Name: " + name);
        System.out.println("Breed: " + breed);
        System.out.println("\n");
}

public static void main(String[] args) {
          Dog d1 = new Dog("Jack", "Bulldog");
          d1.display();

          Dog d2 = new Dog("Steve", "Golden Retriever");
          d2.display();
}
  }

