package CONSTRUCTORS;

public class Areabox {
int l,b,h;
public Areabox(int l,int b) {
	this.l=l;
	this.b=b;
}
public Areabox(int l,int b,int h) {
	this.l=l;
	this.b=b;
	this.h=h;
}
public void area()
{
	if(h==0)
		System.out.println("Area of the box :" +l*b);
	else
		System.out.println("Volume of the box :" +l*b*h);
}
}
