package itransport.image.kpe;

import com.sun.crypto.provider.SunJCE;
import java.io.IOException;
import java.io.PrintStream;
import java.security.Security;
import javax.crypto.*;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.PBEParameterSpec;
import sun.misc.BASE64Decoder;
import sun.misc.BASE64Encoder;

public class JCU
{

    private byte salt[] = {
        -44, -93, -1, -98, 18, -57, -48, -124
    };
    private Cipher c;
    private PBEParameterSpec paramSpec;
    private SecretKey passwordKey;

    public JCU()
    {
        String password = "iTransport";
        Security.addProvider(new SunJCE());
        try
        {
            paramSpec = new PBEParameterSpec(salt, 20);
            PBEKeySpec keySpec = new PBEKeySpec(password.toCharArray());
            SecretKeyFactory kf = SecretKeyFactory.getInstance("PBEWithMD5AndDES");
            passwordKey = kf.generateSecret(keySpec);
            c = Cipher.getInstance("PBEWithMD5AndDES");
        }
        catch(Exception e)
        {
            System.out.println(String.valueOf(String.valueOf((new StringBuffer("Caught exception '")).append(e).append("' with message '").append(e.getMessage()).append("'."))));
            e.printStackTrace();
        }
    }

    public String encrypt(String str)
        throws Exception
    {
        c.init(1, passwordKey, paramSpec);
        try
        {
            byte utf8[] = str.getBytes("UTF8");
            byte enc[] = c.doFinal(utf8);
            String s = (new BASE64Encoder()).encode(enc);
            return s;
        }
        catch(BadPaddingException badpaddingexception) { }
        catch(IllegalBlockSizeException illegalblocksizeexception) { }
        catch(IOException ioexception) { }
        return null;
    }

    public String decrypt(String str)
        throws Exception
    {
        c.init(2, passwordKey, paramSpec);
        try
        {
            byte dec[] = (new BASE64Decoder()).decodeBuffer(str);
            byte utf8[] = c.doFinal(dec);
            String s = new String(utf8, "UTF8");
            return s;
        }
        catch(BadPaddingException badpaddingexception) { }
        catch(IllegalBlockSizeException illegalblocksizeexception) { }
        catch(IOException ioexception) { }
        return null;
    }

    public static void main(String args[])
    {
        JCU jcu = new JCU();
        if(args.length > 0)
        {
            if(args.length == 2 && args[0].equalsIgnoreCase("-e") && args[1].length() > 0)
            {
                try
                {
                    String sOut = "";
                    sOut = jcu.encrypt(args[1]);
                    System.out.println("-----------------------------------------");
                    if(sOut == null)
                    {
                        System.out.println("Encrypt failed !");
                    } else
                    {
                        System.out.println(String.valueOf(String.valueOf((new StringBuffer(String.valueOf(String.valueOf(args[1])))).append(" => ").append(sOut))));
                    }
                    System.out.println("-----------------------------------------");
                }
                catch(Exception e)
                {
                    System.out.println(String.valueOf(String.valueOf((new StringBuffer("Caught exception '")).append(e).append("' with message '").append(e.getMessage()).append("'."))));
                }
            } else
            {
                System.out.println("Usage: [-e] [password]");
            }
        }
    }
}
