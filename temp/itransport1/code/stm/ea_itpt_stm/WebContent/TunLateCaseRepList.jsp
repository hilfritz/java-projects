<html>

<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>EXPRESSWAY - Late Response Cases For Tunnel (> 10 Mins)</title>
</head>

<%@ page import="java.sql.*,javax.sql.*,javax.naming.*" %>

<body background="../../images/back.jpg" link="#800080" alink="#800080">

<p><b><font color="#6600CC" size="3" face="Arial">EXPRESSWAY - Late
Response Cases For Tunnel (Response Time &gt; 10 Mins)</font></b></p>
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
  <form name="TunLateCaseCfgFrm" method="POST" action="DispatchEML2.jsp?Sel=6" target="main">
  <table border="2" cellpadding="0" cellspacing="0" width="420" height="65">
    <tr>
      <td width="94" height="19"><font face="Bookman Old Style" size="2" color="#000000"><b>&nbsp;Expressway</b></font></td>
      <td width="52" height="19"></td>
      <td width="264" height="19"><font face="Bookman Old Style" size="2" color="#000000"><b>Report
        Month</b></font></td>
    </tr>
    <tr>
      <td width="94" height="23">
        <p align="center"><select size="1" name="SelExpWay">
        <option>Select an expressway</option>
         <%	
			try {
				Class.forName("oracle.jdbc.driver.OracleDriver");
			} catch (ClassNotFoundException e) {
				System.out.println("ERROR: exception loading driver class");
			 } 

			String url = "jdbc:oracle:thin:@10.66.66.12:1521:TT0103";
			Connection myConn = DriverManager.getConnection(url, "dbo", "dbo");
			Statement stmt= myConn.createStatement();
	
			PreparedStatement ps=null;
			String sql = "SELECT * FROM EWAY_CONFIG";
			ps=myConn.prepareStatement(sql);
			
			ResultSet myResultSet = ps.executeQuery();
			while (myResultSet.next()) { %>
					<option><%=myResultSet.getString("EWAY_LAB")%></option>
				<%
			}
			stmt.close();
			myConn.close();
		%>        </select></td>
      <td width="52" height="23"></td>
      <td width="264" height="23"><select size="1" name="SelYear">
        <option>2003</option>
        <option>2004</option>
        <option>2005</option>
        <option>2006</option>
        <option>2007</option>
        &nbsp;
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
        &nbsp;
        </select>month</td>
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

<p><b><u><font face="Bookman Old Style" size="3" color="#990000"><a href="EmasRepList.htm">Back
to EMAS Report List</a></font></u></b></p>

</body>

</html>
