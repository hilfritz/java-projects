<%-- 
    Document    : RepGenTransportPlan.jsp
    Created     : Feb 8, 2012, 10:46:05 AM

    History     : 

    Date           User        Comments
    31.05.2012      HT         Modified 
--%>

<%@ include file="../../websession.jsp"%>

<html>
    
    <HEAD>
        <META HTTP-EQUIV="PRAGMA" CONTENT="NO-CACHE">
        <title>Dispatch TP 2 Page</title>
        <base target="main">
    </head>

    <%@ include file="../../webaddress2.jsp"%>

    <body>
    <%	


            String temp="";
            int dataErr = 0;
            String chkchar="";
            String temp1="";
            String tempstr="";
            String selLink="";
            String selLinkID="";
            int i, starti=0;
            int isLink=0;
            int mylength=0;
            String selM1StartDate ="";
            String selM1EndDate ="";
            String selstime1hr="", selstime1mi="",seletime1hr="", seletime1mi="";
            String selstime2hr="", selstime2mi="",seletime2hr="", seletime2mi="";
            String selstime1="", seletime1="", selstime2="", seletime2="";
            String selweekday="";
            String selsatday="";
            String selsunday="";
            String selEqtId="", selOstnId="", selSiteId="";
            String selDisplay="";

            String getSel = request.getParameter("Sel");
	     String token = (request.getParameter("token") == null) ? "00001" : request.getParameter("token");


            String SetKey = null;

            try{
                SetKey = (request.getParameter("SetKey") == null) ? Key1 : request.getParameter("SetKey");
            }catch(Exception ex){
                SetKey = Key1;
            }

            if(getSel.equals("2"))
            {

                String redstr = REPJSPweb;		
                redstr = redstr.concat("ISM_TP_TrafficCountLink.jsp?");
                redstr = redstr.concat(SetKey);
                redstr = redstr.concat("&p_sdate=");
                redstr = redstr.concat(request.getParameter("SDATE"));
                redstr = redstr.concat("&p_edate=");
                redstr = redstr.concat(request.getParameter("EDATE"));
                redstr = redstr.concat("&p_d_selected=");
                redstr = redstr.concat((request.getParameter("SelWeekDay") == null) ? "0" : request.getParameter("SelWeekDay"));
                redstr = redstr.concat((request.getParameter("SelSatDay") == null) ? "0" : request.getParameter("SelSatDay"));
                redstr = redstr.concat((request.getParameter("SelSunDay") == null) ? "0" : request.getParameter("SelSunDay"));
                redstr = redstr.concat("&p_equip_id=");
                redstr = redstr.concat(request.getParameter("EQTID"));
                redstr = redstr.concat("&p_gantry_id=");
                redstr = redstr.concat(request.getParameter("OSTNID"));
                redstr = redstr.concat("&p_site_id=");
                redstr = redstr.concat(request.getParameter("SITEID"));
                redstr = redstr.concat("&p_dir=");
                redstr = redstr.concat(request.getParameter("Direction"));
                redstr = redstr.concat("&p_cate=");
                redstr = redstr.concat(request.getParameter("selR1"));	
                redstr = redstr.concat("&P_ewaylab=");
                redstr = redstr.concat(request.getParameter("selewaylab"));				
                redstr = redstr.concat("&destype=cache");
		  redstr = redstr.concat("&token="); 
		  redstr = redstr.concat(token);

                response.sendRedirect(redstr);

            }else if(getSel.equals("4")){

                    String selDate="";
                    selDate = request.getParameter("datebox1");
                    out.println("date: " + selDate + "<br>");

                    // bypass first

                    selLink="";
                    selLink = request.getParameter("RouteLinkID");
                    if((selLink == null) || (selLink.length() == 0))
                    {
                            dataErr = 1;
                    }
                    else
                    {
                            starti=0;
                            mylength = selLink.length();
                            out.println("Link: " + selLink + " -- mylength: " + mylength  + "<br>");
                            for(i=0; i<mylength; i++)
                            {
                                    chkchar = selLink.substring(i, i+1);
                                    //out.println("chk: " + chkchar + "<br>");
                                    if(chkchar.equals(","))
                                    {
                                            temp = selLink.substring(starti, i);
                                            out.println("temp: " + temp + "<br>");
                                            if(temp.length() != 9)
                                            {
                                                    dataErr = 1;
                                            }

                                            try 
                                            {
                                                    isLink = Integer.parseInt(temp);
                                                    starti = i+1;
                                            } 
                                            catch (NumberFormatException e) 
                                            {
                                                    dataErr = 1;
                                                    out.println("temp: " + temp + "<br>");
                                            }
                                    }
                                    else if(i+1 == mylength)
                                    {
                                            temp = selLink.substring(starti, i+1);
                                            out.println("last temp: " + temp + "<br>");
                                            if(temp.length() != 9)
                                            {
                                                    dataErr = 1;
                                            }

                                            try 
                                            {
                                                    isLink = Integer.parseInt(temp);
                                            } 
                                            catch (NumberFormatException e) 
                                            {
                                                    dataErr = 1;
                                                    out.println("temp: " + temp + "<br>");
                                            }
                                    }
                            }
                    }

                    if(dataErr == 0)
                    {
                            String selTime = selDate.concat(" ");
                            selTime = selTime.concat(request.getParameter("SelHour"));
                            selTime = selTime.concat(request.getParameter("SelMinute"));

                            String redstr = REPORTweb;
                            redstr = redstr.concat("?");
                            redstr = redstr.concat(SetKey);
                            redstr = redstr.concat("&report=TP44_zcha.rdf");
                            redstr = redstr.concat("&time1=");
                            redstr = redstr.concat(selTime);
                            redstr = redstr.concat("&destype=cache");

                            if(request.getParameter("DisplayType").equals("CSV"))
                                    redstr = redstr.concat("&desformat=delimiteddata");
                            else{
                                    redstr = redstr.concat("&desformat=");
                                    redstr = redstr.concat(request.getParameter("DisplayType"));
                            }
                            redstr = redstr.concat("&p_links=");
                            redstr = redstr.concat(selLink);
				redstr = redstr.concat("&token="); 
		  		redstr = redstr.concat(token);
                            response.sendRedirect(redstr);

                    }
            }	

            else if(getSel.equals("6"))
            {
                String redstr  = REPJSPweb;
                redstr = redstr.concat("TP_NetInfoJunc.jsp?");
                redstr = redstr.concat(SetKey);
                redstr = redstr.concat("&p_site_id=");
                redstr = redstr.concat(request.getParameter("SelJuncID"));
                redstr = redstr.concat("&destype=cache");
		  redstr = redstr.concat("&token="); 
		  redstr = redstr.concat(token);
                response.sendRedirect(redstr);
            }
            else if(getSel.equals("7"))
            {

                String fname = request.getParameter("Filename");
                String nameonly="";

                nameonly = fname.substring(0,fname.length()-4);
                out.println("nameonly: " + nameonly + "<br>");		  
                response.sendRedirect(STATweb + "DisplayXls.jsp?XlsFile=" + nameonly);

            }
            else if(getSel.equals("8")){

                String redstr  = REPJSPweb;
                redstr = redstr.concat("ISM_TP_JuncCountData.jsp?");
                redstr = redstr.concat(SetKey);
                redstr = redstr.concat("&p_site_id=");
                redstr = redstr.concat(request.getParameter("SelJuncID"));
                redstr = redstr.concat("&p_date=");
                redstr = redstr.concat(request.getParameter("datebox1"));
                redstr = redstr.concat("&interval=30");
                redstr = redstr.concat("&destype=cache");
		  redstr = redstr.concat("&token="); 
		  redstr = redstr.concat(token);
                response.sendRedirect(redstr);

            }
    %>
    </body>
    
</html>