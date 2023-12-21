<!-- begin jsp\common\portlets\kpigconfig.jsp -->

<%--
*********************************************************************************************************
Name: kpigconfig.jsp

This page displays the content of KPI Graph Portlet.

Copyright 2001 MRO Software, inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="java.util.*,psdi.jsp.beans.*,netcharts.pro.common.*,java.text.*,netcharts.pro.util.*, psdi.jsp.util.*, psdi.mbo.*, psdi.util.*, psdi.jsp.common.*, psdi.jsp.app.kpigconfig.*,psdi.app.kpigconfig.*,psdi.jsp.app.kpigconfig.*, psdi.security.*,java.net.*"%>

<%@ taglib uri="/META-INF/taglib.tld" prefix="psdi" %>

<psdi:usembosetbean scope="sacontext" id="kpigraph" mboname="KPIGCONFIG" classname="psdi.jsp.beans.MboSetBean"/>

<psdi:handlerequest classname="psdi.jsp.app.kpigconfig.KPIGraphPortletHandler"/>

<% 

	String sLayoutId 	= "";			//Portlet Id	
	String sLayout 		= "";			//Layout of the start center
	Properties props 	= null;			//For storing portlet info	
	Hashtable htKPI 	= null;			//For storing data for graph for each KPI	
	Vector vecData 		= new Vector(); //For storing data for graph for all KPIs	
	int iColumn 		= 0;			//Column on which this portlet is
	
	//For data of a single KPI		
	double dCautionMin 	= 0;	
	double dCautionMax 	= 0;
	double dValue 		= 0;
	double dTarget 		= 0;
	double dLastValue 	= 0;
	double dVariance 	= 0;
			
	String sDate 		=  "";
	String sFormat 		= "";
	String sReportName 	= "";
	String sFolderName 	= "";
	String sImage 		= "";
	String sKPIName  	= "";
	String sKPIId  		= "";	
	
	boolean bDisplayList = false;
	boolean lastValueFlag  = false;
	
	//For giving links from the graph
	String sJSPFolder = request.getRequestURI();
	sJSPFolder = sJSPFolder.substring(0,sJSPFolder.indexOf("/common"));	
			 				      				 			
	try{
		///Get all portlet information
		sLayout = request.getAttribute("layout").toString(); //Narrow-Wide or vice versa		
		MboRemote mboLayout = (MboRemote)request.getAttribute("portlet"); 
		sLayoutId = mboLayout.getString("layoutid").toString();
		iColumn = mboLayout.getInt("columnnum");	
		
		props = (Properties)((Hashtable)session.getAttribute("portletinfo")).get(sLayoutId);
		
		//If This portlet is on the narrow side, then dont display the list
		if(!(sLayout.equals("NW") && iColumn == 0) && !(sLayout.equals("WN") && iColumn == 1))
			bDisplayList = true;
				
		//Store all information about all KPIs selected		
		for(int i = 0 ; ; i++)
        {        
	 		MboRemote mbo = (MboRemote)kpigraph.getMbo(i);
	 		
	 		if(mbo == null)
	 			break;	 		
				
	 		dCautionMin = formatDouble(mbo.getString("kpimain.cautionmin"));
	 		dCautionMax = formatDouble(mbo.getString("kpimain.cautionmax"));
	 		dValue = formatDouble(checkNull(mbo.getString("kpimain.kpivalue")));	 				 			
	 		dTarget = formatDouble(mbo.getString("kpimain.target"));
	 		String sLastValue =  mbo.getString("kpimain.lastkpivalue");
 			if(sLastValue.equals(""))
	 			lastValueFlag = true;
		    dLastValue  = formatDouble(checkNull(sLastValue));	
			
	 		sFormat = mbo.getString("kpimain.format");
	 		sDate = mbo.getString("kpimain.kpidate");
	 					
			dVariance = getVariance(dValue,dTarget);
			 
	 		htKPI = new Hashtable();
	 		htKPI.put("kpiid",mbo.getString("kpiname"));
			htKPI.put("kpiname",mbo.getString("kpimain.description"));
			htKPI.put("cautionmin",new Double(dCautionMin));
			htKPI.put("cautionmax",new Double(dCautionMax));
			htKPI.put("target",new Double(dTarget));
			htKPI.put("kpivalue",new Double(dValue));
			htKPI.put("lastkpivalue",new Double(dLastValue));			
			htKPI.put("kpidate",sDate);
			htKPI.put("format",sFormat);
			htKPI.put("variance",new Double(dVariance));   			
			htKPI.put("reportname",mbo.getString("kpimain.reportname"));
   
			vecData.addElement(htKPI);
		}	
		//set information in sesion so that Graphing servlet can retreive it
		session.setAttribute(sLayoutId,vecData);	
		
	}catch(Exception e){}
		
%>	

<tr> 
    <td colspan="5"> 
    <div id='portlet<%= sLayoutId %>' style='display: <%= isPortletVisible(getProperty(props,"size")) %>; position:relative; top:0;'>     
      <table width="100%" cellspacing="0" cellpadding="0" align="center">
      
		<%
		//For all KPis selected, display data, with Trend and status depending on the respective values
      	if(vecData.size() > 0)
      	{
     		String sPortletDir 	= "../../common/portlets/";
	      	String url			=	response.encodeURL(sPortletDir+"showkpigraph.jsp");
	      		      	
	      	if(vecData.size() == 1)
	      	{
	      		htKPI = (Hashtable)vecData.elementAt(0);
	      		
	      		sKPIId = htKPI.get("kpiid").toString();
				dLastValue= ((Double)htKPI.get("lastkpivalue")).doubleValue();					
				dValue = ((Double)htKPI.get("kpivalue")).doubleValue();
				dTarget =  ((Double)htKPI.get("target")).doubleValue();	
				sDate = htKPI.get("kpidate").toString();
				sReportName = htKPI.get("reportname").toString();
			
				if(sReportName.indexOf("/") != -1)
				{
					sFolderName = sReportName.substring(0,sReportName.indexOf("/"));   
					sReportName = sReportName.substring(sReportName.indexOf("/")+1,sReportName.length()); 
				}  	
			}
	    %>      
      	<tr>            
      	   <td colspan=2> 	
            <table width="100%" cellspacing="0" cellpadding="0" align="center"> 
	            <% if(vecData.size()==1 && !sReportName.equals("")) { %>            
	            <td width="10%" nowrap valign="bottom" align="left"  class="hdrkpilastupdate">
		           &nbsp;<a href="javascript:gotoReport('<%= sReportName %>','<%= sFolderName.toUpperCase() %>')"><img  alt="Click here to drill into report" src="../../images/btn_kpi_link.gif" border=0></a>
	            </td>
		         <% } %>	            
	            <td width="45%" nowrap valign="middle" align="left" class="hdrkpilastupdate">	            
	            Last run: <% if(vecData.size()==1) out.print(sDate); else out.print(request.getAttribute("latestdate")); %>
		           <% if(vecData.size()==1 && !bDisplayList) { %>
		           &nbsp;<img alt="<%= "Last Value:"+formatNumber(dLastValue) %>" src="<%= getTrendImage(dValue,dLastValue,lastValueFlag) %>" border=0>
		           <% } %>
	            </td>
    	        <td width="45%" align="right" valign="middle" class="hdrkpilastupdate"><a href="javascript:updateKPI('<%=sLayoutId%>')" class="hdrkpilastupdate">update</a></td>            
            </table>
           </td>
        </tr>

      	
	      <tr>	      
	 	     <td valign="top" align="left" nowrap>
		 	    <iframe height="225" src="<%= url %>?layoutid=<%=sLayoutId%>&jspfolder='<%= sJSPFolder %>'" scrolling="no" frameborder="0">
				</iframe> 	     	 	    
	 	     </td>	
		<%
		if(bDisplayList)
		{
		%>
			 <td nowrap valign="top">			 
              <table border="0" width="100%" cellspacing="0" cellpadding="0">
                <tr>						
	   	 	   	 <td class="hdrtablecolumn" nowrap>&nbsp;Status</td>
		 	   	 <td class="hdrtablecolumn" nowrap>KPI</td>
		 	   	 <td class="hdrtablecolumnNum" nowrap>Actual</td>
			 	 <td class="hdrtablecolumn" nowrap>&nbsp;</td>		 	   	  	   	 
		 	   	 <td class="hdrtablecolumnNum" nowrap>Target</td>	 	   	 
		 	   	 <td class="hdrtablecolumnNum" nowrap>Variance</td> 	   	 	 	   	 
		 <%
		 	for(int i = 0 ;i < vecData.size(); i++)
        	{
        		htKPI = (Hashtable)vecData.elementAt(i);
        			 			
				sKPIId =  htKPI.get("kpiid").toString();	 			       			 			
	 			sKPIName =  htKPI.get("kpiname").toString();
	 			sDate 	=  htKPI.get("kpidate").toString();
	 			dCautionMin = ((Double)htKPI.get("cautionmin")).doubleValue();
	 			dCautionMax = ((Double)htKPI.get("cautionmax")).doubleValue();
	 			dValue = ((Double)htKPI.get("kpivalue")).doubleValue();
	 			dTarget = ((Double)htKPI.get("target")).doubleValue();
	 			dVariance = ((Double)htKPI.get("variance")).doubleValue();
	 			dLastValue = ((Double)htKPI.get("lastkpivalue")).doubleValue();
	 			sImage	= getImageOrClass(dValue,dCautionMin,dCautionMax,true);
	 			String sClass   = getImageOrClass(dValue,dCautionMin,dCautionMax,false);
	 			String sTrend	= getTrendImage(dValue,dLastValue,lastValueFlag);	 				 		   
	 		
				sFormat  =   htKPI.get("format").toString();						
				String sPercentMark = percentMark();
				if(!sFormat.equalsIgnoreCase("PERCENT"))
					sPercentMark = "";
				
				sReportName = htKPI.get("reportname").toString();	
				
	 	 %>
	 	  		<tr>
 			    <td valign="bottom">&nbsp;&nbsp;&nbsp;&nbsp;<a href="javascript:openKPI('<%= sKPIId %>')"><img  alt="<%= "Last Run:"+sDate %>" src="<%= sImage %>" border=0></a></td>
 			    <td class="<% if(sClass.endsWith("alert")) out.print(sClass+"bold"); else out.print("txtportletdata1bold");%>"><%= sKPIName %><%= sPercentMark %></td>
 			    <td class="<%= sClass %>"><%= formatNumber(dValue) %></td> 
 			    <td valign="middle" align="center"><img alt="<%= "Last Value:"+formatNumber(dLastValue) %>" src="<%= sTrend %>" border=0></td> 			    			    
 			    <td class="<%= sClass %>"><%= formatNumber(dTarget) %></td> 			    
 			    <td class="<%= sClass %>"><%= formatNumber(dVariance) %></td>
 			    </tr>
 				 				
 			    <tr valign="top"> 
					 <td colspan=7 class="gridlinedotted"></td>
			    </tr>			        
	 	 <%		 	  	 		
             }//end for             
         %>   
           	</table>
		  </td>
		 <%
		  }//
		  		  
		  
		 %>		  
	    </tr>
	     
	     <%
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
/*	private String formatNumber(double dNumber)
	{	
		DecimalFormat nf = new DecimalFormat();
		nf.setGroupingSize(0);
		nf.setMaximumFractionDigits(2);								
							
		String sNumber = nf.format(dNumber);
		DecimalFormatSymbols symb = new DecimalFormatSymbols(Locale.getDefault());
		
		if(sNumber.indexOf(symb.) != -1)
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
	 *  Formats double value
	 */
/*	private double formatDouble(String sNumber)  throws Exception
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


<!-- begin jsp\common\portlets\kpigconfig.jsp -->