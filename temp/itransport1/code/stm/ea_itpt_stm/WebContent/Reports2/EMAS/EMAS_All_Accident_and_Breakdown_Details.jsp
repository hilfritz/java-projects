<%-- 
    Document    : EMAS_All_Accident_and_Breakdown_Details.jsp
    Created     : Feb 8, 2012, 10:46:05 AM

    History     : 

    Date           User        Comments
    24.05.2012      HT         Modified 
--%>

<%@ include file="../../websession.jsp"%>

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
        <link type="text/css" href="../../css/jspPages.css" rel="Stylesheet"/>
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

            if (form.datebox2.value == "" || form.datebox2.value == "dd/mm/yyyy")
            {
                    alert("End date error: Please select a date in dd/mm/yyyy format");
                    form.datebox2.focus();
                    return false;
            }

			disableButtonForDownload(button);
            splitDt1 = form.datebox1.value.split("/");

            getSetDate = new Date(splitDt1[2], (splitDt1[1]-1), splitDt1[0]);

            document.AllAccRepCfgFrm.SetKey.value = setKeyDB(getNewDate, getSetDate);

            form.submit();

            return true;	
        }
    </script>

    <jsp:useBean id="MYdboBean" scope="page" class="itpt.stm.DboBean"></jsp:useBean>


    <body>

        <div align="center">

            <div align="center" style="width: 1024px;">

            <br>
            <p><b><font color="#000000" size="3" face="Arial">All Accident and Breakdown Details on Expressway</font></b></p>
            <br>
            <table>
                <tr>
                    <td align="left">
                    <ol>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Select expressway.</li></font>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Select start & end date.</li></font>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Click "Submit" button to generate report.</li></font>
                    </ol>
                    </td>
                </tr>
            </table>
            <br>
            
            <form name="AllAccRepCfgFrm" method="POST" action="<%=EMASDir%>RepGenEMAS.jsp?Sel=14" target="_self">

                <table border="1" cellpadding="0" cellspacing="0" width="75%" style="border-style:1px ridge #2e4057">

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

                        <td width="70%" height="30" align="center">
                            <b><font face="Bookman Old Style" size="2" color="#2e4057">Start Date</font></b>&nbsp;
                            <input type="text" id="jDatepicker" name="datebox1" size="10" maxlength="10" value="dd/mm/yyyy" readonly="readonly" onclick="this.value=''" 
                                onFocus="if(this.value == this.defaultValue) this.value = ''">
                            &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
                            <b><font face="Bookman Old Style" size="2" color="#2e4057">End Date</font></b>&nbsp;
                            <input type="text" id="jDatepicker2" name="datebox2" size="10" maxlength="10" value="dd/mm/yyyy" readonly="readonly" onclick="this.value=''" 
                                onFocus="if(this.value == this.defaultValue) this.value = ''">
                        </td>

                    </tr>
		    <input type="hidden" name="token" value="">
                    <input type="hidden" name="SetKey" value="">
	             <input type="hidden" name="stmRequestor" value="<%=sessionUtil.getUser().getRealName()%>">
                </table>

            </form>

            <p align="center">
                <input type="button" value="Submit" id="jButton" tabindex="3" onClick="javascript: return validateForm(AllAccRepCfgFrm,this.id);">
            </p>

            </div>

        </div>

    </body>

</html>
