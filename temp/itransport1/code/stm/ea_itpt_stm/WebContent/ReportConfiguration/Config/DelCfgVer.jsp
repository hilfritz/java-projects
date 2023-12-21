<%-- 
    Document    : DelCfgVer.jsp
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
%>

<%
    String ReportName= request.getParameter("ReportName");
    String ReportVer = request.getParameter("ReportVer");
    String ReportS_No= request.getParameter("ReportS_No");
    String UpDate= request.getParameter("UpDate");
%>

<html>
    
    <head>
        <meta name="GENERATOR" content="Microsoft FrontPage 4.0">
        <title>Delete Selected Configuration File</title>
        <link type="text/css" href="../../css/jspPages.css" rel="Stylesheet"/>
        <%@ include file="../../webspecifics.jsp"%>
    </head>

    <script language="javascript">

    function popCfgDeleted(AlertMsg){
            alert(AlertMsg);
            document.location="<%=ReportConfigDir%>EditCfg.jsp?ReportName=<%=ReportName%>&ReportS_No=<%=ReportS_No%>";
    }
    </script>

    <jsp:useBean id="MYdboBean" scope="page" class="itpt.stm.DboBean"></jsp:useBean>

    <body>

    <%
        // ********************* get Delete date ************************** //
        java.util.Calendar currcal = java.util.Calendar.getInstance();
        int currDay = currcal.get(currcal.DAY_OF_MONTH);
        int currMon = currcal.get(currcal.MONTH);
        int currYer = currcal.get(currcal.YEAR);
        currMon = currMon + 1;

        String tempday="";
        String tempmon="";
        String deldate="";

        if(currMon < 10)	tempmon="0";
        tempmon = tempmon.concat("" + currMon);

        if(currDay < 10)	tempday="0";
        tempday = tempday.concat("" + currDay);

        deldate = tempday;
        deldate = deldate.concat("/");
        deldate = deldate.concat("" + tempmon);
        deldate = deldate.concat("/");
        deldate = deldate.concat("" + currYer);
        /************************************************************************/

        // *********** delete seleected configuration file version in db ****** //
        try{
                MYdboBean.setSQLQuery("delete dbo.TM_CONFIG_DATA where REPORTNAME='" 
                        + ReportName + "' AND VERSION=" + ReportVer);	
                MYdboBean.makeConnection();	
                if(MYdboBean.checkStatement()){											
                    MYdboBean.RunUpdate();
                }
        }catch(Exception e){
                MYdboBean.takeDown();
                e.printStackTrace();
        }
        MYdboBean.takeDown();
        /**************************************************************************************/
        //out.println("Selected configuration file deleted! <br>");

        /************* Add deleted configuration file information into db *************/

        try{
            MYdboBean.makeConnection();

            MYdboBean.setSQLQuery("insert into dbo.TM_CONFIG_DATA "
                    + "(REPORTNAME, VERSION, S_NO, UPDATE_DATE, DELETED_DATE) VALUES('"
                    + ReportName + "'," + ReportVer + "," + ReportS_No + ",to_date('"
                    + UpDate + "','DD/MM/YYYY'),to_date('" + deldate + "','DD/MM/YYYY'))");
            if(MYdboBean.checkStatement()){											
                MYdboBean.RunUpdate();
            }
        }catch(Exception e){
                MYdboBean.takeDown();
                e.printStackTrace();
        }
        MYdboBean.takeDown();
        /**************************************************************************************/
    %>

    <script>popCfgDeleted('Configuration File Deleted!!')</script>

    </body>
    
</html>
