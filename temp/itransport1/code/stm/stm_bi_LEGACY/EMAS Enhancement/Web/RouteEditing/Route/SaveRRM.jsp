<%-- 
    Document    : SaveRRM.jsp
    History     : 
    
    Date           User        Comments
    15.05.2012      HT         Modified. 
--%>

<%@ include file="../../websession.jsp"%>

<%
   List accessLevelList = new ArrayList();
   accessLevelList.add(AccessLevelCode.ADMINISTRATOR.getKey());
   accessLevelList.add(AccessLevelCode.NORMAL_USER.getKey());
   if (!sessionUtil.checkAccessLevel(accessLevelList, true))
     return;
%>

<html>
    <head>
        <meta http-equiv="Content-Language" content="en-us">
        <meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
        <meta name="GENERATOR" content="Microsoft FrontPage 4.0">
        <meta name="ProgId" content="FrontPage.Editor.Document">
        <title>Traffic Management - Save ERP Trigger Repoprt Route Mapping Configuration Page</title>
        <link type="text/css" href="../../css/jspPages.css" rel="Stylesheet"/>
    </head>
    
    <%@ include file="../../webspecifics.jsp"%>

    <script language="javascript">
        function popAlert(AlertMsg){
                alert(AlertMsg);

        }
    </script>

    <jsp:useBean id="MYdboBean" scope="page" class="itpt.stm.DboBean"></jsp:useBean>


    <body>
    <%
            String temp="";
            String sql = "";
            String[] name = new String[100];
            String[] value= new String[100];
            String chkchar="";

        String strq=request.getQueryString();
        String repname=request.getParameter("RepName");
        String update_subtblno="";
        String update_value="";
        int	maperr=0;
        //out.println("<br><br>strq: " + strq);
        /*		strq: AYE1=phase6-aye&BENDEMEER+ROADl=phase2A-6&CTE1=phase6-cte1&CTE2=phase6-cte2&CTE3=phase6-cte3&DUNEARN+ROADl=phase2A-6&ECP1=phase6-ecp1&ECP2=phase6-ecp2&ECP3=phase6-ecp3&KALLANG+ROADl=phase2A-5&PIE%28ADAM%291=phase6-pie2&PIE%28KALLANG%29l=phase6-pie1&RESTRICTED+ZONE+ON+SATURDAYS1=phase6-1&RESTRICTED+ZONE+ON+WEEKDAYSl=phase6-1&THOMSON+ROAD1=phase2A-4&Submit=Save 
    */
        int i, j=0;
        int nameflag=0, valueflag=0;

        for(i=0; i<100; i++){
                name[i] = "";
                value[i]= "";
        }

        for(i=0; i<strq.length()-1; i++){
                chkchar = strq.substring(i, i+1);
                if(chkchar != null){
                        if(chkchar.equals("=")){
                                nameflag = 1;
                                valueflag = 0;
                        }
                        else if(chkchar.equals("&")){
                                valueflag = 1;
                                nameflag = 0;
                                j++;
                        }
                        else{
                                if(nameflag == 0)
                                        name[j] = name[j].concat(chkchar);
                                if(nameflag == 1 && valueflag==0){
                                        value[j] = value[j].concat(chkchar);
                                }
                        }
                }
        }

        try{
                MYdboBean.makeConnection();

                for(i=0; i<j; i++){
                        temp = name[i].substring(name[i].length()-1, name[i].length());
                        if(temp.equals("2")){
                                if((value[i-1].equals(value[i]))||(value[i].equals(value[i+1]))||(value[i-1].equals(value[i+1]))){
                                maperr = 1;
                                %>
                                        <script>popAlert('Invalid route mapping')</script>
                                        <meta http-equiv=refresh content=1;url="<%=RouteEditDir%>RepRouteMapList.jsp">
                                <%		
                                }
                                else{
                                        update_subtblno = name[i-1].substring(0, name[i-1].length()-1);
                                        update_value = value[i-1];

                                        sql = "update dbo.REPORT_ROUTE_MAPPING Set ROUTE1='";
                                        sql	= sql.concat(update_value);
                                        sql = sql.concat("' where SUB_TABLE_NO='");
                                        sql = sql.concat(name[i].substring(0, name[i].length()-1));
                                        sql = sql.concat("' AND REPORT='");
                                        sql = sql.concat(repname);
                                        sql = sql.concat("'");

                                        MYdboBean.setSQLQuery(sql);
                                        if(MYdboBean.checkStatement()){											
                                        //	if(MYdboBean.RunQuery()){
                                                if(MYdboBean.RunUpdate()){
                                                        MYdboBean.getNextRec();
                                                }
                                        }

                                        update_subtblno = name[i].substring(0, name[i].length()-1);
                                        update_value = value[i];
                                        sql = "update dbo.REPORT_ROUTE_MAPPING Set ROUTE2='";
                                        sql = sql.concat(update_value);
                                        sql = sql.concat("' where SUB_TABLE_NO='");
                                        sql = sql.concat(name[i].substring(0, name[i].length()-1));
                                        sql = sql.concat("' AND REPORT='");
                                        sql = sql.concat(repname);
                                        sql = sql.concat("'");

                                        MYdboBean.setSQLQuery(sql);
                                        if(MYdboBean.checkStatement()){											
                                        //	if(MYdboBean.RunQuery()){
                                                if(MYdboBean.RunUpdate()){
                                                        MYdboBean.getNextRec();
                                                }
                                        }
                                }// else 
                        }// if(temp.equals("2")){
                        else if(temp.equals("3")){
                                if(maperr == 0){
                                        update_subtblno = name[i].substring(0, name[i].length()-1);
                                        update_value = value[i];
                                        sql = "update dbo.REPORT_ROUTE_MAPPING Set ROUTE3='";
                                        sql = sql.concat(update_value);
                                        sql = sql.concat("' where SUB_TABLE_NO='");
                                        sql = sql.concat(name[i].substring(0, name[i].length()-1));
                                        sql = sql.concat("' AND REPORT='");
                                        sql = sql.concat(repname);
                                        sql = sql.concat("'");

                                        MYdboBean.setSQLQuery(sql);
                                        if(MYdboBean.checkStatement()){											
                                                //if(MYdboBean.RunQuery()){
                                                if(MYdboBean.RunUpdate()){
                                                        MYdboBean.getNextRec();
                                                }
                                        }
                                }// if
                        }// else
                }// for
        }catch(Exception e){
            MYdboBean.takeDown();
            e.printStackTrace();
        }
        MYdboBean.takeDown();


        if(maperr == 0){
        %>
                <script>popAlert('Report Route Mapping completed')</script>
                <meta http-equiv=refresh content=1;url="<%=RouteEditDir%>RepRouteMapList.jsp">
        <%
        }
       
    %>

    </body>

</html>
