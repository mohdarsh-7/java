/*class SecMax{
	public static void main(String[]args){
		int[] arr={3,5,7,6,8,4,1};
		int max=arr[0];
		int secmax=arr[0];
		for(int i=0;i<arr.length;i++){
			if(max<arr[i]){
				secmax=max;
				max=arr[i];
			}else if(arr[i]>secmax){
				secmax=arr[i];
			}
		}
		System.out.println("secmax="+secmax);
	}
}*/
class RunningDemo{
	public static void main(String[]args){
		int[] arr={3,5,7,6,8,4,1};
		for(int i=1; i<arr.length ;i++){
			arr[i]=arr[i]+arr[i-1];
		}
		for(int i=0; i < arr.lenght  ;i++){
			System.out.print(arr[i]+" ");
		}
		System.out.println();
	}
}
