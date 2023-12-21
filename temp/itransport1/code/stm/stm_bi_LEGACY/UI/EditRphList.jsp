<html>

<head>
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<title>Show Route List version</title>

<%@ page language="java" import="java.sql.*,TrafManage.*" %>
<jsp:useBean id="smDboBean" scope="page" class="TrafManage.smDboBean"></jsp:useBean>

</head>

<body leftmargin="20" bgcolor="#CCCCFF">
<%	
	String ReportName= request.getParameter("ReportName");	
	String ReportVer = request.getParameter("RpVer");
	String CfgFile = request.getParameter("CfgFile");
%>

<p><b><font face="Bookman Old Style" size="5" color="#008080">Traffic Management
- Edit Config File </font><br>
<font face="Bookman Old Style" size="3" color="#008080"><%=ReportName%></font></b></p>

  <form name="EditRphListfrm" method="GET" action="SaveRphList.jsp" target="main">
  <table border="1" cellpadding="0" cellspacing="0" width="346">
    <tr>
      <td bgcolor="#800080" width="323" align="center"><font color="#FFFFFF">Route List</font></td>
      <td bgcolor="#800080" width="419" align="center">
        <p><font color="#FFFFFF">Version - Date</font></td>
    </tr>

	<%	
		String filename="";
		String grpfile="";
		String strquery="";
		String strVer="";
		String strtemp="";
		String chkchar="";
		String mycfg="";
		String showfile="";
		String allfile="";
		String listboxName="";
		String filever="";
		String verdate="";
		int countRoute=0;
		int	showflag=0, foundver=0;
		int	i=1, starti=0;
		int j=0;;
		int sn=1;

		strquery = "SELECT DISTINCT p.FILENAME FROM dbo.TM_CONFIG_DATA t, table(t.ROUTE_FILE) p where REPORTNAME='";
		strquery = strquery.concat(ReportName);
		strquery = strquery.concat("' AND VERSION='");
		strquery = strquery.concat(ReportVer);
		strquery = strquery.concat("' order by filename");

		smDboBean.setmyPhaseSQLQuery(strquery);
		smDboBean.makeConnection();
		if(smDboBean.getPhase()){
			while(smDboBean.getNextPhase()){ 
				filename = smDboBean.getColumn("FILENAME");		
				for(i=0; i<filename.length(); i++){
					chkchar = filename.substring(i, i+1);	// looking for -
					if(chkchar.equals("-")){
						grpfile = filename.substring(0, i);
					}
				}

				if(grpfile.equals(CfgFile)){
					if(sn == 1){
						allfile = filename;
						sn = 2;
					}
					else{
						allfile = allfile.concat(",");
						allfile = allfile.concat(filename);
					}
					countRoute++;
				}
			}
			out.println("Total route: " + countRoute + "<br>");
		}
		smDboBean.takeDown();	
		sn = 1;
		if(allfile.length() > 8){
			for(i=0; i<allfile.length(); i++){
				chkchar = allfile.substring(i, i+1);	// looking for comma
				if(chkchar.equals(",")){
					mycfg = allfile.substring(starti, i);
					starti = i+1;
					showflag = 1;
					
				}
				else if((i+1) >= allfile.length()){
					mycfg = allfile.substring(starti, i+1);
					showflag = 1;
				}
				else showflag = 0;
				if(showflag == 1){
					listboxName = sn++ + "";
					foundver = 0;
					%>
					<tr><td bgcolor="#FFFFFF" width="323" align="center"><%=mycfg%></td>
					<td bgcolor="#FFFFFF" width="419" align="center"><select size="1" name="SEL<%=listboxName%>">
					
<%					strquery = "SELECT DISTINCT VERSION, LAST_UPDATE FROM dbo.ROUTE_LINK_MAPPING where FILENAME='";
					strquery = strquery.concat(mycfg);
					strquery = strquery.concat("'");
					smDboBean.setmyPhaseSQLQuery(strquery);
					smDboBean.makeConnection();
					if(smDboBean.getPhase()){
						while(smDboBean.getNextPhase()){
							filever = smDboBean.getColumn("VERSION");foundver=1;
							verdate = smDboBean.getColumn("LAST_UPDATE");
							%>
							<option value="<%=mycfg%>*<%=filever%>"><%=filever%> - <%=verdate%></option>
				
						<%
						}
					}
					if(foundver == 0){
				 %>
					<option value="<%=mycfg%>*0">0</option>
					<%}%>
                    </select></td></tr>
				<%
				}
			}
		}
			
	%>
    
  </table>
	<input type="hidden" value="<%=countRoute%>" name="TotRoute">
	<input type="hidden" value="<%=ReportName%>" name="ReportName">
	<input type="hidden" value="<%=ReportVer%>" name="ReportVer">
<p><input type="submit" value="Save" name="B1"></p>
</form>

<p><b><u><font face="Bookman Old Style" size="3" color="#990000"><a href="ShowCfgVer.jsp?ReportName=<%=ReportName%>&Ver=<%=ReportVer%>">Back
to Route Type List</a></font></u></b></p>

</body>
</html>

