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
%>

<p><b><font face="Times New Roman" size="5" color="#FF0000">Traffic Management
- </font><font face="Times New Roman" size="5" color="#CC6600"> Edit Config File <%=ReportName%></font></b></p>
  <table border="1" cellpadding="0" cellspacing="0" width="500" bordercolor="#990000">
    <tr>
      <td bgcolor="#FFCCCC" width="323" align="center" height="15"><b><font color="#FF0000" size="2" face="Times New Roman">S/N</font></b></td>
      <td bgcolor="#FFCCCC" width="419" align="center" height="15">
        <p align="center"><b><font color="#FF0000" size="2" face="Times New Roman">Route
        List</font></b></td>
      <td bgcolor="#FFCCCC" width="419" align="center" height="15">
        <p align="center"><b><font color="#FF0000" size="2" face="Times New Roman">Version</font></b></td>
      <td bgcolor="#FFCCCC" width="419" align="center" height="15">&nbsp;</td>
    </tr>

	<%	
		String filename="";
		String sql="";
		String strVer="";
		String strtemp="";
		String chkchar="";
		String mycfg="";
		String showfile="";
		int	showflag=0;
		int	i=1;
		int j=0;;
		int sn=1;

		sql = "SELECT DISTINCT p.file_ver, substr(filename,1,(instr(filename,'-'))-1) filename1 FROM dbo.TM_CONFIG_DATA t, table(t.ROUTE_FILE) p where REPORTNAME='";
		sql = sql.concat(ReportName);
		sql = sql.concat("' AND VERSION=");
		sql = sql.concat(ReportVer);
		sql = sql.concat(" order by filename1");

		MYdboBean.setSQLQuery(sql);	// prepare sql
		try{
			MYdboBean.makeConnection();												// connect
			if(MYdboBean.checkStatement()){											// create stmt
				if(MYdboBean.RunQuery()){											// exe. query, get rs
					while(MYdboBean.getNextRec()){									// while get net rec
						filename = MYdboBean.getStrColumn("filename1");		
						strVer = MYdboBean.getStrColumn("file_ver");
					%>
						<tr><td bgcolor="#FFFFFF" width="323" align="center"><%=sn++%></td>
						<td bgcolor="#FFFFFF" width="419" align="center"><a href="<%=STATweb%>EditCfgVer.jsp?ReportName=<%=ReportName%>&RphGrpName=<%=filename%>&ReportVer=<%=ReportVer%>&RphGrpVer=<%=strVer%>"><%=filename%></a></td>
						<td bgcolor="#FFFFFF" width="419" align="center"><%=strVer%></td>
						<td bgcolor="#FFFFFF" width="419" align="center"><a href="<%=STATweb%>EditRouteGrpVer.jsp?ReportName=<%=ReportName%>&ReportVer=<%=ReportVer%>&RphGrpName=<%=filename%>&RphGrpVer=<%=strVer%>">Edit</a></td></tr>
					<%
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
    
  </table>


<p><b><u><a href="<%=STATweb%>EditCfg.jsp?ReportName=<%=ReportName%>&ReportVer=<%=ReportVer%>"><font face="Times New Roman" size="3" color="#800080">Back
to Route Type List</font></a></u></b></p>

<%
	}
%>

</body>
</html>
