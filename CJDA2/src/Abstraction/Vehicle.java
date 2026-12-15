package Abstraction;

public abstract class Vehicle {
	public abstract void start();
	public abstract void stop();
	
	public static void brake() {
		System.out.println("bike stops");
	}
}
