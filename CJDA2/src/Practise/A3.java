package Practise;

public class A3 {
	static int a=10;
	int b=20;
	static {
		System.out.println("SIB starts");
		A3 ob = new A3();
		System.out.println(A3.a);
		System.out.println(ob.b);
		ob.m1();
		A3.a=100;
		ob.b=200;
		System.out.println("SIB Ends");
	}
	public void m1() {
		System.out.println("M1 Starts");
		System.out.println(a);
		System.out.println(b);
		int a=15;
		int b=25;
		System.out.println(a);
		System.out.println(b);
		System.out.println(A3.a);
		System.out.println(this.b);
		System.out.println("M1 Ends");
	}
	public static void main(String[] args) {
		System.out.println("Main Startsn");
		A3 ob=new A3();
		System.out.println(A3.a);
		System.out.println(ob.b);
		A3.a=150;
		ob.b=250;
		ob.m1();
		System.out.println("Main ends");
		
	}
	
}
