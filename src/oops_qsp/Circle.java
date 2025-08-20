package oops_qsp;

public class Circle {
    int Radius;
    float Area;

    public void area(int Radius){
        this.Radius=Radius;
        this.Area= (Radius*Radius)*3.414f;
        System.out.println(Area);
    }
}
