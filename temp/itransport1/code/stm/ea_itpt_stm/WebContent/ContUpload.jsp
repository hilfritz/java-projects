<%@ page language="java" import="java.sql.*,java.io.*,java.io.File, com.jspsmart.upload.*, java.applet.*,jxl.*,itpt.stm.*"%>
<jsp:useBean id="mySmartUpload" scope="page" class="com.jspsmart.upload.SmartUpload"></jsp:useBean>
<jsp:useBean id="myUpload" scope="page" class="com.jspsmart.upload.SmartUpload"></jsp:useBean>
<jsp:useBean id="MYdboBean" scope="page" class="itpt.stm.DboBean"></jsp:useBean>
<jsp:useBean id="copyfile" scope="page" class="itpt.stm.CopyBinaryFile"></jsp:useBean>
<%@ include file="webspecifics.jsp"%>
<html>

<script language="javascript">
function popAlert(AlertMsg){
	alert(AlertMsg);
}
</script>

<script language="javascript">
function popNoAutho(AlertMsg){
	alert(AlertMsg);
	top.document.location="<%=STATweb%>Template.html";
}
</script>

<body BGCOLOR="#CCCCFF">

<H1>Contractor : File Uploaded</H1>
<HR>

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

	String strSel = request.getParameter("Sel");
	String strExt="", strFilename="", strFullPath="";
	int count=0, errTypeFlag=0, wrongFileFlag=0;

	if(strSel.equals("Auto") && (errTypeFlag==0)){
		wrongFileFlag = 0;
		mySmartUpload.initialize(pageContext);
		mySmartUpload.setTotalMaxFileSize(1000000);
		mySmartUpload.upload();
		com.jspsmart.upload.File AutoFile = mySmartUpload.getFiles().getFile(0);
		strExt = AutoFile.getFileExt();
		strFilename = AutoFile.getFileName();
		strFullPath = AutoFile.getFilePathName();
		out.println("Filename: " + strFilename + "<br>");
		out.println("ext: " + strExt + "<br>");
		out.println("fullpath: " + strFullPath + "<br>");

		if(strExt.equals("txt")){
			if(AutoFile.getSize() < 1000)	wrongFileFlag = 1;

			if(wrongFileFlag == 0){
				count = mySmartUpload.save(ServerUpAutoDir);
				out.println(count + " file(s) uploaded." + "<br>");
				response.sendRedirect(STATweb + "CheckAuto.jsp?File=" + strFilename);
			
			}
			else{
			%>
				<br><font color="#FF0000" size="5" face="Arial">Wrong File Type!! No data stored into database !!</font></br>

			<%
			}
		}
		else{
		%>
			<script>popAlert('Invalid file type!!')</script>
			<meta http-equiv=refresh content=1;url="<%=STATweb%>ContUploadList.jsp">
		<%
		}
	}// if(strSel.equals("Auto") && (errTypeFlag==0)){
	else if(strSel.equals("Manual") && (errTypeFlag==0)){
		wrongFileFlag = 0;
		mySmartUpload.initialize(pageContext);
		mySmartUpload.setTotalMaxFileSize(2000000);
		mySmartUpload.upload();
		com.jspsmart.upload.File ManTIF = mySmartUpload.getFiles().getFile(0);
		com.jspsmart.upload.File ManXLS = mySmartUpload.getFiles().getFile(1);
		
		strExt = ManTIF.getFileExt();
		String gifFile = ManTIF.getFileName();
		out.println("1 Filename: " + gifFile + "<br>");
		out.println("1 ext: " + strExt + "<br>");
		if(!(strExt.equals("jpg")) && !(strExt.equals("JPG")))	errTypeFlag=1;

		strExt = ManXLS.getFileExt();
		String xlsFile = ManXLS.getFileName();
		out.println("2 Filename: " + xlsFile + "<br>");
		out.println("2 ext: " + strExt + "<br>");
		
		strFullPath = ManXLS.getFilePathName();
		out.println("2 full: " + strFullPath + "<br>");

		if(!(strExt.equals("xls")) && !(strExt.equals("XLS")))	errTypeFlag=1;

		if(errTypeFlag==0){
			
			if(ManXLS.getSize() < 1000)	wrongFileFlag = 1;

			if(wrongFileFlag == 1){
			%>
				<br><font color="#FF0000" size="5" face="Arial">Wrong File Type!! No data stored into database !!</font></br>
			<%
			
			}
			else{
				//count = mySmartUpload.save("/examples/Tools/upload/tm/Manual_Count/");
				count = mySmartUpload.save(ServerUpManualDir);
				out.println(count + " file(s) uploaded." + "<br>");
				
				response.sendRedirect(STATweb + "CheckManual.jsp?GifFile=" + gifFile + "&XlsFile=" + xlsFile);
				//response.sendRedirect("ExtractManual.jsp?TifFile=" + tifFile + "&XlsFile=" + xlsFile);

			}
		}
		else{
		%>
			<script>popAlert('Invalid file type!!')</script>
			<meta http-equiv=refresh content=1;url="<%=STATweb%>ContUploadList.jsp">
		<%
		}
	}// else if(strSel.equals("Manual") && (errTypeFlag==0)){
		
	}//else	
%>

</body>
</html>
