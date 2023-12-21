<html>
    
    <head>
        <meta content="text/html; charset=ISO-8859-1" http-equiv="content-type">
        <title>Reports activation</title>
        <LINK REL="StyleSheet" HREF="css/stat.css" TYPE="text/css"/>
    </head>
    
    <%@ include file="webspecifics.jsp"%>
    
    <script language="javascript">
    /*
    * P - for period
    * M - for monthly
    * Y - for yearly
    */

    var ITSC_EMAS_ARR=new Array(
        Array('<%=STATweb%>StoredProcPeriod.jsp','SP_EMAS_ELS_OTHERINFO','Generate Expressway ELS - Other Information data','P'),
        Array('<%=STATweb%>StoredProcMonthly.jsp','STM_EMAS_OPR_RPT.SP_STM_EMAS_23','Generate EMAS Operations Report data','M'),
        Array('<%=STATweb%>StoredProcMonthly.jsp','STM_EMAS_TUN_OPR.SP_STM_EMAS_24','Generate Tunnel Operations Report data','M'),
        Array('<%=STATweb%>StoredProcMonthly.jsp','SP_EMAS_LATE_RESP','Generate Expressway Late Response Cases data','M'),
        Array('<%=STATweb%>StoredProcMonthly.jsp','STM_EMAS27.SP_STM_EMAS27','Summary of EMAS Report','M'),
        Array('<%=STATweb%>StoredProcPeriod.jsp','STM_EMAS27_WEEK.SP_STM_EMAS27_WEEK','Summary of EMAS Report Weekly','W'),
        Array('<%=STATweb%>StoredProcMonthly.jsp','STM_EMAS27.SP_STM_EMAS2731','Overall Performance of Recovery Crew (Open Expressways)','M'),
        Array('<%=STATweb%>StoredProcMonthly.jsp','STM_EMAS27.SP_STM_EMAS2734','Overall Performance of Recovery Crew (CTE Tunnel)','M'),
        Array('<%=STATweb%>StoredProcMonthly.jsp','STM_EMAS27.SP_STM_EMAS2722','No of Breakdown Vehicles','M'),
        Array('<%=STATweb%>StoredProcMonthly.jsp','STM_EMAS27.SP_STM_EMAS2721','Accident along Expressways','M'),
        Array('<%=STATweb%>StoredProcPeriod.jsp','SP_EMAS_ACC_BKDW_MONTHLY','All Accident and Breakdown Details for Expressway','P'),
        Array('<%=STATweb%>StoredProcPeriod.jsp','SP_EMAS_LTM_RESP','LTM Expressway Response Performance Report','P'),
        Array('<%=STATweb%>StoredProcPeriod.jsp','SP_EMAS_LTM_RESP','LTM Overall Expressway Performance Report','P')
    );

    var ITSC_EA_ARR=new Array(
        Array('<%=STATweb%>StoredProcPeriod.jsp','SP_EA_ELS_OTHER_INFO','EMAS Arterial ELS- OTHER INFORMATION','P'),
        Array('<%=STATweb%>StoredProcMonthly.jsp','EA_OPE.SP_EA_OPE','EMAS Arterial Operations Report','M'),
        Array('<%=STATweb%>StoredProcMonthly.jsp','SP_EA_LATE_RESP','EMAS Arterial Late Response Cases','M'),
        Array('<%=STATweb%>StoredProcMonthly.jsp','SP_EA_OVR_PER_RECO_CRW','EMAS Arterial Overall Performance of Recovery Crew','M'),
        Array('<%=STATweb%>StoredProcMonthly.jsp','SP_EA_NUM_BKDN_VEH','No of Breakdown Vehicles (EMAS Arterial) ','M'),
        Array('<%=STATweb%>StoredProcPeriod.jsp','SP_EA_ACC_BKDW_MONTHLY','All Accident and Breakdown Details for EMAS Arterial ','P'),
        Array('<%=STATweb%>StoredProcPeriod.jsp','SP_EA_LTM_RESP','LTM EMAS Arterial Response Performance Report','P'),
        Array('<%=STATweb%>StoredProcPeriod.jsp','SP_EA_LTM_RESP','LTM Overall EMAS Arterial Performance Report','P')
    );

    var ITSC_GLIDE_ARR=new Array(
    //path, storedproc name, description
    Array('<%=STATweb%>rpt_empty.jsp','SP_GLIDE36','GLIDE Inventory','C')
    //Array('','','Fault Detector','')
    );

    var ITSC_RAWDATA_ARR=new Array(
    //path, storedproc name, description
    Array('','','EMAS Raw data report',''),
    Array('','','TrafficScan Raw data report',''),
    Array('','','GLIDE Raw data report',''),
    Array('','','EMAS Arterial Raw data report',''),
    Array('','','KPE Raw data report',''),
    Array('','','CTE Raw data report',''),
    Array('','','ERP Raw data report',''),
    Array('','','GIS function for equipments','')
    );

    var ITSC_TRANSPORTPLANNING_ARR=new Array(
    //path, storedproc name, description
    Array('','','Traffic Count Information – link (mid-block)',''),
    Array('','','Travel Time',''),
    Array('','','Network Information – Junction',''),
    Array('','','Junction Count Data','')
    );

    var ITSC_TRAFFICMGMT_ARR=new Array(
    //path, storedproc name, description
    Array('','','Traffic Conditions in the Restricted Zone',''),
    Array('','','Level Of Service (LOS) Of Major Expressways',''),
    Array('','','Manual Count Survey',''),
    Array('','','Automatic Traffic Data Collection',''),
    Array('','','Network Information – Junction',''),
    Array('','','File uploading function','')
    );

    var ITSC_TRAFFICMGMT_EA_ARR=new Array(
    //path, storedproc name, description
    Array('','','EMAS Arterial Speed Reports',''),
    Array('','','EMAS Arterial Vehicle counts Reports',''),
    Array('','','EMAS Arterial Average Occupancy Reports',''),
    Array('','','EMAS Arterial Average Headway','')
    );

    var ITSC_ROADSAFETY_ARR=new Array(
    //path, storedproc name, description
    Array('','','Automatic Traffic Data Collection',''),
    Array('','','Expressway Counting Station Report',''),
    Array('','','Arterial Road Counting Station Report',''),
    Array('','','Road Detector Report','')
    );

    var ITSC_ROADSAFETY_EA_ARR=new Array(
    //path, storedproc name, description
    Array('','','EMAS Arterial Counting Station Report',''),
    Array('','','Accident Record on Expressway and Arterial road','')
    );
    </script>
    
    <body>
        
        <div align="center">

            <div align="center" style="width: 1024px;">

            <b><font color="#2e4057" size="3"><img border="0" src="images/view.JPG" width="68" height="98">ITSC Stored Procedures</font></b><br><br>
        
            <table summary="Reports" width="700" border="1" cellpadding="0" cellspacing="0" style="border-style:1px ridge #2e4057">
            <form action="#" class="cmxform">

                <thead>
                <tr>
                        <th colspan="3">ITSC-EMAS</th>
                </tr>
                </thead>
                <thead>
                    <tr>
                        <th scope="col" width="300">Report</th>
                        <th scope="col" width="400">Remarks</th>
                    </tr>
                </thead>
                <tbody>
                        <script language="javascript">
                            for (var i = 0; i < ITSC_EMAS_ARR.length; i++)
                            {
                                if (ITSC_EMAS_ARR[i] != null) 
                                {
                                    document.write("<tr>\n");
                                    document.write("<td align=left><a href='"+ITSC_EMAS_ARR[i][0]+"?type=EM_"+(i+1)+"_"+ITSC_EMAS_ARR[i][3]+"&title="+encodeURI(ITSC_EMAS_ARR[i][2])+"'>"+ITSC_EMAS_ARR[i][1]+"</a></td>\n");
                                    document.write("<td>"+ITSC_EMAS_ARR[i][2]+"</td>\n");
                                    document.write("</tr>\n");
                                }
                            }
                    </script>
                </tbody>

                <tbody>
                        <tr><th colspan="3"><br/></th></tr>
                    </tbody>

                    <thead>
                    <tr>
                            <th colspan="3">ITSC-EMAS Arterial</th>
                    </tr>
                </thead>
                <thead>
                    <tr>
                                    <th scope="col" >Report</th>
                        <th scope="col" >Remarks</th>
                    </tr>
                </thead>
                <tbody>
                        <script language="javascript">
                            for (var i = 0; i < ITSC_EA_ARR.length; i++)
                            {
                                if (ITSC_EA_ARR[i] != null) 
                                {
                                    document.write("<tr>\n");
                                    document.write("<td align=left><a href='"+ITSC_EA_ARR[i][0]+"?type=EA_"+(i+1)+"_"+ITSC_EA_ARR[i][3]+"&title="+encodeURI(ITSC_EA_ARR[i][2])+"'>"+ITSC_EA_ARR[i][1]+"</a></td>\n");
                                    document.write("<td>"+ITSC_EA_ARR[i][2]+"</td>\n");
                                    document.write("</tr>\n");
                                }
                            }
                    </script>
                </tbody>

                    <tbody>
                        <tr><th colspan="2" ><br/></th></tr>
                    </tbody>

                    <thead>
                    <tr>
                            <th colspan="3">GLIDE</th>
                    </tr>
                </thead>
                <thead>
                                    <th scope="col" >Report</th>
                        <th scope="col" >Remarks</th>
                    </tr>
                </thead>
                <tbody>
                        <script language="javascript">
                            for (var i = 0; i < ITSC_GLIDE_ARR.length; i++)
                            {
                                if (ITSC_GLIDE_ARR[i] != null) 
                                {
                                    document.write("<tr>\n");
                                    document.write("<td align=left><a href='"+ITSC_GLIDE_ARR[i][0]+"?type=GL_"+(i+1)+"_"+ITSC_GLIDE_ARR[i][3]+"&title="+encodeURI(ITSC_GLIDE_ARR[i][2])+"'>"+ITSC_GLIDE_ARR[i][1]+"</a></td>\n");
                                    document.write("<td>"+ITSC_GLIDE_ARR[i][2]+"</td>\n");
                                    document.write("</tr>\n");
                                }
                            }
                    </script>
                    </tbody>

                    <tbody>
                        <tr><th colspan="2" ><br/></th></tr>
                    </tbody>
                </form>
            </table>
        </div>
        </div>
    </body>
</html>