<%-- 
    Document    : Accident_Record_Report.jsp
    Created     : Feb 8, 2012, 10:46:05 AM
    Author      : Harvy Torres
    History     : 

    Date           User         Comments
    23.05.2012      HT          Modified.
    29.05.2012      HT          Added functionality checking for the Expressway

--%>

<%@ include file="../../websession.jsp"%>

<html>
    
    <head>
        <meta http-equiv="Content-Language" content="en-us">
        <meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
        <meta name="GENERATOR" content="Microsoft FrontPage 5.0">
        <meta name="ProgId" content="FrontPage.Editor.Document">
        <title>Road Safety Eng - Expressway & Arterial Configuration</title>
        <link rel="stylesheet" href="../../css/jspPages.css" type="text/css" />
    </head>

    <%@ include file="../../webspecifics.jsp"%> 
    
    <jsp:useBean id="MYdboBean" scope="page" class="itpt.stm.DboBean"></jsp:useBean>
        
    <%
        ArrayList getEwayName  = new ArrayList();
        ArrayList getArterialName  = new ArrayList();
        
        MYdboBean.setSQLQuery("SELECT DECODE(EWAY_LAB,'TUN','CTE TUNNEL',EWAY_LAB) EWAYNAME FROM EWAY_CONFIG ");
        try{
                MYdboBean.makeConnection();
                if(MYdboBean.checkStatement()){
                        if(MYdboBean.RunQuery()){
                                while(MYdboBean.getNextRec()){
                                        getEwayName.add(MYdboBean.getStrColumn("EWAYNAME"));
                                }					
                        }
                }				
        }catch(Exception e){
            MYdboBean.takeDown();
            e.printStackTrace();
        }
        
        MYdboBean.setSQLQuery("SELECT DISTINCT ROADNAME FROM GIS_CARRIAGEWAY");
        try{
                MYdboBean.makeConnection();
                if(MYdboBean.checkStatement()){
                        if(MYdboBean.RunQuery()){
                                while(MYdboBean.getNextRec()){
                                        getArterialName.add(MYdboBean.getStrColumn("ROADNAME"));
                                }					
                        }
                }				
        }catch(Exception e){
            MYdboBean.takeDown();
            e.printStackTrace();
        }
    %>
    
    <script>
        $(function() {
           var getAllData = new Array(<%
                for(int x=0; x < getEwayName.size(); x++){
                    out.print("\""+getEwayName.get(x) +"\"");
                    if(x+1 < getEwayName.size()){
                        out.print(",");
                    }
                }
                out.print(",");
                for(int x=0; x < getArterialName.size(); x++){
                    out.print("\""+getArterialName.get(x) +"\"");
                    if(x+1 < getArterialName.size()){
                        out.print(",");
                    }
                }

            %>);
           $("#tags").autocomplete({
               minLength : 2,
               source: getAllData
           });
        });
    </script>

    
    <body>

        <% String selroadtype = (request.getParameter("SelRoadType") == null) ? "" : request.getParameter("SelRoadType"); %>

        <div align="center">

            <div align="center" style="width: 1024px;">

            <br><p><b><font color="#000000" size="3" face="Arial">ROAD SAFETY - Accident Records on Expressway and Arterial Road Report</font></b></p><br>
            
            <table border="0" cellpadding="0" cellspacing="0" >

            <tr>

                <td align="left">
                    <ol>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Choose Road Type.</li></font>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Enter Road Name.</li></font><br><br>
                        <ul>
                            <font face="Arial" size="2" color="#000000"><li><b>NOTE: </b> For Expressway, Road Name are AYE, BKE, CTE, ECP and etc...</li></font>
                        </ul><br>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Click "Submit" button to query record.</li></font>
                    </ol>
                </td>

            </tr>

            </table>

            <form name="CtStnCfgFrm" method="POST" action="<%=RoadSafetyDir%>Accident_Record.jsp<%= paramStr %>" >
                <table border="1" cellpadding="0" cellspacing="0" width="900" style="border-style:1px ridge #2e4057">

                <tr>
                    <td width="100%" align="center" height="30">
                        <font color="#2e4057" size="2" face="Bookman Old Style"><b>Road Type&nbsp;</b>
                        <% if(selroadtype==null || selroadtype.equals("") || selroadtype.equals("0")){ %>
                            <input type="radio" value="0" id="rdBtn1" name="SelRoadType" checked>Expressway&nbsp;
                        <%} else {%>
                            <input type="radio" value="0" id="rdBtn1" name="SelRoadType">Expressway&nbsp;  
                        <%}
                        if(selroadtype.equals("2")){%>
                            <input type="radio" value="2" id="rdBtn2" name="SelRoadType">Arterial Road&nbsp;
                        <%}else { %>
                            <input type="radio" value="2" id="rdBtn2" name="SelRoadType">Arterial Road&nbsp;
                        <%}
                        if(selroadtype.equals("4")){%>	
                            <input type="radio" value="4" id="rdBtn3" name="SelRoadType">All
                        <%}else{ %>
                            <input type="radio" value="4" id="rdBtn3" name="SelRoadType">All
                        <%} %>	           
                        </font>
                    </td>
                </tr> 
                
                <tr>

                    <td width="100%" height="30" align="center"  >
                    <p align="center"><font size="2" face="Bookman Old Style" color="#2e4057"><b> Road Name </b></font> 
                            <input type ="text" value="" name="selRoadDesc" size="70" id="tags">

                    </td>
                </tr>

                </table>

                <p align="center">
                    <input type="submit" value="Submit" id="jButton" tabindex="3" onClick="return checkRoadName();">
                </p>

            </form>

            </div>

        </div>

    </body>

</html>
