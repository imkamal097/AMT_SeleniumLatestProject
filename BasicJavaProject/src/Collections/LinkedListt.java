package Collections;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

public class LinkedListt {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
      LinkedList<Integer> l=new LinkedList<>();
      l.add(33);
      l.add(44);
      l.add(55);
      
      Iterator<Integer> it = l.descendingIterator();
      while(it.hasNext()) {
    	  System.out.println(it.next());
      }
      
      LinkedList<Integer> l1=new LinkedList<>();
      System.out.println("======================================");
      System.out.println(l.getFirst());   //exception because of empty LinkedList
      
      
      
      
  }

}
