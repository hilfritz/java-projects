<%-- 
    Document    : ViewGroups.jsp
    Created     : Feb 8, 2012, 10:46:05 AM
    Author      : Harvy Torres
    Description : This page is used to display the page where the user
                   can create/modify/delete Admin Functions Group
    History     : 

    Date           User        Comments
    17.05.2012      HT         Modified the page
    09.12.2014      HT         Updates for the viewing of the users to implement
                               the table search
--%>

<%@ include file="websession.jsp"%>

<%    if (!sessionUtil.hasFunctionAccess(null, "view groups", null, false) && !sessionUtil.hasFunctionAccess(null, "group management", null, false)) {
        sessionUtil.accessRightError();
        return;
    }
%>

<html>

    <head>
        <title>View Groups</title>
        <link rel="StyleSheet" href="css/stat.css" type="text/css"/>
        <%@ include file="webspecifics.jsp"%>

        <script type="text/javascript" src="js/jquery.searcher.js"></script>
        <jsp:useBean id="MYdboBean" scope="page" class="itpt.stm.DboBean"></jsp:useBean>

            <script language="javascript">

                $(function() {
                    $("#dialog:ui-dialog").dialog("destroy");

                    $("#dialog-confirm").dialog({
                        autoOpen: false,
                        resizable: false,
                        height: 150,
                        modal: true,
                        buttons: {
                            "Yes": function() {
                                deleteGroup(document.viewgroups);
                                $(this).dialog("close");
                            },
                            "No": function() {
                                $(this).dialog("close");
                            }
                        }
                    });

                    $(".opener").click(function() {
                        $("#dialog-confirm").dialog("open");
                        return false;
                    });
                });

                /* Function to delete the group */
                function deleteGroup(form)
                {
                    var groupid = '';

                    for (i = 0; i < form.groupid.length; i++)
                    {
                        if (form.groupid[i].checked)
                        {
                            groupid = form.groupid[i].value
                        }
                    }

                    if (groupid == '')
                    {
                        if (form.groupid.checked)
                        {
                            groupid = form.groupid.value;
                        }
                        else
                        {
                            alert('Please select group name!');
                            return false;
                        }
                    }

                    form.action = '<%=STATweb%>deletegroup?pg=<%= !StringUtils.isEmpty(request.getParameter("pg")) ? request.getParameter("pg") : ""%>&id=' + groupid;

                    form.submit();

                    return true;
                }

                /* Function to edit the group */
                function editGroup(form)
                {
                    var groupid = '';

                    for (i = 0; i < form.groupid.length; i++)
                    {
                        if (form.groupid[i].checked)
                        {
                            groupid = form.groupid[i].value
                        }
                    }
                    if (groupid == '')
                    {
                        if (form.groupid.checked)
                        {
                            groupid = form.groupid.value;
                        }
                        else
                        {
                            alert('Please select the radio button!');
                            return false;
                        }
                    }

                    location.href = '<%=STATweb%>modifygroup?pg=<%= !StringUtils.isEmpty(request.getParameter("pg")) ? request.getParameter("pg") : ""%>&id=' + groupid;

                    return true;
                }
        </script>
    </head>

    <body>

        <div align="center" class="container">

            <div align="center" style="width: 1024px;">

                <%
                    if ((String) request.getAttribute(StaticConstant.ERROR_MESSAGE) != null) {
                        out.println("<br><font color='#2e4057'><ol>");
                        out.println("<li>" + (String) request.getAttribute(StaticConstant.ERROR_MESSAGE) + "</li>");
                        out.println("</ol></font><br>");
                    }
                %>

                <b><font color="#2e4057" size="3"><img border="0" src="images/view.JPG" width="68" height="98">&nbsp;View Groups</font></b>

                <br><br>

                <form name="viewgroups" action="<%=STATweb%>viewgroups" method="POST">

                    <table id="tabledata" width="60%" border="1" cellspacing="0" cellpadding="3" style="border-style:1px ridge #2e4057">

                        <thead>
                            <tr align="rigth"><label width="150px"><b>Search: <input id="tablesearchinput" type="text" /></label>                                
                            </tr>
                            <tr align="center"> 
                                <td>&nbsp;</td>
                                <td width="30" height="25" >
                                    <b>No</b>
                                </td>
                                <td>
                                    <b>Group Name</b>
                                </td>
                            </tr>
                        </thead>

                        <tbody>

                            <%
                                int serial_no = 1;

                                MYdboBean.setSQLQuery("SELECT * FROM STAT_GROUP ORDER BY 2 ASC");

                                try {
                                    MYdboBean.makeConnection();
                                    if (MYdboBean.checkStatement()) {
                                        if (MYdboBean.RunQuery()) {
                                            while (MYdboBean.getNextRec()) {

                            %>

                            <tr> 
                                <td align="left" style="overflow:hidden; width: 5px">
                                    <input type="radio" name="groupid" value="<%=MYdboBean.getStrColumn("GROUP_ID")%>" >
                                </td> 

                                <td width="30" align="center">
                                    &nbsp;<%=serial_no++%>
                                </td>

                                <td align="center"><%=MYdboBean.getStrColumn("GROUP_NAME")%></td>
                            </tr>

                            <%

                                            }
                                        }
                                    }
                                } catch (Exception e) {
                                    MYdboBean.takeDown();
                                    e.printStackTrace();
                                }
                                MYdboBean.takeDown();
                            %>

                        </tbody>

                        <tfoot>
                            <tr> 
                                <td colspan="5" height="30" align="right">
                                </td>
                            </tr>
                        </tfoot>
                    </table>
                    <script>
                        $("#tabledata").searcher({
                            inputSelector: "#tablesearchinput"
                        });
                    </script>
                    <br>


                    <input type="button" name="newgroup" id="jButton" value="Create" onclick="location.href = '<%=STATweb%>newgroup'" target="main" style="font-size: 8pt;">

                    <input type="button" name="editgroup" id="jButton2" value="Modify" onclick="return editGroup(document.viewgroups)" target="main" style="font-size: 8pt;">

                    <input type="button" name="deletegroup" id="jButton3" class="opener" value="Delete" target="main" style="font-size: 8pt;">

                    <div id="dialog-confirm" title="Delete Group Window">
                        <p><span class="ui-icon ui-icon-alert" style="float:left; margin:0 7px 20px 0;"></span>Are you sure you want to delete this group?</p>
                    </div>

                </form>

            </div>
        </div>

    </body>

</html>