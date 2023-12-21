package itransport.image;

import com.glub.secureftp.bean.*;
import java.io.File;
import java.io.PrintStream;

// Referenced classes of package itransport.image:
//            FTPAbortThread

public class secureFTP
    implements SSLSessionManager
{

    private SSLFTP _sslFTP;
    private SSLCertificate _currentCert;
    private String _host;
    private String _user;
    private String _pass;
    private int _port;
    private String _remoteDir;
    private boolean _passiveMode;
    private int _timeout;

    public static void main(String args[])
    {
        try
        {
            SSLFTP.preSeed();
            System.out.println("after generate seed");
            secureFTP sf = new secureFTP("192.168.3.155", "tt0103", "tt0103", Integer.parseInt("990"), "test2", true, 2);
            System.out.println("before login");
            sf.logIn();
            System.out.println("before put");
            sf.doPut("c:/Inetpub/ftproot/test1", "45521109.jpg", "45521109.jpg", true);
            System.out.println("finished secure FTP");
            sf.logOut();
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }

    public secureFTP(String host, String user, String pass, int port, String remoteDir, boolean passiveMode, int timeout)
    {
        _sslFTP = null;
        _currentCert = null;
        _host = null;
        _user = null;
        _pass = null;
        _port = 0;
        _remoteDir = null;
        _host = host;
        _user = user;
        _pass = pass;
        _port = port;
        _remoteDir = remoteDir;
        _passiveMode = passiveMode;
        _timeout = timeout;
    }

    public void logIn()
        throws Exception
    {
        try
        {
            _sslFTP = new SSLFTP(this, _host, _port, (short)0);
            _sslFTP.connect();
            _sslFTP.login(_user, _pass);
            _sslFTP.chdir(_remoteDir);
            if(_passiveMode)
            {
                _sslFTP.setConnectionType((short)0);
            } else
            {
                _sslFTP.setConnectionType((short)1);
            }
            _sslFTP.binary();
        }
        catch(Exception e)
        {
            throw e;
        }
    }

    public void doPut(String localDir, String localFileName, String remoteFileName, boolean deleteOldFiles)
        throws Exception
    {
        try
        {
            FTPAbortableTransfer _abort = new FTPAbortableTransfer();
            FTPAbortThread m_FTPAbortThread = new FTPAbortThread(_sslFTP, _abort, _timeout);
            m_FTPAbortThread.setFlag(true);
            m_FTPAbortThread.start();
            _sslFTP.store(new File(localDir, localFileName), remoteFileName, false, _abort);
            m_FTPAbortThread.setFlag(false);
            System.out.println("6");
        }
        catch(FTPException fe)
        {
            fe.printStackTrace();
            throw fe;
        }
        catch(Exception e)
        {
            throw e;
        }
    }

    public void logOut()
        throws Exception
    {
        try
        {
            _sslFTP.logout();
        }
        catch(Exception e)
        {
            throw e;
        }
    }

    public void doGet(String localDir, String localFileName, String remoteFileName)
        throws Exception
    {
        try
        {
            FTPAbortableTransfer _abort = new FTPAbortableTransfer();
            FTPAbortThread m_FTPAbortThread = new FTPAbortThread(_sslFTP, _abort, _timeout);
            m_FTPAbortThread.setFlag(true);
            m_FTPAbortThread.start();
            _sslFTP.retrieve(remoteFileName, new File(localDir, localFileName), false, _abort);
            m_FTPAbortThread.setFlag(false);
        }
        catch(FTPException fe)
        {
            fe.printStackTrace();
            throw fe;
        }
        catch(Exception e)
        {
            throw e;
        }
    }

    public void doDeleteAllImage(String remoteDir)
    {
        String fileName = null;
        RemoteFileList rfl = null;
        try
        {
            _sslFTP.chdir(remoteDir);
            rfl = _sslFTP.list();
            for(int i = 0; i < rfl.size(); i++)
            {
                fileName = rfl.getFile(i).getFileName();
                if(!fileName.equals(".") && !fileName.equals("..") && fileName.indexOf("jpg") != -1 && !fileName.equals("J000.jpg"))
                {
                    _sslFTP.delete(rfl.getFile(i).getFileName());
                }
            }

        }
        catch(Exception e)
        {
            System.out.println("An error occured: ".concat(String.valueOf(String.valueOf(e.getMessage()))));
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
        _currentCert = currentCert;
    }
}
