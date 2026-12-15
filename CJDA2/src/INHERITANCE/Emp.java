package INHERITANCE;

public class Emp extends Per {
	int id;
	String role;
	double sal;
	Emp(int id,String role,double sal,String name,int age,long contact){
		super(name,age,contact);
		this.id=id;
		this.role=role;
		this.sal=sal;
	}

}
