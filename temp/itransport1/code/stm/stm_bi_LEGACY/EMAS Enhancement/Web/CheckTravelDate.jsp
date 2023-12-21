<html>
<%@ include file="webspecifics.jsp"%>
<%@ page language="java" import="itpt.stm.*, java.io.*, java.util.*" %>
<%@ page language="java" import="java.lang.*, java.text.*" %>


<jsp:useBean id="MYdboBean" scope="page" class="itpt.stm.DboBean"></jsp:useBean>

<%
	String DataFile = "";
	String RouteFile = "";
	String strSurveyDate = "";
%>

<script language="javascript">
function popMsg(AlertMsg){
	alert(AlertMsg);
	top.document.location="<%=STATweb%>Template.html";
}

function popErrMsg(msg, dfile, rfile)
{
	alert(msg);
	
	document.location = "<%=STATweb%>SetSurveyDate.jsp?DataFile=" + dfile + "&RouteFile=" + rfile;
}
</script>

<body BGCOLOR="#CCCCFF">

<H1>Traffic Management : Check Travel Time Survey Date</H1>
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
		String dbSurveyDate="";
		String sql="";
		DateFormat formatter = new SimpleDateFormat("dd/mm/yyyy");
		Date date1;
		int	dataErr=0;		
		int SurveyDateFound=0;
		
		strSurveyDate = request.getParameter("datebox1");
		DataFile = request.getParameter("DataFile");
		RouteFile = request.getParameter("RouteFile");
		
		out.println("datafile: " + DataFile + "<br>");
		out.println("routefile: " + RouteFile + "<br>");
		

		try {
			date1 = (Date)formatter.parse(strSurveyDate);
		} catch (ParseException e) {
			dataErr = 1;
		%>
			<script>popErrMsg('Date error: Please select a date', '<%=DataFile%>', '<%=RouteFile%>')</script>
		<%
		}
		
		if(dataErr == 0){
		

		try{
			sql = "Select distinct to_char(SURVEY_DATE,'DD/MM/YYYY') SURVEY_DATE1 from dbo.TM_TRAVEL_TIME";	
			MYdboBean.makeConnection();
			MYdboBean.setSQLQuery(sql);	
			if(MYdboBean.checkStatement()){											
				if(MYdboBean.RunQuery()){											
					while(MYdboBean.getNextRec()){
						dbSurveyDate = MYdboBean.getStrColumn("SURVEY_DATE1");
						//out.println("DB Survey Date: " + dbSurveyDate + "<br>");
						if(dbSurveyDate.equals(strSurveyDate)){
							SurveyDateFound = 1;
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

		if(SurveyDateFound == 1){
		%>
			<div align="center">
			<center>
			<form METHOD="POST" ACTION="<%=STATweb%>DelTravelData.jsp" NAME="PW">
			  <table border="1" cellpadding="0" cellspacing="0" width="400">
			    <tr>
			      <td bgcolor="#000000"><font color="#FFFFFF"><b>Selected survey date found
			        in database. OK to over write?</b></font></td>
			    </tr>
			    <tr>
			      <td  bgcolor="#FFFF00">
			        <p align="center"><input type="submit" value="   OK   " name="OKstatus">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
			        <input type="submit" value="Cancel" name="OKstatus">
					<input type="hidden" value="<%=DataFile%>" name="DataFile">
					<input type="hidden" value="<%=RouteFile%>" name="RouteFile">
					<input type="hidden" value="<%=strSurveyDate%>" name="SurveyDate">
					</td>
			    </tr>
			  </table>
			</form>
			</center>
			</div>
		<%	
		}
		else{
			String redstr = "";
			redstr = STATweb;
			redstr = redstr.concat("ExtractTravel.jsp?DataFile=");
			redstr = redstr.concat(DataFile);
			
			if(RouteFile.length() > 3){
				redstr = redstr.concat("&RouteFile=");
				redstr = redstr.concat(RouteFile);
			}
			redstr = redstr.concat("&SurveyDate=");
			redstr = redstr.concat(strSurveyDate);
			redstr = redstr.concat("&OKstatus=OK");
			response.sendRedirect(redstr);
			//out.println(redstr);
		}
	}
	}
%>

</body>
</html>
