<!-- begin jsp\common\startcenters\startcenterper.jsp -->

<%--
*********************************************************************************************************
Name: startcenterper.jsp

This page displays the personalized StartCenter.

Copyright 2003 MRO Software, inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="java.util.*,psdi.jsp.beans.*, psdi.jsp.util.*, psdi.mbo.*, psdi.util.*,psdi.security.*, psdi.jsp.common.*, psdi.jsp.app.scconfig.*,psdi.jsp.app.inbox.*, psdi.security.*"%>

<%
	String sPortletDir = "../../common/portlets/";
%>

<%@ include file="../../common/system/header.jsp" %>


<psdi:usembosetbean scope="sacontext" id="scconfigid" mboname="SCCONFIG" classname="psdi.jsp.beans.MboSetBean"/>
<psdi:usembosetbean scope="sacontext" id="layoutleft" parentmbo="scconfigid" mboname="LAYOUT" relationship ="LAYOUTLEFT" classname="psdi.jsp.beans.MboSetBean"/>
<psdi:usembosetbean scope="sacontext" id="layoutright" parentmbo="scconfigid" mboname="LAYOUT" relationship ="LAYOUTRIGHT" classname="psdi.jsp.beans.MboSetBean"/>
<psdi:usembosetbean scope="sacontext" id="layoutall" parentmbo="scconfigid" mboname="LAYOUT" relationship = "LAYOUTALL" classname="psdi.jsp.beans.MboSetBean"/>
<psdi:usembosetbean scope="sacontext" id="scconfigaccess" mboname="MAXUSERAUTH" classname="psdi.jsp.beans.MboSetBean"/>

<psdi:handlerequest classname="psdi.jsp.app.scconfig.SCDisplayHandler"/>

<html>
<head>
<title>MAXIMO Start Center</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
<link rel=stylesheet href="../../css/portlet.css" type="text/css">

<!-- Put this in navbar later on -->
<SCRIPT LANGUAGE="JavaScript1.2" src="../../javascript/portlet.js"></script>

<%
	String sPageLayout = scconfigid.getString("layout"); 		// Column Divisions		
	String sLeftWidth = getPageLayoutPercent(sPageLayout,0);	//Get Left percentage 	
	String sRightWidth = getPageLayoutPercent(sPageLayout,1);	//Get right percentage
	boolean bDisplayed = false;
	//Get list of allowed portlets
	HashSet hsApps = (HashSet)((Hashtable)session.getAttribute("portletinfo")).get("portletaccess");

	//Get current URL	
    String sURL = request.getScheme() + "://" + request.getServerName() +":" + request.getServerPort();		
%>
<SCRIPT LANGUAGE="JavaScript1.2">

window.name = "startcenterper"; //for links from KPI to Actuate.

</script>
	
</head>

<body>

<%@ include file="scnavbar.jsp" %>

<form name="mainForm" method="post" action="startcenterper.jsp?delayedValidation=mainForm">

<%		
   if(layoutall.isEmpty())
	{
%>	
<psdi:helpgrid id="help" cssclass="helpgrid">
	<table width="100%" align="center">
		<tr>    
			<td width="3%" valign="top">
			<IMG border="0" SRC="../../images/icon_details.gif">
			</td>
			<td class="help">
				You currently do not have any portlets set to be displayed on your Dashboard. To set up your Dashboard, select the Change Layout / Content link in the navigation bar. There you can personalize both the layout and content from a list of available portlets.
			</td>
		</tr>
	</table>			
</psdi:helpgrid>
<%
    }
	else
	{	
	try
	{
%>

<table border=0 width="100%" cellspacing="5" >

		<td width = "<%= sLeftWidth %>"  valign="top" align="left">
			<%	
			/**
			 * Call respective pages for portlets in left and right columns.			 * 	
			 */					  
			  for(int i = 0; ; i++)
			  {
			  	MboRemote mbo = layoutleft.getMbo(i);
			  	
			  	if(mbo == null)
			  		break;	
				
				//if the configuration application for this portlet was not allowed, then dont show the portlet
				if(!hsApps.contains(mbo.getString("portletid")))
					continue;
					
				bDisplayed = true;	
			 %>
			    <table border='0' cellspacing='0' width='100%' cellpadding='0' class='portletbasetable'>
			    <%
					    request.setAttribute("portlet",mbo);					    
				   		request.setAttribute("layout",sPageLayout);					    
						pageContext.include(sPortletDir+"portletheader.jsp");					
						pageContext.include(sPortletDir+mbo.getString("portletid").toLowerCase()+".jsp");

				%>
				 </table></p>	
			 <%
			  }
			 %>									
<!-- hidden table -->					 
		    <table border='0' cellspacing='0' width='100%'>
				<tr> 
			    	<td colspan="5"> 
					    <div>   
							<table width="100%" cellspacing="0" cellpadding="0" align="center">
							<tr>
								<td> 	
								<iframe height="0" scrolling="no" frameborder="0">
								</iframe> 	     	 	     
						        </td>
							</tr> 			       
							</table>
				      	</div>	
			       </td>
				</tr> 			       
	       </table>				 			       
<!-- hidden table -->		
			 			 
		</td>		




		
		<td width = "<%= sRightWidth %>"  valign="top" align="left">
			<%
			  for(int i = 0; ; i++)
			  {		
				  MboRemote mbo = layoutright.getMbo(i);
				  	
				  	if(mbo == null)
				  		break;	

				//if the configuration application for this portlet was not allowed, then dont show the portlet				  		
				if(!hsApps.contains(mbo.getString("portletid")))
					continue;
									
				bDisplayed = true;										  		
			  %>			  
				 <table cellspacing='0' width='100%' cellpadding='0' class='portletbasetable'>			  			 
				 <%
				   		request.setAttribute("portlet",mbo);
				   		request.setAttribute("layout",sPageLayout);
						pageContext.include(sPortletDir+"portletheader.jsp");					
						pageContext.include(sPortletDir+mbo.getString("portletid").toLowerCase()+".jsp");
				 %>
				  </table></p>	
			 <%
			  }
			 %>				


<!-- hidden table -->					 
		    <table border='0' cellspacing='0' width='100%'>
				<tr> 
			    	<td colspan="5"> 
					    <div>   
							<table width="100%" cellspacing="0" cellpadding="0" align="center">
							<tr>
								<td> 	
								<iframe height="0" scrolling="no" frameborder="0">
								</iframe> 	     	 	     
						        </td>
							</tr> 			       
							</table>
				      	</div>	
			       </td>
				</tr> 			       
	       </table>				 			       
<!-- hidden table -->		

		</td>		
</table>

<%		
   if(!bDisplayed && !layoutall.isEmpty())
	{
%>	
<psdi:helpgrid id="help" cssclass="helpgrid">
	<table width="100%" align="center">
		<tr>    
			<td width="3%" valign="top">
			<IMG border="0" SRC="../../images/icon_details.gif">
			</td>
			<td class="help">
				Access to the portlets selected by you has been revoked. Please contact your system administrator.
			</td>
		</tr>
	</table>			
</psdi:helpgrid>
<%
 }
 %>
 

</form>

<IFRAME ID='ddframe' name='ddframe' src='../../common/portlets/portletdynamicform.jsp' FRAMEBORDER='1' SCROLLING='no' style='width:1; height:1; z-index:100'></IFRAME>
<%
	}catch(Exception e) { e.printStackTrace(); }	
}//else
%>



</body>

</html>


<%@ include file="../../common/system/footer.jsp" %>

<SCRIPT LANGUAGE="JavaScript1.2">

<%
	if (request.getParameter("scrollto") != null) 
	{ 
	%> 		
		document.getElementsByTagName('body')[0].scrollTop = <%= request.getParameter("scrollto") %>; 
	<% 
	}
	%> 
</script>
<!-- end jsp\common\startcenters\startcenterper.jsp -->

<%!
	  /*
	  	Returns the current startcenter layout settings
	  */
	  public String getPageLayout(String sLayout,int iColumn)
	  {	  		    
		  if(sLayout.equals("NW"))
			  return iColumn == 0 ? "320" : "670";  
		  else if(sLayout.equals("WN"))
			  return iColumn == 0 ? "670" : "320";			 		
		  return "0";
	  }		
%>

<%!
	 /*
	 	Returns the current startcenter layout settings
	 */
	  public String getPageLayoutPercent(String sLayout,int iColumn)
	  {	  		    
		  if(sLayout.equals("NW"))
			  return iColumn == 0 ? "15%" : "75%";  
		  else if(sLayout.equals("WN"))
			  return iColumn == 0 ? "75%" : "15%";			 		
		  return "50%";
	  }		
%>