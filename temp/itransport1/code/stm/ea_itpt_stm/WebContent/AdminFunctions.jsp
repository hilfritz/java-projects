<%@page import="java.util.Collections,
                java.util.List, 
                java.util.Iterator,
				java.util.ArrayList,
				itransport.stm.dao.entity.StatFunc,
				itransport.stm.dao.entity.StatAdminFunc,
				itransport.stm.dao.vo.StatUserVO,
				itransport.stm.constants.basecode.FunctionTypeCode,
				itransport.stm.utils.SessionUtil,
				org.apache.commons.lang.StringUtils" %>
<html>
<head>
<meta content="text/html; charset=ISO-8859-1" http-equiv="content-type">
<title>Report Listing</title>
<link rel="stylesheet" href="css/stat.css" type="text/css">
<%@ include file="webaddress.jsp"%>
</head>

<body>
<%
   SessionUtil sessionUtil = SessionUtil.getInstance();
   sessionUtil.setHttpResponse(response);
   sessionUtil.setHttpRequest(request);
   if (!sessionUtil.checkValidSession() || !sessionUtil.checkIsAdministrator(true))
	 return;
%>
<div style="text-align: center;"><span style="font-family: Calibri;"></span>
<h3 align="center">STM Administration Functions</h3>
<center>
<table id="ver-zebra" summary="Most Favorite Movies" width="900">
    <colgroup>
    	<col class="vzebra-odd" />
    	<col class="vzebra-even" />
		<col class="vzebra-odd" />
    </colgroup>
    <thead>
    	<tr>
        	<th scope="col" id="vzebra-sn">S/N</th>
			<th scope="col" id="vzebra-field">Links</th>
            <th scope="col" id="vzebra-field">Remarks</th>
        </tr>
    </thead>
    <tbody>
	<%  
	  int i = 1;
	  if (!sessionUtil.checkIsSpecialUser()) 
      {
		  List adminFuncList = sessionUtil.getAdminFunction();
		  if (adminFuncList != null)
		  {
			  for(Iterator itr = adminFuncList.iterator(); itr.hasNext(); )
			  {
				  StatAdminFunc statAdminFunc = (StatAdminFunc) itr.next();

				  if (!"Y".equalsIgnoreCase(statAdminFunc.getIsMenuDisplayable()))
			         continue;
	%>
    	<tr>
        	<td class="vzebra-sn"><%= i %></td>
			<td><a href="<%=STATweb%><%= statAdminFunc.getFuncPath() %>"><%= statAdminFunc.getFuncName() %></a></td>
            <td><%= statAdminFunc.getFuncDetail() %></td>
        </tr>
	<% 
		         i++;
		      }
		  }
	  } else { %>
		<tr>
        	<td class="vzebra-sn"><%= i++ %></td>
			<td><a href="<%=STATweb%>viewgroups">Group Management</a></td>
            <td>Create/Rename/Delete/Assign Functions to groups</td>
        </tr>
		<tr>
        	<td class="vzebra-sn"><%= i++ %></td>
			<td><a href="<%=STATweb%>viewusers">User Management</a></td>
            <td>Create/Lock/Unlock/Delete/Modify user accounts</td>
        </tr>
		<!--<tr>
        	<td class="vzebra-sn"><%= i++ %></td>
			<td><a href="<%=STATweb%>vieworacleusers">Oracle User Management</a></td>
            <td>Create/Lock/Unlock/Delete/Modify oracle user accounts</td>
        </tr>-->
		<tr>
        	<td class="vzebra-sn"><%= i++ %></td>
			<td><a href="<%=STATweb%>viewfunctions">Function Management</a></td>
            <td>Create/Rename/Delete/Modify Functions</td>
        </tr>
		<tr>
        	<td class="vzebra-sn"><%= i++ %></td>
			<td><a href="<%=STATweb%>viewadminfunctions">Admin Function Management</a></td>
            <td>Create/Rename/Delete/Modify Admin Functions</td>
        </tr>
		<tr>
        	<td class="vzebra-sn"><%= i++ %></td>
			<td><a href="<%=STATweb%>viewreporttypes">Report Type Management</a></td>
            <td>Create/Rename/Delete/Modify Report Type</td>
        </tr>
		<tr>
        	<td class="vzebra-sn"><%= i++ %></td>
			<td><a href="<%=STATweb%>sp/index.jsp">Activate Stored Procedures</a></td>
            <td>Activate STM related stored procedures</td>
        </tr>
		<tr>
            <td class="vzebra-sn"><%= i++ %></td>
	        <td><a href="<%=STATweb%>resetpass">Reset Password</a></td>
            <td>Reset user password</td>
        </tr>
	<% } %>
    </tbody>
</table>
</center>


</body></html>
