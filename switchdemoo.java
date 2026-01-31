class SwitchDemo{
	public static void main(String[]args){
		int x=98;
		switch(x){
			case 97:
				System.out.println("97");
				break;
			case 'b':
				System.out.println("b");
                                break;
			case 5%2:
				System.out.println("5%2");
                                break;
			default:
				System.out.println("all is wrong");
                                break;
		}
	}
}
