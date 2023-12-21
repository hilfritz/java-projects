<%-- 
    Document    : TP408_JuncCountCfg.jsp
    Created     : Feb 8, 2012, 10:46:05 AM

    History     : 

    Date           User        Comments
    01.06.2012      HT         Modified 
--%>

<%@ include file="../../websession.jsp"%>

<%
    String junctionname = request.getParameter("txtjunction");
%>

<html>

    <head>
        <meta http-equiv="Content-Language" content="en-us">
        <meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
        <meta name="GENERATOR" content="Microsoft FrontPage 4.0">
        <meta name="ProgId" content="FrontPage.Editor.Document">
        <title>Planning - Junction Count Data </title>
        <link type="text/css" href="../../css/jspPages.css" rel="Stylesheet"/>
    </head>
    
    <%@ include file="../../webspecifics2.jsp"%>
    
    <script language="javascript">
         function validateForm(form,button)        {
            if (form.datebox1.value == "" || form.datebox1.value == "dd/mm/yyyy")
            {
                alert("Invalid Date. Please supply date.");
                form.datebox1.focus();
                return false;
            }
	     disableButtonForDownload(button);
            form.submit();

            return true;	
        }

        function checkLocOptions()
        {
            var selRecord = document.getElementById('SelJuncID');

            if( selRecord.options[0] == null)
            {
            document.location="<%=TransportPlanningDir%>TP408_JuncCountSearchBy.jsp<%=paramStr%>";
            alert('Select another junction, no junction name like selected junction');
            }
        }
    </script>
    
    <jsp:useBean id="MYdboBean" scope="page" class="itpt.stm.DboBean"></jsp:useBean>

    <body>
        
        <div align="center">

            <div align="center" style="width: 1024px;">

                <br><p><b><font color="#000000" size="3" face="Arial">Junction Count Data</font></b></p><br>

                <table>
                    <tr>
                        <td align="left">
                            <ol>
                                <font face="Bookman Old Style" size="2" color="#000000"><li>Select a junction ID from the list box</li></font>
                                <font face="Bookman Old Style" size="2" color="#000000"><li>Select measured date</li></font>
                                <font face="Bookman Old Style" size="2" color="#000000"><li>Click "Submit" button to generate report.</li></font>
                            </ol>
                        </td>
                    </tr>
                </table>

                <br>

                <form name="JuncCntCfg" method="POST" action="<%=TransportPlanningDir%>RepGenTransportPlan.jsp?Sel=8" target="_self">
                    <div align="center">
                        <table border="1" width="900" style="border-style:1px ridge GRAY" cellspacing="0" cellpadding="0" >
                            <tr>
                                <td align="center" width="80%" height="20"><font face="Bookman Old Style" color="#2e4057" size="2"><b>Junction ID</b></font></td>
                                <td align="center" width="20%" height="20"><font face="Bookman Old Style" color="#2e4057" size="2"><b>Date</b></font></td>
                            </tr>
                            <tr>
                                <td valign="middle" align="center" width="80%" height="30">
                                <select size="1" name="SelJuncID" >

                                            <%	
                                                    String loc="";
                                                    String locdec="";
                                                    String siteid="";
                                                    String sql="";
                                                    junctionname = junctionname.toUpperCase();

                                                    sql=" SELECT a.SITE_ID, substr(b.LOC_DESC,1,70) LOC_DESC  FROM GIS_GLIDE_SITE a, GIS_INTERSECTION b ";
                                                    sql=sql+" WHERE a.node_id = b.node_id and upper(b.LOC_DESC) like '%";
                                                    sql=sql+junctionname+"%' order by LOC_DESC";

                                                    MYdboBean.setSQLQuery(sql);
                                                    try{
                                                            MYdboBean.makeConnection();												
                                                            if(MYdboBean.checkStatement()){											
                                                                    if(MYdboBean.RunQuery()){											
                                                                            while(MYdboBean.getNextRec()){	
                                                                                    siteid = MYdboBean.getStrColumn("SITE_ID");
                                                                                    loc = MYdboBean.getStrColumn("LOC_DESC");
                                                                                            locdec = loc;
                                                                            %>									
                                                                                    <option value="<%=siteid%>"><%=siteid%> - <%=locdec%></option>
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
                                            <script> checkLocOptions()</script>
                                    </select>
                                    </td>
                                <td valign="middle" align="center" width="20%" height="30">
                                    <p align="center"><input type="text" name="datebox1" size="10" maxlength="10" value="dd/mm/yyyy" id="jDatepicker" readonly="readonly" onclick="this.value=''"
                                                            onFocus="if(this.value == this.defaultValue) this.value = ''" >
                                </td>
                            </tr>
					<input type="hidden" name="token" value="">
                        </table>

                </form>

                <p align="center">
                    <input type="button" value="Submit" id="jButton" name="B1" tabindex="3" onClick="javascript: return validateForm(JuncCntCfg,this.id);">
                    <input type="button" value="Return" id="jButton2" tabindex="3" name="B1" onClick="javascript:history.back()">
                </p>
                
            </div>
                                            
        </div>

    </body>

</html>
