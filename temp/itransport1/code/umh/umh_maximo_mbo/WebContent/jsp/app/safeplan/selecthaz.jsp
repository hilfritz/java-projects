<!-- begin jsp\app\safeplan\selecthaz.jsp.   -->
<%--
*********************************************************************************************************
Name: selecthaz.jsp

Safety Plan's Select Hazards page.
This page is used to

Copyright 2000 PSDI and MRO.com, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="true" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.safeplan.*,   psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>

<%@ include file="../../common/system/header.jsp" %>

<psdi:usembosetbean scope="sacontext" id="Plans"	parentmbo="rec"		relationship="CHILDSPWORKASSET" classname="psdi.jsp.beans.MboSetBean" />
<psdi:usembosetbean scope="sacontext" id="Related"	parentmbo="Plans"	relationship="SPRELATEDASSET" classname="psdi.jsp.beans.MboSetBean" />
<psdi:usembosetbean scope="sacontext" id="Hazards"	parentmbo="Related" relationship="SELECTHAZARD" classname="psdi.jsp.beans.MboSetBean" />


<!-- Include handlers here -->
<psdi:handlerequest classname="psdi.jsp.app.safeplan.SelectHazHandler" />

<html>

<head>
<title>MAXIMO - Safety Plans - Select Hazards</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>

<psdi:dialogtitle title="Select Hazards" />
<%@ include file="../../common/system/menubar.jsp" %>
<br>
<psdi:helpgrid id="help" cssclass="helpgrid">
      <table width="100%" align="center">
            <tr>
                  <td width="3%" valign="top">
                  <IMG border="0" SRC="../../images/icon_details.gif">
                  </td>
                  <td class="help" >
                  <li>The following equipment and locations have been defined as safety related assets for the current
                  safety plan.&nbsp;&nbsp;Each asset can have safety hazards that affect the
                  work environment of the current safety plan.</li>
                  <li>To select a hazard, click the empty box to the right of the hazard.</li>
                  <li>To apply the hazards to a safety plan, click <b>Apply for Safety Plan.</b></li>
                  <li>To finish and return, click <b>Done</b></li>
				  															 
                  </td>
            </tr>
      </table>
</psdi:helpgrid>

<form name="mainForm" method="get" action="selecthaz.jsp">
<psdi:grid id="grid2" form="mainForm" border="true" left="15">
<psdi:table id="assets_table"
      mbosetid="Plans"
      scope="sacontext"
      rowsperpage="3"
      title="Work Assets"
      form="mainForm"
      vspacing="5">

      <psdi:tablebody norowmsg="No work assets found." enablefilter="true">
            <psdi:columndefinition description="Equipment" 		dataattribute="workequipment"/>
            <psdi:columndefinition description="Location" 		dataattribute="worklocation"/>
            <psdi:columndefinition description="Description"	dataattribute="assetdescription" width="70%" sortable="false"/>
      </psdi:tablebody>

</psdi:table>

<psdi:table id="relassets_table"
      mbosetid="Related"
      scope="sacontext"
      rowsperpage="3"
      title="Related Assets"
      vspacing="10">

      <psdi:tablebody norowmsg="No related assets found." enablefilter="true">
            <psdi:columndefinition description="Equipment" 		dataattribute="relatedequipment"/>
            <psdi:columndefinition description="Location" 		dataattribute="relatedlocation"/>
            <psdi:columndefinition description="Description"	dataattribute="relassetdescription" width="70%" sortable="false"/>
      </psdi:tablebody>

</psdi:table>

<psdi:table id="hazards_table"
      mbosetid="Hazards"
      scope="sacontext"
      rowsperpage="200"
      title="Hazards"
      tabletype="multiselect"
      form="mainForm"
      vspacing="20">

      <psdi:tablebody norowmsg="No hazards found." enablefilter="true">
            <psdi:columndefinition description="Hazard" 		 				dataattribute="hazardid" width="9%"/>
            <psdi:columndefinition description="Description" 		 			dataattribute="description" width="35%"/>
            <psdi:columndefinition description="Can Have Precautions?" 		 	dataattribute="precautionenabled" width="17%"/>
            <psdi:columndefinition description="Can Have Hazardous Materials?" 	dataattribute="hazmatenabled" width="23%"/>
            <psdi:columndefinition description="Can Have Tag Outs?" 		 	dataattribute="tagoutenabled" width="16%"/>
      </psdi:tablebody>

      <psdi:grid id="grid3" buttons="1" form="mainForm" buttonwidth="140">
            <psdi:button text="Apply to Safety Plan" name="apply" />
     </psdi:grid>
</psdi:table>
<br>
<psdi:grid id="grid3" buttons="1" form="mainForm">
   <psdi:button text="Done" name="cancel"/>
</psdi:grid>
</psdi:grid>
</form>
</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>
<!-- end jsp\app\safeplan\selecthaz.jsp.   -->