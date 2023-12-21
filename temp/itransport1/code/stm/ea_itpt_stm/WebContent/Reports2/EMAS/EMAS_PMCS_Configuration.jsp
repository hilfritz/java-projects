<%-- 
    Document    : EMAS_PMCS_Configuration.jsp
    Created     : Feb 8, 2012, 10:46:05 AM

    History     : 

    Date           User        Comments
    24.05.2012      HT         Modified 
--%>

<%@ include file="../../websession.jsp"%>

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
        <link type="text/css" href="../../css/jspPages.css" rel="Stylesheet"/>
        <title>EXPRESSWAY - Tunnel Equipment Measure Curves - PMCS</title>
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
		  disableButtonForDownload(button);
                splitDt1 = form.datebox1.value.split("/");
                
                getSetDate = new Date(splitDt1[2], (splitDt1[1]-1), splitDt1[0]);
                
                document.PMCSRepCfgFrm.SetKey.value = setKeyDB(getNewDate, getSetDate);

                form.submit();

                return true;	
        }

        function reloadForm(selRoad,datebox1)
        {
                document.location = "EMAS_PMCS_Configuration.jsp?SelRoad="+selRoad+"&datebox1="+datebox1+'&rptType=<%=rptType%>';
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
        }
    </script>

    <jsp:useBean id="MYdboBean1" scope="page" class="itpt.stm.DboBean"></jsp:useBean>
    <jsp:useBean id="MYdboBean" scope="page" class="itpt.stm.DboBean">
    </jsp:useBean>


    <body>

        <div align="center">

            <div align="center" style="width: 1024px;">
                
            <br>
            <p><b><font color="#000000" size="3" face="Arial">EXPRESSWAY - Tunnel Equipment Measure Curves - PMCS</font></b></p>
            <br>
            <table>
                <tr>
                    <td align="left">
                    <ol>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Select a tunnel.</li></font>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Select a equipment to be measured.</li></font>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Select a measure date.</li></font>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Click "Submit" button to generate report.</li></font>
                    </ol>
                    </td>
                </tr>
            </table>
            <br>

            <form name="PMCSRepCfgFrm" method="POST" action="<%=EMASDir%>RepGenEMAS.jsp?Sel=18" target="_self">

                <table border="2" cellpadding="0" cellspacing="0" width="75%" style="border-style:1px ridge #2e4057">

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
                                    e.printStackTrace();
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
					 
                                    String sql1 = "SELECT EQT_ID, LOC_DESC FROM V_NEW_PMCS_EQUIP WHERE EWAYNAME = ";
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
                                            MYdboBean1.takeDown();
                                            e.printStackTrace();
                                    }

                                    MYdboBean1.takeDown();
                            %>
                            &nbsp; </select>

                        </td>

                        <td width="20%" height="60" align="center">
                            <font face="Bookman Old Style" size="2" color="#2e4057"><b>Measure Date</b></font><br>
                            <input type="text" id="jDatepicker" name="datebox1" size="10" maxlength="10" value="dd/mm/yyyy" onFocus="if(this.value == this.defaultValue) this.value = ''">
                        </td>

                    </tr>

                </table>
  		<input type="hidden" name="token" value="">
                <input type="hidden" name="selsetroad" value="<%=p_setroad%>">
                <input type="hidden" name="seltunnel" value="<%=ewayLab%>">
                <input type="hidden" name="SetKey" value="">
                <input type="hidden" name="stmRequestor" value="<%=sessionUtil.getUser().getRealName()%>">

            </form>


            <p align="center">
                <input type="button" value="Submit" id="jButton" tabindex="3" onClick="javascript: return validateForm(PMCSRepCfgFrm,this.id);">
            </p>

            <script>assignValue()</script>

            </div>

        </div>
                
    </body>

</html>
