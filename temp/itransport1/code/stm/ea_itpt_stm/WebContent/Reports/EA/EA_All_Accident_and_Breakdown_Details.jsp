<%-- 
    Document    : EA807_BDownCfg.jsp
    Created     : Feb 8, 2012, 10:46:05 AM
    Author      : Harvy Torres
    Description : Report for the All Accidents and Breakdown Details
    History     : 
    
    Date           User        Comments
    15.05.2012      HT         Modified. 
    21.05.2012      HT         * Remove the validating of the date as this will cause to generate error.
                               * Remove the checking of function access as it it is no longer needed
--%>

<%@ include file="../../websession.jsp"%>

<html>
    
    <head>
        <meta http-equiv="Content-Language" content="en-us">
        <meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
        <meta name="GENERATOR" content="Microsoft FrontPage 4.0">
        <meta name="ProgId" content="FrontPage.Editor.Document">
        <title>EMAS Arterial - All Accident and Breakdown Details</title>
        <link type="text/css" href="../../css/jspPages.css" rel="Stylesheet"/>
    </head>
    
    <%@ include file="../../webspecifics.jsp"%>

    <script language="javascript">
        function validateForm(form,button)
        {
            var splitDt1 = null;
            var getSetDate = null;
            var getNewDate = new Date();			
			
            
            if (form.datebox1.value == "" || form.datebox1.value == "dd/mm/yyyy")
            {
                displayStartDateAlarm();
                form.datebox1.focus();
                return false;
            }

            if (form.datebox2.value == "" || form.datebox2.value == "dd/mm/yyyy")
            {
                displayEndDateAlarm();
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

            <div align="center" style="width: 700px; margin-top: 2%">

            <p><b><font color="#000000" size="3" face="Arial">EMAS Arterial - All Accident and Breakdown Details</font></b></p>
            <br>
            <table>
                <tr>
                    <td align="left">
                    <ol>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Select one corridor name.</li></font>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Select the start & end date.</li></font>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Click "Submit" button to generate report.</li></font>
                    </ol>
                    </td>
                </tr>
            </table>
            <br>

            <form name="AllAccRepCfgFrm" method="POST" action="<%=EMASArterialDir%>RepGenEMASArterial.jsp?Sel=8" target="_self">

                <table border="1" cellpadding="0" cellspacing="0" width="75%" style="border-style:1px ridge GRAY" >

                    <tr>
                    <td width="50%" height="30" align="center">
                        <b><font face="Bookman Old Style" size="2" color="#2e4057">EMAS Arterial Corridor</font></b>&nbsp;
                                <select size="1" name="SelEA">

                        <%	
                            MYdboBean.setSQLQuery("SELECT * FROM EAC_CONFIG order by EAC_DESC");
                            try{
                                MYdboBean.makeConnection();					
                                if(MYdboBean.checkStatement()){					
                                    if(MYdboBean.RunQuery()){					
                                        while(MYdboBean.getNextRec()){				
                                        %>									
                                                <option><%=MYdboBean.getStrColumn("EAC_DESC")%></option>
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
                        </select></td>
                    </tr>
                    <tr>
                    <td width="50%" height="30" align="center">
                        <b><font face="Bookman Old Style" size="2" color="#2e4057">Start Date&nbsp;
                            <input type="text" id="jDatepicker" name="datebox1" size="10" maxlength="10" readonly="readonly"
                           value="dd/mm/yyyy" onFocus="if(this.value == this.defaultValue) this.value = ''"
                           onclick="this.value = ''">
                                &nbsp;&nbsp;&nbsp;End Date&nbsp;
                    <input type="text" id="jDatepicker2" name="datebox2" size="10" maxlength="10" readonly="readonly"
                           value="dd/mm/yyyy" onFocus="if(this.value == this.defaultValue) this.value = ''"
                           onclick="this.value = ''">
                        </font></b>
                    </td>
                    </tr>
                    
                    <input type="hidden" name="SetKey" value="">
					<input type="hidden" name="token" value="">
                    
                </table>

            <p align="center">
                <input type="button" value="Submit" id="jButton" tabindex="3" onClick="javascript: return validateForm(AllAccRepCfgFrm,this.id);">
            </p>

            </form>

         </div>
        </div>
    </body>

</html>
