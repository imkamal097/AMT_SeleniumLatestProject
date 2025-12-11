package UserDefinedException;

import java.util.Scanner;

public class CustomExcepMain{
   public static void validateAmount() throws CustomException{
	   double deposit;
	   Scanner sc=new Scanner(System.in);
	   System.out.println("Enter the amount u need to deposit: ");
	   deposit =sc.nextDouble();
	   if(deposit < 5000) {
		   throw new CustomException("Exception Occcurs");
	   }
	   else {
		   System.out.println("Deposit Successful");
	   }
   }
   public static void main(String[] args) throws CustomException {
	validateAmount();
}
}
