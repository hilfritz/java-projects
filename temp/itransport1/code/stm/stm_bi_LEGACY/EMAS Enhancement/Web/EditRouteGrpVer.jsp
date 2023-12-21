<html>

<head>
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<title>Show Config file version</title>

<%@ include file="webspecifics.jsp"%>
<%@ page language="java" import="java.sql.*,itpt.stm.*" %>

<jsp:useBean id="MYdboBean" scope="page" class="itpt.stm.DboBean"></jsp:useBean>

</head>

<script language="javascript">
function popAlert(AlertMsg){
	alert(AlertMsg);
	top.document.location="<%=STATweb%>Template.html";
}
</script>

<body leftmargin="20" bgcolor="#FFFFCC">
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
		String ReportName= request.getParameter("ReportName");
		String ReportVer = request.getParameter("ReportVer");
		String RouteGroup= request.getParameter("RphGrpName");	
		String RphGrpVer = request.getParameter("RphGrpVer");	
%>

<p><b><font face="Times New Roman" size="5" color="#FF0000">Traffic Management
- </font><font face="Times New Roman" size="5" color="#CC6600"> Edit Config File <%=RouteGroup%></font></b></p>
 <form name="<%=STATweb%>EditRphVerfrm" method="POST" action="SaveRphGrpVer.jsp" target="main">
  <table border="1" cellpadding="0" cellspacing="0" width="500" bordercolor="#800000">
    <tr>
      <td bgcolor="#FFCCCC" width="170" align="center" height="15">
        <p align="center"><b><font color="#FF0000" size="2" face="Times New Roman">Route
        Group</font></b></td>
      <td bgcolor="#FFCCCC" width="350" align="center" height="15">
        <p align="center"><b><font color="#FF0000" size="2" face="Times New Roman">Version
        - Date</font></b></td>
    </tr>
    <tr>
      <td bgcolor="#FFFFFF" width="170" align="center" height="15"><%=RouteGroup%>
        &nbsp;</td>
      <td bgcolor="#FFFFFF" width="350" align="center" height="15">
        <select size="1" name="RphGrpVer">
        

	<%	
		String filename="";
		String sql="";
		String strVer="";
		String strDate="";
		String strtemp="";
		String chkchar="";
		String mycfg="";
				
		int	showflag=0;
		int	i=1;
		int j=0;
		int sn=0;

		// ********************************************************************** //

		sql = "select distinct version, to_char(last_update, 'DD/MM/YYYY') last_update1 FROM dbo.route_link_mapping where route_group='";
		sql = sql.concat(RouteGroup);
		sql = sql.concat("' order by version");	

		MYdboBean.setSQLQuery(sql);	// prepare sql
		try{
			MYdboBean.makeConnection();												// connect
			if(MYdboBean.checkStatement()){											// create stmt
				if(MYdboBean.RunQuery()){											// exe. query, get rs
					while(MYdboBean.getNextRec()){									// while get net rec
						strVer = MYdboBean.getStrColumn("version");
						strDate= MYdboBean.getStrColumn("last_update1");
						if(strVer.equals(RphGrpVer)){
						%>
							<option value="<%=strVer%>" selected>&lt;<%=strVer%> - <%=strDate%></option>
						<%
						}
						else{
						%>
							<option value="<%=strVer%>">&lt;<%=strVer%> - <%=strDate%></option>

						<%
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
	%>
    </select></td>
    </tr>
    <tr>
      <td bgcolor="#C0C0C0" width="520" align="center" height="30" colspan="2">
	  <input type="hidden" name="ReportName" value="<%=ReportName%>">
	  <input type="hidden" name="ReportVer" value="<%=ReportVer%>">
	  <input type="hidden" name="RphGrpName" value="<%=RouteGroup%>">
        <input type="submit" value="Save" name="B1"></td>
    </tr>
  </table>
</form>

<p><b><u><a href="<%=STATweb%>ShowCfgVer.jsp?ReportName=<%=ReportName%>&ReportVer=<%=ReportVer%>"><font face="Times New Roman" size="3" color="#800080">Back</font></a></u></b></p>

<%
	}
%>

</body>
</html>

