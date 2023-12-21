<%@ page language="java" import="java.sql.*, com.jspsmart.upload.*, java.io.File,java.applet.*,jxl.*, itpt.stm.*"%>
<jsp:useBean id="mySmartUpload" scope="page" class="com.jspsmart.upload.SmartUpload"></jsp:useBean>
<jsp:useBean id="extGlide" scope="page" class="itpt.stm.ExtGlide"></jsp:useBean>
<jsp:useBean id="MYdboBean" scope="page" class="itpt.stm.DboBean"></jsp:useBean>
<jsp:useBean id="PromptUser" scope="page" class="itpt.stm.UserConfirmation"></jsp:useBean>

<html>

<script language="javascript">
function popMsg(msg){
	alert(msg);
	//top.document.location="Template.html";
}
</script>
<%@ include file="webspecifics.jsp"%>
<body BGCOLOR="#CCCCFF">

<H1>Glide : File Uploading</H1>
<HR>

<%
	int wrongFileFlag=0;
	String deptId = (String) session.getAttribute("deptId"); 
	String accLevel = (String) session.getAttribute("accLevel"); 
	if(deptId == null){
		response.sendRedirect("CheckNull.jsp");
	}
	else if(!deptId.equals("GLIDE")&&(!deptId.equals("ITSC"))&&(!deptId.equals("STAT"))){
		response.sendRedirect("NotAuthorise.html");
	}
	else if(Integer.parseInt(accLevel) > 2){	
	%>
		<script>popMsg('You are not authorised to perform this operation!!')</script>			
	<%
		
		//<meta http-equiv="refresh" content="1; target='_top' url=TMLogOn.html">
	}
	else{

	int i, j;
	int count=0;     
	int tempint=0;
	int rtnTotalRows=0;
	
	String rtnfilename=null;
	String rtnfield=null;
	String rtnfullpath=null;
	String[][] rtnrow;

	int errTypeFlag=0;
	int filesize=0;
	String OKstatus = request.getParameter("OKstatus");
	String strRepDate =request.getParameter("RepDate"); 
	String strFilename=request.getParameter("Filename");
	String sql="";
	
	if(OKstatus.equals("OK")){
		
		if(extGlide.extract_file(strFilename) == 0){	// *************************************

			rtnfullpath = extGlide.getfullpath();
			rtnfilename = extGlide.getfile_name();
			rtnfield = extGlide.getfield();	
			rtnTotalRows = extGlide.getTotal_Rows();
		
			rtnrow = new String[rtnTotalRows][];
			for(i=0; i<rtnTotalRows; i++){
				rtnrow[i] = new String[16];
			}
			for(i=0; i<rtnTotalRows; i++){
				for(j=0; j<16; j++){
					rtnrow[i][j] = "0";
				}
			}

			rtnrow = extGlide.getrow();		// get row data from excel file
	
			for(i=1; i<rtnTotalRows; i++){
				sql = "insert into dbo.glide_daily_faults (DAY_OF_WEEK, REP_DATE, RC_NO, FAULT_TYPE, RPT_BY";
				if(rtnrow[i][3] != "")	sql = sql.concat(", BOX_NO");
				if(rtnrow[i][5] != "")	sql = sql.concat(", TIME_RPT_CONTRS");
				if(rtnrow[i][6] != "")	sql = sql.concat(", LINE_FAULT");
				if(rtnrow[i][7] != "")	sql = sql.concat(", OTHERS");
				if(rtnrow[i][8] != "")	sql = sql.concat(", LINE_NO");
				if(rtnrow[i][9] != "")	sql = sql.concat(", TIME_RPT_TELECOM");
				if(rtnrow[i][10] != "")	sql = sql.concat(", TIME_RPT_OTHERS");
				if(rtnrow[i][12] != "")	sql = sql.concat(", TIME_CLEARED");
				if(rtnrow[i][13] != "")	sql = sql.concat(", TIME_SHUTDOWN");
				if(rtnrow[i][14] != "")	sql = sql.concat(", TIME_BOOTUP");
				if(rtnrow[i][15] != "")	sql = sql.concat(", REMARKS");
				sql = sql.concat(") Values('");

				sql = sql.concat(rtnrow[i][0]);			// DAY_OF_WEEK
				sql = sql.concat("', to_date('");			
				sql = sql.concat(rtnrow[i][1]);			// REP_DATE
				sql = sql.concat("','DD/MM/YY'), '");
				sql	= sql.concat(rtnrow[i][2]);			// RC_NO
				sql = sql.concat("', '");
				sql = sql.concat(rtnrow[i][4]);			// FAULT_TYPE
				sql = sql.concat("', '");
				sql = sql.concat(rtnrow[i][11]);		// RPT_BY
				sql = sql.concat("'");
			
				if(rtnrow[i][3] != ""){
					sql = sql.concat(" ,");
					sql = sql.concat(rtnrow[i][3]);		// BOX_NO
				}
				if(rtnrow[i][5] != ""){
					//sql = sql.concat(", to_date('");
					sql = sql.concat(", '");
					sql = sql.concat(rtnrow[i][5]);		// TIME_RPT_CONTRS
					sql	= sql.concat("'");
					//sql = sql.concat("','hh24:mi')");
				}
				if(rtnrow[i][6] != ""){
					sql = sql.concat(", '");
					sql = sql.concat(rtnrow[i][6]);		// LINE_FAULT
					sql = sql.concat("'");
				}
				if(rtnrow[i][7] != ""){
					sql = sql.concat(", '");
					sql = sql.concat(rtnrow[i][7]);		// OTHERS
					sql = sql.concat("'");
				}
				if(rtnrow[i][8] != ""){
					sql = sql.concat(", ");
					sql = sql.concat(rtnrow[i][8]);		// LINE_NO
				}
				if(rtnrow[i][9] != ""){
					sql = sql.concat(", to_date('");
					sql = sql.concat(rtnrow[i][9]);		// TIME_RPT_TELECOM
					sql = sql.concat("','MM/DD/YY hh24:mi')");	// follow excel date field format
				}
				if(rtnrow[i][10] != ""){
					sql = sql.concat(", to_date('");
					sql = sql.concat(rtnrow[i][10]);	// TIME_RPT_OTHERS
					sql = sql.concat("','MM/DD/YY hh24:mi')");
				}
				if(rtnrow[i][12] != ""){
					sql = sql.concat(", to_date('");
					sql = sql.concat(rtnrow[i][12]);	// TIME_CLEARED
					sql = sql.concat("','MM/DD/YY hh24:mi')");
				}
				if(rtnrow[i][13] != ""){
					sql = sql.concat(", to_date('");
					sql = sql.concat(rtnrow[i][13]);	// TIME_SHUTDOWN
					sql = sql.concat("','MM/DD/YY hh24:mi')");
				}
				if(rtnrow[i][14] != ""){
					sql = sql.concat(", to_date('");
					sql = sql.concat(rtnrow[i][14]);	// TIME_BOOTUP
					sql = sql.concat("','MM/DD/YY hh24:mi')");
				}
				if(rtnrow[i][15] != ""){
					sql = sql.concat(", '");
					sql = sql.concat(rtnrow[i][15]);	// REMARKS
					sql = sql.concat("'");
				}
				sql = sql.concat(")");
				try{
					MYdboBean.makeConnection();
					MYdboBean.setSQLQuery(sql);	
					if(MYdboBean.checkStatement()){											
						//MYdboBean.RunQuery();
						MYdboBean.RunUpdate();
					
					}

				}catch(Exception e){
					MYdboBean.takeDown();
					%>
						<script>popMsg('Access database error!!')</script>
					<%
				}
				MYdboBean.takeDown();
			}// for(i=1; i<rtnTotalRows; i++){

		}// if(extGlide.extract_file(strFilename) == 0){	// *************************************
		else wrongFileFlag = 1;
	}// if(OKstatus.equals("OK")){

	if((errTypeFlag == 0)&&(wrongFileFlag == 0)){
%>
	<br><font color="#2e4057" size="5" face="Arial">Uploading and Data Processing Completed!!</font></br>

<%	}
	if(wrongFileFlag == 1){
%>
	<br><font color="#FF0000" size="5" face="Arial">Wrong File Type!! No data stored into database !!</font></br>

<%
	}
	}
%>

</body>
</html>
