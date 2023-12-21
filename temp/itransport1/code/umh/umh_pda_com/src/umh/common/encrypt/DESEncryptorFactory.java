package umh.common.encrypt;

public class DESEncryptorFactory 
{
	public static final String PASSPHRASE = "PASSPHRASE";
	public static final String RANDOM = "RANDOM";
	public static final String PKCS = "PKCS";

	private static DESEncryptorFactory instance = null;

	public static DESEncryptorFactory getInstance()
	{
		if (instance == null)
		{
			instance = new DESEncryptorFactory();
		}

		return instance;
	}

	public DESEncrypt create(String encryptorType)
	{
		DESEncrypt desEncrypt= null;

		if (PASSPHRASE.equalsIgnoreCase(encryptorType))
		{
			desEncrypt = new DESEncryptorPBEMD5();
		}
		else if (RANDOM.equalsIgnoreCase(encryptorType))
		{
			desEncrypt = new DESEncryptorKey();
		}
		else if (PKCS.equalsIgnoreCase(encryptorType))
		{
			desEncrypt = new DESEncryptorPKCS();
		}

		return desEncrypt;
	}
}
