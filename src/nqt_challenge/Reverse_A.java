package nqt_challenge;

import java.util.Arrays;

public class Reverse_A {

	public static void main(String[] args) {

		int i = 0;
		
		int [] arr = {23, 8, 90, 45, 5};
		
		int r = 0;
		int l = arr.length-1;
		
		while(r<=l) {
			int temp = arr[r];
			arr[r] = arr[l];
			arr[l] = temp;
			
			r++;
			l--;
			
		}
		System.out.println(Arrays.toString(arr));
	}
	
	
}
