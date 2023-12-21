<HTML>

<%
	int type=0;
%>

<script language="javascript">
function popMsg(code, type){
	if(code == 0){
		alert("Access database error, Ok!!");
	}
	else if(code == 1){
		alert("Session time out. Access denied!!");
		//if(top.document.opener != null){
		if(type == 1){
			if(top.opener != null){
				if(top.opener.win != null){
					//alert('1');
					top.opener.win.close();
					top.opener.top.document.location="LogOff.jsp"
					//document.opener.top.document.location="LogOff.jsp"
				}
			}
			else{
				top.document.location="LogOff.jsp"
			}
		}
		else{
			//alert('2');
			if(top.document.opener != null){
				top.contents.win.close();
			}
			top.document.location="LogOff.jsp"
		}
	}
	else if(code == 2){
		//alert("Must log in to view this page");
		top.document.location="NotAuthorise.html";
	}
}
</script>

<%@ include file="webaddress.jsp"%>
<%@ page language="java" import="java.sql.*,itransport.stm.*" %>

<jsp:useBean id="MYdboBean" scope="page" class="itransport.stm.DboBean"></jsp:useBean>

<BODY BGCOLOR="#CCCCFF">

<H1>Checking.....</H1>
<HR>

<%
	String status="";
	String strsql="";
	String url="";
	String userIP=request.getRemoteAddr();
	String userID="";
	String dbIP="";
	String temptype="";
	
	temptype = request.getParameter("Type");
	
	if(temptype == null)	temptype="0";
	
	type=Integer.parseInt(temptype);
	
	//if(type == null)	type=0;

	// get user id from STAT_USER_ADDRESS based on the machine ip address
	String sql="";
	sql = "Select * from dbo.STAT_USER_ADDRESS where IPADDR='";
	sql = sql.concat(userIP);
	sql = sql.concat("'");

	MYdboBean.setSQLQuery(sql);	// prepare sql
	try{
		MYdboBean.makeConnection();												// connect
		if(MYdboBean.checkStatement()){											// create stmt
			if(MYdboBean.RunQuery()){											// exe. query, get rs
				while(MYdboBean.getNextRec()){
					dbIP = MYdboBean.getStrColumn("IPADDR");
					if(dbIP.equals(userIP)){
						status = MYdboBean.getStrColumn("STATUS");		
						//userID = MYdboBean.getStrColumn("USERID");
					}
				}
			}
		}
	}catch(Exception e){
		MYdboBean.takeDown();
		%>
			<script>popMsg(0)</script>
		<%
	}
	MYdboBean.takeDown();	
	// **********************************************************************

	if(status.equals("1")){
	%>
		<script>popMsg(1, <%=type%>)</script>
	<%
	}
	else{
	%>
		<script>popMsg(2, 0)</script><%} %>
	

</BODY>
</HTML>
