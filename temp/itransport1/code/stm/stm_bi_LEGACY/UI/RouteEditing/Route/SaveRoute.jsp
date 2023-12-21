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

    String selLink="", myLink="", chkcomm="", chkspace="";
    String filename="", describ="", direction="", routegroup="", filever="";
    String tempstr="", tempstr1="", mylen="", mylen1="", b1="", sql1="", sql2="", lastver="";

    int linklength=1, i, j=0, starti=0;
    int ilinkcount=0, vflag=0, isvalue=0, linkerrFlag=0, errFlag=0, temp=0, saveFlag=0;

    filename	= request.getParameter("SelFilename");
    direction	= request.getParameter("SelDir");
    describ		= request.getParameter("SelDesc");
    selLink		= request.getParameter("RouteLinkID");
    filever		= request.getParameter("SelVer");
    b1			= request.getParameter("B1");
    routegroup	= request.getParameter("RouteGroup");

    String sel= request.getParameter("Sel");
%>

<html>

    <head>
        <meta name="GENERATOR" content="Microsoft FrontPage 4.0">
        <title>Create New Route</title>
        <link type="text/css" href="../../css/jspPages.css" rel="Stylesheet"/>
    </head>
    
    <%@ include file="../../webspecifics.jsp"%>

    <script language="javascript">

    /*
    Auto center window script- Eric King (http://redrival.com/eak/index.shtml)
    Permission granted to Dynamic Drive to feature script in archive
    For full source, usage terms, and 100's more DHTML scripts, visit http://dynamicdrive.com
    */

    var win = null;
    function NewWindow(mypage,myname,w,h,scroll){
    LeftPosition = (screen.width) ? (screen.width-w)/2 : 0;
    TopPosition = (screen.height) ? (screen.height-h)/2 : 0;
    settings =
    'height='+h+',width='+w+',top='+TopPosition+',left='+LeftPosition+',scrollbars='+scroll+',resizable'
    win = window.open(mypage,myname,settings)
    }

    function popAlert(AlertMsg){
            alert(AlertMsg);
            document.location="<%=RouteEditDir%>ConfigRoute.jsp";
            document.target = "_self";
    }

    function popRouteSave(code){
            alert('The Route File is Saved!!');

            if(code == 1){
                    document.location="<%=RouteEditDir%>ConfigRoute.jsp";
                    document.target = "_self";
            }else {
                    document.location = "<%=RouteEditDir%>ShowRouteFile.jsp?SelRouteGroup=<%=routegroup%>";
                    document.target = "_self";
            }
    }
    </script>
    
    <jsp:useBean id="MYdboBean" scope="page" class="itpt.stm.DboBean"></jsp:useBean>

    <body leftmargin="20" bgcolor="#FFFFCC">
    <%

        if((filename == null)||(direction == null)||(describ == null)|| (selLink == null)||(filename.length() < 2)||(direction.length() < 1)|| (selLink.length() < 8)){
                linkerrFlag = 1;
                %>
                        <script>popAlert('File information not complete!!')</script>
                <%
                if(sel.equals("1")){				
                %>			
                        <meta http-equiv=refresh content=1;url="<%=RouteEditDir%>CreateNewRoute.jsp">
                <%
                }
                else if(sel.equals("2")){
                %>
                        <meta http-equiv=refresh content=1;url="<%=RouteEditDir%>EditRphVer.jsp">
                <%	
                }
        }// if

        String collectLink="";
        int	firstlink=0;

        // check validity of the inputted link list.
        if(selLink.length() > 8){
                for(i=0; i<selLink.length(); i++){
                        chkcomm = selLink.substring(i, i+1);	// looking for comma
                        if(chkcomm.equals(",")){
                                tempstr = selLink.substring(starti, i);
                                try {
                                        isvalue = Integer.parseInt(tempstr);
                                } catch (NumberFormatException e) {
                                        vflag = 1;
                                }
                                if(vflag == 1){
                                        if (tempstr.length() == 11)
                                                tempstr1 = tempstr.substring(2, tempstr.length());
                                        else
                                                tempstr1 = tempstr.substring(1, tempstr.length());
                                        try {
                                                isvalue = Integer.parseInt(tempstr1);
                                        } catch (NumberFormatException e) {
                                                errFlag = 1;			// error
                                        }
                                        myLink = tempstr1;
                                }
                                else{
                                        myLink = tempstr;
                                }
                                if(myLink.length() != 9){
                                        linkerrFlag = 1;
                                        errFlag = 1;
                                }
                                starti = i+1;
                                linklength++;
                                if(firstlink == 0){
                                        collectLink = collectLink.concat(myLink);
                                        firstlink++;
                                }
                                else{
                                        collectLink = collectLink.concat(",");
                                        collectLink = collectLink.concat(myLink);
                                }
                        }// if(chkcomm.equals(",")){
                        else if((i+1) >= selLink.length()){
                                vflag = 0;
                                tempstr = selLink.substring(starti, i+1);
                                try {
                                        isvalue = Integer.parseInt(tempstr);
                                } catch (NumberFormatException e) {
                                        vflag = 1;
                                }
                                if(vflag == 1){
                                        if (tempstr.length() == 11)
                                                tempstr1 = tempstr.substring(2, tempstr.length());
                                        else
                                                tempstr1 = tempstr.substring(1, tempstr.length());
                                        try {
                                                isvalue = Integer.parseInt(tempstr1);
                                        } catch (NumberFormatException e) {
                                                errFlag = 1;			// error
                                        }
                                        myLink = tempstr1;
                                }
                                else{
                                        myLink = tempstr;
                                }
                                if(myLink.length() != 9){
                                        linkerrFlag = 1;
                                        errFlag = 1;
                                }
                                collectLink = collectLink.concat(",");
                                collectLink = collectLink.concat(myLink);
                                //out.println("link length: "+ linklength + "<br>");
                        }// else if((i+1) >= selLink.length()){
                }// for(i=0; i<selLink.length(); i++){
        }// if(selLink.length() > 8){

        if(errFlag == 1){ 
                %>
                <script>popAlert('Invalid link id')</script>
                <%
                if(sel.equals("1")){				
                %>			
                        <meta http-equiv=refresh content=1;url="<%=STATweb%>CreateNewRoute.jsp">
                <%
                }
                else if(sel.equals("2")){
                %>
                        <meta http-equiv=refresh content=1;url="<%=STATweb%>EditRphVer.jsp">
                <%	
                }
        }// if(errFlag == 1)

        // written by Xiao Wei to check the link list is continue
        if(linkerrFlag == 0){
                int numLinks = linklength;
                String linkIds = collectLink;
                        // verify links sequences

                String sql = "SELECT link_id, fnode, tnode FROM GIS_CARRIAGEWAY where link_id in (" + linkIds + ")";
                Vector nodes = new Vector();
                ResultSet myResultSet = null;
                int recCnt = 0;

                try{			
                        MYdboBean.makeConnection();
                        MYdboBean.setSQLQuery(sql);
                        if(MYdboBean.checkStatement()){	
                                if(MYdboBean.RunQuery()){											
                                        myResultSet = MYdboBean.getResultSet(); 
                                        while (myResultSet.next()) {
                                                long[] data = new long[3];
                                                data[0] = myResultSet.getLong(1);
                                                if(data[0]%4==0||data[0]%4==1||data[0]%4==2){
                                                        data[1] = myResultSet.getLong(2);
                                                        data[2] = myResultSet.getLong(3);
                                                }
                                                else{
                                                        data[1] = myResultSet.getLong(3);
                                                        data[2] = myResultSet.getLong(2);
                                                }
                                                nodes.add(data);
                                                recCnt++;
                                        }// while
                                }
                        }
                        myResultSet.close();
                        MYdboBean.takeDown();
                }catch(Exception e){
                        myResultSet.close();
                        MYdboBean.takeDown();
                }

                if(recCnt<numLinks){
                        out.println("Some link ids cannot be found in the database.");
                        //return;
                }

                long[] currData, tmpData;
                boolean foundMatchingTnode = false, foundMatchingFnode = false;
                Vector endLinks = new Vector();
                for(i=0;i<nodes.size();i++){
                        currData = (long[])nodes.elementAt(i);
                        foundMatchingTnode = false;
                        foundMatchingFnode = false;
                        // see if each fnode, tnode match another tnode, fnode in the links array
                        for(j=0;j<nodes.size();j++){
                                if(i!=j){
                                        tmpData = (long[])nodes.elementAt(j);
                                        if(currData[1]==tmpData[2]){  // fnode match another tnode
                                                foundMatchingTnode = true;
                                                if(foundMatchingFnode)
                                                        break;
                                        }
                                        if(currData[2]==tmpData[1]){  // tnode match another fnode
                                                foundMatchingFnode = true;
                                                if(foundMatchingTnode)
                                                        break;
                                        }
                                }
                        }	
                        if(!(foundMatchingTnode && foundMatchingFnode)) // one end of this link does not connect to other links
                                endLinks.add(currData[0]+"");
                }//for(i=0;i<nodes.size();i++){

                if (endLinks.size() > 2){
                        out.println("The link ids do not form a single continuous route.");
                        out.println("<br>Please double check these links' connectivity and direction: ");
                        for(i=0;i<endLinks.size();i++){
                                out.println("<br>" + (i+1) + ". " + (String)endLinks.elementAt(i));
                        }
                        %>
                        <script>popAlert('The link ids do not form a single continuous route.')</script>
                        <meta http-equiv=refresh content=1;url="EditRphVer.jsp">
                        <%
                }
                else{
                        //out.println("The links are valid.");
                        saveFlag = 1;
                }
        }// if(linkerrFlag == 0){

        PreparedStatement ps2 = null;
        ResultSet rs = null;

        if(saveFlag == 1){
                if(sel.equals("1")){
                        for(i=0; i<filename.length(); i++){
                                chkcomm = filename.substring(i, i+1);	
                                if(chkcomm.equals("-")){
                                        routegroup = filename.substring(0, i);
                                }
                        }
                        filever = "1";
                }
                else{
                        sql1 = "select VERSION from dbo.ROUTE_LINK_MAPPING where filename='";
                        sql1 = sql1.concat(filename);
                        sql1 = sql1.concat("' order by VERSION");

                        try{			
                                MYdboBean.makeConnection();
                                MYdboBean.setSQLQuery(sql1);
                                if(MYdboBean.checkStatement()){	
                                        if(MYdboBean.RunQuery()){											
                                                rs = MYdboBean.getResultSet(); 
                                                while(MYdboBean.getNextRec()){
                                                        lastver = rs.getString("VERSION");			
                                                }
                                        }
                                }
                                filever = "" + (Integer.parseInt(lastver) + 1);
                        }catch(Exception e){
                                MYdboBean.takeDown();
                                %>
                                <script>popMsg('Access database error!!')</script>
                                <%
                        }
                        MYdboBean.takeDown();
                }	

                long currTime = System.currentTimeMillis();

                try{			
                        MYdboBean.makeConnection();
                        MYdboBean.checkStatement();

                        sql2 = "insert into dbo.ROUTE_LINK_MAPPING (FILENAME, DIR, ROUTE_DESC, LAST_UPDATE, ROUTE_GROUP, VERSION) VALUES (?, ?, ?, ?, ?, ?)";
                        ps2 = MYdboBean.getps(sql2);
                        ps2.setString(1, filename);
                        ps2.setString(2, direction);
                        ps2.setString(3, describ);
                        ps2.setTimestamp(4, new Timestamp(currTime));
                        ps2.setString(5, routegroup);
                        ps2.setString(6, filever);
                        ps2.executeUpdate();
                        ps2.close();


                        sql2 = "update dbo.ROUTE_LINK_MAPPING set link_id = (dbo.link_tbl(";
                        sql2 = sql2.concat(collectLink);
                        sql2 = sql2.concat(")) where filename='");
                        sql2 = sql2.concat(filename);
                        sql2 = sql2.concat("' AND VERSION=");
                        sql2 = sql2.concat(filever);
                        ps2 = MYdboBean.getps(sql2);
                        //out.println("sql2B1: " + sql2 + "<br>");
                        ps2.executeUpdate();
                        ps2.close();

                }catch(Exception e){
                    MYdboBean.takeDown();
                    e.printStackTrace();
                }

                MYdboBean.takeDown();

                if((linkerrFlag == 0) && (errFlag == 0)){
                        %>
                        <script>popRouteSave('<%=sel%>')</script>
                        <%
                        out.println("OK");
                }
        }
    %>

    </body>
    
</html>
