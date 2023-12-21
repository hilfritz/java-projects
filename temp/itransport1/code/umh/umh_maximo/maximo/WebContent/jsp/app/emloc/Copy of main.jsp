<psdi:grid 	 id="grid4"	 border="true"	 colwidths="980"	 form="mainForm"	 height="320"	 left="15"	 vspacing="-10" >

   <!--                  Main Location Section         -->
   <psdi:grid 	 id="grid5"	 colwidths="180,110,350,100,204"	 form="mainForm" >
      <psdi:textinput 	 label="Location:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="location"	 displaytype="DEFAULT"	 title="Location"/>
      <psdi:textinput 	 gridrow="1"	 gridcol="3"	 mbosetid="rec"	 mboattribute="description"	 displaytype="DESCRIPTION"	 lookup="longdesc"	 title="Location Description"/>
      <psdi:textinput 	 label="Type:"	 gridrow="1"	 gridcol="5"	 mbosetid="rec"	 mboattribute="type"	 displaytype="DEFAULT"	 lookup="locationtypes"	 title="Type"/>
      <psdi:textinput 	 label="Belongs To:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="parent"	 displaytype="DEFAULT"	 lookup="locations"	 menutype="eqlochier"	 title="Belongs To"/>
   </psdi:grid>
   <psdi:grid 	 id="grid6"	 colwidths="180,150,160,150,199,140"	 form="mainForm" >
      <psdi:textinput 	 label="Installation Contract:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="INSTL_CTRT"	 displaytype="DEFAULT"	 lookup="servicecontracts"	 title="Location"/>
      <psdi:textinput 	 label="Installation Date:"	 gridrow="1"	 gridcol="4"	 mbosetid="rec"	 mboattribute="INSTL_DT"	 displaytype="DATETIME"	 lookup="datelookup"	 title="Warranty Date"/>
      <psdi:textinput 	 label="Maintenance Contract:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="MAINT_CTRT"	 displaytype="DEFAULT"	 lookup="servicecontracts"	 title="Location"/>
      <psdi:textinput 	 label="Commissioning Date:"	 gridrow="2"	 gridcol="4"	 mbosetid="rec"	 mboattribute="COMM_DT"	 displaytype="DATETIME"	 lookup="datelookup"	 title="Warranty Date"/>
      <psdi:textinput 	 label="Contract Route:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="CNTRT_ROUTE_FLG"	 displaytype="DEFAULT"	 lookup="contractroutes"	 title="Contract Route"/>
      <psdi:textarea 	 gridcol="2"	 gridrow="4"	 label="Remarks on Commissioning:"	 mboattribute="COMM_RMK"	 mbosetid="rec"	 numcols="91"	 numrows="12"/>
      <psdi:grid 	 id="grid7"	 border="true"	 colwidths="107,144"	 form="mainForm"	 height="89"	 left="729"	 title="Modified"	 top="102"	 vspacing="25" >
         <psdi:textinput 	 label="Modified By:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="modified_by"	 displaytype="DEFAULT"	 title="GL Account"/>
         <psdi:textinput 	 label="Modified Date:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="modified_dt"	 displaytype="DATETIME"	 lookup="datelookup"	 title="GL Account"/>
      </psdi:grid>
   </psdi:grid>
</psdi:grid>
