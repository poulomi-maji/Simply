package encryption;

import org.testng.annotations.Test;

public class ASEEnpTest {
	
	@Test
	public void sampleTest() throws Exception {
		String privateKey = "Ac03tEam@j!tu_#1";
		String data = "{\"name\" : \"Poulomi\",\"id\":\"tp_1\"}";
		
		EncrypAndDecryptUtility ed = new EncrypAndDecryptUtility();
		System.out.println(ed.encrypt(data, privateKey));
		
		System.out.println(ed.decrypt("f9IUt8JeQSQDezv69renObkFTu75rgizI6QW/vgvEcqk+jLC1O8AdbMyoB063y7V", privateKey));
	}

}
