<%@page import="java.util.Collections,
                java.io.File,
				java.util.Date,
                java.util.List, 
                java.util.Iterator,
				java.util.ArrayList,
				java.text.SimpleDateFormat,
				itransport.stm.dao.entity.StatFunc,
				itransport.stm.dao.vo.StatUserVO,
				itransport.stm.constants.basecode.FunctionTypeCode,
				itransport.stm.utils.SessionUtil,
				org.apache.commons.lang.StringUtils" %>

<%
   SessionUtil sessionUtil = SessionUtil.getInstance();
   sessionUtil.setHttpResponse(response);
   sessionUtil.setHttpRequest(request);
   if (!sessionUtil.checkValidSession())
	 return;

   if (!sessionUtil.hasFunctionAccess(null, "view gis map", null, false))
   {
	 sessionUtil.accessRightError();
	 return;
   }
%>
<html>
<head>
<title>View GIS Map</title>
<link rel="stylesheet" href="css/stat.css" type="text/css">
<%@ include file="webaddress.jsp"%>

</head>

<body>
<div style="text-align: center;"><span style="font-family: Calibri;"></span>

<h3 align="center">View GIS Map</h3>
<center>
<table id="ver-zebra">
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
	  List viewGISMapList = sessionUtil.getFunctionType(FunctionTypeCode.VIEW_GIS_MAP.getKey());
	  if (!sessionUtil.checkIsSpecialUser()) 
      {
		  if (viewGISMapList != null && viewGISMapList.size() > 0)
		  {

			 for (Iterator itr = viewGISMapList.iterator(); itr.hasNext(); )
			 {
				StatFunc statFunc = (StatFunc) itr.next();

				if (statFunc.getFuncSubType() != null)
					continue;

				if (!"Y".equalsIgnoreCase(statAdminFunc.getIsMenuDisplayable()))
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
			<td><a href="<%=STATweb%>ChkBookMark.jsp">GIS Map</a></td>
            <td>GIS Map</td>
         </tr>
	<% } %>
    </tbody>
</form>
</table>
</center>

</body>
</html>
