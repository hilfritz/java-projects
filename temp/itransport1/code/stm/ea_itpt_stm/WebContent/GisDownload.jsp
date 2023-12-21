<%@ page language="java" import="java.util.Calendar, 
                                 java.util.List,
                                 java.util.ArrayList,
                                 itpt.stm.constants.basecode.AccessLevelCode,
								 itpt.stm.CheckFileDir,
                                 itpt.stm.DboBean,
                                 itpt.stm.utils.SessionUtil,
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

<jsp:useBean id="mySmartUpload" scope="page" class="com.jspsmart.upload.SmartUpload" />

<html>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>Download GIS</title>
<head>
<%@ include file="webaddress.jsp" %>

<script language="javascript">
function popAlert(AlertMsg){
	alert(AlertMsg);
	top.document.location="<%=STATweb%>Template.jsp";
}
</script>
</head>

<body BGCOLOR="#FFFFCC">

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


	String filetype = request.getParameter("Type");
	String downloadFile = "";

	// Initialization
	mySmartUpload.initialize(pageContext);
	
	
	if(filetype != null && filetype.equalsIgnoreCase("islanddbf")){
		/*downloadFile = ServerDwGisLocalDir;
		downloadFile = downloadFile.concat("island.dbf");
		mySmartUpload.downloadFile(downloadFile);
		*/
		response.sendRedirect(DownloadGisWeb + "island.dbf");
	}
	else if(filetype != null && filetype.equalsIgnoreCase("islandshp")){
		/*downloadFile = ServerDwGisLocalDir;
		downloadFile = downloadFile.concat("island.shp");
		mySmartUpload.downloadFile(downloadFile);*/
		
		response.sendRedirect(DownloadGisWeb + "island.shp");
	}
	else if(filetype != null && filetype.equalsIgnoreCase("islandshx")){
		/*downloadFile = ServerDwGisLocalDir;
		downloadFile = downloadFile.concat("island.shx");
		mySmartUpload.downloadFile(downloadFile);*/
		
		response.sendRedirect(DownloadGisWeb + "island.shx");
	}
// ------------------------------------------------------------------------------- //	
	else if(filetype != null && filetype.equalsIgnoreCase("rc_msvydbf")){
		/*downloadFile = ServerDwGisLocalDir;
		downloadFile = downloadFile.concat("rc_msvy.dbf");
		mySmartUpload.downloadFile(downloadFile);*/
		
		response.sendRedirect(DownloadGisWeb + "rc_msvy.dbf");
	}
	else if(filetype != null && filetype.equalsIgnoreCase("rc_msvyshp")){
		/*downloadFile = ServerDwGisLocalDir;
		downloadFile = downloadFile.concat("rc_msvy.shp");
		mySmartUpload.downloadFile(downloadFile);*/
		
		response.sendRedirect(DownloadGisWeb + "rc_msvy.shp");
	}
	else if(filetype != null && filetype.equalsIgnoreCase("rc_msvyshx")){
		/*downloadFile = ServerDwGisLocalDir;
		downloadFile = downloadFile.concat("rc_msvy.shx");
		mySmartUpload.downloadFile(downloadFile);*/
		
		response.sendRedirect(DownloadGisWeb + "rc_msvy.shx");
	}
// ------------------------------------------------------------------------------- //	
	else if(filetype != null && filetype.equalsIgnoreCase("rdctrlndbf")){
		/*downloadFile = ServerDwGisLocalDir;
		downloadFile = downloadFile.concat("rdctrln.dbf");
		mySmartUpload.downloadFile(downloadFile);*/
		
		response.sendRedirect(DownloadGisWeb + "rdctrln.dbf");
	}
	else if(filetype != null && filetype.equalsIgnoreCase("rdctrlnshp")){
		/*downloadFile = ServerDwGisLocalDir;
		downloadFile = downloadFile.concat("rdctrln.shp");
		mySmartUpload.downloadFile(downloadFile);*/
		
		response.sendRedirect(DownloadGisWeb + "rdctrln.shp");
	}
	else if(filetype != null && filetype.equalsIgnoreCase("rdctrlnshx")){
		/*downloadFile = ServerDwGisLocalDir;
		downloadFile = downloadFile.concat("rdctrln.shx");
		mySmartUpload.downloadFile(downloadFile);*/
		
		response.sendRedirect(DownloadGisWeb + "rdctrln.shx");
	}	

%>

<br><font color="#2e4057" size="5" face="Arial">GIS Files downloaded!!</font></br>


</body>
</html>