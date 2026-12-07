package day1;

public class SmallestElement {
	public static void main(String[] args) {
		int [] arr = {100,23,45,6,788,65};
		int smallest = arr[0];

		for(int i =0;i<arr.length ; i++) {
			//check the arr length and the smallest 
			if(arr[i]<smallest) {
				smallest = arr[i];
			}
		}
		System.out.println(smallest);
	}
}
