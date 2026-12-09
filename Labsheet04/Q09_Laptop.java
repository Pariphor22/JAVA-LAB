class Laptop {
 String brand,RAM;static String os="Windows";
 Laptop(String b,String r){brand=b;RAM=r;}
 void display(){String b=brand,r=RAM;System.out.println("Brand: "+b+" RAM: "+r+" OS: "+os);}
 public static void main(String[] args){String b="Dell",r="16 GB";Laptop l=new Laptop(b,r);l.display();}
}
