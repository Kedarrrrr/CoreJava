package nqt_challenge;

public class Second_largest {
	
	public static void main(String[]args) {
		
		int s = 0;
		int l = 0;
		
		int [] arr = {121, 45, 1, 67, 13, -120};
		
		for(int i=0; i<arr.length; i++) {
			if(arr[i]>l) {
				s=l;
				l=arr[i];
			}else if(arr[i]>s && arr[i]<l) {
				s=arr[i];
			}
		}
		System.out.println("First Largest: "+ l);
		System.out.println("second Largest: "+ s);

	}
}
