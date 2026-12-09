class Book {
 String title,author;double price;static String publisher="Sunrise Publications";
 Book(String t,String a,double p){title=t;author=a;price=p;}
 void display(){String t=title,a=author;double p=price;System.out.println("Title: "+t+" Author: "+a+" Price: "+p+" Publisher: "+publisher);}
 public static void main(String[] args){String t="Java Basics",a="James";double p=499;Book b=new Book(t,a,p);b.display();}
}
