package interfaceA;

public class Execute {

	public static void main(String[] args) {
		I1 ob=new C3();
		ob.m1();   //I1 m1 C3
		I1 ob1=new C4();
		ob1.m1();  //I1 m1 C4
		C1 ob2=(C1) ob1;
		ob2.m2();  //C1 m2
		I2 ob3=(I2) ob;
		ob3.m1();  //I1 m1 C3
		ob3.m3();  //I2 m3 C3
		I3 ob4=(I3) ob;
		ob4.m1();  //I1 m1 C3
		ob4.m4();  //I2 m4 C3
		I3 ob5=(I3) ob;
		ob5.m1();  //I1 m1 C3
		ob5.m4();  //I2 m4 C3
		C3 ob6=(C3) ob;
		ob6.m1();  //I1 m1 C3
		ob6.m3();  //I2 m3 C3
		ob6.m4();  //I2 m4 C3
		C2 ob7=(C2) ob1;
		ob7.m2();  //C1 m2
		ob7.m5();  //C1 m5
		C4 ob8=(C4) ob1;
		ob8.m1();  //I1 m1 C4
		ob8.m2();  //C1 m2
		ob8.m4();  //I3 m4 C4
		ob8.m5();  //C1 m5
			
	}
}
