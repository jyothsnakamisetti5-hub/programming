// 21. Write a Program to check/validate given String value is Valid Aadhar Number or not? 

import java.util.*;
class Aadhar{
	public static void main(String [] args){
		Scanner sc=new Scanner(System.in);
		String s=sc.nextLine();	
		int z=0;
		s=s.replace(" ","");
		int n=s.length();
		if(n==12){
			for(int i=0;i<n;i++){
				int ch=s.charAt(i);
				if(ch>='0' && ch<='9'){
					z++;
				}
			}
		}
		if(z==12){
			System.out.println("valid aadhar");
		}
		else{
			System.out.println("not valid aadhar");
		}
	}
}