<%-- 
    Document    : EMAS_Techncial_Alarm_Configuration.jsp
    Created     : Feb 8, 2012, 10:46:05 AM

    History     : 

    Date           User        Comments
    24.05.2012      HT         Modified 
--%>

<%@ include file="../../websession.jsp"%>

<%
	String p_selroad="";
	String p_setroad="";
	String p_datebox1="";	
	String p_datebox2="";
	String p_StartHr="";	
	String p_StartMi="";
	String p_EndHr="";
	String p_EndMi="";
	String p_DisplayType="";
	String p_ewayname="";
	String p_ewaystatus="";
	String p_tunnelstatus="";
	String p_EqtType="";
	String p_EwayType="";
	String p_val = "0";
	int i;
	String hr="", mi="";
		
	p_selroad=request.getParameter("SelRoad");
	p_datebox1=request.getParameter("datebox1");
	p_datebox2=request.getParameter("datebox2");
	p_StartHr=request.getParameter("StartHr");
	p_StartMi=request.getParameter("StartMi");
	p_EndHr=request.getParameter("EndHr");
	p_EndMi=request.getParameter("EndMi");
	p_DisplayType=request.getParameter("DisplayType");
	p_EqtType=request.getParameter("EqtType");
	p_EwayType=request.getParameter("AlarmType");
	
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
        <title>EXPRESSWAY - Technical Alarm Log</title>
        <link type="text/css" href="../../css/jspPages.css" rel="Stylesheet"/>
        <%@ include file="../../webspecifics.jsp"%>
    </head>

    <script language="javascript">
        function validateForm(form,button)
        {
            var splitDt1 = null;
            var getSetDate = null;
            var getNewDate = new Date();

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
            disableButtonForDownload(button);
            splitDt1 = form.datebox1.value.split("/");

            getSetDate = new Date(splitDt1[2], (splitDt1[1]-1), splitDt1[0]);

            document.TechAlarmRepCfgFrm.SetKey.value = setKeyDB(getNewDate, getSetDate);

            form.submit();

            return true;	
        }

        function reloadForm(SelRoad,datebox1,StartHr,StartMi,datebox2,EndHr,EndMi,DisplayType)
        {
                var classtype;
                if (document.TechAlarmRepCfgFrm.EqtType[0].checked==true){classtype="1";} 
                else if (document.TechAlarmRepCfgFrm.EqtType[1].checked==true){classtype="2";} 
                else {classtype="ALL";}  

                document.location = "<%=EMASDir%>EMAS_Techncial_Alarm_Configurations.jsp?SelRoad="+SelRoad+"&datebox1="+datebox1+"&StartHr="+StartHr+"&StartMi="+StartMi+"&datebox2="+datebox2+"&EndHr="+EndHr+"&EndMi="+EndMi+"&DisplayType="+DisplayType+"&EqtType="+classtype+'&rptType=<%=rptType%>';
        } 

        function assignValue()
        {
                var setroad=document.TechAlarmRepCfgFrm.SelsetRoad.value;
                if("<%=p_selroad%>"=="")
                {
                        document.TechAlarmRepCfgFrm.SelRoad.value=setroad;
                }
                else
                {
                        document.TechAlarmRepCfgFrm.SelRoad.value="<%=p_selroad%>";
                }
                document.TechAlarmRepCfgFrm.datebox1.value="<%=p_datebox1%>";
                <% if (p_StartHr != null) { %>
                document.TechAlarmRepCfgFrm.StartHr.value="<%=p_StartHr%>";
                <% } %>
                <% if (p_StartMi != null) { %>
                document.TechAlarmRepCfgFrm.StartMi.value="<%=p_StartMi%>";
                <% } %>
                document.TechAlarmRepCfgFrm.datebox2.value="<%=p_datebox2%>";
                <% if (p_EndHr != null) { %>
                document.TechAlarmRepCfgFrm.EndHr.value="<%=p_EndHr%>";
                <% } %>
                <% if (p_EndMi != null) { %>
                document.TechAlarmRepCfgFrm.EndMi.value="<%=p_EndMi%>";
                <% } %>	 

                document.TechAlarmRepCfgFrm.DisplayType.value="<%=p_DisplayType%>";

                if ("<%=p_EqtType%>"=="1")    
                        document.TechAlarmRepCfgFrm.EqtType[0].checked=true; 
                else if ("<%=p_EqtType%>"=="2") 
                        document.TechAlarmRepCfgFrm.EqtType[1].checked=true;  
                else if ("<%=p_EqtType%>"=="ALL") 
                        document.TechAlarmRepCfgFrm.EqtType[2].checked=true; 
        }
    </script>

    <jsp:useBean id="MYdboBean" scope="page" class="itpt.stm.DboBean"></jsp:useBean>

    <body>

       <div align="center">

            <div align="center" style="width: 1024px;">
                
            <br>
            <p><b><font color="#000000" size="3" face="Arial">Expressway - Technical and Reading Alarm Log</font></b></p>
            <br>
            <table>
                <tr>
                    <td align="left">
                    <ol>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Select Expressway.</li></font>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Select a equipment type.</li></font>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Select date, and time for the starting and ending period.</li></font>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Click "Submit" button to generate report.</li></font>
                    </ol>
                    </td>
                </tr>
            </table>
            <br>

            <form name="TechAlarmRepCfgFrm" method="POST" action="<%=EMASDir%>RepGenEMAS.jsp?Sel=16" target="_self" > 
                <table border="1" cellpadding="0" cellspacing="0" width="75%" style="border-style:1px ridge #2e4057">
                    <tr>
                    <td height="30" align="center" width="100%" >
                        <p align="center"><b> <font face="Bookman Old Style" size="2" color="#2e4057">&nbsp;Expressway</font></b>&nbsp;
                                <select size="1" name="SelRoad" onchange="javascript:reloadForm(SelRoad.value,datebox1.value,StartHr.value,StartMi.value,datebox2.value,EndHr.value,EndMi.value,DisplayType.value)">

                        <%	
                                        String vname="";
                                        String vcode=""; int lncnt=0;
                                        String sql = "SELECT DISTINCT EWAY_LAB, decode(EWAY_LAB,'TUN','CTE TUNNEL',EWAY_LAB) EWAYNAME FROM EWAY_CONFIG WHERE (EWAY_LAB NOT LIKE 'KPE' AND EWAY_LAB NOT LIKE 'MCE') order by 2";
                                        MYdboBean.setSQLQuery(sql);	// prepare sql
                                        try{
                                                MYdboBean.makeConnection();												// connect
                                                if(MYdboBean.checkStatement()){											// create stmt
                                                        if(MYdboBean.RunQuery()){											// exe. query, get rs
                                                                while(MYdboBean.getNextRec()){									// while get net rec
                                                                vcode = MYdboBean.getStrColumn("EWAY_LAB");
                                                                vname = MYdboBean.getStrColumn("EWAYNAME");
                                                                if (lncnt==0){p_setroad=vcode; lncnt=lncnt+1;}
                                                                %>
                                                                        <option value="<%=vcode%>"><%=vname%></option>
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

                        </select></p></td>	
                        </tr>
                <tr>
                    <td width="100%" height="10" align="center" > 	
                        <b><font face="Bookman Old Style" size="2" color="#2e4057">Equipment Type</font></b>
                    </td>
                </tr>
                <tr>
                    <td width="100%" colspan="3" height="35" align="center"> 
                        <input type="radio" value="1" name="EqtType" checked onClick="javascript:reloadForm(SelRoad.value,datebox1.value,StartHr.value,StartMi.value,datebox2.value,EndHr.value,EndMi.value,DisplayType.value)">
                        <font face="Bookman Old Style" size="2" color="#2e4057">
                            <% 
                                p_selroad=request.getParameter("SelRoad");
                                if (p_selroad==null){p_selroad = p_setroad;}
                                if (p_selroad==null){p_selroad = "''";}
                                if (p_selroad.equals("FCT") || p_selroad.equals("WVT")) { 
                            %> 
                                    Technical Alarm 
                            <% 
                                } else { 
                            %> 
                                    FELS 
                            <% } %> 
                        </font>
                        &nbsp;&nbsp;
                        <input type="radio" value="2" name="EqtType" onClick="javascript:reloadForm(SelRoad.value,datebox1.value,StartHr.value,StartMi.value,datebox2.value,EndHr.value,EndMi.value,DisplayType.value)">
                            <font face="Bookman Old Style" size="2" color="#2e4057">
                                <% 	
                                    if (p_selroad.equals("FCT") || p_selroad.equals("WVT")) { 
                                %> 
                                        Reading Alarm 
                                <% 
                                    } else { 
                                %> 
                                        PMCS 
                                <% } %>  
                            </font>  &nbsp;&nbsp;&nbsp;
                            <input type="radio" value="ALL" name="EqtType" ><font face="Bookman Old Style" size="2" color="#2e4057">ALL</font>&nbsp;&nbsp;&nbsp;	
                            <select size="1" name="AlarmType" > 	

                                <%
                                    p_EqtType = request.getParameter("EqtType");
                                    
                                    if(p_EqtType==null){
                                        p_EqtType="1";
                                    }

                                    if (p_EqtType.equals("1") && p_selroad.equals("FCT")) {
                                %> 
                                        <option value="ALLFCTTECH">All</option>
                                        <option value="ITPMS">ITPMS System</option>
                                        <option value="TCMS">TCMS System</option>		
                                        <option value="COMMU">Communication System</option>
                                        <option value="ELEC">Electrical System</option>
                                        <option value="MECH">Mechanical System</option>
                                        <option value="PROG">Programmer Logic Controller</option>
                                <% 
                                    } else if (p_EqtType.equals("1") && p_selroad.equals("WVT")) { 		
                                %> 
                                        <option value="ALLWSVTECH">All</option>
                                        <option value="Air Monitoring">Air Monitoring System</option>
                                        <option value="Automatic Incident Detection">Automatic Incident Detection System</option> 
                                        <option value="Communication">Communication System</option>
                                        <option value="Deluge">Deluge System</option>
                                        <option value="Electrical">Electrical System</option>
                                        <option value="Entrance Ramp Barrier & Traffic Signal">Entrance Ramp Barrier and Traffic Signal</option> 	
                                        <option value="Environment Control">Environment Control System</option>
                                        <option value="Fire Protection">Fire Protection System</option>
                                        <option value="Intrusion Detection">Intrusion Detection System</option>
                                        <option value="Other Devices">Other Devices (Servers, Workstations)</option> 
                                        <option value="PLC/DRPU">PLC/DRPU</option> 
                                        <option value="Tunnel Lighting">Tunnel Lighting System</option>
                                        <option value="Tunnel Ventillation">Tunnel Ventillation System</option>
                                        <option value="VMS/LUS/CCTV">Variable Message Signs/ Lane Use Signs/ CCTV</option> 
                                <%
                                    } else if (p_EqtType.equals("1") && !p_selroad.equals("WVT") && !p_selroad.equals("FCT")) {
                                %>
                                        <option value="ALLFELS">All</option>
                                        <option value="LUS">LUS</option>
					     <option value="LTC">LTC</option>
					     <option value="LLK">LLK</option>
                                        <option value="ETS">ETS</option>
                                        <option value="SOS">SOS</option>
                                        <option value="NMS">NMS</option>
                                        <option value="SUPERVISION">SUPERVISION</option>
                                        <option value="TED">TED</option>
                                        <option value="TID">TID</option>
                                        <option value="TMD">TMD</option>
                                        <option value="TRAFFIC">TRAFFIC</option>
                                        <option value="TSD">TSD</option>
                                        <option value="TTD">TTD</option>
                                        <option value="VIDEO">VIDEO</option>  
                                <%
                                    }else if (p_EqtType.equals("2") && p_selroad.equals("FCT")) {
                                %> 
                                        <option value="ALLFCTREAD">All</option>
                                        <option value="ITPMS">ITPMS System</option>
                                        <option value="TCMS">TCMS System</option>		
                                        <option value="COMMU">Communication System</option>
                                        <option value="ELEC">Electrical System</option>
                                        <option value="MECH">Mechanical System</option>
                                        <option value="INTRU">Intrusion Alarm System</option>
                                        <option value="WATER">Water Detection System</option>
                                <% 
                                    } else if (p_EqtType.equals("2") && p_selroad.equals("WVT")) {
                                %> 		
                                        <option value="ALLWSVREAD">All</option>
                                        <option value="Air Monitoring">Air Monitoring System</option>
                                        <option value="Automatic Incident Detection">Automatic Incident Detection System</option> 
                                        <option value="Communication">Communication System</option>
                                        <option value="Deluge">Deluge System</option>
                                        <option value="Drainage">Drainage System</option>
                                        <option value="Electrical">Electrical System</option>
                                        <option value="Entrance Ramp Barrier & Traffic Signal">Entrance Ramp Barrier and Traffic Signal</option> 	
                                        <option value="Environment Control">Environment Control System</option>
                                        <option value="Fire Protection">Fire Protection System</option>
                                        <option value="Intrusion Detection">Intrusion Detection System</option>
                                        <option value="Other Devices">Other Devices (Servers, Workstations)</option> 
                                        <option value="PLC/DRPU">PLC/DRPU</option> 
                                        <option value="Tunnel Lighting">Tunnel Lighting System</option>
                                        <option value="Tunnel Ventillation">Tunnel Ventillation System</option>
                                        <option value="VMS/LUS/CCTV">Variable Message Signs/ Lane Use Signs/ CCTV</option> 		
                                <%
                                    } else if (p_EqtType.equals("2") && !p_selroad.equals("WVT") && !p_selroad.equals("FCT")) {
                                %> 		
                                        <option value="ALLPMCS">All</option>
                                        <option value="Aircon System">Air Conditioning System</option>
                                        <option value="Communication System">Communication System</option>
                                        <option value="Door and Staircase System">Door & Staircase System</option>
                                        <option value="Drainage System">Drainage System</option>
                                        <option value="Fire System">Fire System</option>
                                        <option value="Lighting System">Lighting System</option>
                                        <option value="PLC System">PLC System</option>
                                        <option value="Power Control System">Power Control System</option>
                                        <option value="Ventilation System">Ventilation System</option>
                                <% 
                                    } else {
                                %> 		
                                        <option value="-">&nbsp;</option>	
                                <% 
                                        }		
                                %> 
                            </select>
                    </td>
                </tr>
                <tr>
                    <td width="100%" height="30" colspan="2" align="center">
                        <font face="Bookman Old Style" size="2" color="#2e4057"><b>Start Date&nbsp;</b></font><input type="text"
                        name="datebox1" size="10" maxlength="10" id="jDatepicker" value="dd/mm/yyyy" onFocus="if(this.value == this.defaultValue) this.value = ''"><b>
                    <font face="Bookman Old Style" size="2" color="#2e4057">&nbsp;Hour&nbsp;</font></b><select size="1" name="StartHr">
                            <%
                        for(i=0; i<24; i++){
                                        hr = "";
                                        if(i < 10)	hr = "0";
                                        hr = hr.concat("" + i);

                                                if(i==0){
                        %>
                                        <option value="<%=hr%>" selected><%=hr%></option>
                                <%	
                                                } else {

                                        %>
                                        <option value="<%=hr%>"><%=hr%></option>
                            <%			
                                                }
                        }
                        %>
                        </select><font face="Bookman Old Style" size="2" color="#2e4057"><b>&nbsp;&nbsp;&nbsp;Minute&nbsp;&nbsp;</b></font><select size="1" name="StartMi">
                        <%
                        for(i=0; i<60; i++){
                                        mi = "";
                                        if(i < 10)mi = "0";
                                        mi = mi.concat("" + i);
                                if(i==0){
                        %>
                                        <option value="<%=mi%>" selected><%=mi%></option>
                                <%	
                                                } else {
                                        %>
                                        <option value="<%=mi%>"><%=mi%></option>
                                <%	
                                        }
                        }
                        %>
                        </select>
                    </td>
                </tr>
                <tr>
                    <td width="100%" height="30" colspan="2" align="center">
                        <font face="Bookman Old Style" size="2" color="#2e4057"><b>End Date&nbsp;&nbsp;</b></font>&nbsp;<input type="text"
                    name="datebox2" size="10" maxlength="10" id="jDatepicker2" value="dd/mm/yyyy" onFocus="if(this.value == this.defaultValue) this.value = ''">
                        <font face="Bookman Old Style" size="2" color="#2e4057"><b>&nbsp;Hour&nbsp;</b></font><select size="1" name="EndHr">
                        <%
                                        for(i=0; i<24; i++){
                                        hr = "";
                                        if(i < 10)	hr = "0";
                                        hr = hr.concat("" + i);
                                if(i==0){
                        %>
                                        <option value="<%=hr%>" selected><%=hr%></option>
                                <%	
                                                } else {
                                        %>
                                        <option value="<%=hr%>"><%=hr%></option>
                            <%			
                                                }
                                        }
                        %>
                        </select> <font face="Bookman Old Style" size="2" color="#2e4057"><b>&nbsp;&nbsp;Minute&nbsp;</b></font><select size="1" name="EndMi">
                        <%
                        for(i=0; i<60; i++){
                                        mi = "";
                                        if(i < 10)mi = "0";
                                        mi = mi.concat("" + i);
                                if(i==0){
                        %>
                                        <option value="<%=mi%>" selected><%=mi%></option>
                                <%	
                                                } else {
                                        %>
                                        <option value="<%=mi%>"><%=mi%></option>
                                <%	
                                        }
                        }
                        %>
                        </select>
                    </td>
                </tr>
                <tr>
                    <td width="100%" height="30">
                        <p align="center"><font color="#2e4057" face="Bookman Old Style" size="2">&nbsp;<b>Report Format:&nbsp;</b>
                                &nbsp;<input type="radio" value="PDF" name="DisplayType" checked>PDF&nbsp;&nbsp; 
                                <input type="radio" value="HTMLCSS" name="DisplayType">HTML&nbsp;&nbsp; 
                                <input type="radio" value="CSV" name="DisplayType">CSV</font> 
                                </p>
                        </td>
                    </tr>
                </table>
                <input type="hidden" name="SelEwayName" value="<%=p_selroad%>"> 
                <input type="hidden" name="SelsetRoad" value="<%=p_setroad%>">
                <input type="hidden" name="SetKey" value="">
                <input type="hidden" name="stmRequestor" value="<%=sessionUtil.getUser().getRealName()%>">
		  <input type="hidden" name="token" value="">
            </form>

            <p align="center">
                <input type="button" value="Submit" id="jButton" tabindex="3" onClick="javascript: return validateForm(TechAlarmRepCfgFrm,this.id);">
            </p>
            
            </div>
                
        </div>

        <script>assignValue()</script>

    </body>

</html>
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      