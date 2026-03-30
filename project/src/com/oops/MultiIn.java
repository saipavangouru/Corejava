package com.oops;

interface In1{
	void method1();
	void method2();
}
interface In2{
	void method2();
	void method3();
}
interface In3 extends In1,In2{
	
}
public class MultiIn implements In3 {

	public static void main(String[] args) {
		In3 in=new MultiIn();
		in.method1();
		in.method2();
		in.method3();
		

	}

	@Override
	public void method1() {
		System.out.println("Method1 Called");
	}

	@Override
	public void method2() {
		System.out.println("Method2 Called");
		
	}

	@Override
	public void method3() {
		System.out.println("Method2 Called");
	}

}
