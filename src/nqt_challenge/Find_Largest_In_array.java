package nqt_challenge;

public class Find_Largest_In_array {

	public static void main(String[]args) {
		int [] arr = {12,3,5,2,89};
		int largest=arr[0];

		for(int i=0; i<arr.length; i++) {
			if(arr[i]>largest) {
				largest=arr[i];
			}
		}
		System.out.println("Largest: "+ largest);
	}
	
}
