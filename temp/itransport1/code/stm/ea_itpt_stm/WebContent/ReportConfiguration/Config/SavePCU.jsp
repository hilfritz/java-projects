<%-- 
    Document    : SavePCU.jsp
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

<html>

    <HEAD>
        <META HTTP-EQUIV="PRAGMA" CONTENT="NO-CACHE">
        <title>Save PCU Page</title>
        <base target="main">
        <%@ include file="../../webspecifics.jsp"%>
    </head>

    <jsp:useBean id="MYdboBean" scope="page" class="itpt.stm.DboBean"></jsp:useBean>

    <body>

    <% 
        String sql="";
        String classname="";
        int i, j=0, totclass=0;
        int formatErr = 0;
        String Btn="";
        String[] newrate;
        String temp="";

        newrate = new String[10];

        Btn		= request.getParameter("Btn");

        if(Btn.equals("Cancel"))
        {
                response.sendRedirect(STATweb + "TrfPlanRepList.jsp");
        }
        else
        {
                totclass = Integer.parseInt(request.getParameter("totclass"));

                for(i=1; i<=totclass; i++)
                {
                        classname = "C";
                        temp = "" + i;
                        classname = classname.concat(temp);
                        classname = classname.concat("value");
                        newrate[i]= request.getParameter(classname);
                        if((newrate[i].length() == 0) || newrate[i].equals("") || newrate[i]==null)
                        {
                            formatErr = 1;
                        }
                        try 
                        {
                            float floatvalue = Float.parseFloat(newrate[i]);
                        } 
                        catch (NumberFormatException e) 
                        {
                            formatErr=1;
                        }
                }

                if(formatErr == 0)
                {
                        for(i=1; i<=totclass; i++)
                        {
                                sql = "update dbo.TP_PCU set curr_rate='";
                                sql = sql.concat(newrate[i]);
                                sql = sql.concat("' where VEH_CLASS='");
                                temp = "" + i;
                                sql = sql.concat(temp);
                                sql = sql.concat("'");

                                MYdboBean.setSQLQuery(sql);	// prepare sql
                                try
                                {
                                        MYdboBean.makeConnection();												// connect
                                        if(MYdboBean.checkStatement())
                                        {							// create stmt
                                            MYdboBean.RunUpdate();
                                        }
                                }
                                catch(Exception e)
                                {
                                    MYdboBean.takeDown();
                                    e.printStackTrace();
                                }
                                MYdboBean.takeDown();
                        }
                }

        %>
            <meta http-equiv="refresh" content=1;url="<%=ReportConfigDir%>EditPCU.jsp">
        <%
        }
    %>

    </body>

</html>