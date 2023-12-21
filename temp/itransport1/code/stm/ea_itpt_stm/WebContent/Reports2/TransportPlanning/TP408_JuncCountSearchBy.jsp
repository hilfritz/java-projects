<%-- 
    Document    : TP408_JuncCountSearchBy.jsp
    Created     : Feb 8, 2012, 10:46:05 AM

    History     : 

    Date           User        Comments
    01.06.2012      HT         Modified 
--%>

<%@ include file="../../websession.jsp"%>

<html>

    <head>
        <meta http-equiv="Content-Language" content="en-us">
        <meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
        <meta name="GENERATOR" content="Microsoft FrontPage 4.0">
        <meta name="ProgId" content="FrontPage.Editor.Document">
        <title>Planning - Junction Count Data </title>
        <link type="text/css" href="../../css/jspPages.css" rel="Stylesheet"/>
    </head>
    
    <%@ include file="../../webspecifics2.jsp"%>
         
    <jsp:useBean id="MYdboBean" scope="page" class="itpt.stm.DboBean"></jsp:useBean>

    <%	
        ArrayList getAllName  = new ArrayList();
        

        MYdboBean.setSQLQuery("SELECT DISTINCT substr(b.LOC_DESC,1,70) LOC_DESC  FROM GIS_GLIDE_SITE a, GIS_INTERSECTION b "
                + "WHERE a.node_id = b.node_id order by LOC_DESC");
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
        
        function validateForm(form){
            var result = true;

            if (form.txtjunction.value == '' || form.txtjunction.value==null) 
            {
                result=false;
                alert('Please enter junction name');
            }
            if (result)
            { 
                form.submit();
            }

            return result;
        }
    </script>

    <body>
        
        <div align="center">

            <div align="center" style="width: 1024px;">
                
                <br><p><b><font color="#000000" size="3" face="Arial">Junction Count Data</font></b></p>
                <br>
                    <table>
                        <tr>
                            <td align="left">
                                <ol>
                                    <font face="Bookman Old Style" size="2" color="#000000"><li>Enter junction name</li></font>
                                    <font face="Bookman Old Style" size="2" color="#000000"><li>Click "Submit" button to generate report.</li></font>
                                </ol>
                            </td>
                        </tr>
                    </table>

                <br>

                <form name="NetInfoJuncSelFrm" method="POST" action="<%=TransportPlanningDir%>TP408_JuncCountCfg.jsp<%= paramStr %>" target="_self">
                    <table border="0" cellpadding="0" cellspacing="0" width="850">

                        <tr>
                            <td width="100%" align="center"><font size="2" face="Bookman Old Style" color="#2e4057">
                                <b>Junction name</b></font>
                                <input type="text" name="txtjunction" size="70" value="" id="tags">
                            </td>
                        </tr>
                    </table>

                    <p align="center">
                        <input type="submit" value="Submit" id="jButton" name="B1" tabindex="3">
                    </p>

                </form>           
                    
            </div>
                                      
        </div>
                    
    </body>

</html>

