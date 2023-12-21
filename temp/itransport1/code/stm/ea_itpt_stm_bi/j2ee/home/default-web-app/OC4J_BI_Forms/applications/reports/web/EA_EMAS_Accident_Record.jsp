<%@ taglib uri="/WEB-INF/lib/reports_tld.jar" prefix="rw" %> 
<%@ page language="java" import="java.io.*" errorPage="/rwerror.jsp" session="false" %>
<%@ page contentType="application/vnd.ms-excel;charset=ISO-8859-1" %>
<!--
<rw:report id="report"> 
<rw:objects id="objects">
<?xml version="1.0" encoding="WINDOWS-1252" ?>
<report name="EA_EMAS_Accident_Record" DTDVersion="9.0.2.0.10"
 beforeParameterFormTrigger="beforepform"
 afterParameterFormTrigger="afterpform" beforeReportTrigger="beforereport">
  <xmlSettings xmlTag="EA_EMAS_ACCIDENT_RECORD" xmlPrologType="text">
  <![CDATA[<?xml version="1.0" encoding="&Encoding"?>]]>
  </xmlSettings>
  <reportHtmlEscapes>
    <beforeReportHtmlEscape>
    <![CDATA[<html>
<head>
<meta http-equiv="Content-Type"  content="text/html; charset=&Encoding">
</head>
<body dir=&Direction bgcolor="#ffffff">
]]>
    </beforeReportHtmlEscape>
    <afterPageHtmlEscape>
    <![CDATA[<hr size=5 noshade>
]]>
    </afterPageHtmlEscape>
    <beforeFormHtmlEscape>
    <![CDATA[<html>
<head>
<meta http-equiv="Content-Type"  content="text/html; charset=&Encoding">
</head>
<body dir=&Direction bgcolor="#ffffff">
<form method=post action="_action_">
<input name="hidden_run_parameters" type=hidden value="_hidden_">
<font color=red><!--error--></font>
<center>
<p><table border=0 cellspacing=0 cellpadding=0>
<tr>
<td><input type=submit></td>
<td width=15>
<td><input type=reset></td>
</tr>
</table>
<p><hr><p>
]]>
    </beforeFormHtmlEscape>
    <pageNavigationHtmlEscape>
    <![CDATA[<HTML>
<TITLE>Oracle HTML Navigator</TITLE>
<HEAD>
<SCRIPT LANGUAGE = "JavaScript">

var jump_index = 1			// Jump to this page
var num_pages = &TotalPages			// Total number of pages
var basefilename = "&file_name"		// Base file name
var fileext = "&file_ext"		//File extension

/* jumps to "new_page" */
function new_page(form, new_page)
{
	form.reqpage.value = new_page;
	parent.frames[0].location = basefilename + "_" + new_page + "."+fileext;
}

/* go back one page */
function back(form)
{
	/* if we are not in first page */
	if (jump_index > 1)
	{
		jump_index--;
		new_page(form, jump_index);
	}
}

/* go forward one page */
function forward(form)
{
	/* if we are not in last page */
	if (jump_index < num_pages)
	{
		jump_index++;
		new_page(form, jump_index);
	}
}

/* go to first page */
function first(form)
{
	if(jump_index != 1)
	{
		jump_index = 1;
		new_page(form, jump_index);
	}
}

/* go to last page */
function last(form)
{
	if(jump_index != num_pages)
	{
		jump_index = num_pages;
		new_page(form, jump_index);
	}
}

/* go to the user specified page number */
function pagenum(form)
{
	/* sanity check */
	if (form.reqpage.value < 1)
	{
		form.reqpage.value = 1;
	}
	if (form.reqpage.value > num_pages)
	{
		form.reqpage.value = num_pages;
	}
	jump_index = form.reqpage.value;
	new_page(form, jump_index);
}
</SCRIPT>
</HEAD>

<BODY>
<FORM NAME="ThisForm" onSubmit="pagenum(this); return false;">
<center><table><tr>
<td> <INPUT TYPE="button"  VALUE="<< " onClick="first(this.form)">
<td> <INPUT TYPE="button"  VALUE=" < " onClick="back(this.form)">
<td> <INPUT TYPE="button"  VALUE="Page:" onClick="pagenum(this.form)">
<td> <INPUT NAME="reqpage" VALUE="1" SIZE=2>
<td> <INPUT TYPE="button"  VALUE=" > " onClick="forward(this.form)">
<td> <INPUT TYPE="button"  VALUE=" >>" onClick="last(this.form)">
</table></center>
</FORM></BODY>
</HTML>
]]>
    </pageNavigationHtmlEscape>
  </reportHtmlEscapes>
  <data>
    <userParameter name="ROADNAME" datatype="character" width="250"
     initialValue="AYE" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="ENDDATE" datatype="date" width="40"
     initialValue="30/10/2010" inputMask="DD/MM/RRRR" defaultWidth="0"
     defaultHeight="0"/>
    <userParameter name="STARTDATE" datatype="date" width="40"
     initialValue="01/10/2010" inputMask="DD/MM/RRRR" defaultWidth="0"
     defaultHeight="0"/>
    <userParameter name="FROM_HH" datatype="number" precision="10"
     initialValue="1" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="FROM_MM" datatype="number" precision="10"
     initialValue="0" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="TO_HH" datatype="number" precision="10"
     initialValue="22" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="TO_MM" datatype="number" precision="10"
     initialValue="0" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="ROADCATE" datatype="number" precision="10"
     initialValue="999" defaultWidth="0" defaultHeight="0"/>
    <dataSource name="Q_1">
      <select>
      <![CDATA[SELECT HIST_IR.IR_ID, 
HIST_IR.COMMENTS, 
HIST_IR.START_X_COOR, 
HIST_IR.START_Y_COOR, 
HIST_IR.START_TIME,
HIST_IR.END_TIME, 
HIST_IR.CAM_ID,
HIST_IR.ROAD_NAME, 
DECODE(UPPER(SUBSTR(trim(IR_DIR.DIR_DESC),1,7)),'TOWARDS',SUBSTR(trim(IR_DIR.DIR_DESC),8),trim(IR_DIR.DIR_DESC)) DIR_DESC, 
HIST_IR.DN_POINT,
HIST_IR.LANE_BLOCKAGE,
HIST_IR_ACC.ACC_TYPE, IR_ACCIDENT_TYPE.ACC_TYPE_DESC,  
HIST_IR_ACC.ROAD_STATE,
HIST_IR_ACC.FATAL_NO,
HIST_IR_ACC.SERIOUS_NO,
HIST_IR_ACC.SLIGHT_NO,
HIST_IR_ACC.DAMAGE, 
HIST_TOW.TOWED_VEH_NO, 
IR_TOWING_TYPE.TOWING_TYPE_DESC,  
IR_VEH_CAT.VEH_CAT_DESC 

FROM HIST_IR, HIST_IR_ACC, IR_ACCIDENT_TYPE, 
(select distinct eway_name, dir_id, dir_desc from ir_dir ) ir_dir, 
 HIST_TOW, IR_VEH_CAT, IR_TOWING_TYPE  
   
WHERE HIST_IR.TYPE=0

AND HIST_IR.IR_ID = HIST_IR_ACC.IR_ID 
AND HIST_IR_ACC.ACC_TYPE = IR_ACCIDENT_TYPE.ACC_TYPE_ID 
AND upper(HIST_IR.ROAD_NAME) = upper(:ROADNAME)   

AND (HIST_IR.LOC_TYPE = :ROADCATE OR :ROADCATE=4)

AND HIST_IR.DIR = IR_DIR.DIR_ID(+) 
AND upper(HIST_IR.road_name) = upper(IR_DIR.Eway_name(+) )  

AND HIST_IR.IR_ID = HIST_TOW.IR_ID(+) 
AND HIST_TOW.TOWED_VEH_CAT = IR_VEH_CAT.VEH_CAT_ID(+)   
AND HIST_TOW.TOWING_TYPE = IR_TOWING_TYPE.TOWING_TYPE_ID(+)  

AND (HIST_IR.START_TIME >= :STARTDATE AND HIST_IR.END_TIME < :ENDDATE+1) AND (TO_DATE('01/01/2100 '||TO_CHAR(HIST_IR.START_TIME,'HH24:MI'),'DD/MM/YYYY HH24:MI') >= TO_DATE('01/01/2100 '||:FROM_HH||':'||:FROM_MM,'DD/MM/YYYY HH24:MI') 
AND TO_DATE('01/01/2100 '||TO_CHAR(HIST_IR.START_TIME,'HH24:MI'),'DD/MM/YYYY HH24:MI') <= TO_DATE('01/01/2100 '||:TO_HH||':'||:TO_MM,'DD/MM/YYYY HH24:MI'))]]>
      </select>
      <displayInfo x="0.65637" y="0.07288" width="0.69995" height="0.19995"/>
      <group name="G_DATE_TIME">
        <displayInfo x="0.33215" y="0.58533" width="1.76160" height="3.84863"
        />
        <dataItem name="IR_ID" oracleDatatype="number" columnOrder="19"
         width="22" defaultWidth="110000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Incident ID">
          <dataDescriptor expression="HIST_IR.IR_ID"
           descriptiveExpression="IR_ID" order="1" oracleDatatype="number"
           width="22" precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="COMMENTS" datatype="vchar2" columnOrder="20"
         width="2000" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Comments">
          <dataDescriptor expression="HIST_IR.COMMENTS"
           descriptiveExpression="COMMENTS" order="2" width="2000"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="START_X_COOR" oracleDatatype="number" columnOrder="21"
         width="22" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Start X Coor">
          <dataDescriptor expression="HIST_IR.START_X_COOR"
           descriptiveExpression="START_X_COOR" order="3"
           oracleDatatype="number" width="22" scale="3" precision="8"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="START_Y_COOR" oracleDatatype="number" columnOrder="22"
         width="22" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Start Y Coor">
          <dataDescriptor expression="HIST_IR.START_Y_COOR"
           descriptiveExpression="START_Y_COOR" order="4"
           oracleDatatype="number" width="22" scale="3" precision="8"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="START_TIME" datatype="date" oracleDatatype="date"
         columnOrder="23" width="9" defaultWidth="90000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Start Date Time">
          <dataDescriptor expression="HIST_IR.START_TIME"
           descriptiveExpression="START_TIME" order="5" oracleDatatype="date"
           width="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="END_TIME" datatype="date" oracleDatatype="date"
         columnOrder="24" width="9" defaultWidth="90000" defaultHeight="10000"
         columnFlags="1" defaultLabel="End Date Time">
          <dataDescriptor expression="HIST_IR.END_TIME"
           descriptiveExpression="END_TIME" order="6" oracleDatatype="date"
           width="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CAM_ID" datatype="vchar2" columnOrder="25" width="20"
         defaultWidth="100000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Camera ID">
          <dataDescriptor expression="HIST_IR.CAM_ID"
           descriptiveExpression="CAM_ID" order="7" width="20"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="ROAD_NAME" datatype="vchar2" columnOrder="26"
         width="50" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Road Name">
          <dataDescriptor expression="HIST_IR.ROAD_NAME"
           descriptiveExpression="ROAD_NAME" order="8" width="50"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="DIR_DESC" datatype="vchar2" columnOrder="27"
         width="30" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Direction">
          <dataDescriptor
           expression="DECODE ( UPPER ( SUBSTR ( trim ( IR_DIR.DIR_DESC ) , 1 , 7 ) ) , &apos;TOWARDS&apos; , SUBSTR ( trim ( IR_DIR.DIR_DESC ) , 8 ) , trim ( IR_DIR.DIR_DESC ) )"
           descriptiveExpression="DIR_DESC" order="9" width="30"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="DN_POINT" oracleDatatype="number" columnOrder="28"
         width="22" defaultWidth="60000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Dn Point">
          <dataDescriptor expression="HIST_IR.DN_POINT"
           descriptiveExpression="DN_POINT" order="10" oracleDatatype="number"
           width="22" scale="2" precision="4"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="LANE_BLOCKAGE" datatype="character"
         oracleDatatype="aFixedChar" columnOrder="29" width="11"
         defaultWidth="100000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Lane Blockage">
          <dataDescriptor expression="HIST_IR.LANE_BLOCKAGE"
           descriptiveExpression="LANE_BLOCKAGE" order="11"
           oracleDatatype="aFixedChar" width="11"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="ACC_TYPE_DESC" datatype="vchar2" columnOrder="31"
         width="50" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Acc Type">
          <dataDescriptor expression="IR_ACCIDENT_TYPE.ACC_TYPE_DESC"
           descriptiveExpression="ACC_TYPE_DESC" order="13" width="50"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="ROAD_STATE" oracleDatatype="number" columnOrder="32"
         width="22" defaultWidth="40000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Road State">
          <dataDescriptor expression="HIST_IR_ACC.ROAD_STATE"
           descriptiveExpression="ROAD_STATE" order="14"
           oracleDatatype="number" width="22" precision="2"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="FATAL_NO" oracleDatatype="number" columnOrder="33"
         width="22" defaultWidth="40000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Fatal No">
          <dataDescriptor expression="HIST_IR_ACC.FATAL_NO"
           descriptiveExpression="FATAL_NO" order="15" oracleDatatype="number"
           width="22" precision="2"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="SERIOUS_NO" oracleDatatype="number" columnOrder="34"
         width="22" defaultWidth="40000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Serious No">
          <dataDescriptor expression="HIST_IR_ACC.SERIOUS_NO"
           descriptiveExpression="SERIOUS_NO" order="16"
           oracleDatatype="number" width="22" precision="2"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="SLIGHT_NO" oracleDatatype="number" columnOrder="35"
         width="22" defaultWidth="40000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Slight No">
          <dataDescriptor expression="HIST_IR_ACC.SLIGHT_NO"
           descriptiveExpression="SLIGHT_NO" order="17"
           oracleDatatype="number" width="22" precision="2"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="DAMAGE" datatype="vchar2" columnOrder="36" width="50"
         defaultWidth="100000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Damage">
          <dataDescriptor expression="HIST_IR_ACC.DAMAGE"
           descriptiveExpression="DAMAGE" order="18" width="50"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="TOWED_VEH_NO" datatype="vchar2" columnOrder="37"
         defaultWidth="100000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Towed Veh No">
          <dataDescriptor expression="HIST_TOW.TOWED_VEH_NO"
           descriptiveExpression="TOWED_VEH_NO" order="19" width="10"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="VEH_CAT_DESC" datatype="vchar2" columnOrder="38"
         width="50" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Veh Cat Desc">
          <dataDescriptor expression="IR_VEH_CAT.VEH_CAT_DESC"
           descriptiveExpression="VEH_CAT_DESC" order="21" width="50"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="TOWING_TYPE_DESC" datatype="vchar2" columnOrder="39"
         width="50" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Towing Type Desc">
          <dataDescriptor expression="IR_TOWING_TYPE.TOWING_TYPE_DESC"
           descriptiveExpression="TOWING_TYPE_DESC" order="20" width="50"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="ACC_TYPE" oracleDatatype="number" columnOrder="30"
         width="22" defaultWidth="40000" defaultHeight="10000" columnFlags="0"
         defaultLabel="Acc Type" breakOrder="none">
          <dataDescriptor expression="HIST_IR_ACC.ACC_TYPE"
           descriptiveExpression="ACC_TYPE" order="12" oracleDatatype="number"
           width="22" precision="2"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
    </dataSource>
  </data>
  <layout>
  <section name="header" width="11.00000">
    <body width="10.00000"/>
  </section>
  <section name="main" width="14.00000" height="12.00000">
    <body width="13.62500" height="10.06250">
      <location x="0.18750" y="0.31250"/>
      <text name="B_6" minWidowLines="1">
        <textSettings spacing="0"/>
        <geometryInfo x="0.00000" y="0.00000" width="0.87500" height="0.16663"
        />
        <visualSettings lineForegroundColor="gray28"/>
        <textSegment>
          <font face="Arial" size="10" bold="yes"/>
          <string>
          <![CDATA[Road Name]]>
          </string>
        </textSegment>
      </text>
      <field name="F_26" source="ROADNAME" minWidowLines="1" spacing="0"
       alignment="start">
        <font face="Arial" size="10"/>
        <geometryInfo x="0.87500" y="0.00000" width="3.12500" height="0.18750"
        />
        <visualSettings lineForegroundColor="gray28"/>
      </field>
      <text name="B_23" minWidowLines="1">
        <textSettings spacing="single"/>
        <geometryInfo x="6.06250" y="0.00000" width="0.75000" height="0.16663"
        />
        <textSegment>
          <font face="Arial" size="10" bold="yes"/>
          <string>
          <![CDATA[Start Date]]>
          </string>
        </textSegment>
      </text>
      <text name="B_24" minWidowLines="1">
        <textSettings spacing="single"/>
        <geometryInfo x="6.06250" y="0.18750" width="0.75000" height="0.16663"
        />
        <textSegment>
          <font face="Arial" size="10" bold="yes"/>
          <string>
          <![CDATA[End Date]]>
          </string>
        </textSegment>
      </text>
      <repeatingFrame name="R_1" source="G_DATE_TIME" printDirection="down"
       minWidowRecords="1" columnMode="no">
        <geometryInfo x="0.00000" y="1.06250" width="13.62500"
         height="0.18750"/>
        <generalLayout verticalElasticity="expand"/>
        <visualSettings linePattern="solid"/>
        <field name="F_2" source="CAM_ID" minWidowLines="1"
         formatMask="dd/mm/yyyy hh24:mi" spacing="single" alignment="center">
          <font face="Arial" size="9"/>
          <geometryInfo x="0.56250" y="1.06250" width="0.87500"
           height="0.18750"/>
          <generalLayout verticalElasticity="expand"/>
        </field>
        <field name="F_3" source="START_TIME" minWidowLines="1"
         formatMask="dd/mm/yyyy hh24:mi" spacing="single" alignment="center">
          <font face="Arial" size="9"/>
          <geometryInfo x="1.43750" y="1.06250" width="1.06250"
           height="0.18750"/>
          <generalLayout verticalElasticity="expand"/>
          <visualSettings lineForegroundColor="gray96"/>
        </field>
        <field name="F_4" source="END_TIME" minWidowLines="1"
         formatMask="dd/mm/yyyy hh24:mi" spacing="single" alignment="center">
          <font face="Arial" size="9"/>
          <geometryInfo x="2.50000" y="1.06250" width="1.06250"
           height="0.18750"/>
          <generalLayout verticalElasticity="expand"/>
        </field>
        <field name="F_7" source="ROAD_NAME" minWidowLines="1"
         spacing="single" alignment="center">
          <font face="Arial" size="9"/>
          <geometryInfo x="3.56250" y="1.06250" width="0.75000"
           height="0.18750"/>
          <generalLayout verticalElasticity="expand"/>
        </field>
        <field name="F_8" source="DIR_DESC" minWidowLines="1" spacing="single"
         alignment="center">
          <font face="Arial" size="9"/>
          <geometryInfo x="4.31250" y="1.06250" width="0.68750"
           height="0.18750"/>
          <generalLayout verticalElasticity="expand"/>
        </field>
        <field name="F_9" source="DN_POINT" minWidowLines="1"
         formatMask="NN0.00" spacing="single" alignment="center">
          <font face="Arial" size="9"/>
          <geometryInfo x="5.00000" y="1.06250" width="0.50000"
           height="0.18750"/>
          <generalLayout verticalElasticity="expand"/>
        </field>
        <field name="F_11" source="FATAL_NO" minWidowLines="1"
         spacing="single" alignment="center">
          <font face="Arial" size="9"/>
          <geometryInfo x="7.50000" y="1.06250" width="0.37500"
           height="0.18750"/>
          <generalLayout verticalElasticity="expand"/>
        </field>
        <field name="F_12" source="LANE_BLOCKAGE" minWidowLines="1"
         spacing="single" alignment="center">
          <font face="Arial" size="9"/>
          <geometryInfo x="5.50000" y="1.06250" width="0.81250"
           height="0.18750"/>
          <generalLayout verticalElasticity="expand"/>
        </field>
        <field name="F_13" source="IR_ID" minWidowLines="1" spacing="single"
         alignment="center">
          <font face="Arial" size="9"/>
          <geometryInfo x="0.00000" y="1.06250" width="0.56262"
           height="0.18750"/>
          <generalLayout verticalElasticity="expand"/>
          <visualSettings lineForegroundColor="gray96"/>
        </field>
        <field name="F_14" source="COMMENTS" minWidowLines="1"
         spacing="single" alignment="center">
          <font face="Arial" size="9"/>
          <geometryInfo x="12.62500" y="1.06250" width="1.00000"
           height="0.18750"/>
          <generalLayout verticalElasticity="expand"/>
          <visualSettings lineForegroundColor="gray96"/>
        </field>
        <field name="F_1" source="ACC_TYPE_DESC" minWidowLines="1"
         spacing="single" alignment="center">
          <font face="Arial" size="9"/>
          <geometryInfo x="6.31250" y="1.06250" width="0.75000"
           height="0.18750"/>
          <generalLayout verticalElasticity="expand"/>
          <visualSettings lineForegroundColor="gray96"/>
        </field>
        <field name="F_5" source="ROAD_STATE" minWidowLines="1"
         spacing="single" alignment="center">
          <font face="Arial" size="9"/>
          <geometryInfo x="7.06250" y="1.06250" width="0.43750"
           height="0.18750"/>
          <generalLayout verticalElasticity="expand"/>
          <visualSettings lineForegroundColor="gray96"/>
        </field>
        <line name="B_17" arrow="none" stretchWithFrame="R_1">
          <geometryInfo x="12.62500" y="1.06250" width="0.00000"
           height="0.18750"/>
          <visualSettings linePattern="solid" lineForegroundColor="gray96"/>
          <points>
            <point x="12.62500" y="1.06250"/>
            <point x="12.62500" y="1.25000"/>
          </points>
        </line>
        <line name="B_18" arrow="none" stretchWithFrame="R_1">
          <geometryInfo x="12.06250" y="1.06250" width="0.00000"
           height="0.18750"/>
          <visualSettings linePattern="solid" lineForegroundColor="gray96"/>
          <points>
            <point x="12.06250" y="1.06250"/>
            <point x="12.06250" y="1.25000"/>
          </points>
        </line>
        <line name="B_22" arrow="none" stretchWithFrame="R_1">
          <geometryInfo x="11.50000" y="1.06250" width="0.00000"
           height="0.18750"/>
          <visualSettings linePattern="solid" lineForegroundColor="gray96"/>
          <points>
            <point x="11.50000" y="1.06250"/>
            <point x="11.50000" y="1.25000"/>
          </points>
        </line>
        <line name="B_28" arrow="none" stretchWithFrame="R_1">
          <geometryInfo x="10.87500" y="1.06250" width="0.00000"
           height="0.18750"/>
          <visualSettings linePattern="solid" lineForegroundColor="gray96"/>
          <points>
            <point x="10.87500" y="1.06250"/>
            <point x="10.87500" y="1.25000"/>
          </points>
        </line>
        <line name="B_29" arrow="none" stretchWithFrame="R_1">
          <geometryInfo x="10.12500" y="1.06250" width="0.00000"
           height="0.18750"/>
          <visualSettings linePattern="solid" lineForegroundColor="gray96"/>
          <points>
            <point x="10.12500" y="1.06250"/>
            <point x="10.12500" y="1.25000"/>
          </points>
        </line>
        <line name="B_30" arrow="none" stretchWithFrame="R_1">
          <geometryInfo x="9.31250" y="1.06250" width="0.00000"
           height="0.18750"/>
          <visualSettings linePattern="solid" lineForegroundColor="gray96"/>
          <points>
            <point x="9.31250" y="1.06250"/>
            <point x="9.31250" y="1.25000"/>
          </points>
        </line>
        <line name="B_31" arrow="none" stretchWithFrame="R_1">
          <geometryInfo x="8.75000" y="1.06250" width="0.00000"
           height="0.18750"/>
          <visualSettings linePattern="solid" lineForegroundColor="gray96"/>
          <points>
            <point x="8.75000" y="1.06250"/>
            <point x="8.75000" y="1.25000"/>
          </points>
        </line>
        <line name="B_32" arrow="none" stretchWithFrame="R_1">
          <geometryInfo x="8.37500" y="1.06250" width="0.00000"
           height="0.18750"/>
          <visualSettings linePattern="solid" lineForegroundColor="gray96"/>
          <points>
            <point x="8.37500" y="1.06250"/>
            <point x="8.37500" y="1.25000"/>
          </points>
        </line>
        <line name="B_33" arrow="none" stretchWithFrame="R_1">
          <geometryInfo x="7.87500" y="1.06250" width="0.00000"
           height="0.18750"/>
          <visualSettings linePattern="solid"/>
          <points>
            <point x="7.87500" y="1.06250"/>
            <point x="7.87500" y="1.25000"/>
          </points>
        </line>
        <line name="B_34" arrow="none" stretchWithFrame="R_1">
          <geometryInfo x="7.50000" y="1.06250" width="0.00000"
           height="0.18750"/>
          <visualSettings linePattern="solid" lineForegroundColor="gray96"/>
          <points>
            <point x="7.50000" y="1.06250"/>
            <point x="7.50000" y="1.25000"/>
          </points>
        </line>
        <line name="B_35" arrow="none" stretchWithFrame="R_1">
          <geometryInfo x="7.06250" y="1.06250" width="0.00000"
           height="0.18750"/>
          <visualSettings linePattern="solid" lineForegroundColor="gray96"/>
          <points>
            <point x="7.06250" y="1.06250"/>
            <point x="7.06250" y="1.25000"/>
          </points>
        </line>
        <line name="B_36" arrow="none" stretchWithFrame="R_1">
          <geometryInfo x="6.31250" y="1.06250" width="0.00000"
           height="0.18750"/>
          <visualSettings linePattern="solid" lineForegroundColor="gray96"/>
          <points>
            <point x="6.31250" y="1.06250"/>
            <point x="6.31250" y="1.25000"/>
          </points>
        </line>
        <line name="B_37" arrow="none" stretchWithFrame="R_1">
          <geometryInfo x="5.50000" y="1.06250" width="0.00000"
           height="0.18750"/>
          <visualSettings linePattern="solid" lineForegroundColor="gray96"/>
          <points>
            <point x="5.50000" y="1.06250"/>
            <point x="5.50000" y="1.25000"/>
          </points>
        </line>
        <line name="B_38" arrow="none" stretchWithFrame="R_1">
          <geometryInfo x="5.00000" y="1.06250" width="0.00000"
           height="0.18750"/>
          <visualSettings linePattern="solid" lineForegroundColor="gray96"/>
          <points>
            <point x="5.00000" y="1.06250"/>
            <point x="5.00000" y="1.25000"/>
          </points>
        </line>
        <line name="B_39" arrow="none" stretchWithFrame="R_1">
          <geometryInfo x="4.31250" y="1.06250" width="0.00000"
           height="0.18750"/>
          <visualSettings linePattern="solid" lineForegroundColor="gray96"/>
          <points>
            <point x="4.31250" y="1.06250"/>
            <point x="4.31250" y="1.25000"/>
          </points>
        </line>
        <line name="B_40" arrow="none" stretchWithFrame="R_1">
          <geometryInfo x="3.56250" y="1.06250" width="0.00000"
           height="0.18750"/>
          <visualSettings linePattern="solid" lineForegroundColor="gray96"/>
          <points>
            <point x="3.56250" y="1.06250"/>
            <point x="3.56250" y="1.25000"/>
          </points>
        </line>
        <line name="B_41" arrow="none" stretchWithFrame="R_1">
          <geometryInfo x="2.50000" y="1.06250" width="0.00000"
           height="0.18750"/>
          <visualSettings linePattern="solid" lineForegroundColor="gray96"/>
          <points>
            <point x="2.50000" y="1.06250"/>
            <point x="2.50000" y="1.25000"/>
          </points>
        </line>
        <line name="B_42" arrow="none" stretchWithFrame="R_1">
          <geometryInfo x="1.43750" y="1.06250" width="0.00000"
           height="0.18750"/>
          <visualSettings linePattern="solid" lineForegroundColor="gray96"/>
          <points>
            <point x="1.43750" y="1.06250"/>
            <point x="1.43750" y="1.25000"/>
          </points>
        </line>
        <line name="B_43" arrow="none" stretchWithFrame="R_1">
          <geometryInfo x="0.56250" y="1.06250" width="0.00000"
           height="0.18750"/>
          <visualSettings linePattern="solid" lineForegroundColor="gray96"/>
          <points>
            <point x="0.56250" y="1.06250"/>
            <point x="0.56250" y="1.25000"/>
          </points>
        </line>
        <field name="F_6" source="SERIOUS_NO" minWidowLines="1"
         spacing="single" alignment="center">
          <font face="Arial" size="9"/>
          <geometryInfo x="7.87500" y="1.06250" width="0.50000"
           height="0.18750"/>
          <generalLayout verticalElasticity="expand"/>
          <visualSettings lineForegroundColor="gray96"/>
        </field>
        <field name="F_10" source="SLIGHT_NO" minWidowLines="1"
         spacing="single" alignment="center">
          <font face="Arial" size="9"/>
          <geometryInfo x="8.37500" y="1.06250" width="0.37500"
           height="0.18750"/>
          <generalLayout verticalElasticity="expand"/>
          <visualSettings lineForegroundColor="gray96"/>
        </field>
        <field name="F_15" source="DAMAGE" minWidowLines="1" spacing="single"
         alignment="center">
          <font face="Arial" size="9"/>
          <geometryInfo x="8.75000" y="1.06250" width="0.56250"
           height="0.18750"/>
          <generalLayout verticalElasticity="expand"/>
          <visualSettings lineForegroundColor="gray96"/>
        </field>
        <field name="F_16" source="TOWED_VEH_NO" minWidowLines="1"
         spacing="single" alignment="center">
          <font face="Arial" size="9"/>
          <geometryInfo x="9.31250" y="1.06250" width="0.81250"
           height="0.18750"/>
          <generalLayout verticalElasticity="expand"/>
          <visualSettings lineForegroundColor="gray96"/>
        </field>
        <field name="F_17" source="TOWING_TYPE_DESC" minWidowLines="1"
         spacing="single" alignment="center">
          <font face="Arial" size="9"/>
          <geometryInfo x="10.12500" y="1.06250" width="0.75000"
           height="0.18750"/>
          <generalLayout verticalElasticity="expand"/>
          <visualSettings lineForegroundColor="gray96"/>
        </field>
        <field name="F_18" source="VEH_CAT_DESC" minWidowLines="1"
         spacing="single" alignment="center">
          <font face="Arial" size="9"/>
          <geometryInfo x="10.87500" y="1.06250" width="0.62500"
           height="0.18750"/>
          <generalLayout verticalElasticity="expand"/>
          <visualSettings lineForegroundColor="gray96"/>
        </field>
        <field name="F_19" source="START_X_COOR" minWidowLines="1"
         spacing="single" alignment="center">
          <font face="Arial" size="9"/>
          <geometryInfo x="11.50000" y="1.06250" width="0.56250"
           height="0.18750"/>
          <generalLayout verticalElasticity="expand"/>
          <visualSettings lineForegroundColor="gray96"/>
        </field>
        <field name="F_20" source="START_Y_COOR" minWidowLines="1"
         spacing="single" alignment="center">
          <font face="Arial" size="9"/>
          <geometryInfo x="12.06250" y="1.06250" width="0.56250"
           height="0.18750"/>
          <generalLayout verticalElasticity="expand"/>
          <visualSettings lineForegroundColor="gray96"/>
        </field>
      </repeatingFrame>
      <frame name="M_4">
        <geometryInfo x="0.00000" y="0.56250" width="13.62500"
         height="0.50000"/>
        <advancedLayout printObjectOnPage="allPage"
         basePrintingOn="enclosingObject"/>
        <visualSettings linePattern="solid"/>
        <text name="B_21" minWidowLines="1">
          <textSettings justify="center" spacing="single"/>
          <geometryInfo x="0.56250" y="0.56250" width="0.87500"
           height="0.50000"/>
          <visualSettings linePattern="solid"/>
          <textSegment>
            <font face="Arial" size="9" bold="yes"/>
            <string>
            <![CDATA[Camera ID]]>
            </string>
          </textSegment>
        </text>
        <text name="B_20" minWidowLines="1">
          <textSettings justify="center" spacing="single"/>
          <geometryInfo x="1.43750" y="0.56250" width="1.06250"
           height="0.50000"/>
          <visualSettings fillBackgroundColor="black" linePattern="solid"/>
          <textSegment>
            <font face="Arial" size="9" bold="yes"/>
            <string>
            <![CDATA[ Start Date/Time]]>
            </string>
          </textSegment>
        </text>
        <text name="B_19" minWidowLines="1">
          <textSettings justify="center" spacing="single"/>
          <geometryInfo x="2.50000" y="0.56250" width="1.06250"
           height="0.50000"/>
          <visualSettings linePattern="solid"/>
          <textSegment>
            <font face="Arial" size="9" bold="yes"/>
            <string>
            <![CDATA[ End Date/Time]]>
            </string>
          </textSegment>
        </text>
        <text name="B_27" minWidowLines="1">
          <textSettings justify="center" spacing="single"/>
          <geometryInfo x="12.62500" y="0.56250" width="1.00000"
           height="0.50000"/>
          <visualSettings linePattern="solid" lineForegroundColor="gray96"/>
          <textSegment>
            <font face="Arial" size="9" bold="yes"/>
            <string>
            <![CDATA[Comments]]>
            </string>
          </textSegment>
        </text>
        <text name="B_11" minWidowLines="1">
          <textSettings justify="center" spacing="single"/>
          <geometryInfo x="3.56250" y="0.56250" width="0.75000"
           height="0.50000"/>
          <visualSettings linePattern="solid"/>
          <textSegment>
            <font face="Arial" size="9" bold="yes"/>
            <string>
            <![CDATA[Road Name]]>
            </string>
          </textSegment>
        </text>
        <text name="B_9" minWidowLines="1">
          <textSettings justify="center" spacing="single"/>
          <geometryInfo x="4.31250" y="0.56250" width="0.68750"
           height="0.50000"/>
          <visualSettings linePattern="solid"/>
          <textSegment>
            <font face="Arial" size="9" bold="yes"/>
            <string>
            <![CDATA[ Direction]]>
            </string>
          </textSegment>
        </text>
        <text name="B_2" minWidowLines="1">
          <textSettings justify="center" spacing="single"/>
          <geometryInfo x="5.00000" y="0.56250" width="0.50000"
           height="0.50000"/>
          <visualSettings linePattern="solid" lineForegroundColor="gray96"/>
          <textSegment>
            <font face="Arial" size="9" bold="yes"/>
            <string>
            <![CDATA[DN 
]]>
            </string>
          </textSegment>
          <textSegment>
            <font face="Arial" size="9" bold="yes"/>
            <string>
            <![CDATA[Point]]>
            </string>
          </textSegment>
        </text>
        <text name="B_8" minWidowLines="1">
          <textSettings justify="center" spacing="single"/>
          <geometryInfo x="7.50000" y="0.56250" width="0.37500"
           height="0.50000"/>
          <visualSettings linePattern="solid" lineForegroundColor="gray96"/>
          <textSegment>
            <font face="Arial" size="9" bold="yes"/>
            <string>
            <![CDATA[Fatal 
]]>
            </string>
          </textSegment>
          <textSegment>
            <font face="Arial" size="9" bold="yes"/>
            <string>
            <![CDATA[No]]>
            </string>
          </textSegment>
        </text>
        <text name="B_25" minWidowLines="1">
          <textSettings justify="center" spacing="single"/>
          <geometryInfo x="5.50000" y="0.56250" width="0.81250"
           height="0.50000"/>
          <visualSettings linePattern="solid" lineForegroundColor="gray96"/>
          <textSegment>
            <font face="Arial" size="9" bold="yes"/>
            <string>
            <![CDATA[Lane Blockage]]>
            </string>
          </textSegment>
        </text>
        <text name="B_26" minWidowLines="1">
          <textSettings justify="center" spacing="single"/>
          <geometryInfo x="0.00000" y="0.56250" width="0.56250"
           height="0.50000"/>
          <visualSettings linePattern="solid" lineForegroundColor="gray96"/>
          <textSegment>
            <font face="Arial" size="9" bold="yes"/>
            <string>
            <![CDATA[Incident ID]]>
            </string>
          </textSegment>
        </text>
        <text name="B_1" minWidowLines="1">
          <textSettings justify="center" spacing="single"/>
          <geometryInfo x="6.31250" y="0.56250" width="0.75000"
           height="0.50000"/>
          <visualSettings linePattern="solid" lineForegroundColor="gray96"/>
          <textSegment>
            <font face="Arial" size="9" bold="yes"/>
            <string>
            <![CDATA[Accident Type]]>
            </string>
          </textSegment>
        </text>
        <text name="B_3" minWidowLines="1">
          <textSettings justify="center" spacing="single"/>
          <geometryInfo x="7.06250" y="0.56250" width="0.43750"
           height="0.50000"/>
          <visualSettings linePattern="solid" lineForegroundColor="gray96"/>
          <textSegment>
            <font face="Arial" size="9" bold="yes"/>
            <string>
            <![CDATA[Road State]]>
            </string>
          </textSegment>
        </text>
        <text name="B_4" minWidowLines="1">
          <textSettings justify="center" spacing="single"/>
          <geometryInfo x="7.87500" y="0.56250" width="0.50000"
           height="0.50000"/>
          <visualSettings linePattern="solid" lineForegroundColor="gray96"/>
          <textSegment>
            <font face="Arial" size="9" bold="yes"/>
            <string>
            <![CDATA[Serious No]]>
            </string>
          </textSegment>
        </text>
        <text name="B_7" minWidowLines="1">
          <textSettings justify="center" spacing="single"/>
          <geometryInfo x="8.37500" y="0.56250" width="0.37500"
           height="0.50000"/>
          <visualSettings linePattern="solid" lineForegroundColor="gray96"/>
          <textSegment>
            <font face="Arial" size="9" bold="yes"/>
            <string>
            <![CDATA[Slight No]]>
            </string>
          </textSegment>
        </text>
        <text name="B_10" minWidowLines="1">
          <textSettings justify="center" spacing="single"/>
          <geometryInfo x="8.75000" y="0.56250" width="0.56250"
           height="0.50000"/>
          <visualSettings linePattern="solid" lineForegroundColor="gray96"/>
          <textSegment>
            <font face="Arial" size="9" bold="yes"/>
            <string>
            <![CDATA[Damage]]>
            </string>
          </textSegment>
        </text>
        <text name="B_12" minWidowLines="1">
          <textSettings justify="center" spacing="single"/>
          <geometryInfo x="9.31250" y="0.56250" width="0.81250"
           height="0.50000"/>
          <visualSettings linePattern="solid" lineForegroundColor="gray96"/>
          <textSegment>
            <font face="Arial" size="9" bold="yes"/>
            <string>
            <![CDATA[Towed Veh No]]>
            </string>
          </textSegment>
        </text>
        <text name="B_13" minWidowLines="1">
          <textSettings justify="center" spacing="single"/>
          <geometryInfo x="10.12500" y="0.56250" width="0.75000"
           height="0.50000"/>
          <visualSettings linePattern="solid" lineForegroundColor="gray96"/>
          <textSegment>
            <font face="Arial" size="9" bold="yes"/>
            <string>
            <![CDATA[Towing Type Desc]]>
            </string>
          </textSegment>
        </text>
        <text name="B_14" minWidowLines="1">
          <textSettings justify="center" spacing="single"/>
          <geometryInfo x="10.87500" y="0.56250" width="0.62500"
           height="0.50000"/>
          <visualSettings linePattern="solid" lineForegroundColor="gray96"/>
          <textSegment>
            <font face="Arial" size="9" bold="yes"/>
            <string>
            <![CDATA[Veh Cat Desc]]>
            </string>
          </textSegment>
        </text>
        <text name="B_15" minWidowLines="1">
          <textSettings justify="center" spacing="single"/>
          <geometryInfo x="11.50000" y="0.56250" width="0.56250"
           height="0.50000"/>
          <visualSettings linePattern="solid" lineForegroundColor="gray96"/>
          <textSegment>
            <font face="Arial" size="9" bold="yes"/>
            <string>
            <![CDATA[Start
]]>
            </string>
          </textSegment>
          <textSegment>
            <font face="Arial" size="9" bold="yes"/>
            <string>
            <![CDATA[X
]]>
            </string>
          </textSegment>
          <textSegment>
            <font face="Arial" size="9" bold="yes"/>
            <string>
            <![CDATA[Coor]]>
            </string>
          </textSegment>
        </text>
        <text name="B_16" minWidowLines="1">
          <textSettings justify="center" spacing="single"/>
          <geometryInfo x="12.06250" y="0.56250" width="0.56250"
           height="0.50000"/>
          <visualSettings linePattern="solid" lineForegroundColor="gray96"/>
          <textSegment>
            <font face="Arial" size="9" bold="yes"/>
            <string>
            <![CDATA[Start
]]>
            </string>
          </textSegment>
          <textSegment>
            <font face="Arial" size="9" bold="yes"/>
            <string>
            <![CDATA[Y
]]>
            </string>
          </textSegment>
          <textSegment>
            <font face="Arial" size="9" bold="yes"/>
            <string>
            <![CDATA[Coor]]>
            </string>
          </textSegment>
        </text>
      </frame>
      <field name="F_23" source="STARTDATE" minWidowLines="1" spacing="single"
       alignment="start">
        <font face="Arial" size="10"/>
        <geometryInfo x="6.81250" y="0.00000" width="1.25000" height="0.18750"
        />
      </field>
      <field name="F_27" source="ENDDATE" minWidowLines="1" spacing="single"
       alignment="start">
        <font face="Arial" size="10"/>
        <geometryInfo x="6.81250" y="0.18750" width="1.25000" height="0.18750"
        />
      </field>
    </body>
    <margin>
      <text name="B_5" minWidowLines="1">
        <textSettings justify="center" spacing="single"/>
        <geometryInfo x="0.56250" y="0.06250" width="9.87500" height="0.25000"
        />
        <visualSettings fillBackgroundColor="r100g100b88"/>
        <textSegment>
          <font face="Arial" size="12" bold="yes"/>
          <string>
          <![CDATA[LTM OVERALL EMAS ARTERIAL PERFORMANCE REPORT]]>
          </string>
        </textSegment>
      </text>
    </margin>
  </section>
  </layout>
  <programUnits>
    <function name="beforepform">
      <textSource>
      <![CDATA[function BeforePForm return boolean is
begin
  
  return (TRUE);
end;]]>
      </textSource>
    </function>
    <function name="afterpform">
      <textSource>
      <![CDATA[function AfterPForm return boolean is
begin
  
  return (TRUE);
end;]]>
      </textSource>
    </function>
    <function name="beforereport">
      <textSource>
      <![CDATA[function BeforeReport return boolean is
begin
  
  return (TRUE);
end;]]>
      </textSource>
    </function>
  </programUnits>
  <reportPrivate defaultReportType="tabular" versionFlags2="0"
   minFontPoints="0" templateName=""/>
  <reportWebSettings>
  <![CDATA[]]>
  </reportWebSettings>
</report>
</rw:objects>
-->

<html>

<head>
<meta name="GENERATOR" content="Oracle 9i Reports Developer"/>
<title> Your Title </title>



</head>


<body>

<!-- Data Area Generated by Reports Developer -->
<rw:dataArea id="MGDATETIMEGRPFR248">
<table border="1">
<caption> <h2> Accident Records on Expressway and Arterial Roads </h2></caption>
 <!-- Header -->
 <thead>
  <tr>
   <th <rw:id id="HBIRID248" asArray="no"/>> Incident ID </th>
   <th <rw:id id="HBCAMID248" asArray="no"/>> Camera ID </th>
   <th <rw:id id="HBSTARTTIME248" asArray="no"/>> Start Date Time </th>
   <th <rw:id id="HBENDTIME248" asArray="no"/>> End Date Time </th>
   <th <rw:id id="HBROADNAME248" asArray="no"/>> Road Name </th>
   <th <rw:id id="HBDIRDESC248" asArray="no"/>> Direction </th>
   <th <rw:id id="HBDNPOINT248" asArray="no"/>> Dn Point </th>
   <th <rw:id id="HBLANEBLOCKAGE248" asArray="no"/>> Lane Blockage </th>
   <th <rw:id id="HBACCTYPEDESC248" asArray="no"/>> Acc Type </th>
   <th <rw:id id="HBROADSTATE248" asArray="no"/>> Road State </th>
   <th <rw:id id="HBFATALNO248" asArray="no"/>> Fatal No </th>
   <th <rw:id id="HBSERIOUSNO248" asArray="no"/>> Serious No </th>
   <th <rw:id id="HBSLIGHTNO248" asArray="no"/>> Slight No </th>
   <th <rw:id id="HBDAMAGE248" asArray="no"/>> Damage </th>
   <th <rw:id id="HBTOWEDVEHNO248" asArray="no"/>> Towed Veh No </th>
    <th <rw:id id="HBTOWINGTYPEDESC248" asArray="no"/>> Towing Type Desc </th>
   <th <rw:id id="HBVEHCATDESC248" asArray="no"/>> Veh Cat Desc </th>
   <th <rw:id id="HBSTARTXCOOR248" asArray="no"/>> Start X Coor </th>
   <th <rw:id id="HBSTARTYCOOR248" asArray="no"/>> Start Y Coor </th>
   <th <rw:id id="HBCOMMENTS248" asArray="no"/>> Comments </th>
  </tr>
 </thead>
 <!-- Body -->
 <tbody>
  <rw:foreach id="RGDATETIME2481" src="G_DATE_TIME">
   <tr>
    <td <rw:headers id="HFIRID248" src="HBIRID248"/>><rw:field id="FIRID248" src="IR_ID" nullValue="&nbsp;"> F_IR_ID </rw:field></td>
    <td <rw:headers id="HFCAMID248" src="HBCAMID248"/>><rw:field id="FCAMID248" src="CAM_ID" nullValue="&nbsp;"> F_CAM_ID </rw:field></td>
	<td <rw:headers id="HFSTARTTIME248" src="HBSTARTTIME248"/>><rw:field id="FSTARTTIME248" src="START_TIME" nullValue="&nbsp;"> F_START_TIME </rw:field></td>
    <td <rw:headers id="HFENDTIME248" src="HBENDTIME248"/>><rw:field id="FENDTIME248" src="END_TIME" nullValue="&nbsp;"> F_END_TIME </rw:field></td>    
    <td <rw:headers id="HFROADNAME248" src="HBROADNAME248"/>><rw:field id="FROADNAME248" src="ROAD_NAME" nullValue="&nbsp;"> F_ROAD_NAME </rw:field></td>
    <td <rw:headers id="HFDIRDESC248" src="HBDIRDESC248"/>><rw:field id="FDIRDESC248" src="DIR_DESC" nullValue="&nbsp;"> F_DIR_DESC </rw:field></td>
    <td <rw:headers id="HFDNPOINT248" src="HBDNPOINT248"/>><rw:field id="FDNPOINT248" src="DN_POINT" nullValue="&nbsp;"> F_DN_POINT </rw:field></td>
    <td <rw:headers id="HFLANEBLOCKAGE248" src="HBLANEBLOCKAGE248"/>><rw:field id="FLANEBLOCKAGE248" src="LANE_BLOCKAGE" nullValue="&nbsp;"> F_LANE_BLOCKAGE </rw:field></td>
    <td <rw:headers id="HFACCTYPEDESC248" src="HBACCTYPEDESC248"/>><rw:field id="FACCTYPEDESC248" src="ACC_TYPE_DESC" nullValue="&nbsp;"> F_ACC_TYPE_DESC </rw:field></td>
    <td <rw:headers id="HFROADSTATE248" src="HBROADSTATE248"/>><rw:field id="FROADSTATE248" src="ROAD_STATE" nullValue="&nbsp;"> F_ROAD_STATE </rw:field></td>
    <td <rw:headers id="HFFATALNO248" src="HBFATALNO248"/>><rw:field id="FFATALNO248" src="FATAL_NO" nullValue="&nbsp;"> F_FATAL_NO </rw:field></td>
    <td <rw:headers id="HFSERIOUSNO248" src="HBSERIOUSNO248"/>><rw:field id="FSERIOUSNO248" src="SERIOUS_NO" nullValue="&nbsp;"> F_SERIOUS_NO </rw:field></td>
    <td <rw:headers id="HFSLIGHTNO248" src="HBSLIGHTNO248"/>><rw:field id="FSLIGHTNO248" src="SLIGHT_NO" nullValue="&nbsp;"> F_SLIGHT_NO </rw:field></td>
    <td <rw:headers id="HFDAMAGE248" src="HBDAMAGE248"/>><rw:field id="FDAMAGE248" src="DAMAGE" nullValue="&nbsp;"> F_DAMAGE </rw:field></td>
	<td <rw:headers id="HFTOWEDVEHNO248" src="HBTOWEDVEHNO248"/>><rw:field id="FTOWEDVEHNO248" src="TOWED_VEH_NO" nullValue="&nbsp;"> F_TOWED_VEH_NO </rw:field></td>
	<td <rw:headers id="HFTOWINGTYPEDESC248" src="HBTOWINGTYPEDESC248"/>><rw:field id="FTOWINGTYPEDESC248" src="TOWING_TYPE_DESC" nullValue="&nbsp;"> F_TOWING_TYPE_DESC </rw:field></td>
	<td <rw:headers id="HFVEHCATDESC248" src="HBVEHCATDESC248"/>><rw:field id="FVEHCATDESC248" src="VEH_CAT_DESC" nullValue="&nbsp;"> F_VEH_CAT_DESC </rw:field></td>
    <td <rw:headers id="HFSTARTXCOOR248" src="HBSTARTXCOOR248"/>><rw:field id="FSTARTXCOOR248" src="START_X_COOR" nullValue="&nbsp;"> F_START_X_COOR </rw:field></td>
    <td <rw:headers id="HFSTARTYCOOR248" src="HBSTARTYCOOR248"/>><rw:field id="FSTARTYCOOR248" src="START_Y_COOR" nullValue="&nbsp;"> F_START_Y_COOR </rw:field></td>    
	<td <rw:headers id="HFCOMMENTS248" src="HBCOMMENTS248"/>><rw:field id="FCOMMENTS248" src="COMMENTS" nullValue="&nbsp;"> F_COMMENTS </rw:field></td>
   </tr>
  </rw:foreach>
 </tbody>
</table>
</rw:dataArea> <!-- id="MGDATETIMEGRPFR248" -->
<!-- End of Data Area Generated by Reports Developer -->
</body>
</html>

<!--
</rw:report> 
-->
