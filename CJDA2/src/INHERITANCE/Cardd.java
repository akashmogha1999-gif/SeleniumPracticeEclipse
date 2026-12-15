package INHERITANCE;

public class Cardd extends Paymentt{
	String ctype;
	long cnum;
	int pin;
	public Cardd (int amount,String bname,String ctype,long cnum,int pin) {
		super(amount,bname);
		this.ctype=ctype;
		this.cnum=cnum;
		this.pin=pin;
		
	}
	
}
