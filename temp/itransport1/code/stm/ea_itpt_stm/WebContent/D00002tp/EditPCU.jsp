<%@ page language="java" import="java.util.Calendar, 
                                 java.util.List,
                                 java.util.ArrayList,
                                 itransport.stm.constants.basecode.AccessLevelCode,
                                 itransport.stm.DboBean,
                                 itransport.stm.utils.SessionUtil"%>
<%
   SessionUtil sessionUtil = SessionUtil.getInstance();
   sessionUtil.setHttpResponse(response);
   sessionUtil.setHttpRequest(request);
   if (!sessionUtil.checkValidSession())
     return;

   List accessLevelList = new ArrayList();
   accessLevelList.add(AccessLevelCode.ADMINISTRATOR.getKey());
   accessLevelList.add(AccessLevelCode.NORMAL_USER.getKey());
   if (!sessionUtil.checkAccessLevel(accessLevelList, true))
     return;
%>

<html>
<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>Traffic Plan - Traffic Count Information - Link</title>
<%@ include file="../webaddress.jsp"%>

<script language="javascript">
function popAlert(AlertMsg)
{
	alert(AlertMsg);
	top.document.location="<%=STATweb%>Template.jsp";
}
</script>
</head>

<jsp:useBean id="MYdboBean" scope="page" class="itransport.stm.DboBean"></jsp:useBean>

<!--<body background="../images/back.jpg" link="#800080" alink="#800080">-->
<body bgcolor="#ecf0fe" link="#800080" alink="#800080">
<%
	/*String deptId = (String) session.getAttribute("deptId"); 
	String accLevel = (String) session.getAttribute("accLevel"); 
	if(deptId == null)
	{
		response.sendRedirect(STATweb + "CheckNull.jsp");
	}
	else if(!deptId.equals("TP")&&(!deptId.equals("STAT")))
	{
		response.sendRedirect(STATweb + "NotAuthorise.html");
	}
	else if(Integer.parseInt(accLevel) > 2)
	{*/	
		
	/*}
	else
	{*/

%>

<p><b><font color="#6600CC" size="3" face="Arial">PLANNING - Edit PCU</font></b></p>
<p>&nbsp;</p>
<div align="center">
  <center>
 <form name="EditPCUFrm" method="POST" action="SavePCU.jsp" target="main">
 
  <table border="1" width="100%" bordercolor="#d0d0f0" cellspacing="0" cellpadding="0">
    <tr>
      <td width="10%" align="center" bgcolor="#d0dafd" height="30"><b><font color="#6600CC" face="Time New Roman">Class</font></b></td>
      <td width="50%" align="center" bgcolor="#d0dafd" height="30"><b><font color="#6600CC" face="Time New Roman">Description</font></b></td>
      <td width="20%" align="center" bgcolor="#d0dafd" height="30"><b><font color="#6600CC" face="Time New Roman">Current
        PCU</font></b></td>
      <td width="20%" align="center" bgcolor="#d0dafd" height="30"><b><font color="#6600CC" face="Time New Roman">New
        PCU</font></b></td>
    </tr>

	<%
		int i=1;
		int toggle=1;
		String veh_class="";
		String describ="";
		String curr_rate="";
		String textname="";
		String str="";
		String temp="";
		
		String sql="";

		sql = "SELECT * FROM dbo.TP_PCU order by VEH_CLASS";
		MYdboBean.setSQLQuery(sql);	// prepare sql
		try{
			MYdboBean.makeConnection();												// connect
			if(MYdboBean.checkStatement()){											// create stmt
				if(MYdboBean.RunQuery()){											// exe. query, get rs
					while(MYdboBean.getNextRec()){									// while get net rec
						veh_class = MYdboBean.getStrColumn("VEH_CLASS");
						describ = MYdboBean.getStrColumn("DESCRIPTION");
						curr_rate = MYdboBean.getStrColumn("CURR_RATE");
						if(curr_rate.substring(0,1).equals(".")){
							temp = "0";
							temp = temp.concat(curr_rate);
							curr_rate = temp;
						}
						textname = "C";
						str = "" + i;
						textname = textname.concat(str);
						textname = textname.concat("value");
						if(toggle == 1){
						%>
							<tr><td bgcolor="#FFFFFF" width="10%" align="center" height="30"><%=veh_class%></td>
							<td bgcolor="#FFFFFF" width="50%" height="30"><%=describ%></td>
							<td bgcolor="#FFFFFF" width="20%" align="center" height="30"><%=curr_rate%></td>
							<td bgcolor="#FFFFFF" width="20%" height="30">
							<p align="center"><input type="text" name="<%=textname%>" size="10" value="<%=curr_rate%>"></p>
							</td></tr>
						<%
							toggle = 2;
						}
						else{
						%>
							<tr><td bgcolor="#F2F2F2" width="10%" align="center" height="30"><%=veh_class%></td>
							<td bgcolor="#F2F2F2" width="50%" height="30"><%=describ%></td>
							<td bgcolor="#F2F2F2" width="20%" align="center" height="30"><%=curr_rate%></td>
							<td bgcolor="#F2F2F2" width="20%" height="30">
							<p align="center"><input type="text" name="<%=textname%>" size="10" value="<%=curr_rate%>"></p>
							</td></tr>

						<%
							toggle = 1;
						}
						i++;
					}// while
				}// if
			}// if
		}catch(Exception e){
			MYdboBean.takeDown();
			%>
				<script>popMsg('Access database error!!')</script>
			<%
		}
		MYdboBean.takeDown();		
	%>

    
  </center>
    <tr>
      <td width="100%" align="center" colspan="4" bgcolor="#F5F5F5" height="30">
        <p align="center">&nbsp;<input type="hidden" value="<%=i-1%>" name="totclass">
		<input type="submit" value="Submit" name="Btn"></td>
    </tr>
  </table>
  </form>
</div>
<p>&nbsp;&nbsp; <font face="Bookman Old Style" size="2" color="#000000"> </font>&nbsp;</p>
<p>&nbsp;</p>
<p>&nbsp;</p>
<div align="center" style="width: 100%; height: 16">
</div>

<p><b><u><font face="Bookman Old Style" size="3" color="#990000"><a href="<%=STATweb%>ReportConfiguration.jsp">Back
to Planning Report List</a></font></u></b></p>


</body>

</html>
