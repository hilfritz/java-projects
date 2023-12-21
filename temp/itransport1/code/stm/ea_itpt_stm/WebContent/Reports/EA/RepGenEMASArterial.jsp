<%-- 
    Document    : RepGenEMASArterial.jsp
    Created     : Feb 8, 2012, 10:46:05 AM
    Author      : Harvy Torres
    Description : Dispatching the EMAS Arterial Report Page
    History     : 

    Date           User        Comments
    15.05.2012      HT         Modified. 
    25.05.2012      HT         Selection 5 was removed as Status Change Log 
                                is duplicate with report Command Operator Log
--%>

<%@ include file="../../websession.jsp"%>

<html>
    
    <head>
        <meta HTTP-EQUIV="REFRESH" CONTENT="NO-CACHE" >
        <title>Dispatch EMAS Arterial Page</title>
        <base target="main">
    </head>

    <%@ include file="../../webaddress.jsp"%>


    <body>
        <%
                String SetKey = null;

                try{
                    SetKey = (request.getParameter("SetKey") == null) ? Key1 : request.getParameter("SetKey");
                }catch(Exception ex){
                    SetKey = Key1;
                }
                
                String getSel = request.getParameter("Sel");
				String token = (request.getParameter("token") == null) ? "00001" : request.getParameter("token");

                if(getSel.equals("1")){

                    String selstartdate="";
                    String selenddate="";

                    SimpleDateFormat simpleDate = new SimpleDateFormat("yyyyMMdd");

                    Calendar startCal = null;
                    Calendar currentCal = Calendar.getInstance();

                    currentCal.set(currentCal.get(Calendar.YEAR),currentCal.get(Calendar.MONTH), currentCal.get(Calendar.DAY_OF_MONTH));

                    if (request.getParameter("DateType").equals("YearMon"))
                    {
                        startCal = Calendar.getInstance();
                        startCal.set(Integer.parseInt(request.getParameter("SelYear")),Integer.parseInt(request.getParameter("SelMonth"))-1,1,0,0);
                        if(startCal.after(currentCal)){
                            return;
                        }
                        selstartdate = simpleDate.format(startCal.getTime());
                        startCal.add(Calendar.MONTH,1);
                        selenddate = simpleDate.format(startCal.getTime());			
                    }
                    else
                    {
                        startCal = Calendar.getInstance();
                        int mIndex = request.getParameter("SelWeek").indexOf("-");
                        int mDate = Integer.parseInt(request.getParameter("SelWeek").substring(0,mIndex));
                        startCal.set(Calendar.DAY_OF_MONTH,mDate);
                        startCal.set(Calendar.HOUR,0);
                        startCal.set(Calendar.MINUTE,0);
                        if(startCal.after(currentCal)){
                            return;
                        }
                        selstartdate = simpleDate.format(startCal.getTime());
                        mDate = Integer.parseInt(request.getParameter("SelWeek").substring(mIndex+1));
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

                    String redstr = REPJSPweb;
                    redstr = redstr.concat("ISM_EA_ELS_OtherInfo.jsp?");
                    redstr = redstr.concat(SetKey);
                    redstr = redstr.concat("&p_selectedroad=");
                    redstr = redstr.concat(request.getParameter("SelEA"));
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
					redstr = redstr.concat("&token="); 
					redstr = redstr.concat(token); 
                    response.sendRedirect(redstr);

                }
                else if(getSel.equals("2")){

                    if(!request.getParameter("DisplayType").equals("CSV")){

                        String redstr = REPORTweb;	
                        redstr = redstr.concat("?");
                        redstr = redstr.concat(SetKey);
                        redstr = redstr.concat("&report=ISM_EA_TowingServices.rdf");
                        redstr = redstr.concat("&p_selecteddate=");
                        redstr = redstr.concat(request.getParameter("datebox1"));
                        redstr = redstr.concat("&destype=cache");

                        redstr = redstr.concat("&desformat=");
                        redstr = redstr.concat(request.getParameter("DisplayType"));
						//redstr = redstr.concat("&token="); 
						//redstr = redstr.concat(token);
                        response.sendRedirect(redstr);

                    }else{

                        String redstrJSP = REPJSPweb;
                        redstrJSP = redstrJSP.concat("ISM_EA_TowingServices.jsp?");
                        redstrJSP = redstrJSP.concat(SetKey);
                        redstrJSP = redstrJSP.concat("&p_selecteddate=");
                        redstrJSP = redstrJSP.concat(request.getParameter("datebox1"));
                        redstrJSP = redstrJSP.concat("&destype=cache");
						redstrJSP = redstrJSP.concat("&token="); 
						redstrJSP = redstrJSP.concat(token);
                        response.sendRedirect(redstrJSP);
                    }

                }
                else if(getSel.equals("3")){

                        if(!request.getParameter("DisplayType").equals("CSV")){

                            String redstr = REPORTweb;		
                            redstr = redstr.concat("?");
                            redstr = redstr.concat(SetKey);
                            redstr = redstr.concat("&report=ISM_EA_OperationsReport.rdf");		
                            redstr = redstr.concat("&reportmonth=");
                            redstr = redstr.concat(request.getParameter("SelYear"));
                            redstr = redstr.concat(request.getParameter("SelMonth"));
                            redstr = redstr.concat("&corridorname=");
                            redstr = redstr.concat(request.getParameter("SelEa"));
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
                            redstr = redstr.concat(request.getParameter("DisplayType"));
							//redstr = redstr.concat("&token="); 
							//redstr = redstr.concat(token);
                            response.sendRedirect(redstr);

                        }else{

                            String redstrJSP = REPJSPweb;
                            redstrJSP = redstrJSP.concat("ISM_EA_OperationsReport.jsp?");
                            redstrJSP = redstrJSP.concat(SetKey);
                            redstrJSP = redstrJSP.concat("&reportmonth=");
                            redstrJSP = redstrJSP.concat(request.getParameter("SelYear"));
                            redstrJSP = redstrJSP.concat(request.getParameter("SelMonth"));
                            redstrJSP = redstrJSP.concat("&corridorname=");
                            redstrJSP = redstrJSP.concat(request.getParameter("SelEa"));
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
							redstrJSP = redstrJSP.concat("&token="); 
							redstrJSP = redstrJSP.concat(token);
                            response.sendRedirect(redstrJSP);
                        }

                }	
                else if(getSel.equals("4")){

                        String redstr = REPJSPweb;		
                        redstr = redstr.concat("ISM_EA_LateResponseCases.jsp?");
                        redstr = redstr.concat(SetKey);
                        redstr = redstr.concat("&reportmonth=");
                        redstr = redstr.concat(request.getParameter("SelYear"));
                        redstr = redstr.concat(request.getParameter("SelMonth"));
                        redstr = redstr.concat("&corridorname=");
                        redstr = redstr.concat(request.getParameter("SelEa"));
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
						redstr = redstr.concat("&token="); 
						redstr = redstr.concat(token);						
                        response.sendRedirect(redstr);		

                }
                else if(getSel.equals("6")){

                    String redstr = REPORTweb;		
                    redstr = redstr.concat("?");
                    redstr = redstr.concat(SetKey);
                    redstr = redstr.concat("&report=ISM_EA_Overall_Per_Reco_Crew.rdf");
                    redstr = redstr.concat("&p_selectedyear=");
                    redstr = redstr.concat(request.getParameter("SelYear"));
                    redstr = redstr.concat(request.getParameter("SelMonth"));
                    redstr = redstr.concat("&p_clearance=");
                    redstr = redstr.concat(request.getParameter("clr"));
                    redstr = redstr.concat("&p_response=");
                    redstr = redstr.concat(request.getParameter("res"));			
                    redstr = redstr.concat("&destype=cache");

                    if(request.getParameter("DisplayType").equals("CSV"))
                            redstr = redstr.concat("&desformat=delimiteddata");
                    else{
                            redstr = redstr.concat("&desformat=");
                            redstr = redstr.concat(request.getParameter("DisplayType"));
                    }
					//redstr = redstr.concat("&token="); 
					//redstr = redstr.concat(token);
                    response.sendRedirect(redstr);

                }
                else if(getSel.equals("7")){

                    String redstr = REPORTweb;				
                    redstr = redstr.concat("?");
                    redstr = redstr.concat(SetKey);
                    redstr = redstr.concat("&report=ISM_EA_NoOfBreakdownVeh.rdf");
                    redstr = redstr.concat("&p_selectedyear=");
                    redstr = redstr.concat(request.getParameter("SelYear"));
                    redstr = redstr.concat(request.getParameter("SelMonth"));
                    redstr = redstr.concat("&p_corridorname=");
                    redstr = redstr.concat(request.getParameter("SelEA"));
                    redstr = redstr.concat("&p_type=");
                    redstr = redstr.concat(request.getParameter("SelType"));			
                    redstr = redstr.concat("&destype=cache");

                    if(request.getParameter("DisplayType").equals("CSV"))
                            redstr = redstr.concat("&desformat=delimiteddata");
                    else{
                            redstr = redstr.concat("&desformat=");
                            redstr = redstr.concat(request.getParameter("DisplayType"));
                    }	
					//redstr = redstr.concat("&token="); 
					//redstr = redstr.concat(token);
                    response.sendRedirect(redstr);	

                }		
                else if(getSel.equals("8")){

                    String redstr = REPJSPweb;        	        	    	
                    redstr = redstr.concat("ISM_EA_ACC_BKDW_MONTHLY.jsp?");
                    redstr = redstr.concat(SetKey);
                    redstr = redstr.concat("&time1=");
                    redstr = redstr.concat(request.getParameter("datebox1"));
                    redstr = redstr.concat("&time2=");
                    redstr = redstr.concat(request.getParameter("datebox2"));
                    redstr = redstr.concat("&p_selectedroad=");
                    redstr = redstr.concat(request.getParameter("SelEA"));        		
                    redstr = redstr.concat("&destype=cache");
					redstr = redstr.concat("&token="); 
					redstr = redstr.concat(token);
                    response.sendRedirect(redstr);

                }	
                else if(getSel.equals("9")){

                    String redstr = null;

                    if(!request.getParameter("DisplayType").equals("CSV")){

                        redstr = REPORTweb;			
                        redstr = redstr.concat("?");
                        redstr = redstr.concat(SetKey);

                        if(request.getParameter("SelType").equals("1")){
                                redstr = redstr.concat("&report=ISM_EA_Operator_Cmd_Log_All_1.rdf");	
                        }
                        else if(request.getParameter("SelType").equals("2")){
                                redstr = redstr.concat("&report=ISM_emas2152_zcha.rdf");
                        }
                        else if(request.getParameter("SelType").equals("3")){
                                redstr = redstr.concat("&report=ISM_EA_Operator_Cmd_Log_Eqt.rdf");
                        }
                        else if(request.getParameter("SelType").equals("4")){
                                redstr = redstr.concat("&report=ISM_EA_Operator_Cmd_Log_IR.rdf");
                        }
                        else if(request.getParameter("SelType").equals("5")){
                                redstr = redstr.concat("&report=ISM_EA_Operator_Cmd_Log_PP.rdf");
                        }
                        else if(request.getParameter("SelType").equals("6")){
                                redstr = redstr.concat("&report=ISM_EA_Operator_Cmd_Log_IP.rdf");
                        }

                        redstr = redstr.concat("&desformat=");
                        redstr = redstr.concat(request.getParameter("DisplayType"));

                    }else{

                        redstr = REPJSPweb;

                        if(request.getParameter("SelType").equals("1")){
                                redstr = redstr.concat("ISM_EA_Operator_Cmd_Log_All.jsp?");	
                        }
                        else if(request.getParameter("SelType").equals("2")){
                                redstr = redstr.concat("ISM_EA_Operator_Cmd_Log_Sys.jsp?");
                        }
                        else if(request.getParameter("SelType").equals("3")){
                                redstr = redstr.concat("ISM_EA_Operator_Cmd_Log_Eqt.jsp?");
                        }
                        else if(request.getParameter("SelType").equals("4")){
                                redstr = redstr.concat("ISM_EA_Operator_Cmd_Log_IR.jsp?");
                        }
                        else if(request.getParameter("SelType").equals("5")){
                                redstr = redstr.concat("ISM_EA_Operator_Cmd_Log_PP.jsp?");
                        }
                        else if(request.getParameter("SelType").equals("6")){
                                redstr = redstr.concat("ISM_EA_Operator_Cmd_Log_IP.jsp?");
                        }

                        redstr = redstr.concat(SetKey);

                    }

                    redstr = redstr.concat("&time1=");
                    redstr = redstr.concat(request.getParameter("datebox1"));
                    redstr = redstr.concat(" ");
                    redstr = redstr.concat(request.getParameter("StartHr"));
                    redstr = redstr.concat(request.getParameter("StartMi"));
                    redstr = redstr.concat("&time2=");
                    redstr = redstr.concat(request.getParameter("datebox2"));
                    redstr = redstr.concat(" ");
                    redstr = redstr.concat(request.getParameter("EndHr"));
                    redstr = redstr.concat(request.getParameter("EndMi"));
                    redstr = redstr.concat("&destype=cache");
					redstr = redstr.concat("&token="); 
					redstr = redstr.concat(token);
                    response.sendRedirect(redstr);

                }
                else if(getSel.equals("10")){

                    String redstr = null;

                    if(!request.getParameter("DisplayType").equals("CSV")){
                        redstr = REPORTweb;			
                        redstr = redstr.concat("?");
                        redstr = redstr.concat(SetKey);
                        redstr = redstr.concat("&report=ISM_EA_Histories_ELS_Log.rdf");
                        redstr = redstr.concat("&desformat=");
                        redstr = redstr.concat(request.getParameter("DisplayType"));					
                    }else{
                        redstr = REPJSPweb;
                        redstr = redstr.concat("ISM_EA_Histories_ELS_Log.jsp?");
                        redstr = redstr.concat(SetKey);
                    }	

                    redstr = redstr.concat("&p_sdate=");
                    redstr = redstr.concat(request.getParameter("datebox1")+" "+request.getParameter("StartHr")+":"+request.getParameter("StartMi"));
                    redstr = redstr.concat("&p_edate=");
                    redstr = redstr.concat(request.getParameter("datebox2")+" "+request.getParameter("EndHr")+":"+request.getParameter("EndMi"));
                    redstr = redstr.concat("&p_event_type=");
                    redstr = redstr.concat(request.getParameter("SelType"));
                    redstr = redstr.concat("&destype=cache");
					redstr = redstr.concat("&token="); 
					redstr = redstr.concat(token);
                    response.sendRedirect(redstr);

                }	
                else if(getSel.equals("11")){

                    String p_mcode;
                    String selMTS1, selMTS2, selMTS3, selMTS4;
                    String selMTS7, selMTS8, selMTS9, selMTS10, selMTS11;

                    selMTS1 = request.getParameter("PMCODE1");
                    selMTS2 = request.getParameter("PMCODE2");
                    selMTS3 = request.getParameter("PMCODE3");
                    selMTS4 = request.getParameter("PMCODE4");
                    selMTS7 = request.getParameter("PMCODE7");
                    selMTS8 = request.getParameter("PMCODE8");
                    selMTS9 = request.getParameter("PMCODE9");
                    selMTS10 = request.getParameter("PMCODE10");
                    selMTS11 = request.getParameter("PMCODE11");

                    if(selMTS1 == null)	selMTS1 = "0";
                    if(selMTS2 == null)	selMTS2 = "0";
                    if(selMTS3 == null)	selMTS3 = "0";
                    if(selMTS4 == null)	selMTS4 = "0";
                    if(selMTS7 == null)	selMTS7 = "0";
                    if(selMTS8 == null)	selMTS8 = "0";
                    if(selMTS9 == null)	selMTS9 = "0";
                    if(selMTS10 == null) selMTS10 = "0";
                    if(selMTS11 == null) selMTS11 = "0";

                    p_mcode = selMTS1.concat(selMTS2);
                    p_mcode = p_mcode.concat(selMTS3);
                    p_mcode = p_mcode.concat(selMTS4);
                    p_mcode = p_mcode.concat(selMTS7);
                    p_mcode = p_mcode.concat(selMTS8);
                    p_mcode = p_mcode.concat(selMTS9);
                    p_mcode = p_mcode.concat(selMTS10);
                    p_mcode = p_mcode.concat(selMTS11);

                    if(p_mcode.equals("000000000")){
                        return;
                    }

                    String redstr = REPJSPweb;			
                    redstr = redstr.concat("ISM_EA_Traffic_Measures_Curves.jsp?");
                    redstr = redstr.concat(SetKey);			
                    redstr = redstr.concat("&p_road=");
                    redstr = redstr.concat(request.getParameter("SelEaName"));
                    redstr = redstr.concat("&p_sdate=");
                    redstr = redstr.concat(request.getParameter("datebox1"));
                    redstr = redstr.concat("&p_edate=");
                    redstr = redstr.concat(request.getParameter("datebox2"));
                    redstr = redstr.concat("&p_mcode=");
                    redstr = redstr.concat(p_mcode);
                    redstr = redstr.concat("&p_equip_id=");
                    redstr = redstr.concat(request.getParameter("SelEqt"));
                    redstr = redstr.concat("&p_inv=");
                    redstr = redstr.concat(request.getParameter("SelInterval"));
                    redstr = redstr.concat("&p_lane_sel=");
                    redstr = redstr.concat(request.getParameter("SelLane"));
                    redstr = redstr.concat("&p_mtype=");	        	
                    redstr = redstr.concat(request.getParameter("SelIntervalType"));   	
                    redstr = redstr.concat("&p_dir_id=");
                    redstr = redstr.concat(request.getParameter("SelDir"));			
                    redstr = redstr.concat("&destype=cache");
					redstr = redstr.concat("&token="); 
					redstr = redstr.concat(token);
                    response.sendRedirect(redstr);
                }
                else if(getSel.equals("12")){	

                    String redstr = REPJSPweb;

                    if (request.getParameter("RepType").equals("P")){
                            redstr = redstr.concat("ISM_EA_PeakHrsVol.jsp?");
                            }
                    else{
                            redstr = redstr.concat("ISM_EA_DailyVol.jsp?");
                    }
                    redstr = redstr.concat(SetKey);
                    redstr = redstr.concat("&p_sdate=");
                    redstr = redstr.concat(request.getParameter("datebox1"));
                    redstr = redstr.concat("&p_edate=");
                    redstr = redstr.concat(request.getParameter("datebox2"));
                    redstr = redstr.concat("&p_rd=");
                    redstr = redstr.concat(request.getParameter("SelEaName"));
                    redstr = redstr.concat("&p_dir1=");
                    redstr = redstr.concat(request.getParameter("Selsetdir1"));
                    redstr = redstr.concat("&p_dir2=");
                    redstr = redstr.concat(request.getParameter("Selsetdir2"));        		
                    redstr = redstr.concat("&p_camera1=");
                    redstr = redstr.concat(request.getParameter("SelCamId1"));
                    redstr = redstr.concat("&p_camera2=");
                    redstr = redstr.concat(request.getParameter("SelCamId2"));        		        		        	
                    redstr = redstr.concat("&destype=cache");
					redstr = redstr.concat("&token="); 
					redstr = redstr.concat(token);
                    response.sendRedirect(redstr);

                }	
                else if(getSel.equals("13")){	

                    String redstr = null;

                    if(request.getParameter("format").equals("EXC")){	
                            redstr = REPJSPweb;
                            redstr = redstr.concat("ISM_EA_LTM_RESP.jsp?");
                            redstr = redstr.concat(SetKey);		

                    } 
                    else {
                            redstr = REPORTweb;			
                            redstr = redstr.concat("?");
                            redstr = redstr.concat(SetKey);
                            redstr = redstr.concat("&report=ISM_EA_LTM_RESP.rdf");			
                            redstr = redstr.concat("&desformat=");
                            redstr = redstr.concat(request.getParameter("format"));
                    }	

                    redstr = redstr.concat("&startdate=");
                    redstr = redstr.concat(request.getParameter("datebox1"));
                    redstr = redstr.concat("&enddate=");
                    redstr = redstr.concat(request.getParameter("datebox2"));
                    redstr = redstr.concat("&corridorname=");
                    redstr = redstr.concat(request.getParameter("SelEaName"));
                    redstr = redstr.concat("&direction=");
                    redstr = redstr.concat(request.getParameter("SelDir"));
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
					redstr = redstr.concat("&token="); 
					redstr = redstr.concat(token);
                    response.sendRedirect(redstr);	

                } else if(getSel.equals("14")){		

                    String redstr = null;

                    if(request.getParameter("format").equals("EXC")){
                        redstr = REPJSPweb;
                        redstr = redstr.concat("ISM_EA_LTM_Overall_PFM.jsp?");
                        redstr = redstr.concat(SetKey);					
                        redstr = redstr.concat("&destype=cache");	
                    }
                    else 	
                    {
                        redstr = REPORTweb;			
                        redstr = redstr.concat("?");
                        redstr = redstr.concat(SetKey);
                        redstr = redstr.concat("&report=ISM_EA_LTM_Overall_PFM.rdf");			
                        redstr = redstr.concat("&desformat=");
                        redstr = redstr.concat(request.getParameter("format"));
                    }	

                    redstr = redstr.concat("&startdate=");
                    redstr = redstr.concat(request.getParameter("datebox1"));
                    redstr = redstr.concat("&enddate=");
                    redstr = redstr.concat(request.getParameter("datebox2"));
                    redstr = redstr.concat("&corridorname=");
                    redstr = redstr.concat(request.getParameter("SelRoad"));					
                    redstr = redstr.concat("&destype=cache");	
					redstr = redstr.concat("&token="); 
					redstr = redstr.concat(token);
                    response.sendRedirect(redstr);

                } else if(getSel.equals("15")){	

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

                    String redstr = null;

                    if(request.getParameter("RepType").equals("1"))
                    {
                            redstr = REPJSPweb;
                            redstr = redstr.concat("ISM_EA_PGS.jsp?");
                            redstr = redstr.concat(SetKey);
                    }
                    else
                    {
                        redstr = REPORTweb;			
                        redstr = redstr.concat("?");
                        redstr = redstr.concat(SetKey);
                        redstr = redstr.concat("&report=ISM_EA_PGS.rdf");	
                        redstr = redstr.concat("&desformat=PDF");
                    }

                    redstr = redstr.concat("&startdate=");
                    redstr = redstr.concat(request.getParameter("datebox1"));
                    redstr = redstr.concat("&enddate=");
                    redstr = redstr.concat(request.getParameter("datebox2"));
                    redstr = redstr.concat("&area=");
                    redstr = redstr.concat(request.getParameter("SelArea"));	
                    redstr = redstr.concat("&calculation=");
                    redstr = redstr.concat(datatype);
                    redstr = redstr.concat("&interval=");
                    redstr = redstr.concat(request.getParameter("Interval"));
                    redstr = redstr.concat("&equipcode=");
                    redstr = redstr.concat(request.getParameter("SelLoc"));
                    redstr = redstr.concat("&destype=cache");
					redstr = redstr.concat("&token="); 
					redstr = redstr.concat(token);
                    response.sendRedirect(redstr);	
                }
        %>
    </body>
    
</html>


                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           