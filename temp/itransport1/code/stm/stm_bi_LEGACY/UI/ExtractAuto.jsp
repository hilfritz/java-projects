<html>

<%@ include file="webspecifics.jsp"%>

<script language="javascript">
function popAlert(AlertMsg){
	alert(AlertMsg);
	top.document.location="<%=STATweb%>Template.html";
}

function popMsg(msg){
	alert(msg);
	//document.location="<%=STATweb%>uploadtm.jsp";
}
</script>

<%@ page language="java" import="java.io.*,java.sql.*,itpt.stm.*" %>

<jsp:useBean id="MYdboBean" scope="page" class="itpt.stm.DboBean"></jsp:useBean>
<body BGCOLOR="#CCCCFF">

<H1>Traffic Management : Auto Count File Uploaded</H1>
<HR>

<%
	String deptId = (String) session.getAttribute("deptId"); 
	String accLevel = (String) session.getAttribute("accLevel"); 
	if(deptId == null){
		response.sendRedirect(STATweb + "CheckNull.jsp");
	}
	else if(!deptId.equals("TM")&&(!deptId.equals("STAT"))&&(!deptId.equals("CONT"))){
		response.sendRedirect(STATweb + "NotAuthorise.html");
	}
	else if(Integer.parseInt(accLevel) > 2){	
	%>
		<script>popAlert('You are not authorised to perform this operation!!')</script>			
	<%
		
	}
	else{

	int i, j=0;
	int found=0;
	int markstart=0;
	int markend=0;
	int lineNo=0;
	int clslen=0;
	int spdlen=0;
	int count=0;
	int wrongFileFlag=0;
	String temp="";
	String temp1="";
	String SiteID="";
	String Location="";
	String SurveyStartDate="";
	String SurveyStopDate="";
	String SpdBins="";
	String strclass="";
	String strspeed="";
	String sql="";
	String uploaddate="";
	String findend="";
	String[] clsdata;
	clsdata = new String[20];
	String[] spddata;
	spddata = new String[20];
	int foundend=0;

	String strFilename = request.getParameter("File");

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

	//out.println("currday: " + currDay);
	//out.println("--- tempday: " + tempday);
	//out.println("--- tempmon: " + tempmon + "<br>");


	uploaddate = tempday;
	uploaddate = uploaddate.concat("/");
	uploaddate = uploaddate.concat("" + tempmon);
	uploaddate = uploaddate.concat("/");
	uploaddate = uploaddate.concat("" + currYer);

	//out.println("uploaddate: " + uploaddate + "<br>");

	try {
		temp1 = ServerUpAutoLocalDir;
		//temp1 = "E:\\OraHome1\\reports\\j2ee\\reports_ids\\web\\examples\\Tools\\upload\\tm\\Auto_Count\\";
		temp1 = temp1.concat(strFilename);

		BufferedReader br = new BufferedReader(new FileReader(temp1));
		String input = br.readLine();
		lineNo = 0;

		//try{
		//	MYdboBean.makeConnection();				
			PreparedStatement ps1=null;
			PreparedStatement ps2=null;
			PreparedStatement ps3=null;
			ResultSet rs = null;
		//
		
		try{
			MYdboBean.makeConnection();

		while ((input != null)&&(foundend == 0)){
			//out.println(input + "<br>");
			if(lineNo == 0){
				temp = input.substring(2,7);
				if(!temp.equals("BEGIN")){
					wrongFileFlag = 1;
					foundend  = 1;
				}
			}
			else if(lineNo == 4){
				temp = input.substring(2,6);
				if(temp.equals("SITE")){
					SiteID = input.substring(8, input.length());
					out.println("Survey Site = " + SiteID + "<br>");
				}
				else{
					wrongFileFlag = 1;
					foundend  = 1;
				}
			}
			else if(lineNo == 5){
				temp = input.substring(2,10);
				if(temp.equals("LOCATION")){
					Location = input.substring(12, input.length());
					out.println("Survey Location = " + Location + "<br>");
				}
			}
			else if(lineNo == 6){
				temp = input.substring(2,10);
				if(temp.equals("STARTREC")){
					SurveyStartDate = input.substring(13, input.length());
					out.println("Start Rec = " + SurveyStartDate + "<br>");
				}	
			}
			else if(lineNo == 7){
				temp = input.substring(2,9);
				if(temp.equals("STOPREC")){
					SurveyStopDate = input.substring(12, input.length());
					out.println("Stop Rec = " + SurveyStopDate + "<br>");
				}	
			}
			else if(lineNo == 11){
				//out.println(input + "--length: " + input.length() + "<br>");
				temp = input.substring(2,9);
				//out.println("temp: " + temp + "--length: " + temp.length() + "<br>");
				if(temp.equals("SPDBINS")){
					SpdBins = input.substring(11, input.length());
					//out.println("Spd = " + SpdBins + "<br>");
					spdlen = SpdBins.length();
					
					sql = "insert into dbo.TM_SURVEY_SPEED (SITE_ID, CHANNEL, LOCATION, UPLOAD_DATE, STARTREC, STOPREC, SP1, SP2, SP3, SP4, SP5, SP6, SP7, SP8, SP9) Values('";
					sql = sql.concat(SiteID);
					sql = sql.concat("',0,'");
					sql = sql.concat(Location);
					sql = sql.concat("',to_date('");
					sql = sql.concat(uploaddate);
					sql = sql.concat("', 'DD/MM/YYYY'),'");
					sql = sql.concat(SurveyStartDate);
					sql = sql.concat("','");
					sql = sql.concat(SurveyStopDate);
					sql = sql.concat("',");

					j=0;
					for(i=0; i<spdlen; i++){		
						if(SpdBins.charAt(i) == ' ')	found = 0;
						else{
							if(found == 0) markstart = i;
							while((found==0)&&(i < spdlen)){
								if(i < spdlen){
									if(SpdBins.charAt(i) != ' ') i++;
									else{
										markend = i;
										found=1;
									}
								}
							}
							markend = i;
							found = 0;
							spddata[j] = SpdBins.substring(markstart, markend);
							//out.println("spd " + j + " - " + spddata[j] + "<br>");
							if(j > 0){
								sql = sql.concat(spddata[j]);
								if(j == 9)		sql = sql.concat(")");
								else			sql = sql.concat(",");
							}
							j++;
						}
					}
					
					MYdboBean.setSQLQuery(sql);	
					if(MYdboBean.checkStatement()){											
						//MYdboBean.RunQuery();
						MYdboBean.RunUpdate();
					}
					MYdboBean.cleanup();
					
				}// if(temp.equals("SPDBINS")){ 
			}// else if(lineNo == 11){

			if(lineNo > 13){
				if((lineNo % 2) == 0){				// extract class data 
					strclass = input.substring(0, input.length());
					clslen = strclass.length();
					//out.println("Class: " + strclass + "--length: " + clslen + "<br>");
					j=0; 
					sql = "insert into dbo.TM_SURVEY_CLASS (SITE_ID, LOCATION, UPLOAD_DATE, STARTREC, STOPREC, HEADER, HHMM, CHANNEL, CL1, CL2, CL3, CL4, CL5, CL6, CL7, CL8, CL9, CL10, CL11, CL12, CL13) Values('";
					sql = sql.concat(SiteID);
					sql = sql.concat("','");
					sql = sql.concat(Location);
					sql = sql.concat("',to_date('");
					sql = sql.concat(uploaddate);
					sql = sql.concat("', 'DD/MM/YYYY'),'");
					sql = sql.concat(SurveyStartDate);
					sql = sql.concat("','");
					sql = sql.concat(SurveyStopDate);
					sql = sql.concat("',");

			
					// extract class data 
					for(i=0; i<clslen; i++){		
						if(strclass.charAt(i) == ' ')	found = 0;
						else{
							if(found == 0) markstart = i;
							while((found==0)&&(i < clslen)){
								if(i < clslen){
									if(strclass.charAt(i) != ' ') i++;
									else{
										markend = i;
										found=1;
									}
								}
							}
							markend = i;
							found = 0;
							clsdata[j] = strclass.substring(markstart, markend);
							if((j != 3) && (j != 4)){
								sql = sql.concat(clsdata[j]);
								if(j == 0)			sql = sql.concat(",'");
								else if(j == 1)		sql = sql.concat("',");
								else if(j == 17)	sql = sql.concat(")");
								else				sql = sql.concat(",");
							}
							j++;
						}
					}// for
					
					MYdboBean.setSQLQuery(sql);	
					if(MYdboBean.checkStatement()){											
						//MYdboBean.RunQuery();
						MYdboBean.RunUpdate();
					}
					MYdboBean.cleanup();
					count++;
					
				}//if((lineNo % 2) == 0){
				else{								// extract speed data
					strspeed = input.substring(0, input.length());
					spdlen = strspeed.length();
					//out.println("Speed: " + strspeed + "--length: " + spdlen + "<br>");
					j=0; 
					sql = "insert into dbo.TM_SURVEY_SPEED (SITE_ID, LOCATION, UPLOAD_DATE, STARTREC, STOPREC, HEADER, HHMM, CHANNEL, SP1, SP2, SP3, SP4, SP5, SP6, SP7, SP8, SP9) Values('";
					sql = sql.concat(SiteID);
					sql = sql.concat("','");
					sql = sql.concat(Location);
					sql = sql.concat("',to_date('");
					sql = sql.concat(uploaddate);
					sql = sql.concat("', 'DD/MM/YYYY'),'");
					sql = sql.concat(SurveyStartDate);
					sql = sql.concat("','");
					sql = sql.concat(SurveyStopDate);
					sql = sql.concat("',");

					// extract class data 
					for(i=0; i<spdlen; i++){		
						if(strspeed.charAt(i) == ' ')	found = 0;
						else{
							if(found == 0) markstart = i;
							while((found==0)&&(i < spdlen)){
								if(i < spdlen){
									if(strspeed.charAt(i) != ' ') i++;
									else{
										markend = i;
										found=1;
									}
								}
							}
							markend = i;
							found = 0;
							spddata[j] = strspeed.substring(markstart, markend);
							
							if((j != 3) && (j != 4)){
								sql = sql.concat(spddata[j]);
								if(j == 0)			sql = sql.concat(",'");
								else if(j == 1)		sql = sql.concat("',");
								else if(j == 13)	sql = sql.concat(")");
								else				sql = sql.concat(",");
							}
							j++;
						
						}
					}
					
					MYdboBean.setSQLQuery(sql);	
					if(MYdboBean.checkStatement()){											
					//	MYdboBean.RunQuery();
						MYdboBean.RunUpdate();
					}
					MYdboBean.cleanup();
					count++;
					
				}//if((lineNo % 2) == 1){
			}//if(lineNo > 13){
			
			input = br.readLine();
			if(input != null){
				findend = input.substring(2,5);

				if(findend.equals("END")){
					foundend=1;
				}
			}
			
			lineNo++;
		}// while ((input != null)&&(foundend == 0)){
		br.close();	
		
		}catch(Exception e){
			MYdboBean.takeDown();
			%>
				<script>popMsg('Access database error!!')</script>
			<%
		}
		MYdboBean.takeDown();
		

		if(wrongFileFlag == 0){
	%>
		<br><font color="#2e4057" size="5" face="Arial">Uploading completed. Auto count data stored into DataBase!!!</font></br>
		<br>
		
		<%
			if(deptId.equals("CONT")){
		%>
	<a href="<%=UpLoadAutoWeb%><%=strFilename%>" target="_blank">Display uploaded txt file!</a><br>
	<%
			}
		}
		else{
	%>
		<br><font color="#FF0000" size="5" face="Arial">Wrong File Type!!! Operation cancelled.</font></br>
	<%

		}
	} catch (Exception e) {                                           
		out.println(e.toString());
		out.println("line: " + lineNo + "<br>");

	%>
		<br><font color="#2e4057" size="5" face="Arial">illegal File Format !! Please check the uploaded file</font></br>
		
	<%
		//<meta http-equiv=refresh content=1;url="uploadtm.jsp">
	}	
	}
%>

</body>
</html>
