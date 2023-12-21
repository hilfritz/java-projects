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
            int	i, totalRouteFile=0;

            String routeFile[];
            String routeVer[];
            String routeDel[];
            String filename="";
            String temp="";
            PreparedStatement ps1=null;

            routeFile = new String[100];
            routeVer = new String[100];
            routeDel = new String[100];

            for(i=0; i<100; i++){
                    routeFile[i] = "";
                    routeVer[i] = "";
                    routeDel[i] = "";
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

                    //out.println("Report: " + ReportName + " - Version: " + ReportVer + "<br>");

            /************** Get route file information from route configuration ********************/

            sql = "SELECT DISTINCT p.filename FROM dbo.TM_CONFIG_DATA t, table(t.ROUTE_FILE) p where REPORTNAME='";
            sql = sql.concat(ReportName);
            sql = sql.concat("' AND VERSION=");
            sql = sql.concat(ReportVer);
            sql = sql.concat(" order by filename");

            i = 0;
            MYdboBean.setSQLQuery(sql);	
            try{
                    MYdboBean.makeConnection();												
                    if(MYdboBean.checkStatement()){											
                            if(MYdboBean.RunQuery()){											
                                    while(MYdboBean.getNextRec()){									
                                            filename= MYdboBean.getStrColumn("filename");
                                            temp = "Del";
                                            temp = temp.concat(filename);
                                            //out.println("Del: " + temp);
                                            routeFile[i] = filename;
                                            routeVer[i] = request.getParameter(filename);
                                            routeDel[i] = request.getParameter(temp);
                                            //out.println("--- value: " + routeDel[i]  + "<br>");
                                            i++;
                                    }
                                    totalRouteFile = i;
                            }
                    }
            }catch(Exception e){
                MYdboBean.takeDown();
                e.printStackTrace();
            }
            MYdboBean.takeDown();

            for(i=0; i<totalRouteFile; i++){

            }
    /**************************************************************************************/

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

                    MYdboBean.makeConnection();	
                    MYdboBean.setSQLQuery(sql);	
                    ps1 = MYdboBean.getps(sql);
                    ps1.executeUpdate();
                    //out.println("ps1: " + sql + "<br>");
            }catch(Exception e){
                MYdboBean.takeDown();
                e.printStackTrace();
            }
            MYdboBean.takeDown();
            /**************************************************************************************/

            try{
                    MYdboBean.makeConnection();

                    for(i=0; i<totalRouteFile; i++){
                            //if(routeDel[i].equals("ON")){
                            if(routeDel[i] != null){
                                    sql = "delete from table(select route_file from dbo.TM_CONFIG_DATA where reportname='";
                                    sql = sql.concat(ReportName);
                                    sql = sql.concat("' AND VERSION=");
                                    sql	= sql.concat(LatestVer);
                                    sql = sql.concat(") where filename='");
                                    sql = sql.concat(routeFile[i]);
                                    sql = sql.concat("'");
                            }
                            else{
                                    sql = "update table(select route_file from dbo.TM_CONFIG_DATA where reportname='";
                                    sql = sql.concat(ReportName);
                                    sql = sql.concat("' AND VERSION=");
                                    sql	= sql.concat(LatestVer);
                                    sql = sql.concat(") set file_ver=");
                                    sql	= sql.concat(routeVer[i]);
                                    sql = sql.concat(" where filename='");
                                    sql = sql.concat(routeFile[i]);
                                    sql = sql.concat("'");
                            }
                            //out.println("sql: " + sql + "<br>");
                            MYdboBean.setSQLQuery(sql);
                            if(MYdboBean.checkStatement()){											
                            //	MYdboBean.RunQuery();
                                    MYdboBean.RunUpdate();
                            }
                    }
            }catch(Exception e){
                MYdboBean.takeDown();
                e.printStackTrace();
            }
            MYdboBean.takeDown();		
        %>

        <script>popCfgSaved('Configuration File Saved!!')</script>

    </body>
    
</html>
