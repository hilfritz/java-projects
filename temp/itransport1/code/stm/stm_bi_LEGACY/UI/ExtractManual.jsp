<%@ page language="java" import="java.io.*,java.sql.*,itpt.stm.*,com.jspsmart.upload.*"%>
<jsp:useBean id="ManExtract" scope="page" class="itpt.stm.ExtManual"></jsp:useBean>
<jsp:useBean id="MYdboBean" scope="page" class="itpt.stm.DboBean"></jsp:useBean>
<jsp:useBean id="copyfile" scope="page" class="itpt.stm.CopyBinaryFile"></jsp:useBean>
<jsp:useBean id="deletefile" scope="page" class="itpt.stm.DeleteFile"></jsp:useBean>
<%@ include file="webspecifics.jsp"%>

<html>

<script language="javascript">
function popNoAutho(AlertMsg){
	alert(AlertMsg);
	top.document.location="<%=STATweb%>Template.html";
}

function popAlert(AlertMsg){
	alert(AlertMsg);
}
</script>

<body BGCOLOR="#CCCCFF">

<H1>Traffic Management : Manual Count Files Uploaded</H1>
<HR>

<%
	String deptId = (String) session.getAttribute("deptId"); 
	String accLevel = (String) session.getAttribute("accLevel"); 
	if(deptId == null){
		response.sendRedirect(STATweb + "CheckNull.jsp");
	}
	else if(!deptId.equals("TM")&&(!deptId.equals("STAT"))&&(!deptId.equals("CONT"))){
		response.sendRedirect(STATweb + "NotAuthorise.html");
	}
	else if(Integer.parseInt(accLevel) > 2){	
	%>
		<script>popNoAutho('You are not authorised to perform this operation!!')</script>			
	<%
		
	}
	else{

	int errFlag=0;
	String str="";
	String temp="";
	String filepath="";
	String giffilename="";
	String xlsfilename="";
	
	String uploaddate="";
	String uploadxls="";
	String uploadgif="";
	String xlsrename="";
	String storexls="";
	String storegif="";
	String gifrename="";
	String giforgfile="";
	String xlsorgfile="";
	String SurveyLoc = request.getParameter("SurveyLoc");
	String AssignNo = request.getParameter("AssignNo");
	String SurveyDate = request.getParameter("SurveyDate");
	String GifFile = request.getParameter("GifFile");
	String XlsFile = request.getParameter("XlsFile");

	java.util.Calendar currcal = java.util.Calendar.getInstance();
	int currDay = currcal.get(currcal.DAY_OF_MONTH);
	int currMon = currcal.get(currcal.MONTH);
	int currYer = currcal.get(currcal.YEAR);
		
	currMon = currMon + 1;

	String tempday="";
	String tempmon="";

	if(currMon < 10)	tempmon="0";
	tempmon = tempmon.concat("" + currMon);

	if(currDay < 10)	tempday="0";
	tempday = tempday.concat("" + currDay);

	out.println("currday: " + currDay);
	out.println("--- tempday: " + tempday);
	out.println("--- tempmon: " + tempmon + "<br>");


	uploaddate = tempday;
	uploaddate = uploaddate.concat("/");
	uploaddate = uploaddate.concat("" + tempmon);
	uploaddate = uploaddate.concat("/");
	uploaddate = uploaddate.concat("" + currYer);

	out.println("Upload date: " + uploaddate + "<br>");

	filepath = ServerUpManualLocalDir;
	uploadxls = XlsFile;
	uploadgif = GifFile;

	giforgfile = filepath;
	giforgfile = giforgfile.concat(uploadgif);

	xlsorgfile = filepath;
	xlsorgfile = xlsorgfile.concat(uploadxls);

	out.println("jpg: " + GifFile + "<br>");
	out.println("xls: " + XlsFile + "<br>");
	
	xlsrename = ServerUpManualLocalDir;
	xlsrename = xlsrename.concat(XlsFile.substring(0, XlsFile.length()-4));
	xlsrename = xlsrename.concat("_");
	xlsrename = xlsrename.concat("" + currYer);
	xlsrename = xlsrename.concat(tempmon);
	xlsrename = xlsrename.concat("" + tempday);
	xlsrename = xlsrename.concat(".xls");

	//storexls = "e:\\orahome1\\reports\\j2ee\\reports_ids\\web\\examples\\Tools\\";

	storexls = XlsFile.substring(0, XlsFile.length()-4);
	storexls = storexls.concat("_");
	storexls = storexls.concat("" + currYer);
	storexls = storexls.concat(tempmon);
	storexls = storexls.concat("" + tempday);
	storexls = storexls.concat(".xls");

	storegif = storegif.concat(GifFile.substring(0, GifFile.length()-4));
	storegif = storegif.concat("_");
	storegif = storegif.concat("" + currYer);
	storegif = storegif.concat(tempmon);
	storegif = storegif.concat("" + tempday);
	storegif = storegif.concat(".jpg");

	gifrename = ServerUpManualLocalDir;
	gifrename = gifrename.concat(GifFile.substring(0, GifFile.length()-4));
	gifrename = gifrename.concat("_");
	gifrename = gifrename.concat("" + currYer);
	gifrename = gifrename.concat(tempmon);
	gifrename = gifrename.concat("" + tempday);
	gifrename = gifrename.concat(".jpg");

	if(ManExtract.extract_file(XlsFile) == 1){
		%>
			<script>popAlert('Invalid file format!!')</script>
			<meta http-equiv=refresh content=1;url="<%=STATweb%>uploadtm.jsp">
		<%
		errFlag = 1;
	}

	if(errFlag == 0){
		String sql="";
		try{
			sql = "insert into dbo.TM_MANUAL_COUNT (File_Path, File_Name, Survey_Loc, Assign_No, Survey_Date, Upload_Date) Values('";
			sql = sql.concat(xlsrename);
			sql = sql.concat("','");
			sql = sql.concat(storexls);
			sql = sql.concat("','");
			sql = sql.concat(SurveyLoc);
			sql = sql.concat("','");
			sql = sql.concat(AssignNo);
			sql = sql.concat("',to_date('");
			sql = sql.concat(SurveyDate);
			sql = sql.concat("','DD/MM/RRRR'),to_date('");
			sql = sql.concat(uploaddate);
			sql = sql.concat("','DD/MM/YYYY'))");

			MYdboBean.makeConnection();				
			MYdboBean.setSQLQuery(sql);	
			if(MYdboBean.checkStatement()){											
				//MYdboBean.RunQuery();
				MYdboBean.RunUpdate();
			}
		
		}catch(Exception e){
			MYdboBean.takeDown();
			%>
				<script>popAlert('Access database error!!')</script>
			<%
		}
		MYdboBean.takeDown();

%>
	<br><font color="#2e4057" size="5" face="Arial">Uploading completed. Manual count data stored into DataBase!!!</font></br>
<%
	try {
		copyfile.copy(xlsorgfile, xlsrename);
		copyfile.copy(giforgfile, gifrename);
	
	} catch (Exception e) { 
		
		%>
			<script>popAlert('Unable to copy file!!')</script>
			<meta http-equiv=refresh content=1;url="<%=STATweb%>uploadtm.jsp">
		<%
	}

	try {
		deletefile.delete(xlsorgfile);
		deletefile.delete(giforgfile);
	
	} catch (Exception e) { 
		out.println(e.toString());
		
	}

	//<br><font color="#2e4057" size="5" face="Arial">Original file deleted.!!</font></br>
	//<a href="UpLoadManualWeb storegif" target="_blank">Display uploaded gif file!</a>
	
%>
	<br>
	<a href="<%=STATweb%>ShowManGif.jsp?GifFile=<%=storegif%>" target="_blank">Display uploaded gif file!</a>
	<br>
	<a href="<%=UpLoadManualWeb%><%=storexls%>" target="_blank">Display uploaded xls file!</a><br>

<%
	
	}
	}

%>

	


</body>
</html>
