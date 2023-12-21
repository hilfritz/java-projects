<!-- begin jsp\common\portlets\kpilconfig.jsp -->

<%--
*********************************************************************************************************
Name: faconfig.jsp

This page displays the content of KPI List Portlet.

Copyright 2001 MRO Software, inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="java.util.*,psdi.jsp.beans.*, psdi.jsp.util.*,psdi.jsp.util.Util, psdi.mbo.*,java.text.*, psdi.util.*, psdi.jsp.common.*, psdi.jsp.app.kpilconfig.*,psdi.app.kpilconfig.*,psdi.jsp.app.kpilconfig.*, psdi.security.*"%>

<%@ taglib uri="/META-INF/taglib.tld" prefix="psdi" %>

<psdi:usembosetbean scope="sacontext" id="kpilist" mboname="KPILCONFIG" classname="psdi.jsp.beans.MboSetBean"/>

<psdi:handlerequest classname="psdi.jsp.app.kpilconfig.KPIListPortletHandler"/>

<% 

	String sLayoutId = "";		//Portlet Id
	Properties props = null;	//To store all information about the portlet	
	boolean lastValueFlag = false;
	
	//Get all portlet info	
	try
	{
		MboRemote mboLayout = (MboRemote)request.getAttribute("portlet");
		sLayoutId = mboLayout.getString("layoutid").toString();
		props = (Properties)((Hashtable)session.getAttribute("portletinfo")).get(sLayoutId);		
		
	}
	catch(Exception e){}
		
%>	

<tr> 
    <td colspan="5"> 
    <div id='portlet<%= sLayoutId %>' style='display: <%= isPortletVisible(getProperty(props,"size")) %>; position:relative; top:0;'>     
      <table width="100%" cellspacing="0" cellpadding="0" align="center">
      	<%
      	//Display the column headings for KPI List
      	if(!kpilist.isEmpty())
      	{
	     %>   
	 	<tr>            
      	   <td colspan=7> 	
            <table width="100%" cellspacing="0" cellpadding="0" align="center"> 
	            <td width="50%" class="hdrkpilastupdate" nowrap><%= "Last run: "+request.getAttribute("latestdate") %></td>
    	        <td width="50%" align="right" class="hdrkpilastupdate"><a href="javascript:updateKPI('<%=sLayoutId%>')" class="hdrkpilastupdate">update</a></td>            
            </table>
           </td>
        </tr>
                     
	      <tr> 
	      
	 	     <td>&nbsp;</td>	
   	 	   	 <td class="hdrtablecolumn" nowrap>&nbsp;Status</td>
	 	   	 <td class="hdrtablecolumn" nowrap>KPI</td>
	 	   	 <td class="hdrtablecolumnNum" nowrap>Actual</td>	 	   	 	 	   	 
   	 	   	 <td class="hdrtablecolumn" nowrap>&nbsp;</td>
	 	   	 <td class="hdrtablecolumnNum" nowrap>Target</td> 	   	 
	 	   	 <td class="hdrtablecolumnNum" nowrap>Variance</td> 	   	 	 	   	 
			</tr>
		 <%
		//For all KPis selected, display data, with Trend and status depending on the respective values
			for(int i = 0 ; ; i++)
        	{
	 			MboRemote mbo = (MboRemote)kpilist.getMbo(i);
	 			
	 			if(mbo == null)
	 				break; 
	 			
	 			String sKPIId  	=  mbo.getString("kpiname");
	 			String sFormat 	= mbo.getString("kpimain.format");
	 			String sKPIName =  mbo.getString("kpimain.description");
	 			String sDate 	=  mbo.getString("kpimain.kpidate");
	 			double dCautionMin = formatDouble(mbo.getString("kpimain.cautionmin"));
	 			double dCautionMax = formatDouble(mbo.getString("kpimain.cautionmax"));
	 			double dValue 	= formatDouble(checkNull(mbo.getString("kpimain.kpivalue")));	 				 			
	 			double dTarget 	= formatDouble(mbo.getString("kpimain.target"));	 		
	 			String sLastValue =  mbo.getString("kpimain.lastkpivalue");
	 			if(sLastValue.equals(""))
		 			lastValueFlag = true;
	 		    double dLastValue  = formatDouble(checkNull(sLastValue));	 
	 		     

	 			double dVariance =  getVariance(dValue,dTarget);
	 			String sTrend	 = getTrendImage(dValue,dLastValue,lastValueFlag);	 			
	 			String sImage	 = getImageOrClass(dValue,dCautionMin,dCautionMax,true);
	 			String sClass    = getImageOrClass(dValue,dCautionMin,dCautionMax,false);
				String sPercentMark = percentMark();
				String sReportName = mbo.getString("kpimain.reportname");
				
				if(!sFormat.equalsIgnoreCase("PERCENT"))
					sPercentMark = "";					
					
	 	 	 %>
	 	  		<tr>
		 	 		<td></td>
	 			    <td valign="bottom">&nbsp;&nbsp;&nbsp;&nbsp;<a  href="javascript:openKPI('<%= sKPIId %>')"><img alt="<%= "Last Run:"+sDate %>" src="<%= sImage %>" border=0></a></td>
	 			    <td class="<% if(sClass.endsWith("alert")) out.print(sClass+"bold"); else out.print("txtportletdata1bold");%>"><%= sKPIName %><%= sPercentMark %></td>
	 			    <td class="<%= sClass %>"><%= formatNumber(dValue) %></td>
	 			    <td valign="middle" align="center"><img alt="<%= "Last Value:"+formatNumber(dLastValue) %>" src="<%= sTrend %>" border=0></td>
	 			    <td class="<%= sClass %>"><%= formatNumber(dTarget) %></td> 			    
	 			    <td class="<%= sClass %>"><%= formatNumber(dVariance) %></td>
 			    </tr>
 				 				
 			    <tr valign="top"> 
			 	  <td></td>
			      <td colspan=6 class="gridlinedotted"></td>
			    </tr>
			        
	 	 <%		 	  	 		
             }//end for
		 }//if count > 0
	     else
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
	/*
	* Returns Css class or Image for KPI status depending on Min, max, value and direction of KPI
	*
	* @param   kpivalue 		Value of currnet KPI
	* @param   cautionmin	    Mininum threshhold for current KPI	
	* @param   cautionmax	    Maximum threshhold for current KPI	
	* @param   bImage 			true for Image	
	*
	* @return  string of class or image path
	*/		
	private String getImageOrClass(double kpivalue,double cautionmin,double cautionmax,boolean bImage)
	{	
		if(cautionmax < cautionmin)
		{
			if (kpivalue <= cautionmax)
				return bImage?"../../images/startcenters/btn_view_alert.gif":"txtportletdata1alert";
			else if (kpivalue <= cautionmin)
				return bImage?"../../images/startcenters/btn_view_warning.gif":"txtportletdata7";			
			else
				return bImage?"../../images/startcenters/btn_view_ok.gif":"txtportletdata7";
		}	
		else
		{
			if (kpivalue <= cautionmin)
				return bImage?"../../images/startcenters/btn_view_ok.gif":"txtportletdata7";
			else if (kpivalue <= cautionmax)
				return bImage?"../../images/startcenters/btn_view_warning.gif":"txtportletdata7";
			else
				return bImage?"../../images/startcenters/btn_view_alert.gif":"txtportletdata1alert";					
		}
		
	}
%>

<%!
	/*
	* Returns image url for teh trend of the KPI
	*
	* @param   kpivalue 		Value of currnet KPI
	* @param   kpivalue			true for Image	
	*
	* @return  string of class or image path
	*/		
	private String getTrendImage(double kpivalue,double lastvalue,boolean lastValueFlag)
	{	
		if(lastValueFlag)
			return "../../images/startcenters/kpi_trend_stable.gif";
			
		if (kpivalue == lastvalue)
			return "../../images/startcenters/kpi_trend_stable.gif";
				
		if (kpivalue < lastvalue)
			return "../../images/startcenters/kpi_trend_down.gif";
			
		if (kpivalue > lastvalue)
			return "../../images/startcenters/kpi_trend_up.gif";				

		
		return "../../images/startcenters/kpi_trend_stable.gif";
	}
%>

<%!
	/*
	* Returns variance
	*
	* @param   kpivalue 		Value of currnet KPI
	* @param   target 		    Target of currnet KPI	
	*
	* @return  difference of kpivalue and target				 
	*/	
	private double getVariance(double kpivalue,double target)
	{										
			return kpivalue - target;			
	}
%>

<%!
	/*
	* Adds a percent mark
	*
	* @return 		html to print percentage mark
	*/	
	private String percentMark()
	{				
		return "<font class=\"percent\"> (%)</font>"; 
	}
%>

<%!
	/*
	* Format the number to make it upto 2 decimal places in fraction and remove trailing zeros
	*
	* @param 		dNumber 			double to perform function on
	* @return 		sNumber		 		string representation of dNumber
	*/
	/*private String formatNumber(double dNumber)
	{	
		
		DecimalFormat nf = new DecimalFormat();
		nf.setGroupingSize(0);
		nf.setMaximumFractionDigits(2);					
							
		String sNumber = nf.format(dNumber);
		
		if(sNumber.indexOf(".") != -1)
		{
			if(sNumber.endsWith(".0"))
				sNumber = sNumber.substring(0,sNumber.indexOf("."));
			else if(sNumber.endsWith("0"))
				sNumber = sNumber.substring(0,sNumber.indexOf("0"));				
		}	
		return sNumber;
	}*/
	
	private String formatNumber(double dNumber)
	{	
		DecimalFormat nf = new DecimalFormat();
		nf.setGroupingSize(0);
		nf.setMaximumFractionDigits(2);								
							
		String sNumber = nf.format(dNumber);
		DecimalFormatSymbols symb = new DecimalFormatSymbols(Locale.getDefault());
		char separator = symb.getDecimalSeparator();
		
		if(sNumber.indexOf(separator) != -1)
		{
			if(sNumber.endsWith(separator+"0"))
				sNumber = sNumber.substring(0,sNumber.indexOf(separator));
			else if(sNumber.endsWith("0"))
				sNumber = sNumber.substring(0,sNumber.indexOf("0"));
		}	
		return sNumber;
	}

%>

<%!
	private static boolean isZero(String s)
	{
		DecimalFormatSymbols symb = new DecimalFormatSymbols(Locale.getDefault());

		for (int i=0;i<s.length();i++)
		{
			if (s.charAt(i) != symb.getDecimalSeparator() &&
				s.charAt(i) != symb.getGroupingSeparator() &&
				s.charAt(i) != '0' &&
				s.charAt(i) != symb.getMinusSign())
				return false;
		}

		return true;
	}	

%>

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

<%!
	/**
	* Returns the display parameter for the portlet depending upon its current size.
	*/
	private String checkNull(String sValue)
	{
		if(sValue == null)
			return "0";
		
		if((sValue.trim()).equals(""))
			return "0";
		
		return sValue;	
	}
%>

<%!
	/**
	 *  Formats doubel value
	 */
	/*private double formatDouble(String sNumber)  throws Exception
	{
		
		if(!sNumber.equals("0.0"))
		{
			try
			{
				DecimalFormat fmt = new DecimalFormat();
				fmt.setGroupingSize(0);
				Number n = fmt.parse(sNumber);
				return n.doubleValue();
			}catch(Exception e){return 0.0;}
		}
		else
			return 0.0;
	}*/
	private double formatDouble(String sNumber)  throws Exception
	{
				
		if(!isZero(sNumber))
		{
			try
			{
				DecimalFormat fmt = new DecimalFormat();
				fmt.setGroupingSize(0);
				Number n = fmt.parse(sNumber);
				return n.doubleValue();
			}catch(Exception e){return 0;}
		}
		else
			return 0;
	}	
%>
<!-- end jsp\common\portlets\kpilconfig.jsp -->