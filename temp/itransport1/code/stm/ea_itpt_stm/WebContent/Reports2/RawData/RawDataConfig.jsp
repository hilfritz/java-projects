
<%@ include file="../../websession.jsp"%>


<%
        String p_setCamID = "", roadName = "", locCode = "", implArea = "";
        
        String p_GetArea = request.getParameter("SetArea");
	String p_interval = request.getParameter("SelInterval");		
	String p_SelDataSpeed=request.getParameter("SelDataSpeed");
	String p_SelDataOcc = request.getParameter("SelDataOcc"); 
	String p_SelDataHeadway = request.getParameter("SelDataHeadway");
	String p_SelDataVol = request.getParameter("SelDataVol");
	String p_SelDataClass = request.getParameter("SelDataClass");
	String p_CBDStartHr = request.getParameter("CBDStartHr");
	String p_CBDStartMi = request.getParameter("CBDStartMi");
	String p_CBDEndHr = request.getParameter("CBDEndHr");
	
        String p_SelCamID = (request.getParameter("SelCamID") == null) ? "" : request.getParameter("SelCamID");
        String p_datebox1 = (request.getParameter("datebox1") == null) ? "" : request.getParameter("datebox1");
	String p_datebox2 = (request.getParameter("datebox2") == null) ? "" : request.getParameter("datebox2");
        String p_CBDEndMi = (request.getParameter("CBDEndMi") == null) ? "" : request.getParameter("CBDEndMi");
	
        if ((p_CBDEndHr!="23"&&p_CBDEndMi.equals("60"))){  
		p_CBDEndMi="00";
        }
        
        if (p_GetArea.equals("CTE")){
            implArea = "CTE";
        }else if (p_GetArea.equals("EA")){
            implArea = "EA";
        }else if (p_GetArea.equals("EMAS")){
            implArea = "EMAS";    
        }else if (p_GetArea.equals("ERP")){
            implArea = "ERP";
        }else if (p_GetArea.equals("FCT")){
            implArea = "FCT";
        }else if (p_GetArea.equals("GLIDE")){
            implArea = "GLIDE";
        }else if (p_GetArea.equals("KPE")){
            implArea = "KPE";
        }else if (p_GetArea.equals("TRFSCAN")){
            implArea = "Traffic Scan";
        }else if (p_GetArea.equals("WVT")){
            implArea = "WVT";
        }
                
%>

<html>
    
    <head>
        <meta http-equiv="Content-Language" content="en-us">
        <meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
        <meta name="GENERATOR" content="Microsoft FrontPage 4.0">
        <meta name="ProgId" content="FrontPage.Editor.Document">
        <title>i-Transport - <%=implArea%> Raw Data Report</title>
        <link type="text/css" href="../../css/jspPages.css" rel="Stylesheet"/>
        <%@ include file="../../webspecifics.jsp"%>
    </head>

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
    
    function reloadForm(SelCamID,datebox1,datebox2,CBDStartHr,CBDStartMi,CBDEndHr,CBDEndMi){
            var inv; 
            var typS,typO,typH,typV,typC;

            if (document.RawDataFrm.SelInterval[0].checked==true)
                    inv="5";
            else if (document.RawDataFrm.SelInterval[1].checked==true)
                    inv="15"; 	
            else if (document.RawDataFrm.SelInterval[2].checked==true) 
                    inv="30"; 	
            else  
                    inv="60";	

            if (document.RawDataFrm.SelDataSpeed.checked==true)
                    typS="S";
            else 
                    typS="-"
            if (document.RawDataFrm.SelDataOcc.checked==true)
                    typO="O";
            else 
                    typO="-";
            if (document.RawDataFrm.SelDataHeadway.checked==true)
                    typH="H";
            else 
                    typH="-";
            if (document.RawDataFrm.SelDataVol.checked==true)
                    typV="V";
            else 
                    typV="-";
            if (document.RawDataFrm.SelDataClass.checked==true)
                    typC="C";
            else 
                    typC="-";

        document.location = "<%=RawDataDir%>TEWG101_CTErawCfg.jsp<%= paramStr %>&SelCamID="+SelCamID+"&datebox1="+datebox1+"&datebox2="+datebox2+"&CBDStartHr="+CBDStartHr+"&CBDStartMi="+CBDStartMi+"&CBDEndHr="+CBDEndHr+"&CBDEndMi="+CBDEndMi+"&SelInterval="+inv+
            "&SelDataSpeed="+typS+"&SelDataOcc="+typO+"&SelDataHeadway="+typH+"&SelDataVol="+typV+"&SelDataClass="+typC;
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

            if ("<%=p_SelDataSpeed%>"=="S") 
                    document.RawDataFrm.SelDataSpeed.checked=true;
            else 
                    document.RawDataFrm.SelDataSpeed.checked=false;
            if ("<%=p_SelDataOcc%>"=="O") 
                    document.RawDataFrm.SelDataOcc.checked=true;
            else 
                    document.RawDataFrm.SelDataOcc.checked=false;		
            if ("<%=p_SelDataHeadway%>"=="H") 
                    document.RawDataFrm.SelDataHeadway.checked=true;
            else 
                    document.RawDataFrm.SelDataHeadway.checked=false;
            if ("<%=p_SelDataVol%>"=="V") 
                    document.RawDataFrm.SelDataVol.checked=true;
            else 
                    document.RawDataFrm.SelDataVol.checked=false;
            if ("<%=p_SelDataClass%>"=="C") 
                    document.RawDataFrm.SelDataClass.checked=true;
            else 
                    document.RawDataFrm.SelDataClass.checked=false;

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

    function validateForm(form)
    {
            var days = 0;
            var daydifference = 0;var answer;
            var d1,d2,m1,m2,y1,y2,str1,str2;

            if (form.datebox1.value == "" || form.datebox1.value == "dd/mm/yyyy")
            {
                    alert("Start date error: Please select a date in dd/mm/yyyy format");
                    form.datebox1.focus();
                    return false;
            }

            if (form.datebox2.value == "" || form.datebox2.value == "dd/mm/yyyy")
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

            if ((form.SelDataSpeed.checked==false) && (form.SelDataOcc.checked==false) && (form.SelDataHeadway.checked==false) && (form.SelDataVol.checked==false)) 
            {
                    alert("Please select at least one type of Speed/Occupancy/Headway/Volume");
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

    <jsp:useBean id="MYdboBean" scope="page" class="itpt.stm.DboBean"></jsp:useBean>

    <body>

        <div align="center">

            <div align="center" style="width: 1024px;">

            <br>
            <p><b><font color="#000000" size="3" face="Arial">CTE Raw Traffic Data Report</font></b></p>
            <br>
            <table>
                <tr>
                    <td align="left">
                    <ol>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Select a detection camera ID from the drop down list.</li></font>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Select a date, time, interval.</li></font>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Choose types.</li></font>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Click "Submit" button to generate report.</li></font>
                    </ol>
                    </td>
                </tr>
            </table>
            <br>


        <form name="RawDataFrm" method="POST" action="<%=RawDataDir%>RepGenRawData.jsp?Sel=8" target="_self">

        <table border="1" cellpadding="0" cellspacing="0" width="900" style="border-style:1px ridge #2e4057">

        <tr>
            <td width="100%" height="30" colspan="2" align="center" valign="middle" align="center">
                <b><font face="Bookman Old Style" size="2" color="#2e4057">Equipment ID </font> &nbsp;</b>
            <select size="1" name="SelCamID">

                        <%	
                                String eqtid="";
                                String loc="";
                                String sql="";int lncnt=0;
                    sql = "SELECT EQT_ID, LOC_DESC from GIS_FELS_TRAFFIC_ATTR a, eway_config b where a.eway_code = b.eway_code and b.eway_lab in('CTE','TUN')  and a.EQT_TYPE='wcs' ORDER BY a.EQT_ID";

                                MYdboBean.setSQLQuery(sql);
                                try{
                                        MYdboBean.makeConnection();												
                                        if(MYdboBean.checkStatement()){											
                                                if(MYdboBean.RunQuery()){											
                                                        while(MYdboBean.getNextRec()){	
                                                                eqtid = MYdboBean.getStrColumn("EQT_ID");
                                                                loc = MYdboBean.getStrColumn("LOC_DESC");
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
                </select>
            </td>
        </tr>
        <tr>
                <td width="50%" height="30" align="center" >
                <b> <font face="Bookman Old Style" size="2" color="#2e4057">From </font> &nbsp;</b>
                <input type="text" id="jDatepicker" name="datebox1" size="10" maxlength="10" value="dd/mm/yyyy" 
                    onchange="diffStartDate(dateStartInMonths(datebox1.value),datebox1.value,datebox2.value, document.RawDataFrm.datebox1,'a month')">
                        &nbsp;&nbsp;&nbsp;&nbsp;
                <b> <font face="Bookman Old Style" size="2" color="#2e4057">To </font> &nbsp;</b>
                <input type="text" id="jDatepicker2" name="datebox2" size="10" maxlength="10" value="dd/mm/yyyy" 
                        onchange="diffEndDate(dateEndInMonths(datebox1.value),datebox1.value,datebox2.value, document.RawDataFrm.datebox2,'a month')">
            </td>
            <td width="50%" height="30">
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
            <td width="100%" align="center" height="30" colspan="2">
                <font face="Bookman Old Style" size="2" color="#2e4057"><b>Interval&nbsp;</b>
                <input type="radio" value="5" onclick="setOptNewInterval(true)" name="SelInterval" checked>5 mins&nbsp;
                <input type="radio" value="15" onclick="setOptNewInterval(true)" name="SelInterval" >15 mins&nbsp;
                <input type="radio" value="30" onclick="setOptNewInterval(true)" name="SelInterval" >30 mins&nbsp;
            <input type="radio" value="60" onclick="setOptNewInterval(true)" name="SelInterval">1 hour</font></td>
        </tr>
        <tr>
            <td width="100%" align="center" height="30" colspan="2">
                <font face="Bookman Old Style" size="2" color="#2e4057"><b>Types&nbsp;</b>
                <input type="checkbox" value="S" name="SelDataSpeed" checked>Speed&nbsp;
                <input type="checkbox" value="O" name="SelDataOcc" checked>Occupancy&nbsp;
                <input type="checkbox" value="H" name="SelDataHeadway" checked>Headway&nbsp;
                <input type="checkbox" value="C" name="SelDataClass" checked>Vehicle classification count&nbsp;
                <input type="checkbox" value="V" name="SelDataVol" checked>Total Vehicle Count&nbsp;
                </font></td>  
        </tr>

        </table>


        <input type="hidden" name="Selsetcam" value="<%=p_setCamID%>">

        </form>

            <p align="center">
                <input type="button" value="Submit" id="jButton" tabindex="3" name="B1" onClick="javascript: return validateForm(RawDataFrm);">
            </p>

        </div>

        </div>
    </body>

</html>
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         