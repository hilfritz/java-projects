<%-- 
    Document    : EditRphVer.jsp
    History     : 

    Date           User        Comments
    15/05/2012      HT         Modified the page
--%>

<%@ include file="../../websession.jsp"%>

<%
    String filename = "", routegroup="", funcID="", routedesc="", routedir="", routever="";

    routegroup = request.getParameter("SelRouteGroup");
    filename = request.getParameter("RouteFile");
    routedir = (String)session.getAttribute("routedir");
    routedesc= (String)session.getAttribute("routedesc");
    routever = request.getParameter("RouteVer");

%>

<html>
    <head>
        <meta name="GENERATOR" content="Microsoft FrontPage 4.0">
        <title>Edit Route Phase</title>
        <link type="text/css" href="../../css/jspPages.css" rel="Stylesheet"/>
    </head>
    
    <%@ include file="../../webspecifics.jsp"%>

    <script>
        function savelinks(){
                document.RouteLinkFrm.action = "<%=RouteEditDir%>SaveRoute.jsp?Sel=2";
                document.RouteLinkFrm.target = "_self";
                document.RouteLinkFrm.submit();
        }

        function sendlinks(){
                var selLink="";
                var chkcomm='';
                var tempstr="";
                var tempstr1="";
                var myLink="";
                var i=0;
                var isvalue=0;
                var starti=0;
                var vflag=0;
                var errFlag=0;
                var linkerrFlag=0;
                var writeback="";

                //selLink = document.RouteLinkFrm.RouteLinkID.value;
                //document.RouteLinkFrm.action = "<%=STMGISweb%>highlightLinks.jsp";
                //document.RouteLinkFrm.target = "STMFrame";
            selLink = document.RouteLinkFrm.RouteLinkID.value;
            //document.write(selLink+"<br>");
            document.RouteLinkFrm.action = "http://stmmap.itransport/servlets-examples/stmgis/highlightLinks.jsp";
            document.RouteLinkFrm.target = "STMFrame";

    // ******************************** check route link list ************************************ //
                if(selLink.length > 8){
                        for(i=0; i<selLink.length; i++){
                                //chkcomm = selLink.substring(i, i+1);	// looking for comma
                                chkcomm = selLink.charAt(i);
                                //if(chkcomm.equals(",")){
                                if(chkcomm == ','){
                                        tempstr = selLink.substring(starti, i);
                                        isvalue = parseInt(tempstr);
                                        //document.write("isvalue1:" + isvalue + "<br>");
                                        if((isvalue > 100000000)&&(699999999)){
                                                vflag = 0;
                                        }
                                        else{
                                                vflag = 1;
                                        }
                                        if((vflag == 1)||(tempstr.length > 9)){
                                                if (tempstr.length == 11)
                                                        tempstr1 = tempstr.substring(2, tempstr.length);
                                                else
                                                        tempstr1 = tempstr.substring(1, tempstr.length);

                                                isvalue = parseInt(tempstr1);
                                                //document.write("isvalue2: " + isvalue + "<br>");
                                                if((isvalue > 100000000)&&(999999999)){
                                                        errFlag = 0;
                                                }
                                                else{
                                                        errFlag = 1;
                                                        //document.write(isvalue+"<br>");
                                                }
                                                myLink = tempstr1;
                                        }
                                        else{
                                                myLink = tempstr;
                                        }
                                        if(myLink.length != 9){
                                                linkerrFlag = 1;
                                                //document.write("length error! link: " + myLink + "length: " + myLink.length  + "<br>");
                                        }
                                        else{
                                                writeback = writeback.concat(myLink);
                                                writeback = writeback.concat(",");
                                            }
                                        starti = i+1;
                                        //document.write(myLink+"<br>");
                                }
                                else if((i+1) >= selLink.length){
                                        vflag = 0;
                                        tempstr = selLink.substring(starti, i+1);
                                        if((isvalue > 100000000)&&(699999999)){
                                                vflag = 0;
                                        }
                                        else{
                                                vflag = 1;
                                        }
                                        if((vflag == 1)||(tempstr.length > 9)){
                                                if (tempstr.length == 11){
                                                        tempstr1 = tempstr.substring(2, tempstr.length);
                                                }
                                                else{
                                                        tempstr1 = tempstr.substring(1, tempstr.length);
                                                }
                                                isvalue = parseInt(tempstr1);
                                                if((isvalue > 100000000)&&(699999999)){
                                                        //document.write(isvalue+"<br>");
                                                        errFlag = 0;
                                                }
                                                else{
                                                        errFlag = 1;
                                                }
                                                myLink = tempstr1;
                                        }
                                        else{
                                                myLink = tempstr;
                                        }
                                        if(myLink.length != 9){
                                                linkerrFlag = 1;
                                        }
                                        else{
                                                writeback = writeback.concat(myLink);
                                        }
                                        //out.println("link: "+ myLink + "<br>");
                                }// else if((i+1) >= selLink.length)
                        }// for(i=0; i<selLink.length; i++)
                }// if(selLink.length > 8)

    // ******************************** check route link list end ************************************ //
                if((linkerrFlag == 1)||(errFlag == 1)){
                        alert('Link ID error');
                }
                else{
                        document.RouteLinkFrm.RouteLinkID.value = writeback;			
                        document.RouteLinkFrm.submit();
                }
        }
        
        function loadPrevPage(){
            document.location = "<%=RouteEditDir%>ShowRouteFile.jsp?SelRouteGroup=<%=routegroup%>";
        }
    </script>
    
    <jsp:useBean id="MYdboBean" scope="page" class="itpt.stm.DboBean"></jsp:useBean>

    <body>
        
        <div align="center">

            <div align="center" style="width: 1024px;">
            
            <br><br><p><b><font face="Times New Roman" size="3" color="#2e4057">Traffic Management <br><br></font>
            
            <font face="Times New Roman" size="3" color="#2e4057"> Edit Route Phase : <%=filename%></font></b></p>
            
            <form name="RouteLinkFrm" method="POST" target="_self" action="<%=STATweb%>SaveRoute.jsp?Sel=2">
                <table border="1" width="50%"  bordercolor="#ffffff" cellspacing="0" cellpadding="0">
                    <tr>
                        <td height="30" style="font-family: Arial; font-weight: bold; font-size: 10pt">&nbsp;Route Group:</td>
                        <td height="30" style="font-family: Arial; font-size: 10pt"><%=routegroup%></td>
                    </tr>
                    <tr>
                        <td height="30" style="font-family: Arial; font-weight: bold; font-size: 10pt">&nbsp;Route Filename:</td>
                        <td height="30" style="font-family: Arial; font-size: 10pt"><%=filename%></td>
                    </tr>
                    <tr>
                        <td height="30" style="font-family: Arial; font-weight: bold; font-size: 10pt">&nbsp;Route Description:</b></td>
                        <td height="30" style="font-family: Arial; font-size: 10pt"><input type="text" name="SelDesc" size="33" value="<%=routedesc%>"></td>
                    </tr>
                    <tr>
                        <td height="30" style="font-family: Arial; font-weight: bold; font-size: 10pt">&nbsp;Route Version:</td>
                        <td height="30" style="font-family: Arial; font-size: 10pt"> <%=routever%></td>
                    </tr>
                    <tr>
                        <td height="30" style="font-family: Arial; font-weight: bold; font-size: 10pt">&nbsp;Direction: </td>
                        <td height="30" style="font-family: Arial; font-size: 10pt"><input type="text" name="SelDir" size="33" value="<%=routedir%>"></td>
                    </tr>
                    <tr>
                        <td style="font-family: Arial; font-size: 10pt; font-weight: bold; vertical-align: top">&nbsp;Route  Links:</td>
                        <td>
                            <font color="#2e4057">
                               <textarea rows=10 name=RouteLinkID cols=50 style="font-family: Arial; font-size: 10pt"><%	
                                    int j=0;

                                    MYdboBean.setSQLQuery("SELECT * "
                                            + "FROM table(select link_id from dbo.ROUTE_LINK_MAPPING "
                                            + "where FILENAME='" + filename + "' "
                                            + "AND VERSION="+routever+")");	
                                    try{
                                            MYdboBean.makeConnection();												// connect
                                            if(MYdboBean.checkStatement()){											// create stmt
                                                    if(MYdboBean.RunQuery()){											// exe. query, get rs
                                                        ResultSet rs = MYdboBean.getResultSet(); 
                                                        while(MYdboBean.getNextRec()){									// while get net rec
                                                                funcID = rs.getString(1);
                                                                if(j==0)	out.print(funcID);
                                                                else		out.print("," + funcID);
                                                                j++;
                                                        }
                                                    }
                                            }
                                    }catch(Exception e){
                                        MYdboBean.takeDown();
                                        e.printStackTrace();
                                    }

                                    MYdboBean.takeDown();

                                %></textarea>
                            </font>
                        </td>
                    </tr>

                </table>

                <input type="hidden" name="RouteGroup" value="<%=routegroup%>">
                <input type="hidden" name="SelFilename" value="<%=filename%>">
                <input type="hidden" name="SelVer" value="<%=routever%>">
                
                <p align="center">
                    <input type="button" value="View" id="jButton" name="B1" tabindex="3" style="font-size: 8pt" onclick="javascript:sendlinks();">
                    <input type="button" value="Save" id="jButton2" name="B1" tabindex="3" style="font-size: 8pt" onclick="javascript:savelinks();">
                    <input type="button" value="Return" id="jButton3" tabindex="3" name="B1" style="font-size: 8pt" onClick="javascript: return loadPrevPage();">
                </p>

            </form>

            </div>
        </div>
    
    </body>
    
</html>
