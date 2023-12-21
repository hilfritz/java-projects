
<%@ include file="../websession.jsp"%>

<%
   if (!sessionUtil.hasFunctionAccess(FunctionTypeCode.REPORT.getKey(), "ITPT-004", rptType, true))
      return;
%>

<%
	String p_road_name="";
	String p_SelCamID="";
	String p_setCamID="";
	String p_datebox1="";
	String p_datebox2="";	
	String p_interval="";	
	String p_CBDStartHr="";
	String p_CBDStartMi="";
	String p_CBDEndHr="";
	String p_CBDEndMi="";	
	
	p_road_name = request.getParameter("SelLoc");
	p_SelCamID=request.getParameter("SelCamID");
	p_datebox1=request.getParameter("datebox1");
	p_datebox2=request.getParameter("datebox2");
	p_interval=request.getParameter("SelInterval");	
	p_CBDStartHr=request.getParameter("CBDStartHr");
	p_CBDStartMi=request.getParameter("CBDStartMi");
	p_CBDEndHr=request.getParameter("CBDEndHr");
	p_CBDEndMi=request.getParameter("CBDEndMi");	
	if(p_road_name == null)
	{
		p_road_name="";
	}
	else
	{
		p_road_name = p_road_name.toUpperCase();
	}
	
	if (p_SelCamID==null)
		p_SelCamID="";	
	if (p_datebox1==null)
		p_datebox1="dd/mm/yyyy";
	if (p_datebox2==null)
		p_datebox2="dd/mm/yyyy";
	if (p_CBDEndMi==null||(p_CBDEndHr!="23"&&p_CBDEndMi.equals("60")))  
		p_CBDEndMi="00";
%>
<html>

<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>i-Transport - Traffic Scan Raw Data Report</title>
<link type="text/css" href="css/jspPages.css" rel="Stylesheet"/>
<%@ include file="../webaddress.jsp"%>
<script language="javascript">
    function setOptNewInterval(clickedRadioBtn){
        checkStartHour(clickedRadioBtn);
        checkEndHour(clickedRadioBtn);
    }

    function getRadioValue(clickedRadioBtn){
        
        if(document.RawDataFrm.SelInterval[3].checked!=true && clickedRadioBtn){
            document.RawDataFrm.CBDEndHr.options.length = 0;
            for(var x = 0; x<25; x++){
                if (x < 10){
                    document.RawDataFrm.CBDEndHr.options[document.RawDataFrm.CBDEndHr.options.length] = new Option('0'+x,'0'+x,false,false);
                }else{
                    document.RawDataFrm.CBDEndHr.options[document.RawDataFrm.CBDEndHr.options.length] = new Option(x,x,false,false);
                }
            }
        }
        
        if(document.RawDataFrm.SelInterval[0].checked==true){
            return 5;
        }else if(document.RawDataFrm.SelInterval[1].checked==true){
            return 15;
        }else if(document.RawDataFrm.SelInterval[2].checked==true){
            return 30;
        }else if(document.RawDataFrm.SelInterval[3].checked==true){
            return 60;
        }
    }

    function checkStartHour(clickedRadioBtn){

        var add = getRadioValue(clickedRadioBtn);

        document.RawDataFrm.CBDStartMi.options.length = 0;
        var x = 0;
        for(x = 0; x<60; x=x+add){
            if (x < 10){
                document.RawDataFrm.CBDStartMi.options[document.RawDataFrm.CBDStartMi.options.length] = new Option('0'+x,'0'+x,false,false);
            }else{
                document.RawDataFrm.CBDStartMi.options[document.RawDataFrm.CBDStartMi.options.length] = new Option(x,x,false,false);
            }
        }
    }

    function checkEndHour(clickedRadioBtn){

        var add = getRadioValue(clickedRadioBtn);

        document.RawDataFrm.CBDEndMi.options.length = 0;
        
        if(document.RawDataFrm.CBDEndHr.value == 24){
            
            document.RawDataFrm.CBDEndMi.options.value = 0;
            document.RawDataFrm.CBDEndMi.value = '00';
            document.RawDataFrm.CBDEndMi.options[document.RawDataFrm.CBDEndMi.options.length] = new Option('00','00',false,false);
            
        }else if(getRadioValue() == 60 && clickedRadioBtn){

            document.RawDataFrm.CBDEndMi.options[document.RawDataFrm.CBDEndMi.options.length] = new Option('00','00',false,false);
            
            document.RawDataFrm.CBDEndHr.options.length = 0;
            for(var x = 1; x<25; x++){
                if (x < 10){
                    document.RawDataFrm.CBDEndHr.options[document.RawDataFrm.CBDEndHr.options.length] = new Option('0'+x,'0'+x,false,false);
                }else{
                    document.RawDataFrm.CBDEndHr.options[document.RawDataFrm.CBDEndHr.options.length] = new Option(x,x,false,false);
                }
            }
            
        }else if(document.RawDataFrm.CBDEndHr.value == 00){

            for(var x = add; x<60; x=x+add){
                if (x < 10){
                    document.RawDataFrm.CBDEndMi.options[document.RawDataFrm.CBDEndMi.options.length] = new Option('0'+x,'0'+x,false,false);
                }else{
                    document.RawDataFrm.CBDEndMi.options[document.RawDataFrm.CBDEndMi.options.length] = new Option(x,x,false,false);
                }
            }
            
        }else{

            for(var x = 0; x<60; x=x+add){
                if (x < 10){
                    document.RawDataFrm.CBDEndMi.options[document.RawDataFrm.CBDEndMi.options.length] = new Option('0'+x,'0'+x,false,false);
                }else{
                    document.RawDataFrm.CBDEndMi.options[document.RawDataFrm.CBDEndMi.options.length] = new Option(x,x,false,false);
                }
            }
                        
        }
    }
    
function popMsg(Msg){
	alert(Msg);
	top.document.location = "<%=ITPTReport%>Template.jsp";
}
function popDisable(){
	alert('Please use the date icon to select a date');
}

function checkLocationOptions()
{
	var selRecord = document.getElementById('SelCamID');

	if( selRecord.options[0] == null)
	{
		document.location="<%=ITPTReport%>TEWG101_TrfScanRawSearchBy.jsp<%= paramStr %>";
		alert('No link found with selected road name');
	}
}

function reloadForm(SelCamID,datebox1,datebox2,CBDStartHr,CBDStartMi,CBDEndHr,CBDEndMi,SelLoc){
	 var inv; 
	 
	 if (document.RawDataFrm.SelInterval[0].checked==true)
		inv="5";
	 else if (document.RawDataFrm.SelInterval[1].checked==true)
		inv="15"; 	
	 else if (document.RawDataFrm.SelInterval[2].checked==true) 
		inv="30"; 	
	 else  
		inv="60";	
		
    document.location = "<%=ITPTReport%>TEWG101_TrfScanRawCfg.jsp<%= paramStr %>&SelCamID="+SelCamID+"&datebox1="+datebox1+"&datebox2="+datebox2+"&CBDStartHr="+CBDStartHr+"&CBDStartMi="+CBDStartMi+"&CBDEndHr="+CBDEndHr+"&CBDEndMi="+CBDEndMi+"&SelInterval="+inv+"&SelLoc="+SelLoc;
} 

function assignValue(){
	var setcam=document.RawDataFrm.Selsetcam.value;
	if ("<%=p_SelCamID%>"==""){
		document.RawDataFrm.SelCamID.value=setcam;
	}
	else{
	 document.RawDataFrm.SelCamID.value="<%=p_SelCamID%>";
	}
	 document.RawDataFrm.datebox1.value="<%=p_datebox1%>";
	 document.RawDataFrm.datebox2.value="<%=p_datebox2%>";		
		
	 <% if (p_CBDStartHr != null) { %>
	   document.RawDataFrm.CBDStartHr.value="<%=p_CBDStartHr%>";
	 <% } %>
	 <% if (p_CBDStartMi != null) { %>
	   document.RawDataFrm.CBDStartMi.value="<%=p_CBDStartMi%>";
	 <% } %>
	 <% if (p_CBDEndHr != null) { %>
	   document.RawDataFrm.CBDEndHr.value="<%=p_CBDEndHr%>";
	 <% } %>
	 <% if (p_CBDEndMi != null) { %>
	   document.RawDataFrm.CBDEndMi.value="<%=p_CBDEndMi%>";
	 <% } %> 
	 
	 if ("<%=p_interval%>"=="5")    
		document.RawDataFrm.SelInterval[0].checked=true; 
	 else if ("<%=p_interval%>"=="15") 
		document.RawDataFrm.SelInterval[1].checked=true;  
	 else if ("<%=p_interval%>"=="30") 
		document.RawDataFrm.SelInterval[2].checked=true; 
	 else if ("<%=p_interval%>"=="60") 
		document.RawDataFrm.SelInterval[3].checked=true; 
	 else {
	 	document.RawDataFrm.SelInterval[0].checked=true; 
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
        <p><b><font color="#000000" size="3" face="Arial">Traffic Scan Raw Traffic Data Report</font></b></p>
        <br>
        <table>
            <tr>
                <td align="left">
                <ol>
                    <font face="Bookman Old Style" size="2" color="#000000"><li>Select a gantry ID from the drop down list</li></font>
                    <font face="Bookman Old Style" size="2" color="#000000"><li>Select a date, time, interval</li></font>
                    <font face="Bookman Old Style" size="2" color="#000000"><li>Choose types</li></font>
                    <font face="Bookman Old Style" size="2" color="#000000"><li>Click Submit button to confirm.</li></font>
                </ol>
                </td>
            </tr>
        </table>
        <br>
    </div>

<form name="RawDataFrm" method="POST" action="DispatchITP2.jsp?Sel=4" target="_self">
<div align="center">

<table border="1" cellpadding="0" cellspacing="0" width="900" style="border-style:1px ridge GRAY">
 
  <tr>
    <td width="100%" height="30" colspan="2" align="center" valign="middle" bgcolor="#F2F2F2" align="center"><b>
	<font face="Bookman Old Style" size="2" color="#2e4057">Link ID </font> &nbsp;</b>
      <select size="1" name="SelCamID">
          
		  <%	
			String eqtid="";
		  	String loc="";
			String sql="";int lncnt=0;
                        
                        if (p_road_name==""){
                            sql = "SELECT link_id, roadname from gis_carriageway where roadname ORDER BY link_id";
                        }else{
                            sql = "SELECT link_id, roadname from gis_carriageway where roadname like '%";
                                    sql = sql+p_road_name;
                                    sql = sql+"%' ORDER BY link_id";
                        }
                        
            

			MYdboBean.setSQLQuery(sql);
			try{
				MYdboBean.makeConnection();												
				if(MYdboBean.checkStatement()){											
					if(MYdboBean.RunQuery()){											
						while(MYdboBean.getNextRec()){	
							eqtid = MYdboBean.getStrColumn("link_id");
							loc = MYdboBean.getStrColumn("roadname");
							if(lncnt==0){p_setCamID = eqtid+"-"+loc; lncnt=lncnt+1;}	
						%>									
							<option value="<%=eqtid%>-<%=loc%>"><%=eqtid%> - <%=loc%></option>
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
		<!--<script>checkLocationOptions()</scrip>-->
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
        </select>&nbsp;Hr&nbsp;<select size="1" name="CBDEndMi" >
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
  
  <tr>
      <td width="100%" align="center" bgcolor="#F2F2F2" height="30" colspan="2">
	  <font face="Bookman Old Style" size="2" color="#2e4057"><b>Interval&nbsp;</b>
	  <input type="radio" value="5" onclick="setOptNewInterval(true)" name="SelInterval" checked>5 mins&nbsp;
	  <input type="radio" value="15" onclick="setOptNewInterval(true)" name="SelInterval" >15 mins&nbsp;
	  <input type="radio" value="30" onclick="setOptNewInterval(true)" name="SelInterval" >30 mins&nbsp;
      <input type="radio" value="60" onclick="setOptNewInterval(true)" name="SelInterval">1 hour</font></td>
  </tr>

</table>
      
    <p align="center">
        <input type="button" value="Submit" name="B1" id="jButton" tabindex="3" onClick="javascript: return validateForm(RawDataFrm);" >
    </p>
    
</div>
<input type="hidden" name="SelLoc" value="<%=p_road_name%>">
<input type="hidden" name="Selsetcam" value="<%=p_setCamID%>">
</form>

<script>assignValue()</script>
</body>

</html>
