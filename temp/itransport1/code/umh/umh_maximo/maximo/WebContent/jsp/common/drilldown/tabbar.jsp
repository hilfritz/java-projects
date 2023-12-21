<!-- begin jsp\common\drilldown\tabbar.jsp. -->
<%-- 
*********************************************************************************************************
Name: tabbar.jsp
		
This is the navbar for the Equipment/location drilldown

Copyright 2003  MRO Software, Inc.
*********************************************************************************************************
--%>

<psdi:tabgroup id="EQLOC" tabcount="2" type="form" >
	<psdi:tab
		tabid="locationsdrilldown"
		width="200"
		text="Locations"
		href="locationsdrilldown.jsp?tab=locations" />
		
	<psdi:tab
		tabid="equipmentdrilldown"
		width="200"
		text="Equipment"
		href="equipmentdrilldown.jsp?tab=equipment" />
</psdi:tabgroup>


<!-- end jsp\common\drilldown\tabbar.jsp -->