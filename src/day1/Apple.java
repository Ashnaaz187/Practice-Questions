package day1;

public class Apple {
	public static void main(String[] args) {
		int apple[]= {10,23,44,55,66};
		for(int i=0;i<apple.length;i++) {
			System.out.println(apple[i]);
		}
		//traversing the array 
		//Time complexity is -> O(n)
		//int [] arr ---> create an integer array 
		// arr.length ---> get the array size 
		//int i =0 ---> start the arr index with 0
		// i<arr.length ----> continue until the last element 
		//arr[i] ---> which will access the current element
		 
		String flower[]= {"lily","rose","daisy","sunflower"};
		for(int i=0;i <flower.length;i++) {
			System.out.println(flower[i]);
		}
	}
}
