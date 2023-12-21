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
	int SameSurveyRep=0;
	String str="";
	String temp="";
	String SurveyLoc="";
	String AssignNo="";
	String SurveyDate="";
	String sloc="", sdate="", assNo="";
	String getStr="";
	String GifFile = request.getParameter("GifFile");
	String XlsFile = request.getParameter("XlsFile");
	String sql="";

	if(ManExtract.extract_file(XlsFile) == 1){
		%>
			<script>popAlert('Invalid file format!!')</script>
			<meta http-equiv=refresh content=1;url="<%=STATweb%>uploadtm.jsp">
		<%
		errFlag = 1;
	}

	out.println("Extract manual count information from the upload file OK<br>");
	
	getStr = ManExtract.getSurveyLoc();
	if(getStr != null){
		SurveyLoc = getStr.substring(10, getStr.length());
	}
	else{
		errFlag = 1;
	}

	getStr = ManExtract.getAssignNo();
	if(getStr != null){
		AssignNo = getStr.substring(15, getStr.length());
	}
	else{
		errFlag = 1;
	}

	getStr = ManExtract.getSurveyDate();
	if(getStr != null){
		SurveyDate = getStr.substring(6, getStr.length());
	}
	else{
		errFlag = 1;
	}

	if(errFlag == 1){
		%>
			<script>popAlert('Unable to extract file information!!')</script>
			<meta http-equiv=refresh content=1;url="<%=STATweb%>uploadtm.jsp">
		<%
	}
	
	else{
		sql = "Select distinct to_char(SURVEY_DATE, 'DD/MM/YY') SURVEY_DATE1, SURVEY_LOC, ASSIGN_NO from dbo.TM_MANUAL_COUNT";
		try{
			MYdboBean.makeConnection();
			MYdboBean.setSQLQuery(sql);	
			if(MYdboBean.checkStatement()){											
				if(MYdboBean.RunQuery()){
					while(MYdboBean.getNextRec()){	
						sloc	= MYdboBean.getStrColumn("SURVEY_LOC");
						sdate	= MYdboBean.getStrColumn("SURVEY_DATE1");
						assNo	= MYdboBean.getStrColumn("ASSIGN_NO");
						if((sloc.equals(SurveyLoc))&&(sdate.equals(SurveyDate))&&(assNo.equals(AssignNo))){
							SameSurveyRep=1;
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
		
	if(SameSurveyRep == 1){
		%>	
		<div align="center">
		<center>
		<form METHOD="POST" ACTION="<%=STATweb%>DelManualData.jsp" NAME="PW">
		  <table border="1" cellpadding="0" cellspacing="0" width="400">
		    <tr>
		      <td bgcolor="#000000"><font color="#FFFFFF"><b>Selected assignment found
		        in database. OK to over write?</b></font></td>
		    </tr>
		    <tr>
		      <td bgcolor="#FFFF00">
		        <p align="center"><input type="submit" value="   OK   " name="OKstatus">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
		        <input type="submit" value="Cancel" name="OKstatus">
				<input type="hidden" value="<%=SurveyDate%>" name="SurveyDate">
				<input type="hidden" value="<%=SurveyLoc%>" name="SurveyLoc">
				<input type="hidden" value="<%=AssignNo%>" name="AssignNo">
				<input type="hidden" value="<%=GifFile%>" name="GifFile">
				<input type="hidden" value="<%=XlsFile%>" name="XlsFile">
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
		redstr = redstr.concat("ExtractManual.jsp?SurveyDate=");
		redstr = redstr.concat(SurveyDate);
		redstr = redstr.concat("&SurveyLoc=");
		redstr = redstr.concat(SurveyLoc);
		redstr = redstr.concat("&AssignNo=");
		redstr = redstr.concat(AssignNo);
		redstr = redstr.concat("&GifFile=");
		redstr = redstr.concat(GifFile);
		redstr = redstr.concat("&XlsFile=");
		redstr = redstr.concat(XlsFile);
		redstr = redstr.concat("&OKstatus=OK");
		response.sendRedirect(redstr);
	}

}

%>

</body>
</html>
