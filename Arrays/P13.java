// 13.Find the sum of the same position values in a given two arrays?

import java.util.*;
class P13{
	static Scanner sc=new Scanner(System.in);
	public static void main(String [] args){
	int n=sc.nextInt();
	int a[]=new int[n];
	int b[]=new int[n];
	for(int i=0;i<n;i++){
		a[i]=sc.nextInt();	
	}
	for(int i=0;i<n;i++){
		b[i]=sc.nextInt();	
	}
	System.out.println();
	for(int i=0;i<n;i++){
		System.out.println("sum of same positions"+(a[i]+b[i]));
		
	}
}

}