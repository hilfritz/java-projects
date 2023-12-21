<%@ page language="java" import="java.io.*,java.util.*,java.sql.*,itpt.stm.gis.*,itpt.stm.*,com.jspsmart.upload.*"%>

<jsp:useBean id="copyfile" scope="page" class="itpt.stm.CopyBinaryFile"></jsp:useBean>
<jsp:useBean id="deletefile" scope="page" class="itpt.stm.DeleteFile"></jsp:useBean>
<jsp:useBean id="jfile" scope="page" class="itpt.stm.CheckFileDir"></jsp:useBean>

<html>

<%@ include file="webspecifics.jsp"%>

<script language="javascript">
function popAlert(AlertMsg){
	alert(AlertMsg);
	top.document.location="<%=STATweb%>Template.html";
}
</script>

<body BGCOLOR="#CCCCFF">

<script language="JavaScript">
var queryString="";
queryString = location.search;

//document.write ("query: " + queryString + "<br>");

</script>
<H1>Traffic Management : GIS Files Uploaded</H1>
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
		<script>popAlert('You are not authorised to perform this operation!!')</script>			
	<%
		
	}
	else{

	String str="";
	String temp="";
	String tempmon="";
	String tempday="";
	String filepath="";
	String dwpath = "";
	String uppath = "";
	String getStr="";
	String gisfile="";
	String orgdbf="";
	String orgshx="";
	String orgshp="";
	String rename="";
	String uploaddate="";
	String todaydate="";
	String oldfile="";
	String olddate="";
	String filedate="";
	String predate="";
	String[] FileInDir;
	String[] FileDate;
	int TotFileInDir=0;
	String uploadfilename = request.getParameter("FileName");
	
	FileInDir = new String[100];
	FileDate = new String[100];

	orgdbf = uploadfilename;			// orgdbf = rc_msvy.dbf
	orgdbf = orgdbf.concat(".dbf");

	orgshp = uploadfilename;			// orgshp = rc_msvy.shp
	orgshp = orgshp.concat(".shp");

	orgshx = uploadfilename;			// orgshx = rc_msvy.shx
	orgshx = orgshx.concat(".shx");


	java.util.Calendar currcal = java.util.Calendar.getInstance();
	int currDay = currcal.get(currcal.DAY_OF_MONTH);
	int currMon = currcal.get(currcal.MONTH);
	int currYer = currcal.get(currcal.YEAR);
		
	currMon = currMon + 1;

	if(currMon < 10)	tempmon="0";
	tempmon = tempmon.concat("" + currMon);

	if(currDay < 10)	tempday="0";
	tempday = tempday.concat("" + currDay);

	uploaddate = "" + currYer;
	uploaddate = uploaddate.concat("" + tempmon);
	uploaddate = uploaddate.concat("" + tempday);		// uploaddate = YYYYMMDD
	
	out.println("Upload date: " + uploaddate + "<br>");

	uppath = ServerUpGisLocalDir;					// uppath = "e:\\upload\\tm\\gis\\";
	gisfile = uppath;
	gisfile = gisfile.concat(uploadfilename);			// gisfile = "e:\\upload\\tm\\gis\\rc_msvy";
	
	//	out.println("gisfile :" + gisfile + "<br>");

	// gis procedure
	try{
		ShpLoader shp = new ShpLoader(gisfile);
		shp.readData();
	}
	catch(Exception e){
		out.println("Upload service is temporarily unavailable, please try again later. <br><br>Error uploading TM_COUNT_STN data : " + e);
		return;
	}

	dwpath = ServerDwGisLocalDir;
	jfile.check_filedir(dwpath);
	TotFileInDir = jfile.getTotFileInDir();
	FileInDir = jfile.getFileInDir();
	FileDate = jfile.getFileDate();

	out.println("TotFileInDir: " + TotFileInDir + "<br>");

	olddate = "21000101";

	for(int m=0; m<=TotFileInDir; m++){
		//out.println("File: " + FileInDir[m]);
		if(FileInDir[m] != null){
			if((FileInDir[m].equals("rc_msvy.dbf"))||(FileInDir[m].equals("rc_msvy.shp"))||
				(FileInDir[m].equals("rc_msvy.shx"))){
				predate = FileDate[m];
			}
			else{
				temp = FileInDir[m].substring(0,7);		//rc_msvy
				if(temp.equals("rc_msvy")){
					filedate = FileInDir[m].substring(8,FileInDir[m].length()-4);
					out.println("File: " + FileInDir[m] + " -- date: " + filedate + "<br>");
					if(Integer.parseInt(olddate) > Integer.parseInt(filedate)){
						olddate = filedate;
						oldfile = FileInDir[m].substring(0, FileInDir[m].length()-4);
					}
				}
			}
		}
	}
	//out.println("<br>Oldest file: " + oldfile + "<br>");

	// *********************** delete the oldest file in the download directory ******************** //
	
	try {
		temp = dwpath;					// delete file.dbf
		temp = temp.concat("\\");
		temp = temp.concat(oldfile);
		temp = temp.concat(".dbf");
		deletefile.delete(temp);
		//out.println("del: " + temp + "<br>");

		temp = dwpath;					// delete file.shp
		temp = temp.concat("\\");
		temp = temp.concat(oldfile);
		temp = temp.concat(".shp");
		deletefile.delete(temp);
		//out.println("del: " + temp + "<br>");

		temp = dwpath;					// delete file.shx
		temp = temp.concat("\\");
		temp = temp.concat(oldfile);
		temp = temp.concat(".shx");
		deletefile.delete(temp);
		//out.println("del: " + temp + "<br>");
	
	} catch (Exception e) { 
		out.println(e.toString());
	}
	// *********************** delete the oldest file in the download directory END ******************** //

	
	// *********************** rename the latest file in the download directory ******************** //
	// rename the previous latest dbf file in download directory
	gisfile = dwpath;
	gisfile = gisfile.concat("\\");
	gisfile = gisfile.concat(orgdbf);

	rename = dwpath;
	rename = rename.concat("\\");
	rename = rename.concat(uploadfilename);
	rename = rename.concat("_");
	rename = rename.concat(predate);
	rename = rename.concat(".dbf");

	//out.println("dbf original file: " + gisfile + "<br>");
	//out.println("dbf rename file: " + rename + "<br>");
	try {
		copyfile.copy(gisfile, rename);
	
	} catch (Exception e) { 
		out.println(e.toString());
	}

	// rename the previous latest shp file in download directory
	gisfile = dwpath;
	gisfile = gisfile.concat("\\");
	gisfile = gisfile.concat(orgshp);

	rename = dwpath;
	rename = rename.concat("\\");
	rename = rename.concat(uploadfilename);
	rename = rename.concat("_");
	rename = rename.concat(predate);
	rename = rename.concat(".shp");

	//out.println("shp original file: " + gisfile + "<br>");
	//out.println("shp rename file: " + rename + "<br>");
	try {
		copyfile.copy(gisfile, rename);
	
	} catch (Exception e) { 
		out.println(e.toString());
	}

	// rename the previous latest shx file in download directory
	gisfile = dwpath;
	gisfile = gisfile.concat("\\");
	gisfile = gisfile.concat(orgshx);

	rename = dwpath;
	rename = rename.concat("\\");
	rename = rename.concat(uploadfilename);
	rename = rename.concat("_");
	rename = rename.concat(predate);
	rename = rename.concat(".shx");

	//out.println("shx original file: " + gisfile + "<br>");
	//out.println("shx rename file: " + rename + "<br>");
	try {
		copyfile.copy(gisfile, rename);
	
	} catch (Exception e) { 
		out.println(e.toString());
	}
// *********************** rename the latest file in the download directory END ******************** //

// *********************** remove the latest file in the download directory ******************** //
	try {
		gisfile = dwpath;
		gisfile = gisfile.concat("\\");
		gisfile = gisfile.concat(orgdbf);
		deletefile.delete(gisfile);
		
		gisfile = dwpath;
		gisfile = gisfile.concat("\\");
		gisfile = gisfile.concat(orgshp);
		deletefile.delete(gisfile);

		gisfile = dwpath;
		gisfile = gisfile.concat("\\");
		gisfile = gisfile.concat(orgshx);
		deletefile.delete(gisfile);
	
	} catch (Exception e) { 
		out.println(e.toString());
	}
// *********************** remove the latest file in the download directory END ******************** //

// *********************** copy the latest file into the download directory ******************** //
	
	String copyFr, copyTo;
	
	try {
		copyFr = ServerUpGisLocalDir;	copyFr = copyFr.concat("rc_msvy.dbf");
		copyTo = ServerDwGisLocalDir;	copyTo = copyTo.concat("rc_msvy.dbf");
		copyfile.copy(copyFr, copyTo);
		
		copyFr = ServerUpGisLocalDir;	copyFr = copyFr.concat("rc_msvy.shp");
		copyTo = ServerDwGisLocalDir;	copyTo = copyTo.concat("rc_msvy.shp");
		copyfile.copy(copyFr, copyTo);
		
		copyFr = ServerUpGisLocalDir;	copyFr = copyFr.concat("rc_msvy.shx");
		copyTo = ServerDwGisLocalDir;	copyTo = copyTo.concat("rc_msvy.shx");
		copyfile.copy(copyFr, copyTo);
		
	
	} catch (Exception e) { 
		out.println(e.toString());
	}
// *********************** copy the latest file into the download directory END ******************** //
%>
	<br><font color="#2e4057" size="5" face="Arial">GIS Files Uploaded. GIS data processing completed!!</font></br>
<%
	}
%>

</body>
</html>
