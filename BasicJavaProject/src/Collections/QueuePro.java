package Collections;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.Queue;

public class QueuePro {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        Queue <Integer> q1=new LinkedList<>();
        q1.add(10);
        q1.add(20);
        q1.add(30);
        q1.add(40);
        q1.add(50);
        System.out.println(q1.peek());         //print the peak element
        System.out.println(q1.poll());      //print and remove the top element
        System.out.println(q1.remove(30));
        System.out.println(q1);
        System.out.println("=================================================");
        Iterator<Integer> it=q1.iterator();
        while(it.hasNext()) {
        	System.out.println(it.next());
        }
      System.out.println("=================================================");
         for(int i:q1) {
        	 System.out.println(i);
         }
        
        
	}

}
