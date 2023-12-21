package com.itransport.dissem;

/**
 * <p>Title: </p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) 2003</p>
 * <p>Company: </p>
 * @author not attributable
 * @version 1.0
 */

import java.net.URL;
import java.net.URLConnection;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.File;

public class genXMLFile implements Runnable
{
  String JspURL = null, fPattern = null, fDir = null, str = null, fName = null, MDStr = null;
  int mInterval = 0;
  URL url = null;
  URLConnection connection = null;
  BufferedReader br = null;
  PrintWriter out = null;

  public static void main(String[] args)
  {
    genXMLFile abc = new genXMLFile("http://192.168.3.210:8081/Dissem/intInf/dissemEPxml.jsp","dissemEPxml","E:/temp",300000);
    //genXMLFile abc = new genXMLFile("https://192.168.3.210/Dissem/intInf/abc.jsp","abc","E:/temp",60);
    abc.start();
  }

  public genXMLFile(String str1, String str2, String str3, int int1)
  {
    JspURL = str1;
    fPattern = str2;
    fDir = str3;
    mInterval = int1;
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
      try
      {
        fName = "_"+fPattern+"_"+genWebSUtility.getDTString();
        MDStr = genWebSUtility.getMD5(fName);
        genWebSFiles.InfoLog.write("File Name:"+fName+" MD5 String:"+MDStr);
        fName = fName+"_"+MDStr+".xml";
        url = new URL(JspURL);
        connection = url.openConnection();
        br = new BufferedReader(new InputStreamReader(connection.getInputStream()));
        out = new PrintWriter(new BufferedWriter(new FileWriter(fDir+"/"+fName)));
        while ((str=br.readLine())!=null)
        {
         out.println(str);
        }
        out.flush();
        br.close();
        out.close();
        new File(fDir,fName).renameTo(new File(fDir,fName.substring(1)));
      }
      catch(Exception e)
      {
        e.printStackTrace();
      }
      //sleep for the required interval
      try
      {
        Thread.sleep(mInterval);
      }
      catch(Exception te)
      {
        te.printStackTrace();
      }
    }
  }
}