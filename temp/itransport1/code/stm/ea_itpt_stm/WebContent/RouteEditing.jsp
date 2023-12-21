<%@page import="java.util.Collections,
                java.io.File,
				java.util.Date,
                java.util.List, 
                java.util.Iterator,
				java.util.ArrayList,
				java.text.SimpleDateFormat,
				itransport.stm.dao.entity.StatFunc,
				itransport.stm.constants.basecode.FunctionTypeCode,
                itransport.stm.constants.basecode.AccessLevelCode,
				itransport.stm.utils.SessionUtil,
				org.apache.commons.lang.StringUtils" %>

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
<html>
<head>
<title>Route/Editing</title>
<link rel="stylesheet" href="css/stat.css" type="text/css">
<%@ include file="webaddress.jsp"%>

</head>

<body>
<div style="text-align: center;"><span style="font-family: Calibri;"></span>

<h3 align="center">Route/Editing</h3>
<center>
<table id="ver-zebra" width="900">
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
	  List uplaodDownloadList = sessionUtil.getFunctionType(FunctionTypeCode.ROUTE_EDITING.getKey());
	  if (!sessionUtil.checkIsSpecialUser()) 
      {
		  if (uplaodDownloadList != null && uplaodDownloadList.size() > 0)
		  {

			 for (Iterator itr = uplaodDownloadList.iterator(); itr.hasNext(); )
			 {
				StatFunc statFunc = (StatFunc) itr.next();

				if (statFunc.getFuncSubType() != null)
					continue;

				if (!"Y".equalsIgnoreCase(statFunc.getIsMenuDisplayable()))
			         continue;
    %>
    	<tr>
        	<td class="vzebra-sn"><%= i++ %></td>
			<td><a href="<%=STATweb%><%= statFunc.getFuncPath() %>"><%= statFunc.getFuncName() %></a></td>
            <td><%= statFunc.getFuncDetail() %></td>
        </tr>
	<% 
			  }
		   }
	   }
	   else 
	   {
	%>
	     <tr>
        	<td class="vzebra-sn"><%= i++ %></td>
			<td><a href="<%=STATweb%>ConfigRoute.jsp">Edit / New Route</a></td>
            <td>Edit / New Route</td>
         </tr>
		 <tr>
        	<td class="vzebra-sn"><%= i++ %></td>
			<td><a href="<%=STATweb%>RepRouteMapList.jsp">Report Route Mapping</a></td>
            <td>Report Route Mapping</td>
         </tr>
	<% } %>
    </tbody>
</form>
</table>
</center>

</body>
</html>
