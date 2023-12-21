<%-- 
    Document    : EMAS_LTM_Response_Performance.jsp
    Created     : Feb 8, 2012, 10:46:05 AM

    History     : 

    Date           User        Comments
    24.05.2012      HT         Modified 
--%>

<%@ include file="../../websession.jsp"%>

<%	
	String p_selroad="";
	String p_setroad="";
	String ewayCode="";
	String p_datebox1="";
	String p_datebox2="";
	String str="";		
	String p_start1="";
	String p_end1="";
	String p_start2="";
	String p_end2="";
	String p_start3="";
	String p_end3="";
	String p_start4="";
	String p_end4="";
	String p_start5="";
	String p_end5="";
	String p_res1="";
	String p_res2="";
	String p_res3="";
	String p_res4="";
	String p_res5="";
	String p_clr1="";
	String p_clr2="";
	String p_clr3="";
	String p_clr4="";
	String p_clr5="";
	String p_seldir="";
	String ewaylab="";
	String ewaydesc = "";
		        		
	p_selroad=request.getParameter("SelRoad");
	p_datebox1=request.getParameter("datebox1");
	p_datebox2=request.getParameter("datebox2");	
	p_start1=request.getParameter("start1");
	p_start2=request.getParameter("start2");
	p_start3=request.getParameter("start3");
	p_start4=request.getParameter("start4");
	p_start5=request.getParameter("start5");
	p_end1=request.getParameter("end1");
	p_end2=request.getParameter("end2");
	p_end3=request.getParameter("end3");
	p_end4=request.getParameter("end4");
	p_end5=request.getParameter("end5");
	p_res1=request.getParameter("res1");
	p_res2=request.getParameter("res2");
	p_res3=request.getParameter("res3");
	p_res4=request.getParameter("res4");
	p_res5=request.getParameter("res5");
	p_clr1=request.getParameter("clr1");
	p_clr2=request.getParameter("clr2");
	p_clr3=request.getParameter("clr3");
	p_clr4=request.getParameter("clr4");
	p_clr5=request.getParameter("clr5");
	p_seldir=request.getParameter("SelDir");
	
	if (p_selroad==null)
		p_selroad="";	
	if (p_datebox1==null)
		p_datebox1="dd/mm/yyyy";	
	if (p_datebox2==null)
		p_datebox2="dd/mm/yyyy";	
	if (p_seldir==null)
		p_seldir="";
	if (p_start1==null)
		p_start1="";
	if (p_start2==null)
		p_start2="";
	if (p_start3==null)
		p_start3="";
	if (p_start4==null)
		p_start4="";
	if (p_start5==null)
		p_start5="";
	if (p_end1==null)
		p_end1="";
	if (p_end2==null)
		p_end2="";
	if (p_end3==null)
		p_end3="";
	if (p_end4==null)
		p_end4="";
	if (p_end5==null)
		p_end5="";
	if (p_res1==null)
		p_res1="";
	if (p_res2==null)
		p_res2="";
	if (p_res3==null)
		p_res3="";
	if (p_res4==null)
		p_res4="";
	if (p_res5==null)
		p_res5="";
	if (p_clr1==null)
		p_clr1="";	
	if (p_clr2==null)
		p_clr2="";
	if (p_clr3==null)
		p_clr3="";
	if (p_clr4==null)
		p_clr4="";
	if (p_clr5==null)
		p_clr5="";			
%>	
<html>
    
    <head>
        <meta http-equiv="Content-Language" content="en-us">
        <meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
        <meta name="GENERATOR" content="Microsoft FrontPage 4.0">
        <meta name="ProgId" content="FrontPage.Editor.Document">
        <title>LTM Expressway Response Performance</title>
        <link type="text/css" href="../../css/jspPages.css" rel="Stylesheet"/>
    </head>
    
    <%@ include file="../../webspecifics.jsp"%> 
    
    <script language="javascript">
        function reloadForm(selRoad,datebox1,datebox2,start1,start2,start3,start4,start5,end1,end2,end3,end4,end5,res1,res2,res3,res4,res5,clr1,clr2,clr3,clr4,clr5){         
            document.location = "EMAS_LTM_Response_Performance.jsp?SelRoad="+selRoad+"&datebox1="+datebox1+"&datebox2="+datebox2+"&start1="+start1+"&start2="+start2+"&start3="+start3+"&start4="+start4+"&start5="+start5+"&end1="+end1+"&end2="+end2+"&end3="+end3+"&end4="+end4+"&end5="+end5+"&res1="+res1+"&res2="+res2+"&res3="+res3+"&res4="+res4+"&res5="+res5+"&clr1="+clr1+"&clr2="+clr2+"&clr3="+clr3+"&clr4="+clr4+"&clr5="+clr5+'&rptType=<%=rptType%>';
        }        

        function assignValue(){
                var setroad=document.EmasLtmResFrm.Selsetroad.value;
                if("<%=p_selroad%>"==""){
                        document.EmasLtmResFrm.SelRoad.value=setroad;
                }
                else{
                        document.EmasLtmResFrm.SelRoad.value="<%=p_selroad%>";
                }
                document.EmasLtmResFrm.datebox1.value="<%=p_datebox1%>";
                document.EmasLtmResFrm.datebox2.value="<%=p_datebox2%>";   
                //document.EmasLtmResFrm.SelDir.value="<%=p_seldir%>";  

                document.EmasLtmResFrm.start1.value="<%=p_start1%>";   
                document.EmasLtmResFrm.start2.value="<%=p_start2%>";   
                document.EmasLtmResFrm.start3.value="<%=p_start3%>";   
                document.EmasLtmResFrm.start4.value="<%=p_start4%>";   
                document.EmasLtmResFrm.start5.value="<%=p_start5%>";  

                document.EmasLtmResFrm.end1.value="<%=p_end1%>";
                document.EmasLtmResFrm.end2.value="<%=p_end2%>";
                document.EmasLtmResFrm.end3.value="<%=p_end3%>";
                document.EmasLtmResFrm.end4.value="<%=p_end4%>";
                document.EmasLtmResFrm.end5.value="<%=p_end5%>";

                document.EmasLtmResFrm.res1.value="<%=p_res1%>";
                document.EmasLtmResFrm.res2.value="<%=p_res2%>";
                document.EmasLtmResFrm.res3.value="<%=p_res3%>";
                document.EmasLtmResFrm.res4.value="<%=p_res4%>";
                document.EmasLtmResFrm.res5.value="<%=p_res5%>";

                document.EmasLtmResFrm.clr1.value="<%=p_clr1%>";
                document.EmasLtmResFrm.clr2.value="<%=p_clr2%>";
                document.EmasLtmResFrm.clr3.value="<%=p_clr3%>";
                document.EmasLtmResFrm.clr4.value="<%=p_clr4%>";
                document.EmasLtmResFrm.clr5.value="<%=p_clr5%>";
        }

        function validateForm(form,button)
        {
            
            var start='';
            var end = '';
            var response= '';
            var clearance = '';
            var result = true;
            var decimal = -1;
            var msg1 = '';
            var blankcnt = 0;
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

            for (var i = 1; i < 6; i++)
            {
                start = eval('form.start'+i+'.value');
                    end = eval('form.end'+i+'.value');
                    response = eval('form.res'+i+'.value');
                    clearance = eval('form.clr'+i+'.value');

                    if(((start!=null) && (start!='')) && ((end!=null) && (end!='')) && ((response!=null) && (response!='')) && ((clearance!=null) && (clearance!='')))
                    {
                            decimal = start.indexOf(".");
                            if (decimal < 0) {decimal = start.length;}

                            if (isNaN(start) || (decimal+3 < start.length))
                            {
                                    //alert("Please enter the number on start"+i+".");
                                    msg1 = msg1+'Please enter Seg. '+i+':Start km in number (2 decimal places)\n';
                                    result = false;
                            }


                            decimal = end.indexOf(".");
                            if (isNaN(end) || (decimal+3 < end.length))
                            {
                                    //alert("Please entered the number on end"+i+".");
                                    msg1 = msg1+'Please enter Seg. '+i+':End km in number (2 decimal places)\n';
                                    result = false;
                            }


                            if (isNaN(response) || response.length>2)
                            {
                                    //alert("Please entered the number on response"+i+".");
                                    msg1 = msg1+'Please enter Seg. '+i+':Response in number (2 digits)\n';
                                    result = false;
                            }


                            if (isNaN(clearance) || clearance.length>2)
                            {
                                    //alert("Please entered the number on clearance"+i+".");
                                    msg1 = msg1+'Please enter Seg. '+i+':Clearance in number (2 digits)\n';
                                    result = false;
                            }
                    }
                    else if(((start==null) || (start=='')) && ((end==null) || (end=='')) && ((response==null) || (response=='')) && ((clearance==null) || (clearance=='')))
                    {
                                    blankcnt = blankcnt + 1; 
                    }
                    else
                    {
                                    msg1 = msg1+'Please enter all required inputs for Seg.'+i+'\n';
                                    result = false;
                    }
            } 
            
            if(blankcnt==5)
            {
                            msg1 = msg1+'Please enter all required inputs for Segment 1\n';
                            result = false;		
            }
            
            if (result)
            { 
		  disableButtonForDownload(button);
                splitDt1 = form.datebox1.value.split("/");
                
                getSetDate = new Date(splitDt1[2], (splitDt1[1]-1), splitDt1[0]);
                
                document.EmasLtmResFrm.SetKey.value = setKeyDB(getNewDate, getSetDate);
                
                form.submit();
            }
            else 
            {
                    alert(msg1);
            }
            return result;
        }
    </script>

    <jsp:useBean id="MYdboBean" scope="page" class="itpt.stm.DboBean"></jsp:useBean>


    <body>
    <%
            ewayCode=request.getParameter("SelRoad");
    %>

        <div align="center">

                <div align="center" style="width: 1024px;">

                <p><b><font color="#000000" size="3" face="Arial">LTM Expressway Response Performance Report</font></b></p>

                <table>
                    <tr>
                        <td align="left">
                        <ol>
                            <font face="Bookman Old Style" size="2" color="#000000"><li>Select an Expressway.</li></font>
                            <font face="Bookman Old Style" size="2" color="#000000"><li>Select a Direction.</li></font>
                            <font face="Bookman Old Style" size="2" color="#000000"><li>Select Start Date and End Date (Max 2 months).</li></font>
                            <font face="Bookman Old Style" size="2" color="#000000"><li>Select segments.</li></font>  
                            <font face="Bookman Old Style" size="2" color="#000000"><li>Click "Submit" button to generate report.</font> </li>
                        </ol>
                        </td>
                    </tr>
                </table>

                <form name="EmasLtmResFrm" method="POST" action="<%=EMASDir%>RepGenEMAS.jsp?Sel=26" target="_self">
                    <table border="1" cellpadding="0" cellspacing="0" width="75%" style="border-style:1px ridge #2e4057"> 	  
                        <tr>       
                            <td width="20%" height="60" valign="middle" align="center">      
                                    <b><font face="Bookman Old Style" size="2" color="#2e4057">Expressway</font></b><br>
                                    <select size="1" width="40%" name="SelRoad" onchange="javascript:reloadForm(SelRoad.value,datebox1.value,datebox2.value,start1.value,start2.value,start3.value,start4.value,start5.value,end1.value,end2.value,end3.value,end4.value,end5.value,res1.value,res2.value,res3.value,res4.value,res5.value,clr1.value,clr2.value,clr3.value,clr4.value,clr5.value);">        
                            <%	
                                String vcode="";String vdesc="";
                                String vname="";int lncnt=0;
                                MYdboBean.setSQLQuery("SELECT distinct EWAY_CODE,EWAY_LAB,decode(EWAY_LAB,'TUN','CTE TUNNEL',EWAY_LAB) EWAYNAME FROM EWAY_CONFIG order by 3");	
                                try{
                                        MYdboBean.makeConnection();												// connect
                                        if(MYdboBean.checkStatement()){											// create stmt
                                                if(MYdboBean.RunQuery()){											// exe. query, get rs
                                                        while(MYdboBean.getNextRec()){									// while get net rec
                                                                vcode = MYdboBean.getStrColumn("EWAY_CODE");							
                                                                vname = MYdboBean.getStrColumn("EWAY_LAB");
                                                                vcode = vcode + "-" + vname;
                                                                if(lncnt==0){p_setroad=vcode; lncnt=lncnt+1;}
                                                                %>
                                                                <option value="<%=vcode%>"> &nbsp <%=MYdboBean.getStrColumn("EWAYNAME")%></option>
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
                        <td width="30%" height="60" valign="middle" align="center">   
                                    <b><font size="2" color="#2e4057" face="Bookman Old Style">Direction</font></b><br>
                            <select size="1" width="40%" name="SelDir">    
                            <%		
                                String vDesc="";
                                String vDir="";			
                                ewayCode=request.getParameter("SelRoad");

                                if (ewayCode== null) {ewayCode=p_setroad;ewaydesc=p_setroad;}
                                else {ewaydesc=ewayCode;}
                                int mIndex = ewayCode.indexOf("-");
                                if (mIndex==-1) {ewayCode = "''"; } 
                                else {
                                ewayCode=ewayCode.substring(0,mIndex).trim();
                                ewaylab=ewaydesc.substring(mIndex+1,ewaydesc.length()).trim();
                                }

                                MYdboBean.setSQLQuery("SELECT DIR_ID,DIR_DESC,EWAY_NAME FROM IR_DIR where EWAY_CODE="+ewayCode);	// prepare sql
                                try{
                                        MYdboBean.makeConnection();												// connect
                                        if(MYdboBean.checkStatement()){											// create stmt
                                                if(MYdboBean.RunQuery()){											// exe. query, get rs
                                                        while(MYdboBean.getNextRec()){									// while get net rec
                                                                vDir = MYdboBean.getStrColumn("DIR_ID");
                                                                vDesc = MYdboBean.getStrColumn("DIR_DESC");
                                                                %>
                                                                <option value="<%=vDir%>"> &nbsp; <%=vDesc%></option>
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
                        <td width="50%" height="60" align="center" >
                                    <font size="2" color="#2e4057" face="Bookman Old Style"><b>
                            Start Date &nbsp;
                            <input type="text" id="from2m" name="datebox1" size="10" maxlength="10" value="dd/mm/yyyy" readonly="readonly" onclick="this.value=''" 
                                onFocus="if(this.value == this.defaultValue) this.value = ''">

                                    &nbsp;&nbsp;&nbsp;
                            End Date &nbsp;</b></font>
                            <input type="text" id="to2m" name="datebox2" size="10" maxlength="10" value="dd/mm/yyyy" readonly="readonly" onclick="this.value=''"
                                onFocus="if(this.value == this.defaultValue) this.value = ''">

                        </td>
                        </tr> 

                        <tr>
                            <td width="100%" colspan="4" height="30" align="center" >
                                    <b><font face="Bookman Old Style" size="2" color="#2e4057">Segments (in km)</font></b>
                            </td>
                        </tr>

                        <tr>
                            <td width="100%" colspan="4" height="30" align="center" >
                                <table border=0 cellpadding="2">
                                        <tr>
                                                <td height="30" align="left">
                                                        <p align="left"><font face="Bookman Old Style" size="2" color="#2e4057"><b>Segment 1: &nbsp;&nbsp;&nbsp;</b></font></p>
                                                </td>
                                                <td height="30" align="right">
                                                        <p align="right"><font face="Bookman Old Style" size="2" color="#2e4057">Start:</font></p>
                                                </td>
                                                <td height="30" align="center">
                                                        <input type="text" name="start1" id="start1" size="3" value="" maxlength="3" onkeyup="onInsertNumber(start1.value, document.EmasLtmResFrm.start1)"/>
                                                </td>
                                                <td height="30" align="left">
                                                    <p align="left"><font face="Bookman Old Style" size="2" color="#2e4057">km &nbsp;&nbsp;&nbsp;</font></p>
                                                </td>
                                                <td height="30" align="right">
                                                        <p align="right"><font face="Bookman Old Style" size="2" color="#2e4057">End:</font></p>
                                                </td>
                                                <td height="30" align="center">	
                                                        <input type="text" name="end1" id="end1" size="3" value="" maxlength="3" onkeyup="onInsertNumber(end1.value, document.EmasLtmResFrm.end1)"/>
                                                </td>
                                                <td height="30" align="left">
                                                        <p align="left"><font face="Bookman Old Style" size="2" color="#2e4057">km &nbsp;&nbsp;&nbsp;</font></p>
                                                </td>
                                                <td height="30" align="right">
                                                        <p align="right"><font face="Bookman Old Style" size="2" color="#2e4057">Response:</font></p>
                                                </td>
                                                <td height="30" align="center">	
                                                        <input type="text" name="res1" id="res1" size="3" value="" maxlength="2" onkeyup="onInsertNumber(res1.value, document.EmasLtmResFrm.res1)"/>
                                                </td>
                                                <td height="30" align="left">
                                                        <p align="left"><font face="Bookman Old Style" size="2" color="#2e4057">mins &nbsp;&nbsp;&nbsp;</font></p>
                                                </td>
                                                <td height="30" align="right">
                                                        <p align="right"><font face="Bookman Old Style" size="2" color="#2e4057">Clearance:</font></p>
                                                </td>
                                                <td height="30" align="center">	
                                                        <input type="text" name="clr1" id="clr1" size="3" value="" maxlength="2" onkeyup="onInsertNumber(clr1.value, document.EmasLtmResFrm.clr1)"/>    		
                                                </td>
                                                <td height="30" align="left">
                                                        <p align="left"><font face="Bookman Old Style" size="2" color="#2e4057">mins</font></p>
                                                </td>
                                        </tr>
                                        <tr>
                                                <td height="30" align="left">
                                                        <p align="left"><font face="Bookman Old Style" size="2" color="#2e4057"><b>Segment 2:</b></font></p>
                                                </td>
                                                <td  height="30" align="right">
                                                        <p align="right"><font face="Bookman Old Style" size="2" color="#2e4057">Start:</font></p>
                                                </td>
                                                <td  height="30" align="center">
                                                        <input type="text" name="start2" id="start2" size="3" value="" maxlength="3" onkeyup="onInsertNumber(start2.value, document.EmasLtmResFrm.start2)"/>
                                                </td>
                                                <td  height="30" align="left">
                                                        <p align="left"><font face="Bookman Old Style" size="2" color="#2e4057">km</font></p>
                                                </td>
                                                <td  height="30" align="right">
                                                        <p align="right"><font face="Bookman Old Style" size="2" color="#2e4057">End:</font></p>
                                                </td>
                                                <td  height="30" align="center">	
                                                        <input type="text" name="end2" id="end2" size="3" value="" maxlength="3" onkeyup="onInsertNumber(end2.value, document.EmasLtmResFrm.end2)"/>
                                                </td>
                                                <td  height="30" align="left">
                                                        <p align="left"><font face="Bookman Old Style" size="2" color="#2e4057">km</font></p>
                                                </td>
                                                <td height="30" align="right">
                                                        <p align="right"><font face="Bookman Old Style" size="2" color="#2e4057">Response:</font></p>
                                                </td>
                                                <td  height="30" align="center">	
                                                        <input type="text" name="res2" id="res2" size="3" value="" maxlength="2" onkeyup="onInsertNumber(res2.value, document.EmasLtmResFrm.res2)"/>
                                                </td>
                                                <td  height="30" align="left">
                                                        <p align="left"><font face="Bookman Old Style" size="2" color="#2e4057">mins</font></p>
                                                </td>
                                                <td height="30" align="right">
                                                        <p align="right"><font face="Bookman Old Style" size="2" color="#2e4057">Clearance:</font></p>
                                                </td>
                                                <td  height="30" align="center">	
                                                        <input type="text" name="clr2" id="clr2" size="3" value="" maxlength="2" onkeyup="onInsertNumber(clr2.value, document.EmasLtmResFrm.clr2)"/>    		
                                                </td>
                                                <td  height="30" align="left">
                                                        <p align="left"><font face="Bookman Old Style" size="2" color="#2e4057">mins</font></p>
                                                </td>
                                        </tr>
                                        <tr>
                                                <td height="30" align="left">
                                                        <p align="left"><font face="Bookman Old Style" size="2" color="#2e4057"><b>Segment 3:</b></font></p>
                                                </td>
                                                <td  height="30" align="right">
                                                        <p align="right"><font face="Bookman Old Style" size="2" color="#2e4057">Start:</font></p>
                                                </td>
                                                <td  height="30" align="center">
                                                        <input type="text" name="start3" id="start3" size="3" value="" maxlength="3" onkeyup="onInsertNumber(start3.value, document.EmasLtmResFrm.start3)"/>
                                                </td>
                                                <td  height="30" align="left">
                                                        <p align="left"><font face="Bookman Old Style" size="2" color="#2e4057">km</font></p>
                                                </td>
                                                <td  height="30" align="right">
                                                        <p align="right"><font face="Bookman Old Style" size="2" color="#2e4057">End:</font></p>
                                                </td>
                                                <td  height="30" align="center">	
                                                        <input type="text" name="end3" id="end3" size="3" value="" maxlength="3" onkeyup="onInsertNumber(end3.value, document.EmasLtmResFrm.end3)"/>
                                                </td>
                                                <td  height="30" align="left">
                                                        <p align="left"><font face="Bookman Old Style" size="2" color="#2e4057">km</font></p>
                                                </td>
                                                <td height="30" align="right">
                                                        <p align="right"><font face="Bookman Old Style" size="2" color="#2e4057">Response:</font></p>
                                                </td>
                                                <td  height="30" align="center">	
                                                        <input type="text" name="res3" id="res3" size="3" value="" maxlength="2" onkeyup="onInsertNumber(res3.value, document.EmasLtmResFrm.res3)"/>
                                                </td>
                                                <td  height="30" align="left">
                                                        <p align="left"><font face="Bookman Old Style" size="2" color="#2e4057">mins</font></p>
                                                </td>
                                                <td height="30" align="right">
                                                        <p align="right"><font face="Bookman Old Style" size="2" color="#2e4057">Clearance:</font></p>
                                                </td>
                                                <td  height="30" align="center">	
                                                        <input type="text" name="clr3" id="clr3" size="3" value="" maxlength="2" onkeyup="onInsertNumber(clr3.value, document.EmasLtmResFrm.clr3)"/>    		
                                                </td>
                                                <td  height="30" align="left">
                                                        <p align="left"><font face="Bookman Old Style" size="2" color="#2e4057">mins</font></p>
                                                </td>
                                        </tr>
                                        <tr>
                                                <td height="30" align="left">
                                                        <p align="left"><font face="Bookman Old Style" size="2" color="#2e4057"><b>Segment 4:</b></font></p>
                                                </td>
                                                <td  height="30" align="right">
                                                        <p align="right"><font face="Bookman Old Style" size="2" color="#2e4057">Start:</font></p>
                                                </td>
                                                <td  height="30" align="center">
                                                        <input type="text" name="start4" id="start4" size="3" value="" maxlength="3" onkeyup="onInsertNumber(start4.value, document.EmasLtmResFrm.start4)"/>
                                                </td>
                                                <td  height="30" align="left">
                                                        <p align="left"><font face="Bookman Old Style" size="2" color="#2e4057">km</font></p>
                                                </td>
                                                <td  height="30" align="right">
                                                        <p align="right"><font face="Bookman Old Style" size="2" color="#2e4057">End:</font></p>
                                                </td>
                                                <td  height="30" align="center">	
                                                        <input type="text" name="end4" id="end4" size="3" value="" maxlength="3" onkeyup="onInsertNumber(end4.value, document.EmasLtmResFrm.end4)"/>
                                                </td>
                                                <td  height="30" align="left">
                                                        <p align="left"><font face="Bookman Old Style" size="2" color="#2e4057">km</font></p>
                                                </td>
                                                <td height="30" align="right">
                                                        <p align="right"><font face="Bookman Old Style" size="2" color="#2e4057">Response:</font></p>
                                                </td>
                                                <td  height="30" align="center">	
                                                        <input type="text" name="res4" id="res4" size="3" value="" maxlength="2" onkeyup="onInsertNumber(res4.value, document.EmasLtmResFrm.res4)"/>
                                                </td>
                                                <td  height="30" align="left">
                                                        <p align="left"><font face="Bookman Old Style" size="2" color="#2e4057">mins</font></p>
                                                </td>
                                                <td height="30" align="right">
                                                        <p align="right"><font face="Bookman Old Style" size="2" color="#2e4057">Clearance:</font></p>
                                                </td>
                                                <td  height="30" align="center">	
                                                        <input type="text" name="clr4" id="clr4" size="3" value="" maxlength="2" onkeyup="onInsertNumber(clr4.value, document.EmasLtmResFrm.clr4)"/>    		
                                                </td>
                                                <td  height="30" align="left">
                                                        <p align="left"><font face="Bookman Old Style" size="2" color="#2e4057">mins</font></p>
                                                </td>
                                        </tr>
                                        <tr>
                                                <td height="30" align="left">
                                                        <p align="left"><font face="Bookman Old Style" size="2" color="#2e4057"><b>Segment 5:</b></font></p>
                                                </td>
                                                <td  height="30" align="right">
                                                        <p align="right"><font face="Bookman Old Style" size="2" color="#2e4057">Start:</font></p>
                                                </td>
                                                <td  height="30" align="center">
                                                        <input type="text" name="start5" id="start5" size="3" value="" maxlength="3" onkeyup="onInsertNumber(start5.value, document.EmasLtmResFrm.start5)"/>
                                                </td>
                                                <td  height="30" align="left">
                                                        <p align="left"><font face="Bookman Old Style" size="2" color="#2e4057">km</font></p>
                                                </td>
                                                <td  height="30" align="right">
                                                        <p align="right"><font face="Bookman Old Style" size="2" color="#2e4057">End:</font></p>
                                                </td>
                                                <td  height="30" align="center">	
                                                        <input type="text" name="end5" id="end5" size="3" value="" maxlength="3" onkeyup="onInsertNumber(end5.value, document.EmasLtmResFrm.end5)"/>
                                                </td>
                                                <td  height="30" align="left">
                                                        <p align="left"><font face="Bookman Old Style" size="2" color="#2e4057">km</font></p>
                                                </td>
                                                <td height="30" align="right">
                                                        <p align="right"><font face="Bookman Old Style" size="2" color="#2e4057">Response:</font></p>
                                                </td>
                                                <td  height="30" align="center">	
                                                        <input type="text" name="res5" id="res5" size="3" value="" maxlength="2" onkeyup="onInsertNumber(res5.value, document.EmasLtmResFrm.res5)"/>
                                                </td>
                                                <td  height="30" align="left">
                                                        <p align="left"><font face="Bookman Old Style" size="2" color="#2e4057">mins</font></p>
                                                </td>
                                                <td height="30" align="right">
                                                        <p align="right"><font face="Bookman Old Style" size="2" color="#2e4057">Clearance:</font></p>
                                                </td>
                                                <td  height="30" align="center">	
                                                        <input type="text" name="clr5" id="clr5" size="3" value="" maxlength="2" onkeyup="onInsertNumber(clr5.value, document.EmasLtmResFrm.clr5)"/>    		
                                                </td>
                                                <td  height="30" align="left">
                                                        <p align="left"><font face="Bookman Old Style" size="2" color="#2e4057">mins</font></p>
                                                </td>
                                        </tr>
                                    </table>
                            </td>
                        </tr>
                        <tr>
                        <td width=100% colspan="4" height="30">
                            <p align="center"><font color="#2e4057" face="Bookman Old Style" size="2">&nbsp;<b>Report
                            Format:&nbsp;</b>
                                    &nbsp;<input type="radio" value="PDF" name="DisplayType" checked>PDF&nbsp;&nbsp; 
                                    <input type="radio" value="HTMLCSS" name="DisplayType">HTML&nbsp;&nbsp; 
                                    <input type="radio" value="EXC" name="DisplayType">EXCEL</font> 
                                    </p>
                            </td>
                        </tr>
                    </table>
		    <input type="hidden" name="token" value="">
                    <input type="hidden" name="SelEwayName" value="<%=ewaylab%>">
                    <input type="hidden" name="Selsetroad" value="<%=p_setroad%>">
                    <input type="hidden" name="SetKey" value="">
                    <input type="hidden" name="stmRequestor" value="<%=sessionUtil.getUser().getRealName()%>">

                </form>

                <p align="center">
                    <input type="button" value="Submit" id="jButton" tabindex="3" onClick="javascript: return validateForm(document.EmasLtmResFrm,this.id);">
                </p>

                <script>assignValue()</script>
                
            </div>
                    
        </div>
                    
    </body>
    
</html>
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      