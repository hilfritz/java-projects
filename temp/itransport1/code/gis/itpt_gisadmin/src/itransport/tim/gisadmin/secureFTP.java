package itransport.tim.gisadmin;

import com.glub.secureftp.bean.RemoteFile;
import com.glub.secureftp.bean.RemoteFileList;
import com.glub.secureftp.bean.SSLCertificate;
import com.glub.secureftp.bean.SSLFTP;
import com.glub.secureftp.bean.SSLSessionManager;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.util.Properties;

public class secureFTP
  implements SSLSessionManager
{
  private String _srcFile = null;
  private String _desFile = null;
  private SSLFTP _sslFTP;
  private SSLCertificate _currentCert;
  private String _host;
  private String _user;
  private String _pass;
  private int _port;
  private String _localDir;
  private String _remoteDir;
  private boolean _passiveMode;
  private String _flagFile;
  private String _logFile;
  private LogMgr logMgr;
  private String _ignoreFiles;
  private File _flagFileRef;

  public static void main(String[] paramArrayOfString)
  {
    try
    {
      System.out.println("Property file = " + paramArrayOfString[0]);
      SSLFTP.preSeed();
      secureFTP localsecureFTP = new secureFTP(paramArrayOfString[0], paramArrayOfString[1]);
      localsecureFTP.logIn();
      if (paramArrayOfString[1].equalsIgnoreCase("GET"))
        localsecureFTP.doMultiGet();
      else
        localsecureFTP.doPut();
      localsecureFTP.logOut();
    }
    catch (Exception localException)
    {
      localException.printStackTrace();
    }
  }

  public secureFTP(String paramString1, String paramString2, String paramString3, int paramInt)
  {
    this._sslFTP = null;
    this._currentCert = null;
    this._host = null;
    this._user = null;
    this._pass = null;
    this._port = 0;
    this._localDir = null;
    this._remoteDir = null;
    this._passiveMode = false;
    this._flagFile = null;
    this._logFile = null;
    this.logMgr = null;
    this._ignoreFiles = null;
    this._flagFileRef = null;
    this._host = paramString1;
    this._user = paramString2;
    this._pass = paramString3;
    this._port = paramInt;
  }

  public secureFTP(String paramString1, String paramString2)
    throws Exception
  {
    this._sslFTP = null;
    this._currentCert = null;
    this._host = null;
    this._user = null;
    this._pass = null;
    this._port = 0;
    this._localDir = null;
    this._remoteDir = null;
    this._passiveMode = false;
    this._flagFile = null;
    this._logFile = null;
    this.logMgr = null;
    this._ignoreFiles = null;
    this._flagFileRef = null;
    configSFTP(paramString1, paramString2);
    if (paramString2 != null)
      return;
    try
    {
      this._flagFileRef.delete();
    }
    catch (Exception localException)
    {
      this.logMgr.error(super.getClass().getName(), localException.getMessage());
      throw localException;
    }
  }

  public void logIn()
    throws Exception
  {
    try
    {
    	short x = 0;
      this._sslFTP = new SSLFTP(this, this._host, this._port, x);
      this._sslFTP.connect();
      this._sslFTP.login(this._user, this._pass);
      this.logMgr.info(super.getClass().getName(), "Secure FTP Login ");
    }
    catch (Exception localException)
    {
      this.logMgr.error(super.getClass().getName(), localException.getMessage());
      throw localException;
    }
  }

  public void doPut()
    throws Exception
  {
    try
    {
      if (this._passiveMode)
      {
    	  short x = 0;
        this._sslFTP.setConnectionType(x);
      }
      else
      {
    	  short x = 1;
        this._sslFTP.setConnectionType(x);
      }
      this._sslFTP.binary();
      this._sslFTP.store(new File(this._srcFile), this._desFile, false);
      this.logMgr.info(super.getClass().getName(), "Secure FTP Store File ");
    }
    catch (Exception localException)
    {
      System.err.println("An error occured: " + localException.getMessage());
      throw localException;
    }
  }

  public void logOut()
    throws Exception
  {
    try
    {
      this._sslFTP.logout();
    }
    catch (Exception localException)
    {
      this.logMgr.error(super.getClass().getName(), localException.getMessage());
      throw localException;
    }
  }

  public void doGet(String paramString1, String paramString2, String paramString3, String paramString4, boolean paramBoolean)
  {
    try
    {
      this._sslFTP.chdir(paramString3);
      if (paramBoolean) {
    	  short x = 0;
        this._sslFTP.setConnectionType(x);
      }  
      else {
    	  short x = 1;
        this._sslFTP.setConnectionType(x);
      }  
      this._sslFTP.binary();
      this._sslFTP.retrieve(paramString4, new File(paramString1, paramString2), false);
    }
    catch (Exception localException)
    {
      System.err.println("An error occured: " + localException.getMessage());
    }
  }

  public void doMultiGet()
    throws Exception
  {
    Object localObject1 = null;
    Object localObject2 = null;
    Object localObject3 = null;
    Object localObject4 = null;
    try
    {
      this.logMgr.info(super.getClass().getName(), "Change to remote dir: " + this._remoteDir);
      this._sslFTP.chdir(this._remoteDir);
      this.logMgr.info(super.getClass().getName(), "Set PASV mode: " + this._passiveMode);
      if (this._passiveMode) {
    	  short x = 0;
        this._sslFTP.setConnectionType(x);
      }  
      else {
    	  short x = 1;
        this._sslFTP.setConnectionType(x);
      }
      this.logMgr.info(super.getClass().getName(), "List Remote Files:");
      RemoteFileList localRemoteFileList = this._sslFTP.list();
      this.logMgr.info(super.getClass().getName(), "There are total " + localRemoteFileList.size() + " files in Staging Server");
      this.logMgr.info(super.getClass().getName(), "Set transmission mode: binary");
      this._sslFTP.binary();
      for (int i = 0; i < localRemoteFileList.size(); ++i)
      {
        String str = localRemoteFileList.getFile(i).getFileName();
        this.logMgr.info(super.getClass().getName(), "Remote File is : " + str);
        if (this._ignoreFiles.indexOf(str.substring(str.indexOf("."))) < 0)
        {
          this.logMgr.info(super.getClass().getName(), "Extracting " + i + ": " + str);
          this._sslFTP.retrieve(str, new File(this._localDir, str), false);
        }
        else {
          this.logMgr.info(super.getClass().getName(), "Ignore     " + i + ": " + str);
        }
      }

      this.logMgr.info(super.getClass().getName(), "Secure FTP complete");
      this._flagFileRef.createNewFile();
    }
    catch (Exception localException)
    {
      this.logMgr.error(super.getClass().getName(), localException.getMessage());
      throw localException;
    }
  }

  public void doDeleteAllImage(String paramString)
  {
    Object localObject1 = null;
    Object localObject2 = null;
    try
    {
      this._sslFTP.chdir(paramString);
      RemoteFileList localRemoteFileList = this._sslFTP.list();
      for (int i = 0; i < localRemoteFileList.size(); ++i)
      {
        String str = localRemoteFileList.getFile(i).getFileName();
        if ((!str.equals(".")) && (!str.equals("..")) && (str.indexOf("jpg") != -1) && (!str.equals("J000.jpg"))) {
          this._sslFTP.delete(localRemoteFileList.getFile(i).getFileName());
        }
      }
    }
    catch (Exception localException)
    {
      System.err.println("An error occured: " + localException.getMessage());
    }
  }

  public boolean continueWithCertificateHostMismatch(SSLCertificate paramSSLCertificate, String paramString1, String paramString2)
  {
    System.out.println("Certificate host mismatch.");
    return true;
  }

  public boolean continueWithExpiredCertificate(SSLCertificate paramSSLCertificate)
  {
    System.out.println("Certificate expired.");
    return true;
  }

  public boolean continueWithInvalidCertificate(SSLCertificate paramSSLCertificate)
  {
    System.out.println("Certificate invalid.");
    return true;
  }

  public boolean continueWithoutServerCertificate()
  {
    System.out.println("Certificate not sent from server.");
    return true;
  }

  public short newCertificateEncountered(SSLCertificate paramSSLCertificate)
  {
    System.out.println("New cert found.");
    return 0;
  }

  public short replaceCertificate(SSLCertificate paramSSLCertificate1, SSLCertificate paramSSLCertificate2)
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

  public void setCurrentCertificate(SSLCertificate paramSSLCertificate)
  {
    this._currentCert = paramSSLCertificate;
  }

  private void configSFTP(String paramString1, String paramString2)
    throws Exception
  {
    Object localObject = null;
    Properties localProperties = null;
    try
    {
      FileInputStream localFileInputStream = new FileInputStream(paramString1);
      localProperties = new Properties();
      localProperties.load(localFileInputStream);
      localFileInputStream.close();
    }
    catch (IOException localIOException)
    {
      localIOException.printStackTrace();
      System.exit(0);
    }
    try
    {
      this._logFile = localProperties.getProperty("securedFTP.logFile").trim();
      this.logMgr = new LogMgr(this._logFile);
      this.logMgr.info(super.getClass().getName(), "Log File = " + this._logFile);
      this._host = localProperties.getProperty("securedFTP.host").trim();
      this.logMgr.info(super.getClass().getName(), "Host = " + this._host);
      this._user = localProperties.getProperty("securedFTP.user").trim();
      this.logMgr.info(super.getClass().getName(), "User = " + this._user);
      this._pass = localProperties.getProperty("securedFTP.pass").trim();
      this.logMgr.info(super.getClass().getName(), "Pass = " + this._pass);
      try
      {
        this._port = Integer.parseInt(localProperties.getProperty("securedFTP.port").trim());
      }
      catch (Exception localException1)
      {
        this._port = 990;
      }
      this.logMgr.info(super.getClass().getName(), "Port = " + this._port);
      try
      {
        if (localProperties.getProperty("securedFTP.passiveMode").trim().equalsIgnoreCase("true"))
          this._passiveMode = true;
        else
          this._passiveMode = false;
      }
      catch (Exception localException2)
      {
        this._passiveMode = false;
      }
      this.logMgr.info(super.getClass().getName(), "Passive Mode = " + this._passiveMode);

      if (paramString2.equalsIgnoreCase("GET"))
      {
        this._localDir = localProperties.getProperty("securedFTP.localDir").trim();
        this.logMgr.info(super.getClass().getName(), "Local Dir = " + this._localDir);
        this._remoteDir = localProperties.getProperty("securedFTP.remoteDir").trim();
        this.logMgr.info(super.getClass().getName(), "Remote Dir = " + this._remoteDir);
        this._ignoreFiles = localProperties.getProperty("securedFTP.ignoreFileExtension").trim();
        this.logMgr.info(super.getClass().getName(), "Ignore Files = " + this._ignoreFiles);
        this._flagFile = localProperties.getProperty("securedFTP.flagFile").trim();
        this.logMgr.info(super.getClass().getName(), "Flag File = " + this._flagFile);
        this._flagFileRef = new File(this._flagFile);
        this.logMgr.info(super.getClass().getName(), this._flagFile + " is to flag whether FTP is completed");
      }
      else
      {
        this._srcFile = localProperties.getProperty("securedFTP.srcFileName").trim();
        this._srcFile = this._srcFile.substring(1, this._srcFile.length() - 1);
        this.logMgr.info(super.getClass().getName(), "Src File = " + this._srcFile);
        this._desFile = localProperties.getProperty("securedFTP.desFileName").trim();
        this._desFile = this._desFile.substring(1, this._desFile.length() - 1);
        this.logMgr.info(super.getClass().getName(), "Des File = " + this._desFile);
      }
    }
    catch (Exception localException3)
    {
      this.logMgr.error(super.getClass().getName(), localException3.getMessage());
      throw localException3;
    }
  }
}