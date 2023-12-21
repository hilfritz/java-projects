<%@ page language="java" import="java.util.Date, 
                                 java.util.List,
                                 java.util.ArrayList,
                                 itransport.stm.constants.basecode.AccessLevelCode,
                                 itransport.stm.DboBean,
                                 itransport.stm.utils.SessionUtil"%>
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
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<title>Create New Route</title>
<%@ include file="webaddress.jsp"%>
<script>
function saveNewRoute(){
	
  document.RouteLinkFrm.action="<%=STATweb%>SaveRoute.jsp?Sel=1";
	
  document.RouteLinkFrm.target="main";

}

function sendlinks()
{
		var selLink="";
		var chkcomm='';
		var tempstr="";
		var tempstr1="";
		var myLink="";
		var i=0;
		var isvalue=0;
		var starti=0;
		var vflag=0;
		var errFlag=0;
		var linkerrFlag=0;
		var writeback="";

		selLink = document.RouteLinkFrm.RouteLinkID.value;
		//document.write(selLink+"<br>");
		document.RouteLinkFrm.action = "<%=STMGISweb%>highlightLinks.jsp";
		document.RouteLinkFrm.target = "STMFrame";

		if(selLink.length > 8){
			for(i=0; i<selLink.length; i++){
				//chkcomm = selLink.substring(i, i+1);	// looking for comma
				chkcomm = selLink.charAt(i);
				//if(chkcomm.equals(",")){
				if(chkcomm == ','){
					tempstr = selLink.substring(starti, i);
					isvalue = parseInt(tempstr);
					//document.write("isvalue1:" + isvalue + "<br>");
					if((isvalue > 100000000)&&(699999999)){
						vflag = 0;
					}
					else{
						vflag = 1;
					}
					if((vflag == 1)||(tempstr.length > 9)){
						if (tempstr.length == 11)
							tempstr1 = tempstr.substring(2, tempstr.length);
						else
							tempstr1 = tempstr.substring(1, tempstr.length);

						isvalue = parseInt(tempstr1);
						//document.write("isvalue2: " + isvalue + "<br>");
						if((isvalue > 100000000)&&(999999999)){
							errFlag = 0;
						}
						else{
							errFlag = 1;
							//document.write(isvalue+"<br>");
						}
						myLink = tempstr1;
					}
					else{
						myLink = tempstr;
					}
					if(myLink.length != 9){
						linkerrFlag = 1;
						//document.write("length error! link: " + myLink + "length: " + myLink.length  + "<br>");
					}
					else{
						writeback = writeback.concat(myLink);
						writeback = writeback.concat(",");
					 }
					starti = i+1;
					//document.write(myLink+"<br>");
				}
				else if((i+1) >= selLink.length){
					vflag = 0;
					tempstr = selLink.substring(starti, i+1);
					if((isvalue > 100000000)&&(699999999)){
						vflag = 0;
					}
					else{
						vflag = 1;
					}
					if((vflag == 1)||(tempstr.length > 9)){
						if (tempstr.length == 11){
							tempstr1 = tempstr.substring(2, tempstr.length);
						}
						else{
							tempstr1 = tempstr.substring(1, tempstr.length);
						}
						isvalue = parseInt(tempstr1);
						if((isvalue > 100000000)&&(699999999)){
							//document.write(isvalue+"<br>");
							errFlag = 0;
						}
						else{
							errFlag = 1;
						}
						myLink = tempstr1;
					}
					else{
						myLink = tempstr;
					}
					if(myLink.length != 9){
						linkerrFlag = 1;
					}
					else{
						writeback = writeback.concat(myLink);
					}
					//out.println("link: "+ myLink + "<br>");
				}// else if((i+1) >= selLink.length)
			}// for(i=0; i<selLink.length; i++)
		}// if(selLink.length > 8)
		if((linkerrFlag == 1)||(errFlag == 1)){
			alert('Link ID error');
		}
		else{
			document.RouteLinkFrm.RouteLinkID.value = writeback;			
			//document.RouteLinkFrm.action = "http://10.66.8.168/stmgis/highlightLinks.jsp";
			//document.RouteLinkFrm.target = "STMFrame";
			document.RouteLinkFrm.submit();
			//document.write("writeback: " + writeback + "<br>");
		}
	}
</script>

</head>

<script language="javascript">
function popAlert(AlertMsg){
	alert(AlertMsg);
	top.document.location="<%=STATweb%>Template.jsp";
}
</script>

<!--<body bgcolor="#FFFFCC">-->
<body bgcolor="#ecf0fe">

<p><b><font face="Times New Roman" size="3"><font color="#000000">Traffic Management
<br></font><font face="Bookman Old Style" size="3" color="#008080"> </font>
<font color="#000000"> Edit Route Phase<br></font>
<font color="#000000">Create New Route</font></font></b></p>
<form name="RouteLinkFrm" method="POST" target="main" action="<%=STATweb%>SaveRoute.jsp?Sel=1">
<table border="1" width="200" bordercolor="#000000" cellspacing="0" cellpadding="0">
  <tr>
    <td><b><font face="Times New Roman" size="2" color="#6600CC">&nbsp;Route Filename:</font></b>&nbsp;<i><small>(RouteGroupName-xx wherer xx=numbers)</small><br></i><input type="text" name="SelFilename" size="10"></td>
  </tr>
  <tr>
    <td><b><font face="Times New Roman" size="2"><font color="#6600CC">&nbsp;Route Description:<br></font>
      </font></b><input type="text" name="SelDesc" size="35" ></td>
  </tr>
  <tr>
    <td><b><font face="Times New Roman" size="2" color="#6600CC">&nbsp;Direction:
      </font> </b><input type="text" name="SelDir" size="10" ></td>
  </tr>
  <tr>
    <td><b><font face="Times New Roman" size="2"><font color="#6600CC">&nbsp;Version:</font> &nbsp;<font color="#FF0099">1</font></font></b></td>
  </tr>
	<tr><td>
	<font face="Times New Roman" size="2" color="#6600CC"><b>  Route  Links</b></font>&nbsp;
	<%
	String strredirect="";
	out.println("<textarea rows=10 name=RouteLinkID cols=10>");
	out.println("</textarea>");
	//strredirect = "SaveRoute.jsp?RouteLinkID=" + testfrm.RouteLinkID.value;
	//<input type="submit" value="View Route" name="B1">
	%>

</td></tr>
<tr><td><center>
<input type="button" value="view" name="B1" onclick="javascript:sendlinks()" ;>
    <input type="submit" value="Save" name="B2" onclick="javascript:saveNewRoute()";></center>
</td></tr>
 </form>
</table>
<br>
<b><a href="<%=STATweb%>ConfigRoute.jsp" target="main"><font face="Times New Roman" size="3" color="#800080">Back to Route List</font></a></b>
<p>&nbsp;</p>

</body>
</html>
