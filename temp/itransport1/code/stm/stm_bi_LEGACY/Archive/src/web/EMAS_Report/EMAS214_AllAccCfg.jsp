
<%@ include file="../websession.jsp"%>

<%
   if (!sessionUtil.hasFunctionAccess(FunctionTypeCode.REPORT.getKey(), "EMAS-011", rptType, true))
     return;
%>
<%
	String p_selroad="";
	String p_datebox1="";	
	String p_datebox2="";
		
	p_selroad=request.getParameter("SelExpWay");
	p_datebox1=request.getParameter("datebox1");
	p_datebox2=request.getParameter("datebox2");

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
        <meta name="GENERATOR" content="Microsoft FrontPage 4.0">
        <meta name="ProgId" content="FrontPage.Editor.Document">
        <title>EXPRESSWAY - All Accident and Breakdown Details</title>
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

    function popDisable(SelExpWay,datebox1,datebox2)
    {
            alert('Please use the date icon to select a date');
            //document.location = "<%=EMASReport%>EMAS214_AllAccCfg.jsp?SelExpWay="+SelRoad+"&datebox1="+datebox1+"&datebox2="+datebox2;
    }

    </script>

    <jsp:useBean id="MYdboBean" scope="page" class="itransport.stm.DboBean"></jsp:useBean>


    <body>

        <div align="center">

            <br>
            <p><b><font color="#000000" size="3" face="Arial">EXPRESSWAY - All Accident and Breakdown Details</font></b></p>
            <br>
            <table>
                <tr>
                    <td align="left">
                    <ol>
                        <li><font face="Bookman Old Style" size="2" color="#000000">Select one expressway name.</font></li>
                        <li><font face="Bookman Old Style" size="2" color="#000000">Select the start & end date of the report to be generated.</font></li>
                        <li><font face="Bookman Old Style" size="2" color="#000000">Click Submit button to confirm.</font></li>
                    </ol>
                    </td>
                </tr>
            </table>
            <br>
        </div>

        <div align="center">

            <form name="AllAccRepCfgFrm" method="POST" action="<%=EMASReport%>DispatchEML2.jsp?Sel=14" target="_self">

            <table border="1" cellpadding="0" cellspacing="0" width="75%" style="border-style:1px ridge GRAY" bgcolor="#F2F2F2">

                <tr>

                <td width="30%" height="30" align="center">
                    <p align="center"><b><font face="Bookman Old Style" size="2" color="#2e4057">Expressway</font></b>&nbsp;
                            <select size="1" name="SelExpWay">

                    <%
                                    String vcode="";
                                    String vname="";		  
                                    MYdboBean.setSQLQuery("SELECT DISTINCT EWAY_LAB, decode(EWAY_LAB,'TUN','CTE TUNNEL',EWAY_LAB) EWAYNAME FROM EWAY_CONFIG order by 2");
                                    try{
                                            MYdboBean.makeConnection();												// connect
                                            if(MYdboBean.checkStatement()){											// create stmt
                                                    if(MYdboBean.RunQuery()){											// exe. query, get rs
                                                            while(MYdboBean.getNextRec()){									// while get net rec
                                                                    vname = MYdboBean.getStrColumn("EWAYNAME");
                                                                    vcode = MYdboBean.getStrColumn("EWAY_LAB");
                                                            %>									
                                                                    <option value="<%=vcode%>"> &nbsp <%=vname%></option>
                                                            <%
                                                            }
                                                    }
                                            }
                                    }catch(Exception e){
                                            MYdboBean.takeDown();
                                            %>
                                                    <script>popMsg('Access database error!!')</script>
                                            <%
                                    }
                                    MYdboBean.takeDown();			
                            %>
                    </select></p></td>

                    <td width="70%" height="30" align="center" bgcolor="#F2F2F2">
                        <b><font face="Bookman Old Style" size="2" color="#2e4057">Start Date</font></b>&nbsp;
                        <input type="text" id="jDatepicker" name="datebox1" size="10" maxlength="10" value="dd/mm/yyyy" onFocus="if(this.value == this.defaultValue) this.value = ''">
                        &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
                        <b><font face="Bookman Old Style" size="2" color="#2e4057">End Date</font></b>&nbsp;
                        <input type="text" id="jDatepicker2" name="datebox2" size="10" maxlength="10" value="dd/mm/yyyy" onFocus="if(this.value == this.defaultValue) this.value = ''">
                    </td>

                </tr>

            </table>
            </form>

        </div>

        <p align="center">
            <input type="button" value="Submit" id="jButton" tabindex="3" onClick="javascript: return validateForm(AllAccRepCfgFrm);">
        </p>

    </body>

</html>
