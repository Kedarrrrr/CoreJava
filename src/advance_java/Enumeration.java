package advance_java;
/* 
 Enum methods:
 days.Tuesday.ordinal()
 days.values()-returns enum array*/
public class Enumeration {

	enum days{
		Sunday, Monday, Tuesday, Wensday, Thursday, Friday, Saturday
	}
	public static void main(String[] args) {
		days day = days.Monday;
		System.out.println(day);
		
		days [] d = days.values();
		
		for(days i:d) {
			System.out.println(i);
		}
		
		System.out.println(days.Tuesday.ordinal());
	}
}
