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

   if (!sessionUtil.hasFunctionAccess(FunctionTypeCode.REPORT.getKey(), "EA-015", rptType, true))
      return;
%>
<%	
	String p_selarea="";
	String p_datebox1="";
	String p_datebox2="";
    String p_reptype="";   			
	String p_carpark="";
	String p_interval="";		
	String area_code="";
	String setarea="";
	String p_TypeAva="";
	String p_TypeOcc="";
		        		
	p_selarea=request.getParameter("SelArea");
	p_datebox1=request.getParameter("datebox1");
	p_datebox2=request.getParameter("datebox2");
	p_reptype=request.getParameter("RepType");
	p_interval=request.getParameter("Interval");
	p_TypeOcc=request.getParameter("TypeOcc");
	p_TypeAva=request.getParameter("TypeAva");
		
	if (p_selarea==null)
		p_selarea="";	
	if (p_datebox1==null)
		p_datebox1="dd/mm/yyyy";	
	if (p_datebox2==null)
		p_datebox2="dd/mm/yyyy"; 	
			
%>	
<html>
<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 5.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>PGS Report</title>

<script language="JavaScript" src="DateSelect.js"></script>
<script language="JavaScript" src="DateCfg.js"></script>

<%@ include file="webaddress.jsp"%>
<script language="javascript">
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

	if (!validateDate(form.datebox2.value))
	{
		alert("End date error: Please select a date in dd/mm/yyyy format");
		form.datebox2.focus();
		return false;
	}
	
	if ((form.TypeOcc.checked==false)&&(form.TypeAva.checked==false)) 
	{
		alert("Please select at least 1 data type");
		return false;
	}

	form.submit();

	return true;	
}
function popMsg(Msg){
	alert(Msg);
	top.document.location = "<%=STATweb%>Template.jsp";
}

function popDisable(){
	//alert('Please use the date icon to select a date');
}

function reloadForm(selarea,datebox1,datebox2)
{
	 //alert(selarea);
	 var reptype;
	 var occ,ava;
	 
	 if (document.EaPgsFrm.TypeOcc.checked==true)
		occ="1";
	 else
	    occ="0";
	 if (document.EaPgsFrm.TypeAva.checked==true)
		ava="1";
	 else
	    ava="0";
		
	 if (document.EaPgsFrm.RepType[0].checked==true)
		reptype="1";
	 else
		reptype="2"; 

	 var interval;
	 if (document.EaPgsFrm.Interval[0].checked==true)
		interval="5";
	 else if (document.EaPgsFrm.Interval[1].checked==true)
		interval="15"; 
	 else if (document.EaPgsFrm.Interval[2].checked==true)
		interval="30"; 	
	 else
		interval="60"; 		
	 document.location = "<%=STATweb%>EA815_PgsCfg.jsp?SelArea="+selarea+"&datebox1="+datebox1+"&datebox2="+datebox2+"&RepType="+reptype+"&Interval="+interval+"&TypeOcc="+occ+"&TypeAva="+ava+'&rptType=<%=rptType%>';
}        

function assignValue(){
	var resetarea = document.EaPgsFrm.selsetarea.value;
	if("<%=p_selarea%>"=="")
	{
	 document.EaPgsFrm.SelArea.value=resetarea;
	}
	else 
	{
		document.EaPgsFrm.SelArea.value="<%=p_selarea%>";
	}
	 document.EaPgsFrm.datebox1.value="<%=p_datebox1%>";
	 document.EaPgsFrm.datebox2.value="<%=p_datebox2%>";

	 if ("<%=p_TypeOcc%>"=="1") 
		document.EaPgsFrm.TypeOcc.checked=true;
	 else 
		document.EaPgsFrm.TypeOcc.checked=false;
		
	 if ("<%=p_TypeAva%>"=="1") 
		document.EaPgsFrm.TypeAva.checked=true;
	 else 
		document.EaPgsFrm.TypeAva.checked=false;
		
	 if ("<%=p_reptype%>"=="1"||"<%=p_reptype%>"=="null") 
		document.EaPgsFrm.RepType[0].checked=true; 
	 else
		document.EaPgsFrm.RepType[1].checked=true; 

	 if ("<%=p_interval%>"=="5"||"<%=p_interval%>"=="null") 
		document.EaPgsFrm.Interval[0].checked=true; 
	 else if("<%=p_interval%>"=="15")
		document.EaPgsFrm.Interval[1].checked=true; 
	 else if("<%=p_interval%>"=="30")
		document.EaPgsFrm.Interval[2].checked=true; 
	 else
		document.EaPgsFrm.Interval[3].checked=true;   
}
</script>
</head>

<jsp:useBean id="MYdboBean" scope="page" class="itransport.stm.DboBean">
</jsp:useBean>

<!--
<body background="images/back.jpg" link="#800080" alink="#800080">
-->
<body bgcolor="#ecf0fe" link="#800080" alink="#800080">
<%
	area_code = request.getParameter("SelArea");
	String hr="", mi="", temp="";
	int	i=0;
%>

<p><b><font color="#000000" size="3" face="Arial">EMAS Arterial PGS Report</font></b></p>
<br>
<ul>
  <li><font face="Bookman Old Style" size="2" color="#000000">Select Area.</font></li>
  <li><font face="Bookman Old Style" size="2" color="#000000">Select a carpark.</font></li>
  <li><font face="Bookman Old Style" size="2" color="#000000">Select start date and end date.</font></li>
  <li><font face="Bookman Old Style" size="2" color="#000000">Select report type and interval.</font></li>
  <li><font face="Bookman Old Style" size="2" color="#000000">Click Submit button 
  to confirm.</font> </li>
</ul>
<br>
<div align="center">
  <center>
  <form name="EaPgsFrm" method="POST" action="<%=STATweb%>DispatchEAL2.jsp?Sel=15" target="main">
    <table border="1" cellpadding="0" cellspacing="0" width="75%" style="border-style:1px ridge GRAY">
      <tr>            
        <td width="100%" height="30" colspan="2" align="center" valign="middle" bgcolor="#F2F2F2" align="center"> 
		<b><font face="Bookman Old Style" size="2" color="#6600CC">Area</font></b>&nbsp;
        	<select size="1" width="40%" name="SelArea" onchange="javascript:reloadForm(SelArea.value,datebox1.value,datebox2.value);">        
         	<%	
			String vcode="";
			String vname="";int cntarea=0;
			MYdboBean.setSQLQuery("SELECT distinct AREA FROM PGS_CARPARK order by AREA");	// prepare sql
			try{
				MYdboBean.makeConnection();												// connect
				if(MYdboBean.checkStatement()){											// create stmt
					if(MYdboBean.RunQuery()){											// exe. query, get rs
						while(MYdboBean.getNextRec()){									// while get net rec						
							vname = MYdboBean.getStrColumn("AREA");
							if(cntarea==0){								
								setarea=MYdboBean.getStrColumn("AREA");
								cntarea=cntarea+1;
							}
							%>
							<option value="<%=vname%>"> &nbsp; <%=vname%></option>
							<%							
						}					
					}
				}				
			}catch(Exception e){
				MYdboBean.takeDown();
				%>
					<script>popMsg('Access database error!!'+e.getMessage())</script>
				<%
			}
			MYdboBean.takeDown();					
		%>            
      </select> </td>
      </tr> 
      <tr>
        <td width="50%" height="30" align="center" bgcolor="#F2F2F2">
		<b><font face="Bookman Old Style" size="2" color="#6600CC">Carpark Location</font></b><br>
        <select size="1" width="50%" name="SelLoc">     
        <%            	
			String vloc="",vlocname="";						
			area_code=request.getParameter("SelArea");	
			if(area_code==null){area_code=setarea;}
			MYdboBean.setSQLQuery("SELECT CMS_ID, NAME FROM PGS_CARPARK where AREA='"+area_code+"' ORDER BY NAME");	// prepare sql
			try{
				MYdboBean.makeConnection();												// connect
				if(MYdboBean.checkStatement()){											// create stmt
					if(MYdboBean.RunQuery()){											// exe. query, get rs
						while(MYdboBean.getNextRec()){									// while get net rec
							vloc = MYdboBean.getStrColumn("CMS_ID");
							vlocname = MYdboBean.getStrColumn("NAME");

							%>
							<option value="<%=vloc%>"> &nbsp; <%=vlocname%></option>
							<%							
						}					
					}
				}				
			}catch(Exception e){
				MYdboBean.takeDown();
				%>
					<script>popMsg('Access database error!!'+e.getMessage())</script>
				<%
			}
			MYdboBean.takeDown();					
		%>            
        </select>
        </td>
        <td width="50%" height="30" align="center" bgcolor="#F2F2F2" >
		<font size="2" color="#6600CC" face="Bookman Old Style"><b>Measure Date</b><br>
		Start &nbsp;
        <input type="text" name="datebox1" size="10" maxlength="10" value="dd/mm/yyyy" onFocus="if(this.value == this.defaultValue) this.value = ''">
        <a href="javascript:show_calendar('EaPgsFrm.datebox1');" 
         onmouseover="window.status='Date Picker';return true;" onmouseout="window.status='';return true;">
         <img src="images/show-calendar.gif" width="24" height="22" border="0"></a>
		&nbsp;&nbsp;&nbsp;
        End &nbsp;</font>
        <input type="text" name="datebox2" size="10" maxlength="10" value="dd/mm/yyyy" onFocus="if(this.value == this.defaultValue) this.value = ''">
        <a href="javascript:show_calendar('EaPgsFrm.datebox2');" 
         onmouseover="window.status='Date Picker';return true;" onmouseout="window.status='';return true;">
         <img src="images/show-calendar.gif" width="24" height="22" border="0"></a>
        </td>
      </tr>
      <tr>
       <td width="50%" height="30" bgcolor="#F2F2F2" align="center">
	   <font face="Bookman Old Style" size="2" color="#6600CC"><b>Data Type</b>&nbsp;
       <input type="checkbox" name="TypeOcc" value="1">Occupancy % &nbsp; 
       <input type="checkbox" name="TypeAva" value="1">Lots availability</font>  
       </td> 
       <td width="50%" height="30" bgcolor="#F2F2F2" align="center">
	   <font face="Bookman Old Style" size="2" color="#6600CC"><b>Report Type</b>&nbsp;
       <input type="radio" value="1" name="RepType" checked>Data&nbsp; 
       <input type="radio" value="2" name="RepType">Chart &nbsp;
       </td> 
      </tr>    
	  <tr>
       <td width="100%" height="30" colspan="2" bgcolor="#F2F2F2" align="center">
	   <font face="Bookman Old Style" size="2" color="#6600CC"><b>Interval</b>&nbsp;
       <input type="radio" value="5" name="Interval" checked>5 mins &nbsp; 
       <input type="radio" value="15" name="Interval">15 mins &nbsp;
       <input type="radio" value="30" name="Interval">30 mins &nbsp;
       <input type="radio" value="60" name="Interval">1 hour</font>  
       </td> 
      </tr>  
      <tr>
        <td width="100%" height="30" align="center" colspan="3" bgcolor="#e8e8e8">
        <input type="button" value="Submit" tabindex="3" style="font-family: Arial" onClick="javascript: return validateForm(EaPgsFrm);">
        </td>
      </tr>
    </table>
	<input type="hidden" name="selsetarea" value="<%=setarea%>" >
  </form>
  </center>
</div>
<p>&nbsp;</p>
<div align="center" style="width: 1145; height: 16">
</div>
<p><b><u><font face="Bookman Old Style" size="3" color="#990000">
<a href="<%=STATweb%>ReportListing.jsp<%= paramStr %>">Back to EMAS Arterial Report List</a></font></u></b></p>

<script>assignValue()</script>


</body>
</html>
