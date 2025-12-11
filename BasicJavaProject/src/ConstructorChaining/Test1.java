package ConstructorChaining;

public class Test1 {
	static String Bname;
	static String IFSC;

 public Test1(String bname, String iFSC) {
		Bname = bname;
		IFSC = iFSC;
	}

public static void Test1Print(){

System.out.println("Parameterized constructor called with BankName: " + Bname+" And IFSC :"+IFSC);
    }



}
