public class Form {
         protected double surface;
    public Form() {
             this.surface = 0.0;
    }
    public double calculateSurface() {
             return surface;
    }
    public double getSurface() {
             return surface;
    }
}

class Circle extends Form {
         private double radius;

    public Circle(double radius) {
             super();
             this.radius = radius; 
    }
    public double calculateSurface() {
             surface = Math.PI * radius * radius;
             return surface;
    }
}

class Rectangle extends Form {
          private double height;
          private double width;

    public Rectangle(double height, double width) {
              super();
              this.height = height;
              this.width = width;
    }
    public double calculateSurface() {
             surface = height * width;
             return surface;
    }
}
