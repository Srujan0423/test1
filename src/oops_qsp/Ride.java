package oops_qsp;

 class Bike {

    public String Brand;
    private double BikeSpeed;
    public double mileage;

    public Bike(String Brand, double Bikespeed, double mileage){
        this.BikeSpeed=Bikespeed;
        this.Brand=Brand;
        this.mileage=mileage;
    }
    public void set_Topspeed(double Topspeed){
        if(Topspeed>0 && Topspeed<220){
            this.BikeSpeed=Topspeed;

            System.out.println(Topspeed);
        }
        else {
            System.out.println(this.BikeSpeed=199.0);
            System.out.println("please set speed greater than 0 and less 200");
        }
    }
    public void display(){
        System.out.println("Bikebrand"+ Brand +" Bikespeed- "+ BikeSpeed + "Bikemileage -"+ mileage);
    }
}

public class Ride{

    public static void main(String[] args) {
        Bike a=new Bike("yamaha",30, 220);
        a.set_Topspeed(220);
    }

}