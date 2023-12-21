<%@ page language="java" import="java.util.Calendar, itransport.stm.*,
                                 itransport.stm.constants.basecode.FunctionTypeCode,
                                 itransport.stm.DboBean,
								 itransport.stm.constants.basecode.AccessLevelCode,
                                 itransport.stm.utils.SessionUtil"%>
<%
   SessionUtil sessionUtil = SessionUtil.getInstance();
   sessionUtil.setHttpResponse(response);
   sessionUtil.setHttpRequest(request);
   if (!sessionUtil.checkValidSession())
     return;

   String rptType = (request.getParameter("rptType") != null) ? request.getParameter("rptType") : "";
   String paramStr = "?rptType="+rptType;

   if (!sessionUtil.hasFunctionAccess(FunctionTypeCode.REPORT.getKey(), "EMAS-019", rptType, true))
      return;
%>
<html>
<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>Create New Route</title>
<script language="JavaScript" src="DateSelect.js"></script>
<script language="JavaScript" src="DateCfg.js"></script>
<%@ include file="webaddress.jsp"%>

<script language="javascript">

/*
Auto center window script- Eric King (http://redrival.com/eak/index.shtml)
Permission granted to Dynamic Drive to feature script in archive
For full source, usage terms, and 100's more DHTML scripts, visit http://dynamicdrive.com
*/

var win = null;
function NewWindow(mypage,myname,w,h,scroll){
LeftPosition = (screen.width) ? (screen.width-w)/2 : 0;
TopPosition = (screen.height) ? (screen.height-h)/2 : 0;
settings =
'height='+h+',width='+w+',top='+TopPosition+',left='+LeftPosition+',scrollbars='+scroll+',resizable'
win = window.open(mypage,myname,settings)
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

function validateForm(form)
{
	if (!validateDate(form.datebox1.value))
	{
		alert("Start date error: Please select a date in dd/mm/yyyy format");
		form.datebox1.focus();
		return false;
	}

	submitlinks()
	//form.submit();

	return true;	
}

function submitlinks(){
	document.RouteLinkFrm.action = "<%=STATweb%>DispatchTEL2.jsp?Sel=2";
	document.RouteLinkFrm.target = "_blank";
	document.RouteLinkFrm.submit();
}

	function sendlinks(){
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
	
function popMsg(AlertMsg){
	alert(AlertMsg);
	top.document.location="<%=STATweb%>Template.jsp";
}

function popDisable(){
	alert('Please use the date icon to select a date');
	//document.location = "<%=STATweb%>ArtNetPACfg.jsp";
}
</script>

</head>

<jsp:useBean id="MYdboBean" scope="page" class="itransport.stm.DboBean"></jsp:useBean>

<body bgcolor="#ecf0fe" link="#800080" alink="#800080" width="200">
<%
    String accLevel = (sessionUtil.getUser() != null && sessionUtil.getUser().getAccessLevel() != null) ? sessionUtil.getUser().getAccessLevel().toString() : "";
	
%>
<p><b><font face="Bookman Old Style" size="3" color="#000000">Traffic Engineering Work Group Report List - <br>
Arterial Road Network Performance Analysis</font></b></p><br>
<br>
<form name="RouteLinkFrm" method="POST" action="<%=STATweb%>DispatchTEL2.jsp?Sel=2">
<table border="1" width="300" style="border-style:1px ridge GRAY" cellspacing="0" cellpadding="0">
  <tr>
    <td height="30" bgcolor="#F2F2F2" width="40%"><b><font face="Bookman Old Style" size="2" color="#6600CC">&nbsp;Start
      Date</font></b></td>
	<td height="30" bgcolor="#F2F2F2" width="60%">&nbsp;<input type="text"
      name="datebox1" size="10" maxlength="10" value="dd/mm/yyyy" onFocus="if(this.value == this.defaultValue) this.value = ''">
	  <a href="javascript:show_calendar('RouteLinkFrm.datebox1');"
      onmouseover="window.status='Date Picker';return true;"
      onmouseout="window.status='';return true;"><img
      src="images/show-calendar.gif" width="24" height="22" border="0"></a>
      </td>
  </tr>
  <tr>
    <td height="30" bgcolor="#F2F2F2" width="40%"><b><font face="Bookman Old Style" size="2" color="#6600CC">&nbsp;End
      Date</font></b></td>
	<td height="30" bgcolor="#F2F2F2" width="60%">&nbsp;<input type="text"
      name="datebox2" size="10" maxlength="10" value="dd/mm/yyyy" onFocus="if(this.value == this.defaultValue) this.value = ''">
	  <a href="javascript:show_calendar('RouteLinkFrm.datebox2');"
      onmouseover="window.status='Date Picker';return true;"
      onmouseout="window.status='';return true;"><img
      src="images/show-calendar.gif" width="24" height="22" border="0"></a>
      </td>
  </tr>
  <tr>
    <td height="30" bgcolor="#F2F2F2" width="40%"><b><font face="Bookman Old Style" color="#6600CC" size="2">&nbsp;Capacity
      </font></b></td>
	<td height="30" bgcolor="#F2F2F2" width="60%">&nbsp;<input type="text" name="SelCapacity" size="10" ></td>
  </tr>
  <tr>
    <td height="30" width="40%" bgcolor="#F2F2F2" >
		<font face="Bookman Old Style" color="#6600CC" size="2">&nbsp;<b>Interval</b>
	</td>
	<td height="30" width="60%" bgcolor="#F2F2F2">&nbsp;
		<input type="radio" value="15" name="Interval">15min&nbsp;
		<input type="radio" value="30" checked name="Interval">30min</font></td>
  </tr>
  
  <tr>
      <td width="300" colspan="2" height="30" bgcolor="#F2F2F2"><b><font face="Bookman Old Style" size="2" color="#6600CC">LOS
        Level</font></b>&nbsp;<select size="1" name="SelLOSVer">
	
	<%
		String filever="";
		MYdboBean.setSQLQuery("SELECT DISTINCT VERSION FROM dbo.TEWG_CURVE where SYSTEM='ARTERIAL'");	
		try{
			MYdboBean.makeConnection();											
			if(MYdboBean.checkStatement()){											
				if(MYdboBean.RunQuery()){											
					while(MYdboBean.getNextRec()){									
						filever = MYdboBean.getStrColumn("VERSION");
						if(!filever.equals("0"))%>
							<option value="<%=filever%>"><%=filever%></option>
						<%
					}
				}
			}
		}catch(Exception e){
			MYdboBean.takeDown();
			%>
				<script>popMsg('Access database error!!')</script>
			<%
		}
		MYdboBean.takeDown(); 
	%>
	</select>
	<%
	if((accLevel.equals(AccessLevelCode.NORMAL_USER.getKey())) || (accLevel.equals(AccessLevelCode.ADMINISTRATOR.getKey()))){
	%>	
	<b><font color="#FFFFFF"> <a href="<%=STATweb%>LOSlevelVer.jsp?Type=ARTERIAL" onclick="NewWindow(this.href,'name','460','380','auto');return false">Config</a></font></b>
	<%
		}
	%>
	</td>
    </tr>
  
</table>
 
<br><br><b><font face="Bookman Old Style" color="#6600CC" size="2" >Links</font></b><br>
	<%
	String strredirect="";
	out.println("<textarea rows=10 name=RouteLinkID cols=30>");
	out.println("</textarea>");
	//strredirect = "SaveRoute.jsp?RouteLinkID=" + testfrm.RouteLinkID.value;
	//<input type="submit" value="View Route" name="B1">
	%>

	<br><br>
	<input type="button" value="View Link" name="B1" onclick="javascript:sendlinks()" ;>&nbsp;&nbsp;
    <input type="button" value="Submit" name="B1" onClick="javascript: return validateForm(RouteLinkFrm);">
 </form>
<p>&nbsp;</p>
<div align="center" >
</div>
<p align="left"><b><u><font face="Bookman Old Style" size="3" color="#990000"><a href="<%=STATweb%>ReportListing.jsp<%= paramStr %>" target="main">Back
to EMAS Report List</a></font></u></b></p>


</body>
</html>

