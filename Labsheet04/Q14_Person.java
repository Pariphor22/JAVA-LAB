class Person {
 String name;int age;static String country="India";
 Person(String n,int a){name=n;age=a;}
 void checkVote(){int votingAge=18;boolean eligible=age>=votingAge;System.out.println("Name: "+name+" Country: "+country);System.out.println(eligible?"Eligible to vote.":"Not eligible to vote.");}
 public static void main(String[] args){String n="Student";int a=20;Person p=new Person(n,a);p.checkVote();}
}
