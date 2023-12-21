package umh.common.encrypt;

public interface DESEncrypt 
{
	public String encrypt(String text);
	
	public String encrypt(String text, String passPhrase);

	public String decrypt(String text);
	
	public String decrypt(String text, String passPhrase);
}
