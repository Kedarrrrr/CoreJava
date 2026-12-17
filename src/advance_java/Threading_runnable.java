package advance_java;

class A implements Runnable{

	public void run() {
		for(int i=1; i<=100; i++) {
			System.out.println("Hi");
			try {
				Thread.sleep(10);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}
}

class B implements Runnable{
	
	public void run() {
		for(int i=1; i<=100; i++) {
			System.out.println("Hello");
			try {
				Thread.sleep(10);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}
}

public class Threading_runnable {

	public static void main(String [] arg) {
		Runnable obj1 = new A();
		Runnable obj2 = new B();
		
		Thread t1 = new Thread(obj1);
		Thread t2 = new Thread(obj2);
		
		t1.start();
		t2.start();
	}
}
