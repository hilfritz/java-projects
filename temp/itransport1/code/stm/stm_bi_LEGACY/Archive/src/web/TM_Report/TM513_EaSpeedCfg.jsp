
<%@ include file="websession.jsp"%>

<%
   if (!sessionUtil.hasFunctionAccess(FunctionTypeCode.REPORT.getKey(), "TM-006", rptType, true))
      return;
%>
<%
	String p_setroad="";
	String p_selroad="";
	String p_datebox1="";
	String p_datebox2="";	
	String roadName="";
	String locCode="";
	String p_interval="";	
	String p_SelMonday="";  
	String p_SelTuesday="";  
	String p_SelWednesday="";  
	String p_SelThursday="";  
	String p_SelFriday="";  
	String p_SelSaturday="";  
	String p_SelSunday="";  
	String p_SelPubDay="";  
	String p_SelFusion15="";  
	String p_SelFusion85=""; 
	String p_SelFusionAVG=""; 
	String p_SelRepType="";
	String p_SelIncident="";
	String p_CBDStartHr="";
	String p_CBDStartMi="";
	String p_CBDEndHr="";
	String p_CBDEndMi="";	
	String p_SelIntervalType="";	
	
	p_selroad=request.getParameter("SelRoad");
	p_datebox1=request.getParameter("datebox1");
	p_datebox2=request.getParameter("datebox2");
	p_interval=request.getParameter("SelInterval");
	p_SelMonday=request.getParameter("SelMonday");	
	p_SelTuesday=request.getParameter("SelTuesday");	
	p_SelWednesday=request.getParameter("SelWednesday");	
	p_SelThursday=request.getParameter("SelThursday");	
	p_SelFriday=request.getParameter("SelFriday");	
	p_SelSaturday=request.getParameter("SelSaturday");	
	p_SelSunday=request.getParameter("SelSunday");	
	p_SelPubDay=request.getParameter("SelPubDay");	
	p_SelFusion15=request.getParameter("SelFusion15");	
	p_SelFusion85=request.getParameter("SelFusion85");	
	p_SelFusionAVG=request.getParameter("SelFusionAVG");	
	p_SelRepType=request.getParameter("SelRepType");	
	p_SelIncident=request.getParameter("SelIncident");	
	p_CBDStartHr=request.getParameter("CBDStartHr");
	p_CBDStartMi=request.getParameter("CBDStartMi");
	p_CBDEndHr=request.getParameter("CBDEndHr");
	p_CBDEndMi=request.getParameter("CBDEndMi");	
	p_SelIntervalType=request.getParameter("SelIntervalType");
	
	if (p_selroad==null)
		p_selroad="";	
	if (p_datebox1==null)
		p_datebox1="dd/mm/yyyy";
	if (p_datebox2==null)
		p_datebox2="dd/mm/yyyy";
%>
<html>
<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>Traffic Plan - EMAS Arterial Speed Report</title>
<link type="text/css" href="css/jspPages.css" rel="Stylesheet"/>
<%@ include file="webaddress.jsp"%>

<script language="javascript">
     function setOptNewInterval(clickedRadioBtn){
        checkStartHour(clickedRadioBtn);
        checkEndHour(clickedRadioBtn);
    }

    function getRadioValue(clickedRadioBtn){
        
        if(document.EaSpeedFrm.SelInterval[3].checked!=true && clickedRadioBtn){
            document.EaSpeedFrm.CBDEndHr.options.length = 0;
            for(var x = 0; x<25; x++){
                if (x < 10){
                    document.EaSpeedFrm.CBDEndHr.options[document.EaSpeedFrm.CBDEndHr.options.length] = new Option('0'+x,'0'+x,false,false);
                }else{
                    document.EaSpeedFrm.CBDEndHr.options[document.EaSpeedFrm.CBDEndHr.options.length] = new Option(x,x,false,false);
                }
            }
        }
        
        if(document.EaSpeedFrm.SelInterval[0].checked==true){
            return 5;
        }else if(document.EaSpeedFrm.SelInterval[1].checked==true){
            return 15;
        }else if(document.EaSpeedFrm.SelInterval[2].checked==true){
            return 30;
        }else if(document.EaSpeedFrm.SelInterval[3].checked==true){
            return 60;
        }
    }

    function checkStartHour(clickedRadioBtn){

        var add = getRadioValue(clickedRadioBtn);

        document.EaSpeedFrm.CBDStartMi.options.length = 0;
        var x = 0;
        for(x = 0; x<60; x=x+add){
            if (x < 10){
                document.EaSpeedFrm.CBDStartMi.options[document.EaSpeedFrm.CBDStartMi.options.length] = new Option('0'+x,'0'+x,false,false);
            }else{
                document.EaSpeedFrm.CBDStartMi.options[document.EaSpeedFrm.CBDStartMi.options.length] = new Option(x,x,false,false);
            }
        }
    }

    function checkEndHour(clickedRadioBtn){

        var add = getRadioValue(clickedRadioBtn);

        document.EaSpeedFrm.CBDEndMi.options.length = 0;
        
        if(document.EaSpeedFrm.CBDEndHr.value == 24){
            
            document.EaSpeedFrm.CBDEndMi.options.value = 0;
            document.EaSpeedFrm.CBDEndMi.value = '00';
            document.EaSpeedFrm.CBDEndMi.options[document.EaSpeedFrm.CBDEndMi.options.length] = new Option('00','00',false,false);
            
        }else if(getRadioValue() == 60 && clickedRadioBtn){

            document.EaSpeedFrm.CBDEndMi.options[document.EaSpeedFrm.CBDEndMi.options.length] = new Option('00','00',false,false);
            
            document.EaSpeedFrm.CBDEndHr.options.length = 0;
            for(var x = 1; x<25; x++){
                if (x < 10){
                    document.EaSpeedFrm.CBDEndHr.options[document.EaSpeedFrm.CBDEndHr.options.length] = new Option('0'+x,'0'+x,false,false);
                }else{
                    document.EaSpeedFrm.CBDEndHr.options[document.EaSpeedFrm.CBDEndHr.options.length] = new Option(x,x,false,false);
                }
            }
            
        }else if(document.EaSpeedFrm.CBDEndHr.value == 00){

            for(var x = add; x<60; x=x+add){
                if (x < 10){
                    document.EaSpeedFrm.CBDEndMi.options[document.EaSpeedFrm.CBDEndMi.options.length] = new Option('0'+x,'0'+x,false,false);
                }else{
                    document.EaSpeedFrm.CBDEndMi.options[document.EaSpeedFrm.CBDEndMi.options.length] = new Option(x,x,false,false);
                }
            }
            
        }else{

            for(var x = 0; x<60; x=x+add){
                if (x < 10){
                    document.EaSpeedFrm.CBDEndMi.options[document.EaSpeedFrm.CBDEndMi.options.length] = new Option('0'+x,'0'+x,false,false);
                }else{
                    document.EaSpeedFrm.CBDEndMi.options[document.EaSpeedFrm.CBDEndMi.options.length] = new Option(x,x,false,false);
                }
            }
                        
        }
    }

    function popMsg(Msg){
            alert(Msg);
            top.document.location = "<%=STATweb%>Template.jsp";
    }
    function popDisable(){
            alert('Please use the date icon to select a date');
    }

    function reloadForm(SelRoad,datebox1,datebox2,CBDStartHr,CBDStartMi,CBDEndHr,CBDEndMi){
            var inv; var invtype;
            var mon;var tue;var wed;var thu;var fri;var sat;var sun;var pub;
            var lane;var fus15; var fus85; var fusavg;var ir;

            if (document.EaSpeedFrm.SelInterval[0].checked==true)
                    inv="5";
            else if (document.EaSpeedFrm.SelInterval[1].checked==true)
                    inv="15"; 	
            else if (document.EaSpeedFrm.SelInterval[2].checked==true) 
                    inv="30"; 	
            else  
                    inv="60";	

            if (document.EaSpeedFrm.SelIntervalType[0].checked==true)
                    invtype="1";
            else if (document.EaSpeedFrm.SelIntervalType[1].checked==true)
                    invtype="2"; 		

            if (document.EaSpeedFrm.SelMonday.checked==true)  
                    mon="1";
            else 
                    mon="0";
            if (document.EaSpeedFrm.SelTuesday.checked==true)  
                    tue="1";
            else 
                    tue="0";
            if (document.EaSpeedFrm.SelWednesday.checked==true)  
                    wed="1";
            else 
                    wed="0";
            if (document.EaSpeedFrm.SelThursday.checked==true)  
                    thu="1";
            else 
                    thu="0";
            if (document.EaSpeedFrm.SelFriday.checked==true)  
                    fri="1";
            else 
                    fri="0";
            if (document.EaSpeedFrm.SelSaturday.checked==true)  
                    sat="1";
            else 
                    sat="0";
            if (document.EaSpeedFrm.SelSunday.checked==true)  
                    sun="1";
            else 
                    sun="0";
            if (document.EaSpeedFrm.SelPubDay.checked==true)  
                    pub="1";
            else 
                    pub="0";

            if (document.EaSpeedFrm.SelFusion15.checked==true)  
                    fus15="15";
            else 
                    fus15="";
            if (document.EaSpeedFrm.SelFusion85.checked==true)  
                    fus85="85";
            else 
                    fus85="";
            if (document.EaSpeedFrm.SelFusionAVG.checked==true)  
                    fusavg="AVG";
            else 
                    fusavg="";

            if (document.EaSpeedFrm.SelRepType[0].checked==true)
                    lane="ALL";
            else   
                    lane="ONE"; 

            if (document.EaSpeedFrm.SelIncident.checked==true)  
                    ir="1";
            else 
                    ir="";				

        document.location = "<%=STATweb%>TM513_EaSpeedCfg.jsp<%= paramStr %>&SelRoad="+SelRoad+"&datebox1="+datebox1+"&datebox2="+datebox2+"&CBDStartHr="+CBDStartHr+"&CBDStartMi="+CBDStartMi+"&CBDEndHr="+CBDEndHr+"&CBDEndMi="+CBDEndMi+"&SelInterval="+inv+"&SelMonday="+mon+"&SelTuesday="+tue+"&SelWednesday="+wed+"&SelThursday="+thu+"&SelFriday="+fri+"&SelSaturday="+sat+"&SelSunday="+sun+"&SelPubDay="+pub+"&SelFusion15="+fus15+"&SelFusion85="+fus85+"&SelFusionAVG="+fusavg+"&SelRepType="+lane+"&SelIncident="+ir+"&SelIntervalType="+invtype;
    } 

    function assignValue(){
            var setea=document.EaSpeedFrm.Selsetea.value;
            if ("<%=p_selroad%>"==""){
                    document.EaSpeedFrm.SelRoad.value=setea;
            }
            else{
            document.EaSpeedFrm.SelRoad.value="<%=p_selroad%>";
            }
            document.EaSpeedFrm.datebox1.value="<%=p_datebox1%>";
            document.EaSpeedFrm.datebox2.value="<%=p_datebox2%>";

            if ("<%=p_SelMonday%>"=="1") 
                    document.EaSpeedFrm.SelMonday.checked=true;
            else 
                    document.EaSpeedFrm.SelMonday.checked=false;
            if ("<%=p_SelTuesday%>"=="1") 
                    document.EaSpeedFrm.SelTuesday.checked=true;
            else 
                    document.EaSpeedFrm.SelTuesday.checked=false;
            if ("<%=p_SelWednesday%>"=="1") 
                    document.EaSpeedFrm.SelWednesday.checked=true;
            else 
                    document.EaSpeedFrm.SelWednesday.checked=false;
            if ("<%=p_SelThursday%>"=="1") 
                    document.EaSpeedFrm.SelThursday.checked=true;
            else 
                    document.EaSpeedFrm.SelThursday.checked=false;
            if ("<%=p_SelFriday%>"=="1") 
                    document.EaSpeedFrm.SelFriday.checked=true;
            else 
                    document.EaSpeedFrm.SelFriday.checked=false;
            if ("<%=p_SelSaturday%>"=="1") 
                    document.EaSpeedFrm.SelSaturday.checked=true;
            else 
                    document.EaSpeedFrm.SelSaturday.checked=false;
            if ("<%=p_SelSunday%>"=="1") 
                    document.EaSpeedFrm.SelSunday.checked=true;
            else 
                    document.EaSpeedFrm.SelSunday.checked=false;
            if ("<%=p_SelPubDay%>"=="1") 
                    document.EaSpeedFrm.SelPubDay.checked=true;
            else 
                    document.EaSpeedFrm.SelPubDay.checked=false;

            if ("<%=p_SelFusion15%>"=="15") 
                    document.EaSpeedFrm.SelFusion15.checked=true;
            else 
                    document.EaSpeedFrm.SelFusion15.checked=false;	
            if ("<%=p_SelFusion85%>"=="85") 
                    document.EaSpeedFrm.SelFusion85.checked=true;
            else 
                    document.EaSpeedFrm.SelFusion85.checked=false;	
            if ("<%=p_SelFusionAVG%>"=="AVG") 
                    document.EaSpeedFrm.SelFusionAVG.checked=true;
            else 
                    document.EaSpeedFrm.SelFusionAVG.checked=false;			

            if ("<%=p_SelRepType%>"=="ALL")    
                    document.EaSpeedFrm.SelRepType[0].checked=true; 
            else if ("<%=p_SelRepType%>"=="ONE")      
                    document.EaSpeedFrm.SelRepType[1].checked=true;
            else 
                    document.EaSpeedFrm.SelRepType[0].checked=true; 		

            if ("<%=p_SelIncident%>"=="1") 
                    document.EaSpeedFrm.SelIncident.checked=true;
            else 
                    document.EaSpeedFrm.SelIncident.checked=false;	

            <% if (p_CBDStartHr != null) { %>
            document.EaSpeedFrm.CBDStartHr.value="<%=p_CBDStartHr%>";
            <% } %>
            <% if (p_CBDStartMi != null) { %>
            document.EaSpeedFrm.CBDStartMi.value="<%=p_CBDStartMi%>";
            <% } %>
            <% if (p_CBDEndHr != null) { %>
            document.EaSpeedFrm.CBDEndHr.value="<%=p_CBDEndHr%>";
            <% } %>
            <% if (p_CBDEndMi != null) { %>
            document.EaSpeedFrm.CBDEndMi.value="<%=p_CBDEndMi%>";
            <% } %>

            if ("<%=p_SelIntervalType%>"=="1")    
                    document.EaSpeedFrm.SelIntervalType[0].checked=true; 
            else if ("<%=p_SelIntervalType%>"=="2") 
                    document.EaSpeedFrm.SelIntervalType[1].checked=true;  

            if ("<%=p_interval%>"=="5")    
                    document.EaSpeedFrm.SelInterval[0].checked=true; 
            else if ("<%=p_interval%>"=="15") 
                    document.EaSpeedFrm.SelInterval[1].checked=true;  
            else if ("<%=p_interval%>"=="30") 
                    document.EaSpeedFrm.SelInterval[2].checked=true; 
            else if ("<%=p_interval%>"=="60") 
                    document.EaSpeedFrm.SelInterval[3].checked=true; 
            else {
                    document.EaSpeedFrm.SelInterval[0].checked=true; 
                    document.EaSpeedFrm.SelMonday.checked=true;
                    document.EaSpeedFrm.SelTuesday.checked=true;
                    document.EaSpeedFrm.SelWednesday.checked=true;
                    document.EaSpeedFrm.SelThursday.checked=true;
                    document.EaSpeedFrm.SelFriday.checked=true;
                    document.EaSpeedFrm.SelIntervalType[0].checked=true;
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
        <p><b><font color="#000000" size="3" face="Arial">EMAS Arterial Speed Report</font></b></p>
        <br>
        <table>
            <tr>
                <td align="left">
                <ol>
                    <font face="Bookman Old Style" size="2" color="#000000"><li>Select a detection camera ID from the drop down list</li></font>
                    <font face="Bookman Old Style" size="2" color="#000000"><li>Select a date, time, day, interval</li></font>
                    <font face="Bookman Old Style" size="2" color="#000000"><li>Choose to include public holiday/incident records</li></font>
                    <font face="Bookman Old Style" size="2" color="#000000"><li>Choose report type and fusion method</li></font>
                    <font face="Bookman Old Style" size="2" color="#000000"><li>Click Submit button to confirm.</li></font>
                </ol>
                </td>
            </tr>
        </table>
        <br>
    </div>

    <div align="center">
        
<form name="EaSpeedFrm" method="POST" action="DispatchTML2.jsp?Sel=13" target="_self">

<table border="1" cellpadding="0" cellspacing="0" width="80%" style="border-style:1px ridge GRAY"> 
      <tr>      
        <td width="100%" height="30" colspan="2" valign="middle" bgcolor="#F2F2F2" align="center"> <b>
        <font face="Bookman Old Style" size="2" color="#2e4057">Select Road &nbsp; </font></b>        
        <select size="1" width="40%" name="SelRoad" onchange="javascript:reloadForm(SelRoad.value,datebox1.value,datebox2.value,CBDStartHr.value,CBDStartMi.value,CBDEndHr.value,CBDEndMi.value);">        
         <%		
			String vcode="";
			String vname="";
			String str2="";int lncnt=0;
			str2 = "select distinct(case when instrb(substr(a.location_description,instrb(location_description,'(',1,1)) ,',',1,1) = 0 ";
			str2 = str2 + "or instrb(a.location_description,'(',1,1) = 0 then substr(a.location_description,1) else  ";
			str2 = str2 + "rtrim(substr(a.location_description,1,instrb(a.location_description,'(',1,1)+";
			str2 = str2 + "(instrb(substr(a.location_description,instrb(a.location_description,'(',1,1)) ,',',1,1)-2)))||')' end) loc  ";
			str2 = str2 + "from eac_equipment a, GIS_EA_FELS_ATTR b where a.eqpt_code = b.eqt_id and b.eqt_type = 'det' order by 1";
			
			MYdboBean.setSQLQuery(str2);
			try{
				MYdboBean.makeConnection();												// connect
				if(MYdboBean.checkStatement()){											// create stmt
					if(MYdboBean.RunQuery()){											// exe. query, get rs
						while(MYdboBean.getNextRec()){									// while get net rec
							//vcode = MYdboBean.getStrColumn("EAC_ID");		
							vcode = MYdboBean.getStrColumn("loc");								
							//vname = MYdboBean.getStrColumn("EAC_DESC");	
							if(lncnt==0){p_setroad = vcode; lncnt=lncnt+1;}	
							%>
							<option value="<%=vcode%>"><%=vcode%></option>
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
      </select> </td>
      </tr>   
  <tr>
    <td width="100%" height="30"  colspan="2" align="center" valign="middle" bgcolor="#F2F2F2" align="center"><b>
	<font face="Bookman Old Style" size="2" color="#2e4057">Equipment ID </font> &nbsp;</b>
      <select size="1" name="SelCamID">
          
		  <%	
			String eqtid="";
		  	String loc="";
			String sql="";
			if(p_setroad==null){p_setroad="";}
			String locDesc= (request.getParameter("SelRoad") != null) ? request.getParameter("SelRoad") : p_setroad;	
			
            //sql="SELECT EQPT_CODE, LOCATION_DESCRIPTION from EAC_EQUIPMENT where EQPT_TYP='DET' ORDER BY EQPT_CODE";
            //sql = "SELECT EQT_ID, LOC_DESC from GIS_EA_FELS_ATTR where EQT_TYPE='det' ORDER BY EQT_ID";
			sql = "SELECT a.EQT_ID, b.location_description LOC_DESC from GIS_EA_FELS_ATTR a, eac_equipment b where a.eqt_id = b.eqpt_code and  ";
			sql = sql + " a.eqt_type= 'det' and b.location_description like '%" + ((locDesc.trim().length()>0)?locDesc.substring(1,locDesc.length()-1):"@@@@@@@@@@")+ "%' order by a.eqt_id"; 

			MYdboBean.setSQLQuery(sql);
			try{
				MYdboBean.makeConnection();												
				if(MYdboBean.checkStatement()){											
					if(MYdboBean.RunQuery()){											
						while(MYdboBean.getNextRec()){	
							eqtid = MYdboBean.getStrColumn("EQT_ID");
							loc = MYdboBean.getStrColumn("LOC_DESC");
						%>									
							<option value="<%=eqtid%>"><%=eqtid%> - <%=loc%></option>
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
	  <td width="100%" colspan="2" height="30" align="center" bgcolor="#F2F2F2" >
	  <font face="Bookman Old Style" size="2" color="#2e4057"><b>Measure Type</b>&nbsp;
		  <input type="radio" value="1" name="SelIntervalType" checked>1 mins&nbsp;
		  <input type="radio" value="2" name="SelIntervalType" >5 mins&nbsp;</font>
	  </td>
  </tr>
  <tr>
  	<td width="50%" height="30" align="center" bgcolor="#F2F2F2" >
        <b> <font face="Bookman Old Style" size="2" color="#2e4057">From </font> &nbsp;</b>
        <input type="text" id="jDatepicker" name="datebox1" size="10" maxlength="10" value="dd/mm/yyyy" 
               onchange="diffStartDate(dateStartInMonths(datebox1.value),datebox1.value,datebox2.value, document.EaSpeedFrm.datebox1,'a month')">

		&nbsp;&nbsp;&nbsp;&nbsp;
        <b> <font face="Bookman Old Style" size="2" color="#2e4057">To </font> &nbsp;</b>
        <input type="text" id="jDatepicker2" name="datebox2" size="10" maxlength="10" value="dd/mm/yyyy" 
               onchange="diffEndDate(dateEndInMonths(datebox1.value),datebox1.value,datebox2.value, document.EaSpeedFrm.datebox2,'a month')">

    </td>
    <td width="50%" bgcolor="#F2F2F2" height="30">
        <p align="center"><b><font face="Bookman Old Style" size="2" color="#2e4057">
            Start&nbsp;<select size="1" name="CBDStartHr" onchange="checkStartHour(false)">
                <% 
                    for(int i = 0; i<24; i++){
                        if((i == 0) || (i <= 9)){
                %>
                            <option value="0<%=i%>">0<%=i%></option>
                <%       
                        }else if(i > 9){
                %>
                            <option value="<%=i%>"><%=i%></option>
                <%   
                        }
                    }
                %>
      </select>&nbsp;Hr&nbsp;<select size="1" name="CBDStartMi">
                <% 
                    for(int i = 0; i<60; i=i+5){
                        if((i == 0) || (i <= 9)){
                %>
                            <option value="0<%=i%>">0<%=i%></option>
                <%       
                        }else if(i > 9){
                %>
                            <option value="<%=i%>"><%=i%></option>
                <%   
                        }
                    }
                %>
      </select>&nbsp;Minute&nbsp;&nbsp;&nbsp;&nbsp;
            End&nbsp;<select size="1" name="CBDEndHr" onchange="checkEndHour(false)">
                <% 
                    for(int i = 0; i<25; i++){
                        if((i == 0) || (i <= 9)){
                %>
                            <option value="0<%=i%>">0<%=i%></option>
                <%       
                        }else if(i > 9){
                %>
                            <option value="<%=i%>"><%=i%></option>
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
  <tr> 
    <td width="100%" colspan="2" align="center" bgcolor="#F2F2F2" height="30">
	<font face="Bookman Old Style" size="2" color="#2e4057"><b>Days&nbsp;</b>
      <input type="checkbox" name="SelMonday" value="1" checked>Monday&nbsp;
      <input type="checkbox" name="SelTuesday" value="1" checked>Tuesday&nbsp;
      <input type="checkbox" name="SelWednesday" value="1" checked>Wednesday&nbsp;
      <input type="checkbox" name="SelThursday" value="1" checked>Thursday&nbsp;
      <input type="checkbox" name="SelFriday" value="1" checked>Friday&nbsp;   
      <input type="checkbox" name="SelSaturday" value="1" >Saturday&nbsp;
      <input type="checkbox" name="SelSunday" value="1">Sunday&nbsp;
      <input type="checkbox" name="SelPubDay" value="1">Public Holiday
    </font></td>
  </tr> 
  <tr>
      <td width="50%" align="center" bgcolor="#F2F2F2" height="30">
	  <font face="Bookman Old Style" size="2" color="#2e4057"><b>Interval&nbsp;</b>
	  <input type="radio" value="5" onclick="setOptNewInterval(true)" name="SelInterval" checked>5 mins&nbsp;
	  <input type="radio" value="15" onclick="setOptNewInterval(true)" name="SelInterval" >15 mins&nbsp;
	  <input type="radio" value="30" onclick="setOptNewInterval(true)" name="SelInterval" >30 mins&nbsp;
      <input type="radio" value="60" onclick="setOptNewInterval(true)" name="SelInterval">1 hour</font></td>

      <td width="50%" align="center" bgcolor="#F2F2F2" height="30">
	  <font face="Bookman Old Style" size="2" color="#2e4057"><b>Fusion&nbsp;</b>
	  <input type="checkbox" value="15" name="SelFusion15" >15th Percentile&nbsp;
	  <input type="checkbox" value="85" name="SelFusion85" >85th Percentile&nbsp;
	  <input type="checkbox" value="AVG" name="SelFusionAVG" checked>Average
	  </font>
      </td>	  
  </tr>
  <tr>
     <td width="50%" align="center" bgcolor="#F2F2F2" height="30">
	  <font face="Bookman Old Style" size="2" color="#2e4057"><b>Lane by&nbsp;</b>
	  <input type="radio" value="ALL" name="SelRepType" checked>All lanes&nbsp;
	  <input type="radio" value="ONE" name="SelRepType" >Lane by lane
	  </font></td>
     <td width="50%" align="center" bgcolor="#F2F2F2" height="30">
	  <font face="Bookman Old Style" size="2" color="#2e4057"><b>Show&nbsp;</b>
      <input type="checkbox" name="SelIncident" value="1">Incident records      
    </font></td>     
  </tr>

</table>
    <p align="center">
        <input type="button" value="Submit" id="jButton" tabindex="3" name="B1" onClick="javascript: return validateForm(EaSpeedFrm);">
    </p>
  <input type="hidden" name="Selsetea" value="<%=p_setroad%>">
</form>

</div>

<script>assignValue()</script>
</body>

</html>
