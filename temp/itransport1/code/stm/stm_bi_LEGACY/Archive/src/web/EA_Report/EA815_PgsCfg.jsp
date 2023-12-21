
<%@ include file="../websession.jsp"%>

<%
   if (!sessionUtil.hasFunctionAccess(FunctionTypeCode.REPORT.getKey(), "EA-015", rptType, true))
      return;
%>
<%	
	String p_selarea="";
	String p_datebox1="";
	String p_datebox2="";
        String p_reptype="";   			
	String p_carpark="";
	String p_interval="";		
	String area_code="";
	String setarea="";
	String p_TypeAva="";
	String p_TypeOcc="";
		        		
	p_selarea=request.getParameter("SelArea");
	p_datebox1=request.getParameter("datebox1");
	p_datebox2=request.getParameter("datebox2");
	p_reptype=request.getParameter("RepType");
	p_interval=request.getParameter("Interval");
	p_TypeOcc=request.getParameter("TypeOcc");
	p_TypeAva=request.getParameter("TypeAva");
		
	if (p_selarea==null)
		p_selarea="";	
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
        <title>PGS Report</title>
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

                if ((form.TypeOcc.checked==false)&&(form.TypeAva.checked==false)) 
                {
                        alert("Please select at least 1 data type");
                        return false;
                }

                form.submit();

                return true;	
        }

        function popDisable(){
                //alert('Please use the date icon to select a date');
        }

        function reloadForm(selarea,datebox1,datebox2)
        {
                //alert(selarea);
                var reptype;
                var occ,ava;

                if (document.EaPgsFrm.TypeOcc.checked==true)
                        occ="1";
                else
                    occ="0";
                if (document.EaPgsFrm.TypeAva.checked==true)
                        ava="1";
                else
                    ava="0";

                if (document.EaPgsFrm.RepType[0].checked==true)
                        reptype="1";
                else
                        reptype="2"; 

                var interval;
                if (document.EaPgsFrm.Interval[0].checked==true)
                        interval="5";
                else if (document.EaPgsFrm.Interval[1].checked==true)
                        interval="15"; 
                else if (document.EaPgsFrm.Interval[2].checked==true)
                        interval="30"; 	
                else
                        interval="60"; 		
                document.location = "<%=EAReport%>EA815_PgsCfg.jsp?SelArea="+selarea+"&datebox1="+datebox1+"&datebox2="+datebox2+"&RepType="+reptype+"&Interval="+interval+"&TypeOcc="+occ+"&TypeAva="+ava+'&rptType=<%=rptType%>';
        }        

        function assignValue(){
                var resetarea = document.EaPgsFrm.selsetarea.value;
                if("<%=p_selarea%>"=="")
                {
                document.EaPgsFrm.SelArea.value=resetarea;
                }
                else 
                {
                        document.EaPgsFrm.SelArea.value="<%=p_selarea%>";
                }
                document.EaPgsFrm.datebox1.value="<%=p_datebox1%>";
                document.EaPgsFrm.datebox2.value="<%=p_datebox2%>";

                if ("<%=p_TypeOcc%>"=="1") 
                        document.EaPgsFrm.TypeOcc.checked=true;
                else 
                        document.EaPgsFrm.TypeOcc.checked=false;

                if ("<%=p_TypeAva%>"=="1") 
                        document.EaPgsFrm.TypeAva.checked=true;
                else 
                        document.EaPgsFrm.TypeAva.checked=false;

                if ("<%=p_reptype%>"=="1"||"<%=p_reptype%>"=="null") 
                        document.EaPgsFrm.RepType[0].checked=true; 
                else
                        document.EaPgsFrm.RepType[1].checked=true; 

                if ("<%=p_interval%>"=="5"||"<%=p_interval%>"=="null") 
                        document.EaPgsFrm.Interval[0].checked=true; 
                else if("<%=p_interval%>"=="15")
                        document.EaPgsFrm.Interval[1].checked=true; 
                else if("<%=p_interval%>"=="30")
                        document.EaPgsFrm.Interval[2].checked=true; 
                else
                        document.EaPgsFrm.Interval[3].checked=true;   
        }
    </script>

<jsp:useBean id="MYdboBean" scope="page" class="itransport.stm.DboBean">
</jsp:useBean>


<body>
<%
	area_code = request.getParameter("SelArea");
	String hr="", mi="", temp="";
	int	i=0;
%>

        <div align="center">
            
            <br>
            <p><b><font color="#000000" size="3" face="Arial">EMAS Arterial PGS Report</font></b></p>
            <br>
            <table>
                <tr>
                    <td align="left">
                    <ol>
                        <li><font face="Bookman Old Style" size="2" color="#000000">Select Area.</font></li>
                        <li><font face="Bookman Old Style" size="2" color="#000000">Select a carpark.</font></li>
                        <li><font face="Bookman Old Style" size="2" color="#000000">Select start date and end date.</font></li>
                        <li><font face="Bookman Old Style" size="2" color="#000000">Select report type and interval.</font></li>
                        <li><font face="Bookman Old Style" size="2" color="#000000">Click Submit button to confirm.</font> </li>
                    </ol>
                    </td>
                </tr>
            </table>
            <br>
        </div>

    <div align="center">

    <form name="EaPgsFrm" method="POST" action="<%=EAReport%>DispatchEAL2.jsp?Sel=15" target="main">
        <table border="1" cellpadding="0" cellspacing="0" width="75%" bgcolor="#F2F2F2" style="border-style:1px ridge GRAY">
        <tr>            
            <td width="100%" height="30" colspan="2" align="center" valign="middle" align="center"> 
                    <b><font face="Bookman Old Style" size="2" color="#2e4057">Area</font></b>&nbsp;
                    <select size="1" width="40%" name="SelArea" onchange="javascript:reloadForm(SelArea.value,datebox1.value,datebox2.value);">        
                    <%	
                            String vcode="";
                            String vname="";int cntarea=0;
                            MYdboBean.setSQLQuery("SELECT distinct AREA FROM PGS_CARPARK order by AREA");	// prepare sql
                            try{
                                    MYdboBean.makeConnection();												// connect
                                    if(MYdboBean.checkStatement()){											// create stmt
                                            if(MYdboBean.RunQuery()){											// exe. query, get rs
                                                    while(MYdboBean.getNextRec()){									// while get net rec						
                                                            vname = MYdboBean.getStrColumn("AREA");
                                                            if(cntarea==0){								
                                                                    setarea=MYdboBean.getStrColumn("AREA");
                                                                    cntarea=cntarea+1;
                                                            }
                                                            %>
                                                            <option value="<%=vname%>"> &nbsp; <%=vname%></option>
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
        <tr>
            <td width="50%" height="30" align="center" bgcolor="#F2F2F2">
                    <b><font face="Bookman Old Style" size="2" color="#2e4057">Carpark Location</font></b><br>
            <select size="1" width="50%" name="SelLoc">     
            <%            	
                            String vloc="",vlocname="";						
                            area_code=request.getParameter("SelArea");	
                            if(area_code==null){area_code=setarea;}
                            MYdboBean.setSQLQuery("SELECT CMS_ID, NAME FROM PGS_CARPARK where AREA='"+area_code+"' ORDER BY NAME");	// prepare sql
                            try{
                                    MYdboBean.makeConnection();												// connect
                                    if(MYdboBean.checkStatement()){											// create stmt
                                            if(MYdboBean.RunQuery()){											// exe. query, get rs
                                                    while(MYdboBean.getNextRec()){									// while get net rec
                                                            vloc = MYdboBean.getStrColumn("CMS_ID");
                                                            vlocname = MYdboBean.getStrColumn("NAME");

                                                            %>
                                                            <option value="<%=vloc%>"> &nbsp; <%=vlocname%></option>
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
            <td width="50%" height="30" align="center" bgcolor="#F2F2F2" >
                    <font size="2" color="#2e4057" face="Bookman Old Style"><b>Measure Date</b><br>
                    Start &nbsp;
            <input type="text" id="jDatepicker" name="datebox1" size="10" maxlength="10" value="dd/mm/yyyy" onFocus="if(this.value == this.defaultValue) this.value = ''">

                    &nbsp;&nbsp;&nbsp;
            End &nbsp;</font>
            <input type="text" id="jDatepicker2" name="datebox2" size="10" maxlength="10" value="dd/mm/yyyy" onFocus="if(this.value == this.defaultValue) this.value = ''">
  
            </td>
        </tr>
        <tr>
            <td width="50%" height="30" bgcolor="#F2F2F2" align="center">
                <font face="Bookman Old Style" size="2" color="#2e4057"><b>Data Type</b>&nbsp;
            <input type="checkbox" name="TypeOcc" value="1">Occupancy % &nbsp; 
            <input type="checkbox" name="TypeAva" value="1">Lots availability</font>  
            </td> 
            <td width="50%" height="30" bgcolor="#F2F2F2" align="center">
                <font face="Bookman Old Style" size="2" color="#2e4057"><b>Report Type</b>&nbsp;
            <input type="radio" value="1" name="RepType" checked>Data&nbsp; 
            <input type="radio" value="2" name="RepType">Chart &nbsp;
            </td> 
        </tr>    
        <tr>
            <td width="100%" height="30" colspan="2" bgcolor="#F2F2F2" align="center">
                <font face="Bookman Old Style" size="2" color="#2e4057"><b>Interval</b>&nbsp;
            <input type="radio" value="5" name="Interval" checked>5 mins &nbsp; 
            <input type="radio" value="15" name="Interval">15 mins &nbsp;
            <input type="radio" value="30" name="Interval">30 mins &nbsp;
            <input type="radio" value="60" name="Interval">1 hour</font>  
            </td> 
        </tr>  

        </table>
            <input type="hidden" name="selsetarea" value="<%=setarea%>" >
    </form>

    </div>

    <p align="center">
        <input type="button" value="Submit" id="jButton" tabindex="3" onClick="javascript: return validateForm(EaPgsFrm);">
    </p>
    
<script>assignValue()</script>


</body>
</html>
