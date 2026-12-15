package CONSTRUCTORS;

public class Student {
	String name;
	int age;
	long contact;
	double tenth,twelfth,degree;
	
	public Student(String name,int age,long contact,double tenth) {
		this.name=name;
		this.age=age;
		this.contact=contact;
		this.tenth=tenth;
	}
	public Student(String name,int age,long contact,double tenth,double twelfth) {
		this.name=name;
		this.age=age;
		this.contact=contact;
		this.tenth=tenth;
		this.twelfth=twelfth;
		
    }
	public Student(String name,int age,long contact,double tenth,double twelfth,double degree) {
		this.name=name;
		this.age=age;
		this.contact=contact;
		this.tenth=tenth;
		this.twelfth=twelfth;
		this.degree=degree;
	}
	public void details()
	{
		System.out.println("Name:"+name);
		System.out.println("Age:"+age);
		System.out.println("Contact:"+contact);
		if (twelfth==0 && tenth==0)
			System.out.println("Tenth:"+tenth);
		else if(degree==0) {
			System.out.println("Tenth:"+tenth);
			System.out.println("Twelfth:"+twelfth);
		}else {
			System.out.println("Tenth:"+tenth);
			System.out.println("Twelfth:"+twelfth);
			System.out.println("Tenth:"+tenth);
			System.out.println("Degree:"+degree);
		}
			
			
	}
}
	
	
	
	
	
	
	
