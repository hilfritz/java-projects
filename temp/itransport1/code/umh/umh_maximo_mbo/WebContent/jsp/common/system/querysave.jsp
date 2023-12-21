<%-- Copyright 2003 MRO Software, Inc --%>

<psdi:grid id="gridSaveQuery" title="Save Current Query" vspacing="7" colwidths="177,130,160,170,20,303" form="mainForm" border="true" left="8">

	<psdi:label			gridrow="1" gridcol="1"  text="Save Query As:" />
	<psdi:outputhtml	gridrow="1" gridcol="2"  text="<input type='text' name='queryname' size='20' maxlength='15' title='Save Query As:' onblur='clearFocusStyle();' onfocus='setFocusStyle();'>" />

	<psdi:unboundcheckbox gridrow="1" gridcol="5" label="Available to Others?"  name="querypublic" />

	<psdi:label			gridrow="2" gridcol="1"  text="Query Description:"/>
	<psdi:outputhtml	gridrow="2" gridcol="2"  text="<input type='text' size='50' name='querydescr' maxlength='50' title='Query Description:' onblur='clearFocusStyle();' onfocus='setFocusStyle();'>" />

	<psdi:unboundcheckbox gridrow="2" gridcol="5" label="My Default?"  name="querydefault" />

	<psdi:grid id="gridSaveQueryButton" buttons="1" form="buttonrow1" colwidths="960">
	 	<psdi:button  text="Save" name="commonquerysave" gridcol="1"/>
	</psdi:grid>

</psdi:grid>