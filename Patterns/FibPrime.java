import java.util.*;
class FibPrime{
	static int size(int n){
		if(n==1)
		return 1;
	return n+size(n-1);
	}
	static boolean isprime(int t){
		for(int i=2;i<t;i++){
			if(t%i==0) return false;
		}
	return true;
	}
	public static void main(String [] args){
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int f=size(n);
		int arr[]=new int[f];
		int k=0;
		int l=2;

		int a=0;
		int b=1;
		for(int i=1;k<f;i++){
			if(k%2==0){
				arr[k++]=a;
				int c=a+b;
				a=b;
				b=c;
			}
			else{
				if(isprime(l)){
				arr[k++]=l;
				}
				l++;
			}
			
		}
		 int c1=0;
		for(int i=1;i<=n;i++){
			int t1=n-1,t2=c1;
			for(int j=1;j<=i;j++){
				System.out.print(arr[t2]+" ");
				t2+=t1;
				t1--;
			}
		System.out.println();
		c1++;
		}
		
	}
}