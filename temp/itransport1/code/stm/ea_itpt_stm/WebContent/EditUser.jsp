<%-- 
    Document    : EditUser.jsp
    History     : 

    Date           User        Comments
    07.06.2012      HT         Modified the page
--%>

<%@ include file="websession.jsp"%>

<%
   StatUserVO statUserVO = (StatUserVO) request.getAttribute(StaticConstant.RESULT);

   if (!sessionUtil.checkIsAdministrator(true))
	 return;

   //if (!sessionUtil.hasFunctionAccess(null, "modify user", null, true))
   //	 return;
%>

<html>
        
    <head>
        <meta http-equiv="Pragma" content="No-cache">
        <meta http-equiv="Cache-Control" content="no-cache">
        <meta http-equiv="Expires" content="-1">
        <title>Modify User</title>
        <link rel="stylesheet" href="css/stat.css" type="text/css">
    </head>

    <%@ include file="webspecifics.jsp"%>
    
    <script type="text/javascript" src="js/selectoption.js"></script> 
    
    <script language="javascript">
        $().ready(function() {  
        $('#add').button();
        $('#add').click(function() 
        {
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
        });  
        });  

        function validateForm(form)
        {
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

            if (form.newpassword.value.length < 12)
                {
                        alert("New Password minimum length is 12 characters.");
                        form.newpassword.focus();
                        return false;
                }
			
			if (form.newpassword.value.length > 20)
                {
                        alert("New Password maximum length is 20 characters.");
                        form.newpassword.focus();
                        return false;
                }

			if (form.newpassword.value == form.newpassword.value.toUpperCase())
            {
                alert("New Password must have at least one lowercase letter.");
                form.newpassword.focus();
                return false;
            }
			
			if (form.newpassword.value == form.newpassword.value.toLowerCase())
            {
                alert("New Password must have at least one uppercase letter.");
                form.newpassword.focus();
                return false;
            }
			
			var hasNumber = /\d/;
			if (!hasNumber.test(form.newpassword.value))
			{
                alert("New Password must have at least one number.");
                form.newpassword.focus();
                return false;
            }
			
			if (!isSpecialCharacters(form.newpassword.value))
            {
                alert("New Password must have at least one special characters.");
                form.newpassword.focus();
                return false;
            }


			if (form.confirmpassword.value == '')
			{
					alert("Confirm New Password must be entered.");
					form.confirmpassword.focus();
					return false;
			}
				
			if (form.newpassword.value != form.confirmpassword.value)
            {
                alert("New Password and Confirm Password are not the same.");
                form.newpassword.focus();
                return false;
            }

			if (form.disabled.value == '')
			{
					alert('Disabled status must be entered.');
					form.disabled.focus();
					return false;
			}

			for(i=0; i < form.currentgroups.length; i++)
			{
					form.currentgroups.options[i].selected = true;
			}

            return true;
        }
		
		function isSpecialCharacters(str)
		{
			var format = /[ !@#$%^&*()_+\-=\[\]{};':"\\|,.<>\/?]/;
			return format.test(str);
		}
    </script>
    
    
    <body onload="document.form.realname.focus();">
        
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
            
            <b><font color="#2e4057" size="3"><img border="0" src="images/view.JPG" width="68" height="98">&nbsp;Modify User</font></b>
            <br>
            
            <form name="form" action="<%=STATweb%>modifyuser" method="POST" onsubmit="return validateForm(document.form);">
                
                <table border="1" width="60%" cellpadding="0" cellspacing="0" style="border-style:1px ridge #2e4057">

                    <tr height="30">
                        <td>
                        <p align="right"><font color="#2e4057"><b>User Name :</b>&nbsp;</font></p>
                            </td>
                        <td>
                            &nbsp;<%= statUserVO.getUsername() %>
                            </td>
                    </tr>
                    <tr height="30">
                        <td>
                        <p align="right"><font color="#2e4057"><b>Real Name :</b>&nbsp;</p>
                            </td>
                        <td>
                            <input name="realname" size="30" maxlength="50" value="<%= statUserVO.getRealName() %>">
                            </td>
                    </tr>
                    <tr height="30">
                        <td>
                        <p align="right"><font color="#2e4057"><b>Access Level :</b>&nbsp;</font></p>
                            </td>
                        <td>
                                <select name="accessLevel" width="250">
                                    <option value="none">-Please Select-</option>
                                    <% 
                                    List accessLevelList = AccessLevelCode.sortedList(); 
                                    for(Iterator itr = accessLevelList.iterator(); itr.hasNext();)
                                    {
                                            AccessLevelCode accessLevelCode = (AccessLevelCode) itr.next();
                                    %>
                            <option value="<%= accessLevelCode.getKey() %>" <%= (accessLevelCode.getKey().equalsIgnoreCase(statUserVO.getAccessLevel().toString())) ? "selected" : "" %>><%= accessLevelCode.getKey() %> - <%= accessLevelCode.getDescription() %></option>
                                    <% } %>
                                    </select> &nbsp;<font color="#ff0000">*</font>
                        </td>
                    </tr>
                    <tr height="30">
                        <td>
                        <p align="right"><font color="#2e4057"><b>New Password :</b>&nbsp;</font></p>
                            </td>
                        <td>
                            <input type="password" name="newpassword" size="30" maxlength="30" value="<%= statUserVO.getPassword() %>"> &nbsp;<font color="#ff0000">*</font>
							<p>The password must has at least 12 characters<br> but not more than 20 characters, and at least<br> one lowercase letter, one uppercase letter, one number<br> and one special character.<br></p>
                            </td>
                    </tr>
                    <tr height="30">
                        <td>
                        <p align="right"><font color="#2e4057"><b>Confirm New Password :</b>&nbsp;</font></p>
                            </td>
                        <td>
                            <input type="password" name="confirmpassword" size="30" maxlength="30" value="<%= statUserVO.getPassword() %>"> &nbsp;<font color="#ff0000">*</font>
                            </td>
                    </tr>

                    <tr height="30">
                        <td>
                        <p align="right"><font color="#2e4057"><b>Attempt :</b>&nbsp;</font></p>
                            </td>
                        <td>
                            <%= statUserVO.getAttempt() %>
                            <input type="hidden" name="attempt" value="<%= statUserVO.getAttempt() %>">
                            </td>
                    </tr>
                    <tr height="30">
                        <td>
                        <p align="right"><font color="#2e4057"><b>Disabled :</b>&nbsp;</font></p>
                            </td>
                        <td>
                            <input type="radio" name="disabled" value="<%= UserDisabledCode.YES.getKey() %>" <%= (UserDisabledCode.YES.getKey().equalsIgnoreCase(statUserVO.getDisabled()))?"checked":"" %>>Yes
                            &nbsp;<input type="radio" name="disabled" value="<%= UserDisabledCode.NO.getKey() %>" <%= (UserDisabledCode.NO.getKey().equalsIgnoreCase(statUserVO.getDisabled()))?"checked":"" %>>No
                            &nbsp;<font color="#ff0000">*</font>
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
                    <% 
                    if (sessionUtil.getUser() != null && !sessionUtil.getUser().getUsername().equalsIgnoreCase(statUserVO.getUsername()))
                    {
                    %>
                    <tr height="30">
                        <td valign="top">
                        <p align="right"><font color="#2e4057"><b>Groups:</b>&nbsp;</font></p>
                            </td>
                        <td>
                            <table border="0" cellspacing="0" cellpadding="0">
                            <tr>
                                <td width="30%" align="center">
                                    <font size="2">All groups</font><br><br>
                            <select name="allgroups" id="allgroups" multiple size="10" style="width:200px;">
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
                                &nbsp;<input type="button" name="add" id="add" style="font-size: 8pt;" value=" &gt;&gt; " onClick="moveSelectedOptions(this.form['allgroups'],this.form['currentgroups'],true,'')"></a>&nbsp;<br><br> 
                            &nbsp;<input type="button" name="remove" id="remove" style="font-size: 8pt;" value=" &lt;&lt; " onClick="moveSelectedOptions(this.form['currentgroups'],this.form['allgroups'],true,'')"></a>&nbsp;
                            </td>
                            <td width="30%" align="center">
                                <font size="2">Current groups</font><br><br>
                                    <select name="currentgroups" id="currentgroups" multiple size="10" style="width:200px;">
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
                            </tr> <br>
                            </table>
                            </td>
                    </tr>
                    <% } else { %>
                        <input type="hidden" name="currentgroups" id="currentgroups" value="">
                    <% } %>

                </table>
                    
                <p align="center">
                    <input type="hidden" name="userid" value="<%= statUserVO.getUserId() %>">
                    <input type="hidden" name="username" value="<%= statUserVO.getUsername() %>">
                    <input type="hidden" name="counter" value="<%= statUserVO.getCounter() %>">
                    <input type="hidden" name="checksum" value="<%= statUserVO.getChecksum() %>">
                    <input type="hidden" name="pg" value="<%= request.getAttribute(StaticConstant.CURRENT_PAGE) %>">
                    <input type="hidden" name="ordBy" value="<%= request.getAttribute(StaticConstant.ORDER_BY) %>">
                    <input type="submit" id="jButton" value="Save" name="Submit" onclick="return validateForm(document.form);" style="font-size: 8pt;">
                    <input type="button" id="jButton2" value="Return" name="Cancel" onclick="javascript:window.history.go(-<%= statUserVO.getCounter()+1%>);" style="font-size: 8pt;">
                </p>
                
            </form>

            <script language="javascript">
            $().ready(function() {  
            //sort
            var currentgroups_options = $("#currentgroups option");

            currentgroups_options.sort(function(a,b) {
                    if (a.text > b.text) return 1;
                    else if (a.text < b.text) return -1;
                    else return 0
            })

            $("#currentgroups").empty().append( currentgroups_options );
            });
            </script>
        </div>
        </div>
    </body>
    
</html>
