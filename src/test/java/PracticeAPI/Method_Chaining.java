package PracticeAPI;

import org.testng.annotations.Test;

import static Practice.B.*;

public class Method_Chaining {
	
	@Test
	public void sampleTest() {
		//B b1 = new B();
		a().b().c().d();
		
	}

}
