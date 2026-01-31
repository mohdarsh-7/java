class SwaptoArray{
	public static void main(String[]args){
		int temp=0;
		int i=0;
		int j=S.length-1;
		String S = " Lucknow ";
		char[] ch = S.toCharArray();
                System.out.println(ch.length);
                while(i<j){
                        while(i<S.length && S[i]<0)i++;
                        while(j>=0 && S[j]>=0)j--;
                        if(j>i){
                                temp=arr[i];
                                S[i]=S[j];
                                S[j]=temp;
                        }
                }
                for(int k=0;k<S.length;k++){
                        System.out.print(S[k]+" ");
                }
                System.out.println();
        }
}

