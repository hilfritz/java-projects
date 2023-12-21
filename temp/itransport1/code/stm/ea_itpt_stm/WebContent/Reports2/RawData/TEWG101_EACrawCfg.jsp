
<%@ include file="../../websession.jsp"%>

<%
	String p_setroad="";
	String p_selroad="";
	String p_setCamID="";
	String p_SelCamID="";
	String p_datebox1="";
	String p_datebox2="";	
	String roadName="";
	String locCode="";
	String p_interval="";	
	String p_SelDataSpeed="";
	String p_SelDataOcc="";
	String p_SelDataHeadway="";
	String p_SelDataVol="";
	String p_SelDataClass="";
	String p_SelLaneType="";
	String p_CBDStartHr="";
	String p_CBDStartMi="";
	String p_CBDEndHr="";
	String p_CBDEndMi="";	
	String p_SelIntervalType="";
	String p_chgstatus="";
	
	p_selroad=request.getParameter("SelRoad");
	p_SelCamID=request.getParameter("SelCamID");
	p_datebox1=request.getParameter("datebox1");
	p_datebox2=request.getParameter("datebox2");
	p_interval=request.getParameter("SelInterval");	
	p_SelDataSpeed=request.getParameter("SelDataSpeed");
	p_SelDataOcc=request.getParameter("SelDataOcc");
	p_SelDataHeadway=request.getParameter("SelDataHeadway");	
	p_SelDataVol=request.getParameter("SelDataVol");	
	p_SelDataClass=request.getParameter("SelDataClass");	
	p_SelLaneType=request.getParameter("SelLaneType");	
	p_CBDStartHr=request.getParameter("CBDStartHr");
	p_CBDStartMi=request.getParameter("CBDStartMi");
	p_CBDEndHr=request.getParameter("CBDEndHr");
	p_CBDEndMi=request.getParameter("CBDEndMi");	
	p_SelIntervalType=request.getParameter("SelIntervalType");
	p_chgstatus=request.getParameter("chgstatus");
	
	if (p_selroad==null)
		p_selroad="";	
	if (p_SelCamID==null)
		p_SelCamID="";
	if (p_chgstatus==null)
		p_chgstatus="";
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
    <title>i-Transport - EMAS Arterial Raw Data Report</title>
    <link type="text/css" href="../../css/jspPages.css" rel="Stylesheet"/>
    <%@ include file="../../webspecifics2.jsp"%>
    </head>

    <script language="javascript">
    function reloadForm(SelRoad,datebox1,datebox2,CBDStartHr,CBDStartMi,CBDEndHr,CBDEndMi,SelCamID,chgstatus){
            var inv; var invtype;
            var lane; var typS,typO,typH,typV,typC;

            if (document.RawDataFrm.SelInterval[0].checked==true)
                    inv="5";
            else if (document.RawDataFrm.SelInterval[1].checked==true)
                    inv="15"; 	
            else if (document.RawDataFrm.SelInterval[2].checked==true) 
                    inv="30"; 	
            else  
                    inv="60";	

            if (document.RawDataFrm.SelIntervalType[0].checked==true)
                    invtype="1";
            else 
                    invtype="2"; 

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

            if (document.RawDataFrm.SelLaneType[0].checked==true)  
                    lane="ALL";
            else   
                    lane="ONE";


        document.location = "<%=RawDataDir%>TEWG101_EACrawCfg.jsp<%= paramStr %>&SelRoad="+SelRoad+"&datebox1="+datebox1+"&datebox2="+datebox2+"&CBDStartHr="+CBDStartHr+"&CBDStartMi="+CBDStartMi+"&CBDEndHr="+CBDEndHr+"&CBDEndMi="+CBDEndMi+"&SelCamID="+SelCamID+"&SelInterval="+inv+
            "&SelDataSpeed="+typS+"&SelDataOcc="+typO+"&SelDataHeadway="+typH+"&SelDataVol="+typV+"&SelDataClass="+typC+"&SelLaneType="+lane+"&SelIntervalType="+invtype+"&chgstatus="+chgstatus;
    } 

    function assignValue(){
            var setea=document.RawDataFrm.Selsetea.value;

            if ("<%=p_selroad%>"==""){
                    document.RawDataFrm.SelRoad.value=setea;
            }
            else{
            document.RawDataFrm.SelRoad.value="<%=p_selroad%>";
            }	
            if ("<%=p_chgstatus%>"=="2"){
            var setcam=document.RawDataFrm.Selsetcam.value;
            if ("<%=p_SelCamID%>"==""){
                    document.RawDataFrm.SelCamID.value=setcam;
            }
            else{
            document.RawDataFrm.SelCamID.value="<%=p_SelCamID%>";
            }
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

            if ("<%=p_SelLaneType%>"=="ALL") 
                    document.RawDataFrm.SelLaneType[0].checked=true;
            else if ("<%=p_SelLaneType%>"=="ONE") 
                    document.RawDataFrm.SelLaneType[1].checked=true;	
            else 
                    document.RawDataFrm.SelLaneType[0].checked=true;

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

            if ("<%=p_SelIntervalType%>"=="1")    
                    document.RawDataFrm.SelIntervalType[0].checked=true; 
            else if ("<%=p_SelIntervalType%>"=="2") 
                    document.RawDataFrm.SelIntervalType[1].checked=true;  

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
                    document.RawDataFrm.SelIntervalType[0].checked=true;
            }
    }

    function validateForm(form,button)
    {
        var splitDt1 = null;
        var getSetDate = null;
        var getNewDate = new Date();
        

        if (validateDate(form.datebox1, "Start Date") == false){
            return false;
        }
        
        if (validateDate(form.datebox2, "End Date") == false){
            return false;
        }

        if(form.CBDStartHr.value=="00" && form.CBDStartMi.value=="00" && form.CBDEndHr.value=="00" && form.CBDEndMi.value=="00")
        {
                alert("Time error: Please select a time range");
                form.datebox2.focus();
                return false;	
        }

        if ((form.SelDataSpeed.checked==false) && (form.SelDataOcc.checked==false) && (form.SelDataHeadway.checked==false) && (form.SelDataVol.checked==false) && (form.SelDataClass.checked==false)) 
        {
                alert("Please select at least one type of Speed/Occupancy/Headway/Volume/Classified Vehicle Count");
                return false;
        }
		disableButtonForDownload(button);
        splitDt1 = form.datebox1.value.split("/");

        getSetDate = new Date(splitDt1[2], (splitDt1[1]-1), splitDt1[0]);

        document.RawDataFrm.SetKey.value = setKeyDB(getNewDate, getSetDate);
        
        form.submit();

        return true;	
    }

    </script>

    <jsp:useBean id="MYdboBean" scope="page" class="itpt.stm.DboBean"></jsp:useBean>

    <body>

        <div align="center">

            <div align="center" style="width: 1024px;">

            <br>
            <p><b><font color="#000000" size="3" face="Arial">EMAS Arterial Raw Traffic Data Report</font></b></p>
            <br>
            <table>
                <tr>
                    <td align="left">
                    <ol>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Select a detection camera ID from the drop down list</li></font>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Select measure type (data sent by 1 minute or data sent by 5 minutes)</li></font>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Select a date, time, interval</li></font>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Choose types</li></font>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Choose Lane by (carriageway data or lane by lane data)</li></font>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Click "Submit" button to generate report.</li></font>
                    </ol>
                    </td>
                </tr>
            </table>
            <br>

            <form name="RawDataFrm" method="POST" action="<%=RawDataDir%>RepGenRawData.jsp?Sel=5" target="_self">

            <table border="1" cellpadding="0" cellspacing="0" width="900" style="border-style:1px ridge #2e4057">
                <tr>      
                    <td width="100%" height="30" colspan="2" valign="middle" align="center"> <b>
                    <font face="Bookman Old Style" size="2" color="#2e4057">Select Road &nbsp; </font></b>        
                    <select size="1" width="40%" name="SelRoad" onchange="javascript:reloadForm(SelRoad.value,datebox1.value,datebox2.value,CBDStartHr.value,CBDStartMi.value,CBDEndHr.value,CBDEndMi.value,SelCamID.value,chgstatus1.value);">        
                    <%		
                                    String vcode="";
                                    String vname="";
                                    String str2="";int lncnt=0;
                                	 str2 = "select distinct case when instr(a.location_description,',') < 2 then a.location_description ";
                                	 str2 = str2 + "else substr(a.location_description,0,(instr(a.location_description,',')-1))||')' end as loc  ";
                                	 str2 = str2 + "from eac_equipment a, GIS_EA_FELS_ATTR b where a.eqpt_code = b.eqt_id ";
                                	 str2 = str2 + "and b.eqt_type = 'det' and a.location_description is not null order by 1";

                                    MYdboBean.setSQLQuery(str2);
                                    try{
                                            MYdboBean.makeConnection();												// connect
                                            if(MYdboBean.checkStatement()){											// create stmt
                                                    if(MYdboBean.RunQuery()){											// exe. query, get rs
                                                            while(MYdboBean.getNextRec()){									// while get net rec 	
                                                                    vcode = MYdboBean.getStrColumn("loc");									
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
                <td width="100%" colspan="2" height="30"  align="center" valign="middle" align="center">
                    <b><font face="Bookman Old Style" size="2" color="#2e4057">Equipment ID </font> &nbsp;</b>
                <select size="1" name="SelCamID">

                            <%	
                                    String eqtid="";
                                    String loc="";
                                    String sql="";int lncnt2=0;
                                    if(p_setroad==null){p_setroad="";}
                                    String locDesc= (request.getParameter("SelRoad") != null) ? request.getParameter("SelRoad") : p_setroad;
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
                                                                    if(lncnt2==0){p_setCamID = eqtid+"-"+loc; lncnt2=lncnt2+1;}	
                                                            %>									
                                                                    <option value="<%=eqtid%>-<%=loc%>"><%=eqtid%> - <%=loc%></option>
                                                            <%
                                                            }
                                                    }
                                            }
                                    }catch(Exception e){
                                        MYdboBean.takeDown();
                                        e.printStackTrace();
                                    }
                                    MYdboBean.takeDown();		
                            %>          
                    </select>
                </td>
                    </tr>
                    <tr>
                    <td width="100%" colspan="2" height="30" align="center" >
                    <font face="Bookman Old Style" size="2" color="#2e4057"><b>Measure Type</b>&nbsp;
                            <input type="radio" value="1" name="SelIntervalType" checked>1 mins&nbsp;
                            <input type="radio" value="2" name="SelIntervalType" >5 mins&nbsp;</font>
                    </td>
            </tr>
            <tr>
                <td width="50%" height="30" align="center" >
                    <b><font face="Bookman Old Style" size="2" color="#2e4057">From </font> &nbsp;</b>
                    <input type="text" id="jDatepicker" name="datebox1" size="10" maxlength="10" value="dd/mm/yyyy">

                            &nbsp;&nbsp;&nbsp;&nbsp;
                    <b><font face="Bookman Old Style" size="2" color="#2e4057">To </font> &nbsp;</b>
                    <input type="text" id="jDatepicker2" name="datebox2" size="10" maxlength="10" value="dd/mm/yyyy">

                </td>
                <td width="50%" height="30">
                    <p align="center"><b><font face="Bookman Old Style" size="2" color="#2e4057">Start&nbsp;
                    <select size="1" name="CBDStartHr" onchange="setFromStartTime(document.RawDataFrm.CBDStartHr,document.RawDataFrm.CBDStartMi,document.RawDataFrm.CBDEndHr,document.RawDataFrm.CBDEndMi,document.RawDataFrm.SelInterval);">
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
                    </select>
                        &nbsp;Hr&nbsp;
                    <select size="1" name="CBDStartMi" onchange="setFromStartTime(document.RawDataFrm.CBDStartHr,document.RawDataFrm.CBDStartMi,document.RawDataFrm.CBDEndHr,document.RawDataFrm.CBDEndMi,document.RawDataFrm.SelInterval);">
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
                    </select>
                        &nbsp;Minute&nbsp;&nbsp;&nbsp;&nbsp;End&nbsp;
                    <select size="1" name="CBDEndHr" onchange="loadCmbBxHr(document.RawDataFrm.CBDStartHr,document.RawDataFrm.CBDStartMi,document.RawDataFrm.CBDEndHr,document.RawDataFrm.CBDEndMi,document.RawDataFrm.SelInterval);">
                        <% 
                            for(int x = 0; x<25; x++){
                                if((x == 0) || (x <= 9)){
                        %>
                                    <option value="0<%=x%>">0<%=x%></option>
                        <%       
                                }else if(x > 9){
                                    if(x == 24){
                        %>
                                        <option value="<%=x%>" selected=""><%=x%></option>
                        <%   
                                    }else{
                        %>
                                        <option value="<%=x%>"><%=x%></option>
                        <%   
                                    }
                                }
                            }
                        %>      
                    </select>
                        &nbsp;Hr&nbsp;
                    <select size="1" name="CBDEndMi">
                        <option value="00" selected="">00</option>
                    </select>&nbsp;Minute
                    </font></b>
                </td>
            </tr>   
            <tr>
                <td width="100%" align="center" height="30" colspan="2">
                    <font face="Bookman Old Style" size="2" color="#2e4057"><b>Interval&nbsp;</b>
                    <input type="radio" value="5" onclick="setFromRadioButton(document.RawDataFrm.CBDStartHr,document.RawDataFrm.CBDStartMi,document.RawDataFrm.CBDEndHr,document.RawDataFrm.CBDEndMi,document.RawDataFrm.SelInterval);" name="SelInterval" checked>5 mins&nbsp;
                    <input type="radio" value="15" onclick="setFromRadioButton(document.RawDataFrm.CBDStartHr,document.RawDataFrm.CBDStartMi,document.RawDataFrm.CBDEndHr,document.RawDataFrm.CBDEndMi,document.RawDataFrm.SelInterval);" name="SelInterval" >15 mins&nbsp;
                    <input type="radio" value="30" onclick="setFromRadioButton(document.RawDataFrm.CBDStartHr,document.RawDataFrm.CBDStartMi,document.RawDataFrm.CBDEndHr,document.RawDataFrm.CBDEndMi,document.RawDataFrm.SelInterval);" name="SelInterval" >30 mins&nbsp;
                    <input type="radio" value="60" onclick="setFromRadioButton(document.RawDataFrm.CBDStartHr,document.RawDataFrm.CBDStartMi,document.RawDataFrm.CBDEndHr,document.RawDataFrm.CBDEndMi,document.RawDataFrm.SelInterval);" name="SelInterval">1 hour
                    </font>
                </td>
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
            <tr>
                    <td width="100%" height="30" align="center" colspan="2">
                    <font face="Bookman Old Style" size="2" color="#2e4057"><b>Lane Type </b>&nbsp;
                            <input type="radio" value="ALL" name="SelLaneType" checked>Carriage Way&nbsp;
                            <input type="radio" value="ONE" name="SelLaneType" >Lane by lane&nbsp;</font>
                    </td>
            </tr>

            </table>
            <input type="hidden" name="Selsetea" value="<%=p_setroad%>">
            <input type="hidden" name="Selsetcam" value="<%=p_setCamID%>">
            <input type="hidden" name="chgstatus1" value="1">
            <input type="hidden" name="chgstatus2" value="2">
            <input type="hidden" name="SetKey" value="">
			<input type="hidden" name="token" value="">

            </form>

            <p align="center">
                <input type="button" value="Submit" id="jButton" tabindex="3" name="B1" onClick="javascript: return validateForm(RawDataFrm,this.id);">
            </p>

            <script>assignValue()</script>
            
            </div>
            
        </div>

    </body>

</html>
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   