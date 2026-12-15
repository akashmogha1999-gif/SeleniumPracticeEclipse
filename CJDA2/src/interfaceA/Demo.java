package interfaceA;

public class Demo {
	public static void main(String[] args) {
		Animal a=new Tiger();
		a.food();
		a.sleep();
		a.sound();
		Animal a1=new Donkey();
		a1.food();
		a1.sound();
		a1.sleep();
	}
}
