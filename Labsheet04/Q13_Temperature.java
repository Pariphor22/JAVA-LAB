class Temperature {
 double celsius;static String scale="Celsius";
 Temperature(double c){celsius=c;}
 void convert(){double fahrenheit=celsius*9/5+32;double kelvin=celsius+273.15;System.out.println(scale+": "+celsius+" Fahrenheit: "+fahrenheit+" Kelvin: "+kelvin);}
 public static void main(String[] args){double c=25;Temperature t=new Temperature(c);t.convert();}
}
