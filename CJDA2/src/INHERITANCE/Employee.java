package INHERITANCE;

public class Employee extends Person{
	int id;
	double sal;
	String role;
	Employee(int id, double sal,String role,String name,long contact,String gender,int age){
		super(name,contact,gender,age);
		this.id=id;
		this.sal=sal;
		this.role=role;
		
	}
}
