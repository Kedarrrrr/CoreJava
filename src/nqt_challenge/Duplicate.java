package nqt_challenge;

public class Duplicate {

	public static void main(String[] args) {
		
		int [] arr = {1, 3, 3, 2, 0};
		
		int c = 0;
			
			for(int i=0; i<arr.length; i++) {
				
				for(int j =i+1; j<arr.length; j++) {
					
					if(arr[i]==arr[j]) {
						System.out.println(arr[i]);
					}
				}
				
			}
	}
}
