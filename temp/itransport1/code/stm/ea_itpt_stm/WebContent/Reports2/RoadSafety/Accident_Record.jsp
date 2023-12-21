<%-- 
    Document    : Accident_Record.jsp
    Created     : Feb 8, 2012, 10:46:05 AM
    Author      : Harvy Torres
    History     : 

    Date           User        Comments
    23.05.2012      HT         Modified.

--%>

<%@ include file="../../websession.jsp"%>

<%	
	String selroadtype="", RoadDesc="";
	String p_datebox1 = (request.getParameter("datebox1") == null) ? "dd/mm/yyyy" : request.getParameter("datebox1");
	String p_datebox2 = (request.getParameter("datebox2") == null) ? "dd/mm/yyyy" : request.getParameter("datebox2");
%>	

<html>
    
    <head>
        <meta http-equiv="Content-Language" content="en-us">
        <meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
        <meta name="GENERATOR" content="Microsoft FrontPage 5.0">
        <meta name="ProgId" content="FrontPage.Editor.Document">
        <title>Road Safety Eng - Expressway & Arterial Configuration</title>
        <link rel="stylesheet" href="../../css/jspPages.css" type="text/css" />
    </head>
    
    <%@ include file="../../webspecifics2.jsp"%> 
    
    <script language="javascript">
        function reloadForm(rad,datebox1,datebox2){
                var SelRoadType = rad.value;
                document.location = "<%=RoadSafetyDir%>Accident_Record.jsp<%= paramStr %>&SelRoadType="+SelRoadType+"&datebox1="+datebox1+"&datebox2="+datebox2;
        }        

        function assignValue(){         
                document.CtStnCfgFrm.datebox1.value="<%=p_datebox1%>";
                document.CtStnCfgFrm.datebox2.value="<%=p_datebox2%>";
        }

        function checkLocOptions()
        {
            var selRecord = document.getElementById('SelRoad');

            if( selRecord.options[0] == null)
            {
                document.location="<%=RoadSafetyDir%>Accident_Record_Report.jsp<%= paramStr %>";
                alert('Select another road, no record like selected road name');
            }
        }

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
                
                document.CtStnCfgFrm.SetKey.value = setKeyDB(getNewDate, getSetDate);

                form.submit();

                return true;	
        }
    </script>
    
    <jsp:useBean id="MYdboBean" scope="page" class="itpt.stm.DboBean"></jsp:useBean>

    <body>

    <%       
        selroadtype = request.getParameter("SelRoadType");
        RoadDesc = request.getParameter("selRoadDesc");

        if(selroadtype==null){
                selroadtype="";
        }
        if(RoadDesc==null)
        {
                RoadDesc="";
        }
        RoadDesc = RoadDesc.toUpperCase();
    %>

    <div align="center">

        <div align="center" style="width: 1024px;">

        <br>
        <p><b><font color="#000000" size="3" face="Arial">ROAD SAFETY - Accident Records on Expressway and Arterial Road Report</font></b></p>
        <br>
        <table border="0" cellpadding="0" cellspacing="0" >

        <tr>

            <td align="left">
                <ol>
                    <font face="Bookman Old Style" size="2" color="#000000"><li>Select Road</li></font>
                    <font face="Bookman Old Style" size="2" color="#000000"><li>Enter Start and End Date</li></font>
                    <font face="Bookman Old Style" size="2" color="#000000"><li>Enter Start and End Time</li></font>
                    <font face="Bookman Old Style" size="2" color="#000000"><li>Click "Submit" button to generate report.</li></font>
                </ol>
            </td>

        </tr>

        </table>

        <form name="CtStnCfgFrm" method="POST" action="<%=RoadSafetyDir%>RepGenRoadSafety.jsp?Sel=4" target="__self">
            <table border="1" cellpadding="0" cellspacing="0" width="900" style="border-style:1px ridge #2e4057">
                <tr>
                <td width="100%" align="center" colspan="2" height="30"><font face="Bookman Old Style" size="2" color="#2e4057"><b>Selected Road Type&nbsp;</b>
                <% if(selroadtype==null || selroadtype.equals("") || selroadtype.equals("0")){ %>
                            <input type="radio" value="0" name="RoadType" checked disabled>Expressway&nbsp;
                    <%} else {%>
                            <input type="radio" value="0" name="RoadType" disabled>Expressway&nbsp;  
                    <%}
                    if(selroadtype.equals("2")){%>
                            <input type="radio" value="2" name="RoadType" checked disabled>Arterial Road&nbsp;
                    <%}else { %>
                            <input type="radio" value="2" name="RoadType" disabled>Arterial Road&nbsp;
                    <%}
                    if(selroadtype.equals("4")){%>	
                            <input type="radio" value="4" name="RoadType" checked disabled>All
                    <%}else{ %>
                            <input type="radio" value="4" name="RoadType" disabled>All
                    <%} %>		           
                </font></td></tr> 
                <tr>      
                    <td width="100%" height="30" valign="middle" align="center" colspan=2> <b>
                    <font face="Bookman Old Style" size="2" color="#2e4057">Select Road &nbsp; </font></b>        
                    <select size="1" width="40%" name="SelRoad">        
                    <%	
                                    String vcode="";String vdesc="";
                                    String vname="";
                                    String str="";
                                    if(selroadtype==null || selroadtype.equals("") || selroadtype.equals("0") || selroadtype.equals("4")){
                                            str="SELECT EWAY_CODE, EWAY_LAB, DECODE(EWAY_LAB,'TUN','CTE TUNNEL',EWAY_LAB) EWAYNAME FROM EWAY_CONFIG where decode(eway_lab,'TUN','CTE TUNNEL',eway_lab) like '%";
                                            str=str+RoadDesc;
                                            str=str+"%' order by 3";
                                        MYdboBean.setSQLQuery(str);	// prepare sql
                                        try{
                                                MYdboBean.makeConnection();												// connect
                                                if(MYdboBean.checkStatement()){											// create stmt
                                                        if(MYdboBean.RunQuery()){											// exe. query, get rs
                                                                while(MYdboBean.getNextRec()){									// while get net rec
                                                                        vcode = MYdboBean.getStrColumn("EWAY_CODE");												
                                                                        vname = MYdboBean.getStrColumn("EWAY_LAB");	
                                                                        vdesc = MYdboBean.getStrColumn("EWAYNAME");	
                                                                        %>
                                                                        <option value="<%=vname%>"><%=vdesc%></option>
                                                                        <%											
                                                                }					
                                                        }
                                                }				
                                        }catch(Exception e){
                                            MYdboBean.takeDown();
                                            e.printStackTrace();
                                        }
                                    }
                                    if(selroadtype.equals("2") || selroadtype.equals("4")){
                                            str="SELECT DISTINCT ROADCODE, ROADNAME FROM GIS_CARRIAGEWAY where (CAT='CATB' or CAT='CATC' or CAT='CATD' or CAT='CATE') and upper(roadname) like '%";
                                            str=str+RoadDesc;
                                            str=str+"%' order by ROADNAME";
                                            MYdboBean.setSQLQuery(str);	// prepare sql
                                            try{
                                                    MYdboBean.makeConnection();												// connect
                                                    if(MYdboBean.checkStatement()){											// create stmt
                                                            if(MYdboBean.RunQuery()){											// exe. query, get rs
                                                                    while(MYdboBean.getNextRec()){									// while get net rec
                                                                            vcode = MYdboBean.getStrColumn("ROADCODE");												
                                                                            vname = MYdboBean.getStrColumn("ROADNAME");																				
                                                                            %>
                                                                            <option value="<%=vname%>"><%=vname%></option>
                                                                            <%											
                                                                    }					
                                                            }
                                                    }				
                                            }catch(Exception e){
                                                MYdboBean.takeDown();
                                                e.printStackTrace();
                                            }
                                    }			
                                    MYdboBean.takeDown();					
                            %>       
                <script> checkLocOptions()</script>
                </select> </td>
                </tr>

                <tr>                         	    
                    <td width="50%"  height="30" align="center">
                    <b> <font face="Bookman Old Style" size="2" color="#2e4057">From </font>&nbsp;</b>
                    <input type="text" id="jDatepicker" name="datebox1" size="10" maxlength="10" value="dd/mm/yyyy" readonly="readonly" onclick="this.value=''">

                    &nbsp;&nbsp;
                    
                    <b> <font face="Bookman Old Style" size="2" color="#2e4057">To </font> &nbsp;</b>
                    <input type="text" id="jDatepicker2" name="datebox2" size="10" maxlength="10" value="dd/mm/yyyy" readonly="readonly" onclick="this.value=''">

                    </td>

                    <td width="50%"  height="30">
                        <p align="center"><b><font face="Bookman Old Style" size="2" color="#2e4057">
                        Start&nbsp;<select size="1" name="CBDStartHr" onchange="checkCmbBxTimeNoIntvl(document.CtStnCfgFrm.CBDStartHr,document.CtStnCfgFrm.CBDStartMi,document.CtStnCfgFrm.CBDEndHr,document.CtStnCfgFrm.CBDEndMi,document.CtStnCfgFrm.SelInterval);">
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
                    </select>&nbsp;Hr&nbsp;<select size="1" name="CBDStartMi" onchange="checkCmbBxTimeNoIntvl(document.CtStnCfgFrm.CBDStartHr,document.CtStnCfgFrm.CBDStartMi,document.CtStnCfgFrm.CBDEndHr,document.CtStnCfgFrm.CBDEndMi,document.CtStnCfgFrm.SelInterval);">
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
                    </select>&nbsp;Minute&nbsp;&nbsp;&nbsp;&nbsp;
                    End&nbsp;<select size="1" name="CBDEndHr" onchange="loadCmbBxHrNoIntvl(document.CtStnCfgFrm.CBDStartHr,document.CtStnCfgFrm.CBDStartMi,document.CtStnCfgFrm.CBDEndHr,document.CtStnCfgFrm.CBDEndMi,document.CtStnCfgFrm.SelInterval);">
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
                                    for(int x = 10; x<60; x=x+5){
                                        if((x == 0) || (x <= 9)){
                                %>
                                            <option value="0<%=x%>">0<%=x%></option>
                                <%       
                                        }else if(x == 60){
                                %>
                                            <option value="00">00</option>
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
            </table>

            <input type="hidden" value="<%=selroadtype%>" name="SelRoadType"> 
            <input type="hidden" name="SetKey" value="">
			<input type="hidden" name="token" value="">
                
        </form>
            
            <p align="center">
                <input type="button" value="Submit" id="jButton" name="B1" tabindex="3" onClick="javascript: return validateForm(CtStnCfgFrm,this.id);">
                <input type="button" value="Return" id="jButton4" tabindex="3" name="B1" onClick="javascript:history.back()">
            </p>
            
        </div>
            
    </div>

    </body>

</html>
