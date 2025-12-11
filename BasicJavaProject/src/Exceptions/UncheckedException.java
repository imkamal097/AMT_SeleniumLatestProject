package Exceptions;
import java.util.*;
public class UncheckedException {
	
	public static void NumberFormatException() {
		String name="123Kamal";
		int k=Integer.parseInt(name);                          //NumberFormatException
		System.out.println(k);
	}
		
	public static void NullPointerException() {
		String empty=null;
		System.out.println(empty.charAt(15));                   //NullPointer Exception
	}

	 public static void ArithmeticException() {
		    int operation=12/0;
			System.out.println(operation);                     //ArithmeticException
	 }
	 
	 public static void ArrayIndexOutofBoundsxception() {
		 int arr[]= {1,2,3,4};                                //ArrayIndexOutofBoundexception
		 System.out.println(arr[6]); 
	 }
	 
	 public static void InputMismatchException() {
		 Scanner sc=new Scanner(System.in);
		 System.out.println("Enter the input for InputMismatchException: ");
		 int val=sc.nextInt();                                 //in input give the floating points it will throw InputMismatchException
		 System.out.println(val);
		 
		 
	 }
	
	
	public static void main(String[] args) {
		
        // NumberFormatException();
        //NullPointerException();
        // ArithmeticException();
		//InputMismatchException();
		ArrayIndexOutofBoundsxception();
         
			
		
	}

}
