<!-- begin jsp\common\portlets\faconfig.jsp -->

<%--
*********************************************************************************************************
Name: faconfig.jsp

This page displays the content of Favorite Applications Portlet.

Copyright 2001 MRO Software, inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="java.util.*,psdi.jsp.beans.*, java.util.*, psdi.jsp.util.*, psdi.mbo.*, psdi.util.*, psdi.jsp.common.*, psdi.jsp.app.faconfig.*,psdi.app.faconfig.*,psdi.security.*"%>

<%@ taglib uri="/META-INF/taglib.tld" prefix="psdi" %>

<psdi:usembosetbean scope="sacontext" id="favapps" mboname="FACONFIG" classname="psdi.jsp.beans.MboSetBean"/>
<psdi:usembosetbean scope="sacontext" id="allapps" mboname="MAXUSERAUTH" classname="psdi.jsp.beans.MboSetBean"/>

<psdi:handlerequest classname="psdi.jsp.app.faconfig.FAPortletHandler"/>

<% 
  	//Get porlet info from session and request
	String sLayoutId = "";		//current Portlet Id
	Properties props = null;	//Portlets information from session
	
	try{
		MboRemote mboLayout = (MboRemote)request.getAttribute("portlet");
		sLayoutId = mboLayout.getString("layoutid").toString();	 
		props = (Properties)((Hashtable)session.getAttribute("portletinfo")).get(sLayoutId);
	
	}catch(Exception e){}
		 
	//Get the list of applications and modules to be displayed	 
	TreeMap tmList = (TreeMap)session.getAttribute("favoriteapps"); 	
	Set stModules = tmList.keySet();
	Object sModules[] = stModules.toArray();	

%>	

<tr> 
    <td colspan="5">
    	<div id='portlet<%= sLayoutId %>' style='display: <%= isPortletVisible(getProperty(props,"size")) %>; position:relative; top:0;'> 
     		<table  width="100%" cellspacing="0" cellpadding="0" align="left">
<%
			if(!tmList.isEmpty())
			{     		
%>			
			<tr>
			 	<td nowrap>&nbsp;</td> 
    	    </tr>           		            	    
<%    
			}
	
	//For every module, display the applications 		
	for(int i = 0; i < sModules.length; i++)
	{ 			 
		String sKey = sModules[i].toString();
		String sModuleName = sKey.substring(0,sKey.indexOf("-"));
		String sModuleDesc = sKey.substring(sKey.indexOf("-")+1,sKey.length());

		TreeMap tmApp = (TreeMap)tmList.get(sKey);
		Set stApps = tmApp.keySet();
		Object sApps[] = stApps.toArray();
%>
			<tr>
			  <td width="10" nowrap>&nbsp;</td> 
			  <td width="27" rowspan="<%= sApps.length+1 %>" valign="top" align="center" nowrap><img src="../../images/startcenters/<%= sModuleName.toLowerCase() %>_sm.gif"></td>
			  <td class="hdrtable2" nowrap>&nbsp;<%= sModuleDesc %></td>
	        </tr>      
<%		
		for(int j = 0;j < sApps.length; j++)
		{	
			//special case for Reports module coded in javascript					
			String sAppName = sApps[j].toString();
%>			
			<tr valign="top"> 
			  <td width="10" nowrap>&nbsp;</td>			  			
	          <td height="10"  valign="top">&nbsp;&nbsp;<a onmouseover="window.status=''; return true;" href="javascript:gotoApp('<%= sAppName.toLowerCase() %>')" class="txtportletdata2">
	          <%= tmApp.get(sAppName) %> 
	          </a></td>
	        </tr>
<%
		}//end inner for			
%>
		    <tr valign="top"> 
			 <td width="3" nowrap>&nbsp;</td> 			     
		     <td colspan="2" height="1" class="gridlinedotted" nowrap></td>
		    </tr>
<%
	}//end for		

		//If no applications were selected, display the message.	
		if(tmList.isEmpty())
		{
%> 
		<tr><td class="txtportletdata8">This Portlet has not been set up. To set up, select the Edit icon <img src="../../images/startcenters/btn_editportlet.gif"  width="10" height="11" border='0'> in the portlet header.</td><tr>
<%
		}				
%> 
		</table>
	  </div>
	</td>  
</tr>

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


<%!
	/**
	* Returns the display parameter for the portlet depending upon its current size.
	*/
	private String getProperty(Properties props,String key)
	{
		return props.getProperty(key);
	}
%>	

<!-- end jsp\common\portlets\faconfig.jsp -->