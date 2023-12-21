<%-- 
    Document    : RepGenEMASPlanning.jsp
    History     : 

    Date           User        Comments
    20.06.2012      HT         Modified. 
--%>

<%@ include file="../../websession.jsp"%>

<html>

    <head>
        <meta HTTP-EQUIV="PRAGMA" CONTENT="NO-CACHE">
        <title>EMAS Dispatch Report</title>
        <base target="_blank">
    </head>

    <%@ include file="../../webaddress.jsp"%>

    <body>

    <%
        String redirectStr="";
        String selStartDate="";
        String selStartTime = "";
        String selEndTime = "";
        String selEwayDir = ""; 
        String selDataSource = "";
        String selStartKM = "";
        String selEndKM = "";
        String seltime1="";
        String seltime2="";
        String selCurve="";
        String selCurveVer="";
        String chkchar="";
        String temp="";
        String myLink="";
        int starti=0;
        int dataErr=0;
        int chkvalue=0;
        int isLink=0;
        int errFlag=0, i;

        String SetKey = request.getParameter("SetKey");

        String sel="";
        sel = request.getParameter("Sel");

        if(sel.equals("1")){
            selStartDate = request.getParameter("datebox1");
            selEwayDir = request.getParameter("SelExpWay");
            selDataSource = request.getParameter("SelDataSource");
            selStartTime = request.getParameter("SelStartTime");
            selEndTime = request.getParameter("SelEndTime");
            selStartKM = request.getParameter("SelStartKM");
            selEndKM = request.getParameter("SelEndKM");
            selCurveVer = request.getParameter("SelCurveVer");

            try {
                chkvalue = Integer.parseInt(selStartKM);
            } catch (NumberFormatException e) {
                e.printStackTrace();
            }

            try {
                chkvalue = Integer.parseInt(selEndKM);
            } catch (NumberFormatException e) {
                e.printStackTrace();
            }

            seltime1 = selStartTime;
            seltime2 = selEndTime;

            redirectStr = EMASDir;
            redirectStr = redirectStr.concat("CurvePlot.jsp?Date=" + selStartDate + "&time1=" + seltime1 + "&time2=" + seltime2 + "&StartKM=" + selStartKM + "&EndKM=" + selEndKM + "&SetKey=" + SetKey);
            redirectStr = redirectStr.concat("&DSN=");
            redirectStr = redirectStr.concat(selDataSource);

            String ewaycode="";
            String ewaydir="";

            ewaycode = selEwayDir.substring(0, 1);
            ewaydir = selEwayDir.substring(1, 2);

            redirectStr = redirectStr.concat("&EwayCode=" + ewaycode);
            redirectStr = redirectStr.concat("&EwayDir=" + ewaydir);
            redirectStr = redirectStr.concat("&CurveVer=" + selCurveVer);

            response.sendRedirect(redirectStr);
            
        }else if(sel.equals("2")){
                
            String startD = request.getParameter("datebox1");
            String endD = request.getParameter("datebox2");
            String selCapacity = request.getParameter("SelCapacity");
            String selInterval = request.getParameter("Interval");
            String selLink	= request.getParameter("RouteLinkID");
            String selLOSVer = request.getParameter("SelLOSVer");

            try {
                chkvalue = Integer.parseInt(selCapacity);
            } catch (NumberFormatException e) {
                e.printStackTrace();
            }

            if(dataErr == 0){
                int mylength=0;
                if((selLink == null) || (selLink.length() == 0)){
                    dataErr = 1;
                }
                else{
                    starti=0;
                    mylength = selLink.length();
                    for(i=0; i<mylength; i++){
                        chkchar = selLink.substring(i, i+1);
                        if(chkchar.equals(",")){
                            temp = selLink.substring(starti, i);

                            if(temp.length() != 9){
                                dataErr = 1;
                            }
                            try {
                                isLink = Integer.parseInt(temp);
                                starti = i+1;
                            } catch (NumberFormatException e) {
                                e.printStackTrace();
                            }
                        }
                        else if(i+1 == mylength){
                            temp = selLink.substring(starti, i+1);
                            if(temp.length() != 9){
                                %>
                                <script>alert('Link ID error: length error')</script>
                                <%
                            }
                            try {
                                isLink = Integer.parseInt(temp);
                            } catch (NumberFormatException e) {
                                e.printStackTrace();
                            }
                        }
                    }
                }
            }


            if(errFlag == 1){
            %>
                    <script>alert('Link ID error: Invalid link id(s)')</script>
            <%
            }

            if((dataErr == 0)&&(errFlag == 0)){
                    redirectStr = EMASDir;
                    redirectStr = redirectStr.concat("ArtCurvePlot.jsp?StartDate=");
                    redirectStr = redirectStr.concat(startD);
                    redirectStr = redirectStr.concat("&EndDate=");
                    redirectStr = redirectStr.concat(endD);
                    redirectStr = redirectStr.concat("&Capacity=");
                    redirectStr = redirectStr.concat(selCapacity);
                    redirectStr = redirectStr.concat("&Interval=");
                    redirectStr = redirectStr.concat(selInterval);
                    redirectStr = redirectStr.concat("&RouteLinkID=");
                    redirectStr = redirectStr.concat(selLink);
                    redirectStr = redirectStr.concat("&SelLOSVer=");
                    redirectStr = redirectStr.concat(selLOSVer);

                    response.sendRedirect(redirectStr);
            }
        }

    %>

    </body>
    
</html>




