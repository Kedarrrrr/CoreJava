package nqt_challenge;

import java.util.Arrays;

public class Move_Zero {
	public static void main(String args[]) {

		int [] arr = {2, 0, 0, 3, 8};
		int index = 0;

		for(int i = 0; i < arr.length; i++) {
				if(arr[i]!=0) {
					arr[index]=arr[i];
					index++;
				}
		}
		while(index<arr.length) {
			arr[index]=0;
			index++;
		}
		System.out.println(Arrays.toString(arr));
	}
}
