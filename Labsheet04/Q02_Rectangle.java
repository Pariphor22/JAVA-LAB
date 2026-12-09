class Rectangle {
 double length,breadth; static String shapeName="Rectangle";
 Rectangle(double l,double b){length=l;breadth=b;}
 void displayArea(){double area=length*breadth;System.out.println(shapeName+" area: "+area);}
 public static void main(String[] args){double l=10,b=5;Rectangle r=new Rectangle(l,b);r.displayArea();}
}
