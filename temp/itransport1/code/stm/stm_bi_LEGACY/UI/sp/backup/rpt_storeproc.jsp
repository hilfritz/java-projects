<html>
<head>
<meta content="text/html; charset=ISO-8859-1" http-equiv="content-type">
<title>Reports activation</title>
<%@ include file="../webaddress.jsp"%>
<style type="text/css">
#ver-zebra
{
	font-family: "Lucida Sans Unicode", "Lucida Grande", Sans-Serif;
	font-size: 12px;
	margin: 45px;
	text-align: left;
	border-collapse: collapse;
}
#ver-zebra th
{
	font-size: 14px;
	font-weight: normal;
	padding: 12px 15px;
	border-right: 1px solid #fff;
	border-left: 1px solid #fff;
	color: #039;
}
#ver-zebra td
{
	padding: 8px 15px;
	border-right: 1px solid #fff;
	border-left: 1px solid #fff;
	border-top: 1px solid #fff;
	border-bottom: 1px solid #fff;
	color: #669;
}
.vzebra-title
{
	background: #eff2ff;
	text-align:center;
	font-weight:bolder;
}
.vzebra-sn
{
	background: #eff2ff;
	text-align:center;
}
.vzebra-odd
{
	background: #eff2ff;
}
.vzebra-even
{
	background: #e8edff;
}
.vzebra-white
{
	background: #ffffff;
}
#ver-zebra #vzebra-sn, #ver-zebra #vzebra-remarks, #ver-zebra #vzebra-link
{
	text-align:center;
	background: #d0dafd;
	border-bottom: 1px solid #c8d4fd;
}
</style>

<script language="javascript">
/*
 * P - for period
 * M - for monthly
 * Y - for yearly
 */

var ITSC_EMAS_ARR=new Array(
  Array('<%=STATweb%>sp/rpt_period.jsp','SP_EMAS_ELS_OTHERINFO','Generate Expressway ELS - Other Information data','P'),
  Array('<%=STATweb%>sp/rpt_monthly.jsp','STM_EMAS_OPR_RPT.SP_STM_EMAS_23','Generate EMAS Operations Report data','M'),
  Array('<%=STATweb%>sp/rpt_monthly.jsp','STM_EMAS_TUN_OPR.SP_STM_EMAS_24','Generate Tunnel Operations Report data','M'),
  Array('<%=STATweb%>sp/rpt_monthly.jsp','SP_EMAS_LATE_RESP','Generate Expressway Late Response Cases data','M'),
  Array('<%=STATweb%>sp/rpt_monthly.jsp','STM_EMAS27.SP_STM_EMAS27','Summary of EMAS Report','M'),
  Array('<%=STATweb%>sp/rpt_period.jsp','STM_EMAS27_WEEK.SP_STM_EMAS27_WEEK','Summary of EMAS Report Weekly','W'),
  Array('<%=STATweb%>sp/rpt_monthly.jsp','STM_EMAS27.SP_STM_EMAS2731','Overall Performance of Recovery Crew (Open Expressways)','M'),
  Array('<%=STATweb%>sp/rpt_monthly.jsp','STM_EMAS27.SP_STM_EMAS2734','Overall Performance of Recovery Crew (CTE Tunnel)','M'),
  Array('<%=STATweb%>sp/rpt_monthly.jsp','STM_EMAS27.SP_STM_EMAS2722','No of Breakdown Vehicles','M'),
  Array('<%=STATweb%>sp/rpt_monthly.jsp','STM_EMAS27.SP_STM_EMAS2721','Accident along Expressways','M'),
  Array('<%=STATweb%>sp/rpt_period.jsp','SP_EMAS_ACC_BKDW_MONTHLY','All Accident and Breakdown Details for Expressway','P'),
  Array('<%=STATweb%>sp/rpt_period.jsp','SP_STM_EMAS_LTM_RESP','LTM Expressway Response Performance Report','P'),
  Array('<%=STATweb%>sp/rpt_period.jsp','SP_STM_EMAS_LTM_RESP','LTM Overall Expressway Performance Report','P')
);

var ITSC_EA_ARR=new Array(
  Array('<%=STATweb%>sp/rpt_period.jsp','SP_EA_ELS_OTHER_INFO','EMAS Arterial ELS- OTHER INFORMATION','P'),
  Array('<%=STATweb%>sp/rpt_monthly.jsp','EA_OPE.SP_EA_OPE','EMAS Arterial Operations Report','M'),
  Array('<%=STATweb%>sp/rpt_monthly.jsp','SP_EA_LATE_RESP','EMAS Arterial Late Response Cases','M'),
  Array('<%=STATweb%>sp/rpt_monthly.jsp','SP_EA_OVR_PER_RECO_CRW','EMAS Arterial Overall Performance of Recovery Crew','M'),
  Array('<%=STATweb%>sp/rpt_monthly.jsp','SP_EA_NUM_BKDN_VEH','No of Breakdown Vehicles (EMAS Arterial) ','M'),
  Array('<%=STATweb%>sp/rpt_period.jsp','SP_EA_ACC_BKDW_MONTHLY','All Accident and Breakdown Details for EMAS Arterial ','P'),
  Array('<%=STATweb%>sp/rpt_period.jsp','SP_EA_LTM_RESP','LTM EMAS Arterial Response Performance Report','P'),
  Array('<%=STATweb%>sp/rpt_period.jsp','SP_EA_LTM_RESP','LTM Overall EMAS Arterial Performance Report','P')
);

var ITSC_GLIDE_ARR=new Array(
  //path, storedproc name, description
  Array('<%=STATweb%>sp/rpt_empty.jsp','SP_GLIDE36','GLIDE Inventory','C')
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
</head>

<body>
<h3 align="center">ITSC Report Reports</h3>
<center>
<table id="ver-zebra" summary="Reports">
<form action="#" class="cmxform">
    <colgroup>
    	<col class="vzebra-even" />
		<col class="vzebra-odd" />
    </colgroup>
	<thead>
    	<tr>
        	<th class="vzebra-title" colspan="3">ITSC-EMAS</th>
        </tr>
    </thead>
    <thead>
    	<tr>
			<th scope="col" id="vzebra-link">Report</th>
            <th scope="col" id="vzebra-remarks">Remarks</th>
        </tr>
    </thead>
    <tbody>
	    <script language="javascript">
		   for (var i = 0; i < ITSC_EMAS_ARR.length; i++)
	       {
              if (ITSC_EMAS_ARR[i] != null) 
			  {
				  document.write("<tr>\n");
				  document.write("<td><a href='"+ITSC_EMAS_ARR[i][0]+"?type=EM_"+(i+1)+"_"+ITSC_EMAS_ARR[i][3]+"&title="+encodeURI(ITSC_EMAS_ARR[i][2])+"'>"+ITSC_EMAS_ARR[i][1]+"</a></td>\n");
				  document.write("<td>"+ITSC_EMAS_ARR[i][2]+"</td>\n");
				  document.write("</tr>\n");
			  }
		   }
        </script>
    </tbody>

    <tbody>
	    <tr><th colspan="3" class="vzebra-white"><br/></th></tr>
	</tbody>

	<thead>
    	<tr>
        	<th class="vzebra-title" colspan="3">ITSC-EMAS Arterial</th>
        </tr>
    </thead>
    <thead>
    	<tr>
			<th scope="col" id="vzebra-link">Report</th>
            <th scope="col" id="vzebra-remarks">Remarks</th>
        </tr>
    </thead>
    <tbody>
	    <script language="javascript">
		   for (var i = 0; i < ITSC_EA_ARR.length; i++)
	       {
              if (ITSC_EA_ARR[i] != null) 
			  {
				  document.write("<tr>\n");
				  document.write("<td><a href='"+ITSC_EA_ARR[i][0]+"?type=EA_"+(i+1)+"_"+ITSC_EA_ARR[i][3]+"&title="+encodeURI(ITSC_EA_ARR[i][2])+"'>"+ITSC_EA_ARR[i][1]+"</a></td>\n");
				  document.write("<td>"+ITSC_EA_ARR[i][2]+"</td>\n");
				  document.write("</tr>\n");
			  }
		   }
        </script>
    </tbody>

	<tbody>
	    <tr><th colspan="2" class="vzebra-white"><br/></th></tr>
	</tbody>

	<thead>
    	<tr>
        	<th class="vzebra-title" colspan="3">GLIDE</th>
        </tr>
    </thead>
    <thead>
			<th scope="col" id="vzebra-link">Report</th>
            <th scope="col" id="vzebra-remarks">Remarks</th>
        </tr>
    </thead>
    <tbody>
	    <script language="javascript">
		   for (var i = 0; i < ITSC_GLIDE_ARR.length; i++)
	       {
              if (ITSC_GLIDE_ARR[i] != null) 
			  {
				  document.write("<tr>\n");
				  document.write("<td><a href='"+ITSC_GLIDE_ARR[i][0]+"?type=GL_"+(i+1)+"_"+ITSC_GLIDE_ARR[i][3]+"&title="+encodeURI(ITSC_GLIDE_ARR[i][2])+"'>"+ITSC_GLIDE_ARR[i][1]+"</a></td>\n");
				  document.write("<td>"+ITSC_GLIDE_ARR[i][2]+"</td>\n");
				  document.write("</tr>\n");
			  }
		   }
        </script>
	</tbody>

	<tbody>
	    <tr><th colspan="2" class="vzebra-white"><br/></th></tr>
	</tbody>

	<!--<thead>
    	<tr>
        	<th class="vzebra-title" colspan="3">Raw Data Reports</th>
        </tr>
    </thead>
    <thead>
    	<tr>
			<th scope="col" id="vzebra-link">Report</th>
            <th scope="col" id="vzebra-remarks">Remarks</th>
        </tr>
    </thead>
    <tbody>
	    <script language="javascript">
		   for (var i = 0; i < ITSC_RAWDATA_ARR.length; i++)
	       {
              if (ITSC_RAWDATA_ARR[i] != null) 
			  {
				  document.write("<tr>\n");
				  document.write("<td><a href='"+ITSC_RAWDATA_ARR[i][0]+"?type=RW_"+(i+1)+"_"+ITSC_RAWDATA_ARR[i][3]+"&title="+encodeURI(ITSC_RAWDATA_ARR[i][2])+"'>"+ITSC_RAWDATA_ARR[i][1]+"</a></td>\n");
				  document.write("<td>"+ITSC_RAWDATA_ARR[i][2]+"</td>\n");
				  document.write("</tr>\n");
			  }
		   }
        </script>
	</tbody>

	<tbody>
	    <tr><th colspan="2" class="vzebra-white"><br/></th></tr>
	</tbody>

	<thead>
    	<tr>
        	<th class="vzebra-title" colspan="3">Transport Planning</th>
        </tr>
    </thead>
    <thead>
    	<tr>
			<th scope="col" id="vzebra-link">Report</th>
            <th scope="col" id="vzebra-remarks">Remarks</th>
        </tr>
    </thead>
    <tbody>
	    <script language="javascript">
		   for (var i = 0; i < ITSC_TRANSPORTPLANNING_ARR.length; i++)
	       {
              if (ITSC_TRANSPORTPLANNING_ARR[i] != null) 
			  {
				  document.write("<tr>\n");
				  document.write("<td><a href='"+ITSC_TRANSPORTPLANNING_ARR[i][0]+"?type=TP_"+(i+1)+"_"+ITSC_TRANSPORTPLANNING_ARR[i][3]+"&title="+encodeURI(ITSC_TRANSPORTPLANNING_ARR[i][2])+"'>"+ITSC_TRANSPORTPLANNING_ARR[i][1]+"</a></td>\n");
				  document.write("<td>"+ITSC_TRANSPORTPLANNING_ARR[i][2]+"</td>\n");
				  document.write("</tr>\n");
			  }
		   }
        </script>
	</tbody>

	<tbody>
	    <tr><th colspan="2" class="vzebra-white"><br/></th></tr>
	</tbody>

	<thead>
    	<tr>
        	<th class="vzebra-title" colspan="3">Traffic Management</th>
        </tr>
    </thead>
    <thead>
    	<tr>
			<th scope="col" id="vzebra-link">Report</th>
            <th scope="col" id="vzebra-remarks">Remarks</th>
        </tr>
    </thead>
    <tbody>
	    <script language="javascript">
		   for (var i = 0; i < ITSC_TRAFFICMGMT_ARR.length; i++)
	       {
              if (ITSC_TRAFFICMGMT_ARR[i] != null) 
			  {
				  document.write("<tr>\n");
				  document.write("<td><a href='"+ITSC_TRAFFICMGMT_ARR[i][0]+"?type=TM_"+(i+1)+"_"+ITSC_TRAFFICMGMT_ARR[i][3]+"&title="+encodeURI(ITSC_TRAFFICMGMT_ARR[i][2])+"'>"+ITSC_TRAFFICMGMT_ARR[i][1]+"</a></td>\n");
				  document.write("<td>"+ITSC_TRAFFICMGMT_ARR[i][2]+"</td>\n");
				  document.write("</tr>\n");
			  }
		   }
        </script>
	</tbody>

    <tbody>
	    <tr><th colspan="2" class="vzebra-white"><br/></th></tr>
	</tbody>

	<thead>
    	<tr>
        	<th class="vzebra-title" colspan="3">Traffic Management EMAS Arterial</th>
        </tr>
    </thead>
    <thead>
    	<tr>
			<th scope="col" id="vzebra-link">Report</th>
            <th scope="col" id="vzebra-remarks">Remarks</th>
        </tr>
    </thead>
    <tbody>
	    <script language="javascript">
		   for (var i = 0; i < ITSC_TRAFFICMGMT_EA_ARR.length; i++)
	       {
              if (ITSC_TRAFFICMGMT_EA_ARR[i] != null) 
			  {
				  document.write("<tr>\n");
				  document.write("<td><a href='"+ITSC_TRAFFICMGMT_EA_ARR[i][0]+"?type=TEA_"+(i+1)+"_"+ITSC_TRAFFICMGMT_EA_ARR[i][3]+"&title="+encodeURI(ITSC_TRAFFICMGMT_EA_ARR[i][2])+"'>"+ITSC_TRAFFICMGMT_EA_ARR[i][1]+"</a></td>\n");
				  document.write("<td>"+ITSC_TRAFFICMGMT_EA_ARR[i][2]+"</td>\n");
				  document.write("</tr>\n");
			  }
		   }
        </script>
	</tbody>

    <tbody>
	    <tr><th colspan="2" class="vzebra-white"><br/></th></tr>
	</tbody>

	<thead>
    	<tr>
        	<th class="vzebra-title" colspan="3">Road Safety</th>
        </tr>
    </thead>
    <thead>
    	<tr>
			<th scope="col" id="vzebra-link">Report</th>
            <th scope="col" id="vzebra-remarks">Remarks</th>
        </tr>
    </thead>
    <tbody>
	    <script language="javascript">
		   for (var i = 0; i < ITSC_ROADSAFETY_ARR.length; i++)
	       {
              if (ITSC_ROADSAFETY_ARR[i] != null) 
			  {
				  document.write("<tr>\n");
				  document.write("<td><a href='"+ITSC_ROADSAFETY_ARR[i][0]+"?type=RS_"+(i+1)+"_"+ITSC_ROADSAFETY_ARR[i][3]+"&title="+encodeURI(ITSC_ROADSAFETY_ARR[i][2])+"'>"+ITSC_ROADSAFETY_ARR[i][1]+"</a></td>\n");
				  document.write("<td>"+ITSC_ROADSAFETY_ARR[i][2]+"</td>\n");
				  document.write("</tr>\n");
			  }
		   }
        </script>
	</tbody>

	<tbody>
	    <tr><th colspan="2" class="vzebra-white"><br/></th></tr>
	</tbody>

	<thead>
    	<tr>
        	<th class="vzebra-title" colspan="3">Road Safety EMAS Arterial</th>
        </tr>
    </thead>
    <thead>
    	<tr>
			<th scope="col" id="vzebra-link">Report</th>
            <th scope="col" id="vzebra-remarks">Remarks</th>
        </tr>
    </thead>
    <tbody>
	    <script language="javascript">
		   for (var i = 0; i < ITSC_ROADSAFETY_EA_ARR.length; i++)
	       {
              if (ITSC_ROADSAFETY_EA_ARR[i] != null) 
			  {
				  document.write("<tr>\n");
				  document.write("<td><a href='"+ITSC_ROADSAFETY_EA_ARR[i][0]+"?type=REA_"+(i+1)+"_"+ITSC_ROADSAFETY_EA_ARR[i][3]+"&title="+encodeURI(ITSC_ROADSAFETY_EA_ARR[i][2])+"'>"+ITSC_ROADSAFETY_EA_ARR[i][1]+"</a></td>\n");
				  document.write("<td>"+ITSC_ROADSAFETY_EA_ARR[i][2]+"</td>\n");
				  document.write("</tr>\n");
			  }
		   }
        </script>
	</tbody>-->
</table>
</center>

</body>
</html>