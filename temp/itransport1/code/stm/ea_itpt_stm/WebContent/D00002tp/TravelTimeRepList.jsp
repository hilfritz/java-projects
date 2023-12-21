<%@ page language="java" import="java.util.Calendar, 
                                 itransport.stm.constants.basecode.FunctionTypeCode,
                                 itransport.stm.DboBean,
                                 itransport.stm.utils.SessionUtil"%>
<%
   SessionUtil sessionUtil = SessionUtil.getInstance();
   sessionUtil.setHttpResponse(response);
   sessionUtil.setHttpRequest(request);
   if (!sessionUtil.checkValidSession())
     return;

   String rptType = (request.getParameter("rptType") != null) ? request.getParameter("rptType") : "";
   String paramStr = "?rptType="+rptType;

   if (!sessionUtil.hasFunctionAccess(FunctionTypeCode.REPORT.getKey(), "TP-002", rptType, true))
      return;

%>
<html>
<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>Traffic Plan - Travel Time </title>

<script language="JavaScript" src="../DateSelect.js"></script>
<script language="JavaScript" src="../DateCfg.js"></script>

<%@ include file="../webaddress.jsp"%>
<script language="javascript">

function popMsg(Msg)
{
	alert(Msg);
	top.document.location = "<%=STATweb%>Template.jsp";
}

function popDisable()
{
	alert('Please use the date icon to select a date');
	document.location = "TravelTimeRepList.jsp";
}

function validateDate(input){
	var validformat=/^\d{2}\/\d{2}\/\d{4}$/ 
	var returnval=false;
	var dateval = input;

	if (!validformat.test(dateval))
	   returnval = false;
	else
	{ 
	  //Detailed check for valid date ranges
	  var dayfield=dateval.split("/")[0];
	  var monthfield=dateval.split("/")[1];
	  var yearfield=dateval.split("/")[2];
	  var dayobj = new Date(yearfield, monthfield-1, dayfield)
	  if ((dayobj.getMonth()+1!=monthfield)||(dayobj.getDate()!=dayfield)||(dayobj.getFullYear()!=yearfield))
	     returnval=false;
	   else
	   returnval=true;
	}

	return returnval;
}

function submitlinks()
{

	if (!validateDate(document.RouteLinkFrm.datebox1.value))
	{
		alert("Date error: Please select a date in dd/mm/yyyy format");
		document.RouteLinkFrm.datebox1.focus();
		return false;
	}

	document.RouteLinkFrm.action = "DispatchTPL2.jsp?Sel=4";
	document.RouteLinkFrm.target = "_blank";
	document.RouteLinkFrm.submit();
	return true;
}

function configLink()
{
	document.location = "TP404_TravelTimeSearchBy.jsp";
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
		if(selLink.length > 8)
		{
			for(i=0; i<selLink.length; i++)
			{
				//chkcomm = selLink.substring(i, i+1);	// looking for comma
				chkcomm = selLink.charAt(i);
				//if(chkcomm.equals(",")){
				if(chkcomm == ',')
				{
					tempstr = selLink.substring(starti, i);
					isvalue = parseInt(tempstr);
					//document.write("isvalue1:" + isvalue + "<br>");
					if((isvalue > 100000000)&&(699999999))
					{
						vflag = 0;
					}
					else
					{
						vflag = 1;
					}
					if((vflag == 1)||(tempstr.length > 9))
					{
						if (tempstr.length == 11)
							tempstr1 = tempstr.substring(2, tempstr.length);
						else
							tempstr1 = tempstr.substring(1, tempstr.length);

						isvalue = parseInt(tempstr1);
						//document.write("isvalue2: " + isvalue + "<br>");
						if((isvalue > 100000000)&&(999999999))
						{
							errFlag = 0;
						}
						else{
							errFlag = 1;
							//document.write(isvalue+"<br>");
						}
						myLink = tempstr1;
					}
					else
					{
						myLink = tempstr;
					}
					if(myLink.length != 9)
					{
						linkerrFlag = 1;
						//document.write("length error! link: " + myLink + "length: " + myLink.length  + "<br>");
					}
					else
					{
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
					if((isvalue > 100000000)&&(699999999))
					{
						vflag = 0;
					}
					else
					{
						vflag = 1;
					}
					if((vflag == 1)||(tempstr.length > 9))
					{
						if (tempstr.length == 11){
							tempstr1 = tempstr.substring(2, tempstr.length);
						}
						else
						{
							tempstr1 = tempstr.substring(1, tempstr.length);
						}
						isvalue = parseInt(tempstr1);
						if((isvalue > 100000000)&&(699999999))
						{
							//document.write(isvalue+"<br>");
							errFlag = 0;
						}
						else
						{
							errFlag = 1;
						}
						myLink = tempstr1;
					}
					else
					{
						myLink = tempstr;
					}
					if(myLink.length != 9)
					{
						linkerrFlag = 1;
					}
					else
					{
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

</head>

<!--
<body background="../images/back.jpg" link="#800080" alink="#800080">
-->
<body bgcolor="#ecf0fe" link="#800080" alink="#800080">
<%	
    /*String deptId = (String) session.getAttribute("deptId"); 
	if(deptId == null)
	{
		response.sendRedirect(STATweb + "CheckNull.jsp");
	}
	else if(deptId.equals("TP")||deptId.equals("STAT"))
	{*/
%>
<b><font color="#000000" size="3" face="Arial">PLANNING - Travel Time</font></b>
<table bgcolor="#ecf0fe"  width="400" ><tr><td width="100%"><br>

            <ul>
            <li><font face="Bookman Old Style" size="2" color="#000000">Derive
              desired&nbsp; link ids from GIS map.</font>
            <li><font face="Bookman Old Style" size="2" color="#000000">Copy
              selected links id into text box below,&nbsp;<br>
 link ids are separated by
              comma.</font>
            <li><font face="Bookman Old Style" size="2" color="#000000">Select a
              date and time</font>
            <li><font face="Bookman Old Style" size="2" color="#000000">Click
              Submit button to confirm.</font></li>
            </ul>
			
<form name="RouteLinkFrm" method="POST" action="DispatchTPL2.jsp?Sel=4" target="main" style="margin-left:30px">
<table border="1" width="300" style="border-style:1px ridge GRAY" cellspacing="0" cellpadding="0">
  <tr>
    <td height="30" width="100" align="center" bgcolor="#F2F2F2"><b><font face="Bookman Old Style" size="2" color="#6600CC">Date</font></b></td>
    <td height="30" width="200" bgcolor="#F2F2F2" align="left">
      <p align="left"><font color="#6600CC" face="Bookman Old Style" size="2">&nbsp;<b><input type="text"
      name="datebox1" size="10" maxlength="10" value="dd/mm/yyyy" onFocus="if(this.value == this.defaultValue) this.value = ''"><a href="javascript:show_calendar('RouteLinkFrm.datebox1');"
      onmouseover="window.status='Date Picker';return true;"
      onmouseout="window.status='';return true;"><img
      src="../images/show-calendar.gif" width="24" height="22" border="0"></a></b></font></p>
    </td>
  </tr>
  <tr>
    <td height="30" width="100" align="center" bgcolor="#F2F2F2"><b><font face="Bookman Old Style" size="2" color="#6600CC">Time</font></b></td>
    <td height="30" width="200" bgcolor="#F2F2F2" align="left"><font face="Bookman Old Style" size="2" color="#6600CC">
	<b>&nbsp;<select size="1" name="SelHour">
        <option selected>00</option>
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
        <option>13</option>
        <option>14</option>
        <option>15</option>
        <option>16</option>
		 <option>17</option>
        <option>18</option>
        <option>19</option>
		<option>20</option>
        <option>21</option>
        <option>22</option>
        <option>23</option>
     

      </select>&nbsp;Hr&nbsp;<select size="1" name="SelMinute">
        <option selected>00</option>
        <option>05</option>
        <option>10</option>
        <option>15</option>
        <option>20</option>
        <option>25</option>
        <option>30</option>
        <option>35</option>
        <option>40</option>
        <option>45</option>
        <option>50</option>
        <option>55</option>
      </select>&nbsp;Min</b></font></td>
  </tr>
  <tr>
    <td width="300" colspan="2" bgcolor="#F2F2F2" align="center">
	<font color="#6600CC" face="Bookman Old Style" size="2"><b>Link IDs: (separated by commas)<br>
	<textarea rows=10 name=RouteLinkID cols=10></textarea></b></font>
<br>
	<input type="button" name="conflink" value="configure" onClick="javascript:configLink();">
    </td>
  </tr>
  
  <tr>
      <td width="300" colspan="2" height="30" bgcolor="#F2F2F2">
        <p align="center"><font color="#6600CC"><b><font face="Bookman Old Style" size="2">&nbsp;Report
        Display Format:&nbsp;</font></b><br><font face="Bookman Old Style" size="2">&nbsp;<input type="radio" value="PDF" name="DisplayType" checked>PDF&nbsp;&nbsp; <input type="radio" value="HTMLCSS" name="DisplayType">HTML&nbsp;&nbsp; <input type="radio" value="CSV" name="DisplayType">CSV</font>

        </font>
        </td>
    </tr>
    
  <tr>
    <td colspan="2" height="30" width="300" bgcolor="#e8e8e8" align="center">
      <p align="center"><font face="Arial Black">
      <input type="button" value="View" name="B1" onclick="javascript:sendlinks();">
      <input type="button" value="Submit" name="B2" onclick="javascript:return submitlinks();"></font></td>
  </tr>
</table>
</form>

<p>&nbsp;</p>
<div align="center" >
</div>

<b><u><font face="Bookman Old Style" size="3" color="#990000"><a href="<%=STATweb%>ReportListing.jsp<%= paramStr %>" target="main">Back
to Planning Report List</a></font></u></b>
 <br><br><br><br><br></td></tr></table>
</body>

</html>


