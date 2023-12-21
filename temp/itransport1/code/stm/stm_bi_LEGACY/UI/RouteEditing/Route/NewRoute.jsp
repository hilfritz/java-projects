<%-- 
    Document    : NewRoute.jsp
    History     : 
    
    Date           User        Comments
    05.06.2012      HT         Modified. 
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
    
    <head>
        <meta name="GENERATOR" content="Microsoft FrontPage 4.0">
        <title>Create New Route</title>
        <link type="text/css" href="../../css/jspPages.css" rel="Stylesheet"/>
    </head>
    
    <%@ include file="../../webspecifics.jsp"%>   
    
    <script> 
        function saveNewRoute(){

        document.RouteLinkFrm.action="<%=RouteEditDir%>SaveRoute.jsp?Sel=1";

        document.RouteLinkFrm.target="main";

        }

        function sendlinks()
        {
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

                        selLink = document.RouteLinkFrm.RouteLinkID.value;
                        document.RouteLinkFrm.action = "<%=STMGISweb%>highlightLinks.jsp";
                        document.RouteLinkFrm.target = "STMFrame";

                        if(selLink.length > 8){
                                for(i=0; i<selLink.length; i++){
                                        //chkcomm = selLink.substring(i, i+1);	// looking for comma
                                        chkcomm = selLink.charAt(i);
                                        //if(chkcomm.equals(",")){
                                        if(chkcomm == ','){
                                                tempstr = selLink.substring(starti, i);
                                                isvalue = parseInt(tempstr);
                                                //document.write("isvalue1:" + isvalue + "<br>");
                                                if((isvalue > 12e405700)&&(699999999)){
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
                                                        if((isvalue > 12e405700)&&(999999999)){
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
                                                if((isvalue > 12e405700)&&(699999999)){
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
                                                        if((isvalue > 12e405700)&&(699999999)){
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
                        if((linkerrFlag == 1)||(errFlag == 1)){
                                alert('Link ID error');
                        }
                        else{
                                document.RouteLinkFrm.RouteLinkID.value = writeback;			
                                document.RouteLinkFrm.submit();
                        }
                }
    </script>

    <body>
        
        <div align="center">
            
            <p><b><font face="Times New Roman" size="3"><font color="#2e4057">Traffic Management</font><br>
                    <font face="Bookman Old Style" size="3" color="#008080"> </font>
            <font color="#2e4057"> Create / Edit Route Phase<br></font>
            <form name="RouteLinkFrm" method="POST" target="main" action="<%=RouteEditDir%>SaveRoute.jsp?Sel=1">
                <table border="1" width="200" bordercolor="#2e4057" cellspacing="0" cellpadding="0">
                    <tr>
                        <td><b><font face="Times New Roman" size="2" color="#2e4057">&nbsp;Route Filename:</font></b>&nbsp;<i><small>(RouteGroupName-xx where xx=numbers)</small><br></i><input type="text" name="SelFilename" size="35"></td>
                    </tr>
                    <tr>
                        <td><b><font face="Times New Roman" size="2"><font color="#2e4057">&nbsp;Route Description:<br></font>
                        </font></b><input type="text" name="SelDesc" size="35" ></td>
                    </tr>
                    <tr>
                        <td><b><font face="Times New Roman" size="2" color="#2e4057">&nbsp;Direction:
                        </font> </b><input type="text" name="SelDir" size="10" ></td>
                    </tr>
                    <tr>
                        <td><b><font face="Times New Roman" size="2"><font color="#2e4057">&nbsp;Version:</font> &nbsp;<font color="#2e4057">1</font></font></b></td>
                    </tr>
                    <tr>
                        <td>
                        <font face="Times New Roman" size="2" color="#2e4057"><b>  Route  Links</b></font>&nbsp;
                        <%
                            out.println("<textarea rows=10 name=RouteLinkID cols=10>");
                            out.println("</textarea>");
                        %>
                        </td>
                    </tr>

               </table>
                        
                <p align="center">
                    <input type="button" value="View" id="jButton"  style="font-size: 8pt" tabindex="3" name="B1" onClick="javascript:sendlinks()">
                    <input type="submit" value="Save" id="jButton2" style="font-size: 8pt" tabindex="3" name="B1" onClick="javascript:saveNewRoute();">
                    <input type="button" value="Return" id="jButton3" style="font-size: 8pt" tabindex="3" name="B1" onClick="javascript:history.back()">
                </p>

            </form>

        </div>
                    
    </body>
    
</html>
