public class Person {
          private String name;
          private int age;

    public Person(String name, int age) {
             this.name = name;
             this.age = age;
    }
    void display() {
           System.out.println("--------PERSON'S INFORMATIONS------------\n");
           System.out.println("The name: " + this.name);
           System.out.println("Age: " + this.age);
    }

public static void main(String [] args) {
       Person p = new Person("Yacine", 19);
       p.display();

       Student s = new Student("Yacine", 19, "04440440");
       s.display();
}}

 class Student extends Person {
          private String enrollmentNumber;

          public Student(String name, int age, String enrollmentNumber) {
                    super(name, age);
                    this.enrollmentNumber = enrollmentNumber;
          }

          public void display() {
                  super.display();
                  System.out.println("Enrollment Number: " + this.enrollmentNumber);
                  System.out.println("-----------------------------\n");
          }
}
