package itransport.erprates;

/**
 * <p>Title: </p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) 2003</p>
 * <p>Company: </p>
 * @author: Wang Dongyun
 * @version 1.0
 */

import com.glub.secureftp.bean.*;
import java.io.File;

public class secureFTP implements SSLSessionManager 
{
  private SSLFTP _sslFTP = null;
  private SSLCertificate _currentCert = null;
  private String _host = null;
  private String _user = null;
  private String _pass = null;
  private int _port = 0;

  public static void main (String[] args)
  {
    if (args.length<8)
    {
      System.out.println("Usage: itransport.erprates.secureFTP hostname,username,password,portnumber,localdir,localfile,remotedir,remotefile");
    }
    try
    {
      //securedFTP sf = new securedFTP("host","user","pass",Integer.parseInt("port"));
      //sf.doPut("localDir","localFileName","remoteDir","remoteFileName",true,true);
      secureFTP sf = new secureFTP("136.10.3.68", "webadmin", "web123",
                                   Integer.parseInt("990"));
      sf.logIn();
      //sf.doPut("local_dir","local_file","remote_dir","remote_file",passive_mode);
      sf.doPut("../data", "erpscheme.txt", "/export/home/webadmin/images/emas",
               "erpscheme", true);
      //sf.doGet("e:/project", "tihub.pro", "/test1", "tihub.pro", true);
      sf.logOut();
    }
    catch(Exception e)
    {
      e.printStackTrace();
    }
  }

  //secureFTP constructor
  public secureFTP (String host, String user, String pass, int port)
  {
    SSLFTP.preSeed();
    _host = host;
    _user = user;
    _pass = pass;
    _port = port;
  }

  //login to the remote FTP server
  public void logIn() throws Exception
  {
    try
    {
      _sslFTP = new SSLFTP(this, _host, _port, SSLFTP.IMPLICIT_CONNECTION);
      _sslFTP.connect();
      _sslFTP.login(_user,_pass);
    }
    catch(Exception e)
    {
      throw e;
    }
  }

  //upload file to the remote FTP server
  public void doPut(String localDir, String localFileName, String remoteDir, String remoteFileName, boolean passiveMode) throws Exception
  {
    try 
    {
      //sslFTP.setConnectionType( FTP.ACTIVE_CONNECTION_TYPE );
      _sslFTP.chdir(remoteDir);
      if (passiveMode)
      {
        _sslFTP.setConnectionType(FTP.PASV_CONNECTION_TYPE);
      }
      else
      {
        _sslFTP.setConnectionType(FTP.ACTIVE_CONNECTION_TYPE);
      }
      _sslFTP.ascii();
      //put file to FTP server
      _sslFTP.store(new File(localDir,localFileName),remoteFileName,false);
    }
    catch ( Exception e ) 
    {
      System.err.println("An error occured: " + e.getMessage());
      throw e;
    }
  }
  
  public void logOut() throws Exception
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

  public boolean continueWithCertificateHostMismatch( SSLCertificate cert,
      String actualHost, String certHost ) 
  {
    System.out.println("Certificate host mismatch.");
    return true;
  }

  public boolean continueWithExpiredCertificate( SSLCertificate cert ) 
  {
    System.out.println("Certificate expired.");
    return true;
  }

  public boolean continueWithInvalidCertificate( SSLCertificate cert ) 
  {
    System.out.println("Certificate invalid.");
    return true;
  }

  public boolean continueWithoutServerCertificate() 
  {
    System.out.println("Certificate not sent from server.");
    return true;
  }

  public short newCertificateEncountered( SSLCertificate cert ) 
  {
    System.out.println("New cert found.");
    return SSLSessionManager.ALLOW_CERTIFICATE;
  }

  public short replaceCertificate( SSLCertificate oldCert, SSLCertificate newCert) 
  {
    System.out.println("Replace cert.");
    return SSLSessionManager.ALLOW_CERTIFICATE;
  }

  public void randomSeedIsGenerating() 
  {
    System.out.print("The random seed is generating... ");
  }

  public void randomSeedGenerated() 
  {
    System.out.println("done.");
  }

  public void setCurrentCertificate( SSLCertificate currentCert ) 
  {
    this._currentCert = currentCert;
  }
}