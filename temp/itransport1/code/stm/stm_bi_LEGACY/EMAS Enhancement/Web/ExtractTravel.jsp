<html>

<%@ include file="webspecifics.jsp"%>

<script language="javascript">
function popAlert(AlertMsg){
	alert(AlertMsg);
	top.document.location="<%=STATweb%>Template.html";
}

function popMsg(msg){
	alert(msg);
	document.location="<%=STATweb%>uploadtm.jsp";
}

</script>

<%@ page language="java" import="java.io.*, java.sql.*,itpt.stm.*" %>

<jsp:useBean id="MYdboBean" scope="page" class="itpt.stm.DboBean"></jsp:useBean>
<body BGCOLOR="#CCCCFF">

<H1>Traffic Management : Travel Time File Uploaded</H1>
<HR>

<%
	String deptId = (String) session.getAttribute("deptId"); 
	String accLevel = (String) session.getAttribute("accLevel"); 
	if(deptId == null){
		response.sendRedirect(STATweb + "CheckNull.jsp");
	}
	else if(!deptId.equals("TM")&&(!deptId.equals("STAT"))){
		response.sendRedirect(STATweb + "NotAuthorise.html");
	}
	else if(Integer.parseInt(accLevel) > 2){	
	%>
		<script>popAlert('You are not authorised to perform this operation!!')</script>			
	<%
		
	}
	else{

	int i, j=0, m;
	int found=0;
	int markstart=0;
	int markend=0;
	int lineNo=0;
	int clslen=0;
	int serialNo=0;
	String compare1="";
	String compare2="";
	String temp="";
	String temp1="";
	String sql="";
	String ver="0";
	String uploaddate="";
	String findend="";
	String[] clsdata;
	int iemptyver=0;
	clsdata = new String[20];
	int foundend=0;
	int wrongFileFlag=0;

	String DataFile = request.getParameter("DataFile");
	String RouteFile = request.getParameter("RouteFile");
	String strSurveyDate = request.getParameter("SurveyDate");
	String OKstatus = request.getParameter("OKstatus");

	out.println("Data File: " + DataFile + "<br>");
	out.println("Route File: " + RouteFile + "<br>");
	out.println("date: " + strSurveyDate + "<br>");

	java.util.Calendar currcal = java.util.Calendar.getInstance();
	int currDay = currcal.get(currcal.DAY_OF_MONTH);
	int currMon = currcal.get(currcal.MONTH);
	int currYer = currcal.get(currcal.YEAR);
	//int dayofweek = currcal.get(currcal.DAY_OF_WEEK);
	currMon = currMon + 1;

	String tempday="";
	String tempmon="";

	if(currMon < 10)	tempmon="0";
	tempmon = tempmon.concat("" + currMon);

	if(currDay < 10)	tempday="0";
	tempday = tempday.concat("" + currDay);

	out.println("currday: " + currDay);
	out.println("--- tempday: " + tempday);
	out.println("--- tempmon: " + tempmon + "<br>");


	uploaddate = tempday;
	uploaddate = uploaddate.concat("/");
	uploaddate = uploaddate.concat("" + tempmon);
	uploaddate = uploaddate.concat("/");
	uploaddate = uploaddate.concat("" + currYer);

	out.println("uploaddate: " + uploaddate + "<br>");

	if(!OKstatus.equals("Cancel")){
	if(DataFile.length() > 3){
	// ****************************** extract travel time data file ****************************** //
	try {
		temp1 = ServerUpTravelLocalDir;
		temp1 = temp1.concat(DataFile);

		try{
			MYdboBean.makeConnection();				
			PreparedStatement ps1=null;
			PreparedStatement ps2=null;
			PreparedStatement ps3=null;
			ResultSet rs = null;
		

		BufferedReader br = new BufferedReader(new FileReader(temp1));
		String input = br.readLine();
		lineNo = 0;
		while ((input != null)&&(foundend == 0)){
			clslen = input.length();
			j=0; 
						
			for(i=0; i<clslen; i++){		
				if(input.charAt(i) == ',')	found = 0;
				else{
					if(found == 0) markstart = i;
					while((found==0)&&(i < clslen)){
						if(i < clslen){
							if(input.charAt(i) != ',') i++;
							else{
								markend = i;
								found=1;
							}
						}
					}
					found = 0;
					markend = i;
					clsdata[j] = input.substring(markstart, markend);
					j++;
				}
			}
			if(j != 14)	wrongFileFlag = 1;		// check file format *************************
			/*for(i=0; i<14; i++){
				if(i == 0){
					out.println("route: " + clsdata[0] + "  distance: " + clsdata[1] + "--");
				}
				else if(i > 1){
					out.println(clsdata[i] + ",");
				}
			}
			out.println("<br>");*/

			if(wrongFileFlag == 0){
			for(i=2; i<11; i=i+4){
				compare1 = clsdata[i];
				if(Integer.parseInt(clsdata[i+1]) < 10){
					compare1 = compare1.concat("0");
					compare1 = compare1.concat(clsdata[i+1]);
				}
				else
					compare1 = compare1.concat(clsdata[i+1]);
	
				compare2 = clsdata[i+2];
				if(Integer.parseInt(clsdata[i+3]) < 10){
					compare2 = compare2.concat("0");
					compare2 = compare2.concat(clsdata[i+3]);
				}
				else
					compare2 = compare2.concat(clsdata[i+3]);

				if(Integer.parseInt(compare1) > Integer.parseInt(compare2)){
					temp = clsdata[i];
					temp1= clsdata[i+1];
					clsdata[i] = clsdata[i+2];
					clsdata[i+1] = clsdata[i+3];
					clsdata[i+2] = temp;
					clsdata[i+3] = temp1;

					//out.println("*****************************<br>");
					//out.println("route: " + clsdata[0] + "-s: " + clsdata[i] + clsdata[i+1] + "** b: " + clsdata[i+2] + clsdata[i+3] + "<br>");
				}
			}// for

			sql = "insert into dbo.TM_TRAVEL_TIME (SURVEY_DATE, UPLOAD_DATE, ROUTE_NO, DISTANCE, MIN1, SEC1, MIN2, SEC2, MIN3, SEC3, MIN4, SEC4, MIN5, SEC5, MIN6, SEC6) Values(to_date('";
			sql = sql.concat(strSurveyDate);
			sql = sql.concat("','DD/MM/YYYY'),to_date('");
			sql = sql.concat(uploaddate);
			sql = sql.concat("','DD/MM/YYYY'),'");
			
									
			//out.println("sql : " + sql + "<br><br>");			

			for(i=0; i<14; i++){
				if(i==0){
					sql = sql.concat(clsdata[0]);
					sql = sql.concat("',");
				}
				else{
					sql = sql.concat(clsdata[i]);
					if(i == 13)		sql = sql.concat(")");
					else			sql = sql.concat(",");
				}
			}
			//out.println("sql : " + sql + "<br><br>");					
			try{
				MYdboBean.setSQLQuery(sql);	
				if(MYdboBean.checkStatement()){											
					// MYdboBean.RunQuery();
					MYdboBean.RunUpdate();
				}
				MYdboBean.cleanup();
			}catch(Exception e){
				MYdboBean.takeDown();
			%>
				<script>popMsg('Access database error!!')</script>
			<%	
			}
			
			input = br.readLine();
			if(input == null)	foundend = 1;
			lineNo++;
			//foundend=1;
			}
			else{
				foundend = 1;
			}	
		}
		br.close();
		}catch(Exception e){
			MYdboBean.takeDown();
			%>
			<script>popMsg('Access database error!!')</script>
			<%	
		}	
		MYdboBean.takeDown();
		
		
	// ****************************** extract travel time data file ****************************** //
		if(wrongFileFlag == 0){
	%>
		<br><font color="#2e4057" size="5" face="Arial">Uploading completed. Travel Time data stored into DataBase!!!</font></br>
	<%
		}
		else{
	%>
		<br><font color="#2e4057" size="5" face="Arial">Wrong File Type!! No data stored into database !!     --- <%=j%></font></br>
	<%

		}
	} catch (Exception e) { 
		out.println(e.toString());
		out.println("Inside datafile" + "<br>");
	}	
	}// if(DataFile.length() > 3){
	}else{
		response.sendRedirect(STATweb + "uploadtm.jsp");
	}

	

	//if(RouteFile.length() > 3){
	if(RouteFile != null){
	// ****************************** extract route detail file ****************************** //
	try {
		temp1 = ServerUpTravelLocalDir;
		temp1 = temp1.concat(RouteFile);

		serialNo = 0;

		// check latest version in the route details table
		try{
			sql = "Select VERSION from dbo.ROUTE_DETAILS";
			MYdboBean.makeConnection();
			MYdboBean.setSQLQuery(sql);	
			if(MYdboBean.checkStatement()){											
				if(MYdboBean.RunQuery()){											
					while(MYdboBean.getNextRec())
						ver = MYdboBean.getStrColumn("VERSION");
					iemptyver = Integer.parseInt(ver);
				}
				else{
					iemptyver = 0;
				}
			}
		}catch(Exception e){
			MYdboBean.takeDown();
			%>
				<script>popMsg('Access database error!!')</script>
			<%
		}
		MYdboBean.takeDown();

		iemptyver = iemptyver + 1;
		ver = "" + iemptyver;
		out.println("Latest ver: " + ver + "<br>");

		BufferedReader br1 = new BufferedReader(new FileReader(temp1));
		String input1 = br1.readLine();

		try{
			MYdboBean.makeConnection();

		lineNo = 0; foundend=0;
		while ((input1 != null)&&(foundend == 0)){
			clslen = input1.length();
			j=0; 
						
			for(i=0; i<clslen; i++){		
				if(input1.charAt(i) == ',')	found = 0;
				else{
					if(found == 0) markstart = i;
					while((found==0)&&(i < clslen)){
						if(i < clslen){
							if(input1.charAt(i) != ',') i++;
							else{
								markend = i;
								found=1;
							}// else
						}// if(i< clslen)
					}// while
					found = 0;
					markend = i;
					clsdata[j] = input1.substring(markstart, markend);
					j++;
				}// else
			}// for(i=0; i<clslen; i++){	
			if(lineNo == 0){
				out.println("1st line: " + clsdata[0] + "<br>");
				if(!(clsdata[0].equals("Route Details Report"))){
					wrongFileFlag = 1;
					foundend = 1;
				}// if
			}// if(lineNo == 0)
			else if(lineNo > 4){
				serialNo++;
				for(i=0; i<j; i++){
					if(clsdata[0].length() < 5){
						//out.println(clsdata[i] + ", ");		
					}
					else	foundend = 1;
				}// for
				//out.println("<br>");		
			}// else

			if((wrongFileFlag == 0) && (lineNo > 4) && (clsdata[0].length() < 5)&&(j>0)){
			
				temp = clsdata[2];
				for(m=0; m<clsdata[2].length()-1; m++){
					if(clsdata[2].substring(m, m+1).equals("'")){
						temp = clsdata[2].substring(0,m);
						temp = temp.concat("*");
						temp = temp.concat(clsdata[2].substring(m+1, clsdata[2].length()));
						clsdata[2] = temp;	
					}
				}
			
				sql = "insert into dbo.ROUTE_DETAILS (VERSION, UPLOAD_DATE, S_NO, ROUTE_NO, CATEGORY, ROUTE_DESC) Values(";
				sql = sql.concat(ver);
				sql = sql.concat(", to_date('");
				sql = sql.concat(uploaddate);
				sql = sql.concat("','DD/MM/YYYY'), ");
				sql = sql.concat("" + serialNo);
				sql = sql.concat(", '");
				sql = sql.concat(clsdata[0]);
				sql = sql.concat("', '");
				sql = sql.concat(clsdata[1]);
				sql = sql.concat("', '");
				sql = sql.concat(clsdata[2]);
				sql = sql.concat("')");
						
				//out.println("sql : " + sql + "<br><br>");
				
				MYdboBean.setSQLQuery(sql);	
				if(MYdboBean.checkStatement()){											
					//MYdboBean.RunQuery();
					MYdboBean.RunUpdate();
				}
				MYdboBean.cleanup();
				
			}// if((wrongFileFlag == 0)&&(lineNo > 4)){

			input1 = br1.readLine();
			if(input1 == null)		foundend = 1;
			lineNo++;	
		}// while
		
		br1.close();
		
		}catch(Exception e){
			MYdboBean.takeDown();
			%>
			<script>popMsg('Access database error!!')</script>
			<%	
		}	
		MYdboBean.takeDown();	

	// ****************************** extract travel time data file ****************************** //
		if(wrongFileFlag == 0){
	%>
		<br><font color="#2e4057" size="5" face="Arial">Uploading completed. Rotue details report stored into DataBase!!!</font></br>
	<%
		}
		else{
	%>
		<br><font color="#FF0000" size="5" face="Arial">Wrong File Type!! No data stored into database !!</font></br>
	<%

		}
	}// try 
	catch (Exception e) { 
		//out.println(e.toString());
		out.println("Upload Route Details Report Error!");
	}// catch	
	}// if(RouteFile.length() > 3){
	}
%>

</body>
</html>
