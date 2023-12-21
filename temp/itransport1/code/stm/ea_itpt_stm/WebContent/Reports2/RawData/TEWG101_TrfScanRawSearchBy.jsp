
<%@ include file="../../websession.jsp"%>


<html>
    
    <head>
        <meta http-equiv="Content-Language" content="en-us">
        <meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
        <meta name="GENERATOR" content="Microsoft FrontPage 4.0">
        <meta name="ProgId" content="FrontPage.Editor.Document">
        <title>i-Transport - Traffic Scan Raw Data Report</title>
        <link type="text/css" href="../../css/jspPages.css" rel="Stylesheet"/>
        <%@ include file="../../webspecifics2.jsp"%>
    </head>
    
    <jsp:useBean id="MYdboBean" scope="page" class="itpt.stm.DboBean"></jsp:useBean>

    <%	
        ArrayList getAllName  = new ArrayList();

        MYdboBean.setSQLQuery("SELECT DISTINCT roadname from gis_carriageway");
        try{
            MYdboBean.makeConnection();												
            if(MYdboBean.checkStatement()){											
                if(MYdboBean.RunQuery()){											
                    while(MYdboBean.getNextRec()){	
                        getAllName.add(MYdboBean.getStrColumn("roadname"));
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
    </script>
    
    <body>

        <div align="center">

            <div align="center" style="width: 1024px;">

            <br>
            <p><b><font color="#000000" size="3" face="Arial">Traffic Scan Raw Data Report</font></b></p>
            <br>
            <table>
                <tr>
                    <td align="left">
                    <ol>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Enter road name.</li></font>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Click "Submit" button to generate report.</li></font>
                    </ol>
                    </td>
                </tr>
            </table>
            <br>


            <form name="TrfScanSearchBy" method="POST" action="<%=RawDataDir%>TEWG101_TrfScanRawCfg.jsp<%= paramStr %>" target="_self">
                <table border="1" cellpadding="0" cellspacing="0" width="850" style="border-style:1px ridge #2e4057">
                <tr>
                    <td colspan="3" align="center" width="850"><b><font face="Bookman Old Style" size="2"  color="#2e4057">Select
                    by</font></b></td>
                </tr>
                <tr>

                    <td width="80%" align="center">
                    <font face="Bookman Old Style" size="2" color="#2e4057"><b>Road Name</b></font>
                                    &nbsp;&nbsp;&nbsp;   
                    <input type="text" name="SelLoc" size="80" id="tags"></td>

                </tr>
                </table>
                <p align="center">
                    <input type="submit" value="Submit" name="B3">
                </p>
            </form>

            </div>

        </div>

    </body>

</html>

