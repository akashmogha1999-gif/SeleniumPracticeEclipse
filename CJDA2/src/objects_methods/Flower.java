package objects_methods;

public class Flower {
	String name;
	String colour;
	double price;
	public Flower(String name,String colour,double price) {
		super();
		this.name=name;
		this.colour=colour;
		this.price=price;
	}
	public String toString() {
		return "I bought a " + colour +" "+name+"+name+'\n'and its cost is "+price;
	}
}
    
  
