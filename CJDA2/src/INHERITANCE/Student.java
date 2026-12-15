package INHERITANCE;

public class Student extends Person {
	int id;
	String course;
	double marks;
	Student(int id,String course,double marks,String name,long contact,String gender,int age){
		super(name,contact,gender,age);
		this.id=id;
		this.course=course;
		this.marks=marks;
	}
}
