<html>

<head>
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<title>Show Config file version</title>

<%@ include file="webaddress.jsp"%>
<%@ page language="java" import="java.sql.*,itransport.stm.*" %>

<jsp:useBean id="MYdboBean" scope="page" class="itransport.stm.DboBean"></jsp:useBean>

</head>

<%
	String SelRouteFile[];
	String SelRouteVer[];
	String routeFile[];
	String routeVer[];
	String ReportName= request.getParameter("ReportName");	
	String ReportVer = request.getParameter("ReportVer");
	String LatestVer = request.getParameter("LatestVer");
	String strq = request.getQueryString();
%>

<script language="javascript">
function popConfirmToAdd(reportname, reportver, latestver, str){

	var url;

	if(confirm(str) != true)
	{
		url= "<%=STATweb%>ShowCfgRoute.jsp?ReportName=" + reportname + "&ReportVer=" + reportver;
		document.location=url;
	}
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
		int i, j, starti=0, endi=0, ReadName=0;
		int totalfile=0;
		
		String strtemp="";
		String strName="";
		String strChar="";

		//out.println("Name: " + ReportName + "<br>");
		//out.println("Ver: " + ReportVer + "<br>");
		//out.println("query: " + strq + "<br>");

		SelRouteFile = new String[100];
		SelRouteVer = new String[100];
		routeFile = new String[100];
		routeVer = new String[100];
		for(i=0; i<100; i++){
			routeFile[i] = "";
			routeVer[i] = "";
			SelRouteFile[i] = "";
			SelRouteVer[i] = "";
		}

		for(i=0; i<strq.length(); i++){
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

		int selCount=0, routeLen=0;
		strtemp=""; strChar="";
		for(i=0; i<totalfile; i++){
			out.println("Name: " + routeFile[i]);
			routeLen = routeFile[i].length();
			strtemp=""; strChar="";
			for(j=0; j<routeLen; j++){
				strtemp = routeFile[i].substring(j, j+1);
				if(!(strtemp.equals("*"))){
					strChar = strChar.concat(strtemp);	
				}
				else{
					SelRouteFile[selCount] = strChar;
					SelRouteVer[selCount] = routeFile[i].substring(j+1,routeLen);
					out.println(" *** route: " + SelRouteFile[selCount] + " ver: " + SelRouteVer[selCount] + "<br>");
					selCount++;
				}
			}
		}

		String str="";
		str = "Confirm to add: ";
		for(i=0; i<selCount; i++){
			str = str.concat(SelRouteFile[i]);
			str = str.concat("** Ver:");
			str = str.concat(SelRouteVer[i]);
			str = str.concat(" ");
		}
		str = str.concat(" to Config File: ");
		str = str.concat(ReportName);
		
		out.println(str);
		%>
			<script>popConfirmToAdd('<%=ReportName%>', '<%=ReportVer%>', '<%=LatestVer%>', '<%=str%>')</script>
		<%
		out.println("<br>Save");
	}
	%>
 
</body>
</html>
