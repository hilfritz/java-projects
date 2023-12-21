<html>

<head>
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<title>Create New Route</title>
<%@ include file="webaddress.jsp"%>
<script>
	function sendlinks(){
		document.RouteLinkFrm.action = "<%=STMGISweb%>highlightLinks.jsp";
		document.RouteLinkFrm.target = "STMFrame";
		document.RouteLinkFrm.submit();
	}
</script>

</head>

<script language="javascript">
function popAlert(AlertMsg){
	alert(AlertMsg);

}
</script>

<body leftmargin="20" bgcolor="#CCCCFF">
<%
	String selLink="";
	String myLink="";
	String chkcomm="";
	String chkspace="";
	String filename="";
	String describ="";
	String direction="";
	String routegroup="";
	String tempstr="";
	String tempstr1="";
	String mylen="";
	String mylen1="";
	String b1="";

	int linklength=1;
	int i, j=0, starti=0;
	int ilinkcount=0;
	int vflag=0;
	int isvalue=0;
	int linkerrFlag=0;
	int	errFlag=0;
	int temp=0;

	filename	= request.getParameter("SelFilename");
	direction	= request.getParameter("SelDir");
	describ		= request.getParameter("SelDesc");
	selLink		= request.getParameter("RouteLinkID");
	
	out.println("filename: " + filename + "<br>");
	out.println("direction: " + direction + "<br>");
	out.println("describ: " + describ + "<br>");
	out.println("Link: " + selLink + "<br>");

	if((selLink == null)||(selLink.length() < 8)){
		linkerrFlag = 1;
%>
		<script>popAlert('Link ID Error!!')</script>
<%		
	}
	
	String collectLink="";
	int	firstlink=0;
	
		if(selLink.length() > 8){
			for(i=0; i<selLink.length(); i++){
				chkcomm = selLink.substring(i, i+1);	// looking for comma
				if(chkcomm.equals(",")){
					tempstr = selLink.substring(starti, i);
					try {
						isvalue = Integer.parseInt(tempstr);
					} catch (NumberFormatException e) {
						vflag = 1;
					}
					if(vflag == 1){
						if (tempstr.length() == 11)
							tempstr1 = tempstr.substring(2, tempstr.length());
						else
							tempstr1 = tempstr.substring(1, tempstr.length());
						try {
							isvalue = Integer.parseInt(tempstr1);
						} catch (NumberFormatException e) {
							errFlag = 1;			// error
						}
						myLink = tempstr1;
					}
					else{
						myLink = tempstr;
					}
					if(myLink.length() != 9){
						linkerrFlag = 1;
						errFlag = 1;
					}
					starti = i+1;
					linklength++;
					
				}
				else if((i+1) >= selLink.length()){
					vflag = 0;
					tempstr = selLink.substring(starti, i+1);
					try {
						isvalue = Integer.parseInt(tempstr);
					} catch (NumberFormatException e) {
						vflag = 1;
					}
					if(vflag == 1){
						if (tempstr.length() == 11)
							tempstr1 = tempstr.substring(2, tempstr.length());
						else
							tempstr1 = tempstr.substring(1, tempstr.length());
						try {
							isvalue = Integer.parseInt(tempstr1);
						} catch (NumberFormatException e) {
							errFlag = 1;			// error
						}
						myLink = tempstr1;
					}
					else{
						myLink = tempstr;
					}
					if(myLink.length() != 9){
						linkerrFlag = 1;
						errFlag = 1;
					}
				
				}
			}
		}		
%>

<p><b><font face="Bookman Old Style" size="3" color="#008080">Traffic Management
- Edit Route Phase <br></font>
<font face="Bookman Old Style" size="1" color="#008080">Create New Route</font></b></p>
<form name="RouteLinkFrm" method="POST" target="left" action="<%=STATweb%>SaveRoute.jsp?Sel=1">
<table border="1" width="300">
  <tr>
    <td><b><font face="Bookman Old Style" size="1">Route Filename:</font></b>&nbsp;<input type="text" name="SelFilename" size="10" value="<%=filename%>"></td>
  </tr>
  <tr>
    <td><b><font face="Bookman Old Style" size="1">Route Description: </b></font><input type="text" name="SelDesc" size="35" value="<%=describ%>"></td>
  </tr>
  <tr>
    <td><b><font face="Bookman Old Style" size="1">Direction: </b></font><input type="text" name="SelDir" size="10" value="<%=direction%>"></td>
  </tr>
  <tr>
    <td><b><font face="Bookman Old Style" size="1">Version: &nbsp;1</font></b></td>
  </tr>
</table>
 
	<font face="Bookman Old Style" size="1">Route  Links</font>
	<textarea rows=10 name=RouteLinkID cols=10><%=selLink%>
	</textarea>
	
	<input type="submit" value="View Route" name="B1">
    <input type="submit" value="Save" name="B1">
 </form>

<b><font face="Bookman Old Style" size="3" color="#990000"><a href="<%=STATweb%>RouteList.jsp" target="main">Back to Route List</a></font></b>
<p>&nbsp;</p>

<%
	if(errFlag == 1){ %>
			<script>popAlert('Invalid link id')</script>
		
		<%	}
	else{ %>
		<script>sendlinks()</script><%
	}
%>

</body>
</html>
