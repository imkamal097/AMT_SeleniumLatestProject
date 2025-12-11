package Collections;


import java.util.*;
//import java.util.Stack;

public class Stackkk {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
       Stack<String> st=new Stack<>();
       st.push("Z");
       st.push("A");
       st.push("C");
       st.push("B");
       Collections.sort(st);
       System.out.println(st); 
       
       
       Stack<String> st1=new Stack<>();
       st1.addAll(st.subList(0, 2));
       System.out.println(st1+" ");
        
	}
}
