package com.itransport.dissem;

/**
 * <p>Title: </p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) 2003</p>
 * <p>Company: </p>
 * @author not attributable
 * @version 1.0
 */

import itransport.tim.diss.mysqlbean.MySqlSvc;

import java.net.URL;
import java.net.URLConnection;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.InputStreamReader;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.File;
import java.util.Vector;

public class genPGSFiles implements Runnable
{
  private MySqlSvc ms = new MySqlSvc("/usr/local/apache-tomcat-6.0.18/bin/data/websvc.prop", true);
  String JspURL = null, fPattern = null, fDir = null, str = null, fName = null;
  String MDStr = null, companyName = null, companyCMS = null, companyFileName = null;
  int mInterval = 0;
  URL url = null;
  URLConnection connection = null;
  BufferedReader br = null;
  PrintWriter out = null;

  public static void main(String[] args)
  {
    //genPGSFiles abc = new genPGSFiles("http://192.168.3.210:8081/Dissem/intInf/dissemPGSxml.jsp","dissemEPxml","E:/temp",300000,"wdy");
    //genXMLFile abc = new genXMLFile("https://192.168.3.210/Dissem/intInf/abc.jsp","abc","E:/temp",60);
    //abc.start();
  }

  public genPGSFiles(String mURL, String mPattern, String mDir, int int1)
  {
    JspURL = mURL;
    fPattern = mPattern;
    fDir = mDir;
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
    String dtString = null, companyName = null;

    while (true)
    {
      try
      {
        dtString = genWebSUtility.getDTString();
        
        Vector PGSVec = ms.retrievePGSUsers();
        ms.disconnect();
        
        //generate XML for each company
        for (int i=0; i<PGSVec.size(); i++)
        {
          companyName = (String)PGSVec.get(i);
          fName = "_"+fPattern+"_"+companyName+"_"+genWebSUtility.getDTString();
          MDStr = genWebSUtility.getMD5(fName);
          genWebSFiles.InfoLog.write("File Name:"+fName+" MD5 String:"+MDStr);
          fName = fName+"_"+MDStr+".xml";
          url = new URL(JspURL+"?j_username="+companyName);
          connection = url.openConnection();
          br = new BufferedReader(new InputStreamReader(connection.getInputStream()));
          out = new PrintWriter(new BufferedWriter(new FileWriter(fDir+"/"+fName)));
          while ((str=br.readLine())!=null)
          {
            out.println(str);
          }
          br.close();
          out.close();
          new File(fDir,fName).renameTo(new File(fDir,fName.substring(1)));
        }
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