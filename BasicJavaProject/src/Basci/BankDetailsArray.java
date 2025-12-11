package Basci;

import java.util.Arrays;

public class BankDetailsArray {
	String Bankname[]=new String[3];
	String IFSC[]=new String[3];
	double Bankturnover[]=new double[3];
	String Managername[]=new String[3];
	public BankDetailsArray(String[] bankname, String[] iFSC, double[] bankturnover, String[] managername) {
		super();
		Bankname = bankname;
		IFSC = iFSC;
		Bankturnover = bankturnover;
		Managername = managername;
	} 
	@Override
	public String toString() {
		return "BankDetailsArray [Bankname=" + Arrays.toString(Bankname) + "\n IFSC=" + Arrays.toString(IFSC)
				+ ", \nBankturnover=" + Arrays.toString(Bankturnover) + ",\n Managername=" + Arrays.toString(Managername)
				+ "]";
	}
	
	
	
}
