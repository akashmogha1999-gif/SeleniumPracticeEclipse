package Practise;

class A1{
	public void add(int a, int b){
		System.out.println("Sum:" +(a+b));
}
	public void add(int a, int b , int c){
		System.out.println("Sum:" +(a+b+c));
}
	public void add(double a, double b){
		System.out.println("Sum:" +(a+b));
}
	public static void main(String[] args){
		
		A1 C=new A1();
			C.add(100,200);
			C.add(100,200,300);
			C.add(100.50,200.5689);
}
}



