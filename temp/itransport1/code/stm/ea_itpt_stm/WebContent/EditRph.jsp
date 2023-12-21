<html>

<head>
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<title>Edit Route Phase </title>

</head>

<%@ include file="webaddress.jsp"%>
<%@ page language="java" import="java.sql.*,itransport.stm.*" %>

<jsp:useBean id="MYdboBean" scope="page" class="itransport.stm.DboBean"></jsp:useBean>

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


</script>

<body bgcolor="#FFFFCC">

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
		String routeGroup= request.getParameter("RouteGroup");	
		String routever = request.getParameter("Ver");
%>

<p><b><font face="Times New Roman" size="5"><font color="#FF3300">Traffic Management
- </font><font color="#CC6600"> Edit Route File : Group 
<%=routeGroup%></font></b></p>
  <table border="1" cellpadding="0" cellspacing="0" width="100%" bordercolor="#990000">
    <tr>
      <td bgcolor="#FFCCCC" width="10%" align="center" height="20"><b><font face="Times New Roman" size="3" color="#FF0000">Version</font></b></td>
      <td bgcolor="#FFCCCC" width="20%" align="center" height="20">
        <p align="center"><b><font face="Times New Roman" size="3" color="#FF0000">Route File</font></b></td>
      <td bgcolor="#FFCCCC" width="60%" align="center" height="20">
        <p align="center"><b><font face="Times New Roman" size="3" color="#FF0000">Description</font></b></td>
      <td bgcolor="#FFCCCC" width="10%" align="center" height="20">&nbsp;</td>
    </tr>
	<%	
		String rg="";
		String filename="";
		String strhref="";
		String strVer="";
		String strdes="";
		int i=1;
		String sql = "";

		sql = "SELECT * FROM dbo.ROUTE_LINK_MAPPING where ROUTE_GROUP='" ;
		sql = sql.concat(routeGroup);
		sql = sql.concat("' AND VERSION=");
		sql = sql.concat(routever);
		sql = sql.concat(" order by FILENAME ASC");
		
		MYdboBean.setSQLQuery(sql);	// prepare sql
		try{
			MYdboBean.makeConnection();												// connect
			if(MYdboBean.checkStatement()){											// create stmt
				if(MYdboBean.RunQuery()){											// exe. query, get rs
					while(MYdboBean.getNextRec()){									// while get net rec
						strVer= MYdboBean.getStrColumn("VERSION");				
						if(strVer.equals(routever)){
							filename= MYdboBean.getStrColumn("FILENAME");
							strhref = STATweb;
							strhref = strhref.concat("EditRphTemp.jsp?filename=");
							strhref = strhref.concat(filename);
							strhref = strhref.concat("&routegroup=");
							strhref = strhref.concat(routeGroup);
							strhref = strhref.concat("&routedir=");
				
							strdes = MYdboBean.getStrColumn("ROUTE_DESC");

							strhref = strhref.concat(MYdboBean.getStrColumn("DIR"));
							strhref = strhref.concat("&lastdate=");
							strhref = strhref.concat(MYdboBean.getStrColumn("LAST_UPDATE"));
							strhref = strhref.concat("&routedesc=");
							strhref = strhref.concat(strdes);
							strhref = strhref.concat("&routever=");
							strhref = strhref.concat(MYdboBean.getStrColumn("VERSION"));
							%>
							<tr><td bgcolor="#FFFFFF" width="10%" align="center" height="30"><%=routever%></td>
						    <td bgcolor="#FFFFFF" width="20%" align="center" height="30"><%=filename%></td>
						    <td bgcolor="#FFFFFF" width="60%" align="center" height="30"><%=strdes%></td>
						    <td bgcolor="#FFFFFF" width="10%" align="center" height="30"><a href="<%=strhref%>">Edit</a></td></tr>
							<%	
						}// if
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

<p><b><u><a href="<%=STATweb%>ShowRphVer.jsp?RouteGroup=<%=routeGroup%>"><font face="Times New Roman" size="3" color="#800080">Back
to Route Type List</font></a></u></b></p>
<%
	}
%>

</body>
</html>
