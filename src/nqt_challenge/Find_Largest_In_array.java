package nqt_challenge;

public class Find_Largest_In_array {

	public static void main(String[]args) {
		int max = 0;
		int arr [] = {23, 45, 10, 16, 9};
		for(int i: arr) {
			if(i>max) {
				max=i;
			}
		}
		System.out.println(max);
	}
	
}
