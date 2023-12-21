<%-- 
    Document    : RepGenEMAS.jsp
    Created     : Feb 8, 2012, 10:46:05 AM
    Author      : Harvy Torres
    Description : Dispatching the i-Transport Page
    History     : 

    Date           User        Comments
    22.05.2012      HT         Modified. 
--%>

<%@ include file="../../websession.jsp"%>

<html>

    <head>
        <meta HTTP-EQUIV="PRAGMA" CONTENT="NO-CACHE">
        <title>Dispatch i-Transport Level 2 Page</title>
        <base target="main">
    </head>
    
    <%@ include file="../../webaddress.jsp"%>

    <body>
        <%

            String selstartdate;
            String selenddate;

            Calendar cal1 = Calendar.getInstance();
            Calendar cal2 = Calendar.getInstance();

            String getSel = request.getParameter("Sel");

            String SetKey = (request.getParameter("SetKey") == null) ? Key1 : request.getParameter("SetKey");
			String token = (request.getParameter("token") == null) ? "00001" : request.getParameter("token");

            if(getSel.equals("1")){ 

                String redstr = REPJSPweb;
                //redstr = redstr.concat("ISM_EMAS_RAW_DATA.jsp?");
                redstr = redstr.concat("ISM_EMAS_RAW_DATA_TT187.jsp?");
                redstr = redstr.concat(SetKey);
                redstr = redstr.concat("&startdate=");
                redstr = redstr.concat(request.getParameter("datebox1"));
                redstr = redstr.concat("&starttime=");
                redstr = redstr.concat(request.getParameter("CBDStartHr"));
                redstr = redstr.concat(request.getParameter("CBDStartMi"));
                redstr = redstr.concat("&enddate=");
                redstr = redstr.concat(request.getParameter("datebox2"));
                redstr = redstr.concat("&endtime=");	        	
                redstr = redstr.concat(request.getParameter("CBDEndHr"));
                redstr = redstr.concat(request.getParameter("CBDEndMi"));
                redstr = redstr.concat("&equipid=");	        	
                redstr = redstr.concat(request.getParameter("SelCamID").substring(0,request.getParameter("SelCamID").indexOf("-")).trim());
                redstr = redstr.concat("&locdesc=");	        	
                redstr = redstr.concat(request.getParameter("SelCamID").
                        substring(request.getParameter("SelCamID").indexOf("-")+1,request.getParameter("SelCamID").length()).trim());
                redstr = redstr.concat("&interval=");	        	
                redstr = redstr.concat(request.getParameter("SelInterval"));
                redstr = redstr.concat("&typespeed=");	        	
                redstr = redstr.concat((request.getParameter("SelDataSpeed") == null) ? "-" : request.getParameter("SelDataSpeed")); 
                redstr = redstr.concat("&typeocc=");				
                redstr = redstr.concat((request.getParameter("SelDataOcc") == null) ? "-" : request.getParameter("SelDataOcc"));    		
                redstr = redstr.concat("&typehdway="); 
                redstr = redstr.concat((request.getParameter("SelDataHeadway") == null) ? "-" : request.getParameter("SelDataHeadway"));    		
                redstr = redstr.concat("&typevol=");  
                redstr = redstr.concat((request.getParameter("SelDataVol") == null) ? "-" : request.getParameter("SelDataVol")); 
                redstr = redstr.concat("&typeclass=");  
                redstr = redstr.concat((request.getParameter("SelDataClass") == null) ? "-" : request.getParameter("SelDataClass"));  
                redstr = redstr.concat("&p_mtype=");	        	
                redstr = redstr.concat(request.getParameter("SelIntervalType"));	
                redstr = redstr.concat("&p_lane=");	        	
                redstr = redstr.concat(request.getParameter("SelLaneType")); 			
                redstr = redstr.concat("&destype=cache");
		redstr = redstr.concat("&token="); 
		redstr = redstr.concat(token);   				
                response.sendRedirect(redstr);

            }else if(getSel.equals("2")){ 

                String redstr = REPJSPweb;
                redstr = redstr.concat("ISM_ERP_RAW_DATA.jsp?");
                redstr = redstr.concat(SetKey);
                redstr = redstr.concat("&startdate=");
                redstr = redstr.concat(request.getParameter("datebox1"));
                redstr = redstr.concat("&starttime=");
                redstr = redstr.concat(request.getParameter("CBDStartHr"));
                redstr = redstr.concat(request.getParameter("CBDStartMi"));
                redstr = redstr.concat("&enddate=");
                redstr = redstr.concat(request.getParameter("datebox2"));
                redstr = redstr.concat("&endtime=");	        	
                redstr = redstr.concat(request.getParameter("CBDEndHr"));
                redstr = redstr.concat(request.getParameter("CBDEndMi"));
                redstr = redstr.concat("&equipid=");	        	
                redstr = redstr.concat(request.getParameter("SelCamID").substring(0,request.getParameter("SelCamID").indexOf("-")).trim());
                redstr = redstr.concat("&locdesc=");	        	
                redstr = redstr.concat(request.getParameter("SelCamID").
                        substring(request.getParameter("SelCamID").indexOf("-")+1,request.getParameter("SelCamID").length()).trim());
                redstr = redstr.concat("&interval=");	        	
                redstr = redstr.concat(request.getParameter("SelInterval"));
                redstr = redstr.concat("&typespeed=");	        	
                redstr = redstr.concat((request.getParameter("SelDataSpeed") == null) ? "-" : request.getParameter("SelDataSpeed"));
                redstr = redstr.concat("&typeocc=");				
                redstr = redstr.concat((request.getParameter("SelDataOcc") == null) ? "-" : request.getParameter("SelDataOcc"));     		  		
                redstr = redstr.concat("&typevol=");  
                redstr = redstr.concat((request.getParameter("SelDataVol") == null) ? "-" : request.getParameter("SelDataVol"));    		
                redstr = redstr.concat("&destype=cache");
				redstr = redstr.concat("&token="); 
				redstr = redstr.concat(token);
                response.sendRedirect(redstr);	

            }else if(getSel.equals("3")){ 

                String seleqt = request.getParameter("SelCamID");
                String[] splitEqt = seleqt.split("-");

                String redstr = REPJSPweb;
                redstr = redstr.concat("ISM_GLIDE_RAW_DATA.jsp?");
                redstr = redstr.concat(SetKey);
                redstr = redstr.concat("&startdate=");
                redstr = redstr.concat(request.getParameter("datebox1"));
                redstr = redstr.concat("&starttime=");
                redstr = redstr.concat(request.getParameter("CBDStartHr"));
                redstr = redstr.concat(request.getParameter("CBDStartMi"));
                redstr = redstr.concat("&enddate=");
                redstr = redstr.concat(request.getParameter("datebox2"));
                redstr = redstr.concat("&endtime=");	        	
                redstr = redstr.concat(request.getParameter("CBDEndHr"));
                redstr = redstr.concat(request.getParameter("CBDEndMi"));
                redstr = redstr.concat("&equipid=");	        	
                redstr = redstr.concat(splitEqt[0]);
                redstr = redstr.concat("&locdesc=");	        	
                redstr = redstr.concat(splitEqt[1]);
                redstr = redstr.concat("&destype=cache");
				redstr = redstr.concat("&token="); 
				redstr = redstr.concat(token);       			
                response.sendRedirect(redstr);
                            
            } else if(getSel.equals("4")){ 

                String redstr = REPJSPweb;
                redstr = redstr.concat("ISM_TFScan_RAW_DATA.jsp?");
                redstr = redstr.concat(SetKey);
                redstr = redstr.concat("&startdate=");
                redstr = redstr.concat(request.getParameter("datebox1"));
                redstr = redstr.concat("&starttime=");
                redstr = redstr.concat(request.getParameter("CBDStartHr"));
                redstr = redstr.concat(request.getParameter("CBDStartMi"));
                redstr = redstr.concat("&enddate=");
                redstr = redstr.concat(request.getParameter("datebox2"));
                redstr = redstr.concat("&endtime=");	        	
                redstr = redstr.concat(request.getParameter("CBDEndHr"));
                redstr = redstr.concat(request.getParameter("CBDEndMi"));
                redstr = redstr.concat("&equipid=");	        	
                redstr = redstr.concat(request.getParameter("SelCamID").substring(0,request.getParameter("SelCamID").indexOf("-")).trim());
                redstr = redstr.concat("&locdesc=");	        	
                redstr = redstr.concat(request.getParameter("SelCamID").
                        substring(request.getParameter("SelCamID").indexOf("-")+1,request.getParameter("SelCamID").length()).trim());
                redstr = redstr.concat("&interval=");	        	
                redstr = redstr.concat(request.getParameter("SelInterval"));		
                redstr = redstr.concat("&destype=cache");
				redstr = redstr.concat("&token="); 
				redstr = redstr.concat(token);       			
                response.sendRedirect(redstr);
                
            } 
            else if(getSel.equals("5")){ 
                
                String redstr = REPJSPweb;
                redstr = redstr.concat("ISM_EA_RAW_DATA.jsp?");
                redstr = redstr.concat(SetKey);
                redstr = redstr.concat("&startdate=");
                redstr = redstr.concat(request.getParameter("datebox1"));
                redstr = redstr.concat("&starttime=");
                redstr = redstr.concat(request.getParameter("CBDStartHr"));
                redstr = redstr.concat(request.getParameter("CBDStartMi"));
                redstr = redstr.concat("&enddate=");
                redstr = redstr.concat(request.getParameter("datebox2"));
                redstr = redstr.concat("&endtime=");	        	
                redstr = redstr.concat(request.getParameter("CBDEndHr"));
                redstr = redstr.concat(request.getParameter("CBDEndMi"));
                redstr = redstr.concat("&equipid=");	        	
                redstr = redstr.concat(request.getParameter("SelCamID").substring(0,request.getParameter("SelCamID").indexOf("-")).trim());
                redstr = redstr.concat("&locdesc=");	        	
                redstr = redstr.concat(request.getParameter("SelCamID").
                        substring(request.getParameter("SelCamID").indexOf("-")+1,request.getParameter("SelCamID").length()).trim());
                redstr = redstr.concat("&p_mtype=");	        	
                redstr = redstr.concat(request.getParameter("SelIntervalType"));
                redstr = redstr.concat("&typespeed=");	        	
                redstr = redstr.concat((request.getParameter("SelDataSpeed") == null) ? "-" : request.getParameter("SelDataSpeed")); 
                redstr = redstr.concat("&typeocc=");				
                redstr = redstr.concat((request.getParameter("SelDataOcc") == null) ? "-" : request.getParameter("SelDataOcc"));    		
                redstr = redstr.concat("&typehdway="); 
                redstr = redstr.concat((request.getParameter("SelDataHeadway") == null) ? "-" : request.getParameter("SelDataHeadway"));    		
                redstr = redstr.concat("&typevol=");  
                redstr = redstr.concat((request.getParameter("SelDataVol") == null) ? "-" : request.getParameter("SelDataVol")); 
                redstr = redstr.concat("&typeclass=");  
                redstr = redstr.concat((request.getParameter("SelDataClass") == null) ? "-" : request.getParameter("SelDataClass"));  				
                redstr = redstr.concat("&interval=");        	
                redstr = redstr.concat(request.getParameter("SelInterval")); 
                redstr = redstr.concat("&p_lane=");	        	
                redstr = redstr.concat(request.getParameter("SelLaneType"));  		
                redstr = redstr.concat("&destype=cache");
				redstr = redstr.concat("&token="); 
				redstr = redstr.concat(token);
                response.sendRedirect(redstr);	
                	
            } else if(getSel.equals("6")){ 
            
                String redstr = REPJSPweb;
                redstr = redstr.concat("ISM_KPE_RAW_DATA.jsp?");
                redstr = redstr.concat(SetKey);
                redstr = redstr.concat("&startdate=");
                redstr = redstr.concat(request.getParameter("datebox1"));
                redstr = redstr.concat("&starttime=");
                redstr = redstr.concat(request.getParameter("CBDStartHr"));
                redstr = redstr.concat(request.getParameter("CBDStartMi"));
                redstr = redstr.concat("&enddate=");
                redstr = redstr.concat(request.getParameter("datebox2"));
                redstr = redstr.concat("&endtime=");	        	
                redstr = redstr.concat(request.getParameter("CBDEndHr"));
                redstr = redstr.concat(request.getParameter("CBDEndMi"));
                redstr = redstr.concat("&equipid=");	        	
                redstr = redstr.concat(request.getParameter("SelCamID").substring(0,request.getParameter("SelCamID").indexOf("-")).trim());
                redstr = redstr.concat("&locdesc=");	        	
                redstr = redstr.concat(request.getParameter("SelCamID").
                        substring(request.getParameter("SelCamID").indexOf("-")+1,request.getParameter("SelCamID").length()).trim());
                redstr = redstr.concat("&interval=");	        	
                redstr = redstr.concat(request.getParameter("SelInterval"));
                redstr = redstr.concat("&typespeed=");	        	
                redstr = redstr.concat((request.getParameter("SelDataSpeed") == null) ? "-" : request.getParameter("SelDataSpeed")); 
                redstr = redstr.concat("&typeocc=");				
                redstr = redstr.concat((request.getParameter("SelDataOcc") == null) ? "-" : request.getParameter("SelDataOcc"));    		
                redstr = redstr.concat("&typehdway="); 
                redstr = redstr.concat((request.getParameter("SelDataHeadway") == null) ? "-" : request.getParameter("SelDataHeadway"));    		
                redstr = redstr.concat("&typevol=");  
                redstr = redstr.concat((request.getParameter("SelDataVol") == null) ? "-" : request.getParameter("SelDataVol")); 
                redstr = redstr.concat("&typeclass=");  
                redstr = redstr.concat((request.getParameter("SelDataClass") == null) ? "-" : request.getParameter("SelDataClass"));  				
                redstr = redstr.concat("&destype=cache");
				redstr = redstr.concat("&token="); 
				redstr = redstr.concat(token);
                response.sendRedirect(redstr);  
                    	
            } else if(getSel.equals("7")){ 
                   
                String redstr = REPJSPweb;
                redstr = redstr.concat("ISM_WVT_RAW_DATA.jsp?");
                redstr = redstr.concat(SetKey);
                redstr = redstr.concat("&startdate=");
                redstr = redstr.concat(request.getParameter("datebox1"));
                redstr = redstr.concat("&starttime=");
                redstr = redstr.concat(request.getParameter("CBDStartHr"));
                redstr = redstr.concat(request.getParameter("CBDStartMi"));
                redstr = redstr.concat("&enddate=");
                redstr = redstr.concat(request.getParameter("datebox2"));
                redstr = redstr.concat("&endtime=");	        	
                redstr = redstr.concat(request.getParameter("CBDEndHr"));
                redstr = redstr.concat(request.getParameter("CBDEndMi"));
                redstr = redstr.concat("&equipid=");	        	
                redstr = redstr.concat(request.getParameter("SelCamID").substring(0,request.getParameter("SelCamID").indexOf("-")).trim());
                redstr = redstr.concat("&locdesc=");	        	
                redstr = redstr.concat(request.getParameter("SelCamID").
                        substring(request.getParameter("SelCamID").indexOf("-")+1,request.getParameter("SelCamID").length()).trim());
                redstr = redstr.concat("&p_mtype=");	        	
                redstr = redstr.concat(request.getParameter("SelIntervalType"));
                redstr = redstr.concat("&typespeed=");	        	
                redstr = redstr.concat((request.getParameter("SelDataSpeed") == null) ? "-" : request.getParameter("SelDataSpeed")); 
                redstr = redstr.concat("&typeocc=");				
                redstr = redstr.concat((request.getParameter("SelDataOcc") == null) ? "-" : request.getParameter("SelDataOcc"));    		
                redstr = redstr.concat("&typehdway="); 
                redstr = redstr.concat((request.getParameter("SelDataHeadway") == null) ? "-" : request.getParameter("SelDataHeadway"));    		
                redstr = redstr.concat("&typevol=");  
                redstr = redstr.concat((request.getParameter("SelDataVol") == null) ? "-" : request.getParameter("SelDataVol")); 
                redstr = redstr.concat("&typeclass=");  
                redstr = redstr.concat((request.getParameter("SelDataClass") == null) ? "-" : request.getParameter("SelDataClass"));  				
                redstr = redstr.concat("&interval=");        	
                redstr = redstr.concat(request.getParameter("SelInterval")); 
                redstr = redstr.concat("&p_lane=");	        	
                redstr = redstr.concat(request.getParameter("SelLaneType"));  		
                redstr = redstr.concat("&destype=cache");
				redstr = redstr.concat("&token="); 
				redstr = redstr.concat(token);
                response.sendRedirect(redstr);	
                
            } else if(getSel.equals("8")){ 
      
                String redstr = REPJSPweb;
                redstr = redstr.concat("ISM_CTE_RAW_DATA.jsp?");
                redstr = redstr.concat(SetKey);
                redstr = redstr.concat("&startdate=");
                redstr = redstr.concat(request.getParameter("datebox1"));
                redstr = redstr.concat("&starttime=");
                redstr = redstr.concat(request.getParameter("CBDStartHr"));
                redstr = redstr.concat(request.getParameter("CBDStartMi"));
                redstr = redstr.concat("&enddate=");
                redstr = redstr.concat(request.getParameter("datebox2"));
                redstr = redstr.concat("&endtime=");	        	
                redstr = redstr.concat(request.getParameter("CBDEndHr"));
                redstr = redstr.concat(request.getParameter("CBDEndMi"));
                redstr = redstr.concat("&equipid=");	        	
                redstr = redstr.concat(request.getParameter("SelCamID").substring(0,request.getParameter("SelCamID").indexOf("-")).trim());
                redstr = redstr.concat("&locdesc=");	        	
                redstr = redstr.concat(request.getParameter("SelCamID").
                        substring(request.getParameter("SelCamID").indexOf("-")+1,request.getParameter("SelCamID").length()).trim());
                redstr = redstr.concat("&interval=");	        	
                redstr = redstr.concat(request.getParameter("SelInterval"));
                redstr = redstr.concat("&typespeed=");	        	
                redstr = redstr.concat((request.getParameter("SelDataSpeed") == null) ? "-" : request.getParameter("SelDataSpeed")); 
                redstr = redstr.concat("&typeocc=");				
                redstr = redstr.concat((request.getParameter("SelDataOcc") == null) ? "-" : request.getParameter("SelDataOcc"));    		
                redstr = redstr.concat("&typehdway="); 
                redstr = redstr.concat((request.getParameter("SelDataHeadway") == null) ? "-" : request.getParameter("SelDataHeadway"));    		
                redstr = redstr.concat("&typevol=");  
                redstr = redstr.concat((request.getParameter("SelDataVol") == null) ? "-" : request.getParameter("SelDataVol")); 
                redstr = redstr.concat("&typeclass=");  
                redstr = redstr.concat((request.getParameter("SelDataClass") == null) ? "-" : request.getParameter("SelDataClass"));  				
                redstr = redstr.concat("&destype=cache");
				redstr = redstr.concat("&token="); 
				redstr = redstr.concat(token);
                response.sendRedirect(redstr);  
                	
            } else if(getSel.equals("9")){ 
    			
                String redstr = REPJSPweb;
                redstr = redstr.concat("ISM_FCT_RAW_DATA.jsp?");
		  redstr = redstr.concat(SetKey);		
                redstr = redstr.concat("&startdate=");
                redstr = redstr.concat(request.getParameter("datebox1"));
                redstr = redstr.concat("&starttime=");
                redstr = redstr.concat(request.getParameter("CBDStartHr"));
                redstr = redstr.concat(request.getParameter("CBDStartMi"));
                redstr = redstr.concat("&enddate=");
                redstr = redstr.concat(request.getParameter("datebox2"));
                redstr = redstr.concat("&endtime=");	        	
                redstr = redstr.concat(request.getParameter("CBDEndHr"));
                redstr = redstr.concat(request.getParameter("CBDEndMi"));
                redstr = redstr.concat("&equipid=");	        	
                redstr = redstr.concat(request.getParameter("SelCamID").substring(0,request.getParameter("SelCamID").indexOf("-")).trim());
                redstr = redstr.concat("&locdesc=");	        	
                redstr = redstr.concat(request.getParameter("SelCamID").
                        substring(request.getParameter("SelCamID").indexOf("-")+1,request.getParameter("SelCamID").length()).trim());
                redstr = redstr.concat("&p_mtype=");	        	
                redstr = redstr.concat(request.getParameter("SelIntervalType"));
                redstr = redstr.concat("&typespeed=");	        	
                redstr = redstr.concat((request.getParameter("SelDataSpeed") == null) ? "-" : request.getParameter("SelDataSpeed")); 
                redstr = redstr.concat("&typeocc=");				
                redstr = redstr.concat((request.getParameter("SelDataOcc") == null) ? "-" : request.getParameter("SelDataOcc"));    		
                redstr = redstr.concat("&typehdway="); 
                redstr = redstr.concat((request.getParameter("SelDataHeadway") == null) ? "-" : request.getParameter("SelDataHeadway"));    		
                redstr = redstr.concat("&typevol=");  
                redstr = redstr.concat((request.getParameter("SelDataVol") == null) ? "-" : request.getParameter("SelDataVol")); 
                redstr = redstr.concat("&typeclass=");  
                redstr = redstr.concat((request.getParameter("SelDataClass") == null) ? "-" : request.getParameter("SelDataClass"));  				
                redstr = redstr.concat("&interval=");        	
                redstr = redstr.concat(request.getParameter("SelInterval")); 
                redstr = redstr.concat("&p_lane=");	        	
                redstr = redstr.concat(request.getParameter("SelLaneType"));  		
                redstr = redstr.concat("&destype=cache");
				redstr = redstr.concat("&token="); 
				redstr = redstr.concat(token);        			
                response.sendRedirect(redstr);
                
            }  else if(getSel.equals("10")){ 
    			
                String redstr = REPJSPweb;
                redstr = redstr.concat("ISM_TCS_RAW_DATA.jsp?");
                redstr = redstr.concat(SetKey);
                redstr = redstr.concat("&startdate=");
                redstr = redstr.concat(request.getParameter("datebox1"));
                redstr = redstr.concat("&starttime=");
                redstr = redstr.concat(request.getParameter("CBDStartHr"));
                redstr = redstr.concat(request.getParameter("CBDStartMi"));
                redstr = redstr.concat("&enddate=");
                redstr = redstr.concat(request.getParameter("datebox2"));
                redstr = redstr.concat("&endtime=");	        	
                redstr = redstr.concat(request.getParameter("CBDEndHr"));
                redstr = redstr.concat(request.getParameter("CBDEndMi"));
                redstr = redstr.concat("&equipid=");	        	
                redstr = redstr.concat(request.getParameter("SelCamID").substring(0,request.getParameter("SelCamID").indexOf("-")).trim());
                redstr = redstr.concat("&locdesc=tcs");	                      	
                //redstr = redstr.concat(request.getParameter("SelCamID").substring(request.getParameter("SelCamID").indexOf("-")+1,request.getParameter("SelCamID").length()).trim());
                redstr = redstr.concat("&p_mtype=");	        	
                redstr = redstr.concat(request.getParameter("SelIntervalType"));
                redstr = redstr.concat("&typespeed=");	        	
                redstr = redstr.concat((request.getParameter("SelDataSpeed") == null) ? "-" : request.getParameter("SelDataSpeed")); 
                redstr = redstr.concat("&typeocc=");				
                redstr = redstr.concat((request.getParameter("SelDataOcc") == null) ? "-" : request.getParameter("SelDataOcc"));    		
                redstr = redstr.concat("&typehdway="); 
                redstr = redstr.concat((request.getParameter("SelDataHeadway") == null) ? "-" : request.getParameter("SelDataHeadway"));    		
                redstr = redstr.concat("&typevolume="); 
                redstr = redstr.concat((request.getParameter("SelDataVolume") == null) ? "-" : request.getParameter("SelDataVolume")); 
                redstr = redstr.concat("&typevol=");  
                redstr = redstr.concat((request.getParameter("SelDataVol") == null) ? "-" : request.getParameter("SelDataVol")); 
                redstr = redstr.concat("&typeclass=");  
                redstr = redstr.concat((request.getParameter("SelDataClass") == null) ? "-" : request.getParameter("SelDataClass"));  				
                redstr = redstr.concat("&interval=");        	
                redstr = redstr.concat(request.getParameter("SelInterval")); 
                redstr = redstr.concat("&p_lane=");	        	
                redstr = redstr.concat(request.getParameter("SelLaneType"));  		
                redstr = redstr.concat("&destype=cache");
		redstr = redstr.concat("&token="); 
		redstr = redstr.concat(token);  			
                response.sendRedirect(redstr);	
                
            } else if(getSel.equals("11")){ 
            
                String redstr = REPJSPweb;
                redstr = redstr.concat("ISM_MCE_RAW_DATA.jsp?");
                redstr = redstr.concat(SetKey);
                redstr = redstr.concat("&startdate=");
                redstr = redstr.concat(request.getParameter("datebox1"));
                redstr = redstr.concat("&starttime=");
                redstr = redstr.concat(request.getParameter("CBDStartHr"));
                redstr = redstr.concat(request.getParameter("CBDStartMi"));
                redstr = redstr.concat("&enddate=");
                redstr = redstr.concat(request.getParameter("datebox2"));
                redstr = redstr.concat("&endtime=");	        	
                redstr = redstr.concat(request.getParameter("CBDEndHr"));
                redstr = redstr.concat(request.getParameter("CBDEndMi"));
                redstr = redstr.concat("&equipid=");	        	
                redstr = redstr.concat(request.getParameter("SelCamID").substring(0,request.getParameter("SelCamID").indexOf("-")).trim());
                redstr = redstr.concat("&locdesc=");	        	
                redstr = redstr.concat(request.getParameter("SelCamID").substring(request.getParameter("SelCamID").indexOf("-")+1,request.getParameter("SelCamID").length()).trim());
                redstr = redstr.concat("&interval=");	        	
                redstr = redstr.concat(request.getParameter("SelInterval"));
                redstr = redstr.concat("&typespeed=");	        	
                redstr = redstr.concat((request.getParameter("SelDataSpeed") == null) ? "-" : request.getParameter("SelDataSpeed")); 
                redstr = redstr.concat("&typeocc=");				
                redstr = redstr.concat((request.getParameter("SelDataOcc") == null) ? "-" : request.getParameter("SelDataOcc"));    		
                redstr = redstr.concat("&typehdway="); 
                redstr = redstr.concat((request.getParameter("SelDataHeadway") == null) ? "-" : request.getParameter("SelDataHeadway"));    		
                redstr = redstr.concat("&typevol=");  
                redstr = redstr.concat((request.getParameter("SelDataVol") == null) ? "-" : request.getParameter("SelDataVol")); 
                redstr = redstr.concat("&typeclass=");  
                redstr = redstr.concat((request.getParameter("SelDataClass") == null) ? "-" : request.getParameter("SelDataClass"));  				
                redstr = redstr.concat("&destype=cache");  
				redstr = redstr.concat("&token="); 
				redstr = redstr.concat(token); 				
                response.sendRedirect(redstr);  
            } 
        %>
    </body>
    
</html>




                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    