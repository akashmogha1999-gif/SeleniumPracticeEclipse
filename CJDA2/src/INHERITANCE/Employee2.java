package INHERITANCE;

public class Employee2 extends Person2 {
	int empid;
	String role;
	int sal;
	public Employee2(String name,int age,String gender,int empid,String role,int sal) {
		super(name,age,gender);
		this.empid=empid;
		this.role=role;
		this.sal=sal;
		
	}
}
