//largest sub array sum==key value

import java.util.*;
class SubSq1{
	public static void main(String [] args){
		int a[]={1,4,2,3,7};
		int n=a.length;
		int p=10;
		int min=0,x=0,y=0;
		for(int i=0;i<n;i++)
		{
			for(int j=i;j<n;j++)
			{
				int sum=0,c=0;
				for(int k=i;k<=j;k++)
				{
					//System.out.print(a[k]+" ");
					sum+=a[k];
					c++;
				}
				if(sum==p && c>min)
				{
					x=i;
					y=j;
					min=c;

				}
				
			}
		}

		for(int i=x;i<=y;i++){
			System.out.print(a[i]+" ");
		}
	}
}
