<%-- 
    Document    : EA811_FELSCfg.jsp
    Created     : Feb 8, 2012, 10:46:05 AM
    Author      : Harvy Torres
    Description : Report for EA Traffic Measure Curve
    History     : 
    
    Date           User        Comments
    15.05.2012      HT         Modified. 
    21.05.2012      HT         * Remove the validating of the date as this will cause to generate error.
                               * Remove the checking of function access as it it is no longer needed
--%>

<%@ include file="../../websession.jsp"%>

<%	
    String p_selroad="";
    String p_resetroad = "";
    String p_resetdir = "";
    String p_seldir="";
    String p_seleqt="";
    String p_datebox1="";
    String p_datebox2="";
    String p_sellane="";   				
    String p_eaname="";String p_eacode="";  
    String str="";	
    String p_interval="";	
    String p_measuretype1="";  
    String p_measuretype2="";  
    String p_measuretype3="";  
    String p_measuretype4="";  
    String p_measuretype7="";  
    String p_measuretype8="";  
    String p_measuretype9="";  
    String p_measuretype10="";  
    String p_measuretype11="";  
    String p_SelIntervalType="";
    String vcode="";
    String vname="";
    int cntrd = 0;
    p_selroad=request.getParameter("SelRoad");
    p_seldir=request.getParameter("SelDir");
    p_seleqt=request.getParameter("SelEqt");
    p_sellane=request.getParameter("SelLane");
    p_datebox1=request.getParameter("datebox1");
    p_datebox2=request.getParameter("datebox2");
    p_interval=request.getParameter("SelInterval");
    p_measuretype1=request.getParameter("PMCODE1");
    p_measuretype2=request.getParameter("PMCODE2");
    p_measuretype3=request.getParameter("PMCODE3");
    p_measuretype4=request.getParameter("PMCODE4");
    p_measuretype7=request.getParameter("PMCODE7");
    p_measuretype8=request.getParameter("PMCODE8");
    p_measuretype9=request.getParameter("PMCODE9");
    p_measuretype10=request.getParameter("PMCODE10");
    p_measuretype11=request.getParameter("PMCODE11");
    p_SelIntervalType=request.getParameter("SelIntervalType");

    if (p_selroad==null)
    {
                    p_selroad="";
    }

    if (p_seldir==null)
    {
                    p_seldir="";
    }

    if (p_datebox1==null)
            p_datebox1="dd/mm/yyyy";	
    if (p_datebox2==null)
            p_datebox2="dd/mm/yyyy";	
    if (p_interval==null)
            p_interval="5";
    if (p_SelIntervalType==null)
            p_SelIntervalType="1";
%>	

<html>
    
    <head>
        <meta http-equiv="Content-Language" content="en-us">
        <meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
        <meta name="GENERATOR" content="Microsoft FrontPage 5.0">
        <meta name="ProgId" content="FrontPage.Editor.Document">
        <title>Road Safety Eng - EMAS Arterial Configuration</title>
        <link type="text/css" href="../../css/jspPages.css" rel="Stylesheet"/>
    </head>
            
    <%@ include file="../../webspecifics.jsp"%>

    <script language="javascript">
        function validateForm(form,button)
        {

            var splitDt1 = null;
            var getSetDate = null;
            var getNewDate = new Date();
            
            if (form.datebox1.value == "" || form.datebox1.value == "dd/mm/yyyy")
            {
                alert("Please select Start Date!");
                form.datebox1.focus();
                return false;
            }else if (form.datebox2.value == "" || form.datebox2.value == "dd/mm/yyyy")
            {
                alert("Please select End Date!");
                form.datebox2.focus();
                return false;
            }
            disableButtonForDownload(button);
            splitDt1 = form.datebox1.value.split("/");

            getSetDate = new Date(splitDt1[2], (splitDt1[1]-1), splitDt1[0]);

            document.EaFelsFrm.SetKey.value = setKeyDB(getNewDate, getSetDate);

            form.submit();

            return true;	
        }

        function reloadForm(selDir,selRoad,datebox1,datebox2){  
            var inv,lane,min; 
            
            var cd1;var cd2;var cd3;var cd4; var cd7;var cd8;var cd9;var cd10;var cd11;
            
            if (document.EaFelsFrm.SelInterval[0].checked==true){ 
                inv="5";
            }else if (document.EaFelsFrm.SelInterval[1].checked==true){ 
                inv="15"; 	
            }else if (document.EaFelsFrm.SelInterval[2].checked==true){  
                inv="30"; 	
            }else{ 
                inv="60";	
            }
                            
            if (document.EaFelsFrm.SelIntervalType[0].checked==true) 
                    min="1";
            else 
                    min="2"; 

            if (document.EaFelsFrm.SelLane[0].checked==true){

                lane="0";

            } else if (document.EaFelsFrm.SelLane[1].checked==true){

                lane="1"; 					

                if (document.EaFelsFrm.PMCODE1.checked==true){  
                        cd1="1";
                }else{
                        cd1="0";
                }

                if (document.EaFelsFrm.PMCODE2.checked==true){
                        cd2="1";
                }else{ 
                        cd2="0";
                }

                if (document.EaFelsFrm.PMCODE3.checked==true){  
                        cd3="1";
                }else{  
                        cd3="0";
                }

                if (document.EaFelsFrm.PMCODE4.checked==true){  
                        cd4="1";
                }else{  
                        cd4="0";
                }

                if (document.EaFelsFrm.PMCODE7.checked==true){  
                        cd7="1";
                }else{  
                        cd7="0";
                }

                if (document.EaFelsFrm.PMCODE8.checked==true){  
                        cd8="1";
                }else{  
                        cd8="0";
                }

                if (document.EaFelsFrm.PMCODE9.checked==true){  
                        cd9="1";
                }else{  
                        cd9="0";
                }

                if (document.EaFelsFrm.PMCODE10.checked==true){  
                        cd10="1";
                }else{  
                        cd10="0";
                }

                if (document.EaFelsFrm.PMCODE11.checked==true){  
                        cd11="1";
                }else{  
                        cd11="0";    
                }
            }       
                
            document.location = "<%=EMASArterialDir%>EA_FELS_Configuration.jsp?SelRoad="+selRoad+"&SelDir="+selDir+"&datebox1="+datebox1+"&datebox2="+datebox2+"&SelInterval="+inv+"&PMCODE1="+cd1+"&PMCODE2="+cd2+"&PMCODE3="+cd3+"&PMCODE4="+cd4+"&PMCODE7="+cd7+"&PMCODE8="+cd8+"&PMCODE9="+cd9+"&PMCODE10="+cd10+"&PMCODE11="+cd11+"&SelLane="+lane+"&SelIntervalType="+min+'&rptType=<%=rptType%>';
        }      

        function loadDir(selDir,selRoad,datebox1,datebox2){
                var inv,lane,min; 
                        var cd1;var cd2;var cd3;var cd4;var cd5;var cd6;var cd7;var cd8;var cd9;var cd10;var cd11;
                if (document.EaFelsFrm.SelInterval[0].checked==true) 
                        inv="5";
                else if (document.EaFelsFrm.SelInterval[1].checked==true) 
                        inv="15"; 	
                        else if (document.EaFelsFrm.SelInterval[2].checked==true)  
                                inv="30"; 	
                        else 
                                inv="60";	

                        if (document.EaFelsFrm.SelIntervalType[0].checked==true) 
                        min="1";
                else 
                        min="2"; 

                if (document.EaFelsFrm.SelLane[0].checked==true) 
                        lane="0";
                else if (document.EaFelsFrm.SelLane[1].checked==true) 
                        lane="1"; 	

                        if (document.EaFelsFrm.PMCODE1.checked==true)  
                                cd1="1";
                        else 
                                cd1="0";

                        if (document.EaFelsFrm.PMCODE2.checked==true)  
                                cd2="1";
                        else 
                                cd2="0";

                        if (document.EaFelsFrm.PMCODE3.checked==true)  
                                cd3="1";
                        else 
                                cd3="0";

                        if (document.EaFelsFrm.PMCODE4.checked==true)  
                                cd4="1";
                        else 
                                cd4="0";

                        if (document.EaFelsFrm.PMCODE7.checked==true)  
                                cd7="1";
                        else 
                                cd7="0";

                        if (document.EaFelsFrm.PMCODE8.checked==true)  
                                cd8="1";
                        else 
                                cd8="0";

                        if (document.EaFelsFrm.PMCODE9.checked==true)  
                                cd9="1";
                        else 
                                cd9="0";

                        if (document.EaFelsFrm.PMCODE10.checked==true)  
                                cd10="1";
                        else 
                                cd10="0";

                        if (document.EaFelsFrm.PMCODE11.checked==true)  
                                cd11="1";
                        else 
                                cd11="0";

            document.location = "<%=EMASArterialDir%>EA_FELS_Configuration.jsp?SelRoad="+selRoad+"&SelDir="+selDir+"&datebox1="+datebox1+"&datebox2="+datebox2+"&SelInterval="+inv+"&PMCODE1="+cd1+"&PMCODE2="+cd2+"&PMCODE3="+cd3+"&PMCODE4="+cd4+"&PMCODE7="+cd7+"&PMCODE8="+cd8+"&PMCODE9="+cd9+"&PMCODE10="+cd10+"&PMCODE11="+cd11+"&SelLane="+lane+"&SelIntervalType="+min+'&rptType=<%=rptType%>';
        }

        function assignValue(){
                var setdir = document.EaFelsFrm.SelResetDir.value;
                var setroad = document.EaFelsFrm.SelResetEA.value;

                document.EaFelsFrm.datebox1.value="<%=p_datebox1%>";
                document.EaFelsFrm.datebox2.value="<%=p_datebox2%>"; 

                if ("<%=p_selroad%>"=="")
                        document.EaFelsFrm.SelRoad.value=setroad;
                else
                        document.EaFelsFrm.SelRoad.value="<%=p_selroad%>";

                if ("<%=p_seldir%>"=="")
                        document.EaFelsFrm.SelDir.value=setdir;
                else
                        document.EaFelsFrm.SelDir.value="<%=p_seldir%>";	

                if ("<%=p_sellane%>"=="0")    
                        document.EaFelsFrm.SelLane[0].checked=true; 
                else if ("<%=p_sellane%>"=="1") 
                        document.EaFelsFrm.SelLane[1].checked=true;  

                if ("<%=p_interval%>"=="5")    
                        document.EaFelsFrm.SelInterval[0].checked=true; 
                else if ("<%=p_interval%>"=="15") 
                        document.EaFelsFrm.SelInterval[1].checked=true;  
                else if ("<%=p_interval%>"=="30") 
                        document.EaFelsFrm.SelInterval[2].checked=true; 
                else 
                        document.EaFelsFrm.SelInterval[3].checked=true; 	

                if ("<%=p_SelIntervalType%>"=="1")    
                        document.EaFelsFrm.SelIntervalType[0].checked=true; 
                else  
                        document.EaFelsFrm.SelIntervalType[1].checked=true;  		

                if ("<%=p_measuretype1%>"=="1") 
                        document.EaFelsFrm.PMCODE1.checked=true;
                else 
                        document.EaFelsFrm.PMCODE1.checked=false;

                if ("<%=p_measuretype2%>"=="1") 
                        document.EaFelsFrm.PMCODE2.checked=true;
                else 
                        document.EaFelsFrm.PMCODE2.checked=false;

                if ("<%=p_measuretype3%>"=="1") 
                        document.EaFelsFrm.PMCODE3.checked=true;
                else 
                        document.EaFelsFrm.PMCODE3.checked=false;

                if ("<%=p_measuretype4%>"=="1") 
                        document.EaFelsFrm.PMCODE4.checked=true;
                else 
                        document.EaFelsFrm.PMCODE4.checked=false;

                if ("<%=p_measuretype7%>"=="1") 
                        document.EaFelsFrm.PMCODE7.checked=true;
                else 
                        document.EaFelsFrm.PMCODE7.checked=false;

                if ("<%=p_measuretype8%>"=="1") 
                        document.EaFelsFrm.PMCODE8.checked=true;
                else 
                        document.EaFelsFrm.PMCODE8.checked=false;

                if ("<%=p_measuretype9%>"=="1") 
                        document.EaFelsFrm.PMCODE9.checked=true;
                else 
                        document.EaFelsFrm.PMCODE9.checked=false;

                if ("<%=p_measuretype10%>"=="1") 
                        document.EaFelsFrm.PMCODE10.checked=true;
                else 
                        document.EaFelsFrm.PMCODE10.checked=false;

                if ("<%=p_measuretype11%>"=="1") 
                        document.EaFelsFrm.PMCODE11.checked=true;
                else 
                        document.EaFelsFrm.PMCODE11.checked=false;	 
        }
    </script>

    <jsp:useBean id="MYdboBean" scope="page" class="itpt.stm.DboBean"></jsp:useBean>


    <body>

        
        <div align="center">

            <div align="center" style="width: 1024px;">
                
            <br>
            <p><b><font color="#000000" size="3" face="Arial">EMAS Arterial Traffic Measure Curve</font></b></p>
            <br>
            <table>
                <tr>
                    <td align="left">
                    <ol>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Select corridor name, direction and lane.</li></font>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Select equipment ID.</li></font>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Choose Start and End Date.</li></font>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Select interval for report generation and measure type.</li></font>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Select data types.</li></font>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Click "Submit" button to generate report.</li></font>
                    </ol>
                    </td>
                </tr>
            </table>
            <br>

            <form name="EaFelsFrm" method="POST" action="<%=EMASArterialDir%>RepGenEMASArterial.jsp?Sel=11" target="_self">

                <table border="1" cellpadding="0" cellspacing="0" width="75%" style="border-style:1px ridge #2e4057">  
                <tr>       
                    <td width="35%" height="60" valign="middle" align="center">     
                                    <b><font face="Bookman Old Style" size="2" color="#2e4057">EMAS Arterial</font></b><br>
                    <select size="1" width="40%" name="SelRoad" onchange="javascript:loadDir('',SelRoad.value,datebox1.value,datebox2.value);">        
                    <%	
                        vcode="";
                        vname="";cntrd = 0;
                        MYdboBean.setSQLQuery("SELECT distinct EAC_ID,EAC_DESC FROM EAC_CONFIG order by EAC_DESC");	// prepare sql
                        try{
                                MYdboBean.makeConnection();												// connect
                                if(MYdboBean.checkStatement()){											// create stmt
                                        if(MYdboBean.RunQuery()){											// exe. query, get rs  

                                                while(MYdboBean.getNextRec()){									// while get net rec 
                                                        vcode = MYdboBean.getStrColumn("EAC_ID");							
                                                        vname = MYdboBean.getStrColumn("EAC_DESC");
                                                        if(cntrd==0){
                                                        p_resetroad =vcode+"-"+vname;
                                                        p_resetdir="";
                                                        cntrd=cntrd+1;
                                                        }
                                                                %>
                                                                <option value="<%=vcode%>-<%=vname%>"> &nbsp; <%=vname%></option>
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
                </select> </td>
                <td width="36%" height="60" align="center">
                    <b><font face="Bookman Old Style" size="2" color="#2e4057">Direction</font> </b><br>
                <select size="1" width="40%" name="SelDir" onchange="javascript:reloadForm(SelDir.value,SelRoad.value,datebox1.value,datebox2.value);">
                    <%

                    if(p_selroad!=null && p_selroad!=""){
                                    int mIndex3 = p_selroad.indexOf("-");
                                    p_eacode= p_selroad.substring(0,mIndex3).trim();
                                    p_eaname = p_selroad.substring(mIndex3+1, p_selroad.length()).trim();
                            }
                            else
                            {
                                    int mIndex4 = p_resetroad.indexOf("-");
                                    p_eacode= p_resetroad.substring(0,mIndex4).trim();
                                    p_eaname = p_resetroad.substring(mIndex4+1, p_resetroad.length()).trim();
                            }
                                    vcode="";
                                    vname="";cntrd = 0;
                                    str = "SELECT distinct DIR_ID, DIR_DESC FROM EAC_DIR where EAC_ID =" + p_eacode + " order by DIR_ID";
                                    MYdboBean.setSQLQuery(str);	// prepare sql
                                    try{
                                            MYdboBean.makeConnection();												// connect
                                            if(MYdboBean.checkStatement()){											// create stmt
                                                    if(MYdboBean.RunQuery()){											// exe. query, get rs  

                                                            while(MYdboBean.getNextRec()){									// while get net rec 
                                                                    vcode = MYdboBean.getStrColumn("DIR_ID");							
                                                                    vname = MYdboBean.getStrColumn("DIR_DESC");
                                                                    if(cntrd==0){
                                                                    p_resetdir =vcode;
                                                                    cntrd=cntrd+1;
                                                                    }
                                                                            %>
                                                                            <option value="<%=vcode%>"> &nbsp; <%=vname%></option>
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
                <td width="29%" height="30" align="center">
                    <font face="Bookman Old Style" size="2" color="#2e4057"><b>Lanes</b><br>
                <input type="radio" value="0" name="SelLane" checked>All &nbsp; 
                <input type="radio" value="1" name="SelLane">Lane by lane</font>
                </td>
                </tr>
                <tr>
                    <td width="100%" height="30" colspan="3" align="center">
                            <b><font face="Bookman Old Style" size="2" color="#2e4057">Equipment</font></b>&nbsp;
                            <select size="1" width="40%" name="SelEqt">  
                <%		
                            String vDesc="";
                                    String vEqtId="";	
                                    if (p_seldir==null||p_seldir.equals("")){p_seldir=p_resetdir;}

                                    str="SELECT A.EQT_ID, nvl(B.LOCATION_DESCRIPTION,A.LOC_DESC) LOC_DESC FROM GIS_EA_FELS_ATTR A, EAC_EQUIPMENT B ";
                                    str = str+" where A.EQT_ID = B.EQPT_CODE(+) AND A.EQT_TYPE='det' and A.EAC_CODE=";
                                    str = str+p_eacode+" and A.DIR="+p_seldir+" order by A.EQT_ID";
                                    MYdboBean.setSQLQuery(str);	// prepare sql
                                    try{
                                            MYdboBean.makeConnection();												// connect
                                            if(MYdboBean.checkStatement()){											// create stmt
                                                    if(MYdboBean.RunQuery()){											// exe. query, get rs
                                                            while(MYdboBean.getNextRec()){									// while get net rec
                                                                    vEqtId = MYdboBean.getStrColumn("EQT_ID");
                                                                    vDesc =MYdboBean.getStrColumn("LOC_DESC");
                                                                    %>
                                                                            <option value="<%=vEqtId%>"><%=vEqtId%>&nbsp;-&nbsp;<%=vDesc%></option>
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
                    <td width="100%" height="30" align="center" Colspan="3">
                    <b> <font face="Bookman Old Style" size="2" color="#2e4057">Start </font> &nbsp;</b>
                    <input type="text" id="jDatepicker" name="datebox1" size="10" maxlength="10" readonly="readonly" onclick="this.value=''"
                           value="dd/mm/yyyy" onFocus="if(this.value == this.defaultValue) this.value = ''">
                    &nbsp;&nbsp;&nbsp;       
                    <b> <font face="Bookman Old Style" size="2" color="#2e4057">End </font> &nbsp;</b>
                    <input type="text" id="jDatepicker2" name="datebox2" size="10" maxlength="10" readonly="readonly" onclick="this.value=''" 
                           value="dd/mm/yyyy" onFocus="if(this.value == this.defaultValue) this.value = ''">
                    </td>	
                </tr>	   
                <tr>
                    <td width="50%" height="30" align="center" colspan="2">
                            <font face="Bookman Old Style" size="2" color="#2e4057"><b>Interval</b>&nbsp;
                            <input type="radio" value="5" name="SelInterval" checked>5 mins&nbsp; 
                            <input type="radio" value="15" name="SelInterval" checked>15 mins&nbsp; 
                            <input type="radio" value="30" name="SelInterval" checked>30 mins&nbsp; 
                            <input type="radio" value="60" name="SelInterval" checked>1 hour&nbsp; 
                            </font>
                    </td>
                    <td width="50%" height="30" align="center" colspan="1">
                            <font face="Bookman Old Style" size="2" color="#2e4057"><b>Measure Type</b>&nbsp;
                            <input type="radio" value="1" name="SelIntervalType" checked>1 mins&nbsp;
                            <input type="radio" value="2" name="SelIntervalType" >5 mins&nbsp;</font>
                            </font>
                    </td>
                </tr>
                <td width="100%" align="center" height="80" colspan="3">
                    <font face="Bookman Old Style" size="2" color="#2e4057"><b>Data Type</b><br>
                    <input type="checkbox" name="PMCODE1" value="1">Vol&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
                    <input type="checkbox" name="PMCODE2" value="1">Occ&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
                    <input type="checkbox" name="PMCODE3" value="1">Speed&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
                    <input type="checkbox" name="PMCODE4" value="1">Headway&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
                    <input type="checkbox" name="PMCODE7" value="1">Veh Class Flow 1&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
                    <input type="checkbox" name="PMCODE8" value="1">Veh Class Flow 2<br>
                    <input type="checkbox" name="PMCODE9" value="1">Veh Class Flow 3&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
                    <input type="checkbox" name="PMCODE10" value="1">Veh Class Flow 4&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
                    <input type="checkbox" name="PMCODE11" value="1">Veh Class Flow 5</font>
                </td>
                </tr>

                </table>
                <input type="hidden" name="SetKey" value="">
                <input type="hidden" name="SelEaName" value="<%=p_eaname%>">
                <input type="hidden" name="SelResetDir" value="<%=p_resetdir%>">
                <input type="hidden" name="SelResetEA" value="<%=p_resetroad%>">
				<input type="hidden" name="token" value="">

            </form>

            <p align="center">
                <input type="button" value="Submit" id="jButton" tabindex="3" onClick="javascript: return validateForm(EaFelsFrm,this.id);">
            </p>

            <script>assignValue()</script>

            </div>

        </div>

    </body>

</html>                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 