package INHERITANCE;

public class Details {
	public static void main(String[] args) {
		Person p=new Person("Aditya",9988776655l,"Male",22);
		System.out.println(p.name);
		System.out.println(p.contact);
		System.out.println(p.gender);
		System.out.println(p.age);
		
		Employee e=new Employee(11,500000,"Engineer","Vineeth",9876543217l,"Male",26);
		System.out.println(e.name);
		System.out.println(e.contact);
		System.out.println(e.gender);
		System.out.println(e.age);
		System.out.println(e.id);
		System.out.println(e.sal);
		System.out.println(e.role);
		
		Student s=new Student(22,"Java",99,"Sid",9887744556l,"Male",22);
		System.out.println(s.id);
		System.out.println(s.course);
		System.out.println(s.marks);
		System.out.println(s.name);
		System.out.println(s.contact);
		System.out.println(s.gender);
		System.out.println(s.age);
		
	}
}
