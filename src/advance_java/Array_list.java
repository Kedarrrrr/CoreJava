package advance_java;

import java.util.*;

public class Array_list {

	public static void main(String[]args) {
		List<Integer> arr = new ArrayList<>();
		arr.add(2);
		arr.add(1,16);
		arr.get(1);
		boolean x = arr.contains(16);
		System.out.println(arr);
		System.out.println(x);
	}
}
