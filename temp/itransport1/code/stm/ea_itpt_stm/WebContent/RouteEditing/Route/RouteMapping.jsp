<%-- 
    Document    : RepRouteMapList.jsp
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
   
   String RepName= request.getParameter("ReportName");
%>

<html>
    
    <head>
        <meta http-equiv="Content-Language" content="en-us">
        <meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
        <meta name="GENERATOR" content="Microsoft FrontPage 4.0">
        <meta name="ProgId" content="FrontPage.Editor.Document">
        <title>ERP Trigger Report Route Mapping Page</title>
        <link type="text/css" href="../../css/jspPages.css" rel="Stylesheet"/>
    </head>
    
    <%@ include file="../../webspecifics.jsp"%>
    <script language="javascript">
    function popAlert(AlertMsg){
            alert(AlertMsg);
            top.document.location="<%=STATweb%>Template.jsp";
    }

    function popMsg(msg){
            alert(msg);
            document.location="<%=STATweb%>RepRouteMapList.jsp";
    }

    function chgcontent(boxno,boxname){
            if(boxno == 1){
                    if(document.Frm1.boxname2.options[document.Frm1.boxname2.selectedindex]==
                            document.Frm1.boxname2.options[0].value)
                            document.Frm1.boxname2.options[0].value = null;
                    else if(document.Frm1.boxname2.options[document.Frm1.boxname2.selectedindex]==
                            document.Frm1.boxname2.options[1].value)
                            document.Frm1.boxname2.options[1].value = null;
                    else if(document.Frm1.boxname2.options[document.Frm1.boxname2.selectedindex]==
                            document.Frm1.boxname2.options[2].value)
                            document.Frm1.boxname2.options[2].value = null;
            }
    }
    
    function loadPrevPage(){
        document.location = "<%=RouteEditDir%>RepRouteMapList.jsp";
        document.target = "_self";
    }
    </script>
    
    <jsp:useBean id="MYdboBean" scope="page" class="itpt.stm.DboBean"></jsp:useBean>

    <body>
        
        
        <div align="center">

            <div align="center" style="width: 1024px;">
            
            <br><b><font face="Arial" size="3" color="#2e4057">Traffic Management </font>
    
            <br><font face="Arial" size="3" color="#2e4057">Report Name: <%=RepName%></font></b></p>
        
            <form name="Frm1" method="GET" target="_self" action="<%=RouteEditDir%>SaveRRM.jsp">
                
                <table border="1" cellpadding="0" cellspacing="0" width="100%" style="border-style:1px ridge #2e4057">
                <tr>
                    <td width="6%" align="center"><b><font face="Arial" color="#2e4057" size="2">S_No</font></b></td>
                    <td width="15%" align="center"><b><font face="Arial" color="#2e4057" size="2">Report Name</font></b></td>
                    <td width="34%" align="center"><b><font face="Arial" color="#2e4057" size="2">Sub Table</font></b></td>
                    <td width="15%" align="center"><b><font face="Arial" color="#2e4057" size="2">Route 1</font></b></td>
                    <td width="15%" align="center"><b><font face="Arial" color="#2e4057" size="2">Route 2</font></b></td>
                    <td width="15%" align="center"><b><font face="Arial" color="#2e4057" 
                        size="2">Route 3</font></b></td>
                </tr>
                <%
                        String str="";
                        String route1="", route2="", route3="";
                        String subtblNo="";
                        String sr_no="";
                        int	i=0, totfiles=0;
                        int toggle=1;
                        String subtbl="";

                        i = 1;
                        MYdboBean.setSQLQuery("SELECT * FROM dbo.REPORT_ROUTE_MAPPING "
                                + "WHERE REPORT='"+RepName+"' ORDER BY SUB_TABLE_NO");	// prepare sql
                        try{
                                MYdboBean.makeConnection();												// connect
                                if(MYdboBean.checkStatement()){											// create stmt
                                        if(MYdboBean.RunQuery()){											// exe. query, get rs
                                                while(MYdboBean.getNextRec()){	
                                                        sr_no = "";
                                                        subtbl	= MYdboBean.getStrColumn("SUB_TABLE");
                                                        subtblNo = MYdboBean.getStrColumn("SUB_TABLE_NO");
                                                        route1 = MYdboBean.getStrColumn("ROUTE1");
                                                        route2	= MYdboBean.getStrColumn("ROUTE2");
                                                        route3	= MYdboBean.getStrColumn("ROUTE3");
                                                        if(i < 10) sr_no="0";
                                                        sr_no = sr_no.concat("" + i);

                                                        if(toggle == 1){
                                                %>
                                                                <tr>
                                                                    <td width="6%" align="center"><font face="Arial" color="#2e4057" size="2"><%=subtblNo%></font></td>
                                                                
                                                                    <td width="15%" align="center"><font face="Arial" color="#2e4057" size="2"><%=RepName%></font></td>
                                                            
                                                                    <td width="34%" ><font color="#2e4057" size="2" face="Arial">Table <%=sr_no%> -
                                                                        <font face="Arial" color="#2e4057" size="2"> <%=subtbl%></font></font>
                                                                    </td>
                                                                
                                                                    <td width="15%" align="center">&nbsp;
                                                                
                                                                        <select size="1" name="<%=subtblNo%>1" style="width:100px">
                                                                    
                                                                            <option selected><%=route1%></option>
                                                                <%		if(route2 != null)		%>	
                                                                                    <option><%=route2%></option>
                                                                <%	
                                                                                if(route3 != null)		%>
                                                                                    <option><%=route3%></option>
                                                                        </select>
                                                                    </td>	
                                                                
                                                                    <td width="15%" align="center">&nbsp;
                                                <%		if(route2 != null){		%>
                                                                        <select size="1" name="<%=subtblNo%>2" style="width:100px">
                                                                            <option><%=route1%></option>
                                                                            <option selected><%=route2%></option>
                                                    <%	
                                                                            if(route3 != null)
                                                    %>				<option><%=route3%></option>
                                                                        </select>	
                                                <%
                                                                }	
                                                %>
                                                                </td>
                                                                <td width="15%" align="center">&nbsp;
                                                <%
                                                                if(route3 != null){		%>
                                                                        <select size="1" name="<%=subtblNo%>3" style="width:100px">
                                                                        <option><%=route1%></option>
                                                <%
                                                                        if(route2 != null)	%>
                                                                                <option><%=route2%></option>
                                                <%		
                                                                        if(route3 != null)	%>
                                                                                <option selected><%=route3%></option>

                                                                        </select>	
                                                <%
                                                                }
                                                %>
                                                                </td></tr>
                                                <%		toggle = 2;
                                                        }
                                                        else if(toggle == 2){
                                                %>
                                                                <tr>
                                                                    <td width="6%" align="center"><font face="Arial" color="#2e4057" size="2"><%=subtblNo%></font></td>
                                                                    <td width="15%" align="center"><font face="Arial" color="#2e4057" size="2"><%=RepName%></font></td>
                                                                    <td width="34%"><font face="Arial" color="#2e4057" size="2">Table <%=sr_no%> - <%=subtbl%></font></td>
                                                                    <td width="15%" align="center">&nbsp;
                                                                <select size="1" name="<%=subtblNo%>l" style="width:100px">
                                                                <option selected><%=route1%></option>
                                                <%		if(route2 != null)		%>	
                                                                        <option><%=route2%></option>
                                                <%	
                                                                if(route3 != null)
                                                %>			<option><%=route3%></option>
                                                                </select></td>	
                                                                <td width="15%" align="center">&nbsp;
                                                <%		if(route2 != null){		%>
                                                                        <select size="1" name="<%=subtblNo%>2" style="width:100px">
                                                                        <option><%=route1%></option>
                                                                        <option selected><%=route2%></option>
                                                <%	
                                                                        if(route3 != null)
                                                %>				<option><%=route3%></option>
                                                                        </select>	
                                                <%
                                                                }
                                                %>
                                                                </td>
                                                                <td width="15%" align="center">&nbsp;
                                                <%
                                                                if(route3 != null){
                                                %>
                                                                        <select size="1" name="<%=subtblNo%>3" style="width:100px">
                                                                        <option><%=route1%></option>
                                                <%
                                                                        if(route2 != null)
                                                %>				<option><%=route2%></option>
                                                <%		
                                                                        if(route3 != null)
                                                %>				<option selected><%=route3%></option>
                                                                        </select>	
                                                <%
                                                                }
                                                %>
                                                                </td></tr>
                                                <%
                                                                toggle = 1;
                                                        }
                                                        i++;
                                                }	
                                            totfiles = i;
                                        }
                                } 		
                        }
                        catch(Exception e){
                            MYdboBean.takeDown();
                            e.printStackTrace();
                        }
                        MYdboBean.takeDown();

                %>
                </table>

            <input type="hidden" name="RepName" value="<%=RepName%>">

            <p align="center">
                <input type="submit" value="Save" id="jButton2" name="B1" tabindex="3" style="font-size: 8pt">
                <input type="button" value="Return" id="jButton3" tabindex="3" name="B1" style="font-size: 8pt" onClick="javascript: return loadPrevPage();">
            </p>

            </form>
        
        </div>
        </div>
        
    </body>

</html>

