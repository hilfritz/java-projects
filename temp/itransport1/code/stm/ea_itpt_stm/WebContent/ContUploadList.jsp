<html>

<head>
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>TM Uploading Page</title>

<%@ page language="java" import="java.io.*, java.util.*"  %>
<%@ include file="webspecifics.jsp"%>
</head>

<script language="javascript">
function popAlert(AlertMsg){
	alert(AlertMsg);
	top.document.location="<%=STATweb%>Template.html";
}
</script>

<script language="javascript">
function getConfirm(category,filename1,filename2,filename3){
	var str;
	var err=0;

	if(category == 1){
		str = "Confirm to upload file: " + filename1;
		if(confirm(str) == true){
			document.ContAutoUpFrm.submit();
		}
		else	return 0;
	}
	else if(category == 2){
		//str = "Confirm to upload file: " + filename1 + " and " + filename2;
		str = "Confirm to upload file: ";
		if((filename1.length > 3) &&(filename2.length > 3)){
			str = str + filename1 + " and " + filename2;
		}
		else{
			alert("files selection not complete!");
			err=1;
		}
		if(err == 0){
			if(confirm(str) == true){
				document.ContManUpFrm.submit();
			}
			else	return 0;
		}
		else return 0;
	}
}
</script>


<body BGCOLOR="#CCCCFF">

<%
	String deptId = (String) session.getAttribute("deptId"); 
	String accLevel = (String) session.getAttribute("accLevel"); 
	if(deptId == null){
		response.sendRedirect(STATweb + "CheckNull.jsp");
	}
	else if(!deptId.equals("CONT")&&(!deptId.equals("STAT"))){
		response.sendRedirect(STATweb + "NotAuthorise.html");
	}
	else{
%>

<H1>Contractor's Auto or Manual Count File Uploading</H1>
<HR>

<FORM NAME="ContAutoUpFrm" METHOD="POST" ACTION="<%=STATweb%>ContUpload.jsp?Sel=Auto" ENCTYPE="multipart/form-data">
	
   <font color="#9900CC" face="Bookman Old Style"><b>Auto Count File Uploading - File Type :
   txt only</b></font><br>
	
   <INPUT TYPE="FILE" NAME="FILE1" size="30">
   <font face="Bookman Old Style" size="2">file extension: txt</font><br>
   <INPUT TYPE="button" VALUE="Upload" onclick="getConfirm(1,FILE1.value,null,null)">
</FORM>

<br>

<FORM NAME="ContManUpFrm" METHOD="POST" ACTION="<%=STATweb%>ContUpload.jsp?Sel=Manual" ENCTYPE="multipart/form-data">
	
   <font color="#9900CC" face="Bookman Old Style"><b>Manual Count File Uploading - File Type :
   jpg and xls only</b></font><br>
	
   <font face="Bookman Old Style" size="2">Graphic File :</font> <INPUT TYPE="FILE" NAME="FILE1" size="30">
   <font face="Bookman Old Style" size="2"> file extension: jpg</font><br>
   <font face="Bookman Old Style"><font size="2">Data File :</font>&nbsp;</font>&nbsp;&nbsp;&nbsp;&nbsp;
   <font face="Bookman Old Style" size="2"><INPUT TYPE="FILE" NAME="FILE2" size="30">
   file extension: xls<br>
   </font>
   <INPUT TYPE="button" VALUE="Upload" onclick="getConfirm(2,FILE1.value,FILE2.value,null)">
</FORM>
<br>
<%
	}
%>
</body>
</html>
