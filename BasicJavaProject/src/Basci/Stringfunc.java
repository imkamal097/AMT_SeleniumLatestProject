package Basci;
import java.util.*;
public class Stringfunc {
	
	public static String Tolower(String s) {
		 // System.out.println(s.toLowerCase());
		  return s.toLowerCase();
	}
	
	public static String Toupper(String s) {
		return s.toUpperCase();
		
	}
	public static StringBuffer reverse(String r) {
		StringBuffer sb=new StringBuffer(r);
		return sb.reverse();
	}
	
	
	public static StringBuffer replace(String r) {
		StringBuffer sb=new StringBuffer(r);
		return sb.replace(19,27,"TestChat");
	}
	

	public static int count(String ip) {
		int c=0;
		String[] ch=ip.split("\\.");     // escape sequence
		for (String str: ch) {
			System.out.println(str);
			c++;
		}
		return c;
	}
	
	
	
}
