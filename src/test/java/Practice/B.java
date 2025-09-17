package Practice;

import org.testng.annotations.Test;

public class B {
	@Test
	public static B a() {
		System.out.println("===Execute method a===");
		return new B();
	}
	public static B b() {
		System.out.println("===Execute method b===");
		return new B();
	}
	public static C c() {
		System.out.println("===Execute method c===");
		return new C();
	}
}
