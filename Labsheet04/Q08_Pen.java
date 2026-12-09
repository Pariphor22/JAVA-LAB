class Pen {
 String color,type;static String manufacturer="Cello";
 Pen(String c,String t){color=c;type=t;}
 void display(){String c=color,t=type;System.out.println("Color: "+c+" Type: "+t+" Manufacturer: "+manufacturer);}
 public static void main(String[] args){String c="Blue",t="Ballpoint";Pen p=new Pen(c,t);p.display();}
}
