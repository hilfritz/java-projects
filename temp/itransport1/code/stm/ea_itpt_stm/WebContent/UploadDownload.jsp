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

%>
<html>
<head>
<title>Upload/Download</title>
<link rel="stylesheet" href="css/stat.css" type="text/css">
<%@ include file="webaddress.jsp"%>

</head>

<body>
<div style="text-align: center;"><span style="font-family: Calibri;"></span>

<h3 align="center">Upload/Download</h3>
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
	  List uplaodDownloadList = sessionUtil.getFunctionType(FunctionTypeCode.UPLOAD_DOWNLOAD.getKey());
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
		   File file=new File("/usr/local/oracle/ora9ias/bi/j2ee/home/default-web-app/itransport/upload/planning/SCMS.MDB");
           Date dt=new Date(file.lastModified());
           SimpleDateFormat sdf=new SimpleDateFormat("dd-MMM-yy");
           String sdt=sdf.format(dt);
	%>
	     <tr>
        	<td class="vzebra-sn"><%= i++ %></td>
			<td><a href="<%=STATweb%>UpLoadApplet.html">Manual Upload</a></td>
            <td>Manual Upload</td>
         </tr>
	     <tr>
        	<td class="vzebra-sn"><%= i++ %></td>
			<td><a href="<%=STATweb%>downloadgis.jsp">GIS Files Downloading</a></td>
            <td>GIS Files Downloading</td>
         </tr>
		 <tr>
        	<td class="vzebra-sn"><%= i++ %></td>
			<td><a href="<%=STATweb%>upload/planning/SCMS.MDB">SCMS.MDB(Date:<%=sdt%>)</a></td>
            <td>Download SCMS.MDB</td>
         </tr>
	<% } %>
    </tbody>
</form>
</table>
</center>

</body>
</html>
