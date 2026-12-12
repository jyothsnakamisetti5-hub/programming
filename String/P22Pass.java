/*24. Write a Program to check/validate  given Password is perfect or not and the conditions are Password length  must be 9 characters and  must at least one capital,  one small, one number and one special character (except space) ? */

import java.util.*;
class Password{
	public static void main(String [] args){
		Scanner sc=new Scanner(System.in);
		String s=sc.nextLine();
		int n=s.length();
		int cc=0,sm=0,nc=0,ss=0;
		if(n==9){
			for(int i=0;i<n;i++){
				char ch=s.charAt(i);
				if(ch>='A' && ch<='Z'){
					cc++;
				}
				else if(ch>='a' && ch<='z'){
					sm++;
				}
				else if(ch>='0' && ch<='9'){
					nc++;
				}
				else{
					ss++;
				}
			}
			if(cc!=0 && sm!=0 && nc!=0 && ss!=0){
				System.out.println("perfect password");
			}
			else{
				System.out.println("not perfect password");
			}
		}
		else{
			System.out.println("invalid length");
		}		
	}
}