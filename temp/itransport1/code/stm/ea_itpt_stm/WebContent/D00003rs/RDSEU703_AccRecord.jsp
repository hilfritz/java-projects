<%@ page language="java" import="java.util.Calendar,  java.sql.*,itransport.stm.*,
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

   if (!sessionUtil.hasFunctionAccess(FunctionTypeCode.REPORT.getKey(), "RS-005", rptType, true))
     return;
%>
<%	
	String p_datebox1="";
	String p_datebox2="";			
	String selroadtype="";
	String RoadDesc="";
	p_datebox1=request.getParameter("datebox1");
	p_datebox2=request.getParameter("datebox2");
		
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
<title>Road Safety Eng - Expressway & Arterial Configuration</title>

<script language="JavaScript" src="../DateSelect.js"></script>
<script language="JavaScript" src="../DateCfg.js"></script>

<%@ include file="../webaddress.jsp"%> 
<script language="javascript">

function popMsg(Msg){
	alert(Msg);
	top.document.location = "<%=STATweb%>Template.jsp";
}

function popDisable(){
	//alert('Please use the date icon to select a date');
	//document.location = "<%=D00003rs%>RDSEU703_AccRecord.jsp";
}

function reloadForm(rad,datebox1,datebox2){
	 //self.reload();
	 //alert(rad.value);
	 var SelRoadType = rad.value;
	 document.location = "<%=D00003rs%>RDSEU703_AccRecord.jsp<%= paramStr %>&SelRoadType="+SelRoadType+"&datebox1="+datebox1+"&datebox2="+datebox2;
}        

function assignValue(){         
	 document.CtStnCfgFrm.datebox1.value="<%=p_datebox1%>";
	 document.CtStnCfgFrm.datebox2.value="<%=p_datebox2%>";

	 //self.reload();
	 //alert(SelRoad);
	 //document.location = "<%=D00003rs%>RDSEU703_AccRecord.jsp?datebox1="+datebox1+"&datebox2="+datebox2;
}

function checkLocOptions()
{
	var selRecord = document.getElementById('SelRoad');

	if( selRecord.options[0] == null)
	{
	document.location="<%=D00003rs%>RDSEU703_AccRecordSearchBy.jsp<%= paramStr %>";
	alert('Select another road, no record like selected road name');
	}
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

	if (!validateDate(form.datebox2.value))
	{
		alert("End date error: Please select a date in dd/mm/yyyy format");
		form.datebox2.focus();
		return false;
	}

	form.submit();

	return true;	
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
	selroadtype = request.getParameter("SelRoadType");
	RoadDesc = request.getParameter("selRoadDesc");
	String hr="", mi="", temp="";
	int	i=0;
	if(selroadtype==null){
		selroadtype="";
	}
	if(RoadDesc==null)
	{
		RoadDesc="";
	}
	RoadDesc = RoadDesc.toUpperCase();
%>

<p><b><font color="#000000" size="3" face="Arial">ROAD SAFETY - Accident Records on Expressway  
and Arterial Road Report</font></b></p>
<br>
<ul>
  <li><font face="Bookman Old Style" size="2" color="#000000">Select a Road.
  </font></li>
  <li><font face="Bookman Old Style" size="2" color="#000000">Select Date.
  <!--, and
    time for the starting and ending period.--></font></li>
  <li><font face="Bookman Old Style" size="2" color="#000000">Click Submit button 
  to confirm.</font> </li>
</ul>
<br>
<div align="center">
  <center>
  <form name="CtStnCfgFrm" method="POST" action="<%=D00003rs%>DispatchRDSEU2.jsp?Sel=4" target="_blank">
    <table border="1" cellpadding="0" cellspacing="0" width="900" style="border-style:1px ridge GRAY">
      <tr>
      <td width="100%" align="center" colspan="2" bgcolor="#F2F2F2" height="30"><font color="#6600CC"><b>Select&nbsp;</b>
      <% if(selroadtype==null || selroadtype.equals("") || selroadtype.equals("0")){ %>
	  	<input type="radio" value="0" name="RoadType" checked disabled>Expressway&nbsp;
	  <%} else {%>
		<input type="radio" value="0" name="RoadType" disabled>Expressway&nbsp;  
	  <%}
	  if(selroadtype.equals("2")){%>
	  	<input type="radio" value="2" name="RoadType" checked disabled>Arterial Road&nbsp;
	  <%}else { %>
	  	<input type="radio" value="2" name="RoadType" disabled>Arterial Road&nbsp;
	  <%}
	  if(selroadtype.equals("4")){%>	
	  	<input type="radio" value="4" name="RoadType" checked disabled>All
	  <%}else{ %>
	  	<input type="radio" value="4" name="RoadType" disabled>All
	  <%} %>		           
      </font></td></tr> 
      <tr>      
        <td width="100%" height="30" valign="middle" bgcolor="#F2F2F2" align="center" colspan=2> <b>
        <font face="Bookman Old Style" size="2" color="#6600CC">Select Road &nbsp; </font></b>        
        <select size="1" width="40%" name="SelRoad">        
         <%	
			String vcode="";String vdesc="";
			String vname="";
			String str="";
			if(selroadtype==null || selroadtype.equals("") || selroadtype.equals("0") || selroadtype.equals("4")){
				str="SELECT EWAY_CODE, EWAY_LAB, DECODE(EWAY_LAB,'TUN','CTE TUNNEL',EWAY_LAB) EWAYNAME FROM EWAY_CONFIG where decode(eway_lab,'TUN','CTE TUNNEL',eway_lab) like '%";
				str=str+RoadDesc;
				str=str+"%' order by 3";
			MYdboBean.setSQLQuery(str);	// prepare sql
			try{
				MYdboBean.makeConnection();												// connect
				if(MYdboBean.checkStatement()){											// create stmt
					if(MYdboBean.RunQuery()){											// exe. query, get rs
						while(MYdboBean.getNextRec()){									// while get net rec
							vcode = MYdboBean.getStrColumn("EWAY_CODE");												
							vname = MYdboBean.getStrColumn("EWAY_LAB");	
							vdesc = MYdboBean.getStrColumn("EWAYNAME");	
							%>
							 <option value="<%=vname%>"><%=vdesc%></option>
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
			}
			if(selroadtype.equals("2") || selroadtype.equals("4")){
				str="SELECT DISTINCT ROADCODE, ROADNAME FROM GIS_CARRIAGEWAY where (CAT='CATB' or CAT='CATC' or CAT='CATD' or CAT='CATE') and upper(roadname) like '%";
				str=str+RoadDesc;
				str=str+"%' order by ROADNAME";
				MYdboBean.setSQLQuery(str);	// prepare sql
				try{
					MYdboBean.makeConnection();												// connect
					if(MYdboBean.checkStatement()){											// create stmt
						if(MYdboBean.RunQuery()){											// exe. query, get rs
							while(MYdboBean.getNextRec()){									// while get net rec
								vcode = MYdboBean.getStrColumn("ROADCODE");												
								vname = MYdboBean.getStrColumn("ROADNAME");																				
								%>
								 <option value="<%=vname%>"><%=vname%></option>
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
			}			
			MYdboBean.takeDown();					
		%>       
      <script> checkLocOptions()</script>
      </select> </td>
      </tr>
      
      <tr>                         	    
        <td width="50%"  height="30" align="center" bgcolor="#F2F2F2">
        <b> <font face="Bookman Old Style" size="2" color="#6600CC">From </font>&nbsp;</b>
        <input type="text" name="datebox1" size="10" maxlength="10" value="dd/mm/yyyy" onFocus="if(this.value == this.defaultValue) this.value = ''">
        <a href="javascript:show_calendar('CtStnCfgFrm.datebox1');" 
         onmouseover="window.status='Date Picker';return true;" onmouseout="window.status='';return true;">
         <img src="<%=IMAGEweb%>show-calendar.gif" width="24" height="22" border="0"></a>
         &nbsp;&nbsp;
        <b> <font face="Bookman Old Style" size="2" color="#6600CC">To </font> &nbsp;</b>
        <input type="text" name="datebox2" size="10" maxlength="10" value="dd/mm/yyyy" onFocus="if(this.value == this.defaultValue) this.value = ''">
        <a href="javascript:show_calendar('CtStnCfgFrm.datebox2');" 
         onmouseover="window.status='Date Picker';return true;" onmouseout="window.status='';return true;">
         <img src="<%=IMAGEweb%>show-calendar.gif" width="24" height="22" border="0"></a>
        </td>
        
        <td width="50%" bgcolor="#F2F2F2"  height="30">
        <p align="center"><b><font face="Bookman Old Style" size="2" color="#6600CC">
        Start&nbsp;<select size="1" name="CBDStartHr">
        <option value="00">00</option>
        <option value="01">01</option>
        <option value="02">02</option>
        <option value="03">03</option>
        <option value="04">04</option>
		<option value="05">05</option>
        <option value="06">06</option>
        <option value="07">07</option>
        <option value="08">08</option>
        <option value="09">09</option>
		<option value="10">10</option>
        <option value="11">11</option>
        <option value="12">12</option>
        <option value="13">13</option>
        <option value="14">14</option>
		<option value="15">15</option>
        <option value="16">16</option>
        <option value="17">17</option>
        <option value="18">18</option>
        <option value="19">19</option>
		<option value="20">20</option>
        <option value="21">21</option>
        <option value="22">22</option>
        <option value="23">23</option>
      </select>&nbsp;Hr&nbsp;<select size="1" name="CBDStartMi">
        <option value="00"> 00</option>
		<option value="05"> 05</option>
		<option value="10"> 10</option>
        <option value="15"> 15</option>
		<option value="20"> 20</option>
		<option value="25"> 25</option>
        <option value="30"> 30</option>
		<option value="35"> 35</option>
		<option value="40"> 40</option>
        <option value="45"> 45</option>
		<option value="50"> 50</option>
		<option value="55"> 55</option>
      </select>&nbsp;Minute&nbsp;&nbsp;&nbsp;&nbsp;
        End&nbsp;<select size="1" name="CBDEndHr">
        <option value="00">00</option>
        <option value="01">01</option>
        <option value="02">02</option>
        <option value="03">03</option>
        <option value="04">04</option>
		<option value="05">05</option>
        <option value="06">06</option>
        <option value="07">07</option>
        <option value="08">08</option>
        <option value="09">09</option>
		<option value="10">10</option>
        <option value="11">11</option>
        <option value="12">12</option>
        <option value="13">13</option>
        <option value="14">14</option>
		<option value="15">15</option>
        <option value="16">16</option>
        <option value="17">17</option>
        <option value="18">18</option>
        <option value="19">19</option>
		<option value="20">20</option>
        <option value="21">21</option>
        <option value="22">22</option>
        <option value="23">23</option>      
        </select>&nbsp;Hr&nbsp;<select size="1" name="CBDEndMi">
        <option value="00"> 00</option>
		<option value="05"> 05</option>
		<option value="10"> 10</option>
        <option value="15"> 15</option>
		<option value="20"> 20</option>
		<option value="25"> 25</option>
        <option value="30"> 30</option>
		<option value="35"> 35</option>
		<option value="40"> 40</option>
        <option value="45"> 45</option>
		<option value="50"> 50</option>
		<option value="55"> 55</option>
      </select>&nbsp;Minute</font></b>
      </td>
      </tr>           
    </center>    
    <center>
      <tr>
        <td width="100%" height="30" align="center" colspan="2" bgcolor="#e8e8e8">
        <p align="center">
        <input type="button" value="Submit" name="B1" onClick="javascript: return validateForm(CtStnCfgFrm);"></p>
        </td>
      </tr>
    </table>
	<input type="hidden" value="<%=selroadtype%>" name="SelRoadType"> 
  </form>
  </center>
</div>
<p>&nbsp;</p>
<div align="center" style="width: 1145; height: 16">
</div>
<p><b><u><font face="Bookman Old Style" size="3" color="#990000">
<a href="<%=D00003rs%>RDSEU703_AccRecordSearchBy.jsp<%= paramStr %>">Back to Accident Records on Expressway and Arterial Road Select by page</a></font></u></b></p>

</body>

</html>
