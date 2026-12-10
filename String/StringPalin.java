class StringPalin{
	public static void main(String [] args){
		String s="my mom and mam speaks malayalam";
		String sa[]=s.split(" ");
		String t="";
		int c=0;
		for(int i=0;i<sa.length;i++){
			String z="";
			for(int j=0;j<sa[i].length();j++){
				char ch=sa[i].charAt(j);
				z=ch+z;
				//System.out.println(z);
			}
			if(z.equalsIgnoreCase(sa[i])){
				if(z.length()>c){
					t=z;
				}
			}
		}
		System.out.println(t);
	}
}