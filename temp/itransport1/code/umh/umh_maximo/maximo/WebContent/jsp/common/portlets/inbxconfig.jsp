<!-- begin jsp\common\portlets\inbxconfig.jsp -->

<%--
*********************************************************************************************************
Name: inbox.jsp

This page displays the content of Inbox Portlet.

Copyright 2001 MRO Software, inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="java.util.*,psdi.jsp.beans.*, psdi.jsp.util.*, psdi.mbo.*, psdi.util.*, psdi.jsp.common.*, psdi.jsp.app.scconfig.*,psdi.jsp.app.inbxconfig.*,psdi.jsp.app.inbox.*,psdi.jsp.app.scconfig.*, psdi.security.*"%>

<%@ taglib uri="/META-INF/taglib.tld" prefix="psdi" %>

<psdi:usembosetbean scope="sacontext" id="inboxconfig" mboname="INBXCONFIG" classname="psdi.jsp.beans.MboSetBean"/>
<psdi:usembosetbean	scope="sacontext" id="myinbox" mboname="WFASSIGNMENT" classname="psdi.jsp.app.inbox.InboxBean"  orderby="siteid ASC, priority DESC"/>

<psdi:handlerequest classname="psdi.jsp.app.inbxconfig.InboxPortletHandler"/>

<% 

	String sLayoutId 	= "";		//portlet id
	String sPortletName = "";		//portlet heading
	String arrColumn[] 	= null;		//column names
	Properties props 	= null;		//display properties of the portlet
	
	//for scrolling
	int iStart 			= 0;
	int iEnd  			= 0;	
	int iRecords 		= myinbox.count();
	Hashtable htPortlets = null;
	
	
	try
	{
		//Get information for the portlet
		MboRemote mboLayout = (MboRemote)request.getAttribute("portlet");
		sLayoutId = mboLayout.getString("layoutid").toString();
		sPortletName = mboLayout.getString("description");
		htPortlets =		  (Hashtable)session.getAttribute("portletinfo");
		
		props = (Properties)htPortlets.get(sLayoutId);
					
	}catch(Exception e){}
		
	//Get selected columns for the portlet
	Vector vecAttributes  = (Vector)pageContext.getAttribute("inboxattributes");
	
	//Get scrolling pointers
	iStart = InboxPortletHandler.makeInt(props.getProperty("start"));
	iEnd = InboxPortletHandler.makeInt(props.getProperty("end"));	
	
	if(iStart == iRecords)
	{
		iStart = 0;
		iEnd = 4;
		props.setProperty("start","0");
		props.setProperty("end","4");
		htPortlets.put(sLayoutId,props);
		session.setAttribute("portletinfo",htPortlets);
				
	}	
	
%>	

<tr> 
    <td colspan="5">
    <div id='portlet<%= sLayoutId %>' style='display: <%= isPortletVisible(props.getProperty("size")) %>; position:relative; top:0;'> 
     	<table  width="100%" border="0" cellspacing="0" cellpadding="0" align="center">      
     	
     	    <!-- Inbox Columns Section-->
     	     <%     	     
     	   	  if(!vecAttributes.isEmpty())
     	   	  {
     	     %>
			 	 <tr> 
			 <%
			 	//Display all column heading, both dynamic and fixed
		 		for(int i = 0;i < vecAttributes.size(); i++)
			 	{
		 			arrColumn = (String[])vecAttributes.elementAt(i);		 		
		 			
		 			if(i==0)
		 			{
		 	 %>	
		 	     <td >&nbsp;</td>	
    	   		 <td class="hdrtablecolumn" nowrap><% if(i == 0) out.print("&nbsp;"); %>Record #</td>
		 	 <%		
		 			}
			 %>
    	   		 <td class="hdrtablecolumn" nowrap><% if(i == 0) out.print("&nbsp;"); %><%= arrColumn[1] %></td>
       		 <%
           		}//end for 
           	 %>
	           	 <td class="hdrtablecolumn" nowrap width="5">Route</td>
              	 </tr>
                  	   	      	   	 
          	 <!-- Inbox Data Section-->
           	 <%	
           	 	//Depending on scrolling pointers display data fo each column
           	 	if(iStart < 0)
           	 		iStart = 0;
           	 	if(iEnd < 0)
           	 		iEnd = 4;  
           	 		
           		for(int i = iStart ;i < iRecords; i++)
           		{
	           		if(i > iEnd)
				 		break;
				 			
		 			MboRemote mbo = (MboRemote)myinbox.getMbo(i);
		 	 %>
		 	 		<tr valign="top">
		 	 		<td >&nbsp;</td>
		 	 <%		 	  	 		
           	 		for(int j = 0;j < vecAttributes.size(); j++)
				 	{
				 		
			 			arrColumn = (String[])vecAttributes.elementAt(j);
			 			
			 			String sApp = mbo.getString("app");
			 			String sWFId = mbo.getString("wfid");
			 			String sAssignId = mbo.getString("assignid");
			 			String sSiteId = mbo.getString("siteid");
			 			   
			 			if(j==0)
			 			{
			 %>
						  <td class="txtportletdata4">&nbsp;<a class="txtportletdata4" onmouseover="window.status=''; return true;" href="javascript:gotoInboxRecord('<%= sApp %>','<%= sWFId %>','<%= sSiteId %>')"><%= mbo.getString("recordkey") %></a></td>
			 <%
						}						 			
			 %>	
			     		<td class="txtportletdata1"><%= mbo.getString(arrColumn[0]) %></td>
			 
			 <%
			 			if(j == vecAttributes.size()-1)
			 			{
			 %>			    		
			 			<td class="txtportletdata3"><a onmouseover="window.status=''; return true;" href="javascript:routeInbox('<%= sApp %>','<%= sWFId %>','<%= sAssignId %>','<%= sSiteId %>')"><img src="../../images/nav_icon_route.gif" border="0" alt="completeAssign"></img></a></td>
			 <%			
						}//end if
			 		}//end for			  
			 %>
			 		</tr>
			 		<tr valign="top"> 
			 		  <td></td>
			          <td colspan=<%= vecAttributes.size()+2 %> height="1" class="gridlinedotted"></td>
			        </tr>			        
			 <%
           	    }//end for          	   
           	    
           	    //If There are more records to display, display scrolling links
           	    if(iRecords > 0 ) 
           	    {
           	  %>
           	  
	           	  <tr valign="top"> 
			 		  <td >&nbsp;</td>
			 		  <td colspan="<%= vecAttributes.size()+2 %>" align="right" >
			 		  
							<table border="0" cellspacing="0" cellpadding="0">
                               <tr>
                               	
								 <% if(iRecords <= 5 ) {%>
		                               <td valign="center" align="right" nowrap class="scrollfont" height="1" width="75"><%= iStart+1 %> to <% if(iEnd >= iRecords) out.print(iRecords); else out.print(iEnd+1); %> of <%= iRecords %></td>
        	                       <% } else { %>                                
                               	 <td  valign="middle" align="center" nowrap width="14"><% if(iStart != 0) {%><a onmouseover="window.status=''; return true;" href="javascript:scrollData('previous','forinbox',1207)"><img alt='Previous Page' src="../../images/startcenters/btn_previouspage.gif" width="10" height="5" border="0" align="absmiddle"></a><% }else out.print("&nbsp;"); %></td>
                                 <td  valign="top" align="center" width="75" nowrap><% if(iStart != 0) {%><a href="javascript:scrollData('previous','forinbox',<%= sLayoutId %>)" class="txttablelink1">Previous Page</a><% }else out.print("&nbsp;"); %></td>
							     <td class="portletmenubardivider"  align="center" height="1"><% if(iStart != 0) {%><img border="0" src="../../images/startcenters/portlet_pageseperator.gif" alt=""><% }out.print("&nbsp;"); %></td>
	                             <td valign="top" align="center" nowrap class="scrollfont" height="1">&nbsp;&nbsp;<%= iStart+1 %> to <% if(iEnd >= iRecords) out.print(iRecords); else out.print(iEnd+1); %> of <%= iRecords %>&nbsp;&nbsp;</td>
	                             <td class="portletmenubardivider"  align="center" height="1"><% if(iRecords > 5 &&  iEnd < iRecords) {%><img border="0" src="../../images/startcenters/portlet_pageseperator.gif" alt=""> <% }else out.print("&nbsp;"); %></td>
	                             <td  valign="top" align="center" width="60" nowrap>&nbsp;<% if(iRecords > 5 && iEnd < iRecords) {%><a href="javascript:scrollData('next','forinbox',<%= sLayoutId %>)" class="txttablelink1">Next Page</a><% }else out.print("&nbsp;"); %></td>
	                             <td  valign="middle" align="center" nowrap width="10"><% if(iRecords > 5 && iEnd < iRecords) {%><a onmouseover="window.status=''; return true;" href="javascript:scrollData('next','forinbox',1207)"><img alt='Next Page' src="../../images/startcenters/btn_nextpage.gif" border="0" align="absmiddle"></a><% }else out.print("&nbsp;"); %></td>	                             
        	                     <% } %>                                	                             
                                </tr>
                            </table>	                      
		               </td>
			        </tr>
           	  <%
           	    } 
           	  }//if vecAttributes is not empty
           	  
           	 	if(vecAttributes.isEmpty())
           		{
           	 %>	
			<tr><td class="txtportletdata8">This Portlet has not been set up. To set up, select the Edit icon <img src="../../images/startcenters/btn_editportlet.gif"  width="10" height="11" border='0'> in the portlet header.</td><tr>
           	 <%		
           	    }
           	    else if(myinbox.isEmpty())
           	    {
           	 %>	
           		 	<tr><td valign="top" colspan=<%= vecAttributes.size()+2 %>><center>No Inbox / Assignments found for <%= myinbox.getUserName() %></center></td></tr>
           		 	<%--<tr valign="bottom"><td colspan=<%= vecAttributes.size()+3 %> class="gridlinesolid1">&nbsp;</td></tr>--%>
        
           	 <%		
           	    }
		     %>
		</table>
	</div>
	</td>  
</tr>

<SCRIPT language="JavaScript">
 document.getElementById ("TD<%= sLayoutId %>").innerHTML = "&nbsp;&nbsp;&nbsp;(<%= iRecords %>) <%= sPortletName %>" ;
</script>

<%!
	/**
	* Returns the display parameter for the portlet depending upon its current size.
	*/
	private String isPortletVisible(String sMinOrMax)
	{
		if(sMinOrMax.equals("max"))
			return "inline";
		else	
			return "none";
	}
%>		



<!-- end jsp\common\portlets\inbxconfig.jsp -->