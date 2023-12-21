<%-- 
    Document    : Arterial_Road_Counting_Station_Location.jsp
    Created     : Feb 8, 2012, 10:46:05 AM
    Author      : Harvy Torres
    History     : 

    Date           User        Comments
    23.05.2012      HT          <UI-DB> Modified. Added for DB TIDM Switching
    29.05.2012      HT          <UI>  Added Note for the Average Data

--%>

<%@ include file="../../websession.jsp"%>

<html>
    
    <head>
        <meta http-equiv="Content-Language" content="en-us">
        <meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
        <meta name="GENERATOR" content="Microsoft FrontPage 5.0">
        <meta name="ProgId" content="FrontPage.Editor.Document">
        <title>Road Safety Eng - Arterial Road Counting Station Report</title>
        <link type="text/css" href="../../css/jspPages.css" rel="Stylesheet"/>
    </head>
    
    <%@ include file="../../webspecifics2.jsp"%>
        
    <script language="javascript">
        function checkDateOptions()
        {
            var selRecord = document.getElementById('SelRecord');
            if( selRecord.options[0] == null)
            {
                alert('Select another date, no surveys conducted on selected date');
		  document.location="<%=RoadSafetyDir%>Arterial_Road_Counting_Station.jsp<%= paramStr %>";
            }
        }

        function validateForm(form,button){

            if ((form.SelRecord.value == null)||(form.SelRecord.value == "")){
                alert('Cannot generate data. No record found. Try again.');
                form.SelRecord.focus();
                return false;
            }

            document.CtStnCfgFrm.SetKey.value = setOneKeyDB("");
	     disableButtonForDownload(button);

            form.submit();
            
            return true;
        }
    </script>


    <jsp:useBean id="MYdboBean" scope="page" class="itpt.stm.DboBean"></jsp:useBean>

    <body>
        
        <%
            String svloc="", startRec="", siteid="";
            String sql="", strsel="";

            String svdate = request.getParameter("datebox1").substring(0, 6);
            svdate = svdate.concat(request.getParameter("datebox1").substring(8,10));
            strsel = "Select Start Record Time, Site_ID and Survey Location";
        %>

            <div id="head1" align="center">
                <br>
                <p><b><font color="#000000" size="3" face="Arial">ROAD SAFETY - Arterial Road Counting Station Report (Query By Site Date)</font></b></p>

                <br>
                <table border="0" cellpadding="0" cellspacing="0" >

                <tr>

                    <td align="left">
                        <ol>
                            <font face="Bookman Old Style" size="2" color="#000000"><li>Select a survey record.</li></font><br>
                            <ul>
                                <font face="Arial" size="2" color="#000000"><li><b>NOTE: </b> Survey is according to Date and Time, Site ID and Survey Location.</li></font>
                            </ul><br>
                            <font face="Bookman Old Style" size="2" color="#000000"><li>Click "Submit" button to generate report.</li></font><br>
                            <ul>
                                <font face="Arial" size="2" color="#000000"><li><b>NOTE: </b>Average Data is based on the selected date range.</li></font>
                            </ul>
                        </ol>
                    </td>

                </tr>

                </table>

                <br>

                <b><font size = "2" face="Arial" color="#2e4057">Searched 
                <%
                        out.println("Date : " + svdate);
                %>
                </font></b><br><br>

                <form name="CtStnCfgFrm" method="POST" action="<%=RoadSafetyDir%>RepGenRoadSafety.jsp?Sel=1" target="__self">

                <table border="1" cellpadding="0" cellspacing="0" width="900" style="border-style:1px ridge #2e4057">

                    <tr>
                        <td width="100%"align="center"  height="20"><b>
                            <font color="#2e4057" face="Bookman Old Style" size="2"><%=strsel%></font></b>&nbsp;
                        </td>
                    </tr>

                    <tr>
                        <td width="100%" align="center"  height="30">
                            <select size="1" name="SelRecord">
                            <%
                                    sql = "SELECT Distinct STARTREC, LOCATION, SITE_ID FROM dbo.TM_SURVEY_CLASS where ";
                                    sql = sql.concat("STARTREC like '%");
                                    sql = sql.concat(svdate);
                                    sql = sql.concat("%'");

                                    MYdboBean.setSQLQuery(sql);
                                    try{
                                            MYdboBean.makeConnection();												
                                            if(MYdboBean.checkStatement()){											
                                                    if(MYdboBean.RunQuery()){											
                                                            while(MYdboBean.getNextRec()){	
                                                                    startRec	= MYdboBean.getStrColumn("STARTREC");
                                                                    svloc		= MYdboBean.getStrColumn("LOCATION");
                                                                    siteid		= MYdboBean.getStrColumn("SITE_ID");
                                                                    %>
                                                                    <option value="<%=startRec%>-<%=siteid%>"><%=startRec%>&nbsp;|&nbsp;<%=siteid%>&nbsp;|&nbsp;<%=svloc%></option>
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
                                <script> checkDateOptions()</script>	
                            </select>
                        </td>   
                    </tr>

                </table>

                <p align="center">
                    <input type="submit" value="Submit" name="B1" id="jButton" tabindex="3" onClick="return validateForm(document.CtStnCfgFrm,this.id);" style="font-size: 10pt">
                    <input type="button" value="Return" id="jButton2" name="B2" onClick="javascript:history.back()" style="font-size: 10pt">
                </p>

                <input type="hidden" name="SelRoadType" value="2">
                <input type="hidden" name="RSelDate" value="0">
                <input type="hidden" name="SetKey" value="">
				<input type="hidden" name="token" value="">

            </form>

        </div>

    </body>

</html>
