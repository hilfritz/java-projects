<!-- begin tabbar.jsp. -->

<%-- 
*********************************************************************************************************
Name: tabbar.jsp
		
This is the tabbar for the administration.

author : adji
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
						<psdi:tabgroup id="main" tabcount="4" type="form" >
							<psdi:tab
								tabid="search"
								width="6%"
								text="Search"
								href="search.jsp" />

							<psdi:tab
								default="TRUE"
								tabid="main"
								width="6%"
								text="Dynamic List"
								href="main.jsp" />
								
							
							
								<psdi:tab
								width="6%"
								tabid="batchUploadUMHEQPT"
								text="UMH Equipment Upload"
								href="batchUploadUMHEQPT.jsp" />

							<psdi:tab
								width="6%"
								tabid="batchDownloadUMHEQPT"
								text="UMH Equipment Download"
								href="batchDownloadUMHEQPT.jsp" />

					 		
								
							<td class="navtabrow" width="75%">&nbsp;</td>
						</psdi:tabgroup>
					</td>
				</tr>
			</table>
		</td>
	</tr>
</table>

<!-- end tabbar.jsp. -->