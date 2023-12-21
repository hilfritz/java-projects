<html>

<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>Traffic Engineering Work Group - Arterial Road Network Performance Analysis Report </title>
<script language="JavaScript" src="DateSelect.js"></script>
</head>

<%@ page import="java.sql.*,javax.sql.*,javax.naming.*" %>
<%@ page language="java" import="java.sql.*,TrafManage.*" %>
<jsp:useBean id="smDboBean" scope="page" class="TrafManage.smDboBean"></jsp:useBean>

<body background="../../images/back.jpg" link="#800080" alink="#800080">

<p><b><font color="#6600CC" size="3" face="Arial">TRAFFIC ENGINEERING WORK GROUP
- Arterial Road Network Performance Analysis</font></b></p>
<ul>
  <li><font face="Bookman Old Style" size="2" color="#000000">Select a Junction Site ID</font></li>
  <li><font face="Bookman Old Style" size="2" color="#000000">Specify capacity&nbsp;</font></li>
 </ul>
 <form name="ArtRoadNetPARepRepCfgFrm" method="POST" action="DispatchTEL2.jsp?Sel=2" target="main">
<table border="1" width="300">
  <tr>
    <td><font face="Bookman Old Style" size="3" color="#6600CC">Select a
      junction ID</font></td>
    <td><font face="Bookman Old Style" size="3" color="#6600CC">Capacity</font></td>
  </tr>
  <tr>
    <td valign="middle">
      <select size="1" name="SelJuncID">
          <option value="101">Choose</option>
          <%	
			smDboBean.setmyPhaseSQLQuery("SELECT DISTINCT SITE_ID FROM GIS_GLIDE_SITE");
			smDboBean.makeConnection();
			if(smDboBean.getPhase()){
				while(smDboBean.getNextPhase()){ %>
					<option><%=smDboBean.getColumn("SITE_ID")%></option>
				<%}
			}
			smDboBean.takeDown();		
		%>

        </select>
 
    </td>
    <td valign="middle"><input type="text" name="SelCapacity" size="10"></td>
  </tr>
  <tr>
    <td valign="middle" colspan="2" align="center">
      <input type="submit" value="Submit" name="B1">
 
    </td>
  </tr>
</table>
</form>
<p>&nbsp;&nbsp; <font face="Bookman Old Style" size="2" color="#000000"> </font>&nbsp;</p>
<p>&nbsp;</p>
<div align="center">
</div>
<p>&nbsp;&nbsp; </p>
<p>&nbsp;</p>

<p><b><u><font face="Bookman Old Style" size="3" color="#990000"><a href="TEWGRepList.htm">Back
to Traffic Engineering Work Group Report List</a></font></u></b></p>

</form>

</body>

</html>


