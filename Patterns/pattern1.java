/* *       *
   * *   * *
   * * * * *
   * *   * *
   *       *   */

import java.util.*;
class Pattern1{
	public static void main(String [] args){
	Scanner sc=new Scanner(System.in);
	int n=sc.nextInt();
	int a=n/2+1;
	for(int i=1;i<=a;i++){
		for(int j=1;j<=a;j++){
			if(j<=i){
			System.out.print("* ");
			}
			else{
			System.out.print("_ ");
			}
		}
		for(int j=1;j<a;j++){
			if(j<a-i){
			System.out.print("_ ");
			}
			else{
			System.out.print("* ");
			}
		}
		System.out.println();
	}
	for(int i=1;i<=n/2;i++){
		for(int j=1;j<=a;j++){
		if(j<=a-i){
		System.out.print("* ");
		}
		else{
		System.out.print("_ ");
		}
		}
		for(int j=1;j<a;j++){
		if(j<i){
		System.out.print("_ ");
		}
		else{
		System.out.print("* ");
		}
		}
		System.out.println();
	}
	
	}

}


