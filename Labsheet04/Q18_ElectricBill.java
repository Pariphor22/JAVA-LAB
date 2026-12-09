class ElectricBill {
 int units;static double fixedCharge=50;
 ElectricBill(int u){units=u;}
 void calculate(){double energy;if(units<=100)energy=units*3.0;else if(units<=200)energy=300+(units-100)*5.0;else energy=800+(units-200)*7.0;double total=energy+fixedCharge;System.out.println("Units: "+units+" Total bill: "+total);}
 public static void main(String[] args){int u=250;ElectricBill e=new ElectricBill(u);e.calculate();}
}
