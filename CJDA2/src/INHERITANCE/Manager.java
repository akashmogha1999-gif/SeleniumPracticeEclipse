package INHERITANCE;

public class Manager extends Employee2 {
	int mid;
	String domain;
	public Manager(String name,int age,String gender,int empid,String role,int sal,int mid,String domain) {
		super(name,age,gender,empid,role,sal);
		this.mid=mid;
		this.domain=domain;
	}
}
