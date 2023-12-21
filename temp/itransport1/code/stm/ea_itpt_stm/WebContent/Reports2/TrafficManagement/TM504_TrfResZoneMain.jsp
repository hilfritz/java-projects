
<%@ include file="../../websession.jsp"%>

<%
	String src=request.getParameter("src");
	String mpsh=request.getParameter("mpsh");
	String mpsm=request.getParameter("mpsm");
	String mpeh=request.getParameter("mpeh");
	String mpem=request.getParameter("mpem");
	String opsh=request.getParameter("opsh");
	String opsm=request.getParameter("opsm");
	String opeh=request.getParameter("opeh");
	String opem=request.getParameter("opem");
	String epsh=request.getParameter("epsh");
	String epsm=request.getParameter("epsm");
	String epeh=request.getParameter("epeh");
	String epem=request.getParameter("epem");
        
	String name1=request.getParameter("name1");
	String name2=request.getParameter("name2");
	String name3=request.getParameter("name3");
	String name4=request.getParameter("name4");
	String name5=request.getParameter("name5");
        
	if (name1==null)	name1="";
	if (name2==null)	name2="";	
	if (name3==null)	name3="";
	if (name4==null)	name4="";
	if (name5==null)	name5="";
        
	if (mpsh==null)		mpsh="08";
	if (mpsm==null)		mpsm="00";
	if (mpeh==null)		mpeh="11";
	if (mpem==null)		mpem="00";
	if (opsh==null)		opsh="14";
	if (opsm==null)		opsm="00";
	if (opeh==null)		opeh="17";
	if (opem==null)		opem="00";
	if (epsh==null)		epsh="18";
	if (epsm==null)		epsm="00";
	if (epeh==null)		epeh="20";
	if (epem==null)		epem="00";	
%>

<html>
    
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
        <meta name="GENERATOR" content="Microsoft FrontPage 4.0">
        <meta name="ProgId" content="FrontPage.Editor.Document">
        <title>Traffic Management - Traffic Restricted Zone Report </title>
        <link type="text/css" href="../../css/jspPages.css" rel="Stylesheet"/>
        <%@ include file = "../../webspecifics2.jsp"%>

        <script language="javascript"> 
            function onChangeStartMP(){
                checkCmbBxTimeHrIntvl(document.TrfCondMainFrm.MPStartHr,document.TrfCondMainFrm.MPEndHr);
                checkCmbBxTimeHrIntvl(document.TrfCondMainFrm.MPEndHr,document.TrfCondMainFrm.OPStartHr);
                checkCmbBxTimeHrIntvl(document.TrfCondMainFrm.OPStartHr,document.TrfCondMainFrm.OPEndHr);
                checkCmbBxTimeHrIntvl(document.TrfCondMainFrm.OPEndHr,document.TrfCondMainFrm.EPStartHr);
                checkCmbBxTimeHrIntvl(document.TrfCondMainFrm.EPStartHr,document.TrfCondMainFrm.EPEndHr);
            }
            
            function onChangeEndMP(){
                checkCmbBxTimeHrIntvl(document.TrfCondMainFrm.MPEndHr,document.TrfCondMainFrm.OPStartHr);
                checkCmbBxTimeHrIntvl(document.TrfCondMainFrm.OPStartHr,document.TrfCondMainFrm.OPEndHr);
                checkCmbBxTimeHrIntvl(document.TrfCondMainFrm.OPEndHr,document.TrfCondMainFrm.EPStartHr);
                checkCmbBxTimeHrIntvl(document.TrfCondMainFrm.EPStartHr,document.TrfCondMainFrm.EPEndHr);
            }
            
            function onChangeStartOP(){
                checkCmbBxTimeHrIntvl(document.TrfCondMainFrm.OPStartHr,document.TrfCondMainFrm.OPEndHr);
                checkCmbBxTimeHrIntvl(document.TrfCondMainFrm.OPEndHr,document.TrfCondMainFrm.EPStartHr);
                checkCmbBxTimeHrIntvl(document.TrfCondMainFrm.EPStartHr,document.TrfCondMainFrm.EPEndHr);
            }
            
            function onChangeEndOP(){
                checkCmbBxTimeHrIntvl(document.TrfCondMainFrm.OPEndHr,document.TrfCondMainFrm.EPStartHr);
                checkCmbBxTimeHrIntvl(document.TrfCondMainFrm.EPStartHr,document.TrfCondMainFrm.EPEndHr);
            }
            
            function onChangeStartEP(){
                checkCmbBxTimeHrIntvl(document.TrfCondMainFrm.EPStartHr,document.TrfCondMainFrm.EPEndHr);
            }
            
            function ConfigureZone(p_zone,txtzone1,txtzone2,txtzone3,txtzone4,txtzone5,MPStartHr,MPStartMi,MPEndHr,MPEndMi,OPStartHr,OPStartMi,OPEndHr,OPEndMi,EPStartHr,EPStartMi,EPEndHr,EPEndMi){
                    var lnkstr='';
                    lnkstr=lnkstr+'&txtzone1='+txtzone1+'&txtzone2='+txtzone2+'&txtzone3='+txtzone3+'&txtzone4='+txtzone4+'&txtzone5='+txtzone5;
                    lnkstr=lnkstr+'&MPStartHr='+MPStartHr+'&MPStartMi='+MPStartMi+'&MPEndHr='+MPEndHr+'&MPEndMi='+MPEndMi;
                    lnkstr=lnkstr+'&OPStartHr='+OPStartHr+'&OPStartMi='+OPStartMi+'&OPEndHr='+OPEndHr+'&OPEndMi='+OPEndMi;
                    lnkstr=lnkstr+'&EPStartHr='+EPStartHr+'&EPStartMi='+EPStartMi+'&EPEndHr='+EPEndHr+'&EPEndMi='+EPEndMi;
                    document.location = "<%=TrafficManagementDir%>TM504_TrfResZoneOSID.jsp<%= paramStr %>&SelZone="+p_zone+lnkstr;
            }

            function validateForm(form){
                    var result = true;
                    var msg ='';
                    var chkmpsh = ((parseInt(form.MPStartHr.value,10))*60)+(parseInt(form.MPStartMi.value,10));
                    var chkmpeh = ((parseInt(form.MPEndHr.value,10))*60)+(parseInt(form.MPEndMi.value,10));	
                    var chkopsh = ((parseInt(form.OPStartHr.value,10))*60)+(parseInt(form.OPStartMi.value,10));
                    var chkopeh = ((parseInt(form.OPEndHr.value,10))*60)+(parseInt(form.OPEndMi.value,10));
                    var chkepsh = ((parseInt(form.EPStartHr.value,10))*60)+(parseInt(form.EPStartMi.value,10));
                    var chkepeh = ((parseInt(form.EPEndHr.value,10))*60)+(parseInt(form.EPEndMi.value,10));

                    var id1len = form.osidlst1.length;
                    var id2len = form.osidlst2.length;
                    var id3len = form.osidlst3.length;
                    var id4len = form.osidlst4.length;
                    var id5len = form.osidlst5.length;
                    var zone1name = form.txtzone1.value;
                    var zone2name = form.txtzone2.value;
                    var zone3name = form.txtzone3.value;
                    var zone4name = form.txtzone4.value;
                    var zone5name = form.txtzone5.value;

                    if(zone1name == null){zone1name = '';}
                    if(zone2name == null){zone2name = '';}
                    if(zone3name == null){zone3name = '';}
                    if(zone4name == null){zone4name = '';}
                    if(zone5name == null){zone5name = '';}

                    if (id1len <= 0 && id2len <= 0 && id3len <= 0 && id4len <= 0 && id5len <=0) 
                    {
                            msg = 'Please select OSIDs for required zone.\n';
                            result=false;
                    }
                    if (id1len > 0 && zone1name =='')
                    {
                            msg = msg + 'Zone 1: Please enter name.\n';
                            result=false;
                    }
                    if (id2len > 0 && zone2name =='')
                    {
                            msg = msg + 'Please enter name for Zone 2.\n';
                            result=false;
                    }
                    if (id3len > 0 && zone3name =='')
                    {
                            msg = msg + 'Please enter name for Zone 3.\n';
                            result=false;
                    }
                    if (id4len > 0 && zone4name =='')
                    {
                            msg = msg + 'Please enter name for Zone 4.\n';
                            result=false;
                    }
                    if (id5len > 0 && zone5name =='')
                    {
                            msg = msg + 'Please enter name for Zone 5.\n';
                            result=false;
                    }
                    if ((zone1name == zone2name && zone1name != '' && zone2name != '') || (zone1name == zone3name && zone1name != '' && zone3name != '') 
                    || (zone1name == zone4name && zone1name != '' && zone4name != '') || (zone1name == zone5name && zone1name != '' && zone5name != '')  
                    || (zone2name == zone3name && zone2name != '' && zone3name != '') || (zone2name == zone4name && zone2name != '' && zone4name != '') 
                    || (zone2name == zone5name && zone2name != '' && zone5name != '') || (zone3name == zone4name && zone3name != '' && zone4name != '') 
                    || (zone3name == zone5name && zone3name != '' && zone5name != '')  || (zone4name == zone5name && zone4name != '' && zone5name != ''))
                    {
                            msg = msg + 'Zone names must be unique.\n';
                            result=false;
                    }

                    if((chkmpsh == 0 && chkmpeh == 0) || (chkopsh == 0 && chkopeh == 0) || (chkepsh == 0 && chkepeh == 0))
                    {
                            msg=msg+'Please select valid time range for morning peak, off peak and evening peak.\n';
                            result=false;		
                    }

                    if(chkmpsh > chkmpeh)  
                    {
                            msg=msg+'Morning Peak: start time is greater than end time.\n';
                            result=false;
                    }
                    if(chkopsh > chkopeh) 
                    {
                            msg=msg+'Off Peak: start time is greater than end time.\n';
                            result=false;
                    }
                    if(chkepsh > chkepeh)
                    {
                            msg=msg+'Evening Peak: start time is greater than end time.\n';
                            result=false;
                    }
                    if(chkmpeh > chkopsh)  
                    {
                            msg=msg+'Peak range error: Morning Peak and Off Peak cannot be overlapped.\n';
                            result=false;
                    }
                    if(chkopeh > chkepsh)  
                    {
                            msg=msg+'Peak range error: Off Peak and Evening Peak cannot be overlapped.\n';
                            result=false;
                    }
                    if(chkmpeh > chkepsh)  
                    {
                            msg=msg+'Peak range error: Morning Peak and Evening Peak cannot be overlapped.\n';
                            result=false;
                    }
                    if (result)
                    {
                            form.submit();
                    }
                    else
                    {
                            alert(msg);
                    }
                    return result;
            }

            function assignValue(){
                
                setSelectedIndex(document.TrfCondMainFrm.MPStartHr,"<%=mpsh%>");
                setSelectedIndex(document.TrfCondMainFrm.MPStartMi,"<%=mpsm%>");
                setSelectedIndex(document.TrfCondMainFrm.MPEndHr,"<%=mpeh%>");
                setSelectedIndex(document.TrfCondMainFrm.MPEndMi,"<%=mpem%>");
                setSelectedIndex(document.TrfCondMainFrm.OPStartHr,"<%=opsh%>");
                setSelectedIndex(document.TrfCondMainFrm.OPStartMi,"<%=opsm%>");
                setSelectedIndex(document.TrfCondMainFrm.OPEndHr,"<%=opeh%>");
                setSelectedIndex(document.TrfCondMainFrm.OPEndMi,"<%=opem%>");
                setSelectedIndex(document.TrfCondMainFrm.EPStartHr,"<%=epsh%>");
                setSelectedIndex(document.TrfCondMainFrm.EPStartMi,"<%=epsm%>");
                setSelectedIndex(document.TrfCondMainFrm.EPEndHr,"<%=epeh%>");
                setSelectedIndex(document.TrfCondMainFrm.EPEndMi,"<%=epem%>");
                
                document.TrfCondMainFrm.txtzone1.value="<%=name1%>";
                document.TrfCondMainFrm.txtzone2.value="<%=name2%>";
                document.TrfCondMainFrm.txtzone3.value="<%=name3%>";
                document.TrfCondMainFrm.txtzone4.value="<%=name4%>";
                document.TrfCondMainFrm.txtzone5.value="<%=name5%>";
            }
        </script>

    </head>

    <jsp:useBean id="MYdboBean" scope="page" class="itpt.stm.DboBean"></jsp:useBean>

    <body>
    <%	
        String userName = (sessionUtil.getUser() != null) ? sessionUtil.getUser().getUsername() : "";

        if (src.equals("init"))
        {

            MYdboBean.setSQLQuery("DELETE FROM TMZONE_LIST WHERE USER_NAME='"+userName+"'");
            try{
                MYdboBean.makeConnection();												
                if(MYdboBean.checkStatement()){											
                    if(MYdboBean.RunUpdate()){											
                            src="";
                    }	
                }
            }
            catch(Exception e){
                MYdboBean.takeDown();
                e.printStackTrace();
            }
            MYdboBean.takeDown();	
        }
    %>

            <div align="center">

                <div align="center" style="width: 1024px;">

                <br>
                <p><b><font color="#000000" size="3" face="Arial">TRAFFIC MANAGEMENT - Traffic Conditions in the Restricted Zone Report</font></b></p>
                <br>
                <table>
                    <tr>
                        <td align="left">
                        <ol>
                            <font face="Bookman Old Style" size="2" color="#000000"><li>Click configure button to generate OSID list for the selected zone.</li></font>
                            <font face="Bookman Old Style" size="2" color="#000000"><li>Select start time and end time for each peak.</li></font>
                            <font face="Bookman Old Style" size="2" color="#000000"><li>Click "Submit" button to generate report.</li></font>
                        </ol>
                        </td>
                    </tr>
                </table>
                <br>

                <form name="TrfCondMainFrm" method="POST" action="<%=TrafficManagementDir%>TM504_TrfResZoneCfg.jsp<%= paramStr %>">
                <table border="1" width="100%" style="border-style:1px ridge GRAY" cellspacing="0" cellpadding="0" height="30" >
                    <tr>
                        <td width="100%"  align="center" height="20">
                            <font size="2" face="Bookman Old Style" color="#2e4057"><b>Zones Configuration</b></font>
                        </td>
                    </tr>
                    <tr>
                        <td width="100%"  align="center" height="30">
                                <table width="100%" >
                                    <tr>
                                        <td width="15%" height="30">
                                            <font size="2" face="Bookman Old Style" color="#2e4057"><b>&nbsp;&nbsp;Zone 1:</b></font>
                                        </td>
                                        <td width="35%" align="center" height="30"><font size="2" face="Bookman Old Style" color="#2e4057"><b>Name</b></font>
                                            &nbsp;<input type="text" name="txtzone1" size="40" maxlength="30" value="">
                                        </td>
                                        <td width="45%" align="center" height="30"><font size="2" face="Bookman Old Style" color="#2e4057"><b>OSID list&nbsp;</b></font>
                                            <select size="1" name="osidlst1" style="width:325px;">
                                            <%	
                                                MYdboBean.setSQLQuery("SELECT OSTN_ID, OSTN_LOC from TMZONE_LIST WHERE SEGMENT=1 AND USER_NAME='"+userName+"' ORDER BY OSTN_ID");

                                                try{
                                                        MYdboBean.makeConnection();												
                                                        if(MYdboBean.checkStatement()){											
                                                                if(MYdboBean.RunQuery()){											
                                                                        while(MYdboBean.getNextRec()){	
                                                                        %>									
                                                                            <option value="<%=MYdboBean.getStrColumn("OSTN_ID")%>">
                                                                                <%=MYdboBean.getStrColumn("OSTN_ID")%> - <%=MYdboBean.getStrColumn("OSTN_LOC")%>
                                                                            </option>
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
                                
                                        <td width="5%" align="center" height="30">
                                            <input type="button" value="Configure" name="confB1" id="jButton" style="font-size: 8pt;"onClick="javascript:return ConfigureZone(1,txtzone1.value,txtzone2.value,txtzone3.value,txtzone4.value,txtzone5.value,MPStartHr.value,MPStartMi.value,MPEndHr.value,MPEndMi.value,OPStartHr.value,OPStartMi.value,OPEndHr.value,OPEndMi.value,EPStartHr.value,EPStartMi.value,EPEndHr.value,EPEndMi.value);"> 
                                        </td>
                                </tr>

                                <tr>
                                    <td width="15%" height="30">
                                        <font size="2" face="Bookman Old Style" color="#2e4057"><b>&nbsp;&nbsp;Zone 2:</b></font>
                                    </td>
                                    <td width="35%" align="center" height="30">
                                        <font size="2" face="Bookman Old Style" color="#2e4057"><b>Name&nbsp;</b></font>
                                        <input type="text" name="txtzone2" size="40" maxlength="30" value="">
                                    </td>
                                    <td width="45%" align="center" height="30">
                                        <font size="2" face="Bookman Old Style" color="#2e4057"><b>OSID list&nbsp;</b></font>
                                        <select size="1" name="osidlst2" style="width:325px;">
                                            <%	
                                                MYdboBean.setSQLQuery("SELECT OSTN_ID, OSTN_LOC from TMZONE_LIST WHERE SEGMENT=2 AND USER_NAME='"+userName+"' ORDER BY OSTN_ID");
                                                try{
                                                    MYdboBean.makeConnection();												
                                                    if(MYdboBean.checkStatement()){											
                                                        if(MYdboBean.RunQuery()){											
                                                            while(MYdboBean.getNextRec()){	
                                                            %>									
                                                                <option value="<%=MYdboBean.getStrColumn("OSTN_ID")%>">
                                                                    <%=MYdboBean.getStrColumn("OSTN_ID")%> - <%=MYdboBean.getStrColumn("OSTN_LOC")%>
                                                                </option>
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
                                    <td width="5%" align="center" height="30">
                                        <input type="button" id="jButton2" value="Configure" name="confB2" style="font-size: 8pt;" onClick="javascript:return ConfigureZone(2,txtzone1.value,txtzone2.value,txtzone3.value,txtzone4.value,txtzone5.value,MPStartHr.value,MPStartMi.value,MPEndHr.value,MPEndMi.value,OPStartHr.value,OPStartMi.value,OPEndHr.value,OPEndMi.value,EPStartHr.value,EPStartMi.value,EPEndHr.value,EPEndMi.value);">
                                    </td>
                                </tr>

                                <tr>
                                    <td width="15%" height="30">
                                        <font size="2" face="Bookman Old Style" color="#2e4057"><b>&nbsp;&nbsp;Zone 3:</b></font>
                                    </td>
                                    <td width="35%" align="center" height="30">
                                        <font size="2" face="Bookman Old Style" color="#2e4057"><b>Name&nbsp;</b></font>
                                        <input type="text" name="txtzone3" size="40" maxlength="30" value="">
                                    </td>
                                    <td width="45%" align="center" height="30">
                                        <font size="2" face="Bookman Old Style" color="#2e4057"><b>OSID list&nbsp;</b></font>
                                        <select size="1" name="osidlst3" style="width:325px;">
                                        <%	
                                            MYdboBean.setSQLQuery("SELECT OSTN_ID, OSTN_LOC from TMZONE_LIST WHERE SEGMENT=3 AND USER_NAME='"+userName+"' ORDER BY OSTN_ID");

                                            try{
                                                MYdboBean.makeConnection();												
                                                if(MYdboBean.checkStatement()){											
                                                    if(MYdboBean.RunQuery()){											
                                                        while(MYdboBean.getNextRec()){	
                                                        %>									
                                                            <option value="<%=MYdboBean.getStrColumn("OSTN_ID")%>">
                                                                <%=MYdboBean.getStrColumn("OSTN_ID")%> - <%=MYdboBean.getStrColumn("OSTN_LOC")%>
                                                            </option>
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
                                    <td width="5%" align="center" height="30">
                                        <input type="button" value="Configure" name="confB3" id="jButton3" style="font-size: 8pt;" onClick="javascript:return ConfigureZone(3,txtzone1.value,txtzone2.value,txtzone3.value,txtzone4.value,txtzone5.value,MPStartHr.value,MPStartMi.value,MPEndHr.value,MPEndMi.value,OPStartHr.value,OPStartMi.value,OPEndHr.value,OPEndMi.value,EPStartHr.value,EPStartMi.value,EPEndHr.value,EPEndMi.value);">
                                    </td>
                                </tr>

                                <tr>
                                    <td width="15%" height="30">
                                        <font size="2" face="Bookman Old Style" color="#2e4057"><b>&nbsp;&nbsp;Zone 4:</b></font>
                                    </td>
                                    <td width="35%" align="center" height="30">
                                        <font size="2" face="Bookman Old Style" color="#2e4057"><b>Name&nbsp;</b></font>
                                        <input type="text" name="txtzone4" size="40" maxlength="30" value="">
                                    </td>
                                    <td width="45%" align="center" height="30">
                                        <font size="2" face="Bookman Old Style" color="#2e4057"><b>OSID list&nbsp;</b></font>
                                        <select size="1" name="osidlst4" style="width:325px;">
                                            <%	
                                                MYdboBean.setSQLQuery("SELECT OSTN_ID, OSTN_LOC from TMZONE_LIST WHERE SEGMENT=4 AND USER_NAME='"+userName+"' ORDER BY OSTN_ID");

                                                try{
                                                    MYdboBean.makeConnection();												
                                                    if(MYdboBean.checkStatement()){											
                                                        if(MYdboBean.RunQuery()){											
                                                            while(MYdboBean.getNextRec()){	
                                                            %>									
                                                                <option value="<%=MYdboBean.getStrColumn("OSTN_ID")%>">
                                                                    <%=MYdboBean.getStrColumn("OSTN_ID")%> - <%=MYdboBean.getStrColumn("OSTN_LOC")%>
                                                                </option>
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
                                    <td width="5%" align="center" height="30">
                                        <input type="button" value="Configure" name="confB4" id="jButton4" style="font-size: 8pt;" onClick="javascript:return ConfigureZone(4,txtzone1.value,txtzone2.value,txtzone3.value,txtzone4.value,txtzone5.value,MPStartHr.value,MPStartMi.value,MPEndHr.value,MPEndMi.value,OPStartHr.value,OPStartMi.value,OPEndHr.value,OPEndMi.value,EPStartHr.value,EPStartMi.value,EPEndHr.value,EPEndMi.value);">
                                    </td>
                                </tr>
                                <tr>
                                    <td width="15%" height="30">
                                        <font size="2" face="Bookman Old Style" color="#2e4057"><b>&nbsp;&nbsp;Zone 5:</b></font>
                                    </td>
                                    <td width="35%" align="center" height="30"><font size="2" face="Bookman Old Style" color="#2e4057">
                                        <b>Name&nbsp;</b></font>
                                        <input type="text" name="txtzone5" size="40" maxlength="30" value="">
                                    </td>
                                    <td width="45%" align="center" height="30"><font size="2" face="Bookman Old Style" color="#2e4057"><b>OSID list&nbsp;</b></font>
                                        <select size="1" name="osidlst5" style="width:325px;">
                                            <%	
                                                MYdboBean.setSQLQuery("SELECT OSTN_ID, OSTN_LOC from TMZONE_LIST WHERE SEGMENT=5 AND USER_NAME='"+userName+"' ORDER BY OSTN_ID");

                                                try{
                                                    MYdboBean.makeConnection();												
                                                    if(MYdboBean.checkStatement()){											
                                                        if(MYdboBean.RunQuery()){											
                                                            while(MYdboBean.getNextRec()){	
                                                            %>									
                                                                <option value="<%=MYdboBean.getStrColumn("OSTN_ID")%>">
                                                                    <%=MYdboBean.getStrColumn("OSTN_ID")%> - <%=MYdboBean.getStrColumn("OSTN_LOC")%>
                                                                </option>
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
                                    <td width="5%" align="center" height="30">
                                        <input type="button" value="Configure" name="confB5" id="jButton5" style="font-size: 8pt;" onClick="javascript:return ConfigureZone(5,txtzone1.value,txtzone2.value,txtzone3.value,txtzone4.value,txtzone5.value,MPStartHr.value,MPStartMi.value,MPEndHr.value,MPEndMi.value,OPStartHr.value,OPStartMi.value,OPEndHr.value,OPEndMi.value,EPStartHr.value,EPStartMi.value,EPEndHr.value,EPEndMi.value);">
                                    </td>
                                </tr>
                            </table>
                        </td>
                    </tr>
                    <tr>
                        <td width="100%" height="30">
                            <table width="100%" align="center">
                                <tr>
                                    <td width="35%" height="30" align="center">
                                        <font size="2" face="Bookman Old Style" color="#2e4057">&nbsp;<b>Morning Peak:</b></font>
                                    </td>
                                    <td width="65%" height="30"align="left">
                                        <b>
                                            <font color="#2e4057" face="Bookman Old Style" size="2">Start&nbsp;
                                                <select size="1" name="MPStartHr" onchange="onChangeStartMP();">
                                                    <% 
                                                        for(int i = 0; i<24; i++){
                                                            if(i < 10){

                                                                if(i == 8){
                                                    %>
                                                                    <option value="0<%=i%>" selected>0<%=i%></option>
                                                    <%
                                                                }else{
                                                    %>
                                                                <option value="0<%=i%>">0<%=i%></option>
                                                    <%       
                                                                }
                                                            }else if(i > 9){
                                                    %>
                                                                <option value="<%=i%>"><%=i%></option>
                                                    <%   
                                                            }
                                                        }
                                                    %>
                                                </select>&nbsp;Hour&nbsp;
                                                <select size="1" name="MPStartMi" onchange="onChangeStartMP();">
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
                                                </select>&nbsp;Minute&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
                                                End&nbsp;
                                                <select size="1" name="MPEndHr" onchange="onChangeEndMP();">
                                                    <% 
                                                        for(int i = 1; i<24; i++){
                                                            if(i < 10){
                                                    %>
                                                                <option value="0<%=i%>">0<%=i%></option>
                                                    <%       
                                                            }else if(i > 9){
                                                                
                                                                if(i == 11){
                                                    %>
                                                                    <option value="<%=i%>" selected><%=i%></option>
                                                    <%   
                                                                }else{
                                                    %>
                                                                    <option value="<%=i%>"><%=i%></option>
                                                    <%   
                                                                }
                                                            }
                                                        }
                                                    %>  
                                                </select>&nbsp;Hour&nbsp;
                                                <select size="1" name="MPEndMi" onchange="onChangeEndMP();">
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
                                                </select>&nbsp;Minute
                                            </font>
                                        </b>
                                    </td>
                                </tr>
                                <tr>
                                    <td width="35%" height="30" align="center">
                                        <font size="2" face="Bookman Old Style" color="#2e4057">&nbsp;<b>Off Peak:</b></font>
                                    </td>
                                    <td width="65%" height="30"align="left">
                                        <b>
                                            <font color="#2e4057" face="Bookman Old Style" size="2">
                                                Start&nbsp;
                                                <select size="1" name="OPStartHr" onchange="onChangeStartOP();">
                                                    <% 
                                                        for(int i = 0; i<24; i++){
                                                            if(i < 10){
                                                    %>
                                                                <option value="0<%=i%>">0<%=i%></option>
                                                    <%       
                                                            }else if(i > 9){
                                                                
                                                                if(i == 14){
                                                    %>
                                                                    <option value="<%=i%>" selected><%=i%></option>
                                                    <%   
                                                                }else{
                                                    %>
                                                                    <option value="<%=i%>"><%=i%></option>
                                                    <%   
                                                                }
                                                            }
                                                        }
                                                    %>
                                                </select>&nbsp;Hour&nbsp;
                                                <select size="1" name="OPStartMi" onchange="onChangeStartOP();">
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
                                                </select>&nbsp;Minute&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
                                                End&nbsp;
                                                <select size="1" name="OPEndHr" onchange="onChangeEndOP();">
                                                    <% 
                                                        for(int i = 0; i<24; i++){
                                                            if(i < 10){
                                                    %>
                                                                <option value="0<%=i%>">0<%=i%></option>
                                                    <%      
                                                            }else if(i > 9){
                                                                
                                                                if(i == 17){
                                                    %>
                                                                    <option value="<%=i%>" selected><%=i%></option>
                                                    <%   
                                                                }else{
                                                    %>
                                                                    <option value="<%=i%>"><%=i%></option>
                                                    <%   
                                                                }
                                                            }
                                                        }
                                                    %>       
                                                </select>&nbsp;Hour&nbsp;
                                                <select size="1" name="OPEndMi" onchange="onChangeEndOP();">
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
                                                </select>&nbsp;Minute
                                            </font>
                                        </b>
                                    </td>
                                </tr>
                                <tr>
                                    <td width="35%" height="30" align="center">
                                        <font size="2" face="Bookman Old Style" color="#2e4057">&nbsp;<b>Evening Peak:</b></font>
                                    </td>
                                    <td width="65%" height="30"align="left">
                                        <b>
                                            <font color="#2e4057" face="Bookman Old Style" size="2">
                                                Start&nbsp;
                                                <select size="1" name="EPStartHr" onchange="onChangeStartEP();">
                                                    <% 
                                                        for(int i = 0; i<24; i++){
                                                            if(i < 10){
                                                    %>
                                                                <option value="0<%=i%>">0<%=i%></option>
                                                    <%    
                                                            }else if(i > 9){
                                                                if(i == 18){
                                                    %>
                                                                    <option value="<%=i%>" selected><%=i%></option>
                                                    <%   
                                                                }else{
                                                    %>
                                                                    <option value="<%=i%>"><%=i%></option>
                                                    <%   
                                                                }
                                                            }
                                                        }
                                                    %>
                                                </select>&nbsp;Hour&nbsp;
                                                <select size="1" name="EPStartMi" onchange="onChangeStartEP();">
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
                                                </select>&nbsp;Minute&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
                                                End&nbsp;
                                                <select size="1" name="EPEndHr" onchange="loadCmbBxHrNoIntvl(document.TrfCondMainFrm.EPStartHr,document.TrfCondMainFrm.EPStartMi,document.TrfCondMainFrm.EPEndHr,document.TrfCondMainFrm.EPEndMi);">
                                                    <% 
                                                        for(int i = 0; i<24; i++){
                                                            if(i < 10){
                                                    %>
                                                                <option value="0<%=i%>">0<%=i%></option>
                                                    <%    
                                                            }else if(i > 9){
                                                                if(i == 20){
                                                    %>
                                                                    <option value="<%=i%>" selected><%=i%></option>
                                                    <%   
                                                                }else{
                                                    %>
                                                                    <option value="<%=i%>"><%=i%></option>
                                                    <%   
                                                                }
                                                            }
                                                        }
                                                    %>     
                                                </select>&nbsp;Hour&nbsp;
                                                <select size="1" name="EPEndMi">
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
                                                </select>&nbsp;Minute
                                            </font>
                                        </b>
                                    </td>
                                </tr>
                            </table>
                        </td>
                    </tr>
                </table>

                <p align="center">
                    <input type="button" value="Submit" id="jButton6" tabindex="3" name="B1" onClick="javascript: return validateForm(document.TrfCondMainFrm);">
                </p>

                </form>

                <script>assignValue();</script>
                
            </div>
        </div>

    </body>

</html>

