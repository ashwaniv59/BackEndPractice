package generic_utility;
import java.util.Base64;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

public class EncryptAndDecryptUtility {
	/**
	 * @author Ashwani Verma
	 * @param input
	 * @param secretKey
	 * @return
	 * @throws Exception
	 * @throws Exception
	 * private key : AcO3tEam@j!tu_#1
	 */
	public String encrypt(String input,String secretKey) throws Exception, Exception {
		try {
			SecretKeySpec secretKeySpec=new SecretKeySpec(secretKey.getBytes(),"AES");
			IvParameterSpec ivParameterSpec=new IvParameterSpec("4234567890123456".getBytes());
			Cipher cipher=Cipher.getInstance("AES/CBC/PKCS5Padding");
			cipher.init(Cipher.ENCRYPT_MODE, secretKeySpec,ivParameterSpec);
			byte[] encrypted=cipher.doFinal(input.getBytes());
			return Base64.getEncoder().encodeToString(encrypted);
		} catch(Exception e) {
			throw new RuntimeException("Error while encrypting: "+e.getMessage(),e);
		}
	}
	
	/** 
	 * @author Ashwani Verma
	 * @param input
	 * @param secretKey
	 * @return
	 * @throws Exception
	 * @throws Exception
	 * private key : AcO3tEam@j!tu_#1
	 */
	public String decrypt(String input,String secretKey) throws Exception, Exception {
		try {
			SecretKeySpec secretKeySpec=new SecretKeySpec(secretKey.getBytes(),"AES");
			IvParameterSpec ivParameterSpec=new IvParameterSpec("4234567890123456".getBytes());
			Cipher cipher=Cipher.getInstance("AES/CBC/PKCS5Padding");
			cipher.init(Cipher.ENCRYPT_MODE, secretKeySpec,ivParameterSpec);
			byte[] decrypted=cipher.doFinal(Base64.getDecoder().decode(input));
			return new String (decrypted);
		} catch (Exception e) {
			throw new RuntimeException("Error while decrypting: "+e.getMessage(),e);
		
	}
	
}
}
