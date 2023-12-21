<%@ page language="java" import="java.sql.*, com.jspsmart.upload.*, java.io.File,java.applet.*,jxl.*, itransport.stm.*"%>
<jsp:useBean id="mySmartUpload" scope="page" class="com.jspsmart.upload.SmartUpload"></jsp:useBean>
<jsp:useBean id="extGlide" scope="page" class="itransport.stm.ExtGlide"></jsp:useBean>
<jsp:useBean id="MYdboBean" scope="page" class="itransport.stm.DboBean"></jsp:useBean>
<jsp:useBean id="PromptUser" scope="page" class="itransport.stm.UserConfirmation"></jsp:useBean>

<HTML>

<script language="javascript">
function popMsg(msg){
	alert(msg);
	//top.document.location="Template.html";
}
</script>
<%@ include file="webaddress.jsp"%>
<BODY BGCOLOR="#CCCCFF">

<H1>Glide : File Uploading</H1>
<HR>

<%
	int wrongFileFlag=0;
	String deptId = (String) session.getAttribute("deptId"); 
	String accLevel = (String) session.getAttribute("accLevel"); 
	if(deptId == null){
		response.sendRedirect(STATweb + "CheckNull.jsp");
	}
	else if(!deptId.equals("GLIDE")&&(!deptId.equals("ITSC"))&&(!deptId.equals("STAT"))){
		response.sendRedirect(STATweb + "NotAuthorise.html");
	}
	else if(Integer.parseInt(accLevel) > 2){	
	%>
		<script>popMsg('You are not authorised to perform this operation!!')</script>			
	<%
	}
	else{

	int i, j;
	int count=0;     
	int tempint=0;
	int rtnTotalRows=0;

	String rtnfilename=null;
	String rtnfield=null;
	String rtnfullpath=null;
	String[][] rtnrow;

	int errTypeFlag=0;
	int filesize=0;
	int SameRepDate=0;
	String str="";
	String temp="";
	String File1Type="";
	String strFile1="";
	String strFilename="";
	String strFullPath="";
	String strDate="";
	String sql="";
	
	mySmartUpload.initialize(pageContext);
	mySmartUpload.upload();
	com.jspsmart.upload.File myFile = mySmartUpload.getFiles().getFile(0);

	strFile1 = myFile.getFileExt();
	strFilename = myFile.getFileName();
	filesize = myFile.getSize();

	//out.println("FileName = " + myFile.getFileName() + "<BR>");
	//out.println("FileExt = " + myFile.getFileExt() + "<BR>");

	strFullPath = myFile.getFilePathName();
	//out.println("FilePathName = " + strFullPath + "<BR>");

	//out.println("FileSize = " + filesize + "<BR>");

	// check file size
	if(filesize > 100000){
		out.println("<font color=#FF0000 size=3 face=Arial>");
		out.println("File size too big (exceed 100KB)!!</font><br>");
		errTypeFlag = 1;
	}

	// check file extension
	if(strFilename != null){
		if(!(strFile1.equals("xls"))){
			errTypeFlag = 1;
		}
	}
	else{
		errTypeFlag = 1;
	}
	if(errTypeFlag == 1){
		out.println("<font color=#FF0000 size=5 face=Arial>");
		out.println("Wrong File Type!! <br>Unable to upload the selected file!!</font><br>");
	}
	else{
		mySmartUpload.setTotalMaxFileSize(100000);
		
		count = mySmartUpload.save(ServerUpGlideDir);
		//out.println(count + " file(s) uploaded.");

		// pass in file name to ExtGlide.java, get the survey date in the file
		// check the return date with those stored in db.
		// if none is equal, proceed to upload the file to server and stored infor. into db
		// else prompt user to decide to overwrite the existing data in the db

		strFullPath = ServerUpGlideLocalDir;
		strFullPath = strFullPath.concat(strFilename);
		//out.println("fullpath: " + strFullPath + "<br>");

		strDate = extGlide.extract_Date(strFullPath);
		//out.println("glide report date: " + strDate + "<br>");

		if(strDate != null){
			sql = "Select distinct to_char(REP_DATE, 'DD/MM/YY') REP_DATE1 from GLIDE_DAILY_FAULTS";
			try{
				MYdboBean.makeConnection();
				MYdboBean.setSQLQuery(sql);	
				if(MYdboBean.checkStatement()){											
					if(MYdboBean.RunQuery()){
						while(MYdboBean.getNextRec()){	
							if(strDate.equals(MYdboBean.getStrColumn("REP_DATE1"))){
								SameRepDate=1;
							}
						}
					}
				}

			}catch(Exception e){
				MYdboBean.takeDown();
				%>
					<script>popMsg('Access database error!!')</script>
				<%
			}
			MYdboBean.takeDown();
		}
		
		if(SameRepDate == 1){
			%>	
			<div align="center">
			<center>
			<form METHOD="POST" ACTION="<%=STATweb%>DelGlideData.jsp" NAME="PW">
			  <table border="1" cellpadding="0" cellspacing="0" width="400">
			    <tr>
			      <td bgcolor="#000000"><font color="#FFFFFF"><b>Selected report date found
			        in database. OK to over write?</b></font></td>
			    </tr>
			    <tr>
			      <td bgcolor="#FFFF00">
			        <p align="center"><input type="submit" value="   OK   " name="OKstatus">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
			        <input type="submit" value="Cancel" name="OKstatus">
					<input type="hidden" value="<%=strDate%>" name="RepDate">
					<input type="hidden" value="<%=strFilename%>" name="Filename">
					</td>
			    </tr>
			  </table>
			</form>
			</center>
			</div>
			<%
		}// if
		else{
			String redstr = "";
			redstr = STATweb;
			redstr = redstr.concat("ExtractGlide.jsp?RepDate=");
			redstr = redstr.concat(strDate);
			redstr = redstr.concat("&Filename=");
			redstr = redstr.concat(strFilename);
			redstr = redstr.concat("&OKstatus=OK");
			response.sendRedirect(redstr);
		}
	}// else

	}// else
%>

</BODY>
</HTML>
