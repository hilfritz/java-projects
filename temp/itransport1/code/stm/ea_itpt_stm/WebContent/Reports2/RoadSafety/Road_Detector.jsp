<%-- 
    Document    : Road_Detector.jsp
    Created     : Feb 8, 2012, 10:46:05 AM
    Author      : Harvy Torres
    History     : 

    Date           User        Comments
    23.05.2012      HT         Modified.

--%>

<%@ include file="../../websession.jsp"%>

<html>
    
    <head>
        <meta http-equiv="Content-Language" content="en-us">
        <meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
        <meta name="GENERATOR" content="Microsoft FrontPage 5.0">
        <meta name="ProgId" content="FrontPage.Editor.Document">
        <title>Road Safety Eng - Road Detector Report</title>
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
                alert("Date error: Please select a date in dd/mm/yyyy format");
                form.datebox1.focus();
                return false;
            }
			disableButtonForDownload(button);
            splitDt1 = form.datebox1.value.split("/");

            getSetDate = new Date(splitDt1[2], (splitDt1[1]-1), splitDt1[0]);

            document.RdDetCfgFrm.SetKey.value = setLessKeyDB(getNewDate, getSetDate);

            form.submit();

            return true;	
        }
    </script>
    
    <jsp:useBean id="MYdboBean" scope="page" class="itpt.stm.DboBean"></jsp:useBean>

    <body>
        <%
            String searchby = (request.getParameter("SearchBy") == null) ? "" : request.getParameter("SearchBy");	
            String junction = (request.getParameter("junctiontxt") == null) ? "" : request.getParameter("junctiontxt").toUpperCase();

            String sql="";

            if(searchby.equals("Name")){
                sql="SELECT distinct a.SITE_ID, substr(b.LOC_DESC,1,70) LOC_DESC  FROM GIS_GLIDE_SITE a, GIS_INTERSECTION b WHERE a.node_id = b.node_id ";
                sql=sql+" and upper(a.SITE_ID||b.loc_desc) like '%"; 
                sql=sql+junction+"%' order by LOC_DESC";	
            }
            else if(searchby.equals("All")){ 
                sql=" SELECT a.SITE_ID, substr(b.LOC_DESC,1,70) LOC_DESC  FROM GIS_GLIDE_SITE a, GIS_INTERSECTION b WHERE a.node_id = b.node_id order by LOC_DESC";	
            }
        %>

        <div align="center">

            <div align="center" style="width: 1024px;">

            <br><p><b><font color="#000000" size="3" face="Arial">ROAD SAFETY ENG - Road Detector Report</b></font></b></p><br>

            <table>
                <tr>
                    <td align="left">
                        <ol>
                            <font face="Bookman Old Style" size="2" color="#000000"><li>Select a Junction.</li></font>
                            <font face="Bookman Old Style" size="2" color="#000000"><li>Choose date by clicking in the textbox.</li></font>
                            <font face="Bookman Old Style" size="2" color="#000000"><li>Click "Submit" button to generate report.</li></font>
                        </ol>
                    </td>
                </tr>
            </table>

            <br><b><font face="Bookman Old Style" size="2" color="#000000">
            <%
                    if(searchby.equals("Name")) {out.println("Searched Location: " + junction);}
                    else if(searchby.equals("All")) {out.println("Searched All Location");}
            %>
            </font></b>

            <br><br>

            <form name="RdDetCfgFrm" method="POST" action="<%=RoadSafetyDir%>RepGenRoadSafety.jsp?Sel=2" target="__self">

                <table border="1" cellpadding="0" cellspacing="0" width="950" style="border-style:1px ridge #2e4057">

                <tr>
                    <td width="80%" height="20" align="center" >
                        <b>
                        <font face="Bookman Old Style" size="2" color="#2e4057">Select Junction</font></b>
                    </td>

                    <td width="20%" height="20" align="center">
                        <b><font face="Bookman Old Style" size="2" color="#2e4057">Select Date </font> </b>
                    </td>
                </tr>


                <tr>
                    <td width="80%" height="30" valign="middle" align="center" >

                    <select size="1" name="SelJuncID">

                        <%	
                            String loc="";
                            String locdec="";
                            String siteid="";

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
                                    %>
                                    <script>popMsg("error in access database")</script>
                                    <%
                            }
                            MYdboBean.takeDown();		
                        %>

                    </select>

                    </td>
                        <td width="20%" height="30" valign="middle" align="center">
                        <input type="text" name="datebox1" id="jDatepicker" size="10" maxlength="10" value="dd/mm/yyyy" onFocus="if(this.value == this.defaultValue) this.value = ''" >
                    </td>

                    </tr>

                </table>

            <input type="hidden" name="SetKey" value="">
			<input type="hidden" name="token" value="">

            </form>

            <p align="center">
            <input type="button" value="Submit" id="jButton" tabindex="3" name="B1" onClick="javascript: return validateForm(RdDetCfgFrm,this.id);">
            <input type="button" value="Return" id="jButton2" tabindex="3" name="B1" onClick="javascript:history.back()">
            </p>

            </div>
                        
        </div>

    </body>

</html>
