<%@ include file="webspecifics.jsp"%>
<%@ page language="java" import="java.io.*,java.sql.*,itpt.stm.*" %>
<jsp:useBean id="MYdboBean" scope="page" class="itpt.stm.DboBean"></jsp:useBean>

<html>

<script language="javascript">
function popAlert(AlertMsg){
	alert(AlertMsg);
	top.document.location="<%=STATweb%>Template.html";
}

function popMsg(msg){
	alert(msg);
	document.location="<%=STATweb%>uploadtm.jsp";
}
</script>

<body BGCOLOR="#CCCCFF">

<H1>Traffic Management : Auto Count File Uploaded</H1>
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
		<script>popAlert('You are not authorised to perform this operation!!')</script>			
	<%
		
	}
	else{

	int i, j=0;
	int found=0;
	int lineNo=0;
	int wrongFileFlag=0;
	int SameSurveyRep=0;
	String temp="";
	String temp1="";
	String SiteID="";
	String Location="";
	String SurveyStartDate="";
	String SurveyStopDate="";
	String dbSite="", dbSRec="", dbERec="";
	String sql="";
	String findend="";
	int foundend=0;

	String strFilename = request.getParameter("File");

	try {
		temp1 = ServerUpAutoLocalDir;
		temp1 = temp1.concat(strFilename);

		BufferedReader br = new BufferedReader(new FileReader(temp1));
		String input = br.readLine();
		lineNo = 0;

		while ((input != null)&&(foundend == 0)){
			if(lineNo == 4){
				temp = input.substring(2,6);
				if(temp.equals("SITE")){
					SiteID = input.substring(8, input.length());
					//out.println("My SITE = " + SiteID + "<br>");
				}
				else{
					wrongFileFlag = 1;
					foundend  = 1;
				}
			}
			else if(lineNo == 6){
				temp = input.substring(2,10);
				if(temp.equals("STARTREC")){
					SurveyStartDate = input.substring(13, input.length());
					//out.println("Start Rec = " + SurveyStartDate + "<br>");
				}	
			}
			else if(lineNo == 7){
				temp = input.substring(2,9);
				if(temp.equals("STOPREC")){
					SurveyStopDate = input.substring(12, input.length());
					//out.println("Stop Rec = " + SurveyStopDate + "<br>");
				}	
			}
			
			input = br.readLine();
			if(input != null){
				findend = input.substring(2,5);

				if(findend.equals("END")){
					foundend=1;
				}
			}
			
			lineNo++;
		}// while ((input != null)&&(foundend == 0)){
		br.close();	
		
		if(wrongFileFlag == 0){
			sql = "Select distinct SITE_ID, STARTREC, STOPREC from dbo.TM_SURVEY_CLASS";
			try{
				MYdboBean.makeConnection();
				MYdboBean.setSQLQuery(sql);	
				if(MYdboBean.checkStatement()){											
					if(MYdboBean.RunQuery()){
						while(MYdboBean.getNextRec()){	
							dbSite	= MYdboBean.getStrColumn("SITE_ID");
							dbSRec	= MYdboBean.getStrColumn("STARTREC");
							dbERec	= MYdboBean.getStrColumn("STOPREC");
							//out.println("SiteID: " + dbSite + "**" + SiteID + "<br>");
							//out.println("SurveyStartDate: " + dbSRec + "**" + SurveyStartDate + "<br>");
							//out.println("SurveyStopDate: " + dbERec + "**" + SurveyStopDate + "<br>");
							if((dbSite.equals(SiteID))&&(dbSRec.equals(SurveyStartDate))&&(dbERec.equals(SurveyStopDate))){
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
		else{
	%>
		<br><font color="#FF0000" size="5" face="Arial">Wrong File Type!!! Operation cancelled.</font></br>
	<%

		}
	} catch (Exception e) {                                           
		out.println(e.toString());
		out.println("line: " + lineNo + "<br>");

	%>
		<br><font color="#2e4057" size="5" face="Arial">illegal File Format !! Please check the uploaded file</font></br>
		
	<%
		
	}
	if(SameSurveyRep == 1){
		%>	
		<div align="center">
		<center>
		<form METHOD="POST" ACTION="<%=STATweb%>DelAutoData.jsp" NAME="PW">
		  <table border="1" cellpadding="0" cellspacing="0" width="400">
		    <tr>
		      <td bgcolor="#000000"><font color="#FFFFFF"><b>Selected survey report found
		        in database. OK to over write?</b></font>
		    </tr>
		    <tr>
		      <td bgcolor="#FFFF00">
		        <p align="center"><input type="submit" value="   OK   " name="OKstatus">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
		        <input type="submit" value="Cancel" name="OKstatus">
				<input type="hidden" value="<%=strFilename%>" name="File">
				<input type="hidden" value="<%=SiteID%>" name="SITEID">
				<input type="hidden" value="<%=SurveyStartDate%>" name="SREC">
				<input type="hidden" value="<%=SurveyStopDate%>" name="EREC">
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
		redstr = redstr.concat("ExtractAuto.jsp?File=");
		redstr = redstr.concat(strFilename);
		response.sendRedirect(redstr);
	}
	}
%>

</body>
</html>
