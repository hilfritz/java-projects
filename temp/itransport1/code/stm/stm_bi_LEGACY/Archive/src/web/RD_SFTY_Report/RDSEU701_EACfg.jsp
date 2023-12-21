
<%@ include file="../websession.jsp"%>

<%
   if (!sessionUtil.hasFunctionAccess(FunctionTypeCode.REPORT.getKey(), "RS-003", rptType, true))
     return;
%>
<%	
	String p_selroad="";
	String p_setroad="";
	String p_datebox1="";
	String p_datebox2="";	
	String p_interval="";	
	String roadName="";
	String locCode="";
	String p_CBDStartHr="";
	String p_CBDStartMi="";
	String p_CBDEndHr="";
	String p_CBDEndMi="";
			
	p_selroad=request.getParameter("SelRoad");
	p_datebox1=request.getParameter("datebox1");
	p_datebox2=request.getParameter("datebox2");
	p_interval=request.getParameter("SelInterval");
	p_CBDStartHr=request.getParameter("CBDStartHr");
	p_CBDStartMi=request.getParameter("CBDStartMi");
	p_CBDEndHr=request.getParameter("CBDEndHr");
	p_CBDEndMi=request.getParameter("CBDEndMi");
	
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
        <meta name="GENERATOR" content="Microsoft FrontPage 5.0">
        <meta name="ProgId" content="FrontPage.Editor.Document">
        <title>Road Safety Eng - EMAS Arterial Configuration</title>
        <link type="text/css" href="../css/jspPages.css" rel="Stylesheet"/>
        <%@ include file="../webaddress.jsp"%> 
    </head>
    
    <script language="javascript">
    function setOptNewInterval(){
        checkStartHour();
        checkEndHour();
    }

    function getRadioValue(){
        if(document.CtStnCfgFrm.SelInterval[0].checked==true){
            return 5;
        }else if(document.CtStnCfgFrm.SelInterval[1].checked==true){
            return 15;
        }else if(document.CtStnCfgFrm.SelInterval[2].checked==true){
            return 30;
        }
    }

    function checkStartHour(){

        var add = getRadioValue();

        document.CtStnCfgFrm.CBDStartMi.options.length = 0;
        var x = 0;
        for(x = 0; x<60; x=x+add){
            if (x < 10){
                document.CtStnCfgFrm.CBDStartMi.options[document.CtStnCfgFrm.CBDStartMi.options.length] = new Option('0'+x,'0'+x,false,false);
            }else{
                document.CtStnCfgFrm.CBDStartMi.options[document.CtStnCfgFrm.CBDStartMi.options.length] = new Option(x,x,false,false);
            }
        }
    }

    function checkEndHour(){

        var add = getRadioValue();

        if(document.CtStnCfgFrm.CBDEndHr.value == 24){
            document.CtStnCfgFrm.CBDEndMi.options.length = 0;
            document.CtStnCfgFrm.CBDEndMi.options.value = 0;
            document.CtStnCfgFrm.CBDEndMi.value = '00';
            document.CtStnCfgFrm.CBDEndMi.options[document.CtStnCfgFrm.CBDEndMi.options.length] = new Option('00','00',false,false);
        }else if(document.CtStnCfgFrm.CBDEndHr.value == 00){
            document.CtStnCfgFrm.CBDEndMi.options.length = 0;
            var x = 0;
            for(x = add; x<60; x=x+add){
                if (x < 10){
                    document.CtStnCfgFrm.CBDEndMi.options[document.CtStnCfgFrm.CBDEndMi.options.length] = new Option('0'+x,'0'+x,false,false);
                }else{
                    document.CtStnCfgFrm.CBDEndMi.options[document.CtStnCfgFrm.CBDEndMi.options.length] = new Option(x,x,false,false);
                }
            }
        }else{
            document.CtStnCfgFrm.CBDEndMi.options.length = 0;
            var x = 0;
            for(x = 0; x<60; x=x+add){
                if (x < 10){
                    document.CtStnCfgFrm.CBDEndMi.options[document.CtStnCfgFrm.CBDEndMi.options.length] = new Option('0'+x,'0'+x,false,false);
                }else{
                    document.CtStnCfgFrm.CBDEndMi.options[document.CtStnCfgFrm.CBDEndMi.options.length] = new Option(x,x,false,false);
                }
            }
        }
    }
        
        function popDisable(){
                alert('Please use the date icon to select a date');
                //document.location = "<%=D00003rs%>RDSEU701_EACfg.jsp";
        }

        function reloadForm(SelRoad,datebox1,datebox2,CBDStartHr,CBDStartMi,CBDEndHr,CBDEndMi){
                var inv; 

                if (document.CtStnCfgFrm.SelInterval[0].checked==true)
                        inv="5";
                else if (document.CtStnCfgFrm.SelInterval[1].checked==true)
                        inv="15"; 	
                else 
                        inv="30"; 	

                document.location = "<%=D00003rs%>RDSEU701_EACfg.jsp<%= paramStr %>&SelRoad="+SelRoad+"&datebox1="+datebox1+"&datebox2="+datebox2+"&CBDStartHr="+CBDStartHr+"&CBDStartMi="+CBDStartMi+"&CBDEndHr="+CBDEndHr+"&CBDEndMi="+CBDEndMi+"&SelInterval="+inv;
        }        
        function assignValue(){
                var setea = CtStnCfgFrm.Selsetea.value;
                if ("<%=p_selroad%>"=="")
                {
                        document.CtStnCfgFrm.SelRoad.value=setea;
                }
                else{document.CtStnCfgFrm.SelRoad.value="<%=p_selroad%>";}
                document.CtStnCfgFrm.datebox1.value="<%=p_datebox1%>";
                document.CtStnCfgFrm.datebox2.value="<%=p_datebox2%>";

                <% if (p_CBDStartHr != null) { %>
                document.CtStnCfgFrm.CBDStartHr.value="<%=p_CBDStartHr%>";
                <% } %>
                <% if (p_CBDStartMi != null) { %>
                document.CtStnCfgFrm.CBDStartMi.value="<%=p_CBDStartMi%>";
                <% } %>
                <% if (p_CBDEndHr != null) { %>
                document.CtStnCfgFrm.CBDEndHr.value="<%=p_CBDEndHr%>";
                <% } %>
                <% if (p_CBDEndMi != null) { %>
                document.CtStnCfgFrm.CBDEndMi.value="<%=p_CBDEndMi%>";
                <% } %>

                if ("<%=p_interval%>"=="5")    
                        document.CtStnCfgFrm.SelInterval[0].checked=true; 
                else if ("<%=p_interval%>"=="15") 
                        document.CtStnCfgFrm.SelInterval[1].checked=true;  
                else if ("<%=p_interval%>"=="30") 
                        document.CtStnCfgFrm.SelInterval[2].checked=true; 
                else 
                        document.CtStnCfgFrm.SelInterval[0].checked=true; 
        }

        function validateForm(form)
        {
                var equip = form.SelDetId.value;;
            if (equip == null || equip == "")
            {
                        alert("Camera Id cannot be null or blank.");
                        form.SelDetId.focus();
                        return false;
            }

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

                form.submit();

                return true;	
        }
    </script>


    <jsp:useBean id="MYdboBean" scope="page" class="itransport.stm.DboBean"></jsp:useBean>

    <body>

    <%    
            String hr="", mi="", temp="";
            int	i=0;

    %>

    <div id="head1" align="center">
        <br>
        <p><b><font color="#000000" size="3" face="Arial">ROAD SAFETY - EMAS Arterial Counting Station Report</font></b></p>

        <br>
        <table border="0" cellpadding="0" cellspacing="0" >

        <tr>

            <td align="left">
                <ol>
                    <font face="Bookman Old Style" size="2" color="#000000"><li>Select a Road.</li></font>
                    <font face="Bookman Old Style" size="2" color="#000000"><li>Select Camera Id.</li></font>
                    <font face="Bookman Old Style" size="2" color="#000000"><li>Select Date.[Maximum of 1 month]</li></font>
                    <font face="Bookman Old Style" size="2" color="#000000"><li>Select range of time from '0000' to '2400'.</li></font>
                    <font face="Bookman Old Style" size="2" color="#000000"><li>Choose any of the interval.</li></font>
                    <font face="Bookman Old Style" size="2" color="#000000"><li>Click "Submit" button to generate report.</li></font>
                </ol>
            </td>

        </tr>

        </table>

        <br>
    </div>
    
    <div align="center">
    <center>
    <form name="CtStnCfgFrm" method="POST" action="<%=D00003rs%>DispatchRDSEU2.jsp?Sel=3" target="_self">
        <table border="1" cellpadding="0" cellspacing="0" width="900" style="border-style:1px ridge GRAY" bgcolor="#F2F2F2">      
        <tr>      
            <td width="100%" height="30" colspan="2" valign="middle" align="center"> <b>
            <font face="Bookman Old Style" size="2" color="#2e4057">Select Road &nbsp; </font></b>        
            <select size="1" width="40%" name="SelRoad" onchange="javascript:reloadForm(SelRoad.value,datebox1.value,datebox2.value,CBDStartHr.value,CBDStartMi.value,CBDEndHr.value,CBDEndMi.value);">        
            <%		
                            String vcode="";
                            String vname="";
                            String str2="";int lncnt = 0;
                            str2 = "select distinct(case when instrb(substr(a.location_description,instrb(location_description,'(',1,1)) ,',',1,1) = 0 ";
                            str2 = str2 + "or instrb(a.location_description,'(',1,1) = 0 then substr(a.location_description,1) else  ";
                            str2 = str2 + "rtrim(substr(a.location_description,1,instrb(a.location_description,'(',1,1)+";
                            str2 = str2 + "(instrb(substr(a.location_description,instrb(a.location_description,'(',1,1)) ,',',1,1)-2)))||')' end) loc  ";
                            str2 = str2 + "from eac_equipment a, GIS_EA_FELS_ATTR b where a.eqpt_code = b.eqt_id and b.eqt_type = 'det' order by 1";
                            //MYdboBean.setSQLQuery("SELECT EAC_ID, EAC_DESC FROM EAC_CONFIG order by EAC_DESC");	// prepare sql

                            MYdboBean.setSQLQuery(str2);
                            try{
                                    MYdboBean.makeConnection();												// connect
                                    if(MYdboBean.checkStatement()){											// create stmt
                                            if(MYdboBean.RunQuery()){											// exe. query, get rs
                                                    while(MYdboBean.getNextRec()){									// while get net rec
                                                            //vcode = MYdboBean.getStrColumn("EAC_ID");		
                                                            vcode = MYdboBean.getStrColumn("loc");								
                                                            //vname = MYdboBean.getStrColumn("EAC_DESC");	
                                                            if (lncnt == 0){p_setroad = vcode; lncnt =lncnt+1;}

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
            <td width="100%" colspan="2" height="30" align="center" bgcolor="#F2F2F2">
            <b> <font face="Bookman Old Style" size="2" color="#2e4057">Camera Id </font></b> &nbsp;
            <select size="1" width="15%" name="SelDetId" >

            <%	       
                    String eqtId="";
                            String str="";		
                            if(p_setroad==null){p_setroad="";}
                        String locDesc= (request.getParameter("SelRoad") != null) ? request.getParameter("SelRoad") : p_setroad;	
                            roadName = 	locDesc;
                            //str="SELECT EQPT_CODE, LOCATION_DESCRIPTION from EAC_EQUIPMENT where EQPT_TYP='DET' and LOCATION_CODE='"+locCode+"'ORDER BY EQPT_CODE";	
                            //str = "SELECT EQT_ID, LOC_DESC from GIS_EA_FELS_ATTR where EQT_TYPE='det' and EAC_CODE="+locCode+" ORDER BY EQT_ID";
                            str = "SELECT a.EQT_ID, b.location_description LOC_DESC from GIS_EA_FELS_ATTR a, eac_equipment b where a.eqt_id = b.eqpt_code and  ";
                            str = str + " a.eqt_type= 'det' and b.location_description like '%" + ((locDesc.trim().length()>0)?locDesc.substring(1,locDesc.length()-1):"@@@@@@@@@@")+ "%' order by a.eqt_id"; 

                            MYdboBean.setSQLQuery(str);

                            try{
                                    MYdboBean.makeConnection();												// connect
                                    if(MYdboBean.checkStatement()){											// create stmt
                                            if(MYdboBean.RunQuery()){											// exe. query, get rs
                                                    while(MYdboBean.getNextRec()){									// while get net rec
                                                            eqtId = MYdboBean.getStrColumn("EQT_ID");
                                locDesc=MYdboBean.getStrColumn("LOC_DESC");
                                                            %>
                                                            <option value="<%=eqtId%>"><%=eqtId%>-<%=locDesc%></option>
                                                            <%						
                                                    }					
                                            }
                                    }
                            }catch(Exception e){
                                    MYdboBean.takeDown();
                                    %>
                                            <script>popMsg("Database Error!")</script> 
                                    <%
                            }
                            MYdboBean.takeDown();				
            %>             	
        </select> </td>
            </tr> 
        <tr>
            <td width="50%"  height="30" align="center" bgcolor="#F2F2F2">
            <b> <font face="Bookman Old Style" size="2" color="#2e4057">From </font> &nbsp;</b>
            <input type="text" name="datebox1" id="jDatepicker" size="10" maxlength="10" value="dd/mm/yyyy" 
                    onchange="diffStartDate(dateStartInMonths(datebox1.value),datebox1.value,datebox2.value, document.CtStnCfgFrm.datebox1,'a month')">
                    &nbsp;&nbsp;&nbsp;
            <b> <font face="Bookman Old Style" size="2" color="#2e4057">To </font> &nbsp;</b>
            <input type="text" name="datebox2" id="jDatepicker2" size="10" maxlength="10" value="dd/mm/yyyy" 
                    onchange="diffEndDate(dateEndInMonths(datebox1.value),datebox1.value,datebox2.value, document.CtStnCfgFrm.datebox2,'a month')">

            </td>

                    <td width="50%" bgcolor="#F2F2F2"  height="30">
            <p align="center"><b><font face="Bookman Old Style" size="2" color="#2e4057">
            From&nbsp;<select size="1" name="CBDStartHr" onChange="checkStartHour()">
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
            To&nbsp;<select size="1" name="CBDEndHr"  onchange="checkEndHour()">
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
        <tr>
        <td width="100%" align="center" colspan="2" bgcolor="#F2F2F2" height="30">
            <font face="Bookman Old Style" size="2" color="#2e4057"><b>Interval&nbsp;</b>
            <input type="radio" value="5" name="SelInterval" onclick="setOptNewInterval()" checked>5 mins&nbsp;
            <input type="radio" value="15" name="SelInterval" onclick="setOptNewInterval()" >15 mins&nbsp;
            <input type="radio" value="30" name="SelInterval" onclick="setOptNewInterval()" >30 mins</font></td>           
        </tr>         
        </center>    
        <center>
        </table>
        <input type="hidden" name="SelRoadName" value="<%=roadName%>">
            <input type="hidden" name="Selsetea" value="<%=p_setroad%>">
    </form>
    </center>

                    
        <p align="center">
            <input type="submit" value="Submit" name="B1" id="jButton" tabindex="3" onClick="javascript: return validateForm(CtStnCfgFrm);" >
        </p>

    
    <script>assignValue()</script>


    </body>

</html>
