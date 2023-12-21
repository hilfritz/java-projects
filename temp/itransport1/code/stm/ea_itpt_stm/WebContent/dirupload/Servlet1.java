package dirupload;

import java.util.Properties;
import javax.servlet.*;
import javax.servlet.http.*;
import java.io.*;
import java.util.*;
import java.net.URLDecoder;
//import java.net.URLEncoder;
import itransport.stm.*;
import java.text.SimpleDateFormat;
import jxl.*;

//import com.jspsmart.upload.*;


/**
 * <p>Title: </p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) 2004</p>
 * <p>Company: </p>
 * @author not attributable
 * @version 1.0
 */

/*
 Message and Code passed from servlet to applet
 FUPS---File is uploaded to the server
 FUPD---File is uploaded into the database
 FEIS---file exists in the server
 FEID---file exists in the database
 VIRU---Virus is found in the file
 FFIW---File format is wrong
 FAIL---failed
 SUCC---Successful
 REMV---Remove the file from the server
 EXCEPTION---getMessage()
*/
public class Servlet1 extends HttpServlet {

  private static final String CONTENT_TYPE = "text/html";
  //private String _file=null;
 //private static final String _proFilePath= "/usr/oracle/bi/j2ee/home/default-web-app/WEB-INF/";
 private static final String _proFilePath= "C:/apache-tomcat-5.5.33/webapps/stm/WEB-INF/";
 private String _fileName=null;
 private String _upLoadType=null;
 private boolean _isReplace=false;
 private FileOutputStream _profile=null;
 private String _fileNum=null;
 private Properties _pro=new Properties();
 private String _upFilePath=null;
 private boolean _isExist=false;

 //myObject used to pass results from servlet to Applet
 //private MFUResultObject resultObject=new MFUResultObject();

  //Initialize global variables
  public void init() throws ServletException {

 }
  public String getProperty(String property){
    try{
      FileInputStream profile = new FileInputStream(_proFilePath+"StatModule.pro");
      Properties pro=new Properties();
      pro.load(profile);
      return(pro.getProperty(property));
    }
    catch(IOException e){
      return("init():Error");
    }
  }

  public String getFileExt(String file)
    {
      if(file==null)
        return(null);
      int sind,eind;
      sind=file.lastIndexOf(".")+1;
      eind=file.length();
      return(file.substring(sind,eind));
    }

  public String trimSpace(String str)
      {
        if(str==null)
          return("");
        String results="";
        for(int i=0;i<str.length();i++)
         results=results+str.substring(i,i+1).trim();
        return(results);
      }

   public String addQuote(String str)
           {
             if(str==null)
               return("");
             String results="";
             for(int i=0;i<str.length();i++)
               if(str.substring(i,i+1).equals("'"))
                 results=results+str.substring(i,i+1)+str.substring(i,i+1);
               else
                 results=results+str.substring(i,i+1);
             return(results);
           }

/*
  public void setProperty(String property){

    _pro.setProperty("file"+_fileNum,property);
     try
      {
        FileOutputStream profile = new FileOutputStream(_proFilePath+"files.properties");
        _pro.store(profile, "Uploaded File Name List");
      }
      catch(Exception ep)
      {
      }
    }
*/

  //Process the HTTP Get request
  public void doGet(HttpServletRequest request, HttpServletResponse response)
      throws ServletException, IOException {

    //response.setContentType("application/octet-stream"); //CONTENT_TYPE);

    //PrintWriter out = response.getWriter();
    //ObjectOutputStream oos = new ObjectOutputStream(response.getOutputStream());

    String strRes="";

    _fileName=request.getParameter("filename");

    _upLoadType=request.getParameter("uploadtype");
    if(_upLoadType.equals("AUTO"))
      _upFilePath=getProperty("ServerUpAutoLocalDir");
    else if (_upLoadType.equals("MANUAL"))
      _upFilePath=getProperty("ServerUpManualLocalDir");
    else if (_upLoadType.equals("TRAVEL"))
      _upFilePath=getProperty("ServerUpTravelLocalDir");
    else if (_upLoadType.equals("ROUTE"))
         _upFilePath=getProperty("ServerUpTravelLocalDir");
    else if (_upLoadType.equals("GIS"))
         _upFilePath=getProperty("ServerUpGISLocalDir");

    File file=new File(_upFilePath+_fileName);

    if (file.exists())
    {
      _isExist=true;
      strRes=strRes.concat("true");
    }
    else
    {
      _isExist=false;
      strRes=strRes.concat("false");
    }

    ObjectOutputStream oos = new ObjectOutputStream(response.getOutputStream());
    oos.writeObject(strRes);
    oos.flush();
    oos.close();
}
/*
    if(request.getParameter("replace").equals("true"))
       _isReplace=true;
    else
      _isReplace=false;

    out.println("doGet() OK");

    //doPost(request,response);


    if(!_isExist||_isReplace)
    {
      out.println("...Copy " + _fileName + " to the server");

      ServletInputStream ins = request.getInputStream();
      DataInputStream inby = new DataInputStream(ins);
      BufferedInputStream inby1 = new BufferedInputStream(ins); //(InputStream());

      byte[] buffer = new byte[1024];
      //Retrieve file contents and save the file by filename

      FileOutputStream oufby = new FileOutputStream(_upFilePath + _fileName);
      DataOutputStream outby = new DataOutputStream(oufby);

      StringBuffer buf = new StringBuffer(1024);

      out.println("before read stream");

      while(inby.read(buffer)>0)
      {
        outby.write(buffer);
         out.println("During read stream");
      }

      out.println("After read stream");

      inby.close();
      outby.flush();
      outby.close();
    }

    out.println("Data Copy OK");

    out.flush();
    out.close();

    try{
      if(_upLoadType.equals("AUTO"))
        uploadtoDB_Auto(request,response);
      else if (_upLoadType.equals("MANUAL"))
      {
        int sInd=_fileName.lastIndexOf(".")+1;
        int eInd=_fileName.length();
        if(_fileName.substring(sInd,eInd).toUpperCase()=="XLS")
          uploadtoDB_Manual(request,response);
      }
      else if (_upLoadType.equals("TRAVEL"))
        uploadtoDB_Travel(request,response);
      else if (_upLoadType.equals("GIS"))
        uploadtoDB_GIS(request,response);
    }
    catch(Exception e)
    {
      out.print(e.getMessage());
    }
  */

  //Process the HTTP Post request
   public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
   //  doGet(request,response);

     response.setContentType(CONTENT_TYPE);
     //doGet(request,response);
     PrintWriter out = response.getWriter();
     //uploading into server (save the datafiles into server)
     //out.println(_isExist);
     //out.println(_replace);
     //String strRes="";

     String strSurveyDate="";
     _fileName=request.getParameter("filename");

     if(request.getParameter("replace").equals("true"))
        _isReplace=true;
     else
       _isReplace=false;

     _fileName=request.getParameter("filename");

     _upLoadType=request.getParameter("uploadtype");
     if(_upLoadType.equals("AUTO"))
       _upFilePath=getProperty("ServerUpAutoLocalDir");
     else if (_upLoadType.equals("MANUAL"))
       _upFilePath=getProperty("ServerUpManualLocalDir");
     else if (_upLoadType.equals("TRAVEL"))
       _upFilePath=getProperty("ServerUpTravelLocalDir");
     else if (_upLoadType.equals("ROUTE"))
          _upFilePath=getProperty("ServerUpTravelLocalDir");
     else if (_upLoadType.equals("GIS"))
       _upFilePath=getProperty("ServerUpGISLocalDir");

     if(request.getParameter("isexist").equals("true"))
       _isExist=true;
     else
       _isExist=false;

     /*
     File file=new File(_upFilePath+_fileName);
     if (file.exists())
        {
          _isExist=true;
        }
     else
       _isExist=false;
     */

     //get data from applet for current uploaded file
     ServletInputStream ins = request.getInputStream();
     DataInputStream inby = new DataInputStream(ins);
     boolean isuploaded=false;
     if(!_isExist||_isReplace)
     {
         FileOutputStream oufby = new FileOutputStream(_upFilePath + _fileName);
         DataOutputStream outby = new DataOutputStream(oufby);

         byte[] buffer=new byte[1024];
         int len=0;
         while((len=inby.read(buffer))>0)
         {
           outby.write(buffer,0,len);
         }

         inby.close();
         outby.flush();
         outby.close();
         isuploaded=true;
       }
       else
       {
         inby.close();
         out.println("FEIS"); //file exists on the server
       }

       //ObjectOutputStream oos = new ObjectOutputStream(response.getOutputStream());
       //oos.writeObject(strRes); //"resultObject");
       //oos.flush();
       //oos.close();


       //Call virus scan program before write to Database
  //     Runtime rt=Runtime.getRuntime();

       //try{

         //Process pc=rt.exec("/usr/local/oracle/ora9ias/bi/bin/scan.pl "+_upFilePath + _fileName);
         //Process pc=rt.exec("/usr/local/oracle/ora9ias/bi/bin/test_sh");
         //pc.waitFor();
         //if(pc.exitValue()==1)
         //{
           //pc.destroy();
           //out.println("VIRU");
           //out.println("FAIL");
           //out.flush();
           //out.close();
           //return;
         //}
       //}
       //catch(Exception eScan)
       //{  out.println(eScan.getMessage());
          //out.flush();
          //out.close();
          //return;
       //}

       if(isuploaded)
         out.println("FUPS"); //file is uploaded to the server

       //Uploading datafiles from Server into Database
       boolean results=false;
       try{
           if(_upLoadType.equals("AUTO"))
             results=uploadtoDB_Auto(request,response);
           else if (_upLoadType.equals("MANUAL") && getFileExt(_fileName).equalsIgnoreCase("XLS"))
           {
             results=uploadtoDB_Manual(request,response);
           }
           else if (_upLoadType.equals("MANUAL") && (
          getFileExt(_fileName).equalsIgnoreCase("JPG")||
          getFileExt(_fileName).equalsIgnoreCase("GIF")) )
           {
             out.println("SUCC");
             results=true;
           }
           else if (_upLoadType.equals("ROUTE"))
           {
             results=uploadtoDB_Route_Detail(request,response);
           }
           else if (_upLoadType.equals("TRAVEL"))
           {
             strSurveyDate=request.getParameter("surveydate");
             results=uploadtoDB_Travel(request,response,strSurveyDate);
           }
           else if (_upLoadType.equals("GIS"))

             //out.println("SUCC");
             results=uploadtoDB_GIS(request,response);

           if (!results)
           {
             Runtime rt1=Runtime.getRuntime();
             Process pc=rt1.exec("/usr/bin/rm "+_upFilePath + _fileName);
             pc.waitFor();
             pc.destroy();
             out.println("REMV");
           }

         }
         catch(Exception e)
         {
           out.println("doPost(): " + e.getMessage());
           out.println("Error found in uploading "+_fileName);
         }

         out.flush();
         out.close();

     //RequestDispatcher rd=getServletConfig().getServletContext().getRequestDispatcher("/itransport/CheckAuto_lds.jsp?file="+_fileName);
     //request.setAttribute("file","_file");
     //RequestDispatcher rd=getServletConfig().getServletContext().getRequestDispatcher("/itransport/CheckAuto_lds.jsp");
     //request.setAttribute("file","_file");

     //rd.forward(request,response);
     //response.sendRedirect("/itransport/CheckAuto_lds.jsp");
  }

  //Clean up resources
  public void destroy() {
  }

  public boolean uploadtoDB_Auto(HttpServletRequest request, HttpServletResponse response)
      throws IOException,Exception
  {

     response.setContentType(CONTENT_TYPE);
     PrintWriter out = response.getWriter();
     //out.println("...Upload "+_fileName+" to Database");

      //jsp(TH)
      int i, j = 0;
      int found = 0;
      int lineNo = 0;
      int wrongFileFlag = 0;
      int SameSurveyRep = 0;
      String temp = "";
      String temp1 = "";
      String SiteID = "";
      String Location = "";
      String UpLoadDate = "";
      String SurveyStartDate = "";
      String SurveyStopDate = "";
      String dbSite = "", dbSRec = "", dbERec = "";
      String sql = "";
      String findend = "";
      int foundend = 0;
      String SpdBins = "";
      int spdlen = 0;
      int markstart=0;
      int markend=0;

      DboBean myDboBean=new DboBean();
      DboBean myDboBean1=new DboBean();

      int clslen=0;
      int count=0;

      String strclass="";
      String strspeed="";
      String[] clsdata;
      clsdata = new String[20];
      String[] spddata;
      spddata = new String[20];

      //file full name
      temp1 = getProperty("ServerUpAutoLocalDir");
      temp1 = temp1.concat(_fileName);

      try {

        myDboBean.makeConnection();
        myDboBean1.makeConnection();

        myDboBean.setAutoCommit(false);
        myDboBean1.setAutoCommit(false);

        BufferedReader br = new BufferedReader(new FileReader(temp1));
        String input = br.readLine();
        lineNo = 1;

        SimpleDateFormat sd = new SimpleDateFormat("dd/MM/yyyy");
        UpLoadDate=sd.format(new Date());

        while ( (input != null) && (foundend == 0)) {

          //out.println("Processing line "+lineNo);
          if (lineNo == 5) {
            temp = input.substring(2, 6);
            if (temp.equals("SITE")) {
              SiteID = input.substring(8, input.length()).trim();
              //out.println("My SITE = " + SiteID);
            }
            else
            {
              wrongFileFlag = 1;
            }
          }
          else if(lineNo == 6){
            temp = input.substring(2,10);
            if(temp.equals("LOCATION")){
              Location = input.substring(12, input.length()).trim();
            }
            else
            {
              wrongFileFlag = 1;
            }
          }

          else if (lineNo == 7) {
            temp = input.substring(2, 10);
            if (temp.equals("STARTREC")) {
              SurveyStartDate = input.substring(13, input.length()).trim();
            }
            else
            {
              wrongFileFlag = 1;
            }
          }
          else if (lineNo == 8) {
            temp = input.substring(2, 9);
            if (temp.equals("STOPREC")) {
              SurveyStopDate = input.substring(12, input.length()).trim();

              //delete data from database if these records found in database
              sql = "Select count(*) CNT from TM_SURVEY_CLASS where site_id='";
              sql=sql.concat(SiteID);
              sql=sql.concat("' and startrec='"+SurveyStartDate);
              sql=sql.concat("' and stoprec='"+SurveyStopDate+"'");

              myDboBean.setSQLQuery(sql);
              if (myDboBean.checkStatement()) {
                if (myDboBean.RunQuery()) {
                  while (myDboBean.getNextRec()) {
                    //out.println(myDboBean.getIntColumn("CNT"));
                    if (myDboBean.getIntColumn("CNT")>0) {

                      if(_isReplace){
                        //records in this file found in database
                        //delete from TM_SURVEY_CLASS
                        sql = "delete from TM_SURVEY_CLASS where SITE_ID='";
                        sql = sql.concat(SiteID);
                        sql = sql.concat("' AND STARTREC='");
                        sql = sql.concat(SurveyStartDate);
                        sql = sql.concat("' AND STOPREC='");
                        sql = sql.concat(SurveyStopDate);
                        sql = sql.concat("'");
                        myDboBean1.setSQLQuery(sql);
                        if (myDboBean1.checkStatement()) {
                          myDboBean1.RunQuery();
                        }
                        myDboBean1.cleanup();

                        //out.println("Delete existed records in TM_SURVEY_CLASS");

                        //delete from TM_SURVEY_SPEED
                        sql = "delete from TM_SURVEY_SPEED where SITE_ID='";
                        sql = sql.concat(SiteID);
                        sql = sql.concat("' AND STARTREC='");
                        sql = sql.concat(SurveyStartDate);
                        sql = sql.concat("' AND STOPREC='");
                        sql = sql.concat(SurveyStopDate);
                        sql = sql.concat("'");
                        myDboBean1.setSQLQuery(sql);
                        if (myDboBean1.checkStatement()) {
                          myDboBean1.RunQuery();
                        }
                        myDboBean1.cleanup();
                        //out.println("Delete existed records in TM_SURVEY_SPEED");

                     }
                     else
                     {
                       //Data exists in Database, no need to do uploading
                       //in case of replace==no
                       out.println("FEID"); //The records already exists in database");
                       out.println("SUCC");

                       myDboBean.cleanup();
                       myDboBean.close();

                       br.close();
                       return (true);
                     }
                    }
                  }

                  myDboBean.cleanup();
                }
              }
            }
            else
            {
              wrongFileFlag = 1;
            }

           }
           else if(lineNo == 12){
                temp = input.substring(2,9);
                if(temp.equals("SPDBINS")){
                  SpdBins = input.substring(11, input.length());
                  spdlen = SpdBins.length();

                  sql = "insert into TM_SURVEY_SPEED (SITE_ID, CHANNEL, LOCATION, UPLOAD_DATE, STARTREC, STOPREC, SP1, SP2, SP3, SP4, SP5, SP6, SP7, SP8, SP9) Values('";
                  sql = sql.concat(SiteID);
                  sql = sql.concat("',0,'");
                  sql = sql.concat(Location);
                  sql = sql.concat("',to_date('");
                  sql = sql.concat(UpLoadDate);
                  sql = sql.concat("', 'DD/MM/YYYY'),'");
                  sql = sql.concat(SurveyStartDate);
                  sql = sql.concat("','");
                  sql = sql.concat(SurveyStopDate);
                  sql = sql.concat("',");

                  j=0;
                  for(i=0; i<spdlen; i++){
                    if(SpdBins.charAt(i) == ' ')	found = 0;
                    else{
                      if(found == 0) markstart = i;
                      while((found==0)&&(i < spdlen)){
                        if(i < spdlen){
                          if(SpdBins.charAt(i) != ' ') i++;
                          else{
                            markend = i;
                            found=1;
                          }
                        }
                      }
                      markend = i;
                      found = 0;
                      spddata[j] = SpdBins.substring(markstart, markend);
                      if(j > 0){
                        sql = sql.concat(spddata[j]);
                        if(j == 9)
                          sql = sql.concat(")");
                        else
                          sql = sql.concat(",");
                      }
                      j++;
                    }
                  }

                  myDboBean.setSQLQuery(sql);
                  if(myDboBean.checkStatement()){
                    myDboBean.RunQuery();
                  }
                  myDboBean.cleanup();
                }// if(temp.equals("SPDBINS")){
                else
                {
                  wrongFileFlag = 1;
                }

              }// else if(lineNo == 12){

              //out.println("lineno="+lineNo);
              //out.println("WFL="+wrongFileFlag);

              if(lineNo > 14){
                if ( (lineNo % 2) != 0) {
                  // extract class data
                  strclass = input.substring(0, input.length());
                  clslen = strclass.length();
                  //out.println("Class: " + strclass + "--length: " + clslen + "<br>");
                  j = 0;
                  sql = "insert into TM_SURVEY_CLASS (SITE_ID, LOCATION, UPLOAD_DATE, STARTREC, STOPREC, HEADER, HHMM, CHANNEL, CL1, CL2, CL3, CL4, CL5, CL6, CL7, CL8, CL9, CL10, CL11, CL12, CL13) Values('";
                  sql = sql.concat(SiteID);
                  sql = sql.concat("','");
                  sql = sql.concat(Location);
                  sql = sql.concat("',to_date('");
                  sql = sql.concat(UpLoadDate);
                  sql = sql.concat("', 'DD/MM/YYYY'),'");
                  sql = sql.concat(SurveyStartDate);
                  sql = sql.concat("','");
                  sql = sql.concat(SurveyStopDate);
                  sql = sql.concat("',");

                  // extract class data
                  for (i = 0; i < clslen; i++) {
                    if (strclass.charAt(i) == ' ')
                      found = 0;
                    else {
                      if (found == 0)
                        markstart = i;
                      while ( (found == 0) && (i < clslen)) {
                        if (i < clslen) {
                          if (strclass.charAt(i) != ' ')
                            i++;
                          else {
                            markend = i;
                            found = 1;
                          }
                        }
                      }
                      markend = i;
                      found = 0;
                      clsdata[j] = strclass.substring(markstart, markend);
                      if ( (j != 3) && (j != 4)) {
                        sql = sql.concat(clsdata[j]);
                        if (j == 0)
                          sql = sql.concat(",'");
                        else if (j == 1)
                          sql = sql.concat("',");
                        else if (j == 17)
                          sql = sql.concat(")");
                        else
                          sql = sql.concat(",");
                      }
                      j++;
                    }
                  } // for

                  myDboBean.setSQLQuery(sql);
                  if (myDboBean.checkStatement()) {
                    myDboBean.RunQuery();
                  }
                  myDboBean.cleanup();
                  count++;
                  }
                else
                {
                  // extract speed data
                  strspeed = input.substring(0, input.length());
                  spdlen = strspeed.length();
                  //out.println("Speed: " + strspeed + "--length: " + spdlen + "<br>");
                  j=0;
                  sql = "insert into TM_SURVEY_SPEED (SITE_ID, LOCATION, UPLOAD_DATE, STARTREC, STOPREC, HEADER, HHMM, CHANNEL, SP1, SP2, SP3, SP4, SP5, SP6, SP7, SP8, SP9) Values('";
                  sql = sql.concat(SiteID);
                  sql = sql.concat("','");
                  sql = sql.concat(Location);
                  sql = sql.concat("',to_date('");
                  sql = sql.concat(UpLoadDate);
                  sql = sql.concat("', 'DD/MM/YYYY'),'");
                  sql = sql.concat(SurveyStartDate);
                  sql = sql.concat("','");
                  sql = sql.concat(SurveyStopDate);
                  sql = sql.concat("',");

                  // extract class data
                  for(i=0; i<spdlen; i++){
                    if(strspeed.charAt(i) == ' ')
                      found = 0;
                    else{
                      if(found == 0) markstart = i;
                      while((found==0)&&(i < spdlen)){
                        if(i < spdlen){
                          if(strspeed.charAt(i) != ' ') i++;
                          else{
                            markend = i;
                            found=1;
                          }
                        }
                      }
                      markend = i;
                      found = 0;
                      spddata[j] = strspeed.substring(markstart, markend);

                      if((j != 3) && (j != 4)){
                        sql = sql.concat(spddata[j]);
                        if(j == 0)
                          sql = sql.concat(",'");
                        else if(j == 1)
                          sql = sql.concat("',");
                        else if(j == 13)
                          sql = sql.concat(")");
                        else
                          sql = sql.concat(",");
                      }
                      j++;

                    }
                  }
                  myDboBean.setSQLQuery(sql);
                  if(myDboBean.checkStatement()){
                    myDboBean.RunQuery();
                  }
                  myDboBean.cleanup();
                  count++;
                }//if((lineNo % 2) == 1){

              }//if(lineNo > 14){

              input = br.readLine();

              if (input != null) {
                findend = input.substring(2, 5);

                if (findend.equals("END")) {
                  foundend = 1;
                  //out.println("end");
                }
              }

              if(wrongFileFlag==1)
              {
                out.println("Error at Line " +lineNo);
                out.println("FAIL");
                br.close();
                return(false);
              }
              lineNo++;
            } // while ((input != null)&&(foundend == 0)){
            //out.println("ok");
            br.close();
      }

      catch(Exception e)
      {
        out.println("uploadtoDB_Auto: " + e.getMessage());
        out.println("Error at Line "+lineNo);
        out.println("SQL="+sql);
        out.println("illegal File Format !! Please check the uploaded file");
        out.println("FAIL");
        myDboBean.RollBack();
        myDboBean1.RollBack();
        myDboBean1.close();
        myDboBean.close();
        return(false);
      }

      myDboBean.Commit();
      myDboBean1.Commit();
      myDboBean1.close();
      myDboBean.close();
      out.println("FUPD");
      out.println("SUCC");
      return(true);

   } //uploadtoDB_Auto

   public boolean uploadtoDB_Manual(HttpServletRequest request, HttpServletResponse response)
       throws IOException,Exception
   {
      response.setContentType(CONTENT_TYPE);
      PrintWriter out = response.getWriter();
      //out.println("...Upload "+_fileName+" to Database");

      int errFlag=0;
      String str="";
      String temp="";
      String SurveyLoc="";
      String SurveyLocRep="";
      String AssignNo="";
      String SurveyDate="";
      String UpLoadDate="";
      String sloc="", sdate="", assNo="";
      String getStr="";
      String sql="";
      String errmsg="";
      SimpleDateFormat sd = new SimpleDateFormat("dd/MM/yy");
      UpLoadDate=sd.format(new Date());

      ExtManual extManual=new ExtManual();

      if(extManual.extract_file(_fileName) == 1)
        out.println("Extract manual count information from the upload file");

      //Workbook workbook = Workbook.getWorkbook(new File(_fileName));

      getStr = extManual.getSurveyLoc();
      if(getStr != null){
        SurveyLoc = getStr.substring(getStr.indexOf(":")+1, getStr.length()).trim();

        for (int i=0;i<SurveyLoc.length();i++)
        {
          if (SurveyLoc.substring(i,i+1).equals("'"))
            SurveyLocRep = SurveyLocRep+"''";
          else
            SurveyLocRep = SurveyLocRep+SurveyLoc.substring(i,i+1);
        }

        SurveyLoc=SurveyLocRep;
      }
      else{
        errFlag = 1;
        //errmsg="Location";
        out.println("Unable to Extract Location");
      }

      getStr = extManual.getAssignNo();
      if(getStr != null){
        AssignNo = trimSpace(getStr.substring(getStr.lastIndexOf(":")+1, getStr.length()));
      }
      else{
        errFlag = 1;
        //errmsg="AssignNo";
        out.println("Unable to Extract Assignment No");
      }

      getStr = extManual.getSurveyDate();
      if(getStr != null){
        SurveyDate = trimSpace(getStr.substring(getStr.indexOf(":")+1, getStr.length()));
      }
      else{
        errFlag = 1;
        //errmsg="SurveyDate";
        out.println("Unable to Extract Survey Date");
      }

      if(errFlag == 1){
        out.println("FAIL");
        return(false);
      }
      else{

        sql =
            "Select count(*) CNT from TM_MANUAL_COUNT where SURVEY_DATE=to_date('";
        sql = sql.concat(SurveyDate);
        sql = sql.concat("','dd/mm/yy') and survey_loc='");
        sql = sql.concat(SurveyLoc + "' and assign_no='");
        sql = sql.concat(AssignNo + "' and file_name='");
        sql = sql.concat(_fileName + "'");


        DboBean myDboBean = new DboBean();
        DboBean myDboBean1 = new DboBean();
        try {
          myDboBean.makeConnection();
          myDboBean1.makeConnection();
          myDboBean.setAutoCommit(false);
          myDboBean1.setAutoCommit(false);

          myDboBean.setSQLQuery(sql);

          //Update or insert TM_MANUAL_COUNT
          if (myDboBean.checkStatement()) {
            myDboBean.RunQuery();
            while (myDboBean.getNextRec()) {
              if (myDboBean.getIntColumn("CNT") > 0) {
                if (_isReplace) {
                  sql = "update TM_MANUAL_COUNT ";
                  sql = sql.concat("set upload_date=to_date('");
                  sql = sql.concat(UpLoadDate);
                  sql = sql.concat("','dd/mm/yy'),");
                  sql = sql.concat("file_name='");
                  sql = sql.concat(_fileName);
                  sql = sql.concat("',file_path='");
                  sql = sql.concat(_upFilePath);
                  sql = sql.concat("'");
                  sql = sql.concat(" where SURVEY_LOC='");
                  sql = sql.concat(SurveyLoc);
                  sql = sql.concat("' AND SURVEY_DATE=to_date('");
                  sql = sql.concat(SurveyDate);
                  sql = sql.concat("','DD/MM/YY') AND ASSIGN_NO='");
                  sql = sql.concat(AssignNo);
                  sql = sql.concat("'");

                  myDboBean1.setSQLQuery(sql);
                  if (myDboBean1.checkStatement()) {
                    myDboBean1.RunQuery();
                    myDboBean1.cleanup();
                    out.println("FUPD");
                  }
                }
                else
                {
                  out.println("FEID"); //The records already exist in Database");
                }
              }
              else {
                //insert a new record for this excel file
                sql = "insert into TM_MANUAL_COUNT(file_name,file_path,survey_loc,survey_date,assign_no,upload_date) values(";
                sql = sql.concat("'" + _fileName + "','" + _upFilePath);
                sql = sql.concat("','" + SurveyLoc + "',");
                sql = sql.concat("to_date('");
                sql = sql.concat(SurveyDate);
                sql = sql.concat("','DD/MM/YY'),");
                sql = sql.concat("'" + AssignNo + "',");
                sql = sql.concat("to_date('" + UpLoadDate + "','DD/MM/YY'))");

                myDboBean1.setSQLQuery(sql);
                if (myDboBean1.checkStatement()) {
                  myDboBean1.RunQuery();
                  myDboBean1.cleanup();
                  out.println("FUPD");
                }
              }
            }
          }

          myDboBean1.Commit();
          myDboBean1.close();
          myDboBean.close();
        }
        catch (Exception e) {
          {
            myDboBean1.RollBack();
            myDboBean1.close();
            myDboBean.close();
            out.println("sql="+sql);
            out.println("uploadtoDB_Manual: " + e.getMessage());
            out.println("FAIL");
            return (false);
          }
      }
      out.println("SUCC");
      return (true);
      }
    }

  public boolean uploadtoDB_Travel(HttpServletRequest request, HttpServletResponse response,String strSurveyDate)
       throws IOException,Exception
   {
      response.setContentType(CONTENT_TYPE);
      PrintWriter out = response.getWriter();
      //out.println("...Upload "+_fileName+" to Database");

      int errFlag=0;
      String str = "";
      String temp = "";
      String dbSurveyDate = "";
      String UpLoadDate = "";
      String getStr = "";
      String sql = "";
      int cnt=0;
      SimpleDateFormat sd = new SimpleDateFormat("dd/MM/yy");
      UpLoadDate=sd.format(new Date());

      sql = "Select count(*) CNT from TM_TRAVEL_TIME where survey_date=to_date('";
      sql=sql+strSurveyDate+"','dd/mm/yy')";

      DboBean myDboBean=new DboBean();
      DboBean myDboBean1=new DboBean();

      try{

        myDboBean.makeConnection();
        myDboBean1.makeConnection();
        myDboBean.setAutoCommit(false);
        myDboBean1.setAutoCommit(false);

        myDboBean.setSQLQuery(sql);

        if(myDboBean.checkStatement()){
          if(myDboBean.RunQuery()){
             while(myDboBean.getNextRec()){
               //dbSurveyDate = myDboBean.getStrColumn("SURVEY_DATE1");
               //out.println("sql=" + sql);
               cnt=myDboBean.getIntColumn("CNT");
               if (cnt > 0) {
                 if (_isReplace) {
                   //out.println(">0");
                   sql = "delete TM_TRAVEL_TIME ";
                   sql = sql.concat(" where SURVEY_DATE=to_date('");
                   sql = sql.concat(strSurveyDate);
                   sql = sql.concat("','DD/MM/YY')");

                   myDboBean1.setSQLQuery(sql);
                   if (myDboBean1.checkStatement()) {
                     myDboBean1.RunQuery();
                   }
                   myDboBean1.cleanup();
                 }
                 else {
                   out.println("FEID"); //The Survey Date already exists in Database");
                   out.println("SUCC");
                   myDboBean.cleanup();
                   return (true);
                 }
               }
             }
            myDboBean.cleanup();
          }
        }
      }
      catch(Exception e){

          myDboBean1.RollBack();
          myDboBean1.close();
          myDboBean.close();
          out.println(sql);
          out.println("uploadtoDB_Travel: " + e.getMessage());
          out.println("FAIL");
          return(false);
        }



      if(cnt>0 &&_isReplace==true||cnt==0)
      //Insert new Data
      {
        boolean ret=false;
        ret=uploadtoDB_Travel_Time(request,response,strSurveyDate);
        if(!ret)
        {
          myDboBean1.RollBack();
          out.println("FAIL");
          myDboBean1.close();
          myDboBean.close();
          return(false);
        }
        else
        {
          myDboBean1.Commit();
          out.println("SUCC");
          myDboBean1.close();
          myDboBean.close();
          return(true);
        }
      }
      return(true);
    }

    public boolean uploadtoDB_Travel_Time(HttpServletRequest request, HttpServletResponse response,
                                       String strSurveyDate)
              throws IOException,Exception
    {
      response.setContentType(CONTENT_TYPE);
      PrintWriter out = response.getWriter();
      //out.println("...Insert Travel Time Data "+_fileName+" to Database");

      int i, j=0, m;
      int found=0;
      int markstart=0;
      int markend=0;
      int lineNo=0;
      int clslen=0;
      int serialNo=0;
      String compare1="";
      String compare2="";
      String temp="";
      String temp1="";
      String sql="";
      String ver="0";
      String uploaddate="";
      String findend="";
      String[] clsdata;
      int iemptyver=0;
      clsdata = new String[20];
      int foundend=0;
      int wrongFileFlag=0;
      String UpLoadDate="";
      boolean isErrFound=false;

      SimpleDateFormat sd = new SimpleDateFormat("dd/MM/yy");
      UpLoadDate=sd.format(new Date());

      DboBean myDboBean=new DboBean();

      try{
      myDboBean.makeConnection();
      myDboBean.setAutoCommit(false);
      }
      catch(Exception eCon)
      {
        out.println("uploadtoDB_Travel_Time: " + eCon.getMessage());
        return(false);
      }

      BufferedReader br = new BufferedReader(new FileReader(_upFilePath+_fileName));
      String input = br.readLine();
      lineNo = 0;
      while ((input != null)&&(foundend == 0)){
        clslen = input.length();
        j=0;

        for(i=0; i<clslen; i++){
          if(input.charAt(i) == ',')
            found = 0;
          else{
            if(found == 0) markstart = i;
            while((found==0)&&(i < clslen)){
              if(i < clslen){
                if(input.charAt(i) != ',') i++;
                else{
                  markend = i;
                  found=1;
                }
              }
            }
            found = 0;
            markend = i;
            clsdata[j] = input.substring(markstart, markend);
            j++;
          }
        }
        if(j != 14)     wrongFileFlag = 1;
        if(wrongFileFlag == 0){
          for(i=2; i<11; i=i+4){
            compare1 = clsdata[i];
            if(Integer.parseInt(clsdata[i+1]) < 10){
              compare1 = compare1.concat("0");
              compare1 = compare1.concat(clsdata[i+1]);
            }
            else
              compare1 = compare1.concat(clsdata[i+1]);

            compare2 = clsdata[i+2];
            if(Integer.parseInt(clsdata[i+3]) < 10){
              compare2 = compare2.concat("0");
              compare2 = compare2.concat(clsdata[i+3]);
            }
            else
              compare2 = compare2.concat(clsdata[i+3]);

            if(Integer.parseInt(compare1) > Integer.parseInt(compare2)){
              temp = clsdata[i];
              temp1= clsdata[i+1];
              clsdata[i] = clsdata[i+2];
              clsdata[i+1] = clsdata[i+3];
              clsdata[i+2] = temp;
              clsdata[i+3] = temp1;
            }
          }// for

          sql = "insert into dbo.TM_TRAVEL_TIME (SURVEY_DATE, UPLOAD_DATE, ROUTE_NO, DISTANCE, MIN1, SEC1, MIN2, SEC2,"+
                "MIN3, SEC3, MIN4, SEC4, MIN5, SEC5, MIN6, SEC6) Values(to_date('";
          sql = sql.concat(strSurveyDate);
          sql = sql.concat("','DD/MM/YY'),to_date('");
          sql = sql.concat(UpLoadDate);
          sql = sql.concat("','DD/MM/YY'),'");

          for(i=0; i<14; i++){
            if(i==0){
              //Route No

              sql = sql+addQuote(clsdata[0]);
              sql = sql.concat("',");

              //sql = sql.concat(clsdata[0]);
              //if(clsdata[0].indexOf("'")>0)
              //  sql = sql.concat("'',");
              //else
              // sql = sql.concat("',");

              //out.println("test sql="+clsdata[0].replaceAll("'","''"));

            }
            else{
              sql = sql.concat(clsdata[i]);
              if(i == 13)
                sql = sql.concat(")");
              else
                sql = sql.concat(",");
            }
          }
          //out.println("sql : " + sql);
          try{
            myDboBean.setSQLQuery(sql);
            if (myDboBean.checkStatement()) {
              myDboBean.RunQuery();
            }
            myDboBean.cleanup();
          }
          catch(Exception e){
            myDboBean.RollBack();
            myDboBean.close();
            out.println("uploadtoDB_Travel_Time: " + e.getMessage());
            out.println("sql="+sql);
            br.close();
            //out.println("FAIL");
            return(false);
          }

          input = br.readLine();
          if(input == null)
            foundend = 1;
          lineNo++;
        }
        else{
          //out.println("FAIL");
          isErrFound=true;
          foundend = 1;
        }
      }
      if(isErrFound)
      {
        br.close();
        myDboBean.RollBack();
        myDboBean.close();
        return(false);
      }

      br.close();
      myDboBean.Commit();
      myDboBean.close();
      out.println("FUPD");
      return(true);
   }

   public boolean uploadtoDB_Route_Detail(HttpServletRequest request, HttpServletResponse response)
                 throws IOException,Exception
       {
         response.setContentType(CONTENT_TYPE);
         PrintWriter out = response.getWriter();
         //out.println("...Insert Travel Time Data " + _fileName + " to Database");

         int i, j = 0, m;
         int found = 0;
         int markstart = 0;
         int markend = 0;
         int lineNo = 0;
         int clslen = 0;
         int serialNo = 0;
         String compare1 = "";
         String compare2 = "";
         String temp = "";
         String temp1 = "";
         String sql = "";
         String ver = "0";
         String uploaddate = "";
         String findend = "";
         String[] clsdata;
         int iemptyver = 0;
         clsdata = new String[20];
         int foundend = 0;
         int wrongFileFlag = 0;
         boolean isExecuted=false;
         String UpLoadDate = "";

         SimpleDateFormat sd = new SimpleDateFormat("dd/MM/yy");
         UpLoadDate = sd.format(new Date());

         DboBean myDboBean = new DboBean();

         //Get Version from Route_detail

         try {
           myDboBean.makeConnection();
           myDboBean.setAutoCommit(false);
           iemptyver = 0;
           sql = "Select nvl(MAX(VERSION),0) VERSION from ROUTE_DETAILS";

           myDboBean.setSQLQuery(sql);

           if (myDboBean.checkStatement()) {
             if (myDboBean.RunQuery()) {
               while (myDboBean.getNextRec()) {
                 ver = myDboBean.getStrColumn("VERSION");
                 iemptyver = Integer.parseInt(ver);
               }
             }
           }
           myDboBean.cleanup();

           /////////////////
          iemptyver = iemptyver + 1;
          ver = "" + iemptyver;
          //out.println("Latest ver: " + ver + "<br>");

          BufferedReader br1 = new BufferedReader(new FileReader(_upFilePath+_fileName));
          String input1 = br1.readLine();

          lineNo = 0; foundend=0;
          while ((input1 != null)&&(foundend == 0)){
            clslen = input1.length();
            j=0;

            for(i=0; i<clslen; i++){
              if(input1.charAt(i) == ',')     found = 0;
              else{
                if(found == 0) markstart = i;
                while((found==0)&&(i < clslen)){
                  if(i < clslen){
                    if(input1.charAt(i) != ',') i++;
                    else{
                      markend = i;
                      found=1;
                    }// else
                  }// if(i< clslen)
                }// while
                found = 0;
                markend = i;
                clsdata[j] = input1.substring(markstart, markend);
                j++;
              }// else
            }// for(i=0; i<clslen; i++){
            if(lineNo == 0){
              //out.println("1st line: " + clsdata[0] + "<br>");
              if(!(clsdata[0].equals("Route Details Report"))){
                wrongFileFlag = 1;
                foundend = 1;
              }// if
            }// if(lineNo == 0)
            else if(lineNo > 4){
              serialNo++;
              for(i=0; i<j; i++){
                if(clsdata[0].length() < 5){
                  //out.println(clsdata[i] + ", ");
                }
                else
                 foundend = 1;
              }// for
              //out.println("<br>");
            }// else

            if((wrongFileFlag == 0) && (lineNo > 4) && (clsdata[0].length() < 5)&&(j>0)){

              temp = clsdata[2];
              for(m=0; m<clsdata[2].length()-1; m++){
                if(clsdata[2].substring(m, m+1).equals("'")){
                  temp = clsdata[2].substring(0,m);
                  temp = temp.concat("*");
                  temp = temp.concat(clsdata[2].substring(m+1, clsdata[2].length()));
                  clsdata[2] = temp;
                }
              }

              sql = "insert into ROUTE_DETAILS (VERSION, UPLOAD_DATE, S_NO, ROUTE_NO, CATEGORY, ROUTE_DESC) Values(";
              sql = sql.concat(ver);
              sql = sql.concat(", to_date('");
              sql = sql.concat(UpLoadDate);
              sql = sql.concat("','DD/MM/YYYY'), ");
              sql = sql.concat("" + serialNo);
              sql = sql.concat(", '");
              //Modify route_no for processing such cases for examples: 2', 3', etc.
              sql = sql.concat(addQuote(clsdata[0]));
              sql = sql.concat("', '");
              sql = sql.concat(clsdata[1]);
              sql = sql.concat("', '");
              sql = sql.concat(clsdata[2]);
              sql = sql.concat("')");

              //out.println("sql : " + sql);

              myDboBean.setSQLQuery(sql);
              if(myDboBean.checkStatement())
                myDboBean.RunQuery();
              myDboBean.cleanup();

              isExecuted=true;
              }// if((wrongFileFlag == 0)&&(lineNo > 4)){

              input1 = br1.readLine();
              if(input1 == null)
                foundend = 1;
              lineNo++;
        }// while

        br1.close();
        if (isExecuted)
        {
          out.println("FUPD");
          out.println("SUCC");
        }
        else
          out.println("FAIL");

       } //try

       catch(Exception e)
       {
         out.println("uploadtoDB_Route_Detail: " + e.getMessage());
         myDboBean.RollBack();
         myDboBean.close();
         out.println("sql="+sql);
         out.println("FAIL");
         return(false);
       }
       myDboBean.Commit();
       myDboBean.close();

       return(true);
    }

   public boolean uploadtoDB_GIS(HttpServletRequest request, HttpServletResponse response)
        throws IOException,Exception
    {
       response.setContentType(CONTENT_TYPE);
       PrintWriter out = response.getWriter();
       //out.println("...Upload "+_fileName+" to Database");
       out.println("SUCC");
       //...Upload "+_fileName+" to Database");

       return(true);
    }

 } //class Servlet1.java


