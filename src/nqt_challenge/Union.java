package nqt_challenge;

import java.util.Arrays;

public class Union {

	public static void main(String [] args) {
		
		int [] arr1 = {2, 5, 7, 12, 34};
		int [] arr2 = {5, 6, 9, 13, 84};
		
		int [] union = new int[(arr1.length + arr2.length)-2];
		
		for(int i= 0; i<arr1.length; i++) {
			boolean duplicate =false;
			for(int j= 0; j<arr2.length; j++) {
				if(arr1[i]==arr2[j]) {
					duplicate=false;
				}
			}
			if(duplicate==false) {
				union[i]=arr1[i];
			}
		}
		System.out.println(Arrays.toString(union));
		
	}
}
