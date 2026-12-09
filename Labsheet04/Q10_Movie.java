class Movie {
 String name,genre;double rating;static String industry="Bollywood";
 Movie(String n,String g,double r){name=n;genre=g;rating=r;}
 void display(){String n=name,g=genre;double r=rating;System.out.println("Name: "+n+" Genre: "+g+" Rating: "+r+" Industry: "+industry);}
 public static void main(String[] args){String n="Example Movie",g="Drama";double r=8.2;Movie m=new Movie(n,g,r);m.display();}
}
