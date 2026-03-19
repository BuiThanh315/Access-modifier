public class Circle {
    private double radius = 1.0;
    private String color = "red";

    Circle(){}

    Circle(double r, String c){
        this.radius = r;
        this.color = c;
    }

    protected double getRadius(){
        return this.radius;
    }
    double getArea(){
        return 3.14*Math.pow(this.radius,2);
    }
}
