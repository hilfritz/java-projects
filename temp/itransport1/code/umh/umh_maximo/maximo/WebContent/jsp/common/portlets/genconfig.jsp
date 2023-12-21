<!-- begin jsp\common\portlet\genconfig.jsp -->

<%--
*********************************************************************************************************
Name: genconfig.jsp

This page displays the content of Result Set Portlet.

Copyright 2001 MRO Software, inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="java.util.*,psdi.jsp.beans.*, psdi.jsp.util.*, psdi.jsp.app.genconfig.*,psdi.mbo.*, psdi.util.*, psdi.jsp.common.*"%>

<%@ taglib uri="/META-INF/taglib.tld" prefix="psdi" %>

<psdi:usembosetbean scope="sacontext" id="genconfig" mboname="GENCONFIG"  classname="psdi.jsp.beans.MboSetBean"/>
<psdi:usembosetbean scope="sacontext" id="allqueries" mboname="QUERY" classname="psdi.jsp.beans.MboSetBean"/>
<psdi:usembosetbean scope="sacontext" id="allmaximoapps" mboname="MAXAPPS" classname="psdi.jsp.beans.MboSetBean"/>
<psdi:usembosetbean scope="sacontext" id="databean" mboname="QUERY" classname="psdi.jsp.beans.MboSetBean"/>

<psdi:handlerequest classname="psdi.jsp.app.genconfig.GenericPortletHandler"/>
<% 
	String sLayoutId 	= "";	//current portlet Id		
	String sPortletName = "";	//Name of the portlet
	String arrColumn[] 	= null;	//Temp array 
	String sKeyColumn 	= "";	//Primary Column from the result set columns
	String sSelectedApp = "";	//Application related to current columns	
	Properties props 	= null;	//To store portlet propertie 
	MboSetRemote msr 	= null; //Temp use
	String sValue 		= null;
	
	//For Scrolling functionality
	int iStart 			= 0;
	int iEnd  			= 0;	
	int iRecords  		= 0;		
	
	try
	{
		//Get Portlet information from session and request
		MboRemote mboLayout = (MboRemote)request.getAttribute("portlet");
		sLayoutId = mboLayout.getString("layoutid").toString();
		sPortletName = mboLayout.getString("description");
		props = (Properties)((Hashtable)session.getAttribute("portletinfo")).get(sLayoutId);										
	}
	catch(Exception e){}

	//Get selected attributes		
	Vector vecAttributes  = (Vector)pageContext.getAttribute("resultsetattributes"+sLayoutId);
	String siteError  = pageContext.getAttribute("siteerror").toString();

	//Get scrolling pointers
	iStart =GenericPortletHandler.makeInt(props.getProperty("start"));
	iEnd = GenericPortletHandler.makeInt(props.getProperty("end"));		
%>	

<tr> 
    <td colspan="5">
    <div id='portlet<%= sLayoutId %>' style='display: <%= isPortletVisible(props.getProperty("size")) %>; position:relative; top:0;'> 
     	<table  width="100%" cellspacing="0" cellpadding="0" align="center">      
     	
     	    <!-- Inbox Columns Section-->
     	     <%     	     
     	   	  if(!vecAttributes.isEmpty() &&  siteError.equals("false"))
     	   	  {
     	   	    msr = (MboSetRemote)pageContext.getAttribute("resultset"+sLayoutId);
				iRecords = msr.count();	
	
     	   	    sKeyColumn = (String)pageContext.getAttribute("keycolumn"+sLayoutId);
			    sSelectedApp = (String)pageContext.getAttribute("app"+sLayoutId);
                sSelectedApp	=  sSelectedApp.toLowerCase();
     	     %>
			 	 <tr> 
			 	 <td >&nbsp;</td>	
			 <%
				 //display all column headings	     	     	
		 		for(int i = 0;i < vecAttributes.size(); i++)
			 	{
		 			arrColumn = (String[])vecAttributes.elementAt(i);		 		
		 			
		 	 %>	
		 	     
    	   		 <td class="hdrtablecolumn" nowrap><%= arrColumn[1] %></td>
       		 <%
           		}//end for 
           	 %>
            </tr>             	   	      	   	 
      	     
           	 <%	
           	 	//display data for each colum
           	 	//Display records according to pointers
           	 	if(iStart < 0)
           	 		iStart = 0;
           	 	if(iEnd < 0)
           	 		iEnd = 9;             	 	
           	 	
           	 	try
           	 	{	
           		for(int i = iStart ;i < iRecords; i++)
           		{
	           		if(i > iEnd)
				 		break;
           	 	
		 			MboRemote mbo = (MboRemote)msr.getMbo(i);
		 			
		 			if(mbo == null)
		 				break;
		 	 %>
 	 		<tr valign="top">
		 	 		<td >&nbsp;</td>
		 	 		
		 	 <%		
           	 		for(int j = 0;j < vecAttributes.size(); j++)
				 	{				 		
			 			arrColumn = (String[])vecAttributes.elementAt(j);			 						 			
			 			
			 			//System.out.println(arrColumn[0] + " : "+mbo.isZombie()+ " : "+mbo.isNull(arrColumn[0]));
			 			sValue =  mbo.getString(arrColumn[0]);
			 					
			 			if(arrColumn[0].equalsIgnoreCase(sKeyColumn))
			 			{			 			
			 %>	
						 <td class="txtportletdata4"><a class="txtportletdata4" href="javascript:gotoRecord('<%= sSelectedApp %>','<%= sValue %>')"><%= sValue %></a></td>
			 <% 		
			 			}
			 			else
			 			{
			 %>			
			 		 	 	
			     		<td class="txtportletdata1"><%= sValue %></td>
			 <%
			 			}
			 		}//end for			  
			 %>
			 </tr>
			 	<tr valign="top"> 
			 	  <td></td>
			       <td colspan=<%= vecAttributes.size() %> height="1" class="gridlinedotted"></td>
			       </tr>			        
			 <%
           	    }//end for          	   
				}
				catch(Throwable e)
				{
					System.out.println("Result Set Portlet : Inconsistent data in the MBO");
				}			 		           	    
           	    //If There are more records to display, display scrolling links
                if(iRecords > 0 ) 
                {
           	  %>
	           	  <tr valign="top"> 
			 		  <td >&nbsp;</td>
			 		  <td height=1 colspan=<%= vecAttributes.size() %> align="right" >
							<table border="0" cellspacing="0" cellpadding="0">
                               <tr>
                               <% if(iRecords <= 10 ) {%>
                               <td valign="center" align="right" nowrap class="scrollfont" height="1" width="75"><%= iStart+1 %> to <% if(iEnd >= iRecords) out.print(iRecords); else out.print(iEnd+1); %> of <%= iRecords %></td>
                               <% } else { %> 
                               	 <td  valign="middle" align="center" nowrap width="12"><% if(iStart != 0) {%><a onmouseover="window.status=''; return true;" href="javascript:scrollData('previous','forresultset',1207)"><img alt='Previous Page' src="../../images/startcenters/btn_previouspage.gif" border="0" ></a><% }else out.print("&nbsp;"); %></td>
                                 <td  valign="top" align="center" width="75" nowrap><% if(iStart != 0) {%><a href="javascript:scrollData('previous','forresultset',<%= sLayoutId %>)" class="txttablelink1">Previous Page</a><% }else out.print("&nbsp;"); %></td>
							     <td  align="center" height="1"><% if(iStart != 0) {%><img border="0" src="../../images/startcenters/portlet_pageseperator.gif" alt=""><% }out.print("&nbsp;"); %></td>
	                             <td  valign="top" align="center"  class="scrollfont" height="1" nowrap>&nbsp;&nbsp;<%= iStart+1 %> to <% if(iEnd >= iRecords) out.print(iRecords); else out.print(iEnd+1); %> of <%= iRecords %>&nbsp;&nbsp;</td>
	                             <td  align="center" height="1"><% if(iRecords > 10 && iEnd < iRecords) {%><img border="0" src="../../images/startcenters/portlet_pageseperator.gif" alt=""> <% }else out.print("&nbsp;"); %></td>
	                             <td  valign="top" align="center" width="60" nowrap>&nbsp;<% if(iRecords > 10 && iEnd < iRecords) {%><a href="javascript:scrollData('next','forresultset',<%= sLayoutId %>)" class="txttablelink1">Next Page</a><% }else out.print("&nbsp;"); %></td>
	                             <td  valign="middle" align="center" nowrap width="10"><% if(iRecords > 10 && iEnd < iRecords) {%><a onmouseover="window.status=''; return true;" href="javascript:scrollData('next','forresultset',1207)"><img alt='Next Page' src="../../images/startcenters/btn_nextpage.gif" border="0"></a><% }else out.print("&nbsp;"); %></td>	                             
	                             <% } %> 
                                </tr>
                            </table>	                      
		               </td>
			        </tr>
			 		<%--<tr valign="top"> 
			          <td colspan=<%= vecAttributes.size()+3 %> class="gridlinesolid1">&nbsp;</td>
			        </tr> --%>
           	  <%
           	    } 
           	  }//if vecAttributes is not empty
			
			 //If no columns selected for this portlet, display message
        	 	if(vecAttributes.isEmpty())
           		{
           	 %>	
			<tr><td class="txtportletdata8">This Portlet has not been set up. To set up, select the Edit icon <img src="../../images/startcenters/btn_editportlet.gif"  width="10" height="11" border='0'> in the portlet header.</td><tr>
           	 <%		
           	    }
           	    
           	    if(siteError.equals("true"))
           	    {
		     %>
		     <tr><td class="txtportletdata8">The query for this portlet is associated with a different site than the one you are logged into. To view this result set you must either change your current site, or reconfigure this portlet to display a query for your current site.</td><tr>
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
<!-- end jsp\common\portlet\genconfig.jsp -->