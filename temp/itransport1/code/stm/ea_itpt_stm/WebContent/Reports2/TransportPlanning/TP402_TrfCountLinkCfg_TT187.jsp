<%-- 
    Document    : TP402_TrfCountLinkCfg.jsp
    Created     : Feb 8, 2012, 10:46:05 AM

    History     : 

    Date           User        Comments
    31.05.2012      HT         Modified 
--%>

<%@ include file="../../websession.jsp"%>

<html>

    <head>
        <meta http-equiv="Content-Language" content="en-us">
        <meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
        <meta name="GENERATOR" content="Microsoft FrontPage 4.0">
        <meta name="ProgId" content="FrontPage.Editor.Document">
        <link type="text/css" href="../../css/jspPages.css" rel="Stylesheet"/>
        <title>Planning - Traffic Count Information - Link</title>
    </head>

    <%@ include file="../../webspecifics2.jsp"%>
    
    <jsp:useBean id="MYdboBean" scope="page" class="itpt.stm.DboBean"></jsp:useBean>

    <body>
        
        <div align="center">

            <div align="center" style="width: 1024px;">

            <br><p><b><font color="#000000" size="3" face="Arial">TT187 PLANNING - Traffic Count Information - Link (mid-block)</font></b></p><br>
            
            <table>
                <tr>
                    <td align="left">
                    <ol>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Select either EMAS or ERP or TM Loop Detector Count or EMAS Arterial</li></font>   
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Select road name if available</li></font>            
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Click "Submit" button to populate the equipment list.</li></font>
                    </ol>
                    </td>
                </tr>
            </table><br>

            <form name="TrfCountLinkCfgFrm" method="POST" action="<%=TransportPlanningDir%>TP402_TrfCountLink_TT187.jsp<%= paramStr %>" target="_self">
                <table border="1" width="80%" style="border-style:1px ridge GRAY" cellspacing="0" cellpadding="0" height="30">
                    <tr>
                        <td width="100%" colspan="4" align="center" height="20" >
                            <font face="Bookman Old Style" color="#2e4057" size="2"><b>Select</b></font></td>
                    </tr>
                    <tr>
                        <td width="12%" height="60">
                            <font face="Bookman Old Style" color="#2e4057" size="2">
                            <b><input type="radio" value="EMAS" name="R1" checked>EMAS<br>&nbsp;&nbsp;&nbsp;
                        <select size="1" name="EwayName">
                            <%	
                                MYdboBean.setSQLQuery("SELECT DISTINCT EWAY_LAB, decode(EWAY_LAB,'TUN','CTE TUNNEL',EWAY_LAB) EWAYNAME FROM EWAY_CONFIG order by 2");	// prepare sql
                                try
                                {
                                    MYdboBean.makeConnection();			// connect
                                    if(MYdboBean.checkStatement())
                                    {						// create stmt
                                        if(MYdboBean.RunQuery())
                                        {					// exe. query, get rs
                                            while(MYdboBean.getNextRec())
                                            {									// while get net rec
                                                %>									
                                                    <option value="<%=MYdboBean.getStrColumn("EWAY_LAB")%>"> 
                                                        &nbsp <%=MYdboBean.getStrColumn("EWAYNAME")%>
                                                    </option>
                                                <%
                                            }
                                        }
                                    }
                                }
                                catch(Exception e)
                                {
                                    MYdboBean.takeDown();
                                    e.printStackTrace();
                                }
                                MYdboBean.takeDown();	
                            %>
                        </select></b></font> </td>
                        <td width="5%" height="60">
                            <font face="Bookman Old Style" color="#2e4057" size="2">
                            <b><input type="radio" value="ERP" name="R1">ERP</b></font><br>&nbsp;</td>
                        <td width="48%" height="60">
                            <font face="Bookman Old Style" color="#2e4057" size="2">
                            <b><input type="radio" value="JUNC" name="R1">TM Loop Detector Count</b></font><br>&nbsp;&nbsp;&nbsp;
                            <font size="2" color="#2e4057"><b> <select size="1" name="SITEID">
                                <%	
                                    try
                                    {
                                        MYdboBean.makeConnection();												
                                        MYdboBean.setSQLQuery("SELECT DISTINCT SITE_ID, LOCATION FROM TM_SURVEY_CLASS");	
                                        if(MYdboBean.checkStatement())
                                        {											
                                            if(MYdboBean.RunQuery())
                                            {											
                                                while(MYdboBean.getNextRec())
                                                {		
                                                %>									
                                                    <option value="<%=MYdboBean.getStrColumn("SITE_ID")%>|<%=MYdboBean.getStrColumn("LOCATION")%>">
                                                        <%=MYdboBean.getStrColumn("LOCATION")%> - <%=MYdboBean.getStrColumn("SITE_ID")%>
                                                    </option>
                                                <%
                                                }
                                            }
                                        }
                                    }
                                    catch(Exception e)
                                    {
                                        MYdboBean.takeDown();
                                        e.printStackTrace();
                                    }
                                    MYdboBean.takeDown();	
                                %>
                            </select></b></font>

                            </td>
                    <td width="20%" height="60">
                    <font face="Bookman Old Style" color="#2e4057" size="2">
                    <b><input type="radio" value="EA" name="R1" >EMAS Arterial<br>&nbsp;&nbsp;&nbsp;
                        <select size="1" name="EAName">
                            <%	
                                String str2="";
                                	 str2 = "select distinct case when instr(a.location_description,',') < 2 then a.location_description ";
                                	 str2 = str2 + "else substr(a.location_description,0,(instr(a.location_description,',')-1))||')' end as loc  ";
                                	 str2 = str2 + "from eac_equipment a, GIS_EA_FELS_ATTR b where a.eqpt_code = b.eqt_id ";
                                	 str2 = str2 + "and b.eqt_type = 'det' and a.location_description is not null order by 1";

                                MYdboBean.setSQLQuery(str2);	// prepare sql

                                try
                                {
                                        MYdboBean.makeConnection();			// connect
                                        if(MYdboBean.checkStatement())
                                        {						// create stmt
                                                if(MYdboBean.RunQuery())
                                                {					// exe. query, get rs
                                                        while(MYdboBean.getNextRec())
                                                        {									// while get net rec
                                                        %>									
                                                                <option><%=MYdboBean.getStrColumn("loc")%></option>
                                                        <%
                                                        }
                                                }
                                        }
                                }
                                catch(Exception e)
                                {
                                    MYdboBean.takeDown();
                                    e.printStackTrace();
                                }
                                MYdboBean.takeDown();	
                            %>
                        </select></b></font> </td>
                    </tr>

                </table>

                <p align="center">
                    <input type="submit" value="Submit" id="jButton" tabindex="3" name="B1" onClick="javascript: return selectAll(document.TrfCondOSIDFrm);">
                </p>

            </form>
            
            </div>       
                        
        </div>
            
    </body>

</html>

