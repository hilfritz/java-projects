<jsp:useBean id="MYdboBean" scope="page" class="itpt.stm.DboBean"></jsp:useBean>
<%
	String actTemp="";
	String actNowTime="", actCurrDate="";
	String actTempDay="", actTempMon="";
		
	long actCurrTime = System.currentTimeMillis();
	java.sql.Timestamp act_ts = new java.sql.Timestamp(actCurrTime);	
	java.util.Calendar actCurrcal = java.util.Calendar.getInstance();
	int actCurrDay = actCurrcal.get(actCurrcal.DAY_OF_MONTH);
	int actCurrMon = actCurrcal.get(actCurrcal.MONTH);
	int actCurrYer = actCurrcal.get(actCurrcal.YEAR);
		
	actCurrMon = actCurrMon + 1;
	
	if(actCurrMon < 10)	actTempMon="0";
	actTempMon = actTempMon.concat("" + actCurrMon);

	if(actCurrDay < 10)	actTempDay ="0";
	actTempDay = actTempDay.concat("" + actCurrDay);

	actCurrDate = actTempDay;
	actCurrDate = actCurrDate.concat("/");
	actCurrDate = actCurrDate.concat("" + actTempMon);
	actCurrDate = actCurrDate.concat("/");
	actCurrDate = actCurrDate.concat("" + actCurrYer);
		
	actTemp = "" + act_ts;
	actTemp = actTemp.substring(11,16);	// extract hh:mm
		
	actNowTime = actCurrDate;
	actNowTime = actNowTime.concat(" ");
	actNowTime = actNowTime.concat(actTemp);
		
	String act_sql="";
	try{
		act_sql = "update dbo.STAT_USER set ACTIVE_TIME = to_date('";
		act_sql = act_sql.concat(actNowTime);
		act_sql = act_sql.concat("','DD/MM/YYYY HH24:MI') where USERNAME='");
		act_sql = act_sql.concat((String) session.getAttribute("userId"));
		act_sql = act_sql.concat("'");
                //out.println("user="+act_sql);	
		MYdboBean.makeConnection();
                //out.println("ok");   				
		MYdboBean.setSQLQuery(act_sql);
                //out.println("ok2");	
		if(MYdboBean.checkStatement()){								
//			MYdboBean.RunQuery();

			MYdboBean.RunUpdate();
        	}
		
	}catch(Exception e){
		MYdboBean.takeDown();
		%>
		<script>popMsg("Database access error")</script>
		<%
	}
	MYdboBean.takeDown();
%>
