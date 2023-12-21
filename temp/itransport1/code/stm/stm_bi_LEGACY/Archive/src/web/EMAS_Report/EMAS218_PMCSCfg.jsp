
<%@ include file="../websession.jsp"%>

<%
   if (!sessionUtil.hasFunctionAccess(FunctionTypeCode.REPORT.getKey(), "EMAS-015", rptType, true))
     return;
%>
<%
	String ewayCode="";
	String p_setroad="";
	String p_selroad="";
	String ewayLab = "";
	String p_SelType="";	   
	String p_datebox1="";	
	p_selroad=request.getParameter("SelRoad");
	p_datebox1=request.getParameter("datebox1");
	p_SelType=request.getParameter("SelType");
	
	if (p_selroad==null)
		p_selroad="";	
	if (p_datebox1==null)
		p_datebox1="dd/mm/yyyy";

%>

<html>
    
    <head>
        <meta http-equiv="Content-Language" content="en-us">
        <meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
        <meta name="GENERATOR" content="Microsoft FrontPage 4.0">
        <meta name="ProgId" content="FrontPage.Editor.Document">
        <link type="text/css" href="css/jspPages.css" rel="Stylesheet"/>
        <title>EXPRESSWAY - Tunnel Equipment Measure Curves - PMCS</title>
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

                form.submit();

                return true;	
        }

        function popDisable(selRoad,datebox1,SelType){
                alert('Please use the date icon to select a date');
                //document.location = "<%=EMASReport%>EMAS218_PMCSCfg.jsp?SelRoad="+selRoad+"&datebox1="+datebox1+"&SelType="+document.PMCSRepCfgFrm.SelType.options[document.PMCSRepCfgFrm.SelType.selectedIndex].value;
        }

        function reloadForm(selRoad,datebox1)
        {
                //self.reload();
                document.location = "EMAS218_PMCSCfg.jsp?SelRoad="+selRoad+"&datebox1="+datebox1+'&rptType=<%=rptType%>';
        } 

        function assignValue()
        {
                var setroad = document.PMCSRepCfgFrm.selsetroad.value;
                if("<%=p_selroad%>"==""){
                        document.PMCSRepCfgFrm.SelRoad.value=setroad;
                }
                else
                {
                        document.PMCSRepCfgFrm.SelRoad.value="<%=p_selroad%>";
                }
                document.PMCSRepCfgFrm.datebox1.value="<%=p_datebox1%>";
                //document.PMCSRepCfgFrm.SelType.value="<%=p_SelType%>";
        }
    </script>

    <jsp:useBean id="MYdboBean1" scope="page" class="itransport.stm.DboBean"></jsp:useBean>
    <jsp:useBean id="MYdboBean" scope="page" class="itransport.stm.DboBean">
    </jsp:useBean>


    <body>

        <div align="center">
            <br>
            <p><b><font color="#000000" size="3" face="Arial">EXPRESSWAY - Tunnel Equipment Measure Curves - PMCS</font></b></p>
            <br>
            <table>
                <tr>
                    <td align="left">
                    <ol>
                        <li><font face="Bookman Old Style" size="2" color="#000000">Select a Tunnel.</font></li>
                        <li><font face="Bookman Old Style" size="2" color="#000000">Select a equipment to be measured.</font></li>
                        <li><font face="Bookman Old Style" size="2" color="#000000">Select a measure date.</font></li>
                        <li><font face="Bookman Old Style" size="2" color="#000000">Click Submit button to confirm.</font></li>
                    </ol>
                    </td>
                </tr>
            </table>
            <br>
        </div>

        <div align="center">

        <form name="PMCSRepCfgFrm" method="POST" action="<%=EMASReport%>DispatchEML2.jsp?Sel=18" target="_blank">
            
            <table border="2" cellpadding="0" cellspacing="0" width="75%" style="border-style:1px ridge GRAY" bgcolor="#F2F2F2">

                <tr>      

                    <td width="20%" height="60" align="center">

                        <font face="Bookman Old Style" size="2" color="#2e4057"><b>Tunnel</b> </font><br>

                        <select size="1" name="SelRoad" onchange="javascript:reloadForm(SelRoad.value,datebox1.value);">

                        <%	
                            String vcode="";
                            String vname="";int lncnt=0;
                            MYdboBean.setSQLQuery("SELECT distinct EWAY_LAB, decode(EWAY_LAB,'TUN','CTE TUNNEL',EWAY_LAB) EWAYNAME FROM EWAY_CONFIG WHERE EWAY_LAB IN('TUN','FCT','WVT') order by 2");	// prepare sql
                            try{
                                MYdboBean.makeConnection();												// connect
                                if(MYdboBean.checkStatement()){											// create stmt
                                    if(MYdboBean.RunQuery()){											// exe. query, get rs
                                            while(MYdboBean.getNextRec()){									// while get net rec

                                                    vname = MYdboBean.getStrColumn("EWAYNAME");
                                                    vcode = MYdboBean.getStrColumn("EWAY_LAB");

                                                    if (lncnt==0) {p_setroad=vcode; lncnt=lncnt+1;}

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

                        </select> 
                    </td>

                    <td width="60%" height="60" align="center">
                        <font face="Bookman Old Style" size="2" color="#2e4057"><b>Equipment</b></font> <br>
                        <select size="1" name="SelType">
                        <%	
                                String eqt="";
                                String loc_desc="";
                                ewayLab=request.getParameter("SelRoad");
                                if (ewayLab== null) {ewayLab = p_setroad;}
                                if (ewayLab== null) {ewayLab = "''";}

                                String sql1 = "SELECT EQT_ID, LOC_DESC FROM V_PMCS_EQUIP WHERE EWAYNAME = ";
                                sql1 = sql1 + "'"+ ewayLab + "'";
                                sql1 = sql1 + " order by EQT_ID";

                                MYdboBean1.setSQLQuery(sql1);	// prepare sql
                                try{
                                        MYdboBean1.makeConnection();												// connect
                                        if(MYdboBean1.checkStatement()){											// create stmt
                                                if(MYdboBean1.RunQuery()){											// exe. query, get rs

                                                        while(MYdboBean1.getNextRec()){
                                                                eqt = MYdboBean1.getStrColumn("EQT_ID");
                                                                loc_desc = MYdboBean1.getStrColumn("LOC_DESC");
                        %>
                                                                <option value="<%=eqt%> -- <%=loc_desc%>"><%=eqt%> -- <%=loc_desc%></option>;
                        <%
                                                        }
                                                }
                                        }
                                }
                                catch(Exception e){
                                        e.printStackTrace();
                                        MYdboBean1.takeDown();
                        %>
                                        <script>popMsg('Access Database Error!!')</script>
                        <%
                                }

                                MYdboBean1.takeDown();
                        %>
                        &nbsp; </select>

                    </td>

                    <td width="20%" height="60" align="center" bgcolor="#F2F2F2">
                        <font face="Bookman Old Style" size="2" color="#2e4057"><b>Measure Date</b></font><br>
                        <input type="text" id="jDatepicker" name="datebox1" size="10" maxlength="10" value="dd/mm/yyyy" onFocus="if(this.value == this.defaultValue) this.value = ''">
                    </td>

                </tr>

            </table>
                    
            <input type="hidden" name="selsetroad" value="<%=p_setroad%>">
            <input type="hidden" name="seltunnel" value="<%=ewayLab%>">
                
        </form>

        </div>

        <p align="center">
            <input type="button" value="Submit" id="jButton" tabindex="3" onClick="javascript: return validateForm(PMCSRepCfgFrm);">
        </p>

    <script>assignValue()</script>


    </body>

</html>
