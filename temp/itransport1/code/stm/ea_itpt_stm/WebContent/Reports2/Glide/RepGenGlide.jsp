<%-- 
    Document    : DispatchGLL2.jsp
    Created     : Feb 8, 2012, 10:46:05 AM
    Author      : Harvy Torres
    Description : Dispatching the Glide Report Page
    History     : 

    Date           User        Comments
    22.05.2012      HT         Modified. 
--%>

<%@ include file="../../websession.jsp"%>

<html>
    
    <head>
        <meta HTTP-EQUIV="PRAGMA" CONTENT="NO-CACHE">
        <title>Dispatch GLIDE Report</title>
        <base target="main">
    </head>
    
    <%@ include file="../../webaddress2.jsp" %>
    
    <body>
        <%

            String getSel = request.getParameter("Sel");
			String token = (request.getParameter("token") == null) ? "00001" : request.getParameter("token");

            if(getSel.equals("1")){

                String redstr = REPJSPweb;

                if(request.getParameter("SelQuarter").equals("")){
                    redstr = redstr.concat("ISM_Intersection_Inventory_Quaterly_Report.jsp?");
                    redstr = redstr.concat(Key1);
                    redstr = redstr.concat("&destype=cache");		
                }
                else{
                    redstr = redstr.concat("glide36_q_zcha.jsp?");
                    redstr = redstr.concat(Key1);
                    redstr = redstr.concat("&p_selectedquarter=");
                    redstr = redstr.concat(request.getParameter("SelQuarter"));
                    redstr = redstr.concat("&destype=cache");
                }
				redstr = redstr.concat("&token="); 
				redstr = redstr.concat(token);
                response.sendRedirect(redstr);

            }else if(getSel.equals("2")){

                String redstr = REPJSPweb;
                redstr = redstr.concat("ISM_SA_Fault_Detector_Report.jsp?");
                redstr = redstr.concat(Key1);
                redstr = redstr.concat("&p_interval=");
                redstr = redstr.concat(request.getParameter("SelInterval"));
                redstr = redstr.concat("&p_com=");
                redstr = redstr.concat(request.getParameter("R1"));
                redstr = redstr.concat("&destype=cache");
				redstr = redstr.concat("&token="); 
				redstr = redstr.concat(token);
                response.sendRedirect(redstr);
            }
        %>

    </body>
</html>




