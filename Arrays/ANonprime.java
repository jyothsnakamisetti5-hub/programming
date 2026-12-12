import java.util.*;
class ANonprime{
	public static void main(String [] args){
	Scanner sc=new Scanner(System.in);
	int n=sc.nextInt();
	int x=(n*(n+1))/2;
	int arr[]=new int[x];
	int c=0;
	for(int i=2;;i++){	
		int fc=0;
		for(int j=1;j<=i;j++){
			if(i%j==0){
			fc++;
			}
		}
		if(fc>2){
		arr[c++]=i;
		if(c==x) break;
		}
	}
	System.out.println (Arrays.toString(arr));
	int p=0;
	for(int i=1;i<=n;i++){
		int t1=n-1,t2=p;
		for(int j=1;j<=i;j++){
		System.out.print(arr[t2]+" ");
		t2+=t1;
		t1--;

		}
		p++;
		System.out.println();
	}
	}
}