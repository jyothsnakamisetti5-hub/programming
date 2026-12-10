/* 4.Find N th largest element from array.
Ex:	Input: 8
			5 8 1 3 9 55 6 7
			5 8 1 3 9 55 6 7
			4
		Output:  7 */


import java.util.*;
class Mp4{
	public static void main(String [] args){
	Scanner sc=new Scanner(System.in);
	int n=sc.nextInt();
	int arr[] = new int[n];
	int t=sc.nextInt();
	for(int i=0;i<n;i++){
	arr[i]=sc.nextInt();
	}
	for(int i=0;i<n;i++){
		for(int j=0;j<n-1-i;j++){
		if(arr[j]>arr[j+1]){
			int temp=arr[j];
			arr[j]=arr[j+1];
			arr[j+1]=temp;
		}
		}
	}
		System.out.println(arr[t]);
	}
}