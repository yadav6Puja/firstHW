 class Circle extends Shape{
    double radius;
    double pi = 3.14;

   public Circle(double radius)
   {
       this.radius = radius;
   }

    @Override
    double area() {
        return pi * radius * radius;
    }
}
