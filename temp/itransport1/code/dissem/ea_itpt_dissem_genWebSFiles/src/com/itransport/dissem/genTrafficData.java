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

public class genTrafficData implements Runnable
{
  String fDir = null, str = null, MDStr = null;
  String[] TrafficURL = null, TrafficPattern = null, fName = null;
  int mInterval = 0, JSPNo = 0, sleepTime = 0;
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

  public genTrafficData(String str3, int intl, int no, String[] str4, String[] str5, int sTime)
  {
    fDir = str3;
    mInterval = intl;
    JSPNo = no;
    TrafficURL = str4;
    TrafficPattern = str5;
    fName = new String[JSPNo];
    sleepTime = sTime;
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
    String currTime = "2000-01-01 00:00:00.0", getTime = null;
    while (true)
    {
      try
      {
        //get traffic timestamp
        url = new URL(TrafficURL[0]);
        connection = url.openConnection();
        br = new BufferedReader(new InputStreamReader(connection.getInputStream()));
        while ((str=br.readLine())!=null)
        {
            if (str.indexOf("<Date>")!=-1)
            {
              getTime = str.substring(str.indexOf("<Date>")+6,str.indexOf("</Date>"));
              break;
            }
        }
        br.close();

        if(getTime!=null && !getTime.equals(currTime)) //timestamp change
        {
          //wait for data write complete
          try
          {
            Thread.sleep(sleepTime);
          }
          catch(Exception te)
          {
            te.printStackTrace();
          }

          currTime = getTime;
          for (int i=0; i<JSPNo; i++)
          {
            fName[i] = "_"+TrafficPattern[i]+"_"+genWebSUtility.getDTString();
            MDStr = genWebSUtility.getMD5(fName[i]);
            genWebSFiles.InfoLog.write("File Name:"+fName[i]+" MD5 String:"+MDStr);
            fName[i] = fName[i]+"_"+MDStr+".xml";
            url = new URL(TrafficURL[i]);
            connection = url.openConnection();
            br = new BufferedReader(new InputStreamReader(connection.getInputStream()));
            out = new PrintWriter(new BufferedWriter(new FileWriter(fDir+"/"+fName[i])));
            while ((str=br.readLine())!=null)
            {
              out.println(str);
            }
            br.close();
            out.close();
          }
          for (int i=0; i<JSPNo; i++)
          {
            new File(fDir, fName[i]).renameTo(new File(fDir, fName[i].substring(1)));
          }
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
