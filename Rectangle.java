public class Rectangle {
          double width;
          double height;
          double area;
          double permiter;
    public Rectangle(double width, double height) {
              this.width = width;
              this.height = height;
    }
void calculateArea() {
        area = height * width;
}
void calculatePermiter() {
        permiter = (height + width)*2;
}
void display() {
        System.out.println("The area: " + area);
        System.out.println("The permiter: " + permiter);
}

public static void main(String[] args) {
          Rectangle r = new Rectangle(70.3, 31.5);
          r.calculateArea();
          r.calculatePermiter();
          r.display();
}
  }
