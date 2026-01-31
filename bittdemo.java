class BittDemo{
	public static void main(String[] args){
//		int x=10;
//		int y=~x;
//		System.out.println(y);
		int x=-10;
//		byte a=(byte)(x>>>1);
		int a=(x>>>1);
		int b=(x>>>2);
		int c=(x>>>3);
		int d=(x>>>4);
		System.out.println(a+" "+b+" "+c+" "+d);
	}
}
