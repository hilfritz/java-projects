
<%@ include file="../websession.jsp"%>

<%
   if (!sessionUtil.hasFunctionAccess(FunctionTypeCode.REPORT.getKey(), "EMAS-020", rptType, true))
     return;
%>
<%	
	String p_selroad="";
	String p_datebox1="";
	String p_datebox2="";
    String p_reptype="";  
	String p_setroad="";
			
	String p_camId1="";
	String p_camId2="";
	String p_dir1Desc="";
	String p_dir2Desc="";	
	String p_dir1="";
	String p_dir2="";	
	
	String str="";
	String camId="";
	String locDesc="";
	String ewayCode="";
	String ewaylab="";
	String ewaydesc = "";
		        		
	p_selroad=request.getParameter("SelRoad");
	p_datebox1=request.getParameter("datebox1");
	p_datebox2=request.getParameter("datebox2");
	p_reptype=request.getParameter("RepType");
	p_camId1=request.getParameter("SelCamId1");
	p_camId2=request.getParameter("SelCamId2");
	
	if (p_selroad==null)
		p_selroad="";	
	if (p_datebox1==null)
		p_datebox1="dd/mm/yyyy";	
	if (p_datebox2==null)
		p_datebox2="dd/mm/yyyy";
	if (p_dir1Desc==null)
		p_dir1Desc="";
	if (p_dir2Desc==null)
		p_dir2Desc="";	 	
			
%>	

<html>
    
    <head>
        <meta http-equiv="Content-Language" content="en-us">
        <meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
        <meta name="GENERATOR" content="Microsoft FrontPage 5.0">
        <meta name="ProgId" content="FrontPage.Editor.Document">
        <title>Road Safety Eng - Expressway Configuration</title>
        <link type="text/css" href="css/jspPages.css" rel="Stylesheet"/>
        <%@ include file="../webaddress.jsp"%> 
    </head>

    <script language="javascript">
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

                form.submit();

                return true;	
        }

        function popMsg(Msg){
                alert(Msg);
                top.document.location = "<%=EMASReport%>Template.html";
        }

        function popDisable(selRoad,datebox1,datebox2,SelCamId1,SelCamId2){
                alert('Please use the date icon to select a date'); 
                //document.location = "<%=EMASReport%>EMAS24_VolCfg.jsp?SelRoad="+selRoad+"&datebox1="+datebox1+"&datebox2="+datebox2+"&RepType="+reptype+"&SelCamId1="+SelCamId1+"&SelCamId2="+SelCamId2;
        }

        function reloadForm(selRoad,datebox1,datebox2)
        {
                //self.reload();
                //alert(reptype);
                var reptype;
                if (document.EmasVolFrm.RepType[0].checked==true)
                        reptype="P";
                else
                        reptype="D"; 	

                document.location = "EMAS24_VolCfg.jsp?SelRoad="+selRoad+"&datebox1="+datebox1+"&datebox2="+datebox2+"&RepType="+reptype+'&rptType=<%=rptType%>';
        }        

        function assignValue()
        {
                var setroad =document.EmasVolFrm.Selsetroad.value;
                if ("<%=p_selroad%>"==""){
                        document.EmasVolFrm.SelRoad.value=setroad;	
                }
                else
                {
                        document.EmasVolFrm.SelRoad.value="<%=p_selroad%>";
                } 
                document.EmasVolFrm.datebox1.value="<%=p_datebox1%>";
                document.EmasVolFrm.datebox2.value="<%=p_datebox2%>";

                if ("<%=p_reptype%>"=="P"||"<%=p_reptype%>"=="null") 
                        document.EmasVolFrm.RepType[0].checked=true; 
                else
                        document.EmasVolFrm.RepType[1].checked=true; 

        }
    </script>

    <jsp:useBean id="MYdboBean" scope="page" class="itransport.stm.DboBean"></jsp:useBean>

    <body>

        <%
            p_camId1=request.getParameter("SelCamId1");
                p_camId2=request.getParameter("SelCamId2");

                String hr="", mi="", temp="";
                int	i=0;
        %>

        <div align="center">
            <br>
            <p><b><font color="#000000" size="3" face="Arial">Expressway Volume Calculation by Camera ID</font></b></p>
            <br>
            <table>
                <tr>
                    <td align="left">
                    <ol>
                        <li><font face="Bookman Old Style" size="2" color="#000000">Select Report Type.</font></li>
                        <li><font face="Bookman Old Style" size="2" color="#000000">Select an Expressway.</font></li>
                        <li><font face="Bookman Old Style" size="2" color="#000000">Select Camera IDs for two directions.</font></li>
                        <li><font face="Bookman Old Style" size="2" color="#000000">Select Start Date and End Date.</font></li>
                        <li><font face="Bookman Old Style" size="2" color="#000000">Click Submit button to confirm.</font> </li>
                    </ol>
                    </td>
                </tr>
            </table>
            <br>
        </div>

        <div align="center">
            <form name="EmasVolFrm" method="POST" action="DispatchEML2.jsp?Sel=24" target="_blank">
                <table border="1" cellpadding="0" cellspacing="0" width="75%" style="border-style:1px ridge GRAY" bgcolor="#F2F2F2">

                <tr>
                <td width="40%" height="30" align="center">
                <font face="Bookman Old Style" size="2" color="#2e4057"><b>Report Type:</b>&nbsp;
                <input type="radio" value="P" name="RepType" checked>Peak Hours &nbsp; 
                <input type="radio" value="D" name="RepType">Daily</font>
                </td>

                    <td width="60%" height="30" valign="middle" bgcolor="#F2F2F2" align="center"> <b>
                    <font face="Bookman Old Style" size="2" color="#2e4057">Select Expressway &nbsp; </font></b>

                    <select size="1" width="40%" name="SelRoad" onchange="javascript:reloadForm(SelRoad.value,datebox1.value,datebox2.value);">

                    <%	
                                    String vcode="";
                                    String vname="";int lncnt=0;
                                    MYdboBean.setSQLQuery("SELECT DISTINCT EWAY_CODE, EWAY_LAB, decode(EWAY_LAB,'TUN','CTE TUNNEL',EWAY_LAB) EWAYNAME FROM EWAY_CONFIG order by 3");	// prepare sql
                                    try{
                                            MYdboBean.makeConnection();												// connect
                                            if(MYdboBean.checkStatement()){											// create stmt
                                                    if(MYdboBean.RunQuery()){											// exe. query, get rs
                                                            while(MYdboBean.getNextRec()){									// while get net rec
                                                                    vcode = MYdboBean.getStrColumn("EWAY_CODE");							
                                                                    vname = MYdboBean.getStrColumn("EWAY_LAB");		
                                                                    vcode = vcode + "|" + vname;
                                                                    if(lncnt==0){p_setroad=vcode;lncnt=lncnt+1;}

                                                                    %>
                                                                    <option value="<%=vcode%>"> &nbsp; <%=MYdboBean.getStrColumn("EWAYNAME")%></option>
                                                                    <%											
                                                            }

                                                    }
                                            }

                                    }catch(Exception e){
                                            MYdboBean.takeDown();
                                            %>
                                                    <script>popMsg('Access database error 1!!')</script>
                                            <%
                                    }
                                    MYdboBean.takeDown();		

                            %>       

                </select> </td>
                </tr>

                <%		
                            String vDesc="";
                                    String vDir="";
                                    int mIndex = 0;
                                    ewaydesc=request.getParameter("SelRoad");
                                    if (ewaydesc==null) {ewaydesc=p_setroad;} 
                                    if (ewaydesc==null) {ewayCode="''";ewaylab="''";}
                                    else {			
                                    mIndex = ewaydesc.indexOf("|");			
                                    ewayCode=ewaydesc.substring(0,mIndex).trim();
                                    ewaylab=ewaydesc.substring(mIndex+1, ewaydesc.length()).trim();
                                    }

                                    MYdboBean.setSQLQuery("SELECT DIR_ID,DIR_DESC FROM IR_DIR where EWAY_CODE="+ewayCode);	// prepare sql
                                    try{
                                            MYdboBean.makeConnection();												// connect
                                            if(MYdboBean.checkStatement()){											// create stmt
                                                    if(MYdboBean.RunQuery()){											// exe. query, get rs
                                                            while(MYdboBean.getNextRec()){									// while get net rec
                                                                    vDir = MYdboBean.getStrColumn("DIR_ID");
                                                                    vDesc =MYdboBean.getStrColumn("DIR_DESC");
                                                                    if (vDir.equals("1"))
                                                                    {	
                                                                            p_dir1Desc=vDesc;
                                                                            p_dir1 = vDir;
                                                                    }	
                                                                    else
                                                                    {
                                                                            p_dir2Desc=vDesc;	
                                                                            p_dir2 = vDir;
                                                                    }
                                                            }
                                                    }
                                            }	
                                    }catch(Exception e){
                                            MYdboBean.takeDown();
                                            %>
                                                    <script>popMsg('Access database error 2!!')</script>
                                            <%
                                    }
                                    MYdboBean.takeDown();		

                                    if(p_dir1.equals("1")){
                %>       


                <tr>
                    <td width="40%" height="30" align="center" bgcolor="#F2F2F2">
                    <b> <font face="Bookman Old Style" size="2" color="#2e4057">Direction </font> &nbsp;</b>
                    <input type="text" name="dir1" size="20" readonly value="<%=p_dir1Desc%>">
                    </td>
                    <td width="60%" height="30" align="center" bgcolor="#F2F2F2">

                    <b> <font face="Bookman Old Style" size="2" color="#2e4057">Camera Id </font> &nbsp;</b>
                    <select size="1" width="15%" name="SelCamId1" >

                    <%	
                                    if  (ewaylab.equals("FCT") || ewaylab.equals("WVT"))   {
                                    str="SELECT A.EQUIP_ID EQUIP_ID,B.LOC_DESC LOC_DESC FROM ST_EQUIP_MAPPING A, ";
                                    str=str+"(select eqt_id, dir, eway_code,loc_desc from gis_st_camera ) B, IR_DIR D ";
                                    str=str+" WHERE A.EQUIP_ID = B.EQT_ID AND D.EWAY_CODE="+ewayCode+" AND D.DIR_ID = 1";
                                    str=str+" AND B.DIR = D.DIR_ID AND B.EWAY_CODE = D.EWAY_CODE order by A.EQUIP_ID ";
                                    }
                                    else if (ewaylab.equals("KPE")) {
                                    str="SELECT A.EQUIP_ID EQUIP_ID,B.LOC_DESC LOC_DESC FROM KPE_EQUIP_MAPPING A, ";
                                    str=str+"(select eqt_id, dir, eway_code,loc_desc from gis_kpe_open_aidc ) B, IR_DIR D ";
                                    str=str+" WHERE A.EQUIP_ID = B.EQT_ID AND D.EWAY_CODE="+ewayCode+" AND D.DIR_ID = 1";
                                    str=str+" AND B.DIR = D.DIR_ID AND B.EWAY_CODE = D.EWAY_CODE  order by A.EQUIP_ID ";	
                                    }
                                    else 
                                    {
                                    str="SELECT A.EQUIP_ID EQUIP_ID,B.LOC_DESC LOC_DESC FROM EMAS_EQUIP_MAPPING A, GIS_FELS_TRAFFIC_ATTR B, IR_DIR D ";
                                    str=str+" WHERE A.EQUIP_ID = B.EQT_ID AND D.EWAY_CODE="+ewayCode+" AND D.DIR_ID = 1";
                                    str=str+" AND B.DIR = D.DIR_ID AND B.EWAY_CODE = D.EWAY_CODE AND B.EQT_TYPE = 'wcs' order by A.EQUIP_ID ";
                                    }

                                    MYdboBean.setSQLQuery(str);

                                    try{
                                            MYdboBean.makeConnection();	// connect
                                            if(MYdboBean.checkStatement()){	// create stmt
                                                    if(MYdboBean.RunQuery()){											// exe. query, get rs
                                                            while(MYdboBean.getNextRec()){									// while get net rec
                                                                    camId = MYdboBean.getStrColumn("EQUIP_ID");
                                        locDesc=MYdboBean.getStrColumn("LOC_DESC");
                                                                    %>
                                                                    <option value="<%=camId%>"><%=camId%>-<%=locDesc%></option>
                                                                    <%

                                                            }

                                                    }
                                            }
                                    }catch(Exception e){
                                            MYdboBean.takeDown();
                                            %>
                                                    <script>popMsg("Database Access Error 3")</script> 
                                            <%
                                    }
                                    MYdboBean.takeDown();		

                    %>       

                </select> </td>

                </tr>
                <%} if(p_dir2.equals("2")){%>

                <tr>
                    <td width="40%" height="30" align="center" bgcolor="#F2F2F2">
                    <b> <font face="Bookman Old Style" size="2" color="#2e4057">Direction </font> &nbsp;</b>
                    <input type="text" name="dir2" size="20" readonly value="<%=p_dir2Desc%>">
                    </td>
                    <td width="60%" height="30" align="center" bgcolor="#F2F2F2">

                    <b> <font face="Bookman Old Style" size="2" color="#2e4057">Camera Id </font> &nbsp;</b>
                    <select size="1" width="15%" name="SelCamId2" >

                    <%	

                                    if  (ewaylab.equals("FCT") || ewaylab.equals("WVT"))   {
                                    str="SELECT A.EQUIP_ID EQUIP_ID,B.LOC_DESC LOC_DESC FROM ST_EQUIP_MAPPING A, ";
                                    str=str+"(select eqt_id, dir, eway_code,loc_desc from gis_st_camera ) B, IR_DIR D ";
                                    str=str+" WHERE A.EQUIP_ID = B.EQT_ID AND D.EWAY_CODE="+ewayCode+" AND D.DIR_ID = 2";
                                    str=str+" AND B.DIR = D.DIR_ID AND B.EWAY_CODE = D.EWAY_CODE  order by A.EQUIP_ID ";
                                    }
                                    else if (ewaylab.equals("KPE")) {
                                    str="SELECT A.EQUIP_ID EQUIP_ID,B.LOC_DESC LOC_DESC FROM KPE_EQUIP_MAPPING A, ";
                                    str=str+"(select eqt_id, dir, eway_code,loc_desc from gis_kpe_open_aidc ) B, IR_DIR D ";
                                    str=str+" WHERE A.EQUIP_ID = B.EQT_ID AND D.EWAY_CODE="+ewayCode+" AND D.DIR_ID = 2";
                                    str=str+" AND B.DIR = D.DIR_ID AND B.EWAY_CODE = D.EWAY_CODE  order by A.EQUIP_ID ";	
                                    }
                                    else 
                                    {						
                                    str="SELECT A.EQUIP_ID EQUIP_ID,B.LOC_DESC LOC_DESC FROM EMAS_EQUIP_MAPPING A, GIS_FELS_TRAFFIC_ATTR B, IR_DIR D ";
                                    str=str+" WHERE A.EQUIP_ID = B.EQT_ID AND D.EWAY_CODE="+ewayCode +" AND D.DIR_ID =2 ";
                                    str=str+" AND B.DIR = D.DIR_ID AND B.EWAY_CODE = D.EWAY_CODE AND B.EQT_TYPE = 'wcs' order by A.EQUIP_ID ";
                                    }

                                    MYdboBean.setSQLQuery(str);

                                    try{
                                            MYdboBean.makeConnection();												// connect
                                            if(MYdboBean.checkStatement()){											// create stmt
                                                    if(MYdboBean.RunQuery()){											// exe. query, get rs
                                                            while(MYdboBean.getNextRec()){									// while get net rec
                                                                    camId = MYdboBean.getStrColumn("EQUIP_ID");
                                        locDesc=MYdboBean.getStrColumn("LOC_DESC");
                                                                    %>
                                                                    <option value="<%=camId%>"><%=camId%>-<%=locDesc%></option>
                                                                    <%

                                                            }

                                                    }
                                            }
                                    }catch(Exception e){
                                            MYdboBean.takeDown();
                                            %>
                                                    <script>popMsg("Database Access Error 4")</script> 
                                            <%
                                    }
                                    MYdboBean.takeDown();		

                    %>       

                </select> </td>

                </tr>
                    <%}%>
                <tr>
                    <td width="40%" height="30" align="center" bgcolor="#F2F2F2" >
                        <b> <font face="Bookman Old Style" size="2" color="#2e4057">From </font> &nbsp;</b>
                        <input type="text" id="jDatepicker" name="datebox1" size="10" maxlength="10" value="dd/mm/yyyy" onFocus="if(this.value == this.defaultValue) this.value = ''">

                    </td>

                    <td width="60%" height="30" align="center" bgcolor="#F2F2F2" >
                        <b> <font face="Bookman Old Style" size="2" color="#2e4057">To </font> &nbsp;</b>
                        <input type="text" id="jDatepicker2" name="datebox2" size="10" maxlength="10" value="dd/mm/yyyy" onFocus="if(this.value == this.defaultValue) this.value = ''">

                    </td>
                </tr>

                </table>
                
                <input type="hidden" name="SelEwayName" value="<%=ewaylab%>">
                <input type="hidden" name="Selsetroad" value="<%=p_setroad%>">
                <input type="hidden" name="Selsetdir1" value="<%=p_dir1Desc%>">
                <input type="hidden" name="Selsetdir2" value="<%=p_dir2Desc%>">
                
            </form>

        </div>

        <p align="center">
            <input type="button" value="Submit" id="jButton" tabindex="3" onClick="javascript: return validateForm(EmasVolFrm);">
        </p>
    
    <script>assignValue()</script>

    </body>

</html>
