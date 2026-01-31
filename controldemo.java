/*class ControlDemo{
	public static void main(String[]args){
		int x=10,y=20;
		System.out.println("Before idf block");
		if(x<y)
			System.out.println("Inside if block");
			System.out.println("Still in if block");
		else
			System.out.println("inside of else block");
		
		System.out.println("outside of it block");
	}
}*/
class ControlDemo{
	public static void main(String[]args){
		int x=10,y=20,z=30;
		if(x>y){
			System.out.println("x>y");
		}else if(y>z){
			System.out.println("y>z");
		} else if(z<x){
			System.out.println("z>x");
		}else{
			System.out.println("all conditon is false");
		}
	}
}
