<%-- 
    Document    : LOSlevelVer.jsp
    Created     : Feb 8, 2012, 10:46:05 AM

    History     : 

    Date           User        Comments
    31.05.2012      HT         Modified 
--%>

<%@ include file="../../websession.jsp"%>

<html>

    <head>
    <meta http-equiv="Content-Language" content="en-us">
    <meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
    <meta name="GENERATOR" content="Microsoft FrontPage 4.0">
    <meta name="ProgId" content="FrontPage.Editor.Document">
    <title>Select LOS Level version</title>
    </head>

    <%@ include file="../../webspecifics.jsp"%>
    
    <jsp:useBean id="MYdboBean" scope="page" class="itpt.stm.DboBean"></jsp:useBean>

    <body>
        
        <%
            if(session.getAttribute("deptId").equals(null)){
                    response.sendRedirect(EMASDir + "CheckNull.jsp");
            }
            else if(!session.getAttribute("deptId").equals("TEWG")&&(!session.getAttribute("deptId").equals("ITSC"))&&(!session.getAttribute("deptId").equals("STAT"))){
                    response.sendRedirect(EMASDir + "NotAuthorise.html");
            }

            else{
        %>
            <font face="Bookman Old Style" size="3" color="#2e4057">Select LOS Level version </font><br>

            <form name="EditLOSfrm" method="GET" action="<%=EMASDir%>EditLOSInfo.jsp">

                <table border="1" cellpadding="0" cellspacing="0" width="250" style="border-style:1px ridge #2e4057">

                    <tr>
                        <td bgcolor="#000080" width="250" align="center">
                            <p><b><font face="Bookman Old Style" size="2" color="#FFFFFF">Version</font></b>
                        </td>
                    </tr>

                    <tr>
                        <td width="250" align="center">
                            <select size="1" name="SelVer">
                                <option>0</option>
                                <% 
                                    String filever="";
                                    int latestver=0;

                                    MYdboBean.setSQLQuery("SELECT DISTINCT VERSION FROM dbo.TEWG_CURVE where SYSTEM='ARTERIAL'");	// prepare sql
                                    try{
                                        MYdboBean.makeConnection();												// connect
                                        if(MYdboBean.checkStatement()){											// create stmt
                                            if(MYdboBean.RunQuery()){											// exe. query, get rs
                                                while(MYdboBean.getNextRec()){									// while get net rec
                                                        filever = MYdboBean.getStrColumn("VERSION");
                                                        %>
                                                        <option><%=filever%></option>
                                                        <%
                                                }
                                                if(filever != null)		latestver = Integer.parseInt(filever)+1;
                                            }
                                        }
                                    }catch(Exception e){
                                        MYdboBean.takeDown();
                                        e.printStackTrace();
                                    }
                                    MYdboBean.takeDown();	
                                //}
                                %>
                            </select>
                        </td>
                    </tr>

                    <input type="hidden" name="Type" value="ARTERIAL">
                    <input type="hidden" name="LatestVer" value="<%=latestver%>">
                    <input type="hidden" name="SelectedVer" value="EditLOSfrm.SelVer.value">

                </table>

                <p align="center">
                    <input type="submit" value="Submit" id="jButton" tabindex="3">
                </p>
    
        </form>
        <%
                }
        %>

    </body>

</html>

