//print all sub array whose sum==key value

import java.util.*;
class KeySumSum{
	public static void main(String [] args){
		Scanner sc=new Scanner(System.in);
		System.out.println("enter size value");
		int n=sc.nextInt();
		System.out.println("enter key value");
		int key=sc.nextInt();
		int a[]=new int[n];
		for(int i=0;i<n;i++){
			a[i]=sc.nextInt();
		}
		for(int i=0;i<n;i++){
			for(int j=i;j<n;j++){
				int sum=0;
				for(int k=i;k<=j;k++){
					sum+=a[k];
				}
				if(sum==key){
					for(int k=i;k<=j;k++){
						System.out.print(a[k]+" ");
					}
					System.out.println();
				}
			}
		}
	}
}