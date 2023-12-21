
<%@ include file="../websession.jsp"%>

<HTML>
    <HEAD>
        <META HTTP-EQUIV="PRAGMA" CONTENT="NO-CACHE">
        <title>Dispatch EMAS Arterial Level 2 Page</title>
        <base target="main">
        <%@ include file="../webaddress.jsp"%>
    </HEAD>

    <script language="javascript">
    function popErrMsg(msg, sel)
    {
            alert(msg); 
            if ("2,3,5,7,9,10,13,15".indexOf(new Number(sel).toString()) != -1)
            {
                    history.go(-1);
            }
            else
            {
                    window.close();
            }
    }
    </script>

    <BODY>
    <%
            String sel;
            String selea;
            String selewy;
            String selyr;
            String selmon;
            String seldate;
            String selinc;
            String selstartdate="";
            String selstarthour;
            String selstarthr;
            String selstartmi;
            String selenddate="";
            String selendhour;
            String selendhr;
            String selendmi;
            String selreptype;
            String selEqtType;
            String EqtType;
            String measuretype;	
            String selDisplay;
            String selMTS1, selMTS2, selMTS3, selMTS4, selMTS5;
            String selMTS6, selMTS7, selMTS8, selMTS9, selMTS10, selMTS11;
            String selInterval;
            String selSource;
            String p_mcode;
            int    dataErr=0;
            int chkvalue=0;
            SimpleDateFormat simpleDate = new SimpleDateFormat("yyyyMMdd");

            Calendar cal1 = Calendar.getInstance();
            Calendar cal2 = Calendar.getInstance();
            Calendar cal3 = Calendar.getInstance();	

            DateFormat formatter = new SimpleDateFormat("dd/mm/yyyy");
            Date date1, date2;

            sel = request.getParameter("Sel");

            if(sel.equals("1")){
                    Calendar startCal = null;
                    selea = request.getParameter("SelEA");
                    selyr = request.getParameter("SelYear");
                    selmon = request.getParameter("SelMonth");
                    String selDateType = request.getParameter("DateType");
                    String selWeek = request.getParameter("SelWeek");
                    //selDisplay = request.getParameter("DisplayType");
                    //select year and month
                    Calendar currentCal = Calendar.getInstance();
                    currentCal.set(currentCal.get(Calendar.YEAR),currentCal.get(Calendar.MONTH), currentCal.get(Calendar.DAY_OF_MONTH));
                    if (selDateType.equals("YearMon"))
                    {
                            startCal = Calendar.getInstance();
                            startCal.set(Integer.parseInt(selyr),Integer.parseInt(selmon)-1,1,0,0);
                            if(startCal.after(currentCal)){
                                    dataErr=1;	
                                    %>
                                    <script>popErrMsg('Selected month is after current month', 1)</script>
                                    <%
                            }
                            selstartdate = simpleDate.format(startCal.getTime());
                            startCal.add(Calendar.MONTH,1);
                            selenddate = simpleDate.format(startCal.getTime());			
                    }
                    else
                    {
                            startCal = Calendar.getInstance();
                            int mIndex = selWeek.indexOf("-");
                            int mDate = Integer.parseInt(selWeek.substring(0,mIndex));
                            startCal.set(Calendar.DAY_OF_MONTH,mDate);
                            startCal.set(Calendar.HOUR,0);
                            startCal.set(Calendar.MINUTE,0);
                            if(startCal.after(currentCal)){
                                    dataErr=1;
                                    %>
                                    <script>popErrMsg('Selected week is after current week', 1)</script>
                                    <%
                            }
                            selstartdate = simpleDate.format(startCal.getTime());
                            mDate = Integer.parseInt(selWeek.substring(mIndex+1));
                            if (mDate==31)
                            {
                                    startCal.set(Calendar.DAY_OF_MONTH,1);
                                    startCal.add(Calendar.MONTH,1);
                            }
                            else
                            {
                                    startCal.set(Calendar.DAY_OF_MONTH,mDate+1);
                            }
                            selenddate = simpleDate.format(startCal.getTime());
                    }
                    if(dataErr==0){
                    /*String redstr = REPORTweb;
                    redstr = redstr.concat("?");
                    redstr = redstr.concat(Key1);
                    redstr = redstr.concat("&report=ea_els_otherinfo.rdf");*/
                    String redstr = REPJSPweb;
                    redstr = redstr.concat("ea_els_otherinfo.jsp?");
                    redstr = redstr.concat(Key1);
                    redstr = redstr.concat("&p_selectedroad=");
                    redstr = redstr.concat(selea);
                    redstr = redstr.concat("&p_selectedsdate=");
                    redstr = redstr.concat(selstartdate);
                    redstr = redstr.concat("&p_selectededate=");
                    redstr = redstr.concat(selenddate);
                    redstr = redstr.concat("&p_startpoint1=");
                    redstr = redstr.concat(request.getParameter("start1"));
                    redstr = redstr.concat("&p_startpoint2=");
                    redstr = redstr.concat(request.getParameter("start2"));
                    redstr = redstr.concat("&p_startpoint3=");
                    redstr = redstr.concat(request.getParameter("start3"));
                    redstr = redstr.concat("&p_startpoint4=");
                    redstr = redstr.concat(request.getParameter("start4"));
                    redstr = redstr.concat("&p_startpoint5=");
                    redstr = redstr.concat(request.getParameter("start5"));
                    redstr = redstr.concat("&p_endpoint1=");
                    redstr = redstr.concat(request.getParameter("end1"));
                    redstr = redstr.concat("&p_endpoint2=");
                    redstr = redstr.concat(request.getParameter("end2"));
                    redstr = redstr.concat("&p_endpoint3=");
                    redstr = redstr.concat(request.getParameter("end3"));
                    redstr = redstr.concat("&p_endpoint4=");
                    redstr = redstr.concat(request.getParameter("end4"));
                    redstr = redstr.concat("&p_endpoint5=");
                    redstr = redstr.concat(request.getParameter("end5"));
                    redstr = redstr.concat("&p_response1=");
                    redstr = redstr.concat(request.getParameter("res1"));
                    redstr = redstr.concat("&p_response2=");
                    redstr = redstr.concat(request.getParameter("res2"));
                    redstr = redstr.concat("&p_response3=");
                    redstr = redstr.concat(request.getParameter("res3"));
                    redstr = redstr.concat("&p_response4=");
                    redstr = redstr.concat(request.getParameter("res4"));
                    redstr = redstr.concat("&p_response5=");
                    redstr = redstr.concat(request.getParameter("res5"));
                    redstr = redstr.concat("&p_clearance1=");
                    redstr = redstr.concat(request.getParameter("clr1"));
                    redstr = redstr.concat("&p_clearance2=");
                    redstr = redstr.concat(request.getParameter("clr2"));
                    redstr = redstr.concat("&p_clearance3=");
                    redstr = redstr.concat(request.getParameter("clr3"));
                    redstr = redstr.concat("&p_clearance4=");
                    redstr = redstr.concat(request.getParameter("clr4"));
                    redstr = redstr.concat("&p_clearance5=");
                    redstr = redstr.concat(request.getParameter("clr5"));
                    redstr = redstr.concat("&destype=cache");
                    /*if(selDisplay.equals("CSV"))
                            redstr = redstr.concat("&desformat=delimiteddata");
                    else{
                            redstr = redstr.concat("&desformat=");
                            redstr = redstr.concat(selDisplay);
                    }	*/		
                    response.sendRedirect(redstr);
                    }
            }
            else if(sel.equals("2")){
                    seldate = request.getParameter("datebox1");
                    selDisplay = request.getParameter("DisplayType");

                    try {
                            date1 = (Date)formatter.parse(seldate);
                    } catch (ParseException e) {
                            dataErr = 1;
                    %>
                            <script>popErrMsg('Date error: Please select report date', 2)</script>
                    <%
                    }

                    if(dataErr == 0){


                        if(!selDisplay.equals("CSV")){

                            String redstr = REPORTweb;	
                            redstr = redstr.concat("?");
                            redstr = redstr.concat(Key1);
                            redstr = redstr.concat("&report=EA_TowingServices.rdf");
                            redstr = redstr.concat("&p_selecteddate=");
                            redstr = redstr.concat(seldate);
                            redstr = redstr.concat("&destype=cache");

                            redstr = redstr.concat("&desformat=");
                            redstr = redstr.concat(selDisplay);
                            response.sendRedirect(redstr);

                        }else{

                            String redstrJSP = REPJSPweb;
                            redstrJSP = redstrJSP.concat("EA_TowingServices.jsp?");
                            redstrJSP = redstrJSP.concat(Key1);
                            redstrJSP = redstrJSP.concat("&p_selecteddate=");
                            redstrJSP = redstrJSP.concat(seldate);
                            redstrJSP = redstrJSP.concat("&destype=cache");
                            response.sendRedirect(redstrJSP);
                        }

                    }
            }
            else if(sel.equals("3")){
                    selea = request.getParameter("SelEa");
                    selyr = request.getParameter("SelYear");
                    selmon = request.getParameter("SelMonth");
                    //selreptype = request.getParameter("SelRepType");
                    selDisplay = request.getParameter("DisplayType");

                    Calendar currentCal = Calendar.getInstance();
                    currentCal.set(currentCal.get(Calendar.YEAR),currentCal.get(Calendar.MONTH), currentCal.get(Calendar.DAY_OF_MONTH));
                    Calendar startCal = Calendar.getInstance();
                    startCal.set(Integer.parseInt(selyr),Integer.parseInt(selmon)-1,1,0,0);
                    if(startCal.after(currentCal)){
                            dataErr=1;	
                            %>
                            <script>popErrMsg('Selected month is after current month', 1)</script>
                            <%
                    }
                    if(dataErr==0){

                        if(!selDisplay.equals("CSV")){

                            String redstr = REPORTweb;		
                            redstr = redstr.concat("?");
                            redstr = redstr.concat(Key1);
                            redstr = redstr.concat("&report=EA_OperationsReport.rdf");		
                            redstr = redstr.concat("&reportmonth=");
                            redstr = redstr.concat(selyr);
                            redstr = redstr.concat(selmon);
                            redstr = redstr.concat("&corridorname=");
                            redstr = redstr.concat(selea);
                            redstr = redstr.concat("&startpoint1=");
                            redstr = redstr.concat(request.getParameter("start1"));
                            redstr = redstr.concat("&startpoint2=");
                            redstr = redstr.concat(request.getParameter("start2"));
                            redstr = redstr.concat("&startpoint3=");
                            redstr = redstr.concat(request.getParameter("start3"));
                            redstr = redstr.concat("&startpoint4=");
                            redstr = redstr.concat(request.getParameter("start4"));
                            redstr = redstr.concat("&startpoint5=");
                            redstr = redstr.concat(request.getParameter("start5"));
                            redstr = redstr.concat("&endpoint1=");
                            redstr = redstr.concat(request.getParameter("end1"));
                            redstr = redstr.concat("&endpoint2=");
                            redstr = redstr.concat(request.getParameter("end2"));
                            redstr = redstr.concat("&endpoint3=");
                            redstr = redstr.concat(request.getParameter("end3"));
                            redstr = redstr.concat("&endpoint4=");
                            redstr = redstr.concat(request.getParameter("end4"));
                            redstr = redstr.concat("&endpoint5=");
                            redstr = redstr.concat(request.getParameter("end5"));
                            redstr = redstr.concat("&response1=");
                            redstr = redstr.concat(request.getParameter("res1"));
                            redstr = redstr.concat("&response2=");
                            redstr = redstr.concat(request.getParameter("res2"));
                            redstr = redstr.concat("&response3=");
                            redstr = redstr.concat(request.getParameter("res3"));
                            redstr = redstr.concat("&response4=");
                            redstr = redstr.concat(request.getParameter("res4"));
                            redstr = redstr.concat("&response5=");
                            redstr = redstr.concat(request.getParameter("res5"));
                            redstr = redstr.concat("&clearance1=");
                            redstr = redstr.concat(request.getParameter("clr1"));
                            redstr = redstr.concat("&clearance2=");
                            redstr = redstr.concat(request.getParameter("clr2"));
                            redstr = redstr.concat("&clearance3=");
                            redstr = redstr.concat(request.getParameter("clr3"));
                            redstr = redstr.concat("&clearance4=");
                            redstr = redstr.concat(request.getParameter("clr4"));
                            redstr = redstr.concat("&clearance5=");
                            redstr = redstr.concat(request.getParameter("clr5"));
                            redstr = redstr.concat("&destype=cache");
                            redstr = redstr.concat("&desformat=");
                            redstr = redstr.concat(selDisplay);
                            response.sendRedirect(redstr);

                        }else{

                            String redstrJSP = REPJSPweb;
                            redstrJSP = redstrJSP.concat("EA_OperationsReport.jsp?");
                            redstrJSP = redstrJSP.concat(Key1);
                            redstrJSP = redstrJSP.concat("&reportmonth=");
                            redstrJSP = redstrJSP.concat(selyr);
                            redstrJSP = redstrJSP.concat(selmon);
                            redstrJSP = redstrJSP.concat("&corridorname=");
                            redstrJSP = redstrJSP.concat(selea);
                            redstrJSP = redstrJSP.concat("&startpoint1=");
                            redstrJSP = redstrJSP.concat(request.getParameter("start1"));
                            redstrJSP = redstrJSP.concat("&startpoint2=");
                            redstrJSP = redstrJSP.concat(request.getParameter("start2"));
                            redstrJSP = redstrJSP.concat("&startpoint3=");
                            redstrJSP = redstrJSP.concat(request.getParameter("start3"));
                            redstrJSP = redstrJSP.concat("&startpoint4=");
                            redstrJSP = redstrJSP.concat(request.getParameter("start4"));
                            redstrJSP = redstrJSP.concat("&startpoint5=");
                            redstrJSP = redstrJSP.concat(request.getParameter("start5"));
                            redstrJSP = redstrJSP.concat("&endpoint1=");
                            redstrJSP = redstrJSP.concat(request.getParameter("end1"));
                            redstrJSP = redstrJSP.concat("&endpoint2=");
                            redstrJSP = redstrJSP.concat(request.getParameter("end2"));
                            redstrJSP = redstrJSP.concat("&endpoint3=");
                            redstrJSP = redstrJSP.concat(request.getParameter("end3"));
                            redstrJSP = redstrJSP.concat("&endpoint4=");
                            redstrJSP = redstrJSP.concat(request.getParameter("end4"));
                            redstrJSP = redstrJSP.concat("&endpoint5=");
                            redstrJSP = redstrJSP.concat(request.getParameter("end5"));
                            redstrJSP = redstrJSP.concat("&response1=");
                            redstrJSP = redstrJSP.concat(request.getParameter("res1"));
                            redstrJSP = redstrJSP.concat("&response2=");
                            redstrJSP = redstrJSP.concat(request.getParameter("res2"));
                            redstrJSP = redstrJSP.concat("&response3=");
                            redstrJSP = redstrJSP.concat(request.getParameter("res3"));
                            redstrJSP = redstrJSP.concat("&response4=");
                            redstrJSP = redstrJSP.concat(request.getParameter("res4"));
                            redstrJSP = redstrJSP.concat("&response5=");
                            redstrJSP = redstrJSP.concat(request.getParameter("res5"));
                            redstrJSP = redstrJSP.concat("&clearance1=");
                            redstrJSP = redstrJSP.concat(request.getParameter("clr1"));
                            redstrJSP = redstrJSP.concat("&clearance2=");
                            redstrJSP = redstrJSP.concat(request.getParameter("clr2"));
                            redstrJSP = redstrJSP.concat("&clearance3=");
                            redstrJSP = redstrJSP.concat(request.getParameter("clr3"));
                            redstrJSP = redstrJSP.concat("&clearance4=");
                            redstrJSP = redstrJSP.concat(request.getParameter("clr4"));
                            redstrJSP = redstrJSP.concat("&clearance5=");
                            redstrJSP = redstrJSP.concat(request.getParameter("clr5"));
                            redstrJSP = redstrJSP.concat("&destype=cache");
                            response.sendRedirect(redstrJSP);
                        }
                    }
            }	
            else if(sel.equals("4")){
                    selea = request.getParameter("SelEa");
                    selyr = request.getParameter("SelYear");
                    selmon = request.getParameter("SelMonth");
                    Calendar currentCal = Calendar.getInstance();
                    currentCal.set(currentCal.get(Calendar.YEAR),currentCal.get(Calendar.MONTH), currentCal.get(Calendar.DAY_OF_MONTH));
                    Calendar startCal = Calendar.getInstance();
                    startCal.set(Integer.parseInt(selyr),Integer.parseInt(selmon)-1,1,0,0);
                    if(startCal.after(currentCal)){
                            dataErr=1;	
                            %>
                            <script>popErrMsg('Selected month is after current month', 1)</script>
                            <%
                    }
                    if(dataErr==0){
                    String redstr = REPJSPweb;		
                    redstr = redstr.concat("EA_LateResponseCases.jsp?");
                    redstr = redstr.concat(Key1);
                    redstr = redstr.concat("&reportmonth=");
                    redstr = redstr.concat(selyr);
                    redstr = redstr.concat(selmon);
                    redstr = redstr.concat("&corridorname=");
                    redstr = redstr.concat(selea);
                    redstr = redstr.concat("&startpoint1=");
                    redstr = redstr.concat(request.getParameter("start1"));
                    redstr = redstr.concat("&startpoint2=");
                    redstr = redstr.concat(request.getParameter("start2"));
                    redstr = redstr.concat("&startpoint3=");
                    redstr = redstr.concat(request.getParameter("start3"));
                    redstr = redstr.concat("&startpoint4=");
                    redstr = redstr.concat(request.getParameter("start4"));
                    redstr = redstr.concat("&startpoint5=");
                    redstr = redstr.concat(request.getParameter("start5"));
                    redstr = redstr.concat("&endpoint1=");
                    redstr = redstr.concat(request.getParameter("end1"));
                    redstr = redstr.concat("&endpoint2=");
                    redstr = redstr.concat(request.getParameter("end2"));
                    redstr = redstr.concat("&endpoint3=");
                    redstr = redstr.concat(request.getParameter("end3"));
                    redstr = redstr.concat("&endpoint4=");
                    redstr = redstr.concat(request.getParameter("end4"));
                    redstr = redstr.concat("&endpoint5=");
                    redstr = redstr.concat(request.getParameter("end5"));
                    redstr = redstr.concat("&response1=");
                    redstr = redstr.concat(request.getParameter("res1"));
                    redstr = redstr.concat("&response2=");
                    redstr = redstr.concat(request.getParameter("res2"));
                    redstr = redstr.concat("&response3=");
                    redstr = redstr.concat(request.getParameter("res3"));
                    redstr = redstr.concat("&response4=");
                    redstr = redstr.concat(request.getParameter("res4"));
                    redstr = redstr.concat("&response5=");
                    redstr = redstr.concat(request.getParameter("res5"));
                    redstr = redstr.concat("&clearance1=");
                    redstr = redstr.concat(request.getParameter("clr1"));
                    redstr = redstr.concat("&clearance2=");
                    redstr = redstr.concat(request.getParameter("clr2"));
                    redstr = redstr.concat("&clearance3=");
                    redstr = redstr.concat(request.getParameter("clr3"));
                    redstr = redstr.concat("&clearance4=");
                    redstr = redstr.concat(request.getParameter("clr4"));
                    redstr = redstr.concat("&clearance5=");
                    redstr = redstr.concat(request.getParameter("clr5"));
                    redstr = redstr.concat("&destype=cache");									
                    response.sendRedirect(redstr);		
                    }
            }
            else if(sel.equals("5")){
                    selstartdate = request.getParameter("datebox1");
                    selstarthour = request.getParameter("StartHour");
                    selenddate = request.getParameter("datebox2");
                    selendhour = request.getParameter("EndHour");
                    selDisplay = request.getParameter("DisplayType");

                    try {
                            date1 = (Date)formatter.parse(selstartdate);
                    } catch (ParseException e) {
                            dataErr = 1;
                    %>
                            <script>popErrMsg('Starting Date error: Please select a date', 5)</script>
                    <%
                    }

                    try {
                            date1 = (Date)formatter.parse(selenddate);
                    } catch (ParseException e) {
                            dataErr = 1;
                    %>
                            <script>popErrMsg('Ending Date error: Please select a date', 5)</script>
                    <%
                    }

                    if(dataErr == 0){
                            cal1.set(Calendar.YEAR,Integer.parseInt(selstartdate.substring(6,10)));
                            cal1.set(Calendar.MONTH,Integer.parseInt(selstartdate.substring(3,5))-1);
                            cal1.set(Calendar.DAY_OF_MONTH,Integer.parseInt(selstartdate.substring(0,2)));

                            cal2.set(Calendar.YEAR,Integer.parseInt(selenddate.substring(6,10)));
                            cal2.set(Calendar.MONTH,Integer.parseInt(selenddate.substring(3,5))-1);	
                            cal2.set(Calendar.DAY_OF_MONTH,Integer.parseInt(selenddate.substring(0,2)));
                            if(cal1.after(cal2)){
                                    dataErr = 1;
                                    %>
                                    <script>popErrMsg('Date selection error: Start Date later than End Date', 5)</script>
                                    <%
                            }
                    }
                    if(dataErr == 0){					
                            if(Integer.parseInt(selstarthour)>Integer.parseInt(selendhour)){
                                    dataErr = 1;
                                    %>
                                    <script>popErrMsg('Time selection error: Start Time later than End Time', 5)</script>
                                    <%
                            }
                    }
                    if(dataErr == 0){
                            String redstr = REPORTweb;			
                            redstr = redstr.concat("?");
                            redstr = redstr.concat(Key1);
                            redstr = redstr.concat("&report=EA_StatusChangeLog_1.rdf");
                            redstr = redstr.concat("&time1=");
                            redstr = redstr.concat(selstartdate);
                            redstr = redstr.concat(" ");
                            redstr = redstr.concat(selstarthour);
                            redstr = redstr.concat("00");
                            redstr = redstr.concat("&time2=");
                            redstr = redstr.concat(selenddate);
                            redstr = redstr.concat(" ");
                            redstr = redstr.concat(selendhour);
                            redstr = redstr.concat("00");			
                            redstr = redstr.concat("&destype=cache");

                            if(selDisplay.equals("CSV"))
                                    redstr = redstr.concat("&desformat=delimiteddata");
                            else{
                                    redstr = redstr.concat("&desformat=");
                                    redstr = redstr.concat(selDisplay);
                            }											
                            response.sendRedirect(redstr);			
                    }
            }
            else if(sel.equals("6")){
                    selyr = request.getParameter("SelYear");
                    selmon = request.getParameter("SelMonth");
                    selDisplay = request.getParameter("DisplayType");
                    Calendar currentCal = Calendar.getInstance();
                    currentCal.set(currentCal.get(Calendar.YEAR),currentCal.get(Calendar.MONTH), currentCal.get(Calendar.DAY_OF_MONTH));
                    Calendar startCal = Calendar.getInstance();
                    startCal.set(Integer.parseInt(selyr),Integer.parseInt(selmon)-1,1,0,0);
                    if(startCal.after(currentCal)){
                            dataErr=1;	
                            %>
                            <script>popErrMsg('Selected month is after current month', 1)</script>
                            <%
                    }
                    if(dataErr==0){
                    String redstr = REPORTweb;		
                    redstr = redstr.concat("?");
                    redstr = redstr.concat(Key1);
                    redstr = redstr.concat("&report=EA_Overall_Per_Reco_Crew.rdf");
                    redstr = redstr.concat("&p_selectedyear=");
                    redstr = redstr.concat(selyr);
                    redstr = redstr.concat(selmon);
                    redstr = redstr.concat("&p_clearance=");
                    redstr = redstr.concat(request.getParameter("clr"));
                    redstr = redstr.concat("&p_response=");
                    redstr = redstr.concat(request.getParameter("res"));			
                    redstr = redstr.concat("&destype=cache");

                    if(selDisplay.equals("CSV"))
                            redstr = redstr.concat("&desformat=delimiteddata");
                    else{
                            redstr = redstr.concat("&desformat=");
                            redstr = redstr.concat(selDisplay);
                    }

                    response.sendRedirect(redstr);
                    }
            }
            else if(sel.equals("7")){
                    selea = request.getParameter("SelEA");
                    selyr = request.getParameter("SelYear");
                    selmon = request.getParameter("SelMonth");
                    selDisplay = request.getParameter("DisplayType");
                    Calendar currentCal = Calendar.getInstance();
                    currentCal.set(currentCal.get(Calendar.YEAR),currentCal.get(Calendar.MONTH), currentCal.get(Calendar.DAY_OF_MONTH));
                    Calendar startCal = Calendar.getInstance();
                    startCal.set(Integer.parseInt(selyr),Integer.parseInt(selmon)-1,1,0,0);
                    if(startCal.after(currentCal)){
                            dataErr=1;	
                            %>
                            <script>popErrMsg('Selected month is after current month', 1)</script>
                            <%
                    }
                    if(dataErr==0){
                    String redstr = REPORTweb;				
                    redstr = redstr.concat("?");
                    redstr = redstr.concat(Key1);
                    redstr = redstr.concat("&report=EA_NoOfBreakdownVeh.rdf");
                    redstr = redstr.concat("&p_selectedyear=");
                    redstr = redstr.concat(selyr);
                    redstr = redstr.concat(selmon);
                    redstr = redstr.concat("&p_corridorname=");
                    redstr = redstr.concat(selea);
                    redstr = redstr.concat("&p_type=");
                    redstr = redstr.concat(request.getParameter("SelType"));			
                    redstr = redstr.concat("&destype=cache");
                    if(selDisplay.equals("CSV"))
                            redstr = redstr.concat("&desformat=delimiteddata");
                    else{
                            redstr = redstr.concat("&desformat=");
                            redstr = redstr.concat(selDisplay);
                    }				
                    response.sendRedirect(redstr);		
                    }
            }		
            else if(sel.equals("8")){
                    selstartdate = request.getParameter("datebox1");
                    selenddate = request.getParameter("datebox2");
                    selea = request.getParameter("SelEA");
                    selyr = request.getParameter("SelYear");
                    selmon = request.getParameter("SelMonth");
                    selDisplay = request.getParameter("DisplayType");

                    try {
                    date1 = (Date)formatter.parse(selstartdate);
            } catch (ParseException e) {
                dataErr = 1;
                    %>
                            <script>popErrMsg('Starting Date error: Please select a date', 9)</script>
                    <%
            }
            try {
                    date1 = (Date)formatter.parse(selenddate);
            } catch (ParseException e) {
                    dataErr = 1;
                    %>
                    <script>popErrMsg('Ending Date error: Please select a date', 9)</script>
                <%
            }
            if(dataErr == 0){
                    cal1.set(Calendar.YEAR,Integer.parseInt(selstartdate.substring(6,10)));
                cal1.set(Calendar.MONTH,Integer.parseInt(selstartdate.substring(3,5))-1);
                cal1.set(Calendar.DAY_OF_MONTH,Integer.parseInt(selstartdate.substring(0,2)));

                            cal2.set(Calendar.YEAR,Integer.parseInt(selenddate.substring(6,10)));
                cal2.set(Calendar.MONTH,Integer.parseInt(selenddate.substring(3,5))-1);
                cal2.set(Calendar.DAY_OF_MONTH,Integer.parseInt(selenddate.substring(0,2)));
                if(cal1.after(cal2)){
                    dataErr = 1;
                    %>
                            <script>popErrMsg('Date selection error: Start Date later than End Date', 9)</script>
                    <%
                }
            }
            if(dataErr == 0){
                    String redstr = REPJSPweb;        	        	    	
                    redstr = redstr.concat("EA_ACC_BKDW_MONTHLY.jsp?");
                    redstr = redstr.concat(Key1);
                    redstr = redstr.concat("&time1=");
                    redstr = redstr.concat(selstartdate);
                    redstr = redstr.concat("&time2=");
                    redstr = redstr.concat(selenddate);
                    redstr = redstr.concat("&p_selectedroad=");
                redstr = redstr.concat(selea);        		
                    redstr = redstr.concat("&destype=cache");
                    /*if(selDisplay.equals("CSV"))
                            redstr = redstr.concat("&desformat=delimiteddata");
                    else{
                            redstr = redstr.concat("&desformat=");
                            redstr = redstr.concat(selDisplay);
                    }	*/			        			
                    response.sendRedirect(redstr);
            }
            }	
            else if(sel.equals("9")){
                    selstartdate = request.getParameter("datebox1");
                    selstarthour = request.getParameter("StartHr");
                    String selstartmin = request.getParameter("StartMi");
                    selenddate = request.getParameter("datebox2");
                    selendhour = request.getParameter("EndHr");
                    String selendmin = request.getParameter("EndMi");
                    selDisplay = request.getParameter("DisplayType");
                    String selType = request.getParameter("SelType");			

                    try {
                            date1 = (Date)formatter.parse(selstartdate);
                    } catch (ParseException e) {
                            dataErr = 1;
                    %>
                            <script>popErrMsg('Starting Date error: Please select a date', 9)</script>
                    <%
                    }

                    try {
                            date1 = (Date)formatter.parse(selenddate);
                    } catch (ParseException e) {
                            dataErr = 1;
                    %>
                            <script>popErrMsg('Ending Date error: Please select a date', 9)</script>
                    <%
                    }

                    if(dataErr == 0){
                            cal1.set(Calendar.YEAR,Integer.parseInt(selstartdate.substring(6,10)));
                            cal1.set(Calendar.MONTH,Integer.parseInt(selstartdate.substring(3,5))-1);
                            cal1.set(Calendar.DAY_OF_MONTH,Integer.parseInt(selstartdate.substring(0,2)));
                            cal1.set(Calendar.HOUR_OF_DAY, Integer.parseInt(selstarthour));
                            cal1.set(Calendar.MINUTE, Integer.parseInt(selstartmin));

                            cal2.set(Calendar.YEAR,Integer.parseInt(selenddate.substring(6,10)));
                            cal2.set(Calendar.MONTH,Integer.parseInt(selenddate.substring(3,5))-1);	
                            cal2.set(Calendar.DAY_OF_MONTH,Integer.parseInt(selenddate.substring(0,2)));
                            cal2.set(Calendar.HOUR_OF_DAY, Integer.parseInt(selendhour));
                            cal2.set(Calendar.MINUTE, Integer.parseInt(selendmin));

                            if(cal1.after(cal2)){
                                    dataErr = 1;
                                    %>
                                    <script>popErrMsg('Date selection error: Start Date Time later than End Date Time', 9)</script>
                                    <%
                            }
                    }		
                    if(dataErr == 0){
                        if(!selDisplay.equals("CSV")){
                            String redstr = REPORTweb;			
                            redstr = redstr.concat("?");
                            redstr = redstr.concat(Key1);

                            if(selType.equals("1")){
                                    redstr = redstr.concat("&report=EA_Operator_Cmd_Log_All_1.rdf");	
                            }
                            else if(selType.equals("2")){
                                    redstr = redstr.concat("&report=emas2152_zcha.rdf");
                            }
                            else if(selType.equals("3")){
                                    redstr = redstr.concat("&report=EA_Operator_Cmd_Log_Eqt.rdf");
                            }
                            else if(selType.equals("4")){
                                    redstr = redstr.concat("&report=EA_Operator_Cmd_Log_IR.rdf");
                            }
                            else if(selType.equals("5")){
                                    redstr = redstr.concat("&report=EA_Operator_Cmd_Log_PP.rdf");
                            }
                            else if(selType.equals("6")){
                                    redstr = redstr.concat("&report=EA_Operator_Cmd_Log_IP.rdf");
                            }

                            redstr = redstr.concat("&time1=");
                            redstr = redstr.concat(selstartdate);
                            redstr = redstr.concat(" ");
                            redstr = redstr.concat(selstarthour);
                            redstr = redstr.concat(selstartmin);
                            redstr = redstr.concat("&time2=");
                            redstr = redstr.concat(selenddate);
                            redstr = redstr.concat(" ");
                            redstr = redstr.concat(selendhour);
                            redstr = redstr.concat(selendmin);

                            redstr = redstr.concat("&destype=cache");
                            redstr = redstr.concat("&desformat=");
                            redstr = redstr.concat(selDisplay);
                            response.sendRedirect(redstr);	
                        }else{
                            String redstr = REPJSPweb;

                            if(selType.equals("1")){
                                    redstr = redstr.concat("EA_Operator_Cmd_Log_All_1.jsp?");	
                            }
                            else if(selType.equals("2")){
                                    redstr = redstr.concat("EA_Operator_Cmd_Log_Sys.jsp?");
                            }
                            else if(selType.equals("3")){
                                    redstr = redstr.concat("EA_Operator_Cmd_Log_Eqt.jsp?");
                            }
                            else if(selType.equals("4")){
                                    redstr = redstr.concat("EA_Operator_Cmd_Log_IR.jsp?");
                            }
                            else if(selType.equals("5")){
                                    redstr = redstr.concat("EA_Operator_Cmd_Log_PP.jsp?");
                            }
                            else if(selType.equals("6")){
                                    redstr = redstr.concat("EA_Operator_Cmd_Log_IP.jsp?");
                            }

                            redstr = redstr.concat(Key1);
                            redstr = redstr.concat("&time1=");
                            redstr = redstr.concat(selstartdate);
                            redstr = redstr.concat(" ");
                            redstr = redstr.concat(selstarthour);
                            redstr = redstr.concat(selstartmin);
                            redstr = redstr.concat("&time2=");
                            redstr = redstr.concat(selenddate);
                            redstr = redstr.concat(" ");
                            redstr = redstr.concat(selendhour);
                            redstr = redstr.concat(selendmin);

                            redstr = redstr.concat("&destype=cache");
                            response.sendRedirect(redstr);
                        }


                    }
            }
            else if(sel.equals("10")){
                    selEqtType = request.getParameter("SelType");
                    selDisplay = request.getParameter("DisplayType");
                    selstartdate = request.getParameter("datebox1");
                    selstarthour = request.getParameter("StartHr");
                    selstartmi = request.getParameter("StartMi");
                    selenddate = request.getParameter("datebox2");
                    selendhour = request.getParameter("EndHr");
                    selendmi = request.getParameter("EndMi");

                    selstartdate = selstartdate.concat(" ");
                    selstartdate = selstartdate.concat(selstarthour);
                    selstartdate = selstartdate.concat(":");
                    selstartdate = selstartdate.concat(selstartmi);

                    selenddate = selenddate.concat(" ");
                    selenddate = selenddate.concat(selendhour);
                    selenddate = selenddate.concat(":");
                    selenddate = selenddate.concat(selendmi);

                    try {
                            date1 = (Date)formatter.parse(selstartdate);
                    } catch (ParseException e) {
                            dataErr = 1;
                    %>
                            <script>popErrMsg('Starting Date error: Please select a date', 17)</script>
                    <%
                    }

                    try {
                            date1 = (Date)formatter.parse(selenddate);
                    } catch (ParseException e) {
                            dataErr = 1;
                    %>
                            <script>popErrMsg('Ending Date error: Please select a date', 17)</script>
                    <%
                    }

                    if(dataErr == 0){
                            cal1.set(Calendar.YEAR,Integer.parseInt(selstartdate.substring(6,10)));
                            cal1.set(Calendar.MONTH,Integer.parseInt(selstartdate.substring(3,5))-1);
                            cal1.set(Calendar.DAY_OF_MONTH,Integer.parseInt(selstartdate.substring(0,2)));
                            cal1.set(Calendar.HOUR_OF_DAY, Integer.parseInt(selstarthour));
                            cal1.set(Calendar.MINUTE, Integer.parseInt(selstartmi));

                            cal2.set(Calendar.YEAR,Integer.parseInt(selenddate.substring(6,10)));
                            cal2.set(Calendar.MONTH,Integer.parseInt(selenddate.substring(3,5))-1);	
                            cal2.set(Calendar.DAY_OF_MONTH,Integer.parseInt(selenddate.substring(0,2)));
                            cal2.set(Calendar.HOUR_OF_DAY, Integer.parseInt(selendhour));
                            cal2.set(Calendar.MINUTE, Integer.parseInt(selendmi));

                            if(cal1.after(cal2)){
                                    dataErr = 1;
                                    %>
                                    <script>popErrMsg('Date selection error: Start Date Time later than End Date Time', 17)</script>
                                    <%
                            }
                    }

                    if(dataErr == 0){

                        if(!selDisplay.equals("CSV")){
                            String redstr = REPORTweb;			
                            redstr = redstr.concat("?");
                            redstr = redstr.concat(Key1);
                            redstr = redstr.concat("&report=EA_Histories_ELS_Log.rdf");

                            redstr = redstr.concat("&p_sdate=");
                            redstr = redstr.concat(selstartdate);
                            redstr = redstr.concat("&p_edate=");
                            redstr = redstr.concat(selenddate);
                            redstr = redstr.concat("&p_event_type=");
                            redstr = redstr.concat(selEqtType);
                            redstr = redstr.concat("&destype=cache");
                            redstr = redstr.concat("&desformat=");
                            redstr = redstr.concat(selDisplay);					
                            response.sendRedirect(redstr);
                        }else{
                            String redstr = REPJSPweb;
                            redstr = redstr.concat("EA_Histories_ELS_Log.jsp?");
                            redstr = redstr.concat(Key1);
                            redstr = redstr.concat("&p_sdate=");
                            redstr = redstr.concat(selstartdate);
                            redstr = redstr.concat("&p_edate=");
                            redstr = redstr.concat(selenddate);
                            redstr = redstr.concat("&p_event_type=");
                            redstr = redstr.concat(selEqtType);
                            redstr = redstr.concat("&destype=cache");
                            response.sendRedirect(redstr);
                        }	    
                    }
            }	
            else if(sel.equals("11")){
                    String seleqt = request.getParameter("SelEqt");
                    String seldirid = request.getParameter("SelDir");
                    if(seleqt==null || seleqt==""){
                            dataErr = 1;
                            %>
                            <script>popErrMsg('Please select an equipment!', 17)</script>
                            <%
                    }
                    selstartdate = request.getParameter("datebox1");
                    selenddate = request.getParameter("datebox2");
                    String selinterval = request.getParameter("SelInterval");
                    String sellane = request.getParameter("SelLane");
                    measuretype = request.getParameter("SelIntervalType");

                    //selDisplay = request.getParameter("DisplayType");
                    selMTS1 = request.getParameter("PMCODE1");
                    selMTS2 = request.getParameter("PMCODE2");
                    selMTS3 = request.getParameter("PMCODE3");
                    selMTS4 = request.getParameter("PMCODE4");
                    //selMTS5 = request.getParameter("PMCODE5");
                    //selMTS6 = request.getParameter("PMCODE6");
                    selMTS7 = request.getParameter("PMCODE7");
                    selMTS8 = request.getParameter("PMCODE8");
                    selMTS9 = request.getParameter("PMCODE9");
                    selMTS10 = request.getParameter("PMCODE10");
                    selMTS11 = request.getParameter("PMCODE11");

                    if(selMTS1 == null)	selMTS1 = "0";
                    if(selMTS2 == null)	selMTS2 = "0";
                    if(selMTS3 == null)	selMTS3 = "0";
                    if(selMTS4 == null)	selMTS4 = "0";
                    //if(selMTS5 == null)	selMTS5 = "0";
                    //if(selMTS6 == null)	selMTS6 = "0";
                    if(selMTS7 == null)	selMTS7 = "0";
                    if(selMTS8 == null)	selMTS8 = "0";
                    if(selMTS9 == null)	selMTS9 = "0";
                    if(selMTS10 == null)	selMTS10 = "0";
                    if(selMTS11 == null)	selMTS11 = "0";

                    p_mcode = selMTS1.concat(selMTS2);
                    p_mcode = p_mcode.concat(selMTS3);
                    p_mcode = p_mcode.concat(selMTS4);
                    //p_mcode = p_mcode.concat(selMTS5);
                    //p_mcode = p_mcode.concat(selMTS6);
                    p_mcode = p_mcode.concat(selMTS7);
                    p_mcode = p_mcode.concat(selMTS8);
                    p_mcode = p_mcode.concat(selMTS9);
                    p_mcode = p_mcode.concat(selMTS10);
                    p_mcode = p_mcode.concat(selMTS11);
                    if(p_mcode.equals("000000000")){
                            dataErr = 1;
                            %>
                            <script>popErrMsg('Please choose at least 1 data type!', 17)</script>
                            <%
                    }

                    try {
                            date1 = (Date)formatter.parse(selstartdate);
                    } catch (ParseException e) {
                            dataErr = 1;
                    %>
                            <script>popErrMsg('Starting Date error: Please select a date', 9)</script>
                    <%
                    }

                    try {
                            date1 = (Date)formatter.parse(selenddate);
                    } catch (ParseException e) {
                            dataErr = 1;
                    %>
                            <script>popErrMsg('Ending Date error: Please select a date', 9)</script>
                    <%
                    }

                    if(dataErr == 0){
                            cal1.set(Calendar.YEAR,Integer.parseInt(selstartdate.substring(6,10)));
                            cal1.set(Calendar.MONTH,Integer.parseInt(selstartdate.substring(3,5))-1);
                            cal1.set(Calendar.DAY_OF_MONTH,Integer.parseInt(selstartdate.substring(0,2)));

                            cal2.set(Calendar.YEAR,Integer.parseInt(selenddate.substring(6,10)));
                            cal2.set(Calendar.MONTH,Integer.parseInt(selenddate.substring(3,5))-1);	
                            cal2.set(Calendar.DAY_OF_MONTH,Integer.parseInt(selenddate.substring(0,2)));

                            if(cal1.after(cal2)){
                                    dataErr = 1;
                                    %>
                                    <script>popErrMsg('Date selection error: Start Date later than End Date', 9)</script>
                                    <%
                            }
                            cal3=cal1;
                cal3.add(Calendar.DATE,cal1.getActualMaximum(Calendar.DAY_OF_WEEK));
                            if(cal3.before(cal2)) {
                    dataErr = 1;
                %>
                    <script>popErrMsg('Error: End Date is more than one week later than Start Date', 24)</script>
                <%
                }
                    }

                    if(dataErr == 0){
                            //String redstr = REPORTweb;			
                            //redstr = redstr.concat("?");
                            //redstr = redstr.concat(Key1);
                            //redstr = redstr.concat("&report=EA_Traffic_Measures_Curves.rdf");		

                            String redstr = REPJSPweb;			
                            redstr = redstr.concat("EA_Traffic_Measures_Curves.jsp?");
                            redstr = redstr.concat(Key1);			
                            redstr = redstr.concat("&p_road=");
                            redstr = redstr.concat(request.getParameter("SelEaName"));
                            redstr = redstr.concat("&p_sdate=");
                            redstr = redstr.concat(selstartdate);
                            redstr = redstr.concat("&p_edate=");
                            redstr = redstr.concat(selenddate);
                            redstr = redstr.concat("&p_mcode=");
                            redstr = redstr.concat(p_mcode);
                            redstr = redstr.concat("&p_equip_id=");
                            redstr = redstr.concat(seleqt);
                            redstr = redstr.concat("&p_inv=");
                            redstr = redstr.concat(selinterval);
                            redstr = redstr.concat("&p_lane_sel=");
                            redstr = redstr.concat(sellane);
                            redstr = redstr.concat("&p_mtype=");	        	
                            redstr = redstr.concat(measuretype);   	
                            redstr = redstr.concat("&p_dir_id=");
                            redstr = redstr.concat(seldirid);			
                            redstr = redstr.concat("&destype=cache");	
                            //redstr = redstr.concat("&desformat=PDF");			
                            response.sendRedirect(redstr);
                    }
            }
            else if(sel.equals("12")){						
                    selreptype = request.getParameter("RepType");		
                    selea = request.getParameter("SelEaName");
                    selstartdate = request.getParameter("datebox1");
                    selenddate = request.getParameter("datebox2");

                    if(selea==null || selea.equals("")){
                            dataErr=1;
                            %>
                <script>popErrMsg('Please select EMAS Arterial Corridor!', 12)</script>
                    <%
                    }

                    try {
                            date1 = (Date)formatter.parse(selstartdate);
                    } catch (ParseException e) {
                            dataErr = 1;
                    %>
                            <script>popErrMsg('Starting Date error: Please select a date', 12)</script>
                    <%
                    }

                    try {
                            date1 = (Date)formatter.parse(selenddate);
                    } catch (ParseException e) {
                            dataErr = 1;
                    %>
                            <script>popErrMsg('Ending Date error: Please select a date', 12)</script>
                    <%
                    }

                    if(dataErr==0){		
                            cal1.set(Calendar.YEAR,Integer.parseInt(selstartdate.substring(6,10)));
                            cal1.set(Calendar.MONTH,Integer.parseInt(selstartdate.substring(3,5))-1);
                            cal1.set(Calendar.DAY_OF_MONTH,Integer.parseInt(selstartdate.substring(0,2)));

                            cal2.set(Calendar.YEAR,Integer.parseInt(selenddate.substring(6,10)));
                            cal2.set(Calendar.MONTH,Integer.parseInt(selenddate.substring(3,5))-1);	
                            cal2.set(Calendar.DAY_OF_MONTH,Integer.parseInt(selenddate.substring(0,2)));
                            if(cal1.after(cal2)){
                                    dataErr = 1;
                                    %>
                                    <script>popErrMsg('Date selection error: Start Date later than End Date', 24)</script>
                                    <%
                            }
                            cal3=cal1;
                cal3.add(Calendar.DATE,cal1.getActualMaximum(Calendar.DAY_OF_MONTH));
                if(cal3.before(cal2)) 
                {
                    dataErr = 1;
                %>
                    <script>popErrMsg('Error: End Date is more than one month later than Start Date', 24)</script>
                <%
                }
                    }		
                    if(dataErr == 0){
                            //String selDir1=request.getParameter("dir1");
                            //String selDir2=request.getParameter("dir2");
                            String selDir1=request.getParameter("Selsetdir1");
                            String selDir2=request.getParameter("Selsetdir2");

                            String selCamId1="";String selCamId2="";
                            if(selDir1==null){selCamId1="";}
                            else{
                            selCamId1=request.getParameter("SelCamId1");}
                            if(selDir2==null){selCamId2="";}
                            else{			
                            selCamId2=request.getParameter("SelCamId2");}

                            if (selCamId1 == null) {selCamId1="";}
                            if (selCamId2 == null) {selCamId2="";}	

                            String dbid = Key1;
                    String redstr = "";
                    redstr = REPJSPweb;					

                            if (selreptype.equals("P")){
                            redstr = redstr.concat("ea_PeakHrsVol.jsp?");
                            }
                    else{
                            redstr = redstr.concat("ea_DailyVol.jsp?");
                    }
                    redstr = redstr.concat(dbid);
                    redstr = redstr.concat("&p_sdate=");
                    redstr = redstr.concat(selstartdate);
                    redstr = redstr.concat("&p_edate=");
                    redstr = redstr.concat(selenddate);
                    redstr = redstr.concat("&p_rd=");
                    redstr = redstr.concat(selea);
                    redstr = redstr.concat("&p_dir1=");
                    redstr = redstr.concat(selDir1);
                    redstr = redstr.concat("&p_dir2=");
                    redstr = redstr.concat(selDir2);        		
                            redstr = redstr.concat("&p_camera1=");
                    redstr = redstr.concat(selCamId1);
                    redstr = redstr.concat("&p_camera2=");
                    redstr = redstr.concat(selCamId2);        		        		        	
                    redstr = redstr.concat("&destype=cache");
                    response.sendRedirect(redstr);
                    }

            }	
            else if(sel.equals("13")){		
                    selea = request.getParameter("SelEaName");
                    String seldir = request.getParameter("SelDir");
                    selDisplay = request.getParameter("format"); 

                    if(selea==null || selea.equals("")){
                            dataErr=1;
                            %>
                            <script>popErrMsg('Please select EMAS Arterial Corridor!', 13)</script>
                            <%
                    }
                    if(seldir==null || seldir.equals("")){
                            dataErr=1;
                            %>
                            <script>popErrMsg('Please select direction!', 24)</script>
                            <%
                    }
                    selstartdate = request.getParameter("datebox1");
                    selenddate = request.getParameter("datebox2");
                    try {
                            date1 = (Date)formatter.parse(selstartdate);
                            date1 =(Date)formatter.parse(selenddate);
                    } catch (ParseException e) {
                            dataErr = 1;
                    %>
                            <script>popErrMsg('Report Date error: Please select start date and end date', 24)</script>
                    <%
                    }
                    if(dataErr == 0){
                            cal1.set(Calendar.YEAR,Integer.parseInt(selstartdate.substring(6,10)));
                            cal1.set(Calendar.MONTH,Integer.parseInt(selstartdate.substring(3,5))-1);
                            cal1.set(Calendar.DAY_OF_MONTH,Integer.parseInt(selstartdate.substring(0,2)));

                            cal2.set(Calendar.YEAR,Integer.parseInt(selenddate.substring(6,10)));
                            cal2.set(Calendar.MONTH,Integer.parseInt(selenddate.substring(3,5))-1);	
                            cal2.set(Calendar.DAY_OF_MONTH,Integer.parseInt(selenddate.substring(0,2)));
                            if(cal1.after(cal2)){
                                    dataErr = 1;
                                    %>
                                    <script>popErrMsg('Date selection error: Start Date later than End Date', 24)</script>
                                    <%
                            }
                            cal3=cal1;
                cal3.add(Calendar.DATE,cal1.getActualMaximum(Calendar.DAY_OF_MONTH)*2);
                if(cal3.before(cal2)) {
                    dataErr = 1;
                %>
                    <script>popErrMsg('Error: End Date is more than two months later than Start Date', 24)</script>
                <%
                }
                    }
                    if(dataErr == 0){		
                            String redstr ="";
                            if(selDisplay.equals("EXC")){	
                                    redstr = REPJSPweb;
                                    redstr = redstr.concat("EA_LTM_RESP.jsp?");
                                    redstr = redstr.concat(Key1);		
                                    redstr = redstr.concat("&startdate=");
                                    redstr = redstr.concat(selstartdate);
                                    redstr = redstr.concat("&enddate=");
                                    redstr = redstr.concat(selenddate);
                                    redstr = redstr.concat("&corridorname=");
                                    redstr = redstr.concat(selea);
                                    redstr = redstr.concat("&direction=");
                                    redstr = redstr.concat(seldir);
                                    redstr = redstr.concat("&startpoint1=");
                                    redstr = redstr.concat(request.getParameter("start1"));
                                    redstr = redstr.concat("&startpoint2=");
                                    redstr = redstr.concat(request.getParameter("start2"));
                                    redstr = redstr.concat("&startpoint3=");
                                    redstr = redstr.concat(request.getParameter("start3"));
                                    redstr = redstr.concat("&startpoint4=");
                                    redstr = redstr.concat(request.getParameter("start4"));
                                    redstr = redstr.concat("&startpoint5=");
                                    redstr = redstr.concat(request.getParameter("start5"));
                                    redstr = redstr.concat("&endpoint1=");
                                    redstr = redstr.concat(request.getParameter("end1"));
                                    redstr = redstr.concat("&endpoint2=");
                                    redstr = redstr.concat(request.getParameter("end2"));
                                    redstr = redstr.concat("&endpoint3=");
                                    redstr = redstr.concat(request.getParameter("end3"));
                                    redstr = redstr.concat("&endpoint4=");
                                    redstr = redstr.concat(request.getParameter("end4"));
                                    redstr = redstr.concat("&endpoint5=");
                                    redstr = redstr.concat(request.getParameter("end5"));
                                    redstr = redstr.concat("&response1=");
                                    redstr = redstr.concat(request.getParameter("res1"));
                                    redstr = redstr.concat("&response2=");
                                    redstr = redstr.concat(request.getParameter("res2"));
                                    redstr = redstr.concat("&response3=");
                                    redstr = redstr.concat(request.getParameter("res3"));
                                    redstr = redstr.concat("&response4=");
                                    redstr = redstr.concat(request.getParameter("res4"));
                                    redstr = redstr.concat("&response5=");
                                    redstr = redstr.concat(request.getParameter("res5"));
                                    redstr = redstr.concat("&clearance1=");
                                    redstr = redstr.concat(request.getParameter("clr1"));
                                    redstr = redstr.concat("&clearance2=");
                                    redstr = redstr.concat(request.getParameter("clr2"));
                                    redstr = redstr.concat("&clearance3=");
                                    redstr = redstr.concat(request.getParameter("clr3"));
                                    redstr = redstr.concat("&clearance4=");
                                    redstr = redstr.concat(request.getParameter("clr4"));
                                    redstr = redstr.concat("&clearance5=");
                                    redstr = redstr.concat(request.getParameter("res5"));			
                                    redstr = redstr.concat("&destype=cache");	
                            } 
                            else {
                                    redstr = REPORTweb;			
                                    redstr = redstr.concat("?");
                                    redstr = redstr.concat(Key1);
                                    redstr = redstr.concat("&report=EA_LTM_RESP.rdf");			
                                    redstr = redstr.concat("&startdate=");
                                    redstr = redstr.concat(selstartdate);
                                    redstr = redstr.concat("&enddate=");
                                    redstr = redstr.concat(selenddate);
                                    redstr = redstr.concat("&corridorname=");
                                    redstr = redstr.concat(selea);
                                    redstr = redstr.concat("&direction=");
                                    redstr = redstr.concat(seldir);
                                    redstr = redstr.concat("&startpoint1=");
                                    redstr = redstr.concat(request.getParameter("start1"));
                                    redstr = redstr.concat("&startpoint2=");
                                    redstr = redstr.concat(request.getParameter("start2"));
                                    redstr = redstr.concat("&startpoint3=");
                                    redstr = redstr.concat(request.getParameter("start3"));
                                    redstr = redstr.concat("&startpoint4=");
                                    redstr = redstr.concat(request.getParameter("start4"));
                                    redstr = redstr.concat("&startpoint5=");
                                    redstr = redstr.concat(request.getParameter("start5"));
                                    redstr = redstr.concat("&endpoint1=");
                                    redstr = redstr.concat(request.getParameter("end1"));
                                    redstr = redstr.concat("&endpoint2=");
                                    redstr = redstr.concat(request.getParameter("end2"));
                                    redstr = redstr.concat("&endpoint3=");
                                    redstr = redstr.concat(request.getParameter("end3"));
                                    redstr = redstr.concat("&endpoint4=");
                                    redstr = redstr.concat(request.getParameter("end4"));
                                    redstr = redstr.concat("&endpoint5=");
                                    redstr = redstr.concat(request.getParameter("end5"));
                                    redstr = redstr.concat("&response1=");
                                    redstr = redstr.concat(request.getParameter("res1"));
                                    redstr = redstr.concat("&response2=");
                                    redstr = redstr.concat(request.getParameter("res2"));
                                    redstr = redstr.concat("&response3=");
                                    redstr = redstr.concat(request.getParameter("res3"));
                                    redstr = redstr.concat("&response4=");
                                    redstr = redstr.concat(request.getParameter("res4"));
                                    redstr = redstr.concat("&response5=");
                                    redstr = redstr.concat(request.getParameter("res5"));
                                    redstr = redstr.concat("&clearance1=");
                                    redstr = redstr.concat(request.getParameter("clr1"));
                                    redstr = redstr.concat("&clearance2=");
                                    redstr = redstr.concat(request.getParameter("clr2"));
                                    redstr = redstr.concat("&clearance3=");
                                    redstr = redstr.concat(request.getParameter("clr3"));
                                    redstr = redstr.concat("&clearance4=");
                                    redstr = redstr.concat(request.getParameter("clr4"));
                                    redstr = redstr.concat("&clearance5=");
                                    redstr = redstr.concat(request.getParameter("res5"));			
                                    redstr = redstr.concat("&destype=cache");	
                                    redstr = redstr.concat("&desformat=");
                                    redstr = redstr.concat(selDisplay);
                            }	
                            response.sendRedirect(redstr);		
                    }
            }	
            else if(sel.equals("14")){		
                    selstartdate = request.getParameter("datebox1");
                    selenddate = request.getParameter("datebox2");
                    selDisplay = request.getParameter("format");
                    try {
                            date1 = (Date)formatter.parse(selstartdate);
                            date1 =(Date)formatter.parse(selenddate);
                    } catch (ParseException e) {
                            dataErr = 1;
                    %>
                            <script>popErrMsg('Report Date error: Please select start date and end date', 24)</script>
                    <%
                    }
                    if(dataErr == 0){
                            cal1.set(Calendar.YEAR,Integer.parseInt(selstartdate.substring(6,10)));
                            cal1.set(Calendar.MONTH,Integer.parseInt(selstartdate.substring(3,5))-1);
                            cal1.set(Calendar.DAY_OF_MONTH,Integer.parseInt(selstartdate.substring(0,2)));

                            cal2.set(Calendar.YEAR,Integer.parseInt(selenddate.substring(6,10)));
                            cal2.set(Calendar.MONTH,Integer.parseInt(selenddate.substring(3,5))-1);	
                            cal2.set(Calendar.DAY_OF_MONTH,Integer.parseInt(selenddate.substring(0,2)));
                            if(cal1.after(cal2)){
                                    dataErr = 1;
                                    %>
                                    <script>popErrMsg('Date selection error: Start Date later than End Date', 24)</script>
                                    <%
                            }
                            cal3=cal1;
                cal3.add(Calendar.DATE,cal1.getActualMaximum(Calendar.DAY_OF_MONTH)*2);
                if(cal3.before(cal2)) {
                    dataErr = 1;
                %>
                    <script>popErrMsg('Error: End Date is more than two months later than Start Date', 24)</script>
                <%
                }
                    }
                    if(dataErr == 0){
                            selea = request.getParameter("SelRoad");
                            String redstr ="";
                            if(selDisplay.equals("EXC")){
                                    redstr = REPJSPweb;
                                    redstr = redstr.concat("EA_LTM_Overall_PFM.jsp?");
                                    redstr = redstr.concat(Key1);	
                                    redstr = redstr.concat("&startdate=");
                                    redstr = redstr.concat(selstartdate);
                                    redstr = redstr.concat("&enddate=");
                                    redstr = redstr.concat(selenddate);
                                    redstr = redstr.concat("&corridorname=");
                                    redstr = redstr.concat(selea);					
                                    redstr = redstr.concat("&destype=cache");	
                            }
                            else 	
                            {
                                    redstr = REPORTweb;			
                                    redstr = redstr.concat("?");
                                    redstr = redstr.concat(Key1);
                                    redstr = redstr.concat("&report=EA_LTM_Overall_PFM.rdf");			
                                    redstr = redstr.concat("&startdate=");
                                    redstr = redstr.concat(selstartdate);
                                    redstr = redstr.concat("&enddate=");
                                    redstr = redstr.concat(selenddate);
                                    redstr = redstr.concat("&corridorname=");
                                    redstr = redstr.concat(selea);					
                                    redstr = redstr.concat("&destype=cache");	
                                    redstr = redstr.concat("&desformat=");
                                    redstr = redstr.concat(selDisplay);
                            }	
                            response.sendRedirect(redstr);			
                    }
            }	
            else if(sel.equals("15")){		
                    String selarea = request.getParameter("SelArea");
                    String selloc = request.getParameter("SelLoc");
                    selDisplay = "PDF";
                    if(selarea==null || selarea.equals("")){
                            dataErr=1;
                            %>
                            <script>popErrMsg('Please select area!', 15)</script>
                            <%
                    }
                    if(selloc==null || selloc.equals("")){
                            dataErr=1;
                            %>
                            <script>popErrMsg('Please select carpark location!', 15)</script>
                            <%
                    }
                    selstartdate = request.getParameter("datebox1");
                    selenddate = request.getParameter("datebox2");
                    try {
                            date1 = (Date)formatter.parse(selstartdate);
                            date1 =(Date)formatter.parse(selenddate);
                    } catch (ParseException e) {
                            dataErr = 1;
                    %>
                            <script>popErrMsg('Report Date error: Please select start date and end date', 24)</script>
                    <%
                    }
                    if(dataErr == 0){
                            cal1.set(Calendar.YEAR,Integer.parseInt(selstartdate.substring(6,10),10));
                            cal1.set(Calendar.MONTH,Integer.parseInt(selstartdate.substring(3,5),10)-1);
                            cal1.set(Calendar.DAY_OF_MONTH,Integer.parseInt(selstartdate.substring(0,2),10));

                            cal2.set(Calendar.YEAR,Integer.parseInt(selenddate.substring(6,10),10));
                            cal2.set(Calendar.MONTH,Integer.parseInt(selenddate.substring(3,5),10)-1);	
                            cal2.set(Calendar.DAY_OF_MONTH,Integer.parseInt(selenddate.substring(0,2),10));
                            if(cal1.after(cal2)){
                                    dataErr = 1;
                                    %>
                                    <script>popErrMsg('Date selection error: Start Date later than End Date', 24)</script>
                                    <%
                            }
                            cal3=cal1;
                cal3.add(Calendar.DATE,cal1.getActualMaximum(Calendar.DAY_OF_MONTH)*2);
                if(cal3.before(cal2)) {
                    dataErr = 1;
                %>
                    <script>popErrMsg('Error: End Date is more than two months later than Start Date', 24)</script>
                <%
                }
                    }
                    if(dataErr == 0){			
                            String reptype = request.getParameter("RepType");
                            String interval = request.getParameter("Interval");
                            String dataAva = request.getParameter("TypeAva");
                            String dataOcc = request.getParameter("TypeOcc");
                            String datatype = "";
                            if(dataOcc != null && dataOcc.equals("1") && dataAva != null && dataAva.equals("1"))
                            {
                                    datatype = "all";
                            }
                            else if(dataOcc != null && dataOcc.equals("1"))
                            {
                                    datatype = "occ";
                            }
                            else if(dataAva != null && dataAva.equals("1"))
                            {
                                    datatype = "ava";
                            }

                            String redstr="";
                            if(reptype.equals("1"))
                            {
                                    redstr = REPJSPweb;
                                    redstr = redstr.concat("EA_PGS.jsp?");
                                    redstr = redstr.concat(Key1);
                                    redstr = redstr.concat("&startdate=");
                                    redstr = redstr.concat(selstartdate);
                                    redstr = redstr.concat("&enddate=");
                                    redstr = redstr.concat(selenddate);
                                    redstr = redstr.concat("&area=");
                                    redstr = redstr.concat(selarea);	
                                    redstr = redstr.concat("&calculation=");
                                    redstr = redstr.concat(datatype);
                                    redstr = redstr.concat("&interval=");
                                    redstr = redstr.concat(interval);
                                    redstr = redstr.concat("&equipcode=");
                                    redstr = redstr.concat(selloc);
                                    redstr = redstr.concat("&destype=cache");
                            }
                            else
                            {
                                    redstr = REPORTweb;			
                                    redstr = redstr.concat("?");
                                    redstr = redstr.concat(Key1);
                                    redstr = redstr.concat("&report=EA_PGS.rdf");	
                                    redstr = redstr.concat("&startdate=");
                                    redstr = redstr.concat(selstartdate);
                                    redstr = redstr.concat("&enddate=");
                                    redstr = redstr.concat(selenddate);
                                    redstr = redstr.concat("&area=");
                                    redstr = redstr.concat(selarea);	
                                    redstr = redstr.concat("&calculation=");
                                    redstr = redstr.concat(datatype);
                                    redstr = redstr.concat("&interval=");
                                    redstr = redstr.concat(interval);
                                    redstr = redstr.concat("&equipcode=");
                                    redstr = redstr.concat(selloc);
                                    redstr = redstr.concat("&destype=cache");	
                                    redstr = redstr.concat("&desformat=");
                                    redstr = redstr.concat(selDisplay);
                            }

                            //redstr = redstr.concat("&username=");
                            //redstr = redstr.concat(userName);

                                    response.sendRedirect(redstr);			
                    }
            }
    %>


    </BODY>
</HTML>




