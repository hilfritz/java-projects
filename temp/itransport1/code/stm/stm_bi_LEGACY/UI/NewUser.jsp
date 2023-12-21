<%-- 
    Document    : NewUser.jsp
    History     : 

    Date           User        Comments
    07.06.2012      HT         Modified the page
--%>

<%@ include file="websession.jsp"%>


<%
   StatUserVO statUserVO = (StatUserVO) request.getAttribute(StaticConstant.RESULT);

   if (!sessionUtil.checkIsAdministrator(true))
	 return;

   //if (!sessionUtil.hasFunctionAccess(null, "create user", null, true))
   //	 return;
%>

<html>
    
    <head>
        <meta http-equiv="Pragma" content="No-cache">
        <meta http-equiv="Cache-Control" content="no-cache">
        <meta http-equiv="Expires" content="-1">
        <title>Create New User</title>
        <link rel="stylesheet" href="css/stat.css" type="text/css">
    </head>

    <%@ include file="webspecifics.jsp"%>
    
    <script type="text/javascript" src="js/selectoption.js"></script> 
    
    <script language="javascript">
    $().ready(function() {  
    
    $('#add').button();
    
    $('#add').click(function() {  
        $('#allgroups option:selected').remove().appendTo('#currentgroups'); 
            var currentgroups_options = $("#currentgroups option");

            currentgroups_options.sort(function(a,b) {
            if (a.text > b.text) return 1;
            else if (a.text < b.text) return -1;
            else return 0
            })

            $("#currentgroups").empty().append( currentgroups_options );
        return true; 
    });  
    
    $('#remove').button();
    
    $('#remove').click(function() {  
            $('#currentgroups option:selected').remove().appendTo('#allgroups');

        var allgroups_options = $("#allgroups option");

            allgroups_options.sort(function(a,b) {
            if (a.text > b.text) return 1;
            else if (a.text < b.text) return -1;
            else return 0
            })

            $("#allgroups").empty().append( allgroups_options );
            return true;
        //return !$('#currentgroups option:selected').remove().appendTo('#allgroups')
    });  
    });  

    function validateForm(form)
    {
            if (form.username.value == '')
            {
                    alert("User Name must be entered.");
                    form.username.focus();
                    return false;
            }

        if (form.accessLevel.value == 'none')
        {
                    alert("Access Level must be entered.");
                    form.accessLevel.focus();
                    return false;
        }

            if (form.newpassword.value == '')
            {
                    alert("New Password must be entered.");
                    form.newpassword.focus();
                    return false;
            }

        if (form.newpassword.value.length < 8)
            {
                    alert("New Password minimum length is 8 characters.");
                    form.newpassword.focus();
                    return false;
            }

            /*if (!analyzeString(form.newpassword.value))
            {
                    alert("New Password must start with letter and have at least one letter, one digit and one special characters (#,$,_).");
                    form.newpassword.focus();
                    return false;
            }*/

            if (form.confirmpassword.value == '')
            {
                    alert("Confirm New Password must be entered.");
                    form.confirmpassword.focus();
                    return false;
            }

        if (form.confirmpassword.value.length < 8)
            {
                    alert("Confirm New Password minimum length is 8 characters.");
                    form.confirmpassword.focus();
                    return false;
            }

            /*if (!analyzeString(form.confirmpassword.value))
            {
                    alert("Confirm New Password must start with letter and have at least one letter, one digit and one special characters (#,$,_).");
                    form.confirmpassword.focus();
                    return false;
            }*/

        for(i=0; i < form.currentgroups.length; i++)
            {
                    form.currentgroups.options[i].selected = true;
            }

            return true;
    }
    </script>
    
    <body onload="document.form.username.focus();">
        
        <div align="center">

            <div align="center" style="width: 1024px;">
   
            <%
            //display error messages
            List errorMessages = (List) request.getAttribute(StaticConstant.ERROR_MESSAGE);
            if (errorMessages != null && errorMessages.size() > 0)
            {
                    out.println("<br><font color='#FF0000'><ol>");
                    for(Iterator itr = errorMessages.iterator(); itr.hasNext(); )
                    {
                            String errorMessage = (String) itr.next();
                            out.println("<li>"+errorMessage+"</li>");
                    }
                out.println("</ol></font><br>");
            }
            %>
            
            <b><font color="#2e4057" size="3"><img border="0" src="images/view.JPG" width="68" height="98">&nbsp;Create New User</font></b>
            <br><br>
            
            <form name="form" action="<%=STATweb%>newuser" method="POST" onsubmit="return validateForm(document.form);">
                
                <table border="1" width="80%" cellpadding="0" cellspacing="0" style="border-style:1px ridge #2e4057">

                    <tr height="30">
                        <td>
                        <p align="right"><font color="#2e4057"><b>User Name :</b>&nbsp;</font></p>
                            </td>
                        <td>
                            <input name="username" size="20" maxlength="20" value="<%= !StringUtils.isEmpty(statUserVO.getUsername()) ? statUserVO.getUsername() : "" %>"> &nbsp;<font color="#ff0000">*</font>
                            </td>
                    </tr>
                    <tr height="30">
                        <td>
                        <p align="right"><font color="#2e4057"><b>Real Name :</b>&nbsp;</p>
                            </td>
                        <td>
                            <input name="realname" size="20" maxlength="50" value="<%= !StringUtils.isEmpty(statUserVO.getRealName()) ? statUserVO.getRealName() : "" %>">
                            </td>
                    </tr>
                    <tr height="30">
                        <td>
                        <p align="right"><font color="#2e4057"><b>Access Level :</b>&nbsp;</font></p>
                            </td>
                        <td>
                                <select size="1" name="accessLevel">
                                    <option value="none">-Please Select-</option>
                                    <% 
                                    List accessLevelList = AccessLevelCode.sortedList(); 
                                    for(Iterator itr = accessLevelList.iterator(); itr.hasNext();)
                                    {
                                            AccessLevelCode accessLevelCode = (AccessLevelCode) itr.next();
                                    %>
                            <option value="<%= accessLevelCode.getKey() %>" <%= (statUserVO.getAccessLevel() != null && accessLevelCode.getKey().equalsIgnoreCase(statUserVO.getAccessLevel().toString())) ? "selected" : "" %>><%= accessLevelCode.getKey() %> - <%= accessLevelCode.getDescription() %></option>
                                    <% } %>
                                    </select>
                                    &nbsp;<font color="#ff0000">*</font>
                        </td>
                    </tr>
                    <tr height="30">
                        <td>
                        <p align="right"><font color="#2e4057"><b>New Password :</b>&nbsp;</font></p>
                            </td>
                        <td>
                            <input type="password" name="newpassword" size="20" maxlength="30" value="<%= !StringUtils.isEmpty(statUserVO.getPassword()) ? statUserVO.getPassword() : "" %>"> &nbsp;<font color="#ff0000">*</font>
                            </td>
                    </tr>
                    <tr height="30">
                        <td>
                        <p align="right"><font color="#2e4057"><b>Confirm New Password :</b>&nbsp;</font></p>
                            </td>
                        <td>
                            <input type="password" name="confirmpassword" size="20" maxlength="30" value="<%= !StringUtils.isEmpty(statUserVO.getConfirmPassword()) ? statUserVO.getConfirmPassword() : "" %>"> &nbsp;<font color="#ff0000">*</font>
                            </td>
                    </tr>
                    <tr height="30">
                        <td>
                        <p align="right"><font color="#2e4057"><b>Oracle Discoverer :</b>&nbsp;</font></p>
                            </td>
                        <td>
                            <input type="checkbox" name="discovereraccess" value="Y" <%= ("Y".equalsIgnoreCase(statUserVO.getStatusDiscoverer())) ? "checked" :  "" %>> tick for create.
                            </td>
                    </tr>
                    <tr height="30">
                        <td valign="top">
                        <p align="right"><font color="#2e4057"><b>Groups:</b>&nbsp;</font></p>
                            </td>
                        <td>
                            <table border="0" cellspacing="0" cellpadding="0">
                            <tr>
                                <td width="30%">
                                    <font size="1">All groups</font><br>
                            <select multiple size="10" name="allgroups" id="allgroups" style="width:200px;">
                                    <% 
                                            ResultList resultList = statUserVO.getResultList();
                                        if (resultList != null && resultList.getResults() != null)
                                            {
                                            for(Iterator itr = resultList.getResults().iterator(); itr.hasNext();)
                                                {
                                                            StatGroupVO statGroupVO = (StatGroupVO) itr.next();
                                                            if (statUserVO.getGroupsHTML() != null && statUserVO.getGroupsHTML().contains(statGroupVO.getGroupId()+"|"+statGroupVO.getGroupName()))
                                                    {
                                                                    continue;
                                                            }
                                    %>
                                                <option value="<%= statGroupVO.getGroupId()+"|"+statGroupVO.getGroupName() %>"><%= statGroupVO.getGroupName() %></option>
                                        <%
                                                }
                                            }
                                            %>
                                            </select>  

                        </td>
                            <td width="10%" align="center">
                                &nbsp;<input type="button" name="add" id="add"  style="font-size: 8pt;" value=" &gt;&gt; " onClick="moveSelectedOptions(this.form['allgroups'],this.form['currentgroups'],true,'')"></a>&nbsp;<br><br> 
                            &nbsp;<input type="button" name="remove" id="remove"  style="font-size: 8pt;" value=" &lt;&lt; " onClick="moveSelectedOptions(this.form['currentgroups'],this.form['allgroups'],true,'')"></a>&nbsp;
                            </td>
                            <td>
                                <font size="1">Current groups</font><br>
                                    <select name="currentgroups"  multiple size="10" id="currentgroups" style="width:200px;">
                                    <script language="javascript">
                                            <% 
                                            if (statUserVO.getGroupsHTML() != null && statUserVO.getGroupsHTML().size()>0)
                                            {
                                                    for(Iterator itr=statUserVO.getGroupsHTML().iterator(); itr.hasNext(); )
                                                    {
                                                            String groupStr = (String) itr.next();
                                                            StringTokenizer st = new StringTokenizer(groupStr, "|");
                                                            String groupId = st.nextToken();
                                                            String groupName = st.nextToken();
                                            %>
                                            //$("#currentgroups").append($("<option></option>").attr("value", "<%= groupId %>|<%= groupName %>").text("<%= groupName %>"));
                                            document.getElementById("currentgroups").options[document.getElementById("currentgroups").options.length] = new Option("<%= groupName %>", "<%= groupId %>|<%= groupName %>", false, false);
                                            <%   }
                                            }
                                            %>
                            </script>
                                    </select> 
                        </td> 
                            </tr>
                            </table>
                            </td>
                    </tr>

                </table>
                            
                <p align="center">
                    <input type="hidden" name="counter" value="<%= statUserVO.getCounter() %>">
                    <input type="submit" id="jButton" value="Save" name="Submit" onclick="return validateForm(document.form);" style="font-size: 8pt;">
                    <input type="button" id="jButton2" value="Return" name="Cancel" onclick="javascript:window.history.go(-<%= statUserVO.getCounter()+1 %>);" style="font-size: 8pt;">
                </p>
                
            </form>
                
        </div>
        </div>
                
    </body>
    
</html>
