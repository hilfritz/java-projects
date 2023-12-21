<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01//EN" "http://www.w3.org/TR/html4/strict.dtd">
<html><head>
<meta content="text/html; charset=ISO-8859-1" http-equiv="content-type">
<title>Reports activation</title>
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
var ITSC_EMAS_ARR=new Array(
  //path, storedproc name, description
  Array('<%= request.getContextPath() %>/sp/expressway_els_others_infodata_req.jsp','DBO.SP_EMAS21','Generate Expressway ELS- Other Information data'),
  //Array('/','DBO.SP_EMAS22','Generate Expressway Towing Services data'),
  Array('<%= request.getContextPath() %>/sp/generate_emas_operations_report.jsp','EMAS23.SP_EMAS23','Generate EMAS Operations Report data'),
  Array('<%= request.getContextPath() %>/sp/generate_tunnel_operations_report_data.jsp','EMAS24.SP_EMAS24','Generate Tunnel Operations Report data'),
  Array('<%= request.getContextPath() %>/sp/expressway_late_response_cases_data.jsp','DBO.SP_EMAS25','Generate Expressway Late Response Cases data'),
  //Array('<%= request.getContextPath() %>/sp/late_response_cases_for_cte_tunnel_data.jsp','DBO.SP_EMAS26','Generate Late Response Cases For CTE Tunnel data'),
  Array('<%= request.getContextPath() %>/sp/summary_of_emas_report.jsp','EMAS27.SP_EMAS27','Summary of EMAS Report'),
  Array('<%= request.getContextPath() %>/sp/summary_of_emas_report_weekly.jsp','EMAS27.SP_EMAS27','Summary of EMAS Report Weekly'),
  Array('<%= request.getContextPath() %>/sp/expressway_status_change_log.jsp','DBO.SP_EMAS29','Expressway Status Change Log'),
  Array('<%= request.getContextPath() %>/sp/overall_performance_of_recovery_crew(oe).jsp','EMAS27.SP_EMAS2731','Overall Performance of Recovery Crew (Open Expressways)'),
  Array('<%= request.getContextPath() %>/sp/overall_performance_of_recovery_crew(cte).jsp','EMAS27.SP_EMAS2734','Overall Performance of Recovery Crew (CTE Tunnel)'),
  Array('<%= request.getContextPath() %>/sp/no_of_breakdown_vehicles(exp_tunnel).jsp','EMAS27.SP_EMAS2722','No of Breakdown Vehicles'),
  Array('<%= request.getContextPath() %>/sp/accident_along_expressways.jsp','EMAS27.SP_EMAS2721','Accident along Expressways'),
  Array('<%= request.getContextPath() %>/sp/all_accident_and_breakdown_details_for_eway.jsp','SP_EMAS_ACC_BKDW_MONTHLY','All Accident and Breakdown Details for Expressway'),
  Array('<%= request.getContextPath() %>/sp/','','Operator Command Log'),
  Array('<%= request.getContextPath() %>/sp/','','Technical Alarm Log & Reading Alarm Log'),
  Array('<%= request.getContextPath() %>/sp/','','Histories - ELS Log (Expressway and Tunnel)'),
  Array('<%= request.getContextPath() %>/sp/','','Tunnel Equipment Measures Curves – PMCS'),
  Array('<%= request.getContextPath() %>/sp/','','Expressway Traffic Measures Curves'),
  Array('<%= request.getContextPath() %>/sp/','','Expressway Traffic Alert Log'),
  Array('<%= request.getContextPath() %>/sp/','','Expressway Network Performance Analysis'),
//  Array('','','Arterial Road Network Performance Analysis'),
//  Array('','','Expressway Volume Calculation by Camera ID'),
  Array('<%= request.getContextPath() %>/sp/ltm_expressway_resp_performance_report.jsp','DBO.SP_EMAS_LTM_RESP','LTM Expressway Response Performance Report'),
  Array('<%= request.getContextPath() %>/sp/','','LTM Overall Expressway Performance Report')
);

var ITSC_EA_ARR=new Array(
  //path, storedproc name, description
  Array('','','EMAS Arterial ELS- OTHER INFORMATION'),
  Array('','','EMAS Arterial Towing Services '),
  Array('','','EMAS Arterial Operations Report'),
  Array('','','EMAS Arterial Late Response Cases'),
  Array('','','EMAS Arterial Status Change Log '),
  Array('','','EMAS Arterial Overall Performance of Recovery Crew'),
  Array('','','No of Breakdown Vehicles (EMAS Arterial) '),
  Array('','','All Accident and Breakdown Details for EMAS Arterial '),
  Array('','','EMAS Arterial Operator Command Log'),
  Array('','','EMAS Arterial Histories - ELS Log '),
  Array('','','EMAS Arterial Traffic Measures Curves'),
  Array('','','EMAS Arterial Volume Calculation by Camera ID'),
  Array('','','LTM EMAS Arterial Response Performance Report'),
  Array('','','LTM Overall EMAS Arterial Performance Report'),
  Array('','','PGS Report')
);

var ITSC_GLIDE_ARR=new Array(
  //path, storedproc name, description
  Array('','','GLIDE Inventory'),
  Array('','','Fault Detector')
);

var ITSC_RAWDATA_ARR=new Array(
  //path, storedproc name, description
  Array('','','EMAS Raw data report'),
  Array('','','TrafficScan Raw data report'),
  Array('','','GLIDE Raw data report'),
  Array('','','EMAS Arterial Raw data report'),
  Array('','','KPE Raw data report'),
  Array('','','CTE Raw data report'),
  Array('','','ERP Raw data report'),
  Array('','','GIS function for equipments')
);

var ITSC_TRANSPORTPLANNING_ARR=new Array(
  //path, storedproc name, description
  Array('','','Traffic Count Information – link (mid-block)'),
  Array('','','Travel Time'),
  Array('','','Network Information – Junction'),
  Array('','','Junction Count Data')
);

var ITSC_TRAFFICMGMT_ARR=new Array(
  //path, storedproc name, description
  Array('','','Traffic Conditions in the Restricted Zone'),
  Array('','','Level Of Service (LOS) Of Major Expressways'),
  Array('','','Manual Count Survey'),
  Array('','','Automatic Traffic Data Collection'),
  Array('','','Network Information – Junction'),
  Array('','','File uploading function')
);

var ITSC_TRAFFICMGMT_EA_ARR=new Array(
  //path, storedproc name, description
  Array('','','EMAS Arterial Speed Reports'),
  Array('','','EMAS Arterial Vehicle counts Reports'),
  Array('','','EMAS Arterial Average Occupancy Reports'),
  Array('','','EMAS Arterial Average Headway')
);

var ITSC_ROADSAFETY_ARR=new Array(
  //path, storedproc name, description
  Array('','','Automatic Traffic Data Collection'),
  Array('','','Expressway Counting Station Report'),
  Array('','','Arterial Road Counting Station Report'),
  Array('','','Road Detector Report')
);

var ITSC_ROADSAFETY_EA_ARR=new Array(
  //path, storedproc name, description
  Array('','','EMAS Arterial Counting Station Report'),
  Array('','','Accident Record on Expressway and Arterial road')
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
				  document.write("<td><a href='"+ITSC_EMAS_ARR[i][0]+"?type=EM_"+(i+1)+"'>"+ITSC_EMAS_ARR[i][1]+"</a></td>\n");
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
				  document.write("<td><a href='"+ITSC_EA_ARR[i][0]+"?type=EA_"+(i+1)+"'>"+ITSC_EA_ARR[i][1]+"</a></td>\n");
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
				  document.write("<td><a href='"+ITSC_GLIDE_ARR[i][0]+"'>"+ITSC_GLIDE_ARR[i][1]+"</a></td>\n");
				  document.write("<td>"+ITSC_GLIDE_ARR[i][2]+"</td>\n");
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
				  document.write("<td><a href='ITSC_RAWDATA_ARR[i][0]'>"+ITSC_RAWDATA_ARR[i][1]+"</a></td>\n");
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
				  document.write("<td><a href='"+ITSC_TRANSPORTPLANNING_ARR[i][0]+"'>"+ITSC_TRANSPORTPLANNING_ARR[i][1]+"</a></td>\n");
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
				  document.write("<td><a href='"+ITSC_TRAFFICMGMT_ARR[i][0]+"'>"+ITSC_TRAFFICMGMT_ARR[i][1]+"</a></td>\n");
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
				  document.write("<td><a href='"+ITSC_TRAFFICMGMT_EA_ARR[i][0]+"'>"+ITSC_TRAFFICMGMT_EA_ARR[i][1]+"</a></td>\n");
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
				  document.write("<td><a href='"+ITSC_ROADSAFETY_ARR[i][0]+"'>"+ITSC_ROADSAFETY_ARR[i][1]+"</a></td>\n");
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
				  document.write("<td><a href='"+ITSC_ROADSAFETY_EA_ARR[i][0]+"'>"+ITSC_ROADSAFETY_EA_ARR[i][1]+"</a></td>\n");
				  document.write("<td>"+ITSC_ROADSAFETY_EA_ARR[i][2]+"</td>\n");
				  document.write("</tr>\n");
			  }
		   }
        </script>
	</tbody>
</table>
</center>

</body>
</html>