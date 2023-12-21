package itransport.image;

import com.glub.secureftp.bean.*;
import java.io.File;
import java.io.PrintStream;

public class SimpleSSLFTP
    implements SSLSessionManager
{

    private SSLCertificate currentCert;

    public static void main(String args[])
    {
        SSLFTP.preSeed();
        String host = null;
        String user = null;
        String pass = null;
        if(args.length < 3)
        {
            host = "136.10.3.68";
            user = "webadmin";
            pass = "web123";
        } else
        {
            host = args[0];
            user = args[1];
            pass = args[2];
        }
        SimpleSSLFTP ftp = new SimpleSSLFTP(host, user, pass);
    }

    public SimpleSSLFTP(String host, String user, String pass)
    {
        currentCert = null;
        SSLFTP sslFTP = new SSLFTP(this, host, 990, (short)0, System.out, System.out);
        try
        {
            sslFTP.connect();
            sslFTP.login(user, pass, null);
            sslFTP.setConnectionType((short)1);
            RemoteFileList rfl = sslFTP.list();
            for(int i = 0; i < rfl.size(); i++)
            {
                System.out.println(rfl.getFile(i).getFileName());
            }

            sslFTP.setDataEncryptionOn(true);
            sslFTP.chdir("test1");
            sslFTP.setConnectionType((short)0);
            rfl = sslFTP.list();
            for(int i = 0; i < rfl.size(); i++)
            {
                System.out.println(rfl.getFile(i).getFileName());
            }

            sslFTP.retrieve("emas284.sql", new File("c:/Inetpub/ftproot/test2", "emas284.sql"), false);
            sslFTP.logout();
        }
        catch(Exception e)
        {
            System.err.println("An error occured: ".concat(String.valueOf(String.valueOf(e.getMessage()))));
        }
    }

    public boolean continueWithCertificateHostMismatch(SSLCertificate cert, String actualHost, String certHost)
    {
        System.out.println("Certificate host mismatch.");
        return true;
    }

    public boolean continueWithExpiredCertificate(SSLCertificate cert)
    {
        System.out.println("Certificate expired.");
        return true;
    }

    public boolean continueWithInvalidCertificate(SSLCertificate cert)
    {
        System.out.println("Certificate invalid.");
        return true;
    }

    public boolean continueWithoutServerCertificate()
    {
        System.out.println("Certificate not sent from server.");
        return true;
    }

    public short newCertificateEncountered(SSLCertificate cert)
    {
        System.out.println("New cert found.");
        return 0;
    }

    public short replaceCertificate(SSLCertificate oldCert, SSLCertificate newCert)
    {
        System.out.println("Replace cert.");
        return 0;
    }

    public void randomSeedIsGenerating()
    {
        System.out.print("The random seed is generating... ");
    }

    public void randomSeedGenerated()
    {
        System.out.println("done.");
    }

    public void setCurrentCertificate(SSLCertificate currentCert)
    {
        this.currentCert = currentCert;
    }
}
