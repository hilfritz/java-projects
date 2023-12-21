<%-- ************************************************************** --%>
<%-- dissemPGS.jsp                                                  --%>
<%--------------------------------------------------------------------%>
<%-- Process user request for incident information                  --%>
<%--------------------------------------------------------------------%>
<%-- Author : Wang Dongyun                                          --%>
<%-- Version : 1.0.0                                                --%>
<%-- Created Date : 29/06/2009                                      --%>
<%-- ************************************************************** --%>
<%@page import="java.io.*,java.lang.*,java.util.*"
%>
<%!   	
	String FileNameDir = "/usr/local/pgs/";
	String PGSCompanyInfo = "/usr/local/apache-tomcat-8.5.42/webapps/Dissem/companyInfo.txt";
	
%>
<?xml version="1.0" encoding="UTF-8"?>

<PGSInfo>

<%	File a_file = null,curr_file,prev_file;
    	String[] file_list = null;
    	String curr_file_name,prev_file_name;
    	long curr_lastmodified,prev_lastmodified;
    	String allowedCMS = null;
    	Hashtable indCMS = new Hashtable();
    	StringTokenizer strtz = null;

    	try
    	{
    		String userName = request.getUserPrincipal().getName();
    		//String userName = request.getParameter("j_username");
    		System.out.println("user name:"+userName);
    	        //String password = request.getParameter("j_password");
                //System.out.println("password:"+password);	
    		FileInputStream fis = new FileInputStream(PGSCompanyInfo);
      		Properties mProp_ = new Properties();
      		mProp_.load(fis);
      		fis.close();
      
      		allowedCMS = mProp_.getProperty(userName);
      		//System.out.println("allowed CMS:"+allowedCMS);
      		strtz = new StringTokenizer(allowedCMS,",");
      		while (strtz.hasMoreTokens())
      		{
      			indCMS.put(strtz.nextToken(),new Integer(0));
      		}
      		
    		
      		prev_lastmodified = 0;
      		prev_file_name = null;

      		a_file = new File(FileNameDir);
      		file_list = a_file.list();
      		for (int i = 0; i < file_list.length; i++)
      		{
        		if (file_list[i].startsWith("PGS") && file_list[i].endsWith("txt") && file_list[i].length()==22)
        		{
          			curr_file_name = file_list[i];
          			curr_file = new File(FileNameDir,file_list[i]);
          			curr_lastmodified = curr_file.lastModified();
          			if (curr_lastmodified>prev_lastmodified)
          			{
					prev_file_name = curr_file_name;
					prev_lastmodified = curr_lastmodified;
				}
			}
		}
		
		if (null!=prev_file_name)
		{
			try
			{
				//sleep for one second to wait for FTP finish)
				Thread.sleep(1000);
			}
			catch (Exception timeout)
    			{
      				timeout.printStackTrace();
    			}
			String ts = prev_file_name.substring(4,18);
%>

<Timestamp><%=ts%></Timestamp>

<%
			BufferedReader ebr = new BufferedReader(new FileReader(FileNameDir+prev_file_name));
    			String einLine = null,areaID = null, CMSID = null, devName = null,parkLot = null;;
			StringTokenizer st = null;
			while ((einLine = ebr.readLine()) != null) 
			{
				
				st = new StringTokenizer(einLine,",");
				areaID = st.nextToken();
				CMSID = st.nextToken();
				devName = st.nextToken();
				parkLot = st.nextToken();
				//if (allowedCMS.indexOf(CMSID)!=-1 || allowedCMS.compareToIgnoreCase("ALL")==0)
				if (indCMS.containsKey(CMSID) || allowedCMS.compareToIgnoreCase("ALL")==0)
				{
%>

<PGSData>

<Area_ID><%=areaID%></Area_ID>

<CMS_ID><%=CMSID%></CMS_ID>

<Development><%=devName%></Development>

<Lots><%=parkLot%></Lots>

</PGSData>

<%
				}
			}
		}
	}
            		
    	catch (Exception e)
    	{
      		e.printStackTrace();
    	}
%>

</PGSInfo>
