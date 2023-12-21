
<%@ include file="../websession.jsp"%>

<%
   if (!sessionUtil.hasFunctionAccess(FunctionTypeCode.REPORT.getKey(), "EA-012", rptType, true))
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
        <title>Road Safety Eng - EMAS Arterial Configuration</title>
        <link type="text/css" href="css/jspPages.css" rel="Stylesheet"/>
        <%@ include file="../webaddress.jsp"%> 
    </head>

    <script language="javascript">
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

        function popDisable(){
                alert('Please use the date icon to select a date');
                document.location = "<%=EAReport%>EA812_VolCfg.jsp";
        }

        function reloadForm(selRoad,datebox1,datebox2){

                var reptype;
                if (document.EaVolFrm.RepType[0].checked==true)
                        reptype="P";
                else
                        reptype="D"; 	

                document.location = "<%=EAReport%>EA812_VolCfg.jsp?SelRoad="+selRoad+"&datebox1="+datebox1+"&datebox2="+datebox2+"&RepType="+reptype+'&rptType=<%=rptType%>';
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
    
    <jsp:useBean id="MYdboBean" scope="page" class="itransport.stm.DboBean"></jsp:useBean>

    <body>

        <%
            p_camId1=request.getParameter("SelCamId1");
                p_camId2=request.getParameter("SelCamId2");
                eaCode=request.getParameter("SelRoad");

                String hr="", mi="", temp="";
                int	i=0;

        %>

        <div align="center">
            <br>
            <p><b><font color="#000000" size="3" face="Arial">EMAS Arterial Volume Calculation by Camera IDs</font></b></p>
            <br>
            <table>
                <tr>
                    <td align="left">
                    <ol>
                        <li><font face="Bookman Old Style" size="2" color="#000000">Select Report Type.</font></li>
                        <li><font face="Bookman Old Style" size="2" color="#000000">Select an EMAS Arterial.</font></li>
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

        <form name="EaVolFrm" method="POST" action="<%=EAReport%>DispatchEAL2.jsp?Sel=12" target="_blank">
            <table border="1" cellpadding="0" cellspacing="0" width="80%" style="border-style:1px ridge GRAY" bgcolor="#F2F2F2">

                <tr>
                <td width="35%" height="30" align="center">
                <font face="Bookman Old Style" size="2" color="#2e4057"><b>Report Type:</b>&nbsp;
                <input type="radio" value="P" name="RepType" checked>Peak Hours &nbsp; 
                <input type="radio" value="D" name="RepType">Daily</font>
                </td>

                    <td width="65%" height="30" valign="middle" bgcolor="#F2F2F2" align="center"> <b>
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
                                            %>
                                                    <script>popMsg('Access database error!!'+e.getMessage())</script>
                                            <%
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
                                            %>
                                                    <script>popMsg('Access database error!!'+e.getMessage())</script>
                                            <%
                                    }
                                    MYdboBean.takeDown();		
                                    if (p_dir1.equals("1")){
                %>       

                <tr>
                    <td width="35%" height="30" align="center" bgcolor="#F2F2F2">
                    <b> <font face="Bookman Old Style" size="2" color="#2e4057">Direction </font> &nbsp;</b>
                    <input type="text" name="dir1" size="25" value="<%=p_dir1Desc%>">
                    </td>
                    <td width="65%" height="30" align="center" bgcolor="#F2F2F2">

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
                    <td width="35%" height="30" align="center" bgcolor="#F2F2F2">
                    <b> <font face="Bookman Old Style" size="2" color="#2e4057">Direction </font> &nbsp;</b>
                    <input type="text" name="dir2" size="25" value="<%=p_dir2Desc%>">
                    </td>
                    <td width="65%" height="30" align="center" bgcolor="#F2F2F2">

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
                    <td width="35%" height="30"  align="center" bgcolor="#F2F2F2" >
                        <b> <font face="Bookman Old Style" size="2" color="#2e4057">From </font> &nbsp;</b>
                        <input type="text" id="jDatepicker" name="datebox1" size="10" maxlength="10" value="dd/mm/yyyy" onFocus="if(this.value == this.defaultValue) this.value = ''">
                    </td>
                        <td width="65%" height="30"  align="center" bgcolor="#F2F2F2" >
                        <b> <font face="Bookman Old Style" size="2" color="#2e4057">To </font> &nbsp;</b>
                        <input type="text" id="jDatepicker2" name="datebox2" size="10" maxlength="10" value="dd/mm/yyyy" onFocus="if(this.value == this.defaultValue) this.value = ''">
                    </td>       
                </tr>

            </table>
            
            <input type="hidden" name="SelEaName" value="<%=p_eaname%>">
            <input type="hidden" name="SelSetEA" value="<%=p_setroad%>">
            <input type="hidden" name="Selsetdir1" value="<%=p_dir1Desc%>">
            <input type="hidden" name="Selsetdir2" value="<%=p_dir2Desc%>">
            
        </form>

        </div>

        <p align="center">
            <input type="button" value="Submit" id="jButton" tabindex="3" onClick="javascript: return validateForm(EaVolFrm);">
        </p>

        <script>assignValue()</script>

    </body>

</html>
