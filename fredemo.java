class FreqDemo{
	public static void main(String[]args){
		int count=0;
		String s = "Lucknow Juction";
		ab:
		for(int i = 0 ; i<s.length() ;  i++ ){
			if(s.charAt(i) == ' ')continue;
			count = 0;
			for(int j=0;j<s.length();j++){
				if(j<i && s.charAt(i) == s.charAt(j)){
					continue ab;
				}
				if(s.charAt(i) == s.charAt(j)){
					count++;
				}
			}
			System.out.println("character " +s.charAt(i)+" frequency "+count);
		}
	}
}
