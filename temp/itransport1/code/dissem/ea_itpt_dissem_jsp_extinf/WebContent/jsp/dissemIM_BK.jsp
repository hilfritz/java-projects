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
	File localFileList;
    	String[] filenames;
    	Hashtable table = new Hashtable();
    	Enumeration enum = null;
    	String image_id = null, prev_image = null, curr_image = null;
    	long prev_lastmodified = 0, curr_lastmodified = 0;
    	File curr_file = null;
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
	localFileList = null;
    	localFileList = new File(emasDir);
    	//boolean temp = FilenameFilter.accept(localFileList,"p889");	 //to be explored later for filenames filter
    	filenames = null;
	filenames = localFileList.list();

    	if(filenames.length!=0)
    	{ 
       	//modified by Wang Dong Yun on 20080609 for KPE images
       	EMAS_flag = true;
       	//end modify
       	//modified by Wang Dong Yun on 20080904 for displaying only one image for each camera
       	System.out.println("EMAS:"+filenames.length);
       	for (int i = 0; i < filenames.length; i++) 
       	{	try
			{
           			if (filenames[i].endsWith(".jpg") && filenames[i].length()==12) 
           			{
              			table.put(filenames[i].substring(0, filenames[i].length()-8), new Integer(0));
					//System.out.println(new Date().toString()+","+i+","+filenames[i]+","+new File(emasDir,filenames[i]).lastModified());
           			}
			}
			catch (ArrayIndexOutOfBoundsException e)
	     		{
				System.out.println("EMAS all ArrayIndexOutOfBoundsException:"+i);
	     		}
       	}
%>
<ul><%
       
       	enum = table.keys();
       	while (enum.hasMoreElements()) 
       	{
           		image_id = (String) enum.nextElement();
           		prev_lastmodified = 0;
	     		curr_lastmodified = 0;
           		prev_image = null;
           		for (int i = 0; i < filenames.length; i++) 
           		{
	      		try
	      		{
              			if ((filenames[i].length()==12) && (filenames[i].endsWith(".jpg")) && (filenames[i].substring(0, filenames[i].length()-8).equals(image_id))) 
              			{
                 				curr_image = filenames[i];
		 				curr_file = new File(emasDir,filenames[i]);
						//System.out.println(filenames[i]+","+i+","+new File(emasDir,filenames[i]).lastModified());
		 				if (curr_file.exists())
		 				{
                 					curr_lastmodified = curr_file.lastModified();
                 					if (curr_lastmodified>prev_lastmodified)
                 					{
                    						prev_image = curr_image;
                    						prev_lastmodified = curr_lastmodified;
                 					}
						}
              			}
	     			}
	     			catch (ArrayIndexOutOfBoundsException e)
	     			{
					System.out.println("EMAS ArrayIndexOutOfBoundsException:"+i);
	     			}
           		}
           		if (prev_image!= null && !(prev_image.substring(0,4).equals("p889")) && !(prev_image.substring(0,3).equals("rcs")))
           		{         
%>

  <li>

       <b>

          <font color="#FFFFFF"><a href="../images/emas/<%=prev_image%>"><%=prev_image%></a></font>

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
    	localFileList = null;
	localFileList = new File(kpeDir);
	filenames = null;
    	filenames = localFileList.list();
    	table = new Hashtable();

    	if(filenames.length!=0)
    	{ 
       	KPE_flag = true;
       	//modified by Wang Dong Yun on 20080904 for displaying only one image for each camera
       	System.out.println("KPE:"+filenames.length);
       	for (int i = 0; i < filenames.length; i++) 
       	{
			try
			{
           			if (filenames[i].endsWith(".jpg") && filenames[i].length()==12) 
           			{
               			table.put(filenames[i].substring(0, filenames[i].length()-8), new Integer(0));
					//System.out.println(new Date().toString()+","+i+","+filenames[i]+","+new File(kpeDir,filenames[i]).lastModified());
           			}
			}
			catch (ArrayIndexOutOfBoundsException e)
	     		{
				System.out.println("KPE all ArrayIndexOutOfBoundsException:"+i);
	     		}
       	}
%>
<ul><%

       	enum = table.keys();
       	while (enum.hasMoreElements()) 
       	{
          		image_id = (String) enum.nextElement();
          		prev_lastmodified = 0;
			curr_lastmodified = 0;
          		prev_image = null;
          		for (int i = 0; i < filenames.length; i++) 
          		{
				try
				{
             			if ((filenames[i].length()==12) && (filenames[i].endsWith(".jpg")) && (filenames[i].substring(0, filenames[i].length()-8).equals(image_id))) 
             			{
                 				curr_image = filenames[i];
		 				curr_file = new File(kpeDir,filenames[i]);
						//System.out.println(filenames[i]+","+i+","+new File(kpeDir,filenames[i]).lastModified());
		 				if (curr_file.exists())
		 				{
                 					curr_lastmodified = curr_file.lastModified();
                 					if (curr_lastmodified>prev_lastmodified)
                 					{
                    						prev_image = curr_image;
                    						prev_lastmodified = curr_lastmodified;
                 					}
						}
					}
             		}
				catch (ArrayIndexOutOfBoundsException e)
	     			{
					System.out.println("KPE ArrayIndexOutOfBoundsException:"+i);
	     			} 
          		}
	  		if (prev_image!= null)
          		{
       %>
       
         <li>
       
              <b>
       
                 <font color="#FFFFFF"><a href="../images/kpe/<%=prev_image%>"><%=prev_image%></a></font>
       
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