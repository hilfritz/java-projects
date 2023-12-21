<%-- ************************************************************** --%>
<%--                         dissemIM.jsp                           --%>
<%--------------------------------------------------------------------%>
<%-- Process user request for traffic image information             --%>
<%--------------------------------------------------------------------%>
<%-- Author : KokWee                                                --%>
<%-- Version : 5.0.1                                                --%> 
<%-- Created Date : 12/06/2003                                      --%>
<%-- ************************************************************** --%>

<%@page import="java.io.*,java.lang.*,java.util.*"%>

<%!
    	String emasDir = "/usr/local/apache-tomcat-8.5.42/webapps/Dissem/images/emas";
    	String kpeDir = "/usr/local/apache-tomcat-8.5.42/webapps/Dissem/images/kpe";
%>

<html>
<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<title>Dissemination of EMAS image</title>
</head>
<body bgcolor="#C0C0C0">

<%
    	//set time zone
	SimpleTimeZone stz = new SimpleTimeZone(28800000, "SGT");
    	TimeZone.setDefault(stz);
    
    	//Modified by Wang Dong yun on 20080609 for KPE images
    	boolean EMAS_flag = false;
    	boolean KPE_flag = false;
    	//end modify

    	// Get specified directory file names
    	File localFileList = new File(emasDir);
    	//boolean temp = FilenameFilter.accept(localFileList,"p889");	 //to be explored later for filenames filter
	String[] filenames = localFileList.list();

    	if(filenames.length!=0)
    	{ 
%>
<ul>
<%
       	//modified by Wang Dong Yun on 20080609 for KPE images
       	EMAS_flag = true;
       	//end modify
       	//modified by Wang Dong Yun on 20080904 for displaying only one image for each camera
       	//System.out.println("EMAS:"+filenames.length);
       	for (int i = 0; i < filenames.length; i++) 
       	{	
       		if (filenames[i].endsWith(".jpg"))
              	{
                 				
%>

  <li>

       <b>

          <font color="#FFFFFF"><a href="../images/emas/<%=filenames[i]%>"><%=filenames[i]%></a></font>

       </b>

  </li>

<%
           		}	  
       	} //end of for loop for no of image 
%>        
</ul>
<%
    	} // end of outer if
     	//modified by Wang Dong Yun on 20080609 for KPE images
    	File localFileList1 = new File(kpeDir);
    	String[] filenames1 = localFileList1.list();

    	if(filenames1.length!=0)
    	{ 
%>
<ul>
<%
       	KPE_flag = true;
       	//modified by Wang Dong Yun on 20080904 for displaying only one image for each camera
       	//System.out.println("KPE:"+filenames.length);
       	for (int i = 0; i < filenames1.length; i++) 
       	{
       		if (filenames1[i].endsWith(".jpg")) 
             	{

       %>
       
         <li>
       
              <b>
       
                 <font color="#FFFFFF"><a href="../images/kpe/<%=filenames1[i]%>"><%=filenames1[i]%></a></font>
       
              </b>
       
         </li>
       
       <%	  
	  		}
       
       	} //end of for loop for no of image 
       
       %>        
       
       </ul>
       
       <%
   	} // end of outer if

     	//else
     	if (!EMAS_flag && !KPE_flag)
     	//end modify
     	{
%>
        <p>&nbsp;</p>
        <b>Currently no image available from this expressway</b>
        <p>&nbsp;</p>
<%
     	}
%>
</body> </html>