
<%@ include file="../websession.jsp"%>

<%
   if (!sessionUtil.hasFunctionAccess(FunctionTypeCode.REPORT.getKey(), "ITPT-003", rptType, true))
      return;
%>
<html>
<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>i-Transport - GLIDE Raw Data Report</title>
<link type="text/css" href="css/jspPages.css" rel="Stylesheet"/>
<%@ include file="../webaddress.jsp"%>
<script language="javascript">
function popMsg(Msg){
	alert(Msg);
	top.document.location = "<%=ITPTReport%>Template.jsp";
}
function popDisable(){
	alert('Please use the date icon to select a date');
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
	var days = 0;
	var daydifference = 0;var answer;
	var d1,d2,m1,m2,y1,y2,str1,str2;
	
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

	if(form.CBDStartHr.value=="00" && form.CBDStartMi.value=="00" && form.CBDEndHr.value=="00" && form.CBDEndMi.value=="00")
	{
		alert("Time error: Please select a time range");
		form.datebox2.focus();
		return false;	
	}
	
	str1 = form.datebox1.value;
	str2 = form.datebox2.value;
	d1=parseInt(str1.substring(0,2),10);
	m1=parseInt(str1.substring(3,5),10);
	y1=parseInt(str1.substring(6,10),10);
	d2=parseInt(str2.substring(0,2),10);
	m2=parseInt(str2.substring(3,5),10);
	y2=parseInt(str2.substring(6,10),10);
	var fromdate = new Date(y1,m1,d1);
	var todate = new Date(y2,m2,d2);
	daydifference = todate - fromdate;
	days = Math.round(daydifference/(1000*60*60*24));
	
	if(days >= 14)
	{
		answer = confirm('Report generation will take more than 10 minutes. Do you want to proceed?');
		if (!answer){
			return false;
		}
	}
	
	form.submit();

	return true;	
}

</script>
</head>

<jsp:useBean id="MYdboBean" scope="page" class="itransport.stm.DboBean"></jsp:useBean>


<body>

    <div align="center">
        <br>
        <p><b><font color="#000000" size="3" face="Arial">GLIDE Raw Data Report</font></b></p>
        <br>
        <table>
            <tr>
                <td align="left">
                <ol>
                    <font face="Bookman Old Style" size="2" color="#000000"><li>Select a site ID from the drop down list</li></font>
                    <font face="Bookman Old Style" size="2" color="#000000"><li>Select a date, time, interval</li></font>
                    <font face="Bookman Old Style" size="2" color="#000000"><li>Choose types</li></font>
                    <font face="Bookman Old Style" size="2" color="#000000"><li>Click Submit button to confirm.</li></font>
                </ol>
                </td>
            </tr>
        </table>
        <br>
    </div>

<form name="RawDataFrm" method="POST" action="DispatchITP2.jsp?Sel=3" target="_self">
<div align="center">
<table border="1" cellpadding="0" cellspacing="0" width="900" style="border-style:1px ridge GRAY"> 
  <tr>
    <td height="30" colspan="2" align="center" valign="middle" bgcolor="#F2F2F2" align="center">
	<b><font face="Bookman Old Style" size="2" color="#2e4057">Junction (Site ID) </font> &nbsp;</b>
      <select size="1" name="SelCamID" style="width: 650px; margin:5px 0 5px 0; overflow: auto">
          
		  <%	
			String eqtid="";
		  	String loc="";
			String sql="";
                        sql = "select distinct a.SITE_ID, c.loc_desc from GLIDE_ARM_LINK a, gis_glide_site b, gis_intersection c "
                                + "where a.SITE_ID = b.SITE_ID and b.node_id=c.node_id order by a.site_id";

			MYdboBean.setSQLQuery(sql);
			try{
				MYdboBean.makeConnection();												
				if(MYdboBean.checkStatement()){											
					if(MYdboBean.RunQuery()){											
						while(MYdboBean.getNextRec()){	
							eqtid = MYdboBean.getStrColumn("SITE_ID");
							loc = MYdboBean.getStrColumn("LOC_DESC");
						%>									
							<option value="<%=eqtid%>-<%=loc%>"><%=eqtid%> - <%=loc.toString().trim()%></option>
							<!--<option value="<%=eqtid%>"><%=eqtid%></option> -->
						<%
						}
					}
				}
			}catch(Exception e){
				MYdboBean.takeDown();
				%>
				<script>popMsg("error in access database")</script>
				<%
			}
			MYdboBean.takeDown();		
		%>          
        </select>
    </td>
  </tr>
  <tr>
  	<td width="50%" height="30" align="center" bgcolor="#F2F2F2" >
        <b> <font face="Bookman Old Style" size="2" color="#2e4057">From </font> &nbsp;</b>
        <input type="text" id="jDatepicker" name="datebox1" size="10" maxlength="10" value="dd/mm/yyyy" 
               onchange="diffStartDate(dateStartInMonths(datebox1.value),datebox1.value,datebox2.value, document.RawDataFrm.datebox1,'a month')">

		&nbsp;&nbsp;&nbsp;&nbsp;
        <b> <font face="Bookman Old Style" size="2" color="#2e4057">To </font> &nbsp;</b>
        <input type="text" id="jDatepicker2" name="datebox2" size="10" maxlength="10" value="dd/mm/yyyy" 
               onchange="diffEndDate(dateEndInMonths(datebox1.value),datebox1.value,datebox2.value, document.RawDataFrm.datebox2,'a month')">

    </td>
    <td width="50%" bgcolor="#F2F2F2" height="30">
        <p align="center"><b><font face="Bookman Old Style" size="2" color="#2e4057">
        Start&nbsp;<select size="1" name="CBDStartHr" onchange="checkStartHour(false)">
        <% 
            for(int x = 0; x<24; x++){
                if((x == 0) || (x <= 9)){
        %>
                    <option value="0<%=x%>">0<%=x%></option>
        <%       
                }else if(x > 9){
        %>
                    <option value="<%=x%>"><%=x%></option>
        <%   
                }
            }
        %>
      </select>&nbsp;Hr&nbsp;<select size="1" name="CBDStartMi">
        <% 
            for(int x = 0; x<60; x=x+5){
                if((x == 0) || (x <= 9)){
        %>
                    <option value="0<%=x%>">0<%=x%></option>
        <%       
                }else if(x > 9){
        %>
                    <option value="<%=x%>"><%=x%></option>
        <%   
                }
            }
        %>
      </select>&nbsp;Minute&nbsp;&nbsp;&nbsp;&nbsp;
        End&nbsp;<select size="1" name="CBDEndHr" onchange="checkEndHour(false)">
        <% 
            for(int x = 0; x<25; x++){
                if((x == 0) || (x <= 9)){
        %>
                    <option value="0<%=x%>">0<%=x%></option>
        <%       
                }else if(x > 9){
        %>
                    <option value="<%=x%>"><%=x%></option>
        <%   
                }
            }
        %>          
        </select>&nbsp;Hr&nbsp;<select size="1" name="CBDEndMi">
        <% 
            for(int x = 5; x<60; x=x+5){
                if((x == 0) || (x <= 9)){
        %>
                    <option value="0<%=x%>">0<%=x%></option>
        <%       
                }else if(x > 9){
        %>
                    <option value="<%=x%>"><%=x%></option>
        <%   
                }
            }
        %>
      </select>&nbsp;Minute</font></b>
      </td>
  </tr> 
<!--  
  <tr>
      <td width="100%" align="center" bgcolor="#FFFF00" height="30" colspan="2">
	  <font face="Bookman Old Style" size="2" color="#2e4057"><b>Interval&nbsp;</b>
	  <input type="radio" value="5" name="SelInterval" checked>5 mins&nbsp;
	  <input type="radio" value="15" name="SelInterval" >15 mins&nbsp;
	  <input type="radio" value="30" name="SelInterval" >30 mins&nbsp;
      <input type="radio" value="60" name="SelInterval">1 hour</font></td>
  </tr>

  <tr>
      <td width="100%" align="center" bgcolor="#FFFF00" height="30" colspan="2">
	  <font face="Bookman Old Style" size="2" color="#2e4057"><b>Types&nbsp;</b>
	  <input type="radio" value="S" name="SelRepType" checked>Speed&nbsp;
	  <input type="radio" value="O" name="SelRepType" >Occupancy&nbsp;
	  <input type="radio" value="V" name="SelRepType" >Volume&nbsp;
	  </font></td>  
  </tr>
-->

</table>
    <p align="center">
        <input type="button" value="Submit" name="B1" id="jButton" tabindex="3" onClick="javascript: return validateForm(RawDataFrm);" >
    </p>
</div>
</form>

</body>

</html>
