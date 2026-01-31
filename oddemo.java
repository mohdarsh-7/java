class OddDemo{
	public static void main(String[]args){
		int n=1024;
		if (((n&(n-1))==0)&&((n%3)==1)){
			System.out.println("no is in power of 4");
		}else{
			System.out.println("no. is in not power of 4");
		}
	}
}
