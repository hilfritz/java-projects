<!-- begin jsp\common\portlets\portletheader.jsp -->

<%--
*********************************************************************************************************
Name: portletheader.jsp

This page displays the portlet header or title bar.

Copyright 2001 MRO Software, inc.
*********************************************************************************************************
--%>
<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="java.util.*,psdi.jsp.beans.*, psdi.jsp.util.*, psdi.mbo.*, psdi.util.*, psdi.jsp.common.*, psdi.jsp.app.scconfig.*,psdi.jsp.app.inbox.*, psdi.security.*"%>


<%
	int iColumn 		= -1; //column type { left = 0; right = 1}
	String sPortletName = ""; //Name of the current portlet
	String sPageLayout  = ""; //Page Layout of current start center {Narrow-Wide : Wide : Narrow }
	String sPortletId 	= ""; //ID Type of the portlet
	String sImagesDir 	= "../../images/startcenters/";	//startcenters image directoty
	String sLayoutId	= ""; //Portlet Id			
	Properties props 	= null;	//To store information for all portlets
	MboRemote mbo 		= null;	 //temp 
	
	
 	try
 	{ 	  	
 	//Get information for current portlet
 	 mbo = (MboRemote)request.getAttribute("portlet"); 
	 sPortletName = mbo.getString("description");
	 sPortletId	  = mbo.getString("portletid");		 
	 iColumn 	  = mbo.getInt("columnnum");
	 sLayoutId	  = mbo.getString("layoutid");
	 sPortletId = sPortletId.toLowerCase();
	 
	 //Get display infor for current portlet
	 Hashtable htPortlets = (Hashtable)session.getAttribute("portletinfo");
	 props = (Properties)htPortlets.get(sLayoutId);
	 
	 //If information is not set then set it, for Inbox and Result Set portlets set seperately
	 if(props == null)
	 {
	 	props = new Properties();
	 	props.setProperty("size","max");
	 	
		//for inbox portlets set the starting start and end scrolls 
		if(sPortletId.equalsIgnoreCase("inbxconfig"))
		{
			props.setProperty("start","0");						
			props.setProperty("end","4");
		}
		
		if(sPortletId.equalsIgnoreCase("genconfig"))
		{
			props.setProperty("start","0");						
			props.setProperty("end","9");
		}		
		 
		
	 	htPortlets.put(sLayoutId,props);	 	
	 	session.setAttribute("portletinfo",htPortlets);
	 }
	}catch(Exception e ){ System.out.println("Error is here "); e.printStackTrace();}
%>
	<tr>
		<td width='80%' onClick="javascript:togglePortlet('<%= sPortletId+sLayoutId %>',document.getElementById('portlet<%= sLayoutId %>'),<%= sLayoutId %>)" background='<%= sImagesDir %>portlettoolbar_center.gif' valign='middle' id="<% if(sPortletId.equals("inbxconfig") || sPortletId.equals("genconfig")) out.print("TD"+sLayoutId);%>" align='left'>&nbsp;&nbsp;&nbsp;<%= sPortletName %></td>
			<td width='20%' background='<%= sImagesDir %>portlettoolbar_center.gif'>
				<table width="55" height="1" align="right" border="0">
					<tr>
						<td align="middle"><a href="javascript:editPortlet('<%= sPortletId %>',<%= sLayoutId %>)"><img src='<%= sImagesDir %>btn_editportlet.gif' alt='Edit Portlet' border='0'></a></td>
						<td align="middle"><a href="javascript:togglePortlet('<%= sPortletId+sLayoutId %>',document.getElementById('portlet<%= sLayoutId %>'),<%= sLayoutId %>)"><img name="<%= sPortletId+sLayoutId %>" src='<%= sImagesDir + getImage(props.getProperty("size")) %>' width="10" height="11" alt='<%= getAlt(props.getProperty("size")) %>' border='0'></a></td>
						<td align="middle"><a href="javascript:deletePortlet(<%= sLayoutId %>,<%= iColumn %>)"><img src='<%= sImagesDir %>btn_removeportlet.gif' alt='Remove Portlet' border='0'></td></a>
					</tr>		
				</table>		
			</td>
		<td align="middle"><img src='<%= sImagesDir %>portlettoolbar_rightend.gif'></td>
	</tr>	
	
<%!
/**
 *Returns the image based on current portlet size
 */
private String getImage(String sMinOrMax)
{
	if(sMinOrMax.equals("max"))
		return "btn_minimizeportlet.gif";
	else	
		return "btn_maximizeportlet.gif";
}  
%>	

<%!
	/**
	 *Returns the alt text based on current portlet size
	 */
	private String getAlt(String sMinOrMax)
	{
		if(sMinOrMax.equals("max"))
			return "Minimize Portlet Window";
		else	
			return "Maximize Portlet Window";
	}
%>	
<!-- end jsp\common\portlets\portletheader.jsp -->