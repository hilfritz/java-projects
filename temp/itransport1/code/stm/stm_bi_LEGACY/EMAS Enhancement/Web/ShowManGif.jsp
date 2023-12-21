<%@ page language="java" import="java.util.Calendar,java.io.File,
                                 java.util.Date,
                                 java.text.DateFormat,
								 java.text.ParseException,
								 java.text.SimpleDateFormat,
                                 itpt.stm.DboBean,
                                 itpt.stm.utils.SessionUtil"%>

<%
   SessionUtil sessionUtil = SessionUtil.getInstance();
   sessionUtil.setHttpResponse(response);
   sessionUtil.setHttpRequest(request);
   if (!sessionUtil.checkValidSession())
     return;
%>
<html>
<HEAD>
<META HTTP-EQUIV="PRAGMA" CONTENT="NO-CACHE">
<title>Show Manual Count Uploaded Imagez  File Page</title>
<%@ include file="webaddress.jsp" %>
</head>

<body bgcolor="#000080">

<%
	String gifFile = "";
	String GetManGif="";
	String deptId = (String) session.getAttribute("deptId"); 

		gifFile = request.getParameter("GifFile");	
		GetManGif = UpLoadManualWeb;	//http://136.10.1.162/j2ee/itransport/upload/tm/Manual_Count/
		GetManGif = GetManGif.concat(gifFile);
		//out.println(GetManGif);
%>

<image border="0" src="<%=GetManGif%>" width="600" height="800">

</body>
</html>




