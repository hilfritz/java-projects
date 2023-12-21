<%-- 
    Document    : EditCurveInfo.jsp
    Created     : Feb 8, 2012, 10:46:05 AM
    History     : 

    Date           User        Comments
    15/05/2012      HT         Modified. 
--%>


<%@ page language="java" import="java.io.*, java.math.*, java.sql.*,java.awt.*, itpt.stm.*"  %>

<%
    String selVer = request.getParameter("SelVer");
    String selType= request.getParameter("Type");
    String latestVer = request.getParameter("LatestVer");
%>

<html>
    <head>
    <meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
    <meta name="GENERATOR" content="Microsoft FrontPage 4.0">
    <meta name="ProgId" content="FrontPage.Editor.Document">
    <title>Store Configured Performance Analysis Information Page</title>
    <%@ include file="../../webspecifics.jsp"%>

    <script language="javascript">
    function popAlert(AlertMsg){
            alert(AlertMsg);

    }

    function curvesave(){
            alert('Curve points saved!!!');
            window.close();
    }

    function popErrMsg(Msg){
            alert(Msg);
            document.location="<%=EMASDir%>EditCurveInfo.jsp?SelVer=<%=selVer%>&Type=<%=selType%>&LatestVer=<%=latestVer%>";
    }
    </script>
    </head>

    <jsp:useBean id="MYdboBean" scope="page" class="itpt.stm.DboBean"></jsp:useBean>

    <body>
        <%
                /*String deptId = (String) session.getAttribute("deptId"); 
                String accLevel = (String) session.getAttribute("accLevel"); 
                if(deptId == null){
                        response.sendRedirect(STATweb + "CheckNull.jsp");
                }
                else if(!deptId.equals("TEWG")&&(!deptId.equals("ITSC"))&&(!deptId.equals("STAT"))){
                        response.sendRedirect(STATweb + "NotAuthorise.html");
                }

                else{*/

                int i, j, starti=0;
                int xFlag=0;
                int yFlag=0;
                int mFlag=0;
                String px="";
                String py="";
                String pv="";
                String pf="";
                String chkchar="";
                String Marker="";
                String selCurve = request.getParameter("CurvePoint");

                String ax1, ax2, ax3, ax4, ax5;
                String ay1, ay2, ay3, ay4, ay5;
                String av1, av2, av3, av4;
                String strRedirect="";
                String AX, AY, AV;
                String ax, ay, av;
                int[] apx;
                int[] apy;
                int	icount=0, errFlag=0;
                int totalpt=1;
                int imark=0;
                String[] apm;
                int itemp=0;
                int dataErr=0, intvalue=0;
                float floatvalue=0;

                for(i=1; i<6; i++){
                        AX = "AX";	AX = AX.concat("" + i);
                        ax = "ax";	ax = ax.concat("" + i);
                        ax = request.getParameter(AX);

                        if((ax == null || ax.length() == 0) || ax.equals("")){
                                dataErr = 1;
                                %>
                                        <script>popErrMsg('Data Error: Please fill in all the fields')</script>
                                <%
                        }

                        try {
                                intvalue = Integer.parseInt(ax);
                                } catch (NumberFormatException e) {
                                        dataErr=1;
                                        %>
                                                <script>popErrMsg('Wrong Data Format: Must be Integer number(s)')</script>
                                        <%
                                }

                        AY = "AY";	AY = AY.concat("" + i);
                        ay = "ay";	ay = ay.concat("" + i);
                        ay = request.getParameter(AY);

                        if((ay == null || ay.length() == 0) || ay.equals("")){
                                dataErr = 1;
                                %>
                                        <script>popErrMsg('Data Error: Please fill in all the fields')</script>
                                <%
                        }
                        try {
                                intvalue = Integer.parseInt(ay);
                                } catch (NumberFormatException e) {
                                        dataErr=1;
                                        %>
                                                <script>popErrMsg('Wrong Data Format: Must be Integer number(s)')</script>
                                        <%
                                }
                }

                for(i=1; i<5; i++){
                        AV = "AV";	AV = AV.concat("" + i);
                        av = "av";	av = av.concat("" + i);
                        av = request.getParameter(AV);

                        if((av == null || av.length() == 0) || av.equals("")){
                                dataErr = 1;
                                %>
                                        <script>popErrMsg('Data Error: Please fill in all the fields')</script>
                                <%
                        }

                        try {
                                floatvalue = Float.parseFloat(av);
                        } 
                        catch (Exception e) 
                        {
                                dataErr=1;
                                %>
                                        <script>popErrMsg('Wrong Data Format: Must be number(s)')</script>
                                <%
                        }
                }

                //if(dataErr == 0){
                        ax1 = request.getParameter("AX1");	ay1 = request.getParameter("AY1");
                        ax2 = request.getParameter("AX2");	ay2 = request.getParameter("AY2");
                        ax3 = request.getParameter("AX3");	ay3 = request.getParameter("AY3");
                        ax4 = request.getParameter("AX4");	ay4 = request.getParameter("AY4");
                        ax5 = request.getParameter("AX5");	ay5 = request.getParameter("AY5");
                        av1 = request.getParameter("AV1");	av3 = request.getParameter("AV3");
                        av2 = request.getParameter("AV2");	av4 = request.getParameter("AV4");

                        strRedirect = "EditCurveInfo.jsp?Type=";
                        if (selType != null)
                        {
                                strRedirect = strRedirect.concat(selType);	
                        }
                        strRedirect = strRedirect.concat("&SelVer=");
                        if (selVer != null)
                        {
                                strRedirect = strRedirect.concat(selVer);
                        }
                //}

                if((selCurve == null)||(selCurve.length() < 10)){
                %>
                        <script>popAlert('Invalid curve point!!')</script>
                        <meta http-equiv=refresh content=1;url="<%=strRedirect%>">
                <%
                }
                else{
                strRedirect = "";

                apx = new int[100];
                apy = new int[100];
                apm = new String[100];


                for(i=0; i<100; i++){
                        apm[i] = "0";
                }

                for(i=0; i<selCurve.length(); i++){
                        chkchar = selCurve.substring(i, i+1);
                        if(chkchar.equals("(")){
                                xFlag=1;
                                starti = i+1;
                        }
                        else if(chkchar.equals(",")){
                                if(xFlag == 1){
                                        px = selCurve.substring(starti, i);
                                        //out.println("x: " + px + "   ");
                                        try {
                                                        apx[icount] = Integer.parseInt(px);
                                                }
                                        catch (NumberFormatException e)
                                                {
                                                        errFlag = 1;
                                                        %>
                                                        <script>popErrMsg('Invalid curve point')</script>
                                                        <%
                                                }
                                        xFlag = 0;
                                        yFlag = 1;
                                        starti = i+1;
                                }// if(xFlag == 1){
                        }// else if(chkchar.equals(",")){
                        else if(chkchar.equals(")")){
                                if(yFlag == 1){
                                        py = selCurve.substring(starti, i);
                                        //out.println("y: " + py + "<br>");
                                        try {
                                                        yFlag = 0;
                                                        apy[icount++] = Integer.parseInt(py);
                                                }
                                        catch (NumberFormatException e)
                                                {
                                                        errFlag = 1;
                                                        %>
                                                        <script>popErrMsg('Invalid curve point')</script>
                                                        <%
                                                }
                                }// if

                        }// else if(chkchar.equals(")")){
                        else{
                                try {
                                        itemp = Integer.parseInt(chkchar);
                                        } 
                                catch (NumberFormatException e) {
                                        errFlag = 1;	
                                        %>
                                        <script>popErrMsg('Invalid curve point')</script>
                                        <%
                                }// catch (NumberFormatException e) {
                        }// else
                }// for(i=0; i<selCurve.length() && errFlag==0 ; i++){

                if((dataErr == 0)&&(errFlag == 0)){

                String showstr="";
                String sql="";
                String filever="";
                String S_No="";
                String FLAG="";
                String ptX="";
                String ptY="";
                String ptStr="";

                int	start=0;

                if(selVer.equals("0")) selVer= latestVer;

                try{
                        MYdboBean.makeConnection();	
                        PreparedStatement ps=null;

                        //if(!selVer.equals("1")){
                                sql = "delete From dbo.TEWG_CURVE where SYSTEM='";
                                sql = sql.concat(selType);
                                sql = sql.concat("' AND VERSION=");
                                sql = sql.concat(selVer);

                                try{
                                        ps = MYdboBean.getps(sql);
                                        ps.executeUpdate();
                                }catch(Exception e){
                                    MYdboBean.takeDown();
                                    e.printStackTrace();
                                }
                        //}

                        // write curve point x-y cordinates into database
                        i=0; imark=0;
                        while(i<icount){
                                sql = "insert into dbo.TEWG_CURVE (SYSTEM, VERSION, X, Y, FLAG) VALUES (?, ?, ?, ?, 0)"; 
                                try{
                                        ps = MYdboBean.getps(sql);
                                        ps.setString(1, selType);
                                        ps.setString(2, selVer);
                                        px = "" + apx[i];
                                        ps.setString(3, px);
                                        py = "" + apy[i];
                                        ps.setString(4, py);
                                        ps.executeUpdate();
                                        i++;

                                }catch(Exception e){
                                    MYdboBean.takeDown();
                                    e.printStackTrace();
                                }
                        }

                        // write level points & vc values (point 1 to 4 only) into database
                        for(i=1; i<5; i++){
                                sql = "insert into dbo.TEWG_CURVE (SYSTEM, VERSION, X, Y, FLAG, VC_VALUE) VALUES (?, ?, ?, ?, ?, ?)"; try{		
                                        ps = MYdboBean.getps(sql);
                                        ps.setString(1, selType);
                                        ps.setString(2, selVer);
                                        if(i==1){		px = "" + ax1;	py = "" + ay1;	pv = av1;	pf = "A";}
                                        else if(i==2){	px = "" + ax2;	py = "" + ay2;	pv = av2;	pf = "B";}
                                        else if(i==3){	px = "" + ax3;	py = "" + ay3;	pv = av3;	pf = "C";}
                                        else if(i==4){	px = "" + ax4;	py = "" + ay4;	pv = av4;	pf = "D";}
                                        ps.setString(3, px);
                                        ps.setString(4, py);
                                        ps.setString(5, pf);
                                        ps.setString(6, pv);
                                        ps.executeUpdate();
                                }catch(Exception e){
                                    MYdboBean.takeDown();
                                    e.printStackTrace();
                                }
                        }

                        // write level point & vc value of point 5 only into database
                        sql = "insert into dbo.TEWG_CURVE (SYSTEM, VERSION, X, Y, FLAG) VALUES (?, ?, ?, ?, ?)"; 
                        try{
                                ps = MYdboBean.getps(sql);
                                ps.setString(1, selType);
                                ps.setString(2, selVer);
                                px = "" + ax5;	py = "" + ay5;
                                ps.setString(3, px);
                                ps.setString(4, py);
                                ps.setString(5, "E");	
                                ps.executeUpdate();
                        }catch(Exception e){
                            MYdboBean.takeDown();
                            e.printStackTrace();
                        }
                }catch(Exception e){
                    MYdboBean.takeDown();
                    e.printStackTrace();
                }
                //MYdboBean.takeDown();

        %>
                <script>curvesave()</script>

        <%
                }// if(dataErr == 0)

                }// else for if((selCurve == null)||(selCurve.length() < 10)){
        %>

    </body>

</html>

