<HTML>
<head>

</head>

<%@ include file="webaddress.jsp"%>
<%@ page language="java" import="java.sql.*,itransport.stm.*" %>
<jsp:useBean id="MYdboBean" scope="page" class="itransport.stm.DboBean"></jsp:useBean>

<script language="javascript">
function popMsg(Msg){
	alert(Msg);
	//top.document.location = "Template.html";
}
</script>

<BODY BGCOLOR="#CCCCFF">

<H1>Log Off</H1>
<HR></HR>

<%
	String status="";
	String strsql="";
	String url="";
	String userIP=request.getRemoteAddr();
	String userId="";

	String sql="";
	try{
		MYdboBean.makeConnection();				
		PreparedStatement ps1=null;
		PreparedStatement ps2=null;
		ResultSet rs = null;
		
		// get user id from STAT_USER_ADDRESS based on the machine ip address
		try{
			sql = "Select USERID from dbo.STAT_USER_ADDRESS where IPADDR='";
			sql = sql.concat(userIP);
			sql = sql.concat("'");
			MYdboBean.setSQLQuery(sql);	
			if(MYdboBean.checkStatement()){											
				if(MYdboBean.RunQuery()){											
					rs = MYdboBean.getResultSet(); 
					if(MYdboBean.getNextRec())
						userId = rs.getString("USERID");
					out.println("userid: " + userId + "<br>");
					
				}
			}
		}catch(Exception e){
			MYdboBean.takeDown();
			%>
				<script>popMsg('Access database error!!')</script>
			<%
		}

		// get user id from STAT_USER_ADDRESS based on the machine ip address
		try{
			sql = "UPDATE dbo.stat_user set STATUS=0, ATTEMPT=0 where USERNAME='";
			sql = sql.concat(userId);
			sql = sql.concat("'");
			//ps1 = MYdboBean.getps(sql);
			//ps1.executeUpdate();
			MYdboBean.setSQLQuery(sql);	
			if(MYdboBean.checkStatement()){											
		//		MYdboBean.RunQuery();
				MYdboBean.RunUpdate();
			}
			out.println("sql: " + sql + "<br>");
		}catch(Exception e){
			MYdboBean.takeDown();
			%>
				<script>popMsg('Access database error!!')</script>
			<%
		}

		// get user id from STAT_USER_ADDRESS based on the machine ip address
		try{
			sql = "UPDATE dbo.STAT_USER_ADDRESS SET STATUS=0 where IPADDR='";
			sql = sql.concat(userIP);
			sql = sql.concat("'");
			//ps2 = MYdboBean.getps(sql);
			//ps2.executeUpdate();
			MYdboBean.setSQLQuery(sql);	
			if(MYdboBean.checkStatement()){											
//				MYdboBean.RunQuery();
				MYdboBean.RunUpdate();
			}
			out.println("ps2: " + sql + "<br>");
		}catch(Exception e){
			MYdboBean.takeDown();
			%>
				<script>popMsg('Access database error!!')</script>
			<%
		}	

	}catch(Exception e){
		MYdboBean.takeDown();
		%>
			<script>popMsg('Access database error!!')</script>
		<%
	}		
	// **********************************************************************
	MYdboBean.takeDown();
	
	HttpSession currSession = request.getSession();
	currSession.setAttribute("userId", null);
	currSession.setAttribute("password", null);
	currSession.setAttribute("accLevel", null); 
	currSession.setAttribute("deptId", null);

	response.sendRedirect(STATweb + "TMLogOn.jsp");
%>

</BODY>
</HTML>
