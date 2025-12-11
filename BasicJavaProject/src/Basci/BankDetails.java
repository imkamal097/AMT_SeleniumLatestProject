package Basci;

public class BankDetails {

	String Bankname;
	String IFSC;
	int Bankturnover;
	String Managername;
	public BankDetails(String bankname, String iFSC, int bankturnover, String managername) {
		super();
		Bankname = bankname;
		IFSC = iFSC;
		Bankturnover = bankturnover;
		Managername = managername;
	}
	@Override
	public String toString() {
		return "BankDeails [Bankname=" + Bankname + ", IFSC=" + IFSC + ", Bankturnover=" + Bankturnover
				+ ", Managername=" + Managername + "]";
	}
	
}
