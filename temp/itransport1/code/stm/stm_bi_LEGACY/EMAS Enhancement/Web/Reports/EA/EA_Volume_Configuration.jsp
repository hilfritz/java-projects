<%-- 
    Document    : EA812_VolCfg.jsp
    Created     : Feb 8, 2012, 10:46:05 AM
    Author      : Harvy Torres
    Description : Report for EA Volume Calculations by Camera ID
    History     : 
    
    Date           User        Comments
    15.05.2012      HT         Modified. 
    21.05.2012      HT         * Remove the validating of the date as this will cause to generate error.
                               * Remove the checking of function access as it it is no longer needed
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
	String p_eaname="";
	
	String str="";
	String camId="";
	String locDesc="";
	String eaCode="";
		        		
	p_selroad=request.getParameter("SelRoad");
	p_datebox1=request.getParameter("datebox1");
	p_datebox2=request.getParameter("datebox2");
	p_reptype=request.getParameter("RepType");
	p_camId1=request.getParameter("SelCamId1");
	p_camId2=request.getParameter("SelCamId2");
	
	p_dir1Desc=request.getParameter("dir1");
	p_dir2Desc=request.getParameter("dir2");
	
	if (p_selroad==null)
		p_selroad="";	
	if (p_datebox1==null)
		p_datebox1="dd/mm/yyyy";
	if (p_reptype==null)
		p_reptype="";		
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
        <title>Road Safety Eng - EMAS Arterial Volume Configuration</title>
        <link type="text/css" href="../../css/jspPages.css" rel="Stylesheet"/>
    </head>
            
    <%@ include file="../../webspecifics.jsp"%> 

    <script language="javascript">
        function validateForm(form)
        {
            var splitDt1 = null;
            var getSetDate = null;
            var getNewDate = new Date();

            if (form.datebox1.value == "" || form.datebox1.value == "dd/mm/yyyy")
            {
                displayStartDateAlarm();
                form.datebox1.focus();
                return false;
            }else if (form.datebox2.value == "" || form.datebox2.value == "dd/mm/yyyy")
            {
                displayEndDateAlarm();
                form.datebox2.focus();
                return false;
            }
            
            splitDt1 = form.datebox1.value.split("/");

            getSetDate = new Date(splitDt1[2], (splitDt1[1]-1), splitDt1[0]);

            document.EaVolFrm.SetKey.value = setKeyDB(getNewDate, getSetDate);

            form.submit();

            return true;	
        }

        function reloadForm(selRoad,datebox1,datebox2){

            var reptype;
            if (document.EaVolFrm.RepType[0].checked==true)
                    reptype="P";
            else
                    reptype="D"; 	

            document.location = "<%=EMASArterialDir%>EA_Volume_Configuration.jsp?SelRoad="+selRoad+"&datebox1="+datebox1+"&datebox2="+datebox2+"&RepType="+reptype+'&rptType=<%=rptType%>';
        }        

        function assignValue(){
            
            var setEA=document.EaVolFrm.SelSetEA.value;

            if ("<%=p_selroad%>"=="")
            {
                    document.EaVolFrm.SelRoad.value=setEA;
            }
            else
            {
                    document.EaVolFrm.SelRoad.value="<%=p_selroad%>";
            }
            document.EaVolFrm.datebox1.value="<%=p_datebox1%>";

            document.EaVolFrm.datebox2.value="<%=p_datebox2%>";

            if ("<%=p_reptype%>"=="P"||"<%=p_reptype%>"==null||"<%=p_reptype%>"=="") 
                    document.EaVolFrm.RepType[0].checked=true; 
            else
                    document.EaVolFrm.RepType[1].checked=true;     	

        }
    </script>
    
    <jsp:useBean id="MYdboBean" scope="page" class="itpt.stm.DboBean"></jsp:useBean>

    <body>

        <%
            p_camId1=request.getParameter("SelCamId1");
            p_camId2=request.getParameter("SelCamId2");
            eaCode=request.getParameter("SelRoad");
        %>
        
        <div align="center">

            <div align="center" style="width: 1024px;">
                
            <br>
            <p><b><font color="#000000" size="3" face="Arial">EMAS Arterial Volume Calculation by Camera IDs</font></b></p>
            <br>
            <table>
                <tr>
                    <td align="left">
                    <ol>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Select report type.</li></font>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Select an EMAS Arterial Corridor.</li></font>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Select Camera IDs for two directions.</li></font>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Select Start Date and End Date.</li></font>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Click "Submit" button to generate report.</li></font>
                    </ol>
                    </td>
                </tr>
            </table>
            <br>
   
            <form name="EaVolFrm" method="POST" action="<%=EMASArterialDir%>RepGenEMASArterial.jsp?Sel=12" target="_self">

                <table border="1" cellpadding="0" cellspacing="0" width="80%" style="border-style:1px ridge #2e4057">
                    <tr>
                        <td width="50%" height="30" align="center">
                        <font face="Bookman Old Style" size="2" color="#2e4057"><b>Report Type:</b>&nbsp;
                        <input type="radio" value="P" name="RepType" checked>Peak Hours &nbsp; 
                        <input type="radio" value="D" name="RepType">Daily</font>
                        </td>

                        <td width="50%" height="30" valign="middle" align="center"> <b>
                        <font face="Bookman Old Style" size="2" color="#2e4057">Select Emas Arterial &nbsp; </font></b>

                        <select size="1" width="40%" name="SelRoad" onchange="javascript:reloadForm(SelRoad.value,datebox1.value,datebox2.value);">        
                        <%	
                                        String vcode="";
                                        String vname="";
                                        int cntline = 0;
                                        MYdboBean.setSQLQuery("SELECT distinct EAC_ID,EAC_DESC FROM EAC_CONFIG order by EAC_DESC");	// prepare sql
                                        try{
                                                MYdboBean.makeConnection();												// connect
                                                if(MYdboBean.checkStatement()){											// create stmt
                                                        if(MYdboBean.RunQuery()){											// exe. query, get rs
                                                                while(MYdboBean.getNextRec()){									// while get net rec
                                                                        vcode = MYdboBean.getStrColumn("EAC_ID");							
                                                                        vname = MYdboBean.getStrColumn("EAC_DESC");
                                                                        if (cntline==0){
                                                                                p_setroad=vcode;
                                                                                cntline=cntline+1;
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
                    </select> </td>
                    </tr>

                    <%		
                                String vDesc="";
                                        String vDir="";

                                        eaCode=request.getParameter("SelRoad");
                                        if (eaCode==null){eaCode=p_setroad;}

                                        MYdboBean.setSQLQuery("SELECT DISTINCT DIR_ID,DIR_DESC,EAC_DESC FROM EAC_DIR where EAC_ID="+eaCode);	// prepare sql
                                        try{
                                                MYdboBean.makeConnection();												// connect
                                                if(MYdboBean.checkStatement()){											// create stmt
                                                        if(MYdboBean.RunQuery()){											// exe. query, get rs
                                                                while(MYdboBean.getNextRec()){									// while get net rec
                                                                        vDir = MYdboBean.getStrColumn("DIR_ID");
                                                                        vDesc =MYdboBean.getStrColumn("DIR_DESC");
                                                                        p_eaname=MYdboBean.getStrColumn("EAC_DESC");
                                                                        if (vDir.equals("1"))
                                                                        {	
                                                                                p_dir1Desc=vDesc;
                                                                                p_dir1=vDir;	
                                                                        }	
                                                                        else 
                                                                        {
                                                                                p_dir2Desc=vDesc;
                                                                                p_dir2=vDir;	
                                                                        }								
                                                                }					
                                                        }
                                                }				
                                        }catch(Exception e){
                                            MYdboBean.takeDown();
                                            e.printStackTrace();
                                        }
                                        MYdboBean.takeDown();		
                                        if (p_dir1.equals("1")){
                    %>       

                    <tr>
                        <td height="30" align="center" colspan="2">
                        <b> <font face="Bookman Old Style" size="2" color="#2e4057">Direction 1: </font> &nbsp;</b>
                        <input type="text" name="dir1" size="25" value="<%=p_dir1Desc%>" readonly="readonly">
                        </td>
                    </tr>
                    
                    <tr>
                        <td height="30" align="center" colspan="2">

                        <b> <font face="Bookman Old Style" size="2" color="#2e4057">Camera Id </font> &nbsp;</b>
                        <select size="1" width="15%" name="SelCamId1" >

                        <%				  
                                        str="SELECT A.EQT_ID, nvl(B.LOCATION_DESCRIPTION,A.LOC_DESC) LOC_DESC FROM GIS_EA_FELS_ATTR A, EAC_EQUIPMENT B ";
                                        str = str+" where A.EQT_ID = B.EQPT_CODE(+) AND A.EQT_TYPE='det' and A.EAC_CODE=";
                                        str = str+eaCode+" and A.DIR=1 order by A.EQT_ID";	

                                        MYdboBean.setSQLQuery(str);

                                        try{
                                                MYdboBean.makeConnection();	// connect
                                                if(MYdboBean.checkStatement()){	// create stmt
                                                        if(MYdboBean.RunQuery()){											// exe. query, get rs
                                                                while(MYdboBean.getNextRec()){									// while get net rec
                                                                        camId = MYdboBean.getStrColumn("EQT_ID");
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
                                                        <script>popMsg("Database Access Error"+e.getMessage())</script> 
                                                <%
                                        }
                                        MYdboBean.takeDown();		

                        %>       

                    </select> </td>

                    </tr>
                    <%}  if(p_dir2.equals("2")){%>
                    <tr>
                        <td height="30" align="center" colspan="2">
                        <b> <font face="Bookman Old Style" size="2" color="#2e4057">Direction 2: </font> &nbsp;</b>
                        <input type="text" name="dir2" size="25" value="<%=p_dir2Desc%>" readonly="readonly">
                        </td>
                    </tr>
                    
                    <tr>
                        <td height="30" align="center" colspan="2">

                        <b> <font face="Bookman Old Style" size="2" color="#2e4057">Camera Id </font> &nbsp;</b>
                        <select size="1" width="15%" name="SelCamId2" >

                        <%	
                                        str="SELECT A.EQT_ID, nvl(B.LOCATION_DESCRIPTION,A.LOC_DESC) LOC_DESC FROM GIS_EA_FELS_ATTR A, EAC_EQUIPMENT B ";
                                        str = str+" where A.EQT_ID = B.EQPT_CODE(+) AND A.EQT_TYPE='det' and A.EAC_CODE=";
                                        str = str+eaCode+" and A.DIR=2 order by A.EQT_ID";			

                                        MYdboBean.setSQLQuery(str);

                                        try{
                                                MYdboBean.makeConnection();												// connect
                                                if(MYdboBean.checkStatement()){											// create stmt
                                                        if(MYdboBean.RunQuery()){											// exe. query, get rs
                                                                while(MYdboBean.getNextRec()){									// while get net rec
                                                                        camId = MYdboBean.getStrColumn("EQT_ID");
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
                                                        <script>popMsg("Database Access Error"+e.getMessage())</script> 
                                                <%
                                        }
                                        MYdboBean.takeDown();		

                        %>       

                    </select> </td>    
                    </tr>
                        <%}%>
                    <tr>       
                        <td width="50%" height="30"  align="center" >
                            <b> <font face="Bookman Old Style" size="2" color="#2e4057">From </font> &nbsp;</b>
                            <input type="text" id="jDatepicker" name="datebox1" size="10" maxlength="10" readonly="readonly" onclick="this.value = ''"
                                value="dd/mm/yyyy" onFocus="if(this.value == this.defaultValue) this.value = ''">
                        </td>
                            <td width="50%" height="30"  align="center" >
                            <b> <font face="Bookman Old Style" size="2" color="#2e4057">To </font> &nbsp;</b>
                            <input type="text" id="jDatepicker2" name="datebox2" size="10" maxlength="10" readonly="readonly" onclick="this.value = ''"
                                value="dd/mm/yyyy" onFocus="if(this.value == this.defaultValue) this.value = ''">
                        </td>       
                    </tr>

                </table>

                <input type="hidden" name="SelEaName" value="<%=p_eaname%>">
                <input type="hidden" name="SelSetEA" value="<%=p_setroad%>">
                <input type="hidden" name="Selsetdir1" value="<%=p_dir1Desc%>">
                <input type="hidden" name="Selsetdir2" value="<%=p_dir2Desc%>">
                <input type="hidden" name="SetKey" value="">
                
            </form>

            <p align="center">
                <input type="button" value="Submit" id="jButton" tabindex="3" onClick="javascript: return validateForm(EaVolFrm);">
            </p>

            <script>assignValue()</script>

            </div>

        </div>

    </body>

</html>
