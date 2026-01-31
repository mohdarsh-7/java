class Equaldemo{
	public static void main(String[]args){
		String S = "Lucknow Juction";
                String S1 = "Lucknow Juction";
                String S2 = "lucknow JUCTION";
	
		System.out.println(S.equals(S1));
		System.out.println(S.equals(S2));
		System.out.println(S.equalsIgnoreCase(S2));
	}
}
