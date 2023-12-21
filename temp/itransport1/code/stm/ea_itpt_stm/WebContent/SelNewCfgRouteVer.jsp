<%@ page language="java" import="java.util.Date, 
                                 java.util.List,
                                 java.util.ArrayList,
								 java.sql.*,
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

<%
	String ReportName= request.getParameter("ReportName");
	String ReportVer = request.getParameter("ReportVer");
	String LatestVer = request.getParameter("LatestVer");
	String ReportS_No= request.getParameter("ReportS_No");
	
%>
<html>
<head>
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<title>Choose The Selected Route Files Version</title>

<%@ include file="webaddress.jsp"%>

<script language="javascript">
function popAlert(AlertMsg){
	alert(AlertMsg);
	//top.document.location="Template.html";
}

function SaveCfgFile(reportname, reportver, latestver){
	if(confirm('Save the route files into Report: ' + reportname + ' version: ' + latestver + '(latest version)') == true)
	{
		//document.SaveCfgRouteFilefrm.action="SaveCfgFile.jsp?ReportName=" + reportname + "&ReportVer=" + reportver + "&LatestVer=" + latestver;
		document.SaveCfgRouteFilefrm.action="<%=STATweb%>SaveCfgFile.jsp";
		document.SaveCfgRouteFilefrm.submit();
	}
}

</script>
</head>


<jsp:useBean id="MYdboBean" scope="page" class="itransport.stm.DboBean"></jsp:useBean>
<jsp:useBean id="MYdboBean1" scope="page" class="itransport.stm.DboBean"></jsp:useBean>
<jsp:useBean id="MYdboBean2" scope="page" class="itransport.stm.DboBean"></jsp:useBean>

<!--<body leftmargin="20" bgcolor="#FFFFCC">-->
<body leftmargin="20" bgcolor="#ecf0fe">
<%
	/*String deptId = (String) session.getAttribute("deptId"); 
	String accLevel = (String) session.getAttribute("accLevel"); 
	if(deptId == null){
		response.sendRedirect(STATweb + "CheckNull.jsp");
	}
	else if(!deptId.equals("TM")&&(!deptId.equals("STAT"))){
		response.sendRedirect(STATweb + "NotAuthorise.html");
	}
	else if(Integer.parseInt(accLevel) > 2){*/	
			
	/*}
	else{	*/
		int i, row=1, totalfile=0;
		String routeFile[];
		String routeVer[];
		String bgcolor="";
		String sql="", sql1="", sql2="", filename="", filever="";
		String strVer="", strDes="";
		String strtemp="", strChar="";
		int starti=0, endi=0;
		String strName="";

		int ReadName=0;

		String myver="";
		String latestver="";
		
		String strq = request.getQueryString();
		//out.println(strq+"<br>");

		routeFile = new String[100];
		routeVer = new String[100];
	
		for(i=0; i<100; i++){
			routeFile[i] = "";
			routeVer[i] = "";
		}
		
		for(i=0; strq != null && i<strq.length(); i++){
			strtemp = strq.substring(i, i+1);
			if((ReadName == 1)&& !(strtemp.equals("&"))){
				strChar = strChar.concat(strtemp);	
			}

			if(strtemp.equals("&")){
				starti = i+1;
				if(ReadName == 1){
					if(strName.equals("SelRouteFile")){
						routeFile[totalfile++] = strChar;
					}
					ReadName = 0;
					strChar = "";
				}
			}
			else if(strtemp.equals("=")){
				endi = i;	
				strName = strq.substring(starti, endi);
				//out.println("Var: " + strName + "<br>");
				ReadName=1;
			}
		}
%>

<p><b><font face="Times New Roman" size="5" color="#000000">Traffic Management
- </font><font face="Times New Roman" size="5" color="#0000FF"> Edit Config File: <%=ReportName%> - Version: <%=ReportVer%> </font></b></p>
 <form name="SaveCfgRouteFilefrm" method="GET" action="<%=STATweb%>SaveCfgFile.jsp?ReportName=<%=ReportName%>&ReportVer=<%=ReportVer%>" target="main">

<font face="Times New Roman" size="2" color="#FF0000">Add New Route Files</font>

  <table border="1" cellpadding="0" cellspacing="0" width="100%" bordercolor="#d0d0f0">
    <tr>
      <td bgcolor="#d0dafd" width="20%" align="center" height="20"><font face="Times New Roman" size="5"><b><font face="Times New Roman" size="3" color="#6600CC">Route File</font></b></font></td>
      <td bgcolor="#d0dafd" width="80%" align="center" height="20">
        <p><b><font face="Times New Roman" size="3" color="#6600CC">Version - Description</font></b></td>
    <font face="Times New Roman" size="5">
      
    </tr>
	<%	
		for(i=0; i<totalfile; i++){
			if(row == 1){
				bgcolor="#FFFFFF";
				row = 2;
			}
			else{
				bgcolor = "#FFE8E8";
				row = 1;
			}

		%>
			<tr><td bgcolor=<%=bgcolor%> width="20%" align="center" height="30"><%=routeFile[i]%></font></td>
		    <td bgcolor=<%=bgcolor%> width="80%" height="30">
			&nbsp;<select size="1" name="SelRouteFiles">
			<%
				//sql = "SELECT distinct FILENAME, VERSION, ROUTE_DESC FROM dbo.ROUTE_LINK_MAPPING where FILENAME='";
				sql2 = "SELECT * FROM dbo.ROUTE_LINK_MAPPING where FILENAME='";
				sql2 = sql2.concat(routeFile[i]);
				sql2 = sql2.concat("' order by FILENAME");

				MYdboBean2.setSQLQuery(sql2);	
				try{
					MYdboBean2.makeConnection();												
					if(MYdboBean2.checkStatement()){											
						if(MYdboBean2.RunQuery()){											
							while(MYdboBean2.getNextRec()){									
								strVer= MYdboBean2.getStrColumn("VERSION");
								strDes= MYdboBean2.getStrColumn("ROUTE_DESC");
								
									%>
									<option value="<%=routeFile[i]%>*<%=strVer%>"><%=strVer%> - <%=strDes%></option>
									<%
								
							}
							%>
                 </select></td>
			
		    
			</tr>
		<%
						}// if(MYdboBean2.RunQuery()){
					}// if(MYdboBean2.checkStatement()){
				}catch(Exception e){
					MYdboBean2.takeDown();
					%>
						<script>popAlert('Access database error!!')</script>
					<%
				}
				MYdboBean2.takeDown();
			}// for(i=0; i<totalCfgRouteFile; i++){
	
	%>
    
  </table>

<p>
 <input type="button" value="Save" name="B5" onclick="javascript:SaveCfgFile('<%=ReportName%>', '<%=ReportVer%>', '<%=LatestVer%>');">
 <input type="hidden" value="<%=ReportName%>" name="ReportName">
 <input type="hidden" value="<%=ReportVer%>" name="ReportVer">
 <input type="hidden" value="<%=LatestVer%>" name="LatestVer">
 <input type="hidden" value="<%=ReportS_No%>" name="ReportS_No">
</p>

</form>
<p><b><u><a href="<%=STATweb%>SelNewCfgRouteFile.jsp?ReportName=<%=ReportName%>&ReportS_No=<%=ReportS_No%>&ReportVer=<%=ReportVer%>&LatestVer=<%=LatestVer%>"><font face="Times New Roman" size="3" color="#800080">Back to report: <%=ReportName%> Add New Route Files</font></a></u></b></p>


</body>
</html>

