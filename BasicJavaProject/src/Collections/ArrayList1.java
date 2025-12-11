package Collections;
import java.io.*;
import java.util.*;

public class ArrayList1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		        // Create an ArrayList of ArrayLists
		       
		        ArrayList<String> list1 = new ArrayList<>();
		        list1.add("Apple");
		        list1.add("Banana");
		        list1.add("Grapes");
		        list1.add("orange");

		        Iterator<String> it=list1.iterator();
		        
		        while(it.hasNext()) {
		        	System.out.println(it.next());
		        }
		        

	}

}
