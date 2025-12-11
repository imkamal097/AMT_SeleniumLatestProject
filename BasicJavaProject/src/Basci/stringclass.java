package Basci;
import java.io.*;
public class stringclass {

	public static void main(String[] args) {
		stringclass cl=new stringclass();
		// TODO Auto-generated method stub
          String s="Welcome to Java ";
          String str="Programming";
          String space="        Hi      Kabil";
          System.out.println(s.concat(str));
          System.out.println(s.contains("Welcome"));
          System.out.println(s.endsWith("Java"));
          
          System.out.println(Stringfunc.Tolower(s)+"..............");
          System.out.println(Stringfunc.Toupper(s)+"..............");
          
          System.out.println(str.toUpperCase());
          System.out.println(space.trim());
          System.out.println(s.compareTo(str));     
          System.out.println(s.substring(1,8));
          
          int b=10;
          Integer a=b;
          System.out.println(a.equals(10));
          
          long l=984589657;
          String str1=String.valueOf(l);
          System.out.println(str1);
          
          String r="Hello we are using Whatsapp";
          
          System.out.println("Reversed text: "+Stringfunc.reverse(r));      //reverse
          
          
          System.out.println("Replaced text: "+Stringfunc.replace(r));  
          
          String ip="192.168.56.19";
          System.out.println("Count: "+Stringfunc.count(ip));
          
	}
}
