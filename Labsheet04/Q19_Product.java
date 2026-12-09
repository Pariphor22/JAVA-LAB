class Product {
 int id;String name;double price;static double discountRate=10;
 Product(int i,String n,double p){id=i;name=n;price=p;}
 void showPrice(){double discount=price*discountRate/100;double finalPrice=price-discount;System.out.println("ID: "+id+" Name: "+name+" Original: "+price+" Final price: "+finalPrice);}
 public static void main(String[] args){int id=101;String n="Keyboard";double p=1200;Product product=new Product(id,n,p);product.showPrice();}
}
