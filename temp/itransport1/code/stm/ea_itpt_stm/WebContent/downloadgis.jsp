<%@ page language="java" import="java.util.Calendar, 
                                 java.util.List,
                                 java.util.ArrayList,
                                 itransport.stm.constants.basecode.AccessLevelCode,
								 itransport.stm.CheckFileDir,
                                 itransport.stm.DboBean,
                                 itransport.stm.utils.SessionUtil,
								 com.jspsmart.upload.*"%>
<%
   SessionUtil sessionUtil = SessionUtil.getInstance();
   sessionUtil.setHttpResponse(response);
   sessionUtil.setHttpRequest(request);
   if (!sessionUtil.checkValidSession())
     return;

   List accessLevelList = new ArrayList();
   accessLevelList.add(AccessLevelCode.ADMINISTRATOR.getKey());
   accessLevelList.add(AccessLevelCode.NORMAL_USER.getKey());
   if (!sessionUtil.checkAccessLevel(accessLevelList, true))
     return;
%>
<HTML>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>Download GIS</title>
<head>
<%@ include file="webaddress.jsp"%>

<script language="javascript">
function popAlert(AlertMsg){
	alert(AlertMsg);
	top.document.location="<%=STATweb%>Template.jsp";
}
</script>
</head>

<jsp:useBean id="jfile" scope="page" class="itransport.stm.CheckFileDir"></jsp:useBean>


<!--<BODY BGCOLOR="#FFFFCC">-->
<BODY BGCOLOR="#ecf0fe">
<%
	/*String deptId = (String) session.getAttribute("deptId"); 
	String accLevel = (String) session.getAttribute("accLevel"); 
	if(deptId == null){
		response.sendRedirect(STATweb + "CheckNull.jsp");
	}
	else if(!deptId.equals("TM")&&(!deptId.equals("STAT"))){
		response.sendRedirect(STATweb + "NotAuthorise.html");
	}
	else if(Integer.parseInt(accLevel) > 2){	*/

	String dwpath="";
	int TotFileInDir=0;
	String FileInDir[];
	String FileDate[];
	String predate1="",predate2="", predate3="";
		

	dwpath = ServerDwGisLocalDir;
	jfile.check_filedir(dwpath);
	TotFileInDir = jfile.getTotFileInDir();

	FileInDir = new String[TotFileInDir+2];
	FileDate = new String[TotFileInDir+2];

	FileInDir = jfile.getFileInDir();
	FileDate = jfile.getFileDate();

	//out.println("TotFileInDir: " + TotFileInDir + "<br>");

	for(int m=0; m<=TotFileInDir; m++){
		//out.println("File: " + FileInDir[m] + "<br>");
		if(FileInDir[m] != null){
			if((FileInDir[m].equals("rc_msvy.dbf"))){
				predate1 = FileDate[m];
			}
			else if ((FileInDir[m].equals("island.dbf"))){
				predate2 = FileDate[m];
			}
			else if ((FileInDir[m].equals("rdctrln.dbf"))){
				predate3 = FileDate[m];
			}
		}
	}
%>


<H1>GIS Files Downloading</H1>
<HR>

<i><font color="#FF0099">GIS - ISLAND Layer Files</font><i><br>
<a href="<%=STATweb%>GisDownload.jsp?Type=islanddbf">island.dbf file - Last Modified Date : <%=predate2%></a><br>
<a href="<%=STATweb%>GisDownload.jsp?Type=islandshp">island.shp file - Last Modified Date : <%=predate2%></a><br>
<a href="<%=STATweb%>GisDownload.jsp?Type=islandshx">island.shx file - Last Modified Date : <%=predate2%></a><br>
<HR><br>

<i><font color="#FF0099">GIS - Counting Station Layer Files</font><i><br>
<a href="<%=STATweb%>GisDownload.jsp?Type=rc_msvydbf">rc_msvy.dbf file - Last Modified Date : <%=predate1%></a><br>
<a href="<%=STATweb%>GisDownload.jsp?Type=rc_msvyshp">rc_msvy.shp file - Last Modified Date : <%=predate1%></a><br>
<a href="<%=STATweb%>GisDownload.jsp?Type=rc_msvyshx">rc_msvy.shx file - Last Modified Date : <%=predate1%></a><br>
<HR><br>

<i><font color="#FF0099">GIS - Road Layer Files</font><i><br>
<a href="<%=STATweb%>GisDownload.jsp?Type=rdctrlndbf">rdctrln.dbf file - Last Modified Date : <%=predate3%></a><br>
<a href="<%=STATweb%>GisDownload.jsp?Type=rdctrlnshp">rdctrln.shp file - Last Modified Date : <%=predate3%></a><br>
<a href="<%=STATweb%>GisDownload.jsp?Type=rdctrlnshx">rdctrln.shx file - Last Modified Date : <%=predate3%></a><br>

<p><b><u><font face="Bookman Old Style" size="3" color="#990000"><a href="<%=STATweb%>TrfManageRepList.jsp">Back
to Traffic Management Report List</a></font></u></b></p>


</BODY>
</HTML>
