package Basci;
import java.util.*;
public class Demo {

	public static int[] sort(int arr[]){
        Arrays.sort(arr);
      
            return arr;
        
        
    }
    public static int Max(int arr[]){
        int m=0;
        for(int i=0;i<arr.length;i++){
            if(m<arr[i]){
                m=arr[i];
            }
        }
     return m;
  }
  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    int n=sc.nextInt();
    int arr[]=new int[n];
    for(int i=0;i<n;i++){
        arr[i]=sc.nextInt();
    }
    
  int arry[]=sort(arr);
  System.out.print("Sorted Array:  ");
  for(int i=0;i<arry.length;i++){
      System.out.print(" "+arry[i]);
  }
  System.out.println();
  int m1=Max(arr);
  //   System.out.println(s);

    System.out.print(" Max: "+m1);
  }
}
