package Abstraction;

public class Mainn {
	public static void main(String[] args) {
		Vehicle v=new Bike();
		v.start();
		v.stop();
		Vehicle.brake();
		Bike b=(Bike)v;
		b.start();
		b.stop();
		Vehicle.brake();
		Vehicle v1=new Car();
		v1.start();
		v1.stop();
		Vehicle.brake();
		Car c=(Car)v1;
		c.start();
		c.stop();
		Vehicle.brake();
		c.OnAc();
		c.OffAc();
	}

}
