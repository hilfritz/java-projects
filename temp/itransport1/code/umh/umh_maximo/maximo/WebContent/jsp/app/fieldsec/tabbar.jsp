<!-- begin tabbar.jsp. -->

<%-- 
*********************************************************************************************************
Name: tabbar.jsp
		
This is the tabbar for the custom application.

Copyright 2000 PSDI and MRO.com, Inc.
*********************************************************************************************************
--%>

<table width="100%" cellspacing="0" cellpadding="0" border="0">
	<tr>
		<td width="100%" valign="bottom" colspan="3">
			<table width="100%" cellspacing="0" cellpadding="0" border="0">
				<tr>
					<td>
						<table width="100%" cellspacing="0" cellpadding="0" border="0">
							<tr><td class="navtabspace">&nbsp;</td></tr>					
						</table>
					</td>
				</tr>
				
				<tr>
					<td>
						<psdi:tabgroup id="main" tabcount="3" type="form" >
							<psdi:tab
								tabid="search"
								width="6%"
								text="Search"
								href="search.jsp" />					
								
							<psdi:tab
								default="TRUE"
								tabid="main"
								width="10%"
								text="By Group"
								href="main.jsp" />
							
							<psdi:tab								
								tabid="byuser"
								width="10%"
								text="By User"
								href="byuser.jsp" />							
							<td class="navtabrow" width="75%">&nbsp;</td>
						</psdi:tabgroup>
					</td>
				</tr>
			</table>
		</td>
	</tr>
</table>

<!-- end tabbar.jsp. -->