package Collections;
import java.util.*;
public class HashList {

	static Scanner sc=new Scanner(System.in);
	public  List<Integer> list (List al){
		return al;
	}
	
	public static void TakeInput(List l) {              //user input
		for(int i=0;i<10;i++) {
			l.add(sc.next());
		}
		System.out.println(l);
	}
	
	public List obj() {                         //passing values as Object
		List lis=new ArrayList<>();
		lis.add("Kamal");
		lis.add("56");
		lis.add("Without generics");
		return lis; 
		
	}
}
