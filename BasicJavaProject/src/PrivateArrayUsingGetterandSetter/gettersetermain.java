package PrivateArrayUsingGetterandSetter;

public class gettersetermain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int array[]= {3,4,7,8,56,4,2,4,6,9};
        privatearray p=new privatearray();
        p.setArr(array);
        int arr1[]=p.getArr();
        for(int i=0;i<10;i++)
        	System.out.print(" "+arr1[i]);
        
	}

}
