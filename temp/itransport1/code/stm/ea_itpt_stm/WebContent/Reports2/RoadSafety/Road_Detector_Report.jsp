<%-- 
    Document    : Road_Detector_Report.jsp
    Created     : Feb 8, 2012, 10:46:05 AM
    Author      : Harvy Torres
    History     : 

    Date           User        Comments
    23.05.2012      HT         Modified.

--%>

<%@ include file="../../websession.jsp"%>

<html>
    
    <head>
        <meta http-equiv="Content-Language" content="en-us">
        <meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
        <meta name="GENERATOR" content="Microsoft FrontPage 5.0">
        <meta name="ProgId" content="FrontPage.Editor.Document">
        <title>Road Safety Eng - Road Detector Report</title>
        <link type="text/css" href="../../css/jspPages.css" rel="Stylesheet"/>
    </head>
    
    <%@ include file="../../webspecifics2.jsp"%>
    
    <jsp:useBean id="MYdboBean" scope="page" class="itpt.stm.DboBean"></jsp:useBean>

    <%	
        ArrayList getAllName  = new ArrayList();

        MYdboBean.setSQLQuery("SELECT DISTINCT substr(b.LOC_DESC,1,70) LOC_DESC  FROM GIS_GLIDE_SITE a, GIS_INTERSECTION b WHERE a.node_id = b.node_id");
        try{
            MYdboBean.makeConnection();												
            if(MYdboBean.checkStatement()){											
                if(MYdboBean.RunQuery()){											
                    while(MYdboBean.getNextRec()){	
                        getAllName.add(MYdboBean.getStrColumn("LOC_DESC"));
                    }
                }
            }
        }catch(Exception e){
            MYdboBean.takeDown();
            e.printStackTrace();
        }
        MYdboBean.takeDown();	

    %>
    
    <script language="javascript">
        $(function() {
            var getAllData = new Array(<%
                for(int x=0; x < getAllName.size(); x++){
                    out.print("\""+getAllName.get(x) +"\"");
                    if(x+1 < getAllName.size()){
                        out.print(",");
                    }
                }
            %>);
            $("#tags").autocomplete({
                minLength : 2,
                source: getAllData
            });
        });

        function validateForm(){

            if((document.RdDetSearchFrm1.junctiontxt.value == "")||(document.RdDetSearchFrm1.junctiontxt.value == null)){
                document.RdDetSearchFrm2.submit();
            }else{
                document.RdDetSearchFrm1.submit();
            }
            return true;
        }
    </script>

    <body>

    <div align="center">

        <div align="center" style="width: 1024px;">

        <br>
        <p><b><font color="#000000" size="3" face="Arial">ROAD SAFETY ENG - Road Detector Report</b></font></b></p>
        <br>
        <table>
            <tr>
                <td align="center">
                    <ul style="list-style-type: none">
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Enter junction name or click submit for selection by junction name.</li></font>
                    </ul>
                </td>
            </tr>
            <br><br>
        <tr>
            <form name="RdDetSearchFrm1" method="POST" action="<%=RoadSafetyDir%>Road_Detector.jsp<%= paramStr %>&SearchBy=Name" target="_self">
            <td width="90%" align="center"  height="30">
                <b><font face="Bookman Old Style" size="2" color="#2e4057">Junction name</font></b> &nbsp;
                <input type="text" name="junctiontxt" size="100" id="tags"/>
            </td>

            </form>
            <form name="RdDetSearchFrm2" method="POST" action="<%=RoadSafetyDir%>Road_Detector.jsp<%= paramStr %>&SearchBy=All" target="_self">
            </form>
        </tr>
        </table>
        <br>

        <p align="center">
            <input type="submit" value="Submit" id="jButton" tabindex="3" onClick="return validateForm();">
        </p>
        
        </div>
            
    </div>

    </body>

</html>

