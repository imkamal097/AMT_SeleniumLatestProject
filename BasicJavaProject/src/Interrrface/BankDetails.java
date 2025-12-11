package Interrrface;

public interface BankDetails {
     abstract String BankName();
     abstract int BankCode();
     abstract void BankManager();
     default void disp() {
    	 double t=187454.00;
    	 System.out.println(t);
     }
}
