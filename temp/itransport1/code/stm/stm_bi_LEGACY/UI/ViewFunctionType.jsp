<%-- 
    Document    : ViewGroups.jsp
    Created     : Feb 8, 2012, 10:46:05 AM
    Author      : Harvy Torres
    Description : This page is used to display the page where the user
                   can create/modify/delete Admin Functions Group
    History     : 

    Date           User        Comments
    17/05/2012      HT         Modified the page
--%>

<%@ include file="websession.jsp"%>

<%
    if (!sessionUtil.checkIsAdministrator(true))
            return;
%>

<html>
    
    <head>
        <meta content="text/html; charset=ISO-8859-1" http-equiv="content-type">
        <title>View Function Type</title>
        <link rel="stylesheet" href="css/stat.css" type="text/css">
    </head>

    <%@ include file="webspecifics.jsp"%>

    <script language="javascript">
        function viewFunctions()
        {
            var functypeid='';
            
            for (i=0; i<form.functypeid.length; i++)
            {
                if(form.functypeid[i].checked) 
                {
                        functypeid = form.functypeid[i].value
                }
            }
            
            if (functypeid == '')
            {
                    if (form.functypeid.checked)
                    {
                    functypeid = form.functypeid.value;
                    }
                    else
                    {
                            alert('Please select the radio button!');
                            return false;
                    }
            }

            location.href='<%=STATweb%>viewfunctions?functype='+functypeid;
            return true;
        }
    </script>

    <body>
        
        <div align="center"> 

            <div align="center" style="width: 1024px;">

            <b><font color="#2e4057" size="3"><img border="0" src="images/view.JPG" width="68" height="98">&nbsp;View Function Type</font></b>

            <br><br>

                <form name="form" method="post" onsubmit="return viewFunctions();">

                    <table width="40%" border="1" cellspacing="0" cellpadding="3" style="border-style:1px ridge #2e4057">

                            <%  
                                List functionTypeList = FunctionTypeCode.sortedList(); 
                                for(Iterator itr1 = functionTypeList.iterator(); itr1.hasNext();)
                                {
                                    FunctionTypeCode functionTypeCode = (FunctionTypeCode) itr1.next();
                            %>
                                <tr align="center">
                                    <td align="left" style="overflow:hidden; width: 5px">
                                        <input type="radio" name="functypeid" value="<%= functionTypeCode.getKey() %>">
                                    </td>

                                    <td>
                                        <%= functionTypeCode.getDescription() %>
                                    </td>
                                </tr>
                            <% 
                                }
                            %>

                    </table>

                </form>        

                <p align="center">
                    <input type="button" name="submit" id="jButton" value="Submit" onclick="return viewFunctions();" style="font-size: 8pt;"></td>
                </p>

            </div>
                            
        </div>

    </body>
    
</html>
