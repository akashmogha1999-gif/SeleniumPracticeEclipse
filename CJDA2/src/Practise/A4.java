package Practise;

class A4{
 static int a=10;
 static {
	System.out.println("SIB starts");
	System.out.println(a);
	System.out.println(A4.a);
	A4.a=15;
	System.out.println("SIB ends");
 }
 public static void main(String[] args) {
	 System.out.println("Main starts");
	 System.out.println(a);
	 System.out.println("MAin ends");
 }

}
