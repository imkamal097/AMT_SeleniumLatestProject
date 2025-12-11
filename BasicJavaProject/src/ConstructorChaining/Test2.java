package ConstructorChaining;

public class Test2 extends Test1{
	static String Bname;
	static String IFSC;
	static int turnover;


	public Test2(String bname, String iFSC, int turnover) {
		
		super(bname, iFSC);
		this.turnover=turnover;
	}


	public static void Test2Print(){
		//turnover=1000947;
		
		System.out.println("Parameterized constructor called with BankName: " + Bname+" And TurnOver :"+turnover);

    
	}
}
