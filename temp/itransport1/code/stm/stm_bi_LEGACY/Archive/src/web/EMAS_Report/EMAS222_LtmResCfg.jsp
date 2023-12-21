
<%@ include file="../websession.jsp"%>

<%
   if (!sessionUtil.hasFunctionAccess(FunctionTypeCode.REPORT.getKey(), "EMAS-021", rptType, true))
     return;
%>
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
        <link type="text/css" href="css/jspPages.css" rel="Stylesheet"/>
        <%@ include file="../webaddress.jsp"%> 
    </head>
    
    <script language="javascript">

        function popDisable(selRoad,datebox1,datebox2,start1,start2,start3,start4,start5,end1,end2,end3,end4,end5,res1,res2,res3,res4,res5,clr1,clr2,clr3,clr4,clr5){
                alert('Please use the date icon to select a date');
                //document.location = "<%=EMASReport%>EMAS222_LtmResCfg.jsp?SelRoad="+selRoad+"&datebox1="+datebox1+"&datebox2="+datebox2+"&start1="+start1+"&start2="+start2+"&start3="+start3+"&start4="+start4+"&start5="+start5+"&end1="+end1+"&end2="+end2+"&end3="+end3+"&end4="+end4+"&end5="+end5+"&res1="+res1+"&res2="+res2+"&res3="+res3+"&res4="+res4+"&res5="+res5+"&clr1="+clr1+"&clr2="+clr2+"&clr3="+clr3+"&clr4="+clr4+"&clr5="+clr5+"&SelDir="+document.EmasLtmResFrm.SelDir.options[document.EmasLtmResFrm.SelDir.selectedIndex].value;
        }

        function reloadForm(selRoad,datebox1,datebox2,start1,start2,start3,start4,start5,end1,end2,end3,end4,end5,res1,res2,res3,res4,res5,clr1,clr2,clr3,clr4,clr5){         
            document.location = "EMAS222_LtmResCfg.jsp?SelRoad="+selRoad+"&datebox1="+datebox1+"&datebox2="+datebox2+"&start1="+start1+"&start2="+start2+"&start3="+start3+"&start4="+start4+"&start5="+start5+"&end1="+end1+"&end2="+end2+"&end3="+end3+"&end4="+end4+"&end5="+end5+"&res1="+res1+"&res2="+res2+"&res3="+res3+"&res4="+res4+"&res5="+res5+"&clr1="+clr1+"&clr2="+clr2+"&clr3="+clr3+"&clr4="+clr4+"&clr5="+clr5+'&rptType=<%=rptType%>';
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

        // check is number
        function checkNumber(fData)
        {
            var reg = new RegExp("^[-]?[0-9]+[\.]?[0-9]*$");
            return reg.test(fData)
        }

        function validateForm(form)
        {
        var start='';
        var end = '';
        var response= '';
        var clearance = '';
        var result = true;
        var decimal = -1;
        var msg1 = '';
        var blankcnt = 0;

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

                        if (!checkNumber(start) || (decimal+3 < start.length))
                        {
                                //alert("Please enter the number on start"+i+".");
                                msg1 = msg1+'Please enter Seg. '+i+':Start km in number (2 decimal places)\n';
                                result = false;
                        }


                        decimal = end.indexOf(".");
                        if (!checkNumber(end) || (decimal+3 < end.length))
                        {
                                //alert("Please entered the number on end"+i+".");
                                msg1 = msg1+'Please enter Seg. '+i+':End km in number (2 decimal places)\n';
                                result = false;
                        }


                        if (!checkNumber(response) || response.length>2)
                        {
                                //alert("Please entered the number on response"+i+".");
                                msg1 = msg1+'Please enter Seg. '+i+':Response in number (2 digits)\n';
                                result = false;
                        }


                        if (!checkNumber(clearance) || clearance.length>2)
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
                form.submit();
        }
        else 
        {
                alert(msg1);
        }
        return result;
        }
    </script>

<jsp:useBean id="MYdboBean" scope="page" class="itransport.stm.DboBean"></jsp:useBean>


<body>
<%
	ewayCode=request.getParameter("SelRoad");
	String hr="", mi="", temp="";
	int	i=0;	
%>

    <div align="center">
        <br>
        <p><b><font color="#000000" size="3" face="Arial">LTM Expressway Response Performance Report</font></b></p>
        <br>
        <table>
            <tr>
                <td align="left">
                <ol>
                    <li><font face="Bookman Old Style" size="2" color="#000000">Select an Expressway.</font></li>
                    <li><font face="Bookman Old Style" size="2" color="#000000">Select a Direction.</font></li>
                    <li><font face="Bookman Old Style" size="2" color="#000000">Select Start Date and End Date (Max 2 months).</font></li>
                    <li><font face="Bookman Old Style" size="2" color="#000000">Select segments.</font></li>  
                    <li><font face="Bookman Old Style" size="2" color="#000000">Click Submit button to confirm.</font> </li>
                </ol>
                </td>
            </tr>
        </table>
        <br>
    </div>

    <div align="center">
    <form name="EmasLtmResFrm" method="POST" action="DispatchEML2.jsp?Sel=26" target="main">
        <table border="1" cellpadding="0" cellspacing="0" width="75%" style="border-style:1px ridge GRAY" bgcolor="#F2F2F2"> 	  
        <tr>       
            <td width="20%" height="60" valign="middle" bgcolor="#F2F2F2" align="center">      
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
                                    %>
                                            <script>popMsg('Access database error!!'+e.getMessage())</script>
                                    <%
                            }
                            MYdboBean.takeDown();					
                    %>            
        </select> 
        </td>
        <td width="30%" height="60" valign="middle" bgcolor="#F2F2F2" align="center">   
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
                                    %>
                                            <script>popMsg('Access database error!!'+<%= e.getMessage() %>)</script>
                                    <%
                            }
                            MYdboBean.takeDown();					
        %>
            </select>
        </td>       
        <td width="50%" height="60" align="center" bgcolor="#F2F2F2" >
                    <font size="2" color="#2e4057" face="Bookman Old Style"><b>
            Start Date &nbsp;
            <input type="text" id="jDatepicker" name="datebox1" size="10" maxlength="10" value="dd/mm/yyyy" onFocus="if(this.value == this.defaultValue) this.value = ''">

                    &nbsp;&nbsp;&nbsp;
            End Date &nbsp;</b></font>
            <input type="text" id="jDatepicker2" name="datebox2" size="10" maxlength="10" value="dd/mm/yyyy" onFocus="if(this.value == this.defaultValue) this.value = ''">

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
                                <td height="30" align="left" bgcolor="#F2F2F2">
                                        <p align="left"><font face="Bookman Old Style" size="2" color="#2e4057"><b>Segment 1: &nbsp;&nbsp;&nbsp;</b></font></p>
                                </td>
                                <td height="30" align="right" bgcolor="#F2F2F2">
                                        <p align="right"><font face="Bookman Old Style" size="2" color="#2e4057">Start:</font></p>
                                </td>
                                <td height="30" align="center" bgcolor="#F2F2F2">
                                        <input type="text" name="start1" id="start1" size="3" value=""/>
                                </td>
                                <td height="30" align="left" bgcolor="#F2F2F2">
                                    <p align="left"><font face="Bookman Old Style" size="2" color="#2e4057">km &nbsp;&nbsp;&nbsp;</font></p>
                                </td>
                                <td height="30" align="right" bgcolor="#F2F2F2">
                                        <p align="right"><font face="Bookman Old Style" size="2" color="#2e4057">End:</font></p>
                                </td>
                                <td height="30" align="center" bgcolor="#F2F2F2">	
                                        <input type="text" name="end1" id="end1" size="3" value=""/>
                                </td>
                                <td height="30" align="left" bgcolor="#F2F2F2">
                                        <p align="left"><font face="Bookman Old Style" size="2" color="#2e4057">km &nbsp;&nbsp;&nbsp;</font></p>
                                </td>
                                <td height="30" align="right" bgcolor="#F2F2F2">
                                        <p align="right"><font face="Bookman Old Style" size="2" color="#2e4057">Response:</font></p>
                                </td>
                                <td height="30" align="center" bgcolor="#F2F2F2">	
                                        <input type="text" name="res1" id="res1" size="3" value=""/>
                                </td>
                                <td height="30" align="left" bgcolor="#F2F2F2">
                                        <p align="left"><font face="Bookman Old Style" size="2" color="#2e4057">mins &nbsp;&nbsp;&nbsp;</font></p>
                                </td>
                                <td height="30" align="right" bgcolor="#F2F2F2">
                                        <p align="right"><font face="Bookman Old Style" size="2" color="#2e4057">Clearance:</font></p>
                                </td>
                                <td height="30" align="center" bgcolor="#F2F2F2">	
                                        <input type="text" name="clr1" id="clr1" size="3" value=""/>    		
                                </td>
                                <td height="30" align="left" bgcolor="#F2F2F2">
                                        <p align="left"><font face="Bookman Old Style" size="2" color="#2e4057">mins</font></p>
                                </td>
                        </tr>
                        <tr>
                                <td height="30" align="left" bgcolor="#F2F2F2">
                                        <p align="left"><font face="Bookman Old Style" size="2" color="#2e4057"><b>Segment 2:</b></font></p>
                                </td>
                                <td  height="30" align="right" bgcolor="#F2F2F2">
                                        <p align="right"><font face="Bookman Old Style" size="2" color="#2e4057">Start:</font></p>
                                </td>
                                <td  height="30" align="center" bgcolor="#F2F2F2">
                                        <input type="text" name="start2" id="start2" size="3" value=""/>
                                </td>
                                <td  height="30" align="left" bgcolor="#F2F2F2">
                                        <p align="left"><font face="Bookman Old Style" size="2" color="#2e4057">km</font></p>
                                </td>
                                <td  height="30" align="right" bgcolor="#F2F2F2">
                                        <p align="right"><font face="Bookman Old Style" size="2" color="#2e4057">End:</font></p>
                                </td>
                                <td  height="30" align="center" bgcolor="#F2F2F2">	
                                        <input type="text" name="end2" id="end2" size="3" value=""/>
                                </td>
                                <td  height="30" align="left" bgcolor="#F2F2F2">
                                        <p align="left"><font face="Bookman Old Style" size="2" color="#2e4057">km</font></p>
                                </td>
                                <td height="30" align="right" bgcolor="#F2F2F2">
                                        <p align="right"><font face="Bookman Old Style" size="2" color="#2e4057">Response:</font></p>
                                </td>
                                <td  height="30" align="center" bgcolor="#F2F2F2">	
                                        <input type="text" name="res2" id="res2" size="3" value=""/>
                                </td>
                                <td  height="30" align="left" bgcolor="#F2F2F2">
                                        <p align="left"><font face="Bookman Old Style" size="2" color="#2e4057">mins</font></p>
                                </td>
                                <td height="30" align="right" bgcolor="#F2F2F2">
                                        <p align="right"><font face="Bookman Old Style" size="2" color="#2e4057">Clearance:</font></p>
                                </td>
                                <td  height="30" align="center" bgcolor="#F2F2F2">	
                                        <input type="text" name="clr2" id="clr2" size="3" value=""/>    		
                                </td>
                                <td  height="30" align="left" bgcolor="#F2F2F2">
                                        <p align="left"><font face="Bookman Old Style" size="2" color="#2e4057">mins</font></p>
                                </td>
                        </tr>
                        <tr>
                                <td height="30" align="left" bgcolor="#F2F2F2">
                                        <p align="left"><font face="Bookman Old Style" size="2" color="#2e4057"><b>Segment 3:</b></font></p>
                                </td>
                                <td  height="30" align="right" bgcolor="#F2F2F2">
                                        <p align="right"><font face="Bookman Old Style" size="2" color="#2e4057">Start:</font></p>
                                </td>
                                <td  height="30" align="center" bgcolor="#F2F2F2">
                                        <input type="text" name="start3" id="start3" size="3" value=""/>
                                </td>
                                <td  height="30" align="left" bgcolor="#F2F2F2">
                                        <p align="left"><font face="Bookman Old Style" size="2" color="#2e4057">km</font></p>
                                </td>
                                <td  height="30" align="right" bgcolor="#F2F2F2">
                                        <p align="right"><font face="Bookman Old Style" size="2" color="#2e4057">End:</font></p>
                                </td>
                                <td  height="30" align="center" bgcolor="#F2F2F2">	
                                        <input type="text" name="end3" id="end3" size="3" value=""/>
                                </td>
                                <td  height="30" align="left" bgcolor="#F2F2F2">
                                        <p align="left"><font face="Bookman Old Style" size="2" color="#2e4057">km</font></p>
                                </td>
                                <td height="30" align="right" bgcolor="#F2F2F2">
                                        <p align="right"><font face="Bookman Old Style" size="2" color="#2e4057">Response:</font></p>
                                </td>
                                <td  height="30" align="center" bgcolor="#F2F2F2">	
                                        <input type="text" name="res3" id="res3" size="3" value=""/>
                                </td>
                                <td  height="30" align="left" bgcolor="#F2F2F2">
                                        <p align="left"><font face="Bookman Old Style" size="2" color="#2e4057">mins</font></p>
                                </td>
                                <td height="30" align="right" bgcolor="#F2F2F2">
                                        <p align="right"><font face="Bookman Old Style" size="2" color="#2e4057">Clearance:</font></p>
                                </td>
                                <td  height="30" align="center" bgcolor="#F2F2F2">	
                                        <input type="text" name="clr3" id="clr3" size="3" value=""/>    		
                                </td>
                                <td  height="30" align="left" bgcolor="#F2F2F2">
                                        <p align="left"><font face="Bookman Old Style" size="2" color="#2e4057">mins</font></p>
                                </td>
                        </tr>
                        <tr>
                                <td height="30" align="left" bgcolor="#F2F2F2">
                                        <p align="left"><font face="Bookman Old Style" size="2" color="#2e4057"><b>Segment 4:</b></font></p>
                                </td>
                                <td  height="30" align="right" bgcolor="#F2F2F2">
                                        <p align="right"><font face="Bookman Old Style" size="2" color="#2e4057">Start:</font></p>
                                </td>
                                <td  height="30" align="center" bgcolor="#F2F2F2">
                                        <input type="text" name="start4" id="start4" size="3" value=""/>
                                </td>
                                <td  height="30" align="left" bgcolor="#F2F2F2">
                                        <p align="left"><font face="Bookman Old Style" size="2" color="#2e4057">km</font></p>
                                </td>
                                <td  height="30" align="right" bgcolor="#F2F2F2">
                                        <p align="right"><font face="Bookman Old Style" size="2" color="#2e4057">End:</font></p>
                                </td>
                                <td  height="30" align="center" bgcolor="#F2F2F2">	
                                        <input type="text" name="end4" id="end4" size="3" value=""/>
                                </td>
                                <td  height="30" align="left" bgcolor="#F2F2F2">
                                        <p align="left"><font face="Bookman Old Style" size="2" color="#2e4057">km</font></p>
                                </td>
                                <td height="30" align="right" bgcolor="#F2F2F2">
                                        <p align="right"><font face="Bookman Old Style" size="2" color="#2e4057">Response:</font></p>
                                </td>
                                <td  height="30" align="center" bgcolor="#F2F2F2">	
                                        <input type="text" name="res4" id="res4" size="3" value=""/>
                                </td>
                                <td  height="30" align="left" bgcolor="#F2F2F2">
                                        <p align="left"><font face="Bookman Old Style" size="2" color="#2e4057">mins</font></p>
                                </td>
                                <td height="30" align="right" bgcolor="#F2F2F2">
                                        <p align="right"><font face="Bookman Old Style" size="2" color="#2e4057">Clearance:</font></p>
                                </td>
                                <td  height="30" align="center" bgcolor="#F2F2F2">	
                                        <input type="text" name="clr4" id="clr4" size="3" value=""/>    		
                                </td>
                                <td  height="30" align="left" bgcolor="#F2F2F2">
                                        <p align="left"><font face="Bookman Old Style" size="2" color="#2e4057">mins</font></p>
                                </td>
                        </tr>
                        <tr>
                                <td height="30" align="left" bgcolor="#F2F2F2">
                                        <p align="left"><font face="Bookman Old Style" size="2" color="#2e4057"><b>Segment 5:</b></font></p>
                                </td>
                                <td  height="30" align="right" bgcolor="#F2F2F2">
                                        <p align="right"><font face="Bookman Old Style" size="2" color="#2e4057">Start:</font></p>
                                </td>
                                <td  height="30" align="center" bgcolor="#F2F2F2">
                                        <input type="text" name="start5" id="start5" size="3" value=""/>
                                </td>
                                <td  height="30" align="left" bgcolor="#F2F2F2">
                                        <p align="left"><font face="Bookman Old Style" size="2" color="#2e4057">km</font></p>
                                </td>
                                <td  height="30" align="right" bgcolor="#F2F2F2">
                                        <p align="right"><font face="Bookman Old Style" size="2" color="#2e4057">End:</font></p>
                                </td>
                                <td  height="30" align="center" bgcolor="#F2F2F2">	
                                        <input type="text" name="end5" id="end5" size="3" value=""/>
                                </td>
                                <td  height="30" align="left" bgcolor="#F2F2F2">
                                        <p align="left"><font face="Bookman Old Style" size="2" color="#2e4057">km</font></p>
                                </td>
                                <td height="30" align="right" bgcolor="#F2F2F2">
                                        <p align="right"><font face="Bookman Old Style" size="2" color="#2e4057">Response:</font></p>
                                </td>
                                <td  height="30" align="center" bgcolor="#F2F2F2">	
                                        <input type="text" name="res5" id="res5" size="3" value=""/>
                                </td>
                                <td  height="30" align="left" bgcolor="#F2F2F2">
                                        <p align="left"><font face="Bookman Old Style" size="2" color="#2e4057">mins</font></p>
                                </td>
                                <td height="30" align="right" bgcolor="#F2F2F2">
                                        <p align="right"><font face="Bookman Old Style" size="2" color="#2e4057">Clearance:</font></p>
                                </td>
                                <td  height="30" align="center" bgcolor="#F2F2F2">	
                                        <input type="text" name="clr5" id="clr5" size="3" value=""/>    		
                                </td>
                                <td  height="30" align="left" bgcolor="#F2F2F2">
                                        <p align="left"><font face="Bookman Old Style" size="2" color="#2e4057">mins</font></p>
                                </td>
                        </tr>
                    </table>
            </td>
        </tr>
        <tr>
        <td width=100% colspan="4" height="30">
            <p align="center"><font color="#2e4057" face="Bookman Old Style" size="2">&nbsp;<b>Report
            Display Format:&nbsp;</b>
                    &nbsp;<input type="radio" value="PDF" name="DisplayType" checked>PDF&nbsp;&nbsp; 
                    <input type="radio" value="HTMLCSS" name="DisplayType">HTML&nbsp;&nbsp; 
                    <input type="radio" value="EXC" name="DisplayType">EXCEL</font> 
                    </p>
            </td>
        </tr>
        </table>
        <input type="hidden" name="SelEwayName" value="<%=ewaylab%>">
        <input type="hidden" name="Selsetroad" value="<%=p_setroad%>">
    </form>
    </center>
    </div>
    
    <p align="center">
        <input type="button" value="Submit" id="jButton" tabindex="3" onClick="javascript: return validateForm(document.EmasLtmResFrm);">
    </p>
    
<script>assignValue()</script>

</body>
</html>
