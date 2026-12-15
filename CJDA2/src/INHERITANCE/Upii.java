package INHERITANCE;

public class Upii extends Paymentt{
	String upi_id;
	String uname;
	int upi_pin;
	public Upii(int amount,String bname,String upi_id,String uname,int upi_pin) {
		super(amount,bname);
		this.upi_id = upi_id;
		this.uname = uname;
		this.upi_pin = upi_pin;
	}
}
