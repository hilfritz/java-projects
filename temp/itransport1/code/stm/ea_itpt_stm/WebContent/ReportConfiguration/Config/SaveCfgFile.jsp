<%-- 
    Document    : SaveCfgFile.jsp
    History     : 

    Date           User        Comments
    15/05/2012      HT         Modified the script.
--%>

<%@ include file="../../websession.jsp"%>

<%
   List accessLevelList = new ArrayList();
   accessLevelList.add(AccessLevelCode.ADMINISTRATOR.getKey());
   accessLevelList.add(AccessLevelCode.NORMAL_USER.getKey());
   if (!sessionUtil.checkAccessLevel(accessLevelList, true))
     return;

   String ReportName= request.getParameter("ReportName");
    String ReportVer = request.getParameter("ReportVer");
    String LatestVer = request.getParameter("LatestVer");
    String ReportS_No= request.getParameter("ReportS_No");
    String strq = request.getQueryString();
%>

<html>
    <head>
        <meta name="GENERATOR" content="Microsoft FrontPage 4.0">
        <title>Show Route List version</title>
        <link type="text/css" href="../../css/jspPages.css" rel="Stylesheet"/>  
    </head>

    <%@ include file="../../webspecifics.jsp"%>
    
    <script language="javascript">
        function popCfgSaved(AlertMsg){
            alert(AlertMsg);
            document.location="<%=ReportConfigDir%>EditCfg.jsp?ReportName=<%=ReportName%>&ReportS_No=<%=ReportS_No%>";
        }
    </script>

    <jsp:useBean id="MYdboBean" scope="page" class="itpt.stm.DboBean"></jsp:useBean>

    <body>

    <%
        String sql="";
        int	i, j, totalFile=0, starti=0, endi=0, ReadName=0;;

        String routeFile[];
        String SelRouteFile[];
        String SelRouteVer[];

        String filename="";
        String strName="";
        String temp="", strtemp="", strChar="";
        PreparedStatement ps1=null;

        routeFile = new String[100];
        SelRouteFile = new String[100];
        SelRouteVer = new String[100];

        for(i=0; i<100; i++){
                routeFile[i] = "";
                SelRouteFile[i] = "";
                SelRouteVer[i] = "";
        }

        // ********************* get update date ************************** //
        java.util.Calendar currcal = java.util.Calendar.getInstance();
        int currDay = currcal.get(currcal.DAY_OF_MONTH);
        int currMon = currcal.get(currcal.MONTH);
        int currYer = currcal.get(currcal.YEAR);
        currMon = currMon + 1;

        String tempday="";
        String tempmon="";
        String updatedate="";

        if(currMon < 10)	tempmon="0";
        tempmon = tempmon.concat("" + currMon);

        if(currDay < 10)	tempday="0";
        tempday = tempday.concat("" + currDay);

        updatedate = tempday;
        updatedate = updatedate.concat("/");
        updatedate = updatedate.concat("" + tempmon);
        updatedate = updatedate.concat("/");
        updatedate = updatedate.concat("" + currYer);
        /************************************************************************/

        for(i=0; strq != null && i<strq.length(); i++){
                strtemp = strq.substring(i, i+1);
                if((ReadName == 1)&& !(strtemp.equals("&"))){
                        strChar = strChar.concat(strtemp);	
                }

                if(strtemp.equals("&")){
                        starti = i+1;
                        if(ReadName == 1){
                                if(strName.equals("SelRouteFiles")){
                                        routeFile[totalFile++] = strChar;
                                }
                                ReadName = 0;
                                strChar = "";
                        }
                }
                else if(strtemp.equals("=")){
                        endi = i;	
                        strName = strq.substring(starti, endi);
                        //out.println("Var: " + strName + "<br>");
                        ReadName=1;
                }
        }

        int selCount=0, routeLen=0;
        strtemp=""; strChar="";
        for(i=0; i<totalFile; i++){
                //out.println("Name: " + routeFile[i]);
                routeLen = routeFile[i].length();
                strtemp=""; strChar="";
                for(j=0; j<routeLen; j++){
                        strtemp = routeFile[i].substring(j, j+1);
                        if(!(strtemp.equals("*"))){
                                strChar = strChar.concat(strtemp);	
                        }
                        else{
                                SelRouteFile[selCount] = strChar;
                                SelRouteVer[selCount] = routeFile[i].substring(j+1,routeLen);
                                //out.println(" *** route: " + SelRouteFile[selCount] + " ver: " + SelRouteVer[selCount] + "<br>");
                                selCount++;
                        }
                }
        }

        // ********************* insert new configuration file version into db ************************** //
        // copy all route information from previous version into new configuration file
        try{
                temp = "(select route_file from dbo.TM_CONFIG_DATA where reportname='";
                temp = temp.concat(ReportName);
                temp = temp.concat("' AND VERSION=");
                temp = temp.concat(ReportVer);
                temp = temp.concat(")");

                sql = "insert into dbo.TM_CONFIG_DATA (REPORTNAME,S_NO,VERSION,UPDATE_DATE,ROUTE_FILE) VALUES('";
                sql = sql.concat(ReportName);
                sql = sql.concat("',");
                sql = sql.concat(ReportS_No);
                sql = sql.concat(",");
                sql = sql.concat(LatestVer);
                sql = sql.concat(", to_date('");
                sql = sql.concat(updatedate);
                sql = sql.concat("','DD/MM/YYYY'), ");
                sql = sql.concat(temp);
                sql = sql.concat(")");
                MYdboBean.setSQLQuery(sql);	
                MYdboBean.makeConnection();
                if(MYdboBean.checkStatement()){
                        MYdboBean.RunUpdate();
                        MYdboBean.cleanup();
                }
        }catch(Exception e){
            MYdboBean.takeDown();
            e.printStackTrace();
        }
        MYdboBean.takeDown();
        /**************************************************************************************/

        //out.println("Write 1st ok! <br>");

        /************* Add newly selected route files into the latest config file *************/

        //insert into table(select route_file from dbo.TM_CONFIG_DATA where reportname='ERP TRIGGER' AND VERSION=3) (FILENAME, FILE_VER) VALUES ('phase2A-7',1)

        try{
                MYdboBean.makeConnection();
                for(i=0; i<selCount; i++){
                        sql = "insert into table(select route_file from dbo.TM_CONFIG_DATA where reportname='";
                        sql = sql.concat(ReportName);
                        sql = sql.concat("' AND VERSION=");
                        sql	= sql.concat(LatestVer);
                        sql = sql.concat(") (FILENAME, FILE_VER) VALUES ('");
                        sql = sql.concat(SelRouteFile[i]);
                        sql = sql.concat("',");
                        sql = sql.concat(SelRouteVer[i]);
                        sql = sql.concat(")");

                        //out.println("sql:" + sql + "<br>");

                        MYdboBean.setSQLQuery(sql);
                        if(MYdboBean.checkStatement()){											
                                MYdboBean.RunUpdate();
                        }
                        MYdboBean.cleanup();
                }
        }catch(Exception e){
            MYdboBean.takeDown();
            e.printStackTrace();
        }
        MYdboBean.takeDown();
        /**************************************************************************************/
    %>

    <script>popCfgSaved('Configuration File Saved!!')</script>

    </body>
    
</html>
