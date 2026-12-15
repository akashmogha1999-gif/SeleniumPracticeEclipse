package method_overriding;

public class Jungle {
	public static void main(String [] args) {
		Animal a=new Animal();
		a.eat();
		Animal.sleep();
		a.sound();
		System.out.println("after overriding animal class");
		System.out.println("-------------");
		Lion l=new Lion();
		l.eat();
		Lion.sleep();
		l.sound();
		
	}
}
