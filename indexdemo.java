class IndexDemo{
	public static void main(String[]args){
		String s =" Lucknow Juction ";
		System.out.println(s.charAt(1));
		System.out.println(s.indexOf('n'));
		String st = "Lucknow Juction";
		System.out.println(st.lastIndexOf('n'));
		char[] ch = s.toCharArray();
		System.out.println(ch.length);
		String s5 = new String(ch);
		String S1= "Lucknow";
		String Sa=S1.substring(0,4);
		System.out.println(Sa);
		String Sb=S1.substring(4,7);
		System.out.println(Sb);
		String Sc=S1.substring(2);
		System.out.println(Sc);
		String SS = "Lucknow-Kanpur-Banaras";
		String[] Sv=SS.split("-");
		for (int i=0;i<Sv.length;i++){
			System.out.println(Sv[i]);
		}
	}
}
