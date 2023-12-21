<html>

<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>EXPRESSWAY - Tunnel Operations Report</title>
</head>
<%@ page import="java.sql.*,javax.sql.*,javax.naming.*" %>

<body background="../../images/back.jpg" link="#800080" alink="#800080">

<p><b><font color="#6600CC" size="3" face="Arial">EXPRESSWAY -
Tunnel Operations Report</font></b></p>
<ul>
  <li><font face="Bookman Old Style" size="2" color="#000000">Select one
    expressway name.</font></li>
  <li><font face="Bookman Old Style" size="2" color="#000000">Select the month
    of the report to be generated.</font></li>
  <li><font face="Bookman Old Style" size="2" color="#000000">Click Submit
    button to confirm.</font></li>
</ul>
<p>&nbsp;&nbsp; <font face="Bookman Old Style" size="2" color="#000000"> </font>&nbsp;
<font face="Bookman Old Style" size="2" color="#000000"> </font></p>
<div align="center">
  <center>
  <form name="TunOpRepCfgFrm" method="POST" action="DispatchEML2.jsp?Sel=4" target="main">
  <table border="2" cellpadding="0" cellspacing="0" width="1278" height="65">
    <tr>
      
      <td width="25%" height="19"><b><font face="Bookman Old Style" size="2" color="#3333FF">Report
        Month</font></b></td>
      <td width="75%" height="19"><b><font face="Bookman Old Style" size="2" color="#3333FF">Report
        Type</font></b></td>
    </tr>
    <tr>
      
      <td width="25%" height="23"><select size="1" name="SelYear">
        <option>2003</option>
        <option>2004</option>
        <option>2005</option>
        <option>2006</option>
        <option>2007</option>
        </select>year
		<select size="1" name="SelMonth">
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
      <td width="75%" height="23"><select size="1" name="SelRepType">
        <option value="1">Traffic Volume</option>
        <option value="2">Breakdown Details</option>
        <option value="3">No & Rates of Breakdowns and Accidents</option>
        <option value="4">Usage of Emergency Telephone (SOS)</option>
        <option value="5">Overall Incident Management Performance</option>
        <option value="6">Incident Management Performance (Breakdown Cases)</option>
          <option value="7">Incident Management Performance (Accident and Class 5 Cases)</option>
          <option value="8">Traffic Congestion/Other Major Activities</option>
          <option value="9">Major Maintenance Activities</option>
          <option value="10">Events</option>

        </select></td>
    </tr>
    <tr>
      <td width="1153" colspan="3" height="17">
        <p align="center"><font face="Arial Black"><input type="submit" value="Submit" tabindex="3" style="font-family: Arial">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
        <input type="submit" value="Cancel" tabindex="3" style="font-family: Arial"></font></td>
    </tr>
  </table>
  </form>
  </center>
</div>
<p>&nbsp;&nbsp; </p>
<p>&nbsp;</p>

<p><b><u><font face="Bookman Old Style" size="3" color="#990000"><a href="EmasRepList.htm">Back
to EMAS Report List</a></font></u></b></p>

</body>

</html>
