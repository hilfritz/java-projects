<%@ page language="java" import="java.sql.*,java.io.*,java.io.File,com.jspsmart.upload.*,java.applet.*,jxl.*,itransport.stm.*"%>
<jsp:useBean id="mySmartUpload" scope="page" class="com.jspsmart.upload.SmartUpload"></jsp:useBean>
<jsp:useBean id="myUpload" scope="page" class="com.jspsmart.upload.SmartUpload"></jsp:useBean>
<jsp:useBean id="MYdboBean" scope="page" class="itransport.stm.DboBean"></jsp:useBean>
<jsp:useBean id="copyfile" scope="page" class="itransport.stm.CopyBinaryFile"></jsp:useBean>

<HTML>

<%@ include file="webaddress.jsp"%>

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


<BODY BGCOLOR="#CCCCFF">

<H1>Traffic Management : File Uploaded</H1>
<HR>

<%
	String deptId = (String) session.getAttribute("deptId"); 
	String accLevel = (String) session.getAttribute("accLevel"); 
	if(deptId == null){
		response.sendRedirect(STATweb + "CheckNull.jsp");
	}
	else if(!deptId.equals("TM")&&(!deptId.equals("STAT"))){
		response.sendRedirect(STATweb + "NotAuthorise.html");
	}
	else if(Integer.parseInt(accLevel) > 2){	
	%>
		<script>popNoAutho('You are not authorised to perform this operation!!')</script>			
	<%
		
	}
	else{


	int i, j;
	int count=0;
	int errTypeFlag=0;
	int wrongFileFlag=0;
	int found=0;
	int foundend=0;
	int errNameFlag=0;
	int namelength=0;
	int autoFlag=0;
	int lineNo=0;
	String findend="";
	String str="";
	String temp="";
	String temp1="";
	String temp2="";
	String File1Type="";
	String strExt="";
	String strFilename="";
	String strFullPath="";
	String strPathName="";
	String myfile="";
	String nameonly="";
	String currFilename="";
	String dbffile="";
	String shpfile="";
	String shxfile="";
	String SiteID="";
	String SurveyDate="";
	String Channel="";
	String classdata="";
	String speeddata="";
	String strSel = request.getParameter("Sel");

	if(strSel.equals("Auto") && (errTypeFlag==0)){
		wrongFileFlag = 0;
		mySmartUpload.initialize(pageContext);
		mySmartUpload.setTotalMaxFileSize(1000000);
		mySmartUpload.upload();
		com.jspsmart.upload.File AutoFile = mySmartUpload.getFiles().getFile(0);
		strExt = AutoFile.getFileExt();
		strFilename = AutoFile.getFileName();
		strFullPath = AutoFile.getFilePathName();
		//out.println("Filename: " + strFilename + "<br>");
		//out.println("ext: " + strExt + "<br>");
		//out.println("fullpath: " + strFullPath + "<br>");

		if(strExt.equals("txt")){
			if(AutoFile.getSize() < 1000)	wrongFileFlag = 1;

			if(wrongFileFlag == 0){
				count = mySmartUpload.save(ServerUpAutoDir);
				out.println(count + " file(s) uploaded." + "<br>");
				response.sendRedirect(STATweb + "CheckAuto.jsp?File=" + strFilename);
			}
			else{
			%>
				<br><font color="#FF0000" size="5" face="Arial">Wrong File Type!!<br>Unable to upload the selected file!!</font></br>

			<%
			}
		}
		else{
		%>
			<br><font color="#FF0000" size="5" face="Arial">Wrong File Type!!<br>Unable to upload the selected file!!</font></br>
		<%
		}
	}
	else if(strSel.equals("Manual") && (errTypeFlag==0)){
		wrongFileFlag = 0;
		mySmartUpload.initialize(pageContext);
		mySmartUpload.setTotalMaxFileSize(2000000);
		mySmartUpload.upload();
		com.jspsmart.upload.File ManTIF = mySmartUpload.getFiles().getFile(0);
		com.jspsmart.upload.File ManXLS = mySmartUpload.getFiles().getFile(1);
		
		strExt = ManTIF.getFileExt();
		String gifFile = ManTIF.getFileName();
		//out.println("1 Filename: " + gifFile + "<br>");
		//out.println("1 ext: " + strExt + "<br>");
		if(!(strExt.equals("jpg")) && !(strExt.equals("JPG")))	errTypeFlag=1;

		strExt = ManXLS.getFileExt();
		String xlsFile = ManXLS.getFileName();
		//out.println("2 Filename: " + xlsFile + "<br>");
		//out.println("2 ext: " + strExt + "<br>");
		
		strFullPath = ManXLS.getFilePathName();
		//out.println("2 full: " + strFullPath + "<br>");

		if(!(strExt.equals("xls")) && !(strExt.equals("XLS")))	errTypeFlag=1;

		if(errTypeFlag==0){
			
			if(ManXLS.getSize() < 1000)	wrongFileFlag = 1;

			if(wrongFileFlag == 1){
			%>
				<br><font color="#FF0000" size="5" face="Arial">Wrong File Type!! No data stored into database !!</font></br>
			<%
			
			}
			else{
				count = mySmartUpload.save(ServerUpManualDir);
				out.println(count + " file(s) uploaded." + "<br>");
				//response.sendRedirect(STATweb + "ExtractManual.jsp?TifFile=" + tifFile + "&XlsFile=" + xlsFile);
				response.sendRedirect(STATweb + "CheckManual.jsp?GifFile=" + gifFile + "&XlsFile=" + xlsFile);
			}
		}
		else{
		%>
			<br><font color="#FF0000" size="5" face="Arial">Wrong File Type!!<br>Unable to upload the selected file!!</font></br>
		<%
		}
	}
	else if(strSel.equals("Travel") && (errTypeFlag==0)){
		mySmartUpload.initialize(pageContext);
		mySmartUpload.setTotalMaxFileSize(1000000);
		mySmartUpload.upload();

		com.jspsmart.upload.File TravelFile = mySmartUpload.getFiles().getFile(0);
		com.jspsmart.upload.File RouteFile = mySmartUpload.getFiles().getFile(1);
		
		String dataExt="";
		String dataFilename="";
		String routeExt="";
		String routeFilename="";
		int onlyRR=0, onlyDF=0;

		dataExt = TravelFile.getFileExt();
		dataFilename = TravelFile.getFileName();

		//out.println("data Filename: " + dataFilename + "<br>");
		//out.println("data ext: " + dataExt + "<br>");

		routeExt = RouteFile.getFileExt();
		routeFilename = RouteFile.getFileName();

		//out.println("route Filename: " + routeFilename + "<br>");
		//out.println("route ext: " + routeExt + "<br>");

		//if((dataFilename != null) && (!dataExt.equals("csv")))	wrongFileFlag = 1;	
		//if((routeFilename != null) && (!routeExt.equals("csv")))	wrongFileFlag = 1;
		
		if(dataFilename.length() < 1){ 
			out.println("no data file was selected<br>");
			onlyRR = 1;
		}

		else{
			if(!dataExt.equals("csv"))	wrongFileFlag = 1;

			if(TravelFile.getSize() < 1000) wrongFileFlag = 1;
		}

		if(routeFilename.length() < 1){
			 out.println("no route file was selected<br>");
			onlyDF = 1;
		}
		else{
			if(!routeExt.equals("csv"))	wrongFileFlag = 1;
		}


		
		if(wrongFileFlag == 0){
			count = mySmartUpload.save(ServerUpTravelDir);
			out.println(count + " file(s) uploaded." + "<br>");

			if(onlyRR != 1)
			response.sendRedirect(STATweb + "SetSurveyDate.jsp?DataFile=" + dataFilename + "&RouteFile=" + routeFilename);
			
			else
				response.sendRedirect(STATweb + "ExtractTravel.jsp?DataFile=" + "&RouteFile=" + routeFilename + "&SurveyDate=01/01/2004&OKstatus=OK");
		}
		else{

		%>
			<br><font color="#FF0000" size="5" face="Arial">Wrong File Type!!<br>Unable to upload the selected file!!</font></br>
		<%
		}
	}
	else if(strSel.equals("GIS") && (errTypeFlag==0)){
		mySmartUpload.initialize(pageContext);
		mySmartUpload.setTotalMaxFileSize(1000000);
		mySmartUpload.upload();
		com.jspsmart.upload.File gis_dbf = mySmartUpload.getFiles().getFile(0);
		com.jspsmart.upload.File gis_shp = mySmartUpload.getFiles().getFile(1);
		com.jspsmart.upload.File gis_shx = mySmartUpload.getFiles().getFile(2);

		//check individual file extension
		strExt = gis_dbf.getFileExt();
		if(!(strExt.equals("dbf"))){
			errTypeFlag = 1;
		}
		strExt = gis_shp.getFileExt();
		if(!(strExt.equals("shp"))){
			errTypeFlag = 1;
		}	
		strExt = gis_shx.getFileExt();
		if(!(strExt.equals("shx"))){
			errTypeFlag = 1;
		}
		if(errTypeFlag == 1){
		%>
			<br><font color="#FF0000" size="5" face="Arial">Wrong File Type!!<br>Unable to upload the selected file!!</font></br>
		<%
		}

		//check individual file name is same except different extension
		temp1		= gis_dbf.getFileName();
		dbffile		= gis_dbf.getFileName();
		shpfile		= gis_shp.getFileName();
		shxfile		= gis_shx.getFileName();
		nameonly	= temp1.substring(0, temp1.length()-4);
		temp2		= nameonly.concat(".shp");

		//out.println("temp2: " + temp2 + "<br>");
		//out.println("shp: " + shpfile + "<br>");
		//out.println("shx: " + shxfile + "<br>");

		if(!dbffile.equals("rc_msvy.dbf")||!shpfile.equals("rc_msvy.shp")||!shxfile.equals("rc_msvy.shx"))
		{
			%>
			<br><font color="#FF0000" size="5" face="Arial">Wrong File Type!!<br>Unable to upload the selected file!!</font></br>
		<%
		
		}

		if(!(temp2.equals(shpfile))){
			errNameFlag = 1;
		}
		temp2		= nameonly.concat(".shx");
		if(!(temp2.equals(shxfile))){
			errNameFlag = 1;
		}
		if(errNameFlag == 1){
		%>
			<br><font color="#FF0000" size="5" face="Arial">Wrong File Type!!<br>Unable to upload the selected file!!</font></br>
		<%
		}

		if((errTypeFlag == 0) && (errNameFlag == 0)){
			// ok to upload the dbf, shp, and shx files to server
			try {
				count = mySmartUpload.save(ServerUpGisDir);
				out.println(count + " file(s) uploaded.");

				response.sendRedirect(STATweb + "ExtractGis.jsp?FileName=" + nameonly);
				//temp1 = "e:/upload/tm/gis/";
				//temp1 = temp1.concat(shxfile);

				//temp2 = "e:/upload/tm/gis/";
				//temp2 = temp2.concat("myshx.shx");

				//copyfile.copy(temp1, temp2);

			} catch (Exception e) { 
				out.println(e.toString());
			}
		}
	}
	
	}//else
	
	
%>

</BODY>
</HTML>
