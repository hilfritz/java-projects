<%@ page language="java" import="java.util.Calendar,java.io.File,
                                 java.util.Date,
                                 java.text.DateFormat,
								 java.text.ParseException,
								 java.text.SimpleDateFormat,
                                 itransport.stm.DboBean,
                                 itransport.stm.utils.SessionUtil"%>

<%
   SessionUtil sessionUtil = SessionUtil.getInstance();
   sessionUtil.setHttpResponse(response);
   sessionUtil.setHttpRequest(request);
   if (!sessionUtil.checkValidSession())
     return;
%>
<html>
<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>Display uploaded excel file</title>
<%@ include file="webaddress.jsp"%>

<% String ManFile = request.getParameter("XlsFile");
   String imageFile="";
   File file=new File(ServerUpManualLocalDir+ManFile+".jpg");
    
   if (file.exists())
    {
      imageFile=ManFile.concat(".jpg");
    }
   
   file=new File(ServerUpManualLocalDir+ManFile+".gif");
   if (file.exists()) 
    {
      imageFile=ManFile.concat(".gif");
    }
    
%>

</head>

<script language="javascript">

/*
Auto center window script- Eric King (http://redrival.com/eak/index.shtml)
Permission granted to Dynamic Drive to feature script in archive
For full source, usage terms, and 100's more DHTML scripts, visit http://dynamicdrive.com
*/

var win = null;
function NewWindow(mypage,myname,w,h,scroll){
LeftPosition = (screen.width) ? (screen.width-w)/2 : 0;
TopPosition = (screen.height) ? (screen.height-h)/2 : 0;
settings =
'height='+h+',width='+w+',top='+TopPosition+',left='+LeftPosition+',scrollbars='+scroll+',resizable'
win = window.open(mypage,myname,settings)
}

</script>

<body bgcolor="#CCCCFF" onload="NewWindow('<%=STATweb%>ShowManGif.jsp?GifFile=<%=imageFile%>', 'name', '650', '750', 'yes')">

<% 
	String xlsnameonly = "";
	String showxls = "";
	String showgif = "";
	String path="";
	
	xlsnameonly = ManFile;

	//path = "http://10.66.19.12:8888//reports//examples//Tools//";
	path = UpLoadManualWeb;
	showxls = path;
	showgif = path;

	showxls = showxls.concat(xlsnameonly);
	showxls = showxls.concat(".xls");

	showgif = showgif.concat(xlsnameonly);
	showgif = showgif.concat(".gif");
	
	out.println("<br>" + showxls + "<br>");
	out.println("<br>" + showgif + "<br>");
%>

<%
	out.println("<meta http-equiv=refresh content='1;url=" + showxls + "'>");
%>


</body>

</html>
