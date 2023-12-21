<%-- 
    Document    : DispatchADM2.jsp
    Created     : Feb 8, 2012, 10:46:05 AM
    Author      : Harvy Torres
    Description : Dispatching the Admin Report Page
    History     : 

    Date           User        Comments
    15/05/2012      HT         Modified. 
--%>

<%@ include file="../../websession.jsp"%>

<html>
    
    <head>
        <meta HTTP-EQUIV="PRAGMA" CONTENT="NO-CACHE">
        <title>Dispatch Admin Level 2 Page</title>
        <base target="main">
    </head>

    <%@ include file="../../webaddress.jsp"%>

    <body>

        <% 
            // ********** redirect string formattion ************* //
            String redstr = null;

            String getSel = request.getParameter("Sel");

            if(getSel.equals("1")){

                redstr = REPORTweb;			
                redstr = redstr.concat("?");
                redstr = redstr.concat(Key1);
                redstr = redstr.concat("&report=ISM_ADM_InactiveUserSum.rdf");
                redstr = redstr.concat("&p_totalmonth=");
                redstr = redstr.concat(request.getParameter("monthtime"));
                redstr = redstr.concat("&p_totalday=");
                redstr = redstr.concat(request.getParameter("daytime"));
                redstr = redstr.concat("&destype=cache");

                if(request.getParameter("DisplayType").equals("CSV")){
                        redstr = redstr.concat("&desformat=delimiteddata");}
                else{
                        redstr = redstr.concat("&desformat=");
                        redstr = redstr.concat(request.getParameter("DisplayType"));
                }		

                response.sendRedirect(redstr);

            }
            else if(getSel.equals("2")){

                redstr = REPORTweb;			
                redstr = redstr.concat("?");
                redstr = redstr.concat(Key1);
                if(request.getParameter("rptno").equals("1")){
                        redstr = redstr.concat("&report=ISM_ADM_GroupFuncAccessSum.rdf");
                        redstr = redstr.concat("&p_group_id=");
                        redstr = redstr.concat(request.getParameter("selGroup"));
                }
                else  
                {
                        redstr = redstr.concat("&report=ISM_ADM_UserFuncAccessSum.rdf");
                        redstr = redstr.concat("&p_user_id=");
                        redstr = redstr.concat(request.getParameter("selUser"));
                }
                redstr = redstr.concat("&destype=cache");

                if(request.getParameter("DisplayType").equals("CSV")){
                        redstr = redstr.concat("&desformat=delimiteddata");}
                else{
                        redstr = redstr.concat("&desformat=");
                        redstr = redstr.concat(request.getParameter("DisplayType"));
                }	

                response.sendRedirect(redstr);	
            }
            else if(getSel.equals("3")){

                redstr = REPORTweb;			
                redstr = redstr.concat("?");
                redstr = redstr.concat(Key1);

                if(request.getParameter("rptno").equals("1")){
                    redstr = redstr.concat("&report=ISM_ADM_AuditTrail_Action.rdf");
                }
                else  
                {
                    redstr = redstr.concat("&report=ISM_ADM_AuditTrail_Frequency.rdf");
                }

                redstr = redstr.concat("&p_sdate=");
                redstr = redstr.concat(request.getParameter("datebox1"));
                redstr = redstr.concat("&p_edate=");
                redstr = redstr.concat(request.getParameter("datebox2"));
                redstr = redstr.concat("&p_stime=");
                redstr = redstr.concat(request.getParameter("StartHr")+":"+request.getParameter("StartMi"));
                redstr = redstr.concat("&p_etime=");
                redstr = redstr.concat(request.getParameter("EndHr")+":"+request.getParameter("EndMi"));
                redstr = redstr.concat("&destype=cache");

                if(request.getParameter("DisplayType").equals("CSV")){
                        redstr = redstr.concat("&desformat=delimiteddata");}
                else{
                        redstr = redstr.concat("&desformat=");
                        redstr = redstr.concat(request.getParameter("DisplayType"));
                }	

                response.sendRedirect(redstr);

            }
        %>

    </body>
    
</html>




