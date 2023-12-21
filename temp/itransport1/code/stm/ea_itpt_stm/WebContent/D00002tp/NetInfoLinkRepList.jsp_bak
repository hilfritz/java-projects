<html>

<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>Traffic Plan - Network Information Link </title>

</head>
<%@ include file="../webaddress.jsp"%>
<script language="javascript">
function popMsg(Msg)
{
	alert(Msg);
	top.document.location = "<%=STATweb%>Template.html";
}

function submitlinks()
{
	document.RouteLinkFrm.action = "DispatchTPL2.jsp?Sel=5";
	document.RouteLinkFrm.target = "_blank";
	document.RouteLinkFrm.submit();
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

// ******************************** check route link list ************************************ //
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
				else if((i+1) >= selLink.length)
				{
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

// ******************************** check route link list end ************************************ //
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

<body background="<%=IMAGEweb%>back.jpg" link="#800080" alink="#800080">

<%	String deptId = (String) session.getAttribute("deptId"); 
	if(deptId == null){
		response.sendRedirect(STATweb + "CheckNull.jsp");
	}
	else if(deptId.equals("TP")||deptId.equals("STAT"))
	{
%>

<p><b><font color="#6600CC" size="3" face="Arial">PLANNING - Network Information Link</font></b></p>
            <ul>
            <li><font face="Bookman Old Style" size="2" color="#000000">Derive
              desired&nbsp; link ids from GIS map.</font>
            <li><font face="Bookman Old Style" size="2" color="#000000">Copy
              selected links id into text box below, link ids are separated by
              comma</font>
            <li><font face="Bookman Old Style" size="2" color="#000000">Click
              Submit button to confirm.</font></li>
            </ul>
<p>&nbsp;</p>
<form name="RouteLinkFrm" method="POST" action="DispatchTPL2.jsp?Sel=5" target="main">
<table border="1" width="220" bordercolor="#990000" cellspacing="0" cellpadding="0">
  <tr>
    <td height="30" width="220" bgcolor="#66FFFF" align="center">
      <p align="left"><font face="Bookman Old Style" size="2" color="#6600CC"><b>Link IDs: (separated by comms)</b></font>
    </td>
   
  </tr>
  
  <tr>
    <td width="220" bgcolor="#99FFCC" align="center">
      <p align="center"><font size="1"><textarea rows=10 name=RouteLinkID cols=10></textarea></font>
    </td>
   
  </tr>
  
  <tr>
      <td width="220" height="30" bgcolor="#CCFFCC">
        <p align="center"><font color="#6600CC"><b><font face="Bookman Old Style" size="2">&nbsp;Report
        Display Format:&nbsp;</font></b><font face="Bookman Old Style" size="2"><b>&nbsp;<input type="radio" value="PDF" name="DisplayType" checked>PDF&nbsp;&nbsp; <input type="radio" value="HTMLCSS" name="DisplayType">HTML&nbsp;&nbsp; <input type="radio" value="CSV" name="DisplayType">CSV</b></font>

        </font>
        </td>
    </tr>
    
  
  <tr>
    <td height="30" width="220" bgcolor="#C0C0C0" align="center">&nbsp;
	<input type="button" value="View" name="B1" onclick="javascript:sendlinks();">
      <input type="button" value="Submit" name="B2" onclick="javascript:submitlinks();">
    </td>
   
  </tr>
  
</table>
</form>


<b><u><font face="Bookman Old Style" size="3" color="#990000"><a href="TrfPlanRepList.jsp" target="main">Back
to Planning Report List</a></font></u></b>
<%
	}
	else{
%>
	<script>popMsg('Request denied!!')</script>
<%
	}
%>

</body>

</html>
