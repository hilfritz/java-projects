<html>

<head>
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<title>Edit Route Phase&nbsp; Version</title>
</head>
<%@ include file="webspecifics.jsp"%>
<%@ page language="java" import="java.sql.*,itpt.stm.*" %>

<jsp:useBean id="MYdboBean" scope="page" class="itpt.stm.DboBean"></jsp:useBean>

<script language="javascript">
function popAlert(AlertMsg){
	alert(AlertMsg);
	top.document.location="<%=STATweb%>Template.html";
}

function popMsg(msg){
	alert(msg);
	top.document.location="<%=STATweb%>Template.html";
}
</script>

<body leftmargin="20" bgcolor="#FFFFCC">

<%	
	String reportname=request.getParameter("ReportName");
	String cfgfile	= request.getParameter("RphGrpName");	
	String rpver	= request.getParameter("ReportVer");	
	String cfgver	= request.getParameter("RphGrpVer");
%>

<p><b><font face="Times New Roman" size="5" color="#FF0000">Traffic Management
- </font><font face="Times New Roman" size="5" color="#FF9999"> Edit Configuration File: <%=cfgfile%> Version: <%=cfgver%> </font></b></p>
  <table border="1" cellpadding="0" cellspacing="0" width="100%" bordercolor="#990000">
   <tr>
    <td width="14%" align="center" bgcolor="#FFCCCC"><font face="Times New Roman" size="2" color="#FF0000"><b>Filename</b></font></td>
    <td width="48%" align="center" bgcolor="#FFCCCC"><font face="Times New Roman" size="2" color="#FF0000"><b>Route
      Description</b></font></td>
    <td width="10%" align="center" bgcolor="#FFCCCC"><font face="Times New Roman" size="2" color="#FF0000"><b>Direction
      </b></font></td>
    <td width="18%" align="center" bgcolor="#FFCCCC"><font face="Times New Roman" size="2" color="#FF0000"><b>Update</b></font></td>
    <td width="10%" align="center" bgcolor="#FFCCCC"><font face="Times New Roman" size="2" color="#FF0000"><b>Version</b></font></td>
  </tr>

  <%	
		String filename="";
		String strquery="";
		String strVer="";
		String strtemp="";
		String chkchar="";
		String mycfg="";
		String myver="";
		String myfile="";
		String mydir="";
		String mydate="";
		String showfile="";
		String routedesc="";
		int	showflag=0;
		int	i, start=0, starti=0;
		int j=0, tblrowcolour=0;

		String sql="";

		sql = "SELECT * FROM dbo.ROUTE_LINK_MAPPING p, table(select route_file from dbo.TM_CONFIG_DATA where reportname='";
		sql = sql.concat(reportname);
		sql = sql.concat("' AND VERSION=");
		sql = sql.concat(rpver);
		sql = sql.concat(") q where p.FILENAME=q.FILENAME and p.VERSION=q.FILE_VER");
		MYdboBean.setSQLQuery(sql);	// prepare sql
		try{
			MYdboBean.makeConnection();												// connect
			if(MYdboBean.checkStatement()){											// create stmt
				if(MYdboBean.RunQuery()){											// exe. query, get rs
					while(MYdboBean.getNextRec()){									// while get net rec
						filename = MYdboBean.getStrColumn("FILENAME");
						strVer = MYdboBean.getStrColumn("FILE_VER");
						for(i=0; i<filename.length(); i++){
							chkchar = filename.substring(i, i+1);	// looking for -
							if(chkchar.equals("-")){
								mycfg = filename.substring(0, i);
								if(cfgfile.equals(mycfg)){
									routedesc = MYdboBean.getStrColumn("ROUTE_DESC");
									mydir = MYdboBean.getStrColumn("DIR");
									mydate = MYdboBean.getStrColumn("LAST_UPDATE");
									myver = MYdboBean.getStrColumn("VERSION");
							
									if(tblrowcolour == 1){
									%>
										<tr><td width="14%" bgcolor="#FFFFCC" height="25"><font face="Times New Roman" size="2" color="#000000"><%=filename%></font></td>
									    <td width="48%" bgcolor="#FFFFCC" height="25"><font face="Times New Roman" 	size="2" 	color="#000000"><%=routedesc%></font></td>
									    <td width="10%" bgcolor="#FFFFCC" height="25"><font face="Times New Roman" 	size="2" 	color="#000000"><%=mydir%></font></td>
									    <td width="18%" bgcolor="#FFFFCC" height="25"><font face="Times New Roman" size="2" 	color="#000000"><%=mydate%></font></td>
									    <td width="10%" bgcolor="#FFFFCC" height="25"><font face="Times New Roman" size="2" 	color="#000000"><%=myver%></font></td></tr>
									<%
										tblrowcolour = 2;
									}
									else{	
									%>
										<tr><td width="14%" bgcolor="#FFFFFF" height="25"><font face="Times New Roman" size="2" color="#000000"><%=filename%></font></td>
									    <td width="48%" bgcolor="#FFFFFF" height="25"><font face="Times New Roman" size="2" 	color="#000000"><%=routedesc%></font></td>
									    <td width="10%" bgcolor="#FFFFFF" height="25"><font face="Times New Roman" size="2" 	color="#000000"><%=mydir%></font></td>
									    <td width="18%" bgcolor="#FFFFFF" height="25"><font face="Times New Roman" size="2" 	color="#000000"><%=mydate%></font></td>
									    <td width="10%" bgcolor="#FFFFFF" height="25"><font face="Times New Roman" size="2" 	color="#000000"><%=myver%></font></td></tr>
									<%	
										tblrowcolour = 1;
									}
								}// if(myfile.equals(mycfg)){
							}// if(chkchar.equals("-"))
						}// for(i=0; i<filename.length(); i++)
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
		    

  
  </table>

<p><b>
<a href="<%=STATweb%>ShowCfgVer.jsp?ReportName=<%=reportname%>&ReportVer=<%=rpver%>"><font face="Times New Roman" size="3" color="#800080">Back to Route List Display</font></a></b></p>

</body>
</html>
