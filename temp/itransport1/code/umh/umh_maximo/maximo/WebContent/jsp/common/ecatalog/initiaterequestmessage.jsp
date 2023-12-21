<!-- begin jsp\common\ecatalog\initiaterequestmessage.jsp-->
<%--
*************************************************************************************
Name	:	initiaterequestmessage.jsp

Diaplays a message to the user that the ecatalog session is being established	

Copyright 2001 MRO Software, Inc.
*************************************************************************************
--%>
<%@ page buffer="64kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import= "psdi.jsp.beans.* , psdi.jsp.common.*, psdi.jsp.util.* , psdi.jsp.common.ecatalog.*" %>
<%@ include file="../../common/ecatalog/header.jsp" %>

<html>
	<head>
		<title>Search Catalogs</title>
		<link rel=stylesheet type="text/css" href="../../css/power.css">
	</head>

<BODY text=#000000 bgColor=#ffffff>
	<TABLE cellSpacing=0 cellPadding=0 width="100%" border=0>
		<TBODY> 
			<TR> 
				<TD> 
					<P>&nbsp;</P>
					<P>&nbsp;</P>
					<P>&nbsp;</P>
					<P>&nbsp;</P>
					<P>&nbsp;</P>
				</TD>
			</TR>
			<TR> 
				<TD align=middle><IMG height=49 src="../../images/ecatalog_initiatingcontact.gif" width=129></TD>
			</TR>
			<TR> 
				<TD align=middle><IMG height=15 src="../../images/ecatalog_spacer.gif" width=10></TD>
			</TR>
			<TR> 
				<TD align=middle><font face="Arial, Helvetica, sans-serif" size="2"><i>Initiating 
					Connection with Supplier Catalogs</i></font>
				</TD>
			</TR>
		</TBODY>
	</TABLE>

</BODY>

</HTML>

<%@ include file="../../common/ecatalog/footer.jsp" %>
<!-- end jsp\common\ecatalog\initiaterequestmessage.jsp-->
