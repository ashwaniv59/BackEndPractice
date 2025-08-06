package encryption;

import org.testng.annotations.Test;

import generic_utility.EncryptAndDecryptUtility;

public class AESEnpTest {

	@Test
	public void sampleTest() throws Exception {
		String privateKey="AcO3tEam@j!tu_#1";
		String data="deepak";
		
		EncryptAndDecryptUtility ed= new EncryptAndDecryptUtility();
		System.out.println(ed.encrypt(data, privateKey));
		
		System.out.println(ed.decrypt("JtERKPW2sdon2AZq0qDLtg==", privateKey));
	}
	
	
}
