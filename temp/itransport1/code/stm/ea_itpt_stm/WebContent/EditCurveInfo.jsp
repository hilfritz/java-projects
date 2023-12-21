<%@ page language="java" import="java.util.Calendar, 
                                 itransport.stm.constants.basecode.FunctionTypeCode,
                                 itransport.stm.DboBean,
                                 itransport.stm.utils.SessionUtil"%>
<%
   SessionUtil sessionUtil = SessionUtil.getInstance();
   sessionUtil.setHttpResponse(response);
   sessionUtil.setHttpRequest(request);
   if (!sessionUtil.checkValidSession())
     return;

   String rptType = (request.getParameter("rptType") != null) ? request.getParameter("rptType") : "";
   String paramStr = "?rptType="+rptType;
%>
<html>
<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>Edit curve point</title>

<%@ include file="webaddress.jsp"%>

<script language="javascript">
function cancelEdit(){
	window.close();
}
function popAlert(AlertMsg){
	alert(AlertMsg);
	top.document.location="<%=STATweb%>Template.html";
}

function popMsg(msg){
	alert(msg);
	top.document.location="<%=STATweb%>Template.jsp";
}
</script>
</head>

<jsp:useBean id="MYdboBean" scope="page" class="itransport.stm.DboBean"></jsp:useBean>

<body bgcolor="#CCCCFF">

<%
	/*String deptId = (String) session.getAttribute("deptId"); 
	String accLevel = (String) session.getAttribute("accLevel"); 
	if(deptId == null){
		response.sendRedirect(STATweb + "CheckNull.jsp");
	}
	else if(!deptId.equals("TEWG")&&(!deptId.equals("ITSC"))&&(!deptId.equals("STAT"))){
		response.sendRedirect(STATweb + "NotAuthorise.html");
	}
	
	else{*/

	String selVer = request.getParameter("SelVer");
	String selType= request.getParameter("Type");
	String latestVer = request.getParameter("LatestVer");
	
%>

<p><b><font face="Bookman Old Style" size="3" color="#008080">Type: <%=selType%> - Curve point version: <%=selVer%> </font><br>

<%
	String showstr="";
	String sql="";
	String filever="";
	String S_No="";
	String FLAG="";
	String ptX="";
	String ptY="";
	String ptStr="";
	String ptvc="";
	String vc1="";
	String vc2="";
	String vc3="";
	String vc4="";
	String ax1="";	String ay1="";
	String ax2="";	String ay2="";
	String ax3="";	String ay3="";
	String ax4="";	String ay4="";
	String ax5="";	String ay5="";
	
	int	start=0;

	if(!(selVer.equals("0"))){
		sql = "SELECT * FROM dbo.TEWG_CURVE where SYSTEM='";
		sql = sql.concat(selType);
		sql = sql.concat("' AND VERSION=");
		sql = sql.concat(selVer);
		sql = sql.concat(" order by Y DESC");
	
		MYdboBean.setSQLQuery(sql);	
		try{
			MYdboBean.makeConnection();												
			if(MYdboBean.checkStatement()){											
				if(MYdboBean.RunQuery()){											
					while(MYdboBean.getNextRec()){	
						if(MYdboBean.getStrColumn("SYSTEM").equals(selType)){
							S_No = MYdboBean.getStrColumn("S_No");
							FLAG = MYdboBean.getStrColumn("FLAG");
							ptX	 = MYdboBean.getStrColumn("X");
							ptY	 = MYdboBean.getStrColumn("Y");
							ptvc = MYdboBean.getStrColumn("VC_VALUE");
					
							// extract area points cordinates
							if(FLAG.equals("0")){
								if(start != 0){
									ptStr=ptStr.concat(",");
								}
								else{
									start = 1;
								}
								ptStr=ptStr.concat("(");
								ptStr=ptStr.concat(ptX);
								ptStr=ptStr.concat(",");
								ptStr=ptStr.concat(ptY);
								ptStr=ptStr.concat(")");
							}
							else{
								//ptStr=ptStr.concat(FLAG);
								if(FLAG.equals("A")){
									ax1 = ptX;	ay1 = ptY;
									vc1 = ptvc;
									//out.println("vc1: " + vc1 + "<br>");
								}
								if(FLAG.equals("B")){
									ax2 = ptX;	ay2 = ptY;
									vc2 = ptvc;
									//out.println("vc2: " + vc2 + "<br>");
								}
								if(FLAG.equals("C")){
									ax3 = ptX;	ay3 = ptY;
									vc3 = ptvc;
									//out.println("vc3: " + vc3 + "<br>");
								}
								if(FLAG.equals("D")){
									ax4 = ptX;	ay4 = ptY;
									vc4 = ptvc;
									//out.println("vc4: " + vc4 + "<br>");
								}
								if(FLAG.equals("E")){
									ax5 = ptX;	ay5 = ptY;
								}
							}
						}// if(MYdboBean.getStrColumn("SYSTEM").equals(selType)){
					}// while(MYdboBean.getNextRec()){
				}// if(MYdboBean.RunQuery()){
			}// if(MYdboBean.checkStatement()){
		}catch(Exception e){
			MYdboBean.takeDown();
			%>
				<script>popMsg('Access database error!!')</script>
			<%
		}
		MYdboBean.takeDown();
	}// if(!(selVer.equals("0"))){

%>

<br>
<font face="Bookman Old Style" size="3" color="#800080">LOS
      Speed-Traffic Flow Curve Point Configuration For Expressways Curve<br>
<br>
</font>
<form name="EditRphListfrm" method="POST" action="SaveCurveInfo.jsp">
<font face="Bookman Old Style" size="2" color="#000000">Curve Points -
(x1,y1),(x2,y2),....<br>

</font></b><input type="text" name="CurvePoint" size="150" value="<%=ptStr%>"><br>
<b><font face="Bookman Old Style" size="2" color="#000000">Configure Area
Marking Points</font></b>
<table border="1" width="300">
  <tr>
    <td align="center" bgcolor="#000000"><font face="Bookman Old Style" size="2" color="#FFFFFF"><b>Area
      Point X</b></font></td>
    <td align="center" bgcolor="#000000"><font face="Bookman Old Style" size="2" color="#FFFFFF"><b>Area
      Point Y</b></font></td>
    <td align="center" bgcolor="#000000"><font face="Bookman Old Style" size="2" color="#FFFFFF"><b>V/C
      Value</b></font></td>
  </tr>
  <tr>
    <td align="center" bgcolor="#FFFF00"><b><font face="Bookman Old Style" size="2" color="#000000">X1:
      </font></b><input type="text" name="AX1" size="4" value="<%=ax1%>"></td>
    <td align="center" bgcolor="#FFFF00"><b><font face="Bookman Old Style" size="2" color="#000000">Y1:
      </font></b><input type="text" name="AY1" size="4" value="<%=ay1%>"></td>
    <td align="center" bgcolor="#FFFF00"><input type="text" name="AV1" size="6" value="<%=vc1%>"></td>
  </tr>
  <tr>
    <td align="center" bgcolor="#FFCCCC"><b><font face="Bookman Old Style" size="2" color="#000000">X2:
      </font></b><input type="text" name="AX2" size="4" value="<%=ax2%>"></td>
    <td align="center" bgcolor="#FFCCCC"><b><font face="Bookman Old Style" size="2" color="#000000">Y2:
      </font></b><input type="text" name="AY2" size="4" value="<%=ay2%>"></td>
    <td align="center" bgcolor="#FFCCCC"><input type="text" name="AV2" size="6" value="<%=vc2%>"></td>
  </tr>
  <tr>
    <td align="center" bgcolor="#FFFF00"><b><font face="Bookman Old Style" size="2" color="#000000">X3:
      </font></b><input type="text" name="AX3" size="4" value="<%=ax3%>"></td>
    <td align="center" bgcolor="#FFFF00"><b><font face="Bookman Old Style" size="2" color="#000000">Y3:
      </font></b><input type="text" name="AY3" size="4" value="<%=ay3%>"></td>
    <td align="center" bgcolor="#FFFF00"><input type="text" name="AV3" size="6" value="<%=vc3%>"></td>
  </tr>
  <tr>
    <td align="center" bgcolor="#FFCCCC"><b><font face="Bookman Old Style" size="2" color="#000000">X4:
      </font></b><input type="text" name="AX4" size="4" value="<%=ax4%>"></td>
    <td align="center" bgcolor="#FFCCCC"><b><font face="Bookman Old Style" size="2" color="#000000">Y4:
      </font></b><input type="text" name="AY4" size="4" value="<%=ay4%>"></td>
    <td align="center" bgcolor="#FFCCCC"><input type="text" name="AV4" size="6" value="<%=vc4%>"></td>
  </tr>
  <tr>
    <td align="center" bgcolor="#FFFF00"><b><font face="Bookman Old Style" size="2" color="#000000">X5:
      </font></b><input type="text" name="AX5" size="4" value="<%=ax5%>"></td>
    <td align="center" bgcolor="#FFFF00"><b><font face="Bookman Old Style" size="2" color="#000000">Y5:
      </font></b><input type="text" name="AY5" size="4" value="<%=ay5%>"></td>
    <td align="center" bgcolor="#FFFF00"></td>
  </tr>
</table>
<input type="hidden" name="Type" value="<%=selType%>">
<input type="hidden" name="SelVer" value="<%=selVer%>">
<input type="hidden" name="LatestVer" value="<%=latestVer%>">
<p><input type="submit" value="Submit" name="B1"></p>

</form>

</body>
</html>


