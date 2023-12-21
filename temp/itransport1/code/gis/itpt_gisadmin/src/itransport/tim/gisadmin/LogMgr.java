package itransport.tim.gisadmin;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintStream;

public class LogMgr
{
  private String currentDate;
  private FileOutputStream logFile;
  private String orgLogName;

  public LogMgr(String paramString)
  {
    int i = 0;

    this.orgLogName = paramString;
    this.currentDate = new LogDate().getYYYYMMDD();
    try {
      i = this.orgLogName.lastIndexOf('.');
      paramString = this.orgLogName.substring(0, i).concat(this.currentDate).concat(this.orgLogName.substring(i));

      this.logFile = new FileOutputStream(paramString, true);
    } catch (IOException localIOException) {
      System.out.println(super.getClass().getName());
    }
  }

  public synchronized boolean appendLog()
  {
    return appendLog(" ");
  }

  public synchronized boolean info(String paramString1, String paramString2)
  {
    return appendLog("INFO - " + paramString1 + " - " + paramString2);
  }

  public synchronized boolean debug(String paramString1, String paramString2)
  {
    return appendLog("DEBUG - " + paramString1 + " - " + paramString2);
  }

  public synchronized boolean error(String paramString1, String paramString2)
  {
    return appendLog("ERROR - " + paramString1 + " - " + paramString2);
  }

  public synchronized boolean appendLog(String paramString)
  {
    int i = 0;

    if (!paramString.equalsIgnoreCase("")) {
      paramString = new LogDate().getHH_MM_SS_MS().concat("\t").concat(paramString).concat("\n");
    }
    if (!this.currentDate.equalsIgnoreCase(new LogDate().getYYYYMMDD())) {
      this.currentDate = new LogDate().getYYYYMMDD();
      try {
        this.logFile.close();
        i = this.orgLogName.lastIndexOf('.');
        String str = this.orgLogName.substring(0, i).concat(this.currentDate).concat(this.orgLogName.substring(i));

        this.logFile = new FileOutputStream(str, true);
      } catch (IOException localIOException1) {
        System.out.println(super.getClass().getName());
        return false;
      }
    }
    try
    {
      System.out.println(paramString);
      this.logFile.write(paramString.getBytes());
      this.logFile.flush();
    } catch (IOException localIOException2) {
      System.out.println(super.getClass().getName());
      return false;
    }

    return true;
  }

  public void closeLog()
  {
    try {
      this.logFile.close();
    }
    catch (IOException localIOException)
    {
    }
  }
}