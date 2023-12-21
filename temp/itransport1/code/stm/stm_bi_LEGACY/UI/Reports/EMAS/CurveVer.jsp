<%-- 
    Document    : CurveVer.jsp
    Created     : Feb 8, 2012, 10:46:05 AM
    History     : 

    Date           User        Comments
    15/05/2012      HT         Modified. 
--%>

<%@ include file="../../websession.jsp"%>

<html>
    <head>
        <meta http-equiv="Content-Language" content="en-us">
        <meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
        <meta name="GENERATOR" content="Microsoft FrontPage 4.0">
        <meta name="ProgId" content="FrontPage.Editor.Document">
        <link type="text/css" href="../../css/jspPages.css" rel="Stylesheet"/>
        <title>Select curve point version</title>
    </head>

    <%@ include file="../../webspecifics.jsp"%>

    <jsp:useBean id="MYdboBean" scope="page" class="itpt.stm.DboBean"></jsp:useBean>

    <body>
        
        <div align="center">
            
            <br><p><b><font face="Bookman Old Style" size="2" >Select curve point version </font><br>

            <form name="EditRphListfrm" method="GET" action="<%=EMASDir%>EditCurveInfo.jsp">

                <table border="1" cellpadding="0" cellspacing="0" width="346">
                    <tr>
                        <td width="419" align="center">
                            <p><b><font face="Bookman Old Style" size="2" color="#2e4057">Version</font></b>
                        </td>
                    </tr>
                    <tr>
                        <td width="419" align="center">
                            <select size="1" name="SelVer">
                                <option>0</option>
                                <% 
                                String curveType = request.getParameter("Type");
                                String filever="";
                                int latestver=0;

                                if(curveType.equals("Eway")){
                                    MYdboBean.setSQLQuery("SELECT DISTINCT VERSION FROM dbo.TEWG_CURVE where SYSTEM='EWAY'");	// prepare sql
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

                                                if(filever != null){
                                                    latestver = Integer.parseInt(filever)+1;
                                                }		
                                            }
                                        }
                                    }catch(Exception e){
                                        MYdboBean.takeDown();
                                        e.printStackTrace();
                                    }
                                    MYdboBean.takeDown();	
                                }%>
                            </select>
                        </td>
                    </tr>

                    <input type="hidden" name="Type" value="EWAY">
                    <input type="hidden" name="LatestVer" value="<%=latestver%>">
                    <input type="hidden" name="SelectedVer" value="EditRphListfrm.SelVer.value">

                </table>
                            
                <p align="center">
                    <input type="submit" value="Submit" id="jButton" tabindex="3">
                </p>
                
            </form>
        </div>
    </body>

</html>
