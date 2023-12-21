<%@ page import="java.util.Calendar"%>
<%
   String title = request.getParameter("title");
%>
<html>
    <head>
    <meta http-equiv="Content-Language" content="en-us">
    <meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
    <link type="text/css" href="css/jspPages.css" rel="Stylesheet"/>
    <title><%=title%></title>
    </head>

    <%@ include file="webspecifics.jsp"%>
    
    <script>
        function setReturn(){
            document.location = "<%=STATweb%>StoredProcMain.jsp";
        }
    </script>
    
    <body>
        
        <div align="center">

            <div align="center" style="width: 1024px;">

            <br><br><b><font color="#2e4057" size="3" face="Arial"><%=title%></font></b><br><br>
            
            <table>
                <tr>
                    <td align="left">
                        <ol>
                            <font face="Bookman Old Style" size="2" color="#000000"><li>Select the month of the report to be generated.</li></font>
                            <font face="Bookman Old Style" size="2" color="#000000"><li>Click "Submit" button to generate report.</li></font>
                        </ol>
                    </td>
                </tr>
            </table> <br>
            
            <form name="form" method="POST" action="<%=STATweb%>execute">
                <table border="0" cellpadding="0" cellspacing="0" width="400" style="border-style:1px ridge #2e4057">
                    <tr>
                        <td width="500" height="20">
                            <p align="center"><b><font face="Bookman Old Style" size="2" color="#2e4057">Report Month&nbsp;</font></b>
                        </td>
                    </tr>
                    <tr><td>&nbsp;</td></tr>
                    <tr>
                        <td align="center">
                            <font face="Bookman Old Style" size="2" color="#2e4057"><b>Year&nbsp;</b></font>
                            <select size="1" name="selYear">
                                    <% 
                                    Calendar calendar = Calendar.getInstance();
                                    int year = new Integer(calendar.get(Calendar.YEAR)).intValue();
                                    for(int i = year; i > 1999; i--) {
                                    %>
                            <option value="<%= i %>"><%= i %></option>
                                    <% } %>
                            </select>&nbsp;&nbsp;<font face="Bookman Old Style" size="2" color="#2e4057"><b>Month&nbsp;</b></font><select size="1" name="selMonth">
                                    <% 
                                        for(int i = 1; i < 13; i++) {
                                                    String s = (i < 10) ? "0"+i : Integer.toString(i);
                                    %>
                            <option value="<%= s %>"><%= s %></option>
                            <% } %>
                            </select>
                        </td>
                    </tr>
                    
                    <input type="hidden" name="reptType" value="<%=request.getParameter("type")%>">
                    <input type="hidden" name="title" value="<%=title%>">
                    <input type="hidden" name="returnPage" value="StoredProcMonthly.jsp">
                    
                </table><br>
                                    
                <p align="center">
                    <input type="submit" value="Submit" id="jButton" tabindex="3" name="B1" style="font-size: 10px">
                    <input type="button" value="Return" id="jButton2" tabindex="3" name="B1" onClick="setReturn()" style="font-size: 10px">
                </p>

            </form>
                    
        </div>
        </div>
   
    </body>

</html>
