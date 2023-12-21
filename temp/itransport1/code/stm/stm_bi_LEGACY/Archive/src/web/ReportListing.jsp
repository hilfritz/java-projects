<%-- 
    Document   : ReportListing.jsp
    Modified on : Mar 9, 2012, 14:59:05 
    Author     : HLT
--%>

<%@page import="java.util.Collections,
                java.util.List, 
                java.util.Iterator,
				java.util.ArrayList,
				itransport.stm.dao.entity.StatFunc,
				itransport.stm.dao.vo.StatUserVO,
				itransport.stm.constants.basecode.FunctionTypeCode,
				itransport.stm.utils.SessionUtil,
				org.apache.commons.lang.StringUtils" %>

<%
   SessionUtil sessionUtil = SessionUtil.getInstance();
   sessionUtil.setHttpResponse(response);
   sessionUtil.setHttpRequest(request);
   if (!sessionUtil.checkValidSession())
	 return;
   
   
   String rptType = (request.getParameter("rptType") != null) ? request.getParameter("rptType") : "";
   String paramStr = "&rptType="+rptType;
%>

<html>
    
    <head>
        <title>Report Listing</title>
        <link rel="stylesheet" href="css/leftPane.css" type="text/css">
        <%@ include file="webaddress.jsp"%>
    </head>

        <script language="javascript">
            function listReport()
            {
                    location.href='<%=STATweb%>ReportListing.jsp?rptType='+form.reportType.value;
                    return true;
            }        
        </script>

    <body>
        
        <div id="interiorNavigation">
            <div id="jAccordion" align="left">  
            <%
                List reportList = sessionUtil.getFunctionType(FunctionTypeCode.REPORT.getKey());

                int i = 1;
                if (!sessionUtil.checkIsSpecialUser()) 
                {
                    if (reportList != null && reportList.size() > 0)
                    {

                        for (Iterator itr = reportList.iterator(); itr.hasNext(); )
                        {
                                StatFunc statFunc = (StatFunc) itr.next();

                            String funcPath = statFunc.getFuncPath();
                            boolean isParamNotExists = (StringUtils.countMatches(funcPath, "?") <=0) ? true : false;

                            if (isParamNotExists)
                            {
                                    paramStr =  "?" + paramStr;
                            }
                            else
                            {
                                    paramStr = "&" + paramStr;
                            }

                            if (statFunc.getFuncSubType() == null)
                                    continue;

                            if (!"Y".equalsIgnoreCase(statFunc.getIsMenuDisplayable()))
                            continue;

                            if (StringUtils.isEmpty(rptType) || rptType != null && !rptType.equalsIgnoreCase(statFunc.getFuncSubType().toString())) 
                                    continue; 
        %>
                <h5><%= statFunc.getFuncDetail() %></h5>	
                <div>
                    <ul>
                        <li><a href="<%=STATweb%><%= statFunc.getFuncPath() %>" target="mainPage"><%= statFunc.getFuncName() %></a></li>
                    </ul>
                </div>
            <% 
                        }
                    }
                } 
                else 
                {

            %>
                <h5><a href="#">ITSC - EMAS</a></h5>
                <div>
                    <ul>
                        <li><a href="<%=EMASReport%>DispatchEML1.jsp?Sel=1<%= paramStr %>" target="mainPage">Expressway ELS - Other Info</a></li>
                        <li><a href="<%=EMASReport%>DispatchEML1.jsp?Sel=2<%= paramStr %>" target="mainPage">Expressway Towing Services</a></li>
                        <li><a href="<%=EMASReport%>DispatchEML1.jsp?Sel=3<%= paramStr %>" target="mainPage">EMAS Operations Report</a></li>
                        <li><a href="<%=EMASReport%>DispatchEML1.jsp?Sel=4<%= paramStr %>" target="mainPage">Tunnel Operations Report</a></li>
                        <li><a href="<%=EMASReport%>DispatchEML1.jsp?Sel=5<%= paramStr %>" target="mainPage">Expressway Late Response Cases</a></li>
                        <li><a href="<%=EMASReport%>DispatchEML1.jsp?Sel=6<%= paramStr %>" target="mainPage">Summary of EMAS Report</a></li>
                        <li><a href="<%=EMASReport%>DispatchEML1.jsp?Sel=7<%= paramStr %>" target="mainPage">Expressway Status Change Log</a></li>
                        <li><a href="<%=EMASReport%>DispatchEML1.jsp?Sel=8<%= paramStr %>" target="mainPage">Overall Performance of Recovery Crew (Open Expressways)</a></li>
                        <li><a href="<%=EMASReport%>DispatchEML1.jsp?Sel=9<%= paramStr %>" target="mainPage">No of Breakdown Vehicles (Expressways and Tunnels)</a></li>
                        <li><a href="<%=EMASReport%>DispatchEML1.jsp?Sel=10<%= paramStr %>" target="mainPage">Accident along Expressways</a></li>
                        <li><a href="<%=EMASReport%>DispatchEML1.jsp?Sel=11<%= paramStr %>" target="mainPage">All Accident and Breakdown Details for Expressway</a></li>
                        <li><a href="<%=EMASReport%>DispatchEML1.jsp?Sel=12<%= paramStr %>" target="mainPage">Operator Command Log (Expressway and Tunnel)</a></li>
                        <li><a href="<%=EMASReport%>DispatchEML1.jsp?Sel=13<%= paramStr %>" target="mainPage">Technical Alarm Log & Reading Alarm Log</a></li>
                        <li><a href="<%=EMASReport%>DispatchEML1.jsp?Sel=14<%= paramStr %>" target="mainPage">Histories - ELS Log (Expressway and Tunnel)</a></li>
                        <li><a href="<%=EMASReport%>DispatchEML1.jsp?Sel=15<%= paramStr %>" target="mainPage">Tunnel Equipment Measures Curves – PMCS</a></li>
                        <li><a href="<%=EMASReport%>DispatchEML1.jsp?Sel=16<%= paramStr %>" target="mainPage">Expressway Traffic Measures Curves</a></li>
                        <li><a href="<%=EMASReport%>DispatchEML1.jsp?Sel=17<%= paramStr %>" target="mainPage">Expressway Traffic Alert Log</a></li>
                        <li><a href="<%=EMASReport%>DispatchTEL1.jsp?Sel=1<%= paramStr %>" target="mainPage">Expressway Network Performance Analysis</a></li>
                        <li><a href="<%=EMASReport%>DispatchTEL1.jsp?Sel=2<%= paramStr %>" target="mainPage">Arterial Road Network Performance Analysis</a></li>
                        <li><a href="<%=EMASReport%>DispatchEML1.jsp?Sel=18<%= paramStr %>" target="mainPage">Expressway Volume Calculation by Camera ID</a></li>
                        <li><a href="<%=EMASReport%>DispatchEML1.jsp?Sel=19<%= paramStr %>" target="mainPage">LTM Expressway Response Performance Report</a></li>
                        <li><a href="<%=EMASReport%>DispatchEML1.jsp?Sel=20<%= paramStr %>" target="mainPage">LTM Overall Expressway Performance Report</a></li>
                    </ul>
                </div>

                <h5><a href="#">ITSC - EMAS Arterial</a></h5>
                <div>
                    <ul>
                        <li><a href="<%=EAReport%>DispatchEAL1.jsp?Sel=1<%= paramStr %>" target="mainPage">ELS - Other Information</a></li>
                        <li><a href="<%=EAReport%>DispatchEAL1.jsp?Sel=2<%= paramStr %>" target="mainPage">Towing Services</a></li>
                        <li><a href="<%=EAReport%>DispatchEAL1.jsp?Sel=3<%= paramStr %>" target="mainPage">Operations Report</a></li>
                        <li><a href="<%=EAReport%>DispatchEAL1.jsp?Sel=4<%= paramStr %>" target="mainPage">Late Response Cases</a></li>
                        <li><a href="<%=EAReport%>DispatchEAL1.jsp?Sel=6<%= paramStr %>" target="mainPage">Overall Performance of Recovery Crew</a></li>
                        <li><a href="<%=EAReport%>DispatchEAL1.jsp?Sel=7<%= paramStr %>" target="mainPage">No of Breakdown Vehicles</a></li>
                        <li><a href="<%=EAReport%>DispatchEAL1.jsp?Sel=8<%= paramStr %>" target="mainPage">All Accident and Breakdown Details</a></li>
                        <li><a href="<%=EAReport%>DispatchEAL1.jsp?Sel=9<%= paramStr %>" target="mainPage">Operator Command Log </a></li>
                        <li><a href="<%=EAReport%>DispatchEAL1.jsp?Sel=10<%= paramStr %>" target="mainPage">Histories - ELS Log</a></li>
                        <li><a href="<%=EAReport%>DispatchEAL1.jsp?Sel=11<%= paramStr %>" target="mainPage">Traffic Measures Curves</a></li>
                        <li><a href="<%=EAReport%>DispatchEAL1.jsp?Sel=12<%= paramStr %>" target="mainPage">Volume Calculation by Camera ID</a></li>
                        <li><a href="<%=EAReport%>DispatchEAL1.jsp?Sel=13<%= paramStr %>" target="mainPage">LTM Response Performance Report</a></li>
                        <li><a href="<%=EAReport%>DispatchEAL1.jsp?Sel=14<%= paramStr %>" target="mainPage">LTM Overall Performance Report</a></li>
                        <li><a href="<%=EAReport%>DispatchEAL1.jsp?Sel=15<%= paramStr %>" target="mainPage">PGS Report</a></li>
                        
                        <!-- Removed as duplicate to Operator Command Log - Equipment
                            <li><a href="<%=STATweb%>DispatchEAL1.jsp?Sel=5<%= paramStr %>" target="mainPage">Status Change Log</a></li> 
                        --> 
                    </ul>
                </div>

                <h5><a href="#">ITSC-Glide</a></h5>
                <div>
                    <ul>
                        <li><a href="<%=STATweb%>DispatchGLL1.jsp?Sel=6<%= paramStr %>" target="mainPage">GLIDE Inventory</a></li>
                        <li><a href="<%=STATweb%>DispatchGLL1.jsp?Sel=7<%= paramStr %>" target="mainPage">Fault Detector</a></li>
                    </ul>
                </div>

                <h5><a href="#">i-Transport</a></h5>
                <div>
                    <ul>
                        <li><a href="<%=ITPTReport%>DispatchITP1.jsp?Sel=1<%= paramStr %>" target="mainPage">EMAS Raw Traffic Data Report</a></li>
                        <li><a href="<%=ITPTReport%>DispatchITP1.jsp?Sel=2<%= paramStr %>" target="mainPage">ERP Raw Traffic Data Report</a></li>
                        <li><a href="<%=ITPTReport%>DispatchITP1.jsp?Sel=3<%= paramStr %>" target="mainPage">GLIDE Raw Traffic Data Report</a></li>
                        <li><a href="<%=ITPTReport%>DispatchITP1.jsp?Sel=4<%= paramStr %>" target="mainPage">Traffic Scan Raw Traffic Data Report</a></li>
                        <li><a href="<%=ITPTReport%>DispatchITP1.jsp?Sel=5<%= paramStr %>" target="mainPage">EMAS Arterial Raw Traffic Data Report</a></li>
                        <li><a href="<%=ITPTReport%>DispatchITP1.jsp?Sel=6<%= paramStr %>" target="mainPage">KPE Raw Traffic Data Report</a></li>
                        <li><a href="<%=ITPTReport%>DispatchITP1.jsp?Sel=7<%= paramStr %>" target="mainPage">WVT Raw Traffic Data Report</a></li>
                        <li><a href="<%=ITPTReport%>DispatchITP1.jsp?Sel=8<%= paramStr %>" target="mainPage">CTE Raw Traffic Data Report</a></li>
                        <li><a href="<%=ITPTReport%>DispatchITP1.jsp?Sel=9<%= paramStr %>" target="mainPage">FCT Raw Traffic Data Report</a></li>
                    </ul>
                </div>

                <h5><a href="#">Transport Planning</a></h5>
                <div>
                    <ul>
                        <li><a href="<%=STATweb%>D00002tp/DispatchTPL1.jsp?Sel=2<%= paramStr %>" target="mainPage">Traffic Count Information – link (mid-block)</a></li>
                        <li><a href="<%=STATweb%>D00002tp/DispatchTPL1.jsp?Sel=4<%= paramStr %>" target="mainPage">Travel Time</a></li>
                        <li><a href="<%=STATweb%>D00002tp/DispatchTPL1.jsp?Sel=8<%= paramStr %>" target="mainPage">Junction Count Data</a></li>
                    </ul>
                </div>

                <h5><a href="#">Traffic Management</a></h5>
                <div>
                    <ul>
                        <li><a href="<%=TMReport%>DispatchTML1.jsp?Sel=4<%= paramStr %>" target="mainPage">Traffic Conditions in the Restricted Zone</a></li>
                        <li><a href="<%=TMReport%>DispatchTML1.jsp?Sel=5<%= paramStr %>" target="mainPage">Level Of Service (LOS) Of Major Expressways</a></li>
                        <li><a href="<%=TMReport%>DispatchTML1.jsp?Sel=9<%= paramStr %>" target="mainPage">Manual Count Survey</a></li>
                        <li><a href="<%=TMReport%>DispatchTML1.jsp?Sel=10<%= paramStr %>" target="mainPage">Automatic Traffic Data Collection</a></li>
                        <li><a href="<%=TMReport%>DispatchTML1.jsp?Sel=13<%= paramStr %>" target="mainPage">EMAS Arterial Speed Report</a></li>
                        <li><a href="<%=TMReport%>DispatchTML1.jsp?Sel=14<%= paramStr %>" target="mainPage">EMAS Arterial Vehicle Count Report</a></li>
                        <li><a href="<%=TMReport%>DispatchTML1.jsp?Sel=15<%= paramStr %>" target="mainPage">EMAS Arterial Occupancy Report</a></li>
                        <li><a href="<%=TMReport%>DispatchTML1.jsp?Sel=16<%= paramStr %>" target="mainPage">EMAS Arterial Headway Report </a></li>
                        <li><a href="<%=TMReport%>DispatchTML1.jsp?Sel=17<%= paramStr %>" target="mainPage">WVT Speed Report</a></li>
                        <li><a href="<%=TMReport%>DispatchTML1.jsp?Sel=18<%= paramStr %>" target="mainPage">WVT Vehicle Count Report</a></li>
                        <li><a href="<%=TMReport%>DispatchTML1.jsp?Sel=19<%= paramStr %>" target="mainPage">WVT Occupancy Report</a></li>
                        
                        <!-- Removed as this report are obsolete already.
                            <li><a href="<%=TMReport%>DispatchTML1.jsp?Sel=12<%= paramStr %>" target="mainPage">Network Information – Junction</a></li>
                            <li><a href="<%=TMReport%>DispatchTML1.jsp?Sel=20<%= paramStr %>" target="mainPage">WVT Headway Report</a></li>
                        -->
                        
                    </ul>
                </div>

                <h5><a href="#">Road Safety</a></h5>
                <div>
                    <ul>
                        <li><a href="<%=RoadSafetyReport%>DispatchRDSEU1.jsp?Sel=1<%= paramStr %>" target="mainPage">Expressway Counting Station Report</a></li>
                        <li><a href="<%=RoadSafetyReport%>DispatchRDSEU1.jsp?Sel=5<%= paramStr %>" target="mainPage">Arterial Road Counting Station Report</a></li>
                        <li><a href="<%=RoadSafetyReport%>DispatchRDSEU1.jsp?Sel=6<%= paramStr %>" target="mainPage">EMAS Arterial Counting Station Report</a></li>
                        <li><a href="<%=RoadSafetyReport%>DispatchRDSEU1.jsp?Sel=2<%= paramStr %>" target="mainPage">Road Detector Report</a></li>
                        <li><a href="<%=RoadSafetyReport%>DispatchRDSEU1.jsp?Sel=4<%= paramStr %>" target="mainPage">Accident Record on Expressway and Arterial Road</a></li>
                    </ul>
                </div>

                <h5><a href="#">Admin</a></h5>
                <div>
                    <ul>
                        <li><a href="<%=STATweb%>DispatchADM1.jsp?Sel=1<%= paramStr %>" target="mainPage">Inactive User Summary Report</a></li>
                        <li><a href="<%=STATweb%>DispatchADM1.jsp?Sel=2<%= paramStr %>" target="mainPage">Function Access Summary Report</a></li>
                        <li><a href="<%=STATweb%>DispatchADM1.jsp?Sel=3<%= paramStr %>" target="mainPage">Audit Trail Report</a></li>
                    </ul>
                </div>

            </div>

            <%
            } 
            %>

        </div>
            
    </body>
    
</html>
