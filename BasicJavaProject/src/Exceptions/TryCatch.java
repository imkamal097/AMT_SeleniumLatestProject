package Exceptions;

public class TryCatch {
	public static void disp() {
		System.out.println("In disp method");
	}
public static void main(String[] args) throws ArithmeticException {
	try {
		int a=10/0;
		System.out.println("In Try block");
	}

	catch(ArithmeticException e) {
		System.out.println(e);
		disp();
	}
	
	catch(Exception e) {
		System.out.println(e);
		disp();
	}
	
	finally {
		System.out.println("The finally block will work always");
	}
}
}
