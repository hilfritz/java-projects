
<%@ include file="../../websession.jsp"%>


<%
	String p_SelCamID="";
	String p_setCamID="";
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
	String p_CBDStartHr="";
	String p_CBDStartMi="";
	String p_CBDEndHr="";
	String p_CBDEndMi="";	
	
	p_SelCamID=request.getParameter("SelCamID");
	p_datebox1=request.getParameter("datebox1");
	p_datebox2=request.getParameter("datebox2");
	p_interval=request.getParameter("SelInterval");	
	p_SelDataSpeed=request.getParameter("SelDataSpeed");
	p_SelDataOcc=request.getParameter("SelDataOcc");
	p_SelDataHeadway=request.getParameter("SelDataHeadway");	
	p_SelDataVol=request.getParameter("SelDataVol");		
	p_SelDataClass=request.getParameter("SelDataClass");	
	p_CBDStartHr=request.getParameter("CBDStartHr");
	p_CBDStartMi=request.getParameter("CBDStartMi");
	p_CBDEndHr=request.getParameter("CBDEndHr");
	p_CBDEndMi=request.getParameter("CBDEndMi");	
	
	if (p_SelCamID==null)
		p_SelCamID="";	
	if (p_datebox1==null)
		p_datebox1="dd/mm/yyyy";
	if (p_datebox2==null)
		p_datebox2="dd/mm/yyyy";
	if (p_CBDEndMi==null||(p_CBDEndHr!="23"&&p_CBDEndMi.equals("60"))){  
		p_CBDEndMi="00";}
%>

<html>
    
    <head>
        <meta http-equiv="Content-Language" content="en-us">
        <meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
        <meta name="GENERATOR" content="Microsoft FrontPage 4.0">
        <meta name="ProgId" content="FrontPage.Editor.Document">
        <title>i-Transport - EMAS Raw Data Report</title>
        <link type="text/css" href="../../css/jspPages.css" rel="Stylesheet"/>
        <%@ include file="../../webspecifics.jsp"%>
    </head>

    <script language="javascript">
    function validateForm(form)
    {
        var days = 0;
        var daydifference = 0;var answer;
        var d1,d2,m1,m2,y1,y2,str1,str2;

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

        if(form.CBDStartHr.value=="00" && form.CBDStartMi.value=="00" && form.CBDEndHr.value=="00" && form.CBDEndMi.value=="00")
        {
                alert("Time error: Please select a time range");
                form.datebox2.focus();
                return false;	
        }

        if ((form.SelDataSpeed.checked==false) && (form.SelDataOcc.checked==false) && (form.SelDataHeadway.checked==false) && (form.SelDataVol.checked==false)&& (form.SelDataClass.checked==false)) 
        {
                alert("Please select at least one type of Speed/Occupancy/Headway/Volume/Vehicle classification count");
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
            <p><b><font color="#000000" size="3" face="Arial">EMAS Raw Traffic Data Report</font></b></p>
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

            <form name="RawDataFrm" method="POST" action="<%=RawDataDir%>RepGenRawData.jsp?Sel=1" target="_self">
            <table border="1" cellpadding="0" cellspacing="0" width="900" style="border-style:1px ridge #2e4057">
            <tr>
                <td width="100%" height="30" colspan="2" align="center" valign="middle" align="center">
                    <b><font face="Bookman Old Style" size="2" color="#2e4057">Equipment ID </font> &nbsp;</b>
                <select size="1" name="SelCamID">

                            <%	
                                    String eqtid="";
                                    String loc="";
                                    String sql="";int lncnt=0;
                        sql = "SELECT EQT_ID, LOC_DESC from GIS_FELS_TRAFFIC_ATTR a, eway_config b where a.eway_code = b.eway_code and b.eway_lab in ('AYE','BKE','ECP','KJE','PIE','SLE','TPE')  and a.EQT_TYPE='wcs' ORDER BY a.EQT_ID";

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
                                        e.printStackTrace();
                                    }
                                    MYdboBean.takeDown();		
                            %>          
                    </select>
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

            </table>

            <p align="center">
                <input type="button" value="Submit" id="jButton" tabindex="3" onClick="javascript: return validateForm(RawDataFrm);">
            </p>

            <input type="hidden" name="Selsetcam" value="<%=p_setCamID%>">

            <input type="hidden" name="SetKey" value="">

            </form>
                    
            </div>
                    
        </div>

    </body>

</html>
