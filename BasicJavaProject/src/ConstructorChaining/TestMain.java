package ConstructorChaining;

public class TestMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
       Test1 t1=new Test1("SBI","SB84940");
       
       //parent class constructor method called using this keyword
       t1.Test1Print();
       Test2 t2=new Test2("HDFC","HDFC0032",387237);
       t2.Test2Print();
      // t2.Test2Print();
	}

}
