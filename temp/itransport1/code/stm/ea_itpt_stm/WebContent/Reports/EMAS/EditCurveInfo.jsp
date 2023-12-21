<%-- 
    Document    : EditCurveInfo.jsp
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
        <title>Edit curve point</title>
        <link type="text/css" href="../../css/jspPages.css" rel="Stylesheet"/>
    </head>

    <%@ include file="../../webspecifics.jsp"%>
    
    <jsp:useBean id="MYdboBean" scope="page" class="itpt.stm.DboBean"></jsp:useBean>

    <body>
        
        <div align="center">

            <%
                    String selVer = request.getParameter("SelVer");
                    String selType= request.getParameter("Type");
                    String latestVer = request.getParameter("LatestVer");
            %>

            <p><b><font face="Bookman Old Style" size="2">Type: <%=selType%> - Curve point version: <%=selVer%> </font><br>

            <%
                    String ptX="";
                    String ptY="";
                    String ptStr="";
                    String ptvc="";
                    String vc1="";
                    String vc2="";
                    String vc3="";
                    String vc4="";
                    String ax1="";	String ay1="";
                    String ax2="";	String ay2="";
                    String ax3="";	String ay3="";
                    String ax4="";	String ay4="";
                    String ax5="";	String ay5="";

                    int	start=0;

                    if(!(selVer.equals("0"))){

                            MYdboBean.setSQLQuery("SELECT * FROM dbo.TEWG_CURVE where SYSTEM='"+selType+"' AND VERSION="+selVer+" order by Y DESC");

                            try{
                                    MYdboBean.makeConnection();												
                                    if(MYdboBean.checkStatement()){											
                                            if(MYdboBean.RunQuery()){											
                                                    while(MYdboBean.getNextRec()){	
                                                            if(MYdboBean.getStrColumn("SYSTEM").equals(selType)){
                                                                    ptX	 = MYdboBean.getStrColumn("X");
                                                                    ptY	 = MYdboBean.getStrColumn("Y");
                                                                    ptvc = MYdboBean.getStrColumn("VC_VALUE");

                                                                    // extract area points cordinates
                                                                    if(MYdboBean.getStrColumn("FLAG").equals("0")){
                                                                            if(start != 0){
                                                                                    ptStr=ptStr.concat(",");
                                                                            }
                                                                            else{
                                                                                    start = 1;
                                                                            }
                                                                            ptStr=ptStr.concat("(");
                                                                            ptStr=ptStr.concat(ptX);
                                                                            ptStr=ptStr.concat(",");
                                                                            ptStr=ptStr.concat(ptY);
                                                                            ptStr=ptStr.concat(")");
                                                                    }
                                                                    else{
                                                                            //ptStr=ptStr.concat(FLAG);
                                                                            if(MYdboBean.getStrColumn("FLAG").equals("A")){
                                                                                    ax1 = ptX;	ay1 = ptY;
                                                                                    vc1 = ptvc;
                                                                            }
                                                                            if(MYdboBean.getStrColumn("FLAG").equals("B")){
                                                                                    ax2 = ptX;	ay2 = ptY;
                                                                                    vc2 = ptvc;
                                                                            }
                                                                            if(MYdboBean.getStrColumn("FLAG").equals("C")){
                                                                                    ax3 = ptX;	ay3 = ptY;
                                                                                    vc3 = ptvc;
                                                                            }
                                                                            if(MYdboBean.getStrColumn("FLAG").equals("D")){
                                                                                    ax4 = ptX;	ay4 = ptY;
                                                                                    vc4 = ptvc;
                                                                            }
                                                                            if(MYdboBean.getStrColumn("FLAG").equals("E")){
                                                                                    ax5 = ptX;	ay5 = ptY;
                                                                            }
                                                                    }
                                                            }// if(MYdboBean.getStrColumn("SYSTEM").equals(selType)){
                                                    }// while(MYdboBean.getNextRec()){
                                            }// if(MYdboBean.RunQuery()){
                                    }// if(MYdboBean.checkStatement()){
                            }catch(Exception e){
                                MYdboBean.takeDown();
                                e.printStackTrace();
                            }

                            MYdboBean.takeDown();

                    }// if(!(selVer.equals("0"))){

            %>

            
            <br><font face="Arial" size="2">LOS Speed-Traffic Flow Curve Point Configuration For Expressways Curve</font><br><br>
            
            <form name="EditRphListfrm" method="POST" action="<%=EMASDir%>SaveCurveInfo.jsp">
                
                <font face="Arial" size="2">Curve Points - (x1,y1),(x2,y2),....</font><br>

                <input type="text" name="CurvePoint" size="150" value="<%=ptStr%>"><br>

                <b><font face="Bookman Old Style" size="2">Configure Area Marking Points</font></b>

                <table border="1" width="300">
                    <tr>
                        <td align="center"><font face="Bookman Old Style" size="2" color="#2e4057"><b>Area Point X</b></font></td>
                        <td align="center"><font face="Bookman Old Style" size="2" color="#2e4057"><b>Area Point Y</b></font></td>
                        <td align="center"><font face="Bookman Old Style" size="2" color="#2e4057"><b>V/C Value</b></font></td>
                    </tr>
                    <tr>
                        <td align="center" ><b><font face="Bookman Old Style" size="2" color="#2e4057">X1: </font></b><input type="text" name="AX1" size="4" value="<%=ax1%>"></td>
                        <td align="center" ><b><font face="Bookman Old Style" size="2" color="#2e4057">Y1: </font></b><input type="text" name="AY1" size="4" value="<%=ay1%>"></td>
                        <td align="center" ><input type="text" name="AV1" size="6" value="<%=vc1%>"></td>
                    </tr>
                    <tr>
                        <td align="center"><b><font face="Bookman Old Style" size="2" color="#2e4057">X2:
                        </font></b><input type="text" name="AX2" size="4" value="<%=ax2%>"></td>
                        <td align="center"><b><font face="Bookman Old Style" size="2" color="#2e4057">Y2:
                        </font></b><input type="text" name="AY2" size="4" value="<%=ay2%>"></td>
                        <td align="center"><input type="text" name="AV2" size="6" value="<%=vc2%>"></td>
                    </tr>
                    <tr>
                        <td align="center" ><b><font face="Bookman Old Style" size="2" color="#2e4057">X3:
                        </font></b><input type="text" name="AX3" size="4" value="<%=ax3%>"></td>
                        <td align="center" ><b><font face="Bookman Old Style" size="2" color="#2e4057">Y3:
                        </font></b><input type="text" name="AY3" size="4" value="<%=ay3%>"></td>
                        <td align="center" ><input type="text" name="AV3" size="6" value="<%=vc3%>"></td>
                    </tr>
                    <tr>
                        <td align="center"><b><font face="Bookman Old Style" size="2" color="#2e4057">X4:
                        </font></b><input type="text" name="AX4" size="4" value="<%=ax4%>"></td>
                        <td align="center"><b><font face="Bookman Old Style" size="2" color="#2e4057">Y4:
                        </font></b><input type="text" name="AY4" size="4" value="<%=ay4%>"></td>
                        <td align="center"><input type="text" name="AV4" size="6" value="<%=vc4%>"></td>
                    </tr>
                    <tr>
                        <td align="center" ><b><font face="Bookman Old Style" size="2" color="#2e4057">X5:
                        </font></b><input type="text" name="AX5" size="4" value="<%=ax5%>"></td>
                        <td align="center" ><b><font face="Bookman Old Style" size="2" color="#2e4057">Y5:
                        </font></b><input type="text" name="AY5" size="4" value="<%=ay5%>"></td>
                        <td align="center" ></td>
                    </tr>
                </table>

                <input type="hidden" name="Type" value="<%=selType%>">
                <input type="hidden" name="SelVer" value="<%=selVer%>">
                <input type="hidden" name="LatestVer" value="<%=latestVer%>">

                <p align="center">
                    <input type="submit" value="Submit" id="jButton" tabindex="3">
                </p>

            </form>
            
        </div>
            
    </body>
    
</html>


