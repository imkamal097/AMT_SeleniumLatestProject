package MethodOverloading;
 
public class Book {                           //Method overloading (Same method name and differnt parameter (Refer Book.java and BookMain.java) )
                                             //static polymorphism  or compile time poymorphism
 public static void  Book1(String Bookname) {
System.out.println(" "+Bookname);
 }
 public static void Book1(String Bookname,int price) {
	 System.out.println(" "+Bookname+" "+price);
 }
public static void Book1(String Bookname, int price, int bookpages) {
	 System.out.println(" "+Bookname+" "+price+" "+bookpages);
}

}
