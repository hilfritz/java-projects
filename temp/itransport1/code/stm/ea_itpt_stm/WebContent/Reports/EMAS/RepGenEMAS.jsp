<%-- 
    Document    : RepGenEMAS.jsp
    Created     : Feb 8, 2012, 10:46:05 AM
    Author      : Harvy Torres
    Description : Dispatching the EMAS Report Page
    History     : 

    Date           User        Comments
    22.05.2012      HT         Modified. 
--%>

<%@ include file="../../websession.jsp"%>

<html>
    
    <head>
        <meta HTTP-EQUIV="PRAGMA" CONTENT="NO-CACHE">
        <title>Dispatch EMAS Page</title>
        <base target="main">
        <%@ include file="../../webaddress.jsp"%>
    </head>

    <body>
        
        <%
            String SetKey = null;
			String token = (request.getParameter("token") == null) ? "00001" : request.getParameter("token");
            
            try{
                SetKey = (request.getParameter("SetKey") == null) ? Key1 : request.getParameter("SetKey");
            }catch(Exception ex){
                SetKey = Key1;
            }
            
            String selewy = "", selstartdate, selenddate, EqtType;

            String selMTS1, selMTS2, selMTS3, selMTS4, selMTS5;
            String selMTS6, selMTS7, selMTS8, selMTS9, selMTS10, selMTS11;

            SimpleDateFormat simpleDate = new SimpleDateFormat("yyyyMMdd");

            String getSel = request.getParameter("Sel");

            if(getSel.equals("1"))
            {
                
                Calendar startCal = null, lastwk = null;
                
                Calendar currentCal = Calendar.getInstance();
                
                currentCal.set(currentCal.get(Calendar.YEAR),currentCal.get(Calendar.MONTH),currentCal.get(Calendar.DAY_OF_MONTH)); 
                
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
                    lastwk = Calendar.getInstance();
                    int maxdays = lastwk.getActualMaximum(Calendar.DAY_OF_MONTH);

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
                    if (mDate==maxdays)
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
                redstr = redstr.concat("ISM_EMAS_ELS_OtherInfo.jsp?");
                redstr = redstr.concat(SetKey);
                redstr = redstr.concat("&p_selectedroad=");
                redstr = redstr.concat(request.getParameter("SelExpWay"));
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
                redstr = redstr.concat("&requestor=");
                redstr = redstr.concat(request.getParameter("stmRequestor"));
                redstr = redstr.concat("&destype=cache");
				redstr = redstr.concat("&token="); 
				redstr = redstr.concat(token);
                response.sendRedirect(redstr);
                  
            }
            else if(getSel.equals("2")){
      
                    String redstr = null;
                    
                    if(!request.getParameter("DisplayType").equals("CSV")){

                        redstr = REPORTweb;			
                        redstr = redstr.concat("?");
                        redstr = redstr.concat(SetKey);
                        redstr = redstr.concat("&report=ISM_EMAS_TowingServices.rdf");
                        redstr = redstr.concat("&desformat=");
                        redstr = redstr.concat(request.getParameter("DisplayType"));
                        
                    }else{

                        redstr = REPJSPweb;
                        redstr = redstr.concat("ISM_EMAS_TowingServices.jsp?");
                        redstr = redstr.concat(SetKey);
                        
                    }
                    
                    redstr = redstr.concat("&p_selecteddate=");
                    redstr = redstr.concat(request.getParameter("datebox1"));
                    redstr = redstr.concat("&requestor=");
                    redstr = redstr.concat(request.getParameter("stmRequestor"));
                    redstr = redstr.concat("&destype=cache");
					redstr = redstr.concat("&token="); 
					redstr = redstr.concat(token);
                    response.sendRedirect(redstr);
                    
            }
            else if(getSel.equals("3")){
                
                String redstr = null;	
                
                if(!request.getParameter("DisplayType").equals("CSV")){
                    redstr = REPORTweb;		
                    redstr = redstr.concat("?");
                    redstr = redstr.concat(SetKey);
                    redstr = redstr.concat("&report=ISM_EMAS_OperationsReport.rdf");		
                    redstr = redstr.concat("&desformat=");
                    redstr = redstr.concat(request.getParameter("DisplayType"));
                }else{
                    redstr = REPJSPweb;
                    redstr = redstr.concat("ISM_EMAS_OperationsReport.jsp?");
                    redstr = redstr.concat(SetKey);
                }

                redstr = redstr.concat("&requestor=");
                redstr = redstr.concat(request.getParameter("stmRequestor"));
                redstr = redstr.concat("&reportmonth=");
                redstr = redstr.concat(request.getParameter("SelYear"));
                redstr = redstr.concat(request.getParameter("SelMonth"));
                redstr = redstr.concat("&corridorname=");
                redstr = redstr.concat(request.getParameter("SelExpWay"));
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
            else if(getSel.equals("4")){

                String redstr = null;
                    
                if(!request.getParameter("DisplayType").equals("CSV")){
                    redstr = REPORTweb;		
                    redstr = redstr.concat("?");
                    redstr = redstr.concat(SetKey);
                    redstr = redstr.concat("&report=ISM_EMAS_TunnelOperationsReport.rdf");		
                    redstr = redstr.concat("&desformat=");
                    redstr = redstr.concat(request.getParameter("DisplayType"));
                }else{
                    redstr = REPJSPweb;
                    redstr = redstr.concat("ISM_EMAS_TunnelOperationsReport.jsp?");
                    redstr = redstr.concat(SetKey);
                }
                    
                redstr = redstr.concat("&requestor=");
                redstr = redstr.concat(request.getParameter("stmRequestor"));
                redstr = redstr.concat("&p_selectedmonth=");
                redstr = redstr.concat(request.getParameter("SelYear"));
                redstr = redstr.concat(request.getParameter("SelMonth"));
                redstr = redstr.concat("&p_tunnel=");
                redstr = redstr.concat(request.getParameter("SelExpWay"));
                redstr = redstr.concat("&p_response=");
                redstr = redstr.concat(request.getParameter("res1"));
                redstr = redstr.concat("&p_clearance=");
                redstr = redstr.concat(request.getParameter("clr1"));
                redstr = redstr.concat("&destype=cache");
				redstr = redstr.concat("&token="); 
				redstr = redstr.concat(token);
                response.sendRedirect(redstr);
                    
            }
            else if(getSel.equals("5")){

                String redstr = REPJSPweb;
                redstr = redstr.concat("ISM_EMAS_LateResponseCases.jsp?");
                redstr = redstr.concat(SetKey);	
                redstr = redstr.concat("&reportmonth=");
                redstr = redstr.concat(request.getParameter("SelYear"));
                redstr = redstr.concat(request.getParameter("SelMonth"));
                redstr = redstr.concat("&corridorname=");
                redstr = redstr.concat(request.getParameter("SelExpWay"));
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
                redstr = redstr.concat("&requestor=");
                redstr = redstr.concat(request.getParameter("stmRequestor"));
                redstr = redstr.concat("&destype=cache");
				redstr = redstr.concat("&token="); 
				redstr = redstr.concat(token);
                response.sendRedirect(redstr);
                
            }else if(getSel.equals("7")){
                    
                selewy = "";

                String[] ewaylist = request.getParameterValues("eway"); 

                if (ewaylist != null)    
                {      
                    for (int i = 0; i < ewaylist.length; i++){
                        selewy = selewy.concat(ewaylist[i]); 
                        selewy = selewy.concat(",");
                    }
                }   

                if (request.getParameter("DateType").equals("YearMon")){

                    String redstr = null;

                    if(!request.getParameter("DisplayType").equals("CSV")){
                        redstr = REPORTweb;		
                        redstr = redstr.concat("?");
                        redstr = redstr.concat(SetKey);
                        redstr = redstr.concat("&report=ISM_EMAS_SummaryReport_Month.rdf");		
                        redstr = redstr.concat("&desformat=");
                        redstr = redstr.concat(request.getParameter("DisplayType"));
                    }else{
                        redstr = REPJSPweb;
                        redstr = redstr.concat("ISM_EMAS_SummaryReport_Month.jsp?");
                        redstr = redstr.concat(SetKey);
                    }

                    redstr = redstr.concat("&p_selectedmonth=");
                    redstr = redstr.concat(request.getParameter("SelYear"));
                    redstr = redstr.concat(request.getParameter("SelMonth"));
                    redstr = redstr.concat("&p_eway_name=");
                    redstr = redstr.concat(selewy);
                    redstr = redstr.concat("&p_response=");
                    redstr = redstr.concat(request.getParameter("res1"));
                    redstr = redstr.concat("&p_clearance=");
                    redstr = redstr.concat(request.getParameter("clr1"));
                    redstr = redstr.concat("&requestor=");
                    redstr = redstr.concat(request.getParameter("stmRequestor"));
                    redstr = redstr.concat("&destype=cache");
					redstr = redstr.concat("&token="); 
					redstr = redstr.concat(token);
                    response.sendRedirect(redstr);
                
                }else{	
                    
                    String redstr = null;

                    if(!request.getParameter("DisplayType").equals("CSV")){

                        redstr = REPORTweb;
                        redstr = redstr.concat("?");
                        redstr = redstr.concat(SetKey);
                        redstr = redstr.concat("&report=ISM_EMAS_SummaryReport_Week.rdf");		
                        redstr = redstr.concat("&desformat=");
                        redstr = redstr.concat(request.getParameter("DisplayType"));
                    }else{

                        redstr = REPJSPweb;
                        redstr = redstr.concat("ISM_EMAS_SummaryReport_Week.jsp?");
                        redstr = redstr.concat(SetKey);
                    }

                    redstr = redstr.concat("&p_selectedmonth=");
                    redstr = redstr.concat(request.getParameter("SelYear"));
                    redstr = redstr.concat(request.getParameter("SelMonth"));
                    redstr = redstr.concat("&p_eway_name=");
                    redstr = redstr.concat(selewy);
                    redstr = redstr.concat("&p_response=");
                    redstr = redstr.concat(request.getParameter("res1"));
                    redstr = redstr.concat("&p_clearance=");
                    redstr = redstr.concat(request.getParameter("clr1"));
                    redstr = redstr.concat("&destype=cache");
					redstr = redstr.concat("&token="); 
					redstr = redstr.concat(token);
                    response.sendRedirect(redstr);

                } 
                
            }else if(getSel.equals("9")){
                
                String redstr = REPORTweb;			
                redstr = redstr.concat("?");
                redstr = redstr.concat(SetKey);
                redstr = redstr.concat("&report=ISM_EMAS_StatusChangeLog.rdf");	
                redstr = redstr.concat("&time1=");
                redstr = redstr.concat(request.getParameter("datebox1"));
                redstr = redstr.concat(" ");
                redstr = redstr.concat(request.getParameter("StartHour"));
                redstr = redstr.concat("00");
                redstr = redstr.concat("&time2=");
                redstr = redstr.concat(request.getParameter("datebox2"));
                redstr = redstr.concat(" ");
                redstr = redstr.concat(request.getParameter("EndHour"));
                redstr = redstr.concat("00");	
                redstr = redstr.concat("&requestor=");
                redstr = redstr.concat(request.getParameter("stmRequestor"));
				redstr = redstr.concat("&destype=cache");
		  if(!request.getParameter("DisplayType").equals("CSV")){
                     redstr = redstr.concat("&desformat=");
                     redstr = redstr.concat(request.getParameter("DisplayType"));
	         }else{
			redstr = redstr.concat("&desformat=delimiteddata");

	         }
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

                        if(request.getParameter("SelectReport").equals("Both")){
                            redstr = redstr.concat("&report=ISM_EMAS_Overall_Per_Reco_Crew.rdf");
                        }else if(request.getParameter("SelectReport").equals("Expressway")){
                            redstr = redstr.concat("&report=ISM_EMAS_Overall_Per_Reco_Crew_Expressway.rdf");
                        }else if(request.getParameter("SelectReport").equals("Tunnels")){
                            redstr = redstr.concat("&report=ISM_EMAS_Overall_Per_Reco_Crew_Tunnel.rdf");
                        }

                        redstr = redstr.concat("&desformat=");
                        redstr = redstr.concat(request.getParameter("DisplayType"));

                    }else{
                        redstr = REPJSPweb;
                        
                        if(request.getParameter("SelectReport").equals("Both")){
                            redstr = redstr.concat("ISM_EMAS_Overall_Per_Reco_Crew.jsp?");
                        }else if(request.getParameter("SelectReport").equals("Expressway")){
                            redstr = redstr.concat("ISM_EMAS_Overall_Per_Reco_Crew_Expressway.jsp?");
                        }else if(request.getParameter("SelectReport").equals("Tunnels")){
                            redstr = redstr.concat("ISM_EMAS_Overall_Per_Reco_Crew_Tunnels.jsp?");
                        }
                        redstr = redstr.concat(SetKey);
                    }

                    redstr = redstr.concat("&p_selectedyear=");
                    redstr = redstr.concat(request.getParameter("SelYear"));
                    redstr = redstr.concat(request.getParameter("SelMonth"));

                        if(request.getParameter("SelectReport").equals("Both")){
                    		redstr = redstr.concat("&p_response=");
                    		redstr = redstr.concat(request.getParameter("res1"));
                   		 redstr = redstr.concat("&p_clearance=");
                    		redstr = redstr.concat(request.getParameter("clr1"));
                    		redstr = redstr.concat("&p_response1=");
                    		redstr = redstr.concat(request.getParameter("res2"));
                    		redstr = redstr.concat("&p_clearance1=");
                    		redstr = redstr.concat(request.getParameter("clr2"));
                        }else if(request.getParameter("SelectReport").equals("Expressway")){
                    		redstr = redstr.concat("&p_response=");
                    		redstr = redstr.concat(request.getParameter("res1"));
                   		 redstr = redstr.concat("&p_clearance=");
                    		redstr = redstr.concat(request.getParameter("clr1"));
                        }else if(request.getParameter("SelectReport").equals("Tunnels")){
                    		redstr = redstr.concat("&p_response1=");
                    		redstr = redstr.concat(request.getParameter("res2"));
                    		redstr = redstr.concat("&p_clearance1=");
                    		redstr = redstr.concat(request.getParameter("clr2"));
                        }

                    redstr = redstr.concat("&destype=cache");
					redstr = redstr.concat("&token="); 
					redstr = redstr.concat(token);
                    response.sendRedirect(redstr);
                        
            }else if(getSel.equals("12")){

                String redstr = REPORTweb;		
                redstr = redstr.concat("?");
                redstr = redstr.concat(SetKey);
                redstr = redstr.concat("&report=ISM_EMAS_NoOfBreakdownVeh.rdf");
                redstr = redstr.concat("&p_selectedyear=");
                redstr = redstr.concat(request.getParameter("SelYear"));
                redstr = redstr.concat(request.getParameter("SelMonth"));
                redstr = redstr.concat("&p_type=");
                redstr = redstr.concat(request.getParameter("SelType"));		
                redstr = redstr.concat("&destype=cache");

                if(request.getParameter("DisplayType").equals("CSV")){
                        redstr = redstr.concat("&desformat=delimiteddata");}
                else{
                        redstr = redstr.concat("&desformat=");
                        redstr = redstr.concat(request.getParameter("DisplayType"));
                }
				redstr = redstr.concat("&token="); 
				redstr = redstr.concat(token);
                response.sendRedirect(redstr);
            }
            else if(getSel.equals("13")){
 
                String redstr = REPORTweb;		
                redstr = redstr.concat("?");
                redstr = redstr.concat(SetKey);
                redstr = redstr.concat("&report=ISM_EMAS_AccidentAlongExpressways.rdf");
                redstr = redstr.concat("&p_selectedyear=");
                redstr = redstr.concat(request.getParameter("SelYear"));
                redstr = redstr.concat(request.getParameter("SelMonth"));
                redstr = redstr.concat("&p_type=");
                redstr = redstr.concat(request.getParameter("SelType"));		
                redstr = redstr.concat("&destype=cache");

                if(request.getParameter("DisplayType").equals("CSV")){
                        redstr = redstr.concat("&desformat=delimiteddata");}
                else{
                        redstr = redstr.concat("&desformat=");
                        redstr = redstr.concat(request.getParameter("DisplayType"));
                }
				redstr = redstr.concat("&token="); 
				redstr = redstr.concat(token);
                response.sendRedirect(redstr);
            }
            else if(getSel.equals("14")){
                
                String redstr = REPJSPweb;
                redstr = redstr.concat("ISM_EMAS_ACC_BKDW_MONTHLY.jsp?");
                redstr = redstr.concat(SetKey);
                redstr = redstr.concat("&p_selectedroad=");
                redstr = redstr.concat(request.getParameter("SelExpWay"));
                redstr = redstr.concat("&time1=");
                redstr = redstr.concat(request.getParameter("datebox1"));
                redstr = redstr.concat("&time2=");
                redstr = redstr.concat(request.getParameter("datebox2"));
                redstr = redstr.concat("&requestor=");
                redstr = redstr.concat(request.getParameter("stmRequestor"));
                redstr = redstr.concat("&destype=cache");
				redstr = redstr.concat("&token="); 
				redstr = redstr.concat(token);
                response.sendRedirect(redstr);
                

            }
            else if(getSel.equals("15")){

                String redstr = REPORTweb;
                redstr = redstr.concat("?");
                redstr = redstr.concat(SetKey);
                if(request.getParameter("SelType").equals("1")){
                    redstr = redstr.concat("&report=ISM_EMAS_Operator_Cmd_Log_All.rdf");	
                }
                else if(request.getParameter("SelType").equals("2")){
                    redstr = redstr.concat("&report=ISM_EMAS_Operator_Cmd_Log_Sys.rdf");
                }
                else if(request.getParameter("SelType").equals("3")){
                    redstr = redstr.concat("&report=ISM_EMAS_Operator_Cmd_Log_Eqt.rdf");
                }
                else if(request.getParameter("SelType").equals("4")){
                    redstr = redstr.concat("&report=ISM_EMAS_Operator_Cmd_Log_IR.rdf");
                }
                else if(request.getParameter("SelType").equals("5")){
                    redstr = redstr.concat("&report=ISM_EMAS_Operator_Cmd_Log_PP.rdf");
                }
                else if(request.getParameter("SelType").equals("6")){
                    redstr = redstr.concat("&report=ISM_EMAS_Operator_Cmd_Log_IP.rdf");
                }
                
                redstr = redstr.concat("&TIME1=");
                redstr = redstr.concat(request.getParameter("datebox1"));
                redstr = redstr.concat(" ");
                redstr = redstr.concat(request.getParameter("StartHr"));
                redstr = redstr.concat(request.getParameter("StartMi"));
                redstr = redstr.concat("&TIME2=");
                redstr = redstr.concat(request.getParameter("datebox2")); //Fixed
                redstr = redstr.concat(" ");
                redstr = redstr.concat(request.getParameter("EndHr"));
                redstr = redstr.concat(request.getParameter("EndMi"));
                redstr = redstr.concat("&destype=cache");
                if(request.getParameter("DisplayType").equals("CSV"))
                        redstr = redstr.concat("&desformat=delimiteddata");
                else{
                        redstr = redstr.concat("&desformat=");
                        redstr = redstr.concat(request.getParameter("DisplayType"));
                }
				redstr = redstr.concat("&token="); 
				redstr = redstr.concat(token);
                response.sendRedirect(redstr);

            }
            else if(getSel.equals("16")){

                if(request.getParameter("EqtType").equals("1")||request.getParameter("EqtType").equals("2")){
                        EqtType = request.getParameter("AlarmType");	
                }
                else{
                        EqtType = "ALL";
                }

                String redstr = REPORTweb;	
                redstr = redstr.concat("?");
                redstr = redstr.concat(SetKey);
                redstr = redstr.concat("&report=ISM_EMAS_TechAlarmLogReadAlarmLogNew.rdf");	
                redstr = redstr.concat("&p_ewayname=");
                redstr = redstr.concat(request.getParameter("SelRoad"));
                redstr = redstr.concat("&p_sdate=");
                redstr = redstr.concat(request.getParameter("datebox1")+" "+request.getParameter("StartHr")+":"+request.getParameter("StartMi"));
                redstr = redstr.concat("&p_edate=");
                redstr = redstr.concat(request.getParameter("datebox2")+" "+request.getParameter("EndHr")+":"+request.getParameter("EndMi"));
                redstr = redstr.concat("&p_equip_id=");
                redstr = redstr.concat(EqtType);
                redstr = redstr.concat("&p_category=");
                redstr = redstr.concat(request.getParameter("EqtType"));
                redstr = redstr.concat("&destype=cache");
                if(request.getParameter("DisplayType").equals("CSV")){
                        redstr = redstr.concat("&desformat=delimiteddata");}
                else{
                        redstr = redstr.concat("&desformat=");
                        redstr = redstr.concat(request.getParameter("DisplayType"));
                }
				redstr = redstr.concat("&token="); 
				redstr = redstr.concat(token);
                response.sendRedirect(redstr);
            }
            else if(getSel.equals("17")){

                String redstr = null;
                
                if(!request.getParameter("DisplayType").equals("CSV")){
                    redstr = REPORTweb;		
                    redstr = redstr.concat("?");
                    redstr = redstr.concat(SetKey);
                    redstr = redstr.concat("&report=ISM_EMAS_Histories_ELS_Log.rdf");
                    redstr = redstr.concat("&desformat=");
                    redstr = redstr.concat(request.getParameter("DisplayType"));
                }else{
                    redstr = REPJSPweb;
                    redstr = redstr.concat("ISM_EMAS_Histories_ELS_Log.jsp?");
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
            else if(getSel.equals("18")){
                
                String eqtid="", eqtname="";

                if (request.getParameter("SelType")==null) {
                    eqtid = "";
                    eqtname="";
                }
                else {
                    int mIndex = request.getParameter("SelType").indexOf("-");
                    eqtid = request.getParameter("SelType").substring(0,mIndex).trim();
                    eqtname = request.getParameter("SelType").substring(mIndex+2, request.getParameter("SelType").length()).trim();
                }

                String redstr = REPJSPweb;
                redstr = redstr.concat("ISM_EMAS_PMCSTunnel_Equip_Measures.jsp?");
                redstr = redstr.concat(SetKey);
                redstr = redstr.concat("&p_sdate=");
                redstr = redstr.concat(request.getParameter("datebox1"));
                redstr = redstr.concat("&p_equip_id=");
                redstr = redstr.concat(eqtid);
                redstr = redstr.concat("&p_equip_name=");
                redstr = redstr.concat(eqtname);
                redstr = redstr.concat("&p_road=");
                redstr = redstr.concat(request.getParameter("seltunnel"));
                redstr = redstr.concat("&destype=cache");
				redstr = redstr.concat("&token="); 
				redstr = redstr.concat(token);
                response.sendRedirect(redstr);

            }
            else if(getSel.equals("19")){

		  String getRoadName = request.getParameter("SelRoad");	                
                selewy = (getRoadName  == null) ? "" : getRoadName .substring(getRoadName .indexOf("-")+1, getRoadName .length()).trim() ;	//Fixed

                selMTS1 = (request.getParameter("PMCODE1") == null) ? "0" : request.getParameter("PMCODE1");
                selMTS2 = (request.getParameter("PMCODE2") == null) ? "0" : request.getParameter("PMCODE2");
                selMTS3 = (request.getParameter("PMCODE3") == null) ? "0" : request.getParameter("PMCODE3");
                selMTS4 = (request.getParameter("PMCODE4") == null) ? "0" : request.getParameter("PMCODE4");
                selMTS5 = (request.getParameter("PMCODE5") == null) ? "0" : request.getParameter("PMCODE5");
                selMTS6 = (request.getParameter("PMCODE6") == null) ? "0" : request.getParameter("PMCODE6");
                selMTS7 = (request.getParameter("PMCODE7") == null) ? "0" : request.getParameter("PMCODE7");
                selMTS8 = (request.getParameter("PMCODE8") == null) ? "0" : request.getParameter("PMCODE8");
                selMTS9 = (request.getParameter("PMCODE9") == null) ? "0" : request.getParameter("PMCODE9");
                selMTS10 = (request.getParameter("PMCODE10") == null) ? "0" : request.getParameter("PMCODE10");
                selMTS11 = (request.getParameter("PMCODE11") == null) ? "0" : request.getParameter("PMCODE11");

                String redstr = REPJSPweb;
                redstr = redstr.concat("ISM_EMAS_Traffic_Measures_Curve.jsp?");
                redstr = redstr.concat(SetKey);
                redstr = redstr.concat("&p_road=");
                redstr = redstr.concat(selewy);
                redstr = redstr.concat("&p_sdate=");
                redstr = redstr.concat(request.getParameter("datebox1"));
                redstr = redstr.concat("&p_edate=");
                redstr = redstr.concat(request.getParameter("datebox2"));
                redstr = redstr.concat("&p_equip_id=");
                redstr = redstr.concat(request.getParameter("SelEqt"));
                redstr = redstr.concat("&p_inv=");
                redstr = redstr.concat(request.getParameter("SelInterval"));
                redstr = redstr.concat("&p_mcode=");
                redstr = redstr.concat(selMTS1 + selMTS2 + selMTS3 + selMTS4 + selMTS5 + selMTS6 + selMTS7 + selMTS8 + selMTS9 + selMTS10 + selMTS11);
                redstr = redstr.concat("&p_dir_id=");
                redstr = redstr.concat(request.getParameter("SelDir"));			
                redstr = redstr.concat("&requestor=");
                redstr = redstr.concat(request.getParameter("stmRequestor"));
                redstr = redstr.concat("&destype=cache");
				redstr = redstr.concat("&token="); 
				redstr = redstr.concat(token);
                response.sendRedirect(redstr);
                            
            }
            else if(getSel.equals("20")){

                String redstr = null;

		if(!request.getParameter("DisplayType").equals("CSV")){
                    redstr = REPORTweb;		
                    redstr = redstr.concat("?");
                    redstr = redstr.concat(SetKey);
                    redstr = redstr.concat("&report=ISM_EMAS_TRAFFIC_ALERT.rdf");
                    redstr = redstr.concat("&desformat=");
                    redstr = redstr.concat(request.getParameter("DisplayType"));
                }else{
                    redstr = REPJSPweb;
                    redstr = redstr.concat("ISM_EMAS_TRAFFIC_ALERT.jsp?");
                    redstr = redstr.concat(SetKey);
					redstr = redstr.concat("&desformat=delimiteddata");
                }
				
                redstr = redstr.concat("&p_sdate=");
                redstr = redstr.concat(request.getParameter("datebox1")+" "+request.getParameter("StartHr")+":"+request.getParameter("StartMi"));
                redstr = redstr.concat("&p_edate=");
                redstr = redstr.concat(request.getParameter("datebox2")+" "+request.getParameter("EndHr")+":"+request.getParameter("EndMi"));
                redstr = redstr.concat("&p_ds=");
                
                if(request.getParameter("SelSource").equals("1")){
                    redstr = redstr.concat("SOS");
                }else if(request.getParameter("SelSource").equals("2")){
                    redstr = redstr.concat("CLA");
                }else if(request.getParameter("SelSource").equals("3")){
                    redstr = redstr.concat("DET");
                }else if(request.getParameter("SelSource").equals("4")){
                    redstr = redstr.concat("IT");
                }else if(request.getParameter("SelSource").equals("5")){
                    redstr = redstr.concat("GLIDE");
                }else{
                    redstr = redstr.concat("EMAS");
                }
                
                redstr = redstr.concat("&destype=cache");                
				redstr = redstr.concat("&token="); 
				redstr = redstr.concat(token);
                response.sendRedirect(redstr);
            }
            else if(getSel.equals("24")){
                
                String redstr = REPJSPweb;
                
                if (request.getParameter("RepType").equals("P")){
                    redstr = redstr.concat("ISM_EMAS_PeakHrsVol_byCameraID.jsp?");}
                else{
                    redstr = redstr.concat("ISM_EMAS_DailyVol_by_CameraID.jsp?");}

                redstr = redstr.concat(SetKey);
                redstr = redstr.concat("&p_sdate=");
                redstr = redstr.concat(request.getParameter("datebox1"));
                redstr = redstr.concat("&p_edate=");
                redstr = redstr.concat(request.getParameter("datebox2"));
                redstr = redstr.concat("&p_exway=");
                redstr = redstr.concat(request.getParameter("SelEwayName"));
                redstr = redstr.concat("&p_dir1=");
                redstr = redstr.concat(request.getParameter("Selsetdir1"));
                redstr = redstr.concat("&p_dir2=");
                redstr = redstr.concat(request.getParameter("Selsetdir2"));

                redstr = redstr.concat("&p_camera1=");
                redstr = redstr.concat((request.getParameter("Selsetdir1")==null) ? "" : request.getParameter("SelCamId1"));
                redstr = redstr.concat("&p_camera2=");
                redstr = redstr.concat((request.getParameter("Selsetdir2")==null) ? "" : request.getParameter("SelCamId2"));

                redstr = redstr.concat("&destype=cache");
				redstr = redstr.concat("&token="); 
				redstr = redstr.concat(token);
                response.sendRedirect(redstr);

            } else if(getSel.equals("26")){

                String redstr = null;
                
                if(request.getParameter("DisplayType").equals("EXC")){
                        redstr = REPJSPweb;
                        redstr = redstr.concat("ISM_EMAS_LTM_Resp_Performance.jsp?");
                        redstr = redstr.concat(SetKey);		
                } else {
                        redstr = REPORTweb;		
                        redstr = redstr.concat("?");
                        redstr = redstr.concat(SetKey);
                        redstr = redstr.concat("&report=ISM_EMAS_LTM_Resp_Performance.rdf");		
                        redstr = redstr.concat("&desformat=");
                        redstr = redstr.concat(request.getParameter("DisplayType"));
                }
                
                redstr = redstr.concat("&startdate=");
                redstr = redstr.concat(request.getParameter("datebox1"));
                redstr = redstr.concat("&enddate=");
                redstr = redstr.concat(request.getParameter("datebox2"));
                redstr = redstr.concat("&corridorname=");
                redstr = redstr.concat(request.getParameter("SelEwayName"));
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
                redstr = redstr.concat(request.getParameter("clr5"));
                redstr = redstr.concat("&destype=cache");
				redstr = redstr.concat("&token="); 
				redstr = redstr.concat(token);
                response.sendRedirect(redstr);
                
            }	
            else if(getSel.equals("27")){
                
                String redstr = null;
                
                if(request.getParameter("DisplayType").equals("EXC")){
                    redstr = REPJSPweb;
                    redstr = redstr.concat("ISM_EMAS_LTM_Overall_PFM.jsp?");
                    redstr = redstr.concat(SetKey);	

                }
                else 	
                {		
                    redstr = REPORTweb;		
                    redstr = redstr.concat("?");
                    redstr = redstr.concat(SetKey);
                    redstr = redstr.concat("&report=ISM_EMAS_LTM_Overall_PFM.rdf");			
                    redstr = redstr.concat("&desformat=");
                    redstr = redstr.concat(request.getParameter("DisplayType"));
                }	
                
                redstr = redstr.concat("&startdate=");
                redstr = redstr.concat(request.getParameter("datebox1"));
                redstr = redstr.concat("&enddate=");
                redstr = redstr.concat(request.getParameter("datebox2"));
                redstr = redstr.concat("&corridorname=");
                redstr = redstr.concat((request.getParameter("SelRoad") == null || request.getParameter("SelRoad") == "") ? "" : request.getParameter("SelRoad") );				
                redstr = redstr.concat("&destype=cache");
				redstr = redstr.concat("&token="); 
				redstr = redstr.concat(token);
                response.sendRedirect(redstr);
                
            } else if(getSel.equals("28")){
                
                String redstr = null;

                if(request.getParameter("DisplayType").equals("CSV")){
                    redstr = REPJSPweb;
                    redstr = redstr.concat("ISM_EMAS_PMCS_Equipment.jsp?");
                    redstr = redstr.concat(SetKey);
//                    redstr = redstr.concat("&desformat=SPREADSHEET");
                }else{
                    redstr = REPORTweb;		
                    redstr = redstr.concat("?");
                    redstr = redstr.concat(SetKey);
                    redstr = redstr.concat("&report=ISM_EMAS_PMCS_Equipment.rdf");	
                    redstr = redstr.concat("&desformat=");
                    redstr = redstr.concat(request.getParameter("DisplayType"));
                }
                redstr = redstr.concat("&startdate=");
                redstr = redstr.concat(request.getParameter("datebox1"));
                redstr = redstr.concat("&enddate=");
                redstr = redstr.concat(request.getParameter("datebox2"));
                redstr = redstr.concat("&starttime=");
                redstr = redstr.concat(request.getParameter("StartHr")+request.getParameter("StartMi"));
                redstr = redstr.concat("&endtime=");
                redstr = redstr.concat(request.getParameter("EndHr")+request.getParameter("EndMi"));
                redstr = redstr.concat("&equipIDs=");
                redstr = redstr.concat(request.getParameter("SetEquipID"));
                redstr = redstr.concat("&equipAttribs=");
                redstr = redstr.concat(request.getParameter("SetEquipAttributes"));
                redstr = redstr.concat("&requestor=");
                redstr = redstr.concat(request.getParameter("stmRequestor"));
                redstr = redstr.concat("&destype=cache");
				redstr = redstr.concat("&token="); 
				redstr = redstr.concat(token);
                response.sendRedirect(redstr);
                
            }else if(getSel.equals("29")){

		  String getRoadName = request.getParameter("SelRoad");	                
                selewy = (getRoadName  == null) ? "" : getRoadName .substring(getRoadName .indexOf("-")+1, getRoadName .length()).trim() ;	//Fixed

                selMTS1 = (request.getParameter("PMCODE1") == null) ? "0" : request.getParameter("PMCODE1");
                selMTS2 = (request.getParameter("PMCODE2") == null) ? "0" : request.getParameter("PMCODE2");
                selMTS3 = (request.getParameter("PMCODE3") == null) ? "0" : request.getParameter("PMCODE3");
                selMTS4 = (request.getParameter("PMCODE4") == null) ? "0" : request.getParameter("PMCODE4");
                selMTS5 = (request.getParameter("PMCODE5") == null) ? "0" : request.getParameter("PMCODE5");
                selMTS6 = (request.getParameter("PMCODE6") == null) ? "0" : request.getParameter("PMCODE6");
                selMTS7 = (request.getParameter("PMCODE7") == null) ? "0" : request.getParameter("PMCODE7");
                selMTS8 = (request.getParameter("PMCODE8") == null) ? "0" : request.getParameter("PMCODE8");
                selMTS9 = (request.getParameter("PMCODE9") == null) ? "0" : request.getParameter("PMCODE9");
                selMTS10 = (request.getParameter("PMCODE10") == null) ? "0" : request.getParameter("PMCODE10");
                selMTS11 = (request.getParameter("PMCODE11") == null) ? "0" : request.getParameter("PMCODE11");

                String redstr = REPJSPweb;
                redstr = redstr.concat("ISM_EMAS_Traffic_Measures_Curve_TT187.jsp?");
                redstr = redstr.concat(SetKey);
                redstr = redstr.concat("&p_road=");
                redstr = redstr.concat(selewy);
                redstr = redstr.concat("&p_sdate=");
                redstr = redstr.concat(request.getParameter("datebox1"));
                redstr = redstr.concat("&p_edate=");
                redstr = redstr.concat(request.getParameter("datebox2"));
                redstr = redstr.concat("&p_equip_id=");
                redstr = redstr.concat(request.getParameter("SelEqt"));
                redstr = redstr.concat("&p_inv=");
                redstr = redstr.concat(request.getParameter("SelInterval"));
                redstr = redstr.concat("&p_mcode=");
                redstr = redstr.concat(selMTS1 + selMTS2 + selMTS3 + selMTS4 + selMTS5 + selMTS6 + selMTS7 + selMTS8 + selMTS9 + selMTS10 + selMTS11);
                redstr = redstr.concat("&p_dir_id=");
                redstr = redstr.concat(request.getParameter("SelDir"));	
                redstr = redstr.concat("&p_lane_sel=");
                redstr = redstr.concat(request.getParameter("SelLane"));
                redstr = redstr.concat("&p_mtype=");	        	
                redstr = redstr.concat(request.getParameter("SelIntervalType"));   		
                redstr = redstr.concat("&requestor=");
                redstr = redstr.concat(request.getParameter("stmRequestor"));
                redstr = redstr.concat("&destype=cache");
				redstr = redstr.concat("&token="); 
				redstr = redstr.concat(token);
                response.sendRedirect(redstr);
                            
            }

  
        %>
    </body>
    
</html>




