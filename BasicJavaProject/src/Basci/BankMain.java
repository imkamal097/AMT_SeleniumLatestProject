package Basci;

public class BankMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//        BankDetails bm=new BankDetails("HDFC","HDFC00000",450000,"Guru");
//        System.out.println(bm.Bankname);
//        System.out.println(bm.IFSC);
//        System.out.println(bm.Bankturnover);
//        System.out.println(bm.Managername);
		
		String banks[]= {"IOB","KVB","ICICI"};
		String ifcs[]= {"IO92377","KV29045","IC210944"};
		double turnov[]= {400000,595950,99898449};
		String mname[]= {"Rishi","sunak","ramesh"};
	  BankDetailsArray bd=new BankDetailsArray(banks,ifcs,turnov,mname);
	  System.out.println("\n");
      System.out.println(bd.toString());
	}

}
