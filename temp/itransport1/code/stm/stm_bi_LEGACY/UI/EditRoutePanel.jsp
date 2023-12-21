<html>

<head>
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<title>Edit Route Panel</title>

</head>

<body leftmargin="20" background="../../images/back.jpg" link="#0000FF" vlink="#0000FF" alink="#0000FF">

<%	
	String PhNo= request.getParameter("PH");	
	String VerNo= request.getParameter("Ver");	
	String RouteNo= request.getParameter("RouteNo");	
%>

<p><b><font face="Bookman Old Style" size="5" color="#008080">Traffic Management
- Edit Route Phase <%=PhNo%> - Version <%=VerNo%></font></b></p>
  <table border="1" cellpadding="0" cellspacing="0" width="346">
    <tr>
      <td bgcolor="#800080" width="162" align="center"><font color="#FFFFFF">Route
        Number</font></td>
      <td bgcolor="#800080" width="161" align="center">&nbsp;</td>
    </tr>
    <tr>
      <td bgcolor="#FFFFFF" width="162" align="center">phase<%=PhNo%> - 1</td>
      <td bgcolor="#FFFFFF" width="161" align="center"><a href="EditRoutePanel.jsp?PH=<%=PhNo%>&Ver=<%=VerNo%>&RouteNo=1">Edit</a></td>
    </tr>
    <tr>
      <td bgcolor="#FFFFCC" width="162" align="center">phase<%=PhNo%> - 2</td>
      <td bgcolor="#FFFFCC" width="161" align="center"><a href="EditRoutePanel.jsp?PH=<%=PhNo%>&Ver=<%=VerNo%>&RouteNo=2">Edit</a></td>
    </tr>
    <tr>
      <td bgcolor="#FFFFFF" width="162" align="center">phase<%=PhNo%> - 3</td>
      <td bgcolor="#FFFFFF" width="161" align="center"><a href="EditRoutePanel.jsp?PH=<%=PhNo%>&Ver=<%=VerNo%>&RouteNo=3">Edit</a></td>
    </tr>
    <tr>
      <td bgcolor="#FFFFCC" width="162" align="center">phase<%=PhNo%> - 4 </td>
      <td bgcolor="#FFFFCC" width="161" align="center"><a href="EditRoutePanel.jsp?PH=<%=PhNo%>&Ver=<%=VerNo%>&RouteNo=4">Edit</a></td>
    </tr>
  </table>
<p><b><u><font face="Bookman Old Style" size="3" color="#990000"><a href="EditRph1.html" target="bottom">New</a></font></u></b>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
<b><u><font face="Bookman Old Style" size="3" color="#990000"><a href="EditRph1.html" target="bottom">Save</a></font></u></b>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
<b><u><font face="Bookman Old Style" size="3" color="#990000"><a href="EditRph.jsp?PH=<%=PhNo%>">Back to Route Phase <%=PhNo%></a></font></u></b></p>
<p>&nbsp;</p>

<p><b><font face="Bookman Old Style" size="5" color="#008080">Edit Route Panel -
Route Number phase<%=PhNo%>-<%=RouteNo%></font></b></p>
  <table border="1" cellpadding="0" cellspacing="0" width="600">
    <tr>
      <td bgcolor="#800080" width="482" align="center"><font color="#FFFFFF">Route
        Description</font></td>
      <td bgcolor="#800080" width="54" align="center" colspan="2"><font color="#FFFFFF">Dir</font></td>
      <td bgcolor="#800080" width="109" align="center"><font color="#FFFFFF">Update</font></td>
    </tr>
    <tr>
      <td bgcolor="#FFFFFF" width="482" align="center">Start at Anson Rd, End at
        Keppel Rd</td>
      <td bgcolor="#FFFFFF" width="54" align="center" colspan="2">0</td>
      <td bgcolor="#FFFFFF" width="109" align="center">10/08/2003</td>
    </tr>
    <tr>
      <td bgcolor="#800080" width="526" align="center" colspan="2"><font color="#FFFFFF">Link
        Id List</font></td>
      <td bgcolor="#FFFFCC" width="119" align="center" colspan="2"><font color="#0000FF"><a href="EditRphVer.jsp?PH=<%=PhNo%>&Ver=<%=VerNo%>">Apply</a></font></td>
    </tr>
    <tr>
      <td bgcolor="#FFFFFF" width="526" align="center" colspan="2">12345,23456,34567,45678,56789</td>
      <td bgcolor="#FFFFAA" width="119" align="center" colspan="2"><font color="#0000FF"><a href="EditRphVer.jsp?PH=<%=PhNo%>&Ver=<%=VerNo%>">Cancel</a></font></td>
    </tr>
  </table>
<p>&nbsp;</p>
<p>&nbsp;</p>


</body>
</html>
