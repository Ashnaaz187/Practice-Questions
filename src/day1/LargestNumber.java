package day1;

public class LargestNumber {
	public static void main(String[] args) {
		int [] arr = {10,23,34,99,80,109};

		int LargestNumber = arr[0];
		//for traversing
		for(int i =0 ; i<arr.length;i++) {

			//checking if the arr is greater than the largest number
			if(arr[i]<LargestNumber) {
				LargestNumber = arr[i];
			}
		}
		System.out.println(LargestNumber);
	}
}