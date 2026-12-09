class Car {
 String brand;double mileage;static int wheels=4;
 Car(String b,double m){brand=b;mileage=m;}
 void display(){String b=brand;double m=mileage;System.out.println("Brand: "+b+" Mileage: "+m+" km/l Wheels: "+wheels);}
 public static void main(String[] args){String b="Toyota";double m=18.5;Car c=new Car(b,m);c.display();}
}
