package nqt_challenge;

public class Missing_Element {

	public static void main(String[] args) {
		
		int [] arr = {1, 45, 78, 96, 67};
		
		int [] num = {45, 78, 67, 96};
		
		
		for(int i=0; i<arr.length; i++) {
			
			boolean found = false;
			
			for(int j=0; j<num.length; j++) {
				
				if(arr[i]==num[j]) {
					found = true;
					
				}
				if(!found) {
					System.out.println("Missing element: " + arr[i]);
				}
				
			}
		}
	}
}
