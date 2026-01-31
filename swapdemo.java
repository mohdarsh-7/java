class Swapdemo{
	public static void main(String[] args){
		int[] arr={3,5,7,6,8,4,1};
		int s=0;
		int j=arr.length-1;
		while (s<j){
			int temp = arr[s];
			arr[s]=arr[j];
			arr[j]=temp;
			s++;
			j--;
		}
		for(int i=0;i<arr.length;i++){
			System.out.print(arr[i]+" ");
		}
		System.out.println();
	}
}
