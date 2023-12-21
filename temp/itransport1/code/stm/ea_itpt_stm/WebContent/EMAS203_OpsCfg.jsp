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

   if (!sessionUtil.hasFunctionAccess(FunctionTypeCode.REPORT.getKey(), "EMAS-003", rptType, true))
     return;
%>
<html>
<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>Expressway - Operations Report</title>
</head>

<%@ include file="webaddress.jsp"%>
</head>

<jsp:useBean id="MYdboBean" scope="page" class="itransport.stm.DboBean"></jsp:useBean>

<script language="javascript">
function popMsg(Msg)
{
	alert(Msg);
	top.document.location = "<%=STATweb%>Template.jsp";
}

// check is number
function checkNumber(fData)
{
    var reg = new RegExp("^[-]?[0-9]+[\.]?[0-9]*$");
    return reg.test(fData)
}

function validateForm(form)
{
   var start='';
   var end = '';
   var response= '';
   var clearance = '';
   var result = true;
   var decimal = -1;
   var msg1 = '';
   var blankcnt = 0;
   for (var i = 1; i < 6; i++)
   {
      start = eval('form.start'+i+'.value');
	  end = eval('form.end'+i+'.value');
	  response = eval('form.res'+i+'.value');
	  clearance = eval('form.clr'+i+'.value');
	  
	  if(((start!=null) && (start!='')) && ((end!=null) && (end!='')) && ((response!=null) && (response!='')) && ((clearance!=null) && (clearance!='')))
	  {
		  decimal = start.indexOf(".");
		  if (decimal < 0) {decimal = start.length;}
		  
		  if (!checkNumber(start) || (decimal+3 < start.length))
		  {
			 //alert("Please enter the number on start"+i+".");
			 msg1 = msg1+'Please enter Seg. '+i+':Start km in number (2 decimal places)\n';
			 result = false;
		  }
		  
		  
		  decimal = end.indexOf(".");
		  if (!checkNumber(end) || (decimal+3 < end.length))
		  {
			 //alert("Please entered the number on end"+i+".");
			 msg1 = msg1+'Please enter Seg. '+i+':End km in number (2 decimal places)\n';
			 result = false;
		  }
		  
		  
		  if (!checkNumber(response) || response.length>2)
		  {
			 //alert("Please entered the number on response"+i+".");
			 msg1 = msg1+'Please enter Seg. '+i+':Response in number (2 digits)\n';
			 result = false;
		  }
		  
		  
		  if (!checkNumber(clearance) || clearance.length>2)
		  {
			 //alert("Please entered the number on clearance"+i+".");
			  msg1 = msg1+'Please enter Seg. '+i+':Clearance in number (2 digits)\n';
			 result = false;
		  }
	  }
	  else if(((start==null) || (start=='')) && ((end==null) || (end=='')) && ((response==null) || (response=='')) && ((clearance==null) || (clearance=='')))
	  {
			blankcnt = blankcnt + 1; 
	  }
	  else
	  {
			msg1 = msg1+'Please enter all required inputs for Seg.'+i+'\n';
			result = false;
	  }
   } 
   if(blankcnt==5)
   {
		msg1 = msg1+'Please enter all required inputs for Segment 1\n';
		result = false;		
   }
   if (result)
   { 
	  form.submit();
   }
   else 
   {
	  alert(msg1);
   }
   return result;
}
</script>

<!--
<body background="images/back.jpg" link="#800080" alink="#800080">
-->
<body bgcolor="#ecf0fe" link="#800080" alink="#800080">

<p><b><font color="#000000" size="3" face="Arial">EXPRESSWAY -
Operations Report</font></b></p> 
<br>
<ul>
  <li><font face="Bookman Old Style" size="2" color="#000000">Select one
    Expressway Corridor.</font></li>
  <li><font face="Bookman Old Style" size="2" color="#000000">Select the month
    of the report to be generated.</font></li>
  <li><font face="Bookman Old Style" size="2" color="#000000">Set the threshold 
  values for response and clearance in segments by km.</font></li>
  <li><font face="Bookman Old Style" size="2" color="#000000">Click Submit
    button to confirm.</font></li>
</ul>
<br>
<div align="center">
  <center>
  <form name="OpRepCfgFrm" method="POST" action="<%=STATweb%>DispatchEML2.jsp?Sel=3" target="main">
  <table border="1" cellpadding="0" cellspacing="0" width="75%" style="border-style:1px ridge GRAY">
  <!--
    <tr>
      <td height="20" align="center" bgcolor="#527acc" width="15%"><b>
      <font face="Bookman Old Style" size="2" color="#FFFFFF">&nbsp;Expressway</font></b></td>
      
      <td height="20" align="center" bgcolor="#527acc" width="85%"><b><font face="Bookman Old Style" size="2" color="#FFFFFF">Report
        Month</font></b></td>      
    </tr>
	-->
    <tr>
      <td height="30" align="center" bgcolor="#F2F2F2" width="50%">
	  <b><font face="Bookman Old Style" size="2" color="#6600CC">Expressway</font></b>&nbsp;
		<select size="1" name="SelExpWay">
        
          <%	
			String vcode="";
			String vname="";
			String sql = "SELECT distinct EWAY_LAB, decode(EWAY_LAB,'TUN','CTE TUNNEL',EWAY_LAB) EWAYNAME FROM EWAY_CONFIG order by 2";
			MYdboBean.setSQLQuery(sql);	// prepare sql
			try{
				MYdboBean.makeConnection();												// connect
				if(MYdboBean.checkStatement()){											// create stmt
					if(MYdboBean.RunQuery()){											// exe. query, get rs
						while(MYdboBean.getNextRec()){									// while get net rec
							vname = MYdboBean.getStrColumn("EWAYNAME");
							vcode = MYdboBean.getStrColumn("EWAY_LAB");
						%>
							<option value="<%=vcode%>"> &nbsp <%=vname%></option>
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

        </select></td>
      <td height="30" align="center" bgcolor="#F2F2F2" width="50%">
	  <font color="#6600CC" face="Bookman Old Style" size="2" >
	  <b>Report month&nbsp;</b>
	  <select size="1" name="SelYear">
    
<%
 	Calendar cal = Calendar.getInstance();
        int currYear = cal.get(Calendar.YEAR);
        int currMon = cal.get(Calendar.MONTH)+1;
        int year = 0;
        String mon = null;
        for (int i=4;i>=0;i--)
        {
                year = currYear -i;
                if (year==currYear)
                {
%>        
        <option selected><%=year%></option>
<%
                }
                else
                {
%>     
        <option><%=year%></option>
<%
                }
        }
%>     
        </select>&nbsp;year&nbsp;<select size="1" name="SelMonth">
<%
        for (int i=1;i<=12;i++)
        {
                if (i>=10)
                        mon=""+i;
                else
                        mon="0"+i;
                if (i==currMon)
                {
%>
        <option selected><%=mon%></option>
<%
                }
                else
                {
%>
        <option><%=mon%></option>
<%
                }
        }
%>
         </select>&nbsp;month</font></td>
    </tr>
	<!--
    <tr>
      <td width="100%" colspan="2" height="20" align="center" bgcolor="#527acc">
        <p align="center"><b><font face="Bookman Old Style" size="2" color="#FFFFFF">Segments (in km)</font></b></p>
      </td>      
    </tr>
	-->
    <tr>
    	<td width="100%" colspan="2" height="30" align="center" bgcolor="#F2F2F2">
		<b><font face="Bookman Old Style" size="2" color="#6600CC">Segments (in km)</font></b>
    		<table border=0>
    			<tr>
    				<td width="12%" height="30" align="left" bgcolor="#F2F2F2">
    					<p align="left"><font face="Bookman Old Style" size="2" color="#6600CC"><b>Segment 1:</b></font></p>
    				</td>
    				<td width="10%" height="30" align="right" bgcolor="#F2F2F2">
    					<p align="right"><font face="Bookman Old Style" size="2" color="#6600CC">Start:</font></p>
    				</td>
    				<td width="3%" height="30" align="center" bgcolor="#F2F2F2">
    					<input type="text" name="start1" id="start1" size="3" value=""/>
    				</td>
    				<td width="8%" height="30" align="left" bgcolor="#F2F2F2">
    					<p align="left"><font face="Bookman Old Style" size="2" color="#6600CC">km</font></p>
    				</td>
    				<td width="10%" height="30" align="right" bgcolor="#F2F2F2">
    					<p align="right"><font face="Bookman Old Style" size="2" color="#6600CC">End:</font></p>
    				</td>
    				<td width="3%" height="30" align="center" bgcolor="#F2F2F2">	
    					<input type="text" name="end1" id="end1" size="3" value=""/>
    				</td>
    				<td width="8%" height="30" align="left" bgcolor="#F2F2F2">
    					<p align="left"><font face="Bookman Old Style" size="2" color="#6600CC">km</font></p>
    				</td>
    				<td width="12%" height="30" align="right" bgcolor="#F2F2F2">
    					<p align="right"><font face="Bookman Old Style" size="2" color="#6600CC">Response:</font></p>
    				</td>
    				<td width="3%" height="30" align="center" bgcolor="#F2F2F2">	
    					<input type="text" name="res1" id="res1" size="3" value=""/>
    				</td>
    				<td width="8%" height="30" align="left" bgcolor="#F2F2F2">
    					<p align="left"><font face="Bookman Old Style" size="2" color="#6600CCF">mins</font></p>
    				</td>
    				<td width="12%" height="30" align="right" bgcolor="#F2F2F2">
    					<p align="right"><font face="Bookman Old Style" size="2" color="#6600CC">Clearance:</font></p>
    				</td>
    				<td width="3%" height="30" align="center" bgcolor="#F2F2F2">	
    					<input type="text" name="clr1" id="clr1" size="3" value=""/>    		
    				</td>
    				<td width="8%" height="30" align="left" bgcolor="#F2F2F2">
    					<p align="left"><font face="Bookman Old Style" size="2" color="#6600CCF">mins</font></p>
    				</td>
    			</tr>
    			<tr>
    				<td width="12%" height="30" align="left" bgcolor="#F2F2F2">
    					<p align="left"><font face="Bookman Old Style" size="2" color="#6600CC"><b>Segment 2:</b></font></p>
    				</td>
    				<td width="10%" height="30" align="right" bgcolor="#F2F2F2">
    					<p align="right"><font face="Bookman Old Style" size="2" color="#6600CC">Start:</font></p>
    				</td>
    				<td width="3%" height="30" align="center" bgcolor="#F2F2F2">
    					<input type="text" name="start2" id="start2" size="3" value=""/>
    				</td>
    				<td width="8%" height="30" align="left" bgcolor="#F2F2F2">
    					<p align="left"><font face="Bookman Old Style" size="2" color="#6600CC">km</font></p>
    				</td>
    				<td width="10%" height="30" align="right" bgcolor="#F2F2F2">
    					<p align="right"><font face="Bookman Old Style" size="2" color="#6600CC">End:</font></p>
    				</td>
    				<td width="3%" height="30" align="center" bgcolor="#F2F2F2">	
    					<input type="text" name="end2" id="end2" size="3" value=""/>
    				</td>
    				<td width="8%" height="30" align="left" bgcolor="#F2F2F2">
    					<p align="left"><font face="Bookman Old Style" size="2" color="#6600CC">km</font></p>
    				</td>
    				<td width="12%" height="30" align="right" bgcolor="#F2F2F2">
    					<p align="right"><font face="Bookman Old Style" size="2" color="#6600CC">Response:</font></p>
    				</td>
    				<td width="3%" height="30" align="center" bgcolor="#F2F2F2">	
    					<input type="text" name="res2" id="res2" size="3" value=""/>
    				</td>
    				<td width="8%" height="30" align="left" bgcolor="#F2F2F2">
    					<p align="left"><font face="Bookman Old Style" size="2" color="#6600CCF">mins</font></p>
    				</td>
    				<td width="12%" height="30" align="right" bgcolor="#F2F2F2">
    					<p align="right"><font face="Bookman Old Style" size="2" color="#6600CC">Clearance:</font></p>
    				</td>
    				<td width="3%" height="30" align="center" bgcolor="#F2F2F2">	
    					<input type="text" name="clr2" id="clr2" size="3" value=""/>    		
    				</td>
    				<td width="8%" height="30" align="left" bgcolor="#F2F2F2">
    					<p align="left"><font face="Bookman Old Style" size="2" color="#6600CCF">mins</font></p>
    				</td>
    			</tr>
    			<tr>
    				<td width="12%" height="30" align="left" bgcolor="#F2F2F2">
    					<p align="left"><font face="Bookman Old Style" size="2" color="#6600CC"><b>Segment 3:</b></font></p>
    				</td>
    				<td width="10%" height="30" align="right" bgcolor="#F2F2F2">
    					<p align="right"><font face="Bookman Old Style" size="2" color="#6600CC">Start:</font></p>
    				</td>
    				<td width="3%" height="30" align="center" bgcolor="#F2F2F2">
    					<input type="text" name="start3" id="start3" size="3" value=""/>
    				</td>
    				<td width="8%" height="30" align="left" bgcolor="#F2F2F2">
    					<p align="left"><font face="Bookman Old Style" size="2" color="#6600CC">km</font></p>
    				</td>
    				<td width="10%" height="30" align="right" bgcolor="#F2F2F2">
    					<p align="right"><font face="Bookman Old Style" size="2" color="#6600CC">End:</font></p>
    				</td>
    				<td width="3%" height="30" align="center" bgcolor="#F2F2F2">	
    					<input type="text" name="end3" id="end3" size="3" value=""/>
    				</td>
    				<td width="8%" height="30" align="left" bgcolor="#F2F2F2">
    					<p align="left"><font face="Bookman Old Style" size="2" color="#6600CC">km</font></p>
    				</td>
    				<td width="12%" height="30" align="right" bgcolor="#F2F2F2">
    					<p align="right"><font face="Bookman Old Style" size="2" color="#6600CC">Response:</font></p>
    				</td>
    				<td width="3%" height="30" align="center" bgcolor="#F2F2F2">	
    					<input type="text" name="res3" id="res3" size="3" value=""/>
    				</td>
    				<td width="8%" height="30" align="left" bgcolor="#F2F2F2">
    					<p align="left"><font face="Bookman Old Style" size="2" color="#6600CCF">mins</font></p>
    				</td>
    				<td width="12%" height="30" align="right" bgcolor="#F2F2F2">
    					<p align="right"><font face="Bookman Old Style" size="2" color="#6600CC">Clearance:</font></p>
    				</td>
    				<td width="3%" height="30" align="center" bgcolor="#F2F2F2">	
    					<input type="text" name="clr3" id="clr3" size="3" value=""/>    		
    				</td>
    				<td width="8%" height="30" align="left" bgcolor="#F2F2F2">
    					<p align="left"><font face="Bookman Old Style" size="2" color="#6600CCF">mins</font></p>
    				</td>
    			</tr>
    			<tr>
    				<td width="12%" height="30" align="left" bgcolor="#F2F2F2">
    					<p align="left"><font face="Bookman Old Style" size="2" color="#6600CC"><b>Segment 4:</b></font></p>
    				</td>
    				<td width="10%" height="30" align="right" bgcolor="#F2F2F2">
    					<p align="right"><font face="Bookman Old Style" size="2" color="#6600CC">Start:</font></p>
    				</td>
    				<td width="3%" height="30" align="center" bgcolor="#F2F2F2">
    					<input type="text" name="start4" id="start4" size="3" value=""/>
    				</td>
    				<td width="8%" height="30" align="left" bgcolor="#F2F2F2">
    					<p align="left"><font face="Bookman Old Style" size="2" color="#6600CC">km</font></p>
    				</td>
    				<td width="10%" height="30" align="right" bgcolor="#F2F2F2">
    					<p align="right"><font face="Bookman Old Style" size="2" color="#6600CC">End:</font></p>
    				</td>
    				<td width="3%" height="30" align="center" bgcolor="#F2F2F2">	
    					<input type="text" name="end4" id="end4" size="3" value=""/>
    				</td>
    				<td width="8%" height="30" align="left" bgcolor="#F2F2F2">
    					<p align="left"><font face="Bookman Old Style" size="2" color="#6600CC">km</font></p>
    				</td>
    				<td width="12%" height="30" align="right" bgcolor="#F2F2F2">
    					<p align="right"><font face="Bookman Old Style" size="2" color="#6600CC">Response:</font></p>
    				</td>
    				<td width="3%" height="30" align="center" bgcolor="#F2F2F2">	
    					<input type="text" name="res4" id="res4" size="3" value=""/>
    				</td>
    				<td width="8%" height="30" align="left" bgcolor="#F2F2F2">
    					<p align="left"><font face="Bookman Old Style" size="2" color="#6600CCF">mins</font></p>
    				</td>
    				<td width="12%" height="30" align="right" bgcolor="#F2F2F2">
    					<p align="right"><font face="Bookman Old Style" size="2" color="#6600CC">Clearance:</font></p>
    				</td>
    				<td width="3%" height="30" align="center" bgcolor="#F2F2F2">	
    					<input type="text" name="clr4" id="clr4" size="3" value=""/>    		
    				</td>
    				<td width="8%" height="30" align="left" bgcolor="#F2F2F2">
    					<p align="left"><font face="Bookman Old Style" size="2" color="#6600CCF">mins</font></p>
    				</td>
    			</tr>
    			<tr>
    				<td width="12%" height="30" align="left" bgcolor="#F2F2F2">
    					<p align="left"><font face="Bookman Old Style" size="2" color="#6600CC"><b>Segment 5:</b></font></p>
    				</td>
    				<td width="10%" height="30" align="right" bgcolor="#F2F2F2">
    					<p align="right"><font face="Bookman Old Style" size="2" color="#6600CC">Start:</font></p>
    				</td>
    				<td width="3%" height="30" align="center" bgcolor="#F2F2F2">
    					<input type="text" name="start5" id="start5" size="3" value=""/>
    				</td>
    				<td width="8%" height="30" align="left" bgcolor="#F2F2F2">
    					<p align="left"><font face="Bookman Old Style" size="2" color="#6600CC">km</font></p>
    				</td>
    				<td width="10%" height="30" align="right" bgcolor="#F2F2F2">
    					<p align="right"><font face="Bookman Old Style" size="2" color="#6600CC">End:</font></p>
    				</td>
    				<td width="3%" height="30" align="center" bgcolor="#F2F2F2">	
    					<input type="text" name="end5" id="end5" size="3" value=""/>
    				</td>
    				<td width="8%" height="30" align="left" bgcolor="#F2F2F2">
    					<p align="left"><font face="Bookman Old Style" size="2" color="#6600CC">km</font></p>
    				</td>
    				<td width="12%" height="30" align="right" bgcolor="#F2F2F2">
    					<p align="right"><font face="Bookman Old Style" size="2" color="#6600CC">Response:</font></p>
    				</td>
    				<td width="3%" height="30" align="center" bgcolor="#F2F2F2">	
    					<input type="text" name="res5" id="res5" size="3" value=""/>
    				</td>
    				<td width="8%" height="30" align="left" bgcolor="#F2F2F2">
    					<p align="left"><font face="Bookman Old Style" size="2" color="#6600CCF">mins</font></p>
    				</td>
    				<td width="12%" height="30" align="right" bgcolor="#F2F2F2">
    					<p align="right"><font face="Bookman Old Style" size="2" color="#6600CC">Clearance:</font></p>
    				</td>
    				<td width="3%" height="30" align="center" bgcolor="#F2F2F2">	
    					<input type="text" name="clr5" id="clr5" size="3" value=""/>    		
    				</td>
    				<td width="8%" height="30" align="left" bgcolor="#F2F2F2">
    					<p align="left"><font face="Bookman Old Style" size="2" color="#6600CCF">mins</font></p>
    				</td>
    			</tr>
    		</table>
    	</td>
    </tr>
    <tr>
      <td colspan="2" height="30" bgcolor="#F2F2F2" width="100%">
        <p align="center"><font color="#6600CC" face="Bookman Old Style" size="2">&nbsp;<b>Report
        Display Format:&nbsp;</b>
		&nbsp;<input type="radio" value="PDF" name="DisplayType" checked>PDF&nbsp;&nbsp; 
		<input type="radio" value="HTMLCSS" name="DisplayType">HTML&nbsp;&nbsp; 
		<input type="radio" value="CSV" name="DisplayType">CSV</font>
		</p>
        </td>
    </tr>
    <tr>
      <td colspan="2" height="30" bgcolor="#e8e8e8" width="100%">
        <p align="center">
		<input type="button" value="Submit" tabindex="3" style="font-family: Arial" onClick="return validateForm(document.OpRepCfgFrm);">
		</p></td>
    </tr>
  </table>
  </form>
  </center>
</div>
<p>&nbsp;&nbsp; </p>
<p>&nbsp;</p>

<p><b><u><font face="Bookman Old Style" size="3" color="#990000"><a href="<%=STATweb%>ReportListing.jsp<%= paramStr %>">Back
to EMAS Report List</a></font></u></b></p>

</body>

</html>

