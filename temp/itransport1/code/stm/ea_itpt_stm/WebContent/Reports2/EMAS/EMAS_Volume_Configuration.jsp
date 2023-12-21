<%-- 
    Document    : EMAS_Volume_Configuration.jsp
    Created     : Feb 8, 2012, 10:46:05 AM

    History     : 

    Date           User        Comments
    24.05.2012      HT         Modified 
--%>

<%@ include file="../../websession.jsp"%>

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
        <link type="text/css" href="../../css/jspPages.css" rel="Stylesheet"/>
    </head>

    <%@ include file="../../webspecifics2.jsp"%> 
    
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

            document.EmasVolFrm.SetKey.value = setKeyDB(getNewDate, getSetDate);

            form.submit();

            return true;	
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

                document.location = "EMAS_Volume_Configuration.jsp?SelRoad="+selRoad+"&datebox1="+datebox1+"&datebox2="+datebox2+"&RepType="+reptype+'&rptType=<%=rptType%>';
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

    <jsp:useBean id="MYdboBean" scope="page" class="itpt.stm.DboBean"></jsp:useBean>

    <body>

        <%
            p_camId1=request.getParameter("SelCamId1");
                p_camId2=request.getParameter("SelCamId2");

                String hr="", mi="", temp="";
                int	i=0;
        %>


        <div align="center">

            <div align="center" style="width: 1024px;">
                
            <br>
            <p><b><font color="#000000" size="3" face="Arial">Expressway Volume Calculation by Camera ID</font></b></p>
            <br>
            <table>
                <tr>
                    <td align="left">
                    <ol>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Select Report Type.</li></font>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Select an Expressway.</li></font>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Select Camera IDs for two directions.</li></font>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Select Start Date and End Date.</li></font>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Click "Submit" button to generate report.</font> </li>
                    </ol>
                    </td>
                </tr>
            </table>
            <br>

            <form name="EmasVolFrm" method="POST" action="<%=EMASDir%>RepGenEMAS.jsp?Sel=24" target="_self">
                <table border="1" cellpadding="0" cellspacing="0" width="75%" style="border-style:1px ridge #2e4057">

                <tr>
                <td width="40%" height="30" align="center">
                <font face="Bookman Old Style" size="2" color="#2e4057"><b>Report Type:</b>&nbsp;
                <input type="radio" value="P" name="RepType" checked>Peak Hours &nbsp; 
                <input type="radio" value="D" name="RepType">Daily</font>
                </td>

                    <td width="60%" height="30" valign="middle" align="center"> <b>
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
                                        e.printStackTrace();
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
                    <td width="40%" height="30" align="center">
                    <b> <font face="Bookman Old Style" size="2" color="#2e4057">Direction </font> &nbsp;</b>
                    <input type="text" name="dir1" size="20" readonly value="<%=p_dir1Desc%>">
                    </td>
                    <td width="60%" height="30" align="center">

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
                                    str="SELECT A.EQUIP_ID EQUIP_ID,B.LOC_DESC LOC_DESC FROM V_KPE_MCE_EQUIP_MAPPING A, ";
                                    str=str+"(select eqt_id, dir, eway_code,loc_desc from gis_kpe_open_aidc ) B, IR_DIR D ";
                                    str=str+" WHERE A.EQUIP_ID = B.EQT_ID AND A.EQUIP_ID LIKE 'AIDC%' AND D.EWAY_CODE="+ewayCode+" AND D.DIR_ID = 1";
                                    str=str+" AND B.DIR = D.DIR_ID AND B.EWAY_CODE = D.EWAY_CODE  order by A.EQUIP_ID ";	
                                    }
					 else if (ewaylab.equals("MCE")) {
                                    str="SELECT A.EQUIP_ID EQUIP_ID,B.LOC_DESC LOC_DESC FROM V_KPE_MCE_EQUIP_MAPPING A, ";
                                    str=str+"(select eqt_id, dir, eway_code,loc_desc from gis_kpe_open_aidc ) B, IR_DIR D ";
                                    str=str+" WHERE A.EQUIP_ID = B.EQT_ID AND A.EQUIP_ID LIKE 'MIDC%'  AND D.EWAY_CODE="+ewayCode+" AND D.DIR_ID = 1";
                                    str=str+" AND B.DIR = D.DIR_ID AND B.EWAY_CODE = D.EWAY_CODE  order by A.EQUIP_ID ";	
                                    }
                                    else 
                                    {
                                    str="SELECT A.EQUIP_ID EQUIP_ID,B.LOC_DESC LOC_DESC FROM EMAS_EQUIP_MAP A, GIS_FELS_TRAFFIC_ATTR B, IR_DIR D ";
                                    str=str+" WHERE A.EQUIP_ID = B.EQT_ID AND D.EWAY_CODE="+ewayCode+" AND D.DIR_ID = 1";
                                    str=str+" AND B.DIR = D.DIR_ID AND B.EWAY_CODE = D.EWAY_CODE AND B.EQT_TYPE in ('wcs', 'dtt') order by A.EQUIP_ID ";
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
                                        e.printStackTrace();
                                    }
                                    MYdboBean.takeDown();		

                    %>       

                </select> </td>

                </tr>
                <%} if(p_dir2.equals("2")){%>

                <tr>
                    <td width="40%" height="30" align="center">
                    <b> <font face="Bookman Old Style" size="2" color="#2e4057">Direction </font> &nbsp;</b>
                    <input type="text" name="dir2" size="20" readonly value="<%=p_dir2Desc%>">
                    </td>
                    <td width="60%" height="30" align="center">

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
                                    str="SELECT A.EQUIP_ID EQUIP_ID,B.LOC_DESC LOC_DESC FROM V_KPE_MCE_EQUIP_MAPPING A, ";
                                    str=str+"(select eqt_id, dir, eway_code,loc_desc from gis_kpe_open_aidc ) B, IR_DIR D ";
                                    str=str+" WHERE A.EQUIP_ID = B.EQT_ID AND A.EQUIP_ID LIKE 'AIDC%' AND D.EWAY_CODE="+ewayCode+" AND D.DIR_ID = 2";
                                    str=str+" AND B.DIR = D.DIR_ID AND B.EWAY_CODE = D.EWAY_CODE  order by A.EQUIP_ID ";	
                                    }
                                    else if (ewaylab.equals("MCE")) {
                                    str="SELECT A.EQUIP_ID EQUIP_ID,B.LOC_DESC LOC_DESC FROM V_KPE_MCE_EQUIP_MAPPING A, ";
                                    str=str+"(select eqt_id, dir, eway_code,loc_desc from gis_kpe_open_aidc ) B, IR_DIR D ";
                                    str=str+" WHERE A.EQUIP_ID = B.EQT_ID AND A.EQUIP_ID LIKE 'MIDC%' AND D.EWAY_CODE="+ewayCode+" AND D.DIR_ID = 2";
                                    str=str+" AND B.DIR = D.DIR_ID AND B.EWAY_CODE = D.EWAY_CODE  order by A.EQUIP_ID ";	
                                    }
                                    else 
                                    {						
                                    str="SELECT A.EQUIP_ID EQUIP_ID,B.LOC_DESC LOC_DESC FROM EMAS_EQUIP_MAP A, GIS_FELS_TRAFFIC_ATTR B, IR_DIR D ";
                                    str=str+" WHERE A.EQUIP_ID = B.EQT_ID AND D.EWAY_CODE="+ewayCode +" AND D.DIR_ID =2 ";
                                    str=str+" AND B.DIR = D.DIR_ID AND B.EWAY_CODE = D.EWAY_CODE AND B.EQT_TYPE in ('dtt','wcs') order by A.EQUIP_ID ";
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
                                        e.printStackTrace();
                                    }
                                    MYdboBean.takeDown();		

                    %>       

                </select> </td>

                </tr>
                    <%}%>
                <tr>
                    <td width="40%" height="30" align="center" >
                        <b> <font face="Bookman Old Style" size="2" color="#2e4057">From </font> &nbsp;</b>
                        <input type="text" id="jDatepicker" name="datebox1" size="10" maxlength="10" value="dd/mm/yyyy" onFocus="if(this.value == this.defaultValue) this.value = ''">

                    </td>

                    <td width="60%" height="30" align="center" >
                        <b> <font face="Bookman Old Style" size="2" color="#2e4057">To </font> &nbsp;</b>
                        <input type="text" id="jDatepicker2" name="datebox2" size="10" maxlength="10" value="dd/mm/yyyy" onFocus="if(this.value == this.defaultValue) this.value = ''">

                    </td>
                </tr>

                </table>
		<input type="hidden" name="token" value="">
                <input type="hidden" name="SetKey" value="">
                <input type="hidden" name="SelEwayName" value="<%=ewaylab%>">
                <input type="hidden" name="Selsetroad" value="<%=p_setroad%>">
                <input type="hidden" name="Selsetdir1" value="<%=p_dir1Desc%>">
                <input type="hidden" name="Selsetdir2" value="<%=p_dir2Desc%>">
                <input type="hidden" name="stmRequestor" value="<%=sessionUtil.getUser().getRealName()%>">

            </form>


            <p align="center">
                <input type="button" value="Submit" id="jButton" tabindex="3" onClick="javascript: return validateForm(EmasVolFrm,this.id);">
            </p>

            <script>assignValue()</script>
            
            </div>
                
        </div>

    </body>

</html>
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          