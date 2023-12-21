<%-- 
    Document    : RepGenRoadSafety.jsp
    Created     : Feb 8, 2012, 10:46:05 AM
    Author      : Harvy Torres
    Description : Dispatching the Road Safety Reports
    History     : 

    Date           User        Comments
    15.05.2012      HT         Modified. 
--%>

<%@ include file="../../websession.jsp"%>

<html>
    
    <head>
        <meta HTTP-EQUIV="PRAGMA" CONTENT="NO-CACHE">
        <title>Dispatch Road Safety Reports</title>
    </head>
    
    <%@ include file="../../webaddress2.jsp"%>
    
    <body>
        <%
            String SetKey = (request.getParameter("SetKey") == null) ? Key1 : request.getParameter("SetKey");
                    
            String siteId="", startRec="", ewayname="", dir ="";

            String getSel = request.getParameter("Sel");
			String token = (request.getParameter("token") == null) ? "00001" : request.getParameter("token");

            if(getSel.equals("1")){

                if (request.getParameter("SelRoadType").equals("1")){
                    
                    if(request.getParameter("RoadDirection")!= null){
                            String[] tmpSplit = request.getParameter("RoadDirection").split("-");
                            ewayname = tmpSplit[0].trim();
                            dir = tmpSplit[2].trim() + tmpSplit[1].trim();
                    }

                    String redstr = REPJSPweb;
                    redstr = redstr.concat("ISM_EMAS_Counting_Station.jsp?");
                    redstr = redstr.concat(SetKey);
                    redstr = redstr.concat("&p_sdate=");
                    redstr = redstr.concat(request.getParameter("datebox1"));
                    redstr = redstr.concat("&p_edate=");
                    redstr = redstr.concat(request.getParameter("datebox2"));
                    redstr = redstr.concat("&p_sroad_id=");
                    redstr = redstr.concat((request.getParameter("RoadDirection") == null) ? "" : ewayname);
                    redstr = redstr.concat("&p_det_id=");
                    redstr = redstr.concat((request.getParameter("EquipmentID") == null) ? "" : request.getParameter("EquipmentID"));	
                    redstr = redstr.concat("&p_dir_id=");
                    redstr = redstr.concat(dir);

                    /*if (!((request.getParameter("GetEwayName").equals("FCT")) || (request.getParameter("GetEwayName").equals("WVT")))){
                        redstr = redstr.concat("&p_eroadA=");
                        redstr = redstr.concat(request.getParameter("RoadExitA"));
                        redstr = redstr.concat("&p_eroadB=");
                        redstr = redstr.concat(request.getParameter("RoadExitB"));
                    }else{
                        redstr = redstr.concat("&p_eroadA=");
                        redstr = redstr.concat("NA");
                        redstr = redstr.concat("&p_eroadB=");
                        redstr = redstr.concat("NA");
                    }*/

                    redstr = redstr.concat("&p_eroadA=");
                    redstr = redstr.concat(request.getParameter("RoadExitA"));
                    redstr = redstr.concat("&p_eroadB=");
                    redstr = redstr.concat(request.getParameter("RoadExitB"));

                    redstr = redstr.concat("&destype=cache");
                    redstr = redstr.concat("&token="); 
					redstr = redstr.concat(token);
                    response.sendRedirect(redstr);
                }
                else 
                {
                    
                    for(int i=0; i < request.getParameter("SelRecord").length(); i++){
                        if(request.getParameter("SelRecord").substring(i, i+1).equals("-")){
                                startRec = request.getParameter("SelRecord").substring(0,i);
                                siteId = request.getParameter("SelRecord").substring(i+1, request.getParameter("SelRecord").length());
                        }
                    }

                    
                    String redstr = REPJSPweb;
                    if (request.getParameter("RSelDate").equals("0")){				
                        redstr = redstr.concat("ISM_ARTRD_Counting_Station_LocSite.jsp?");
                    }else{
                        redstr = redstr.concat("ISM_ARTRD_Counting_Station_DATE.jsp?");
                    }
                    
                    redstr = redstr.concat(SetKey);
                    redstr = redstr.concat("&p_site=");
                    redstr = redstr.concat(siteId);
                    redstr = redstr.concat("&p_startrec=");
                    redstr = redstr.concat(startRec);					
                    redstr = redstr.concat("&p_startdate=");
                    redstr = redstr.concat((request.getParameter("datebox1") == null) ? "" : request.getParameter("datebox1"));					
                    redstr = redstr.concat("&p_enddate=");
                    redstr = redstr.concat((request.getParameter("datebox2") == null) ? "" : request.getParameter("datebox2"));					

                    redstr = redstr.concat("&destype=cache");
					redstr = redstr.concat("&token="); 
					redstr = redstr.concat(token);
                    response.sendRedirect(redstr);
                }	

            } else if(getSel.equals("2")){

                    String redstr = REPJSPweb;			
                    redstr = redstr.concat("ISM_RoadDetectorReport.jsp?");			
                    redstr = redstr.concat(SetKey);
                    redstr = redstr.concat("&p_sdate=");
                    redstr = redstr.concat(request.getParameter("datebox1"));
                    redstr = redstr.concat("&p_site_id=");
                    redstr = redstr.concat(request.getParameter("SelJuncID"));
                    redstr = redstr.concat("&destype=cache");
					redstr = redstr.concat("&token="); 
					redstr = redstr.concat(token);
                    response.sendRedirect(redstr);

            }else if(getSel.equals("3")){

                String redstr = REPJSPweb;
                redstr = redstr.concat("ISM_EA_Counting_Station.jsp?");
                redstr = redstr.concat(SetKey);	
                redstr = redstr.concat("&p_sroad_id=");
                redstr = redstr.concat(request.getParameter("SelRoadName"));
                redstr = redstr.concat("&p_sdate=");
                redstr = redstr.concat(request.getParameter("datebox1"));
                redstr = redstr.concat("&p_edate=");
                redstr = redstr.concat(request.getParameter("datebox2"));
                redstr = redstr.concat("&p_from_hr=");
                redstr = redstr.concat(request.getParameter("CBDStartHr"));
                redstr = redstr.concat("&p_from_mi=");
                redstr = redstr.concat(request.getParameter("CBDStartMi"));
                redstr = redstr.concat("&p_to_hr=");
                redstr = redstr.concat(request.getParameter("CBDEndHr"));
                redstr = redstr.concat("&p_to_mi=");
                redstr = redstr.concat(request.getParameter("CBDEndMi"));
                redstr = redstr.concat("&p_equip_id=");
                redstr = redstr.concat(request.getParameter("SelDetId"));	
                redstr = redstr.concat("&p_interval=");
                redstr = redstr.concat(request.getParameter("SelInterval"));
                redstr = redstr.concat("&destype=cache");
				redstr = redstr.concat("&token="); 
				redstr = redstr.concat(token);
                response.sendRedirect(redstr);	

            } else if(getSel.equals("4")){

                String getEndDate = request.getParameter("datebox2");
                String getEndHr = request.getParameter("CBDEndHr");

                if(getEndHr.equals("24")){

                    String date_format = "dd/mm/yyyy";
                    java.text.SimpleDateFormat dtFormat = new java.text.SimpleDateFormat(date_format);

                    java.util.Date setDate = (java.util.Date)dtFormat.parse(getEndDate);

                    Calendar getCalendar = Calendar.getInstance();

                    getCalendar.setTime(setDate);

                    getCalendar.add(Calendar.DATE,1);

                    getEndDate = dtFormat.format(getCalendar.getTime());

                    getEndHr = "00";
                }

                String redstr = REPJSPweb;

                if(request.getParameter("SelRoadType").equals("4")){
                    redstr = redstr.concat("ISM_Accident_Record_on_Art_Exway.jsp?");
                }else if(request.getParameter("SelRoadType").equals("0")){
                    redstr = redstr.concat("ISM_Accident_Record_on_Exway.jsp?");
                }else if(request.getParameter("SelRoadType").equals("2")){
                    redstr = redstr.concat("ISM_Accident_Record_on_Art.jsp?");
                }

                redstr = redstr.concat(SetKey);	
                redstr = redstr.concat("&roadname=");
                redstr = redstr.concat(request.getParameter("SelRoad").replaceAll(" ", "_"));
                redstr = redstr.concat("&roadcate=");
                redstr = redstr.concat(request.getParameter("SelRoadType"));
                redstr = redstr.concat("&startdate=");
                redstr = redstr.concat(request.getParameter("datebox1"));
                redstr = redstr.concat("&enddate=");
                redstr = redstr.concat(getEndDate);
                redstr = redstr.concat("&from_hh=");
                redstr = redstr.concat(request.getParameter("CBDStartHr"));
                redstr = redstr.concat("&from_mm=");
                redstr = redstr.concat(request.getParameter("CBDStartMi"));
                redstr = redstr.concat("&to_hh=");
                redstr = redstr.concat(getEndHr);
                redstr = redstr.concat("&to_mm=");
                redstr = redstr.concat(request.getParameter("CBDEndMi"));
                redstr = redstr.concat("&destype=cache");
		redstr = redstr.concat("&token="); 
		redstr = redstr.concat(token);	
                response.sendRedirect(redstr);	

	     } else if(getSel.equals("5")){

                    if(request.getParameter("RoadDirection")!= null){
                            String[] tmpSplit = request.getParameter("RoadDirection").split("-");
                            ewayname = tmpSplit[0].trim();
                            dir = tmpSplit[2].trim() + tmpSplit[1].trim();
                    }

                    String redstr = REPJSPweb;
			if(request.getParameter("SelLane").equals("ONE")){
				redstr = redstr.concat("ISM_EMAS_Counting_Station_EE.jsp?");
			}else{
				redstr = redstr.concat("ISM_EMAS_Counting_Station_TT187.jsp?");
			}
                    
                    redstr = redstr.concat(SetKey);
                    redstr = redstr.concat("&p_sdate=");
                    redstr = redstr.concat(request.getParameter("datebox1"));
                    redstr = redstr.concat("&p_edate=");
                    redstr = redstr.concat(request.getParameter("datebox2"));
                    redstr = redstr.concat("&p_sroad_id=");
                    redstr = redstr.concat((request.getParameter("RoadDirection") == null) ? "" : ewayname);
                    redstr = redstr.concat("&p_det_id=");
                    redstr = redstr.concat((request.getParameter("EquipmentID") == null) ? "" : request.getParameter("EquipmentID"));	
                    redstr = redstr.concat("&p_dir_id=");
                    redstr = redstr.concat(dir);

                    /*if (!((request.getParameter("GetEwayName").equals("FCT")) || (request.getParameter("GetEwayName").equals("WVT")))){
                        redstr = redstr.concat("&p_eroadA=");
                        redstr = redstr.concat(request.getParameter("RoadExitA"));
                        redstr = redstr.concat("&p_eroadB=");
                        redstr = redstr.concat(request.getParameter("RoadExitB"));
                    }else{
                        redstr = redstr.concat("&p_eroadA=");
                        redstr = redstr.concat("NA");
                        redstr = redstr.concat("&p_eroadB=");
                        redstr = redstr.concat("NA");
                    }*/
                    redstr = redstr.concat("&p_SelLane=");
                    redstr = redstr.concat(request.getParameter("SelLane"));
                    redstr = redstr.concat("&p_SelIntervalType=");
                    redstr = redstr.concat(request.getParameter("SelIntervalType"));
                    redstr = redstr.concat("&p_eroadA=");
                    redstr = redstr.concat(request.getParameter("RoadExitA"));
                    redstr = redstr.concat("&p_eroadB=");
                    redstr = redstr.concat(request.getParameter("RoadExitB"));

                    redstr = redstr.concat("&destype=cache");
                    redstr = redstr.concat("&token="); 
					redstr = redstr.concat(token);
                    response.sendRedirect(redstr);
            }
        %>
    </body>
    
</html>
