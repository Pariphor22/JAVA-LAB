class Library {
 int booksAvailable;static String libraryName="Central Library";
 Library(int books){booksAvailable=books;}
 void issue(int quantity){int issueQuantity=quantity;if(issueQuantity<=0)System.out.println("Enter a positive quantity.");else if(issueQuantity>booksAvailable)System.out.println("Not enough books available.");else{booksAvailable-=issueQuantity;System.out.println(issueQuantity+" book(s) issued.");}display();}
 void returnBooks(int quantity){int returnQuantity=quantity;if(returnQuantity<=0)System.out.println("Enter a positive quantity.");else{booksAvailable+=returnQuantity;System.out.println(returnQuantity+" book(s) returned.");}display();}
 void display(){System.out.println("Library: "+libraryName+" Books available: "+booksAvailable);}
 public static void main(String[] args){int initial=100,issue=5,returned=2;Library l=new Library(initial);l.issue(issue);l.returnBooks(returned);}
}
