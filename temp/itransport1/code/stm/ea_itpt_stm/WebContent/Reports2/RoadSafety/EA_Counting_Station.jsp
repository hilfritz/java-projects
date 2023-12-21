<%-- 
    Document    : EA_Counting_Station.jsp
    Created     : Feb 8, 2012, 10:46:05 AM
    Author      : Harvy Torres
    History     : 

    Date           User        Comments
    23.05.2012      HT         <UI-DB> Modified. Added for DB TIDM Switching 
    29.05.2012      HT         <UI> Fixes for the date 
--%>

<%@ include file="../../websession.jsp"%>

<%	
	String p_selroad="";
	String p_setroad="";
	String p_datebox1="";
	String p_datebox2="";	
	String p_interval="";	
	String roadName="";
	String locCode="";
	String p_CBDStartHr="";
	String p_CBDStartMi="";
	String p_CBDEndHr="";
	String p_CBDEndMi="";
			
	p_selroad=request.getParameter("SelRoad");
	p_datebox1=request.getParameter("datebox1");
	p_datebox2=request.getParameter("datebox2");
	p_interval=request.getParameter("SelInterval");
	p_CBDStartHr=request.getParameter("CBDStartHr");
	p_CBDStartMi=request.getParameter("CBDStartMi");
	p_CBDEndHr=request.getParameter("CBDEndHr");
	p_CBDEndMi=request.getParameter("CBDEndMi");
	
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
        <meta name="GENERATOR" content="Microsoft FrontPage 5.0">
        <meta name="ProgId" content="FrontPage.Editor.Document">
        <title>Road Safety Eng - EMAS Arterial Configuration</title>
        <link type="text/css" href="../../css/jspPages.css" rel="Stylesheet"/>
    </head>

    <%@ include file="../../webspecifics2.jsp"%> 
    
    <script language="javascript">
        function reloadForm(SelRoad,datebox1,datebox2,CBDStartHr,CBDStartMi,CBDEndHr,CBDEndMi){
                
                var inv;

                if (document.CtStnCfgFrm.SelInterval[0].checked==true) inv="5";
                else if (document.CtStnCfgFrm.SelInterval[1].checked==true) inv="15"; 	
                else inv="30"; 	
                
                document.location = "<%=RoadSafetyDir%>EA_Counting_Station.jsp<%= paramStr %>&SelRoad="+SelRoad+"&datebox1="+datebox1+"&datebox2="+datebox2+"&CBDStartHr="+CBDStartHr+"&CBDStartMi="+CBDStartMi+"&CBDEndHr="+CBDEndHr+"&CBDEndMi="+CBDEndMi+"&SelInterval="+inv;
        }  
        
        function assignValue(){
                var setea = CtStnCfgFrm.Selsetea.value;
                if ("<%=p_selroad%>"=="")
                {
                        document.CtStnCfgFrm.SelRoad.value=setea;
                }
                else{document.CtStnCfgFrm.SelRoad.value="<%=p_selroad%>";}
                document.CtStnCfgFrm.datebox1.value="<%=p_datebox1%>";
                document.CtStnCfgFrm.datebox2.value="<%=p_datebox2%>";

                <% if (p_CBDStartHr != null) { %>
                document.CtStnCfgFrm.CBDStartHr.value="<%=p_CBDStartHr%>";
                <% } %>
                <% if (p_CBDStartMi != null) { %>
                document.CtStnCfgFrm.CBDStartMi.value="<%=p_CBDStartMi%>";
                <% } %>
                <% if (p_CBDEndHr != null) { %>
                document.CtStnCfgFrm.CBDEndHr.value="<%=p_CBDEndHr%>";
                <% } %>
                <% if (p_CBDEndMi != null) { %>
                document.CtStnCfgFrm.CBDEndMi.value="<%=p_CBDEndMi%>";
                <% } %>

                if ("<%=p_interval%>"=="5")    
                        document.CtStnCfgFrm.SelInterval[0].checked=true; 
                else if ("<%=p_interval%>"=="15") 
                        document.CtStnCfgFrm.SelInterval[1].checked=true;  
                else if ("<%=p_interval%>"=="30") 
                        document.CtStnCfgFrm.SelInterval[2].checked=true; 
                else 
                        document.CtStnCfgFrm.SelInterval[0].checked=true; 
        }

        function validateForm(form,button)
        {
            var splitDt1 = null;
            var getSetDate = null;
            var getNewDate = new Date();
            var equip = form.SelDetId.value;
            
            if (equip == null || equip == "")
            {
                alert("Camera Id cannot be null or blank.");
                form.SelDetId.focus();
                return false;
            }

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

            document.CtStnCfgFrm.SetKey.value = setKeyDB(getNewDate, getSetDate);

            form.submit();

            return true;	
        }
    </script>


    <jsp:useBean id="MYdboBean" scope="page" class="itpt.stm.DboBean"></jsp:useBean>

    <body>


    <div align="center">

        <div align="center" style="width: 1024px;">

        <br>
        <p><b><font color="#000000" size="3" face="Arial">ROAD SAFETY - EMAS Arterial Counting Station Report</font></b></p>

        <br>
        <table border="0" cellpadding="0" cellspacing="0" >

        <tr>

            <td align="left">
                <ol>
                    <font face="Bookman Old Style" size="2" color="#000000"><li>Select a Road.</li></font>
                    <font face="Bookman Old Style" size="2" color="#000000"><li>Select Camera Id.</li></font>
                    <font face="Bookman Old Style" size="2" color="#000000"><li>Select Date.[Maximum of 1 month]</li></font>
                    <font face="Bookman Old Style" size="2" color="#000000"><li>Select range of time from '0000' to '2400'.</li></font>
                    <font face="Bookman Old Style" size="2" color="#000000"><li>Choose any of the interval.</li></font>
                    <font face="Bookman Old Style" size="2" color="#000000"><li>Click "Submit" button to generate report.</li></font>
                </ol>
            </td>

        </tr>

        </table>

        <br>
  
        <form name="CtStnCfgFrm" method="POST" action="<%=RoadSafetyDir%>RepGenRoadSafety.jsp?Sel=3" target="_self">
        
            <table border="1" cellpadding="0" cellspacing="0" width="900" style="border-style:1px ridge #2e4057">  
                
                <tr>      
                    <td width="100%" height="30" colspan="2" valign="middle" align="center"> <b>
                    <font face="Bookman Old Style" size="2" color="#2e4057">Select Road &nbsp; </font></b>        
                    <select size="1" width="40%" name="SelRoad" onchange="javascript:reloadForm(SelRoad.value,datebox1.value,datebox2.value,CBDStartHr.value,CBDStartMi.value,CBDEndHr.value,CBDEndMi.value);">        
                    <%		
                                    String vcode="";
                                    String vname="";
                                    String str2="";int lncnt = 0;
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

                                                                    if (lncnt == 0){
                                                                        p_setroad = vcode; lncnt =lncnt+1;
                                                                    }

                                                                    %> <option value="<%=vcode%>"><%=vcode%></option><%	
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

                <tr>
                    <td width="100%" colspan="2" height="30" align="center">
                    <b> <font face="Bookman Old Style" size="2" color="#2e4057">Camera Id </font></b> &nbsp;
                        <select size="1" width="15%" name="SelDetId" >

                        <%	       
                                String eqtId="";
                                        String str="";		
                                        if(p_setroad==null){p_setroad="";}
                                    String locDesc= (request.getParameter("SelRoad") != null) ? request.getParameter("SelRoad") : p_setroad;	
                                        roadName = 	locDesc;
                                        str = "SELECT a.EQT_ID, b.location_description LOC_DESC from GIS_EA_FELS_ATTR a, eac_equipment b where a.eqt_id = b.eqpt_code and  ";
                                        str = str + " a.eqt_type= 'det' and b.location_description like '%" + ((locDesc.trim().length()>0)?locDesc.substring(1,locDesc.length()-1):"@@@@@@@@@@")+ "%' order by a.eqt_id"; 

                                        MYdboBean.setSQLQuery(str);

                                        try{
                                                MYdboBean.makeConnection();												// connect
                                                if(MYdboBean.checkStatement()){											// create stmt
                                                        if(MYdboBean.RunQuery()){											// exe. query, get rs
                                                                while(MYdboBean.getNextRec()){									// while get net rec
                                                                        eqtId = MYdboBean.getStrColumn("EQT_ID");
                                            locDesc=MYdboBean.getStrColumn("LOC_DESC");
                                                                        %>
                                                                        <option value="<%=eqtId%>"><%=eqtId%>-<%=locDesc%></option>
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
                    <td width="50%"  height="30" align="center">
                    <b> <font face="Bookman Old Style" size="2" color="#2e4057">From </font> &nbsp;</b>
                    <input type="text" name="datebox1" id="from" size="10" maxlength="10" value="dd/mm/yyyy" readonly="readonly" onclick="this.value=''">
                            &nbsp;&nbsp;&nbsp;
                    <b> <font face="Bookman Old Style" size="2" color="#2e4057">To </font> &nbsp;</b>
                    <input type="text" name="datebox2" id="to" size="10" maxlength="10" value="dd/mm/yyyy" readonly="readonly" onclick="this.value=''">

                    </td>

                    <td width="50%"  height="30">
                        <p align="center"><b><font face="Bookman Old Style" size="2" color="#2e4057">
                        From&nbsp;<select size="1" name="CBDStartHr" onchange="setFromStartTime(document.CtStnCfgFrm.CBDStartHr,document.CtStnCfgFrm.CBDStartMi,document.CtStnCfgFrm.CBDEndHr,document.CtStnCfgFrm.CBDEndMi,document.CtStnCfgFrm.SelInterval);">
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
                        </select>&nbsp;Hr&nbsp;<select size="1" name="CBDStartMi" onchange="setFromStartTime(document.CtStnCfgFrm.CBDStartHr,document.CtStnCfgFrm.CBDStartMi,document.CtStnCfgFrm.CBDEndHr,document.CtStnCfgFrm.CBDEndMi,document.CtStnCfgFrm.SelInterval);">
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
                    </select>&nbsp;Minute&nbsp;&nbsp;&nbsp;&nbsp;
                        To&nbsp;<select size="1" name="CBDEndHr" onchange="loadCmbBxHr(document.CtStnCfgFrm.CBDStartHr,document.CtStnCfgFrm.CBDStartMi,document.CtStnCfgFrm.CBDEndHr,document.CtStnCfgFrm.CBDEndMi,document.CtStnCfgFrm.SelInterval);">
                            <% 
                                for(int x = 0; x<25; x++){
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
                    <td width="100%" align="center" colspan="2" height="30">
                        <font face="Bookman Old Style" size="2" color="#2e4057"><b>Interval&nbsp;</b>
                        <input type="radio" value="15" onclick="setFromRadioButton(document.CtStnCfgFrm.CBDStartHr,document.CtStnCfgFrm.CBDStartMi,document.CtStnCfgFrm.CBDEndHr,document.CtStnCfgFrm.CBDEndMi,document.CtStnCfgFrm.SelInterval);" name="SelInterval" checked>15 mins&nbsp;
                        <input type="radio" value="30" onclick="setFromRadioButton(document.CtStnCfgFrm.CBDStartHr,document.CtStnCfgFrm.CBDStartMi,document.CtStnCfgFrm.CBDEndHr,document.CtStnCfgFrm.CBDEndMi,document.CtStnCfgFrm.SelInterval);" name="SelInterval" >30 mins&nbsp;
                        <input type="radio" value="60" onclick="setFromRadioButton(document.CtStnCfgFrm.CBDStartHr,document.CtStnCfgFrm.CBDStartMi,document.CtStnCfgFrm.CBDEndHr,document.CtStnCfgFrm.CBDEndMi,document.CtStnCfgFrm.SelInterval);" name="SelInterval">1 hour
                        </font>
                    </td>           
                </tr>         
            </table>
            
            <input type="hidden" name="SelRoadName" value="<%=roadName%>">
            <input type="hidden" name="Selsetea" value="<%=p_setroad%>">
            <input type="hidden" name="SetKey" value="">
			<input type="hidden" name="token" value="">
            
        </form>
                    
        <p align="center">
            <input type="submit" value="Submit" name="B1" id="jButton" tabindex="3" onClick="javascript: return validateForm(CtStnCfgFrm,this.id);" >
        </p>

        <script>assignValue()</script>

        </div>
            
    </div>
        
    </body>

</html>
