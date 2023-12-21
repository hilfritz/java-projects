<%@ page language="java" import="java.util.Calendar, 
                                 java.util.List,
                                 java.util.ArrayList,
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
	String routeGroup= (request.getParameter("SelRouteGroup") != null) ? request.getParameter("SelRouteGroup") : "";
%>

<html>
<head>
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<title>Route Files Listing </title>
<%@ include file="webaddress.jsp"%>
</head>

<jsp:useBean id="MYdboBean" scope="page" class="itransport.stm.DboBean"></jsp:useBean>

<%
	String routeGroup= request.getParameter("SelRouteGroup");
%>

<script language="javascript">
function popAlert(AlertMsg){
	alert(AlertMsg);
	top.document.location="<%=STATweb%>Template.jsp";
}

function popMsg(msg){
	alert(msg);
	top.document.location="<%=STATweb%>Template.jsp";
}

function editRoute(routefile, routever){
	var url= "<%=STATweb%>TempRouteFile.jsp?RouteFile=" + routefile + "&RouteVer=" + routever;
	//alert(routefile + '-' + routever);
	document.location=url;
}

function deleteRoute(routegroup, routefile, routever){
	//alert(routegroup);
	if(confirm('Confirm to delete routefile: ' + routefile + '- version: ' + routever) == true)
	{
		document.location="<%=STATweb%>DelRouteFile.jsp?RouteFile=" + routefile + "&RouteVer=" + routever + "&RouteGroup=" + routegroup;
	}
	else{
		var url= "<%=STATweb%>ShowRouteFile.jsp?SelRouteGroup=" + routegroup;
		//document.location=url;
	}
}
</script>

<body bgcolor="#FFFFCC">

<p><b><font face="Times New Roman" size="5"><font color="#FF3300">Traffic Management - </font><font color="#FF0099"> Edit Route File : Group <%=routeGroup%></font></b></p>

 <form name="EditRouteFrm">                  
  <table border="1" cellpadding="0" cellspacing="0" width="100%" bordercolor="#990000">
    <tr>
      <td bgcolor="#FFCCCC" width="20%" align="center" height="20"><font face="Times New Roman" size="5"><b><font face="Times New Roman" size="3" color="#FF0000">Route File</font></b></font></td>
    </font>
      <td bgcolor="#FFCCCC" width="60%" align="center" height="20">
        <p><b><font face="Times New Roman" size="3" color="#FF0000">Version - </font></b><font face="Times New Roman" size="5"><b><font face="Times New Roman" size="3" color="#FF0000">Description</font></b></font></td>
    <font face="Times New Roman" size="5">
      <td bgcolor="#FFCCCC" width="10%" align="center" height="20">&nbsp;</td>
      <td bgcolor="#FFCCCC" width="10%" align="center" height="20">&nbsp;</td>
    </tr>
	<%	
		String rg="";
		String filename="";
		String strhref="";
		String strVer="";
		String strDes="";
		int i, totalRouteFile=0, row=1;
		String sql = "";
		String routefile[];
		String routever[];
		String bgcolor="";

		routefile = new String[100];
	
		for(i=0; i<100; i++){
			routefile[i] = "";
		}

		sql = "SELECT distinct FILENAME FROM ROUTE_LINK_MAPPING where ROUTE_GROUP='" ;
		sql = sql.concat(routeGroup);
		sql = sql.concat("' order by FILENAME ASC");
				
		i = 0;
		MYdboBean.setSQLQuery(sql);	
		try{
			MYdboBean.makeConnection();												
			if(MYdboBean.checkStatement()){											
				if(MYdboBean.RunQuery()){											
					while(MYdboBean.getNextRec()){									
						filename= MYdboBean.getStrColumn("FILENAME");
						routefile[i++] = filename;
					}
					totalRouteFile = i;
				}
			}
		}catch(Exception e){
			MYdboBean.takeDown();
			%>
				<script>popMsg('Access database error !!')</script>
			<%
		}
		MYdboBean.takeDown();
		
		for(i=0; i<totalRouteFile; i++){
			if(row == 1){
				bgcolor="#FFFFFF";
				row = 2;
			}
			else{
				bgcolor = "#FFE8E8";
				row = 1;
			}
				
		%>
			<tr><td bgcolor=<%=bgcolor%> width="20%" align="center" height="30"><%=routefile[i]%></font></td>
		    <td bgcolor=<%=bgcolor%> width="60%" height="30">
			&nbsp;<select size="1" name="RouteVer<%=i%>">
			<%
				sql = "SELECT VERSION,ROUTE_DESC FROM ROUTE_LINK_MAPPING where FILENAME='";
				sql = sql.concat(routefile[i]);
				sql = sql.concat("' order by VERSION");

				MYdboBean.setSQLQuery(sql);	
				try{
					MYdboBean.makeConnection();												
					if(MYdboBean.checkStatement()){											
						if(MYdboBean.RunQuery()){											
							while(MYdboBean.getNextRec()){									
								strVer= MYdboBean.getStrColumn("VERSION");
								strDes= MYdboBean.getStrColumn("ROUTE_DESC");
								%>
							<option value="<%=strVer%>"><%=strVer%> - <%=strDes%></option>
							<%
							}
							%>
                              </select></td>
						    <td bgcolor=<%=bgcolor%> width="10%" align="center" height="30">
							<p><input type="button" value="Edit" name="B3" onclick="javascript:editRoute('<%=routefile[i]%>', EditRouteFrm.RouteVer<%=i%>.value);"></p>
                             
                              </td>
						    <td bgcolor=<%=bgcolor%> width="10%" align="center" height="30">
                                <input type="button" value="Delete" name="B4" onclick="javascript:deleteRoute('<%=routeGroup%>', '<%=routefile[i]%>', EditRouteFrm.RouteVer<%=i%>.value);">
                             
                              </td></tr>
							<%
							
						}// if
					}// if
				}catch(Exception e){
					MYdboBean.takeDown();
					%>
					<script>popMsg('Access database error !!')</script>
					<%
				}
				MYdboBean.takeDown();	
		}
	%>
    
  </table>
</form>
<p><b><u><a href="<%=STATweb%>ConfigRoute.jsp"><font face="Times New Roman" size="3" color="#800080">Back
to Route Type List</font></a></u></b></p>


</body>
</html>
