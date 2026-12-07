package day1;

public class CountEvenAndOdd {
	public static void main(String[] args) {
		int []arr = {1,2,3,4,5,6,7};
		int evenNo = 0;
		int oddNo =0;
		for(int i=0; i<arr.length ; i++) {
			if(arr[i]%2==0) {
				evenNo++;
			} else {
				oddNo++;
			}
		}
		System.out.println("The even numbers are: "+evenNo+" the odd numbers are: "+oddNo);
	}
}
