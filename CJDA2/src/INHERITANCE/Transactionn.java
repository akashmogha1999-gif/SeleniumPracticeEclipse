package INHERITANCE;

public class Transactionn {
	public static void main(String[] args) {
		Upii u = new Upii(70000,"SBI","aakai@123","Sid",7894);
		System.out.println(u.amount);
		System.out.println(u.bname);
		System.out.println(u.upi_id);
		System.out.println(u.uname);
		System.out.println(u.upi_pin);
		System.out.println("--------------------------------------");
		Cardd c= new Cardd(90000,"HDFC","DEBIT",12345678,1999);
		System.out.println(c.amount);
		System.out.println(c.bname);
		System.out.println(c.ctype);
		System.out.println(c.cnum);
		System.out.println(c.pin);
		System.out.println("-------------------------------------------");
	}
}
