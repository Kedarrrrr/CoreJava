package nqt_challenge;

public class Second_largest {
	
	public static void main(String[]args) {
		
		int sl = Integer.MIN_VALUE;
		int l = Integer.MIN_VALUE;
		
		int [] arr = {9, 8, 2, 101, 100};
		
		for(int i=0; i<arr.length; i++) {
			if(arr[i]>l) {
				sl=l;
				l=arr[i];
			}else if(arr[i]>sl&&arr[i]!=l) {
				sl=arr[i];
			}
		}
		System.out.println("Second Largest: " + sl);
	}
}
