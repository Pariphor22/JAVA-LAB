class SimpleInterest {
 double principal,rate,time;static String bank="National Bank";
 SimpleInterest(double p,double r,double t){principal=p;rate=r;time=t;}
 void calculate(){double interest=principal*rate*time/100;System.out.println("Bank: "+bank+" Simple interest: "+interest);}
 public static void main(String[] args){double p=10000,r=5,t=2;SimpleInterest s=new SimpleInterest(p,r,t);s.calculate();}
}
