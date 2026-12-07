package day1;

public class OddOrEvenElements {
	public static void main(String[] args) {
		int [] arr = {12,33,43,55,65,22,80};
		int even =0;
		int odd=0;
		for(int i =0;i<arr.length;i++) {
			if(arr[i]%2==0) {
				System.out.println("The even Numbers are : "+arr[i]);
			}
			if(arr[i]%2!=0){
				System.out.println("The odd numbers are:	 "+arr[i]);
			}


		}
	}
}
