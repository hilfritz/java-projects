<html>

<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>EXPRESSWAY - IR</title>
</head>

<%@ page import="java.sql.*,javax.sql.*,javax.naming.*" %>
<%@ page language="java" import="java.sql.*,TrafManage.*" %>
<jsp:useBean id="smDboBean" scope="page" class="TrafManage.smDboBean"></jsp:useBean>

<body background="../../images/back.jpg" link="#800080" alink="#800080">
<%
	String sqlquery = "SELECT * FROM EWAY_CONFIG";
%>

<p><b><font color="#6600CC" size="3" face="Arial">EXPRESSWAY - IR
Other Information (Road Works / Obstacle / Miscellaneous)</font></b></p>
<ul>
  <li><font face="Bookman Old Style" size="2" color="#000000">Select one
    expressway name.</font></li>
  <li><font face="Bookman Old Style" size="2" color="#000000">Select the month
    of the report to be generated</font></li>
  <li><font face="Bookman Old Style" size="2" color="#000000">Click Submit
    button to confirm.</font></li>
</ul>
<p>&nbsp;&nbsp; <font face="Bookman Old Style" size="2" color="#000000"> </font>&nbsp;
<font face="Bookman Old Style" size="2" color="#000000"> </font></p>
<div align="center">
  <center>
  <form name="IRRepCfgFrm" method="POST" action="DispatchEML2.jsp?Sel=1" target="main">
  <table border="2" cellpadding="0" cellspacing="0" width="600" height="65">
    <tr>
      <td width="94" height="19"><font face="Arial" size="2" color="#000000"><b>&nbsp;Expressway</b></font></td>
      <td width="294" height="19"><font face="Arial" size="2" color="#000000"><b>Report
        Month</b></font></td>
      <td width="102" height="19"><font face="Arial" size="2" color="#000000"><b>Format</b></font></td>
      <td width="244" height="19"></td>
    </tr>
    <tr>
      <td width="94" height="23">
        <p align="center"><select size="1" name="SelExpWay">
        <option>Select an expressway</option>
        <%	
			smDboBean.setmyPhaseSQLQuery("SELECT * FROM dbo.EWAY_CONFIG");
			smDboBean.makeConnection();
			if(smDboBean.getPhase()){
				while(smDboBean.getNextPhase()){ %>
					<option><%=smDboBean.getColumn("EWAY_LAB")%></option>
				<%}
			}
			smDboBean.takeDown();		
		%>

		</select></td>
      <td width="294" height="23"><select size="1" name="SelYear">
        <option>2003</option>
        <option>2004</option>
        <option>2005</option>
        <option>2006</option>
        <option>2007</option>
        </select>year <select size="1" name="SelMonth">
        <option>01</option>
        <option>02</option>
        <option>03</option>
        <option>04</option>
        <option>05</option>
        <option>06</option>
        <option>07</option>
        <option>08</option>
        <option>09</option>
        <option>10</option>
        <option>11</option>
        <option>12</option>
        </select>month</td>
      <td width="102" height="23"><input type="radio" value="PDF" name="DisplayType" checked>PDF<input type="radio" value="HTML" name="DisplayType">HTML</td>
      <td width="244" height="23"></td>
    </tr>
    <tr>
      <td width="390" colspan="3" height="17">
        <p align="center"><font face="Arial Black"><input type="submit" value="Submit" tabindex="3" style="font-family: Arial">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
        <input type="submit" value="Cancel" tabindex="3" style="font-family: Arial"></font></td>
    </tr>
  </table>
  </form>
  </center>
</div>
<p>&nbsp;&nbsp; </p>
<p>&nbsp;</p>

<p><b><u><font face="Arial" size="3" color="#990000"><a href="EmasRepList.htm">Back
to EMAS Report List</a></font></u></b></p>

</body>

</html>
                
