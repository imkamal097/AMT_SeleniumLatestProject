package Collections;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class HashMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
      HashList hl=new HashList();
      List<Integer> l=Arrays.asList(10,67,89,20);
      
      
      List<Integer> res=hl.list(l);
      System.out.println(res);
      
      List<String> l1=new ArrayList<>();
      hl.TakeInput(l1);
      
      List name=hl.obj();
      System.out.println(name);
      
      Collections.sort(l);
      System.out.println(l);
      
      
	}

}
