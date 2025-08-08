package app13;

import java.util.Iterator;

class A extends Thread{
	
	@Override
	public void run() {
	for(int i = 1; i < 1000; i++) {
		
		System.out.println(i);
	  }
	}
	
}
public class M3 {
	public static void main(String[] args) {
		A a1 = new A();
	}
}
