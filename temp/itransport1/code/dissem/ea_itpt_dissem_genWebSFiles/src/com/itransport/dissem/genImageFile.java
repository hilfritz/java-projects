package com.itransport.dissem;

/**
 * <p>Title: </p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) 2003</p>
 * <p>Company: </p>
 * @author not attributable
 * @version 1.0
 */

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
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.FileOutputStream;
import java.io.PrintWriter;
import java.io.*;

public class genImageFile implements Runnable
{
  String JspURL = null, tempJspURL = null, DTStr = null;
  String fDir = null, str = null, fName = null, MDStr = null, imageFN = null;

  int mInterval = 0, no = 0;
  URL url = null, tempURL;
  URLConnection connection = null, tempConn = null;
  BufferedReader br = null;
  BufferedInputStream bis = null;
  BufferedOutputStream bos = null;
  PrintWriter out = null;
  byte[] buffer = new byte[1024];

  public static void main(String[] args)
  {
    genImageFile abc = new genImageFile("http://192.168.3.210:8081/Dissem/intInf/dissemIM.jsp","E:/temp",60);
    abc.start();
  }

  public genImageFile(String str1, String str2, int int1)
  {
    JspURL = str1;
    fDir = str2;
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
    int indx1 = 0, indx2 = 0;

    while (true)
    {
      try
      {
        DTStr = genWebSUtility.getDTString();
        //MDStr = genWebSUtility.getMD5(fName);
        //fName = fName+"_"+MDStr+".xml";
        url = new URL(JspURL);
        connection = url.openConnection();
        br = new BufferedReader(new InputStreamReader(connection.getInputStream()));
        out = new PrintWriter(new BufferedWriter(new FileWriter(fDir+"/temp.xml")));
        while ((str=br.readLine())!=null)
        {
          out.println(str);
        }
        br.close();
        out.close();
        br = new BufferedReader(new FileReader(fDir+"/temp.xml"));
        while ((str=br.readLine())!=null)
        {
          if (str.indexOf("a href=")!=-1)
          {
            try
            {
              indx1 = str.indexOf("a href=") + 8;
              indx2 = str.indexOf("\"", indx1 + 1);
              str = str.substring(indx1, indx2); //'../images/emas/47011102.jpg"
              //prepare file name
              indx1 = str.lastIndexOf("/");
              imageFN = str.substring(indx1 + 1);
              fName = "_" + imageFN.substring(0, imageFN.length() - 8) + "_" +
                  imageFN.substring(imageFN.length() - 8,imageFN.length() - 4) + "_" + DTStr;
              MDStr = genWebSUtility.getMD5(fName);
              genWebSFiles.InfoLog.write("File Name:"+fName+" MD5 String:"+MDStr);
              fName = fName + "_" + MDStr + ".jpg";
              //prepare jsp URL name
              tempJspURL = JspURL.substring(0, JspURL.lastIndexOf("/"));
              tempJspURL = tempJspURL.substring(0,tempJspURL.lastIndexOf("/"))+
                  str.substring(str.indexOf("/")); //http://192.168.3.210:8081/Dissem/images/emas/47101102.jpg
              tempURL = new URL(tempJspURL);
              tempConn = tempURL.openConnection();
              /*
              dis = new DataInputStream(tempConn.getInputStream());
              fos = new FileOutputStream(fDir + "/" + fName);
                  */

              bis = new BufferedInputStream(tempConn.getInputStream());
              bos = new BufferedOutputStream(new FileOutputStream(fDir+"/"+fName));
              while ( (no = bis.read()) != -1)
              {
                bos.write(no);
              }
              bos.close();
              bos.flush();
              bis.close();
              new File(fDir,fName).renameTo(new File(fDir,fName.substring(1)));
            }
            catch(Exception se)
            {
              genWebSFiles.InfoLog.write(se);
            }
          }

        }
        br.close();
      }
      catch(Exception e)
      {
        genWebSFiles.InfoLog.write(e);
      }
      //sleep for the required interval
      try
      {
        Thread.sleep(mInterval);
      }
      catch(Exception te)
      {
        genWebSFiles.InfoLog.write(te);
      }
    }
  }
}