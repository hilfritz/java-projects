package com.itransport.dissem;

/**
 * <p>Title: </p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) 2003</p>
 * <p>Company: </p>
 * @author not attributable
 * @version 1.0
 */

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.PrintWriter;
import java.io.FileWriter;
import java.io.File;

public class genStaticFile implements Runnable
{
  String DTStr = null;
  String fName = null, MDStr = null;

  String staticDir = null, str = null;
  String[] staticFiles = null;
  int staticInterval = 0, len;
  byte[] buffer = new byte[1024];
  FileInputStream fis = null;
  FileOutputStream fos = null;
  BufferedReader br = null;
  PrintWriter pw = null;

  public static void main(String[] args)
  {
    String[] aaa = new String[1];
    aaa[0] = "http://192.168.3.210:8081/Dissem/intInf/dissemIM.jsp";
    genStaticFile abc = new genStaticFile(aaa,"E:/temp",60);
    abc.start();
  }

  public genStaticFile(String[] files, String dir, int interval)
  {
    staticFiles = files;
    staticDir = dir;
    staticInterval = interval;
  }

  /** starts this thread */
  public void start()
  {
    Thread d = new Thread(this);
    d.start();
  }

  /** main process of the thread */
  public void run()
  {
    while (true)
    {
      DTStr = genWebSUtility.getDTString();
      for (int i=0; i<staticFiles.length; i++)
      {
        try
        {
          fName = staticFiles[i].substring(staticFiles[i].lastIndexOf("/")+1);
          fName = fName.substring(0,fName.indexOf(".")); //remove ".xxx"
          fName = "_" + fName + "_" + DTStr;
          MDStr = genWebSUtility.getMD5(fName);
          genWebSFiles.InfoLog.write("File Name:" + fName + " MD5 String:" + MDStr);
          fName = fName + "_" + MDStr + staticFiles[i].substring(staticFiles[i].lastIndexOf("."));

          //text file
          if (staticFiles[i].endsWith("txt"))
          {
            br = new BufferedReader(new FileReader(staticFiles[i]));
            pw = new PrintWriter(new FileWriter(staticDir+"/"+fName));
            while ((str = br.readLine()) != null)
            {
              pw.println(str);
            }
            br.close();
            pw.close();
          }
          else
          {
            fis = new FileInputStream(staticFiles[i]);
            fos = new FileOutputStream(staticDir + "/" + fName);
            while ( (len = fis.read(buffer)) != -1)
            {
              fos.write(buffer);
              fos.flush();
            }
            fos.flush();
            fis.close();
            fos.close();
          }
          new File(staticDir, fName).renameTo(new File(staticDir, fName.substring(1)));
        }
        catch(Exception se)
        {
          genWebSFiles.InfoLog.write(se);
        }
      }
      //sleep for the required interval
      try
      {
        Thread.sleep(staticInterval);
      }
      catch(Exception te)
      {
        genWebSFiles.InfoLog.write(te);
      }
    }
  }
}