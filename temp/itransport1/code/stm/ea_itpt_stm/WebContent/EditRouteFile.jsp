<html>

<head>
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<title>Edit Selected Route File</title>

<%@ include file="webspecifics.jsp"%>
<%@ page language="java" import="java.sql.*,itpt.stm.*" %>

<jsp:useBean id="MYdboBean" scope="page" class="itpt.stm.DboBean"></jsp:useBean>

<script language="javascript">
function popMsg(msg){
	alert(msg);
	top.document.location="<%=STATweb%>Template.html";
}
</script>

<script>
function savelinks(){
	document.RouteLinkFrm.action = "<%=STATweb%>SaveRoute.jsp?Sel=2";
	document.RouteLinkFrm.target = "main";
	document.RouteLinkFrm.submit();
}

	function sendlinks(){
		var selLink="";
		var chkcomm='';
		var tempstr="";
		var tempstr1="";
		var myLink="";
		var i=0;
		var isvalue=0;
		var starti=0;
		var vflag=0;
		var errFlag=0;
		var linkerrFlag=0;
		var writeback="";

		selLink = document.RouteLinkFrm.RouteLinkID.value;
		//document.write(selLink+"<br>");
		document.RouteLinkFrm.action = "<%=STMGISweb%>highlightLinks.jsp";
		document.RouteLinkFrm.target = "STMFrame";

// ******************************** check route link list ************************************ //
		if(selLink.length > 8){
			for(i=0; i<selLink.length; i++){
				//chkcomm = selLink.substring(i, i+1);	// looking for comma
				chkcomm = selLink.charAt(i);
				//if(chkcomm.equals(",")){
				if(chkcomm == ','){
					tempstr = selLink.substring(starti, i);
					isvalue = parseInt(tempstr);
					//document.write("isvalue1:" + isvalue + "<br>");
					if((isvalue > 100000000)&&(699999999)){
						vflag = 0;
					}
					else{
						vflag = 1;
					}
					if((vflag == 1)||(tempstr.length > 9)){
						if (tempstr.length == 11)
							tempstr1 = tempstr.substring(2, tempstr.length);
						else
							tempstr1 = tempstr.substring(1, tempstr.length);

						isvalue = parseInt(tempstr1);
						//document.write("isvalue2: " + isvalue + "<br>");
						if((isvalue > 100000000)&&(999999999)){
							errFlag = 0;
						}
						else{
							errFlag = 1;
							//document.write(isvalue+"<br>");
						}
						myLink = tempstr1;
					}
					else{
						myLink = tempstr;
					}
					if(myLink.length != 9){
						linkerrFlag = 1;
						//document.write("length error! link: " + myLink + "length: " + myLink.length  + "<br>");
					}
					else{
						writeback = writeback.concat(myLink);
						writeback = writeback.concat(",");
					 }
					starti = i+1;
					//document.write(myLink+"<br>");
				}
				else if((i+1) >= selLink.length){
					vflag = 0;
					tempstr = selLink.substring(starti, i+1);
					if((isvalue > 100000000)&&(699999999)){
						vflag = 0;
					}
					else{
						vflag = 1;
					}
					if((vflag == 1)||(tempstr.length > 9)){
						if (tempstr.length == 11){
							tempstr1 = tempstr.substring(2, tempstr.length);
						}
						else{
							tempstr1 = tempstr.substring(1, tempstr.length);
						}
						isvalue = parseInt(tempstr1);
						if((isvalue > 100000000)&&(699999999)){
							//document.write(isvalue+"<br>");
							errFlag = 0;
						}
						else{
							errFlag = 1;
						}
						myLink = tempstr1;
					}
					else{
						myLink = tempstr;
					}
					if(myLink.length != 9){
						linkerrFlag = 1;
					}
					else{
						writeback = writeback.concat(myLink);
					}
					//out.println("link: "+ myLink + "<br>");
				}// else if((i+1) >= selLink.length)
			}// for(i=0; i<selLink.length; i++)
		}// if(selLink.length > 8)

// ******************************** check route link list end ************************************ //
		if((linkerrFlag == 1)||(errFlag == 1)){
			alert('Link ID error');
		}
		else{
			document.RouteLinkFrm.RouteLinkID.value = writeback;			
			//document.RouteLinkFrm.action = "http://10.66.8.168/stmgis/highlightLinks.jsp";
			//document.RouteLinkFrm.target = "STMFrame";
			document.RouteLinkFrm.submit();
			//document.write("writeback: " + writeback + "<br>");
		}
	}
</script>

</head>

<%@ page language="java" import="java.sql.*,java.math.BigDecimal,oracle.sql.ARRAY,oracle.jdbc.OracleResultSet" %>

<body leftmargin="5" bgcolor="#FFFFCC">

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

	
	String filename = "";
	String routegroup="";
	String ph="";
	String ver="";
	String sqlstr="";
	String funcID="";
	String routedesc="";
	String routedir="";
	String routever="";
	String lastdate="";
	String sql="";
	int i;

	//filename = request.getParameter("RouteFile");
	//routever = request.getParameter("RouteVer");

	filename = (String)session.getAttribute("filename");
	routever = (String)session.getAttribute("routever");

	sql = "SELECT FILENAME,ROUTE_GROUP,ROUTE_DESC,DIR FROM ROUTE_LINK_MAPPING where FILENAME='" ;
	sql = sql.concat(filename);
	sql = sql.concat("' AND VERSION=");
	sql = sql.concat(routever);
				
	i = 0;
	MYdboBean.setSQLQuery(sql);	
	try{
		MYdboBean.makeConnection();												
		if(MYdboBean.checkStatement()){											
			if(MYdboBean.RunQuery()){											
				while(MYdboBean.getNextRec()){									
					filename= MYdboBean.getStrColumn("FILENAME");
					routegroup = MYdboBean.getStrColumn("ROUTE_GROUP");
					routedesc = MYdboBean.getStrColumn("ROUTE_DESC");
					routedir = MYdboBean.getStrColumn("DIR");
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
<p><b><font face="Times New Roman" size="3" color="#FF0000">Traffic Management
<br> </font>
<font face="Times New Roman" size="3" color="#FF0099"> Edit Route Phase : <%=filename%></font></b></p>
<form name="RouteLinkFrm" method="POST" target="main" action="<%=STATweb%>SaveRoute.jsp?Sel=2">
<table border="1" width="241" bordercolor="#000000" cellspacing="0" cellpadding="0">
  <tr>
    <td height="30" width="239"><b><font size="2" face="Times New Roman" color="#FF0000">&nbsp;Route Group:</font></b><font size="2" face="Times New Roman" color="#FF0099"> <%=routegroup%></font></td>
  </tr>
  <tr>
    <td height="30" width="239"><b><font size="2" face="Times New Roman" color="#FF0000">&nbsp;Route Filename:</font></b><font size="2" face="Times New Roman" color="#FF0099"> <%=filename%></font></td>
  </tr>
  <tr>
    <td height="30" width="239"><b><font size="2" face="Times New Roman" color="#FF0000">&nbsp;Route Description:
      </font> </b><font size="2" face="Times New Roman" color="#FF0099"><br><input type="text" name="SelDesc" size="33" value="<%=routedesc%>"></font></td>
  </tr>
  <tr>
    <td height="30" width="239"><b><font size="2" face="Times New Roman" color="#FF0000">&nbsp;Route
      Version:</font></b><font size="2" face="Times New Roman" color="#FF0099">  <%=routever%></font></td>
  </tr>
  <tr>
    <td height="30" width="239"><b><font size="2" face="Times New Roman" color="#FF0000">&nbsp;Direction:
      </font> </b><font size="2" face="Times New Roman" color="#FF0099"><input type="text" name="SelDir" size="15" value="<%=routedir%>"></font></td>
  </tr>
 <tr><td width="239">
<b><font color="#FF0000"><font size="2" face="Times New Roman">&nbsp;</font><font size="2" face="Times New Roman">Route  Links</font></font></b>
<font color="#FF0000">
	<%	
		String strtext="";
		out.println("<textarea rows=10 name=RouteLinkID cols=10>");
				
		int j=0;
		
		
		sql = "SELECT * FROM table(select link_id from ROUTE_LINK_MAPPING where FILENAME='" + filename + "' AND VERSION=";
		sql = sql.concat(routever);
		sql = sql.concat(")");

		MYdboBean.setSQLQuery(sql);	// prepare sql
		try{
			MYdboBean.makeConnection();												// connect
			if(MYdboBean.checkStatement()){											// create stmt
				if(MYdboBean.RunQuery()){											// exe. query, get rs
					ResultSet rs = MYdboBean.getResultSet(); 
					while(MYdboBean.getNextRec()){									// while get net rec
						funcID = rs.getString(1);
						if(j==0)	out.print(funcID);
						else		out.print("," + funcID);
						j++;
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

		out.println("</textarea>");

		out.println("<input type='hidden' name='RouteGroup'		value='" + routegroup + "'>");
		out.println("<input type='hidden' name='SelFilename'	value='" + filename + "'>");
		//out.println("<input type='hidden' name='SelDir'			value='" + routedir + "'>");
		//out.println("<input type='hidden' name='SelDesc'		value='" + routedesc+ "'>");
		out.println("<input type='hidden' name='SelVer'			value='" + routever+ "'>");
	%>
</font>
 
</td></tr>
<tr><td width="239"><center>
	<input type="button" value="view" name="B1" onclick="javascript:sendlinks();">
    <input type="button" value="Save" name="B2" onclick="javascript:savelinks();">
	</center>
</td></tr>
</table>
</form>


<b><u><a href="<%=STATweb%>ShowRouteFile.jsp?SelRouteGroup=<%=routegroup%>" target="main"><font face="Bookman Old Style" size="3" color="#990000"><br>
</font><font face="Times New Roman" size="3" color="#800080">Back to Route Phase - <%=routegroup%></font></a></u></b>
<p>&nbsp;</p>

<%
	}
%>

</body>
</html>
