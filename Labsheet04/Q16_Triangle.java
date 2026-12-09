class Triangle {
 double a,b,c;static String type="Not determined";
 Triangle(double x,double y,double z){a=x;b=y;c=z;}
 void check(){boolean valid=a>0&&b>0&&c>0&&a+b>c&&a+c>b&&b+c>a;if(!valid)type="Invalid";else if(a==b&&b==c)type="Equilateral";else if(a==b||a==c||b==c)type="Isosceles";else type="Scalene";System.out.println("Triangle type: "+type);}
 public static void main(String[] args){double a=5,b=5,c=8;Triangle t=new Triangle(a,b,c);t.check();}
}
