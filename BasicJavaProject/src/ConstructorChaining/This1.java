package ConstructorChaining;

public class This1 {
      String name;
	 This1() {
		System.out.println("Hi in This1");
		
	}
	 This1(int i) {
		 this();
		 System.out.println(i);
		
	}
 public void disp() {
	 System.out.println("In disp method");
 }
 public void name() {
	 this.name="Kamal";
	 System.out.println(" "+this.name);             //primitive datas
 }
}
