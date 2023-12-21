<!-- begin jsp\common\portlets\showkpigraph.jsp -->

<%--
*********************************************************************************************************
Name: showkpigraph.jsp

This page calls the servlet for displaying KPI Graph.

Copyright 2001 MRO Software, inc.
*********************************************************************************************************
--%>

<%@ page buffer="512kb" autoFlush="true" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.util.*, psdi.mbo.*, psdi.util.*, psdi.jsp.common.*, psdi.jsp.app.kpigconfig.*,psdi.app.kpigconfig.*,psdi.jsp.app.kpigconfig.*, psdi.security.*"%>

		<% try
		{
			pageContext.getServletContext().getRequestDispatcher("/servlet/kpigraph").forward(request,response);
		}
		catch(Exception e)
		{
		    out.println("Not forwarded to Servlet :  "+e.getMessage());
		 	e.printStackTrace();
		}			 	     
		%> 	     

<SCRIPT language="JavaScript">
	
	function openKPI(kpiName)
	{
		document.location = "../../app/kpi/main.jsp?selectkpi="+kpiName; 
	}

</script>
<!-- end jsp\common\portlets\showkpigraph.jsp -->