<!-- begin jsp\app\buyer\createreqfromfav.jsp. -->
<%-- 
*********************************************************************************************************
Name: createreqfromfav.jsp
		
This page is used to create a new materials requisition from a template in MAXIMO Buyer.

Copyright 2000-2001 MRO Software, Inc.
*********************************************************************************************************
--%> 
<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.util.* , psdi.mbo.* , psdi.util.* , psdi.jsp.app.inbox.* "%>

<%@ include file="../../common/system/header.jsp" %>
<%@ include file="getbeans.jsp" %>


<psdi:handlerequest classname="psdi.jsp.app.buyer.SelectFavHandler" />


<head>
	<title>MAXIMO - Buyer - Create Requisition from Template</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<%@ include file="../../common/system/ssnavbar.jsp" %>         


<br>
<br>

<table width="80%" border="0" cellspacing="0" cellpadding="0">
	<tr>
		<td width="15">&nbsp;</td>
		<td>&nbsp;</td>
		<td width="10">&nbsp;</td>
		<td>
			<table class="help" width="100%" border="0" cellspacing="0" cellpadding="0">
				<tr>  
   					<td height="7" width="8"><img src="../../images/help_topleft.gif" width="8" height="7"></td>
   					<td class="helpspace">&nbsp;</td>
					<td height="7" width="8"><img src="../../images/help_topright.gif" width="8" height="7"></td>
				</tr>
				<tr>    
					<td class="helpspace">&nbsp;</td>
   	 				<td class="help">Use this wizard to create a new Materials Requisition.
						<ul>
							<li><b>Enter</b> required information in the fields provided and click Next to 
							continue to the next step.  Click Previous (or click a previous step's title) to revisit
							that step and modify the information.</li>

							<li><b>Click Submit</b> when you have completed entering your information.</li>							
						</ul>
					</td>
   	 				<td class="helpspace">&nbsp;</td>
				</td>

				</tr>
				<tr>    
					<td width="8" height="7"><img src="../../images/help_bottomleft.gif" width="8" height="7"></td>
					<td class="helpspace">&nbsp;</td>
					<td width="8" height="7"><img src="../../images/help_bottomright.gif" width="8" height="7"></td>
				</tr>
			</table>
		</td>
	</tr>
</table>

<br>	
<br>

<table width="940" cellspacing="0" cellpadding="0" border="0" align="center">
	<tr>
		<td>
			<table width="100%">
				<tr>
					<td class="title">
						<img src="../../images/icon_details.gif">
						Create Requisition
					</td>
					<td class="title" align="right">
						<a class="formlink" href="main.jsp">Return</a>
					</td>
				</tr>
			</table>
		</td>
	</tr>
</table>

<br>



		<table align="center" cellspacing="0" cellpadding="0" border="0" width="97%" >
			<tr>
				<td align="center">

					<psdi:wizard width="940"
						id="createreqfromfav" 
						form="mainForm"
						finishaction="../../main/mainmenu.jsp">

						<psdi:wizardstep
							title="Select Template Requisition" 
							include="selectfav.jsp" />
						<psdi:wizardstep
							title="Requisition Description" 
							include="reqdesc.jsp" />
						<psdi:wizardstep 
							title="Shipping Info"
							include="shipinfo.jsp" />
						<psdi:wizardstep 
							title ="Charge Info"
							include="chargeinfo.jsp" />
						<psdi:wizardstep 
							title ="Requisition Lines"
							include="reqlines.jsp" />
						<psdi:wizardstep
							title ="Review and Submit" 
							include="reviewsubmit.jsp" />

					</psdi:wizard>

				</td>
			</tr>
		</table>

 
<br>
<br>

<%@ include file="../../common/system/footer.jsp" %>						

<!-- end jsp\app\buyer\createreqfromfav.jsp. -->