<%@ taglib uri="/WEB-INF/lib/reports_tld.jar" prefix="rw" %>
<%@ page language="java" import="java.io.*" errorPage="/rwerror.jsp" session="false" %>
<%@ page contentType="application/vnd.ms-excel"%>
<rw:report id="report">
<rw:objects id="objects">
<?xml version="1.0" encoding="WINDOWS-1252" ?>
<report name="EA_Late_Response_Cases" DTDVersion="9.0.2.0.10"
 beforeReportTrigger="beforereport">
  <xmlSettings xmlTag="EA_LATE_RESPONSE_CASES" xmlPrologType="text">
  <![CDATA[<?xml version="1.0" encoding="&Encoding"?>]]>
  </xmlSettings>
  <data>
    <userParameter name="ReportMonth" datatype="character" precision="10"
     defaultWidth="0" defaultHeight="0"/>
    <userParameter name="CorridorName" datatype="character" width="250"
     precision="10" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="startpoint1" datatype="number" precision="10"
     initialValue="0.50" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="endpoint1" datatype="number" precision="10"
     initialValue="4.25" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="startpoint2" datatype="number" precision="10"
     initialValue="4.25" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="endpoint2" datatype="number" precision="10"
     initialValue="6.50" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="startpoint3" datatype="number" precision="10"
     initialValue="6.50" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="endpoint3" datatype="number" precision="10"
     initialValue="8.00" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="startpoint4" datatype="number" precision="10"
     initialValue="8.00" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="endpoint4" datatype="number" precision="10"
     initialValue="12.00" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="startpoint5" datatype="number" precision="10"
     initialValue="12.00" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="endpoint5" datatype="number" precision="10"
     initialValue="16.00" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="Response1" datatype="number" precision="10"
     initialValue="12" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="Clearance1" datatype="number" precision="10"
     initialValue="15" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="Response2" datatype="number" precision="10"
     initialValue="10" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="Clearance2" datatype="number" precision="10"
     initialValue="12" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="Response3" datatype="number" precision="10"
     initialValue="12" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="Clearance3" datatype="number" precision="10"
     initialValue="14" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="Response4" datatype="number" precision="10"
     initialValue="13" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="Clearance4" datatype="number" precision="10"
     initialValue="15" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="Response5" datatype="number" precision="10"
     initialValue="14" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="Clearance5" datatype="number" precision="10"
     initialValue="17" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="XML_HTTPS" datatype="character"
     pluginClass="oracle.reports.plugin.datasource.xmlpds.XMLDataSourceFactory"
     width="255" defaultWidth="0" defaultHeight="0" display="no"/>
    <dataSource name="Q_1">
      <select>
      <![CDATA[SELECT ROWNUM,  row_number() over (partition by SEGMENT order by DATE_TIME) AS SEGROWS, SEGMENT, FROM_POINT, TO_POINT, RSP_LATER_THAN, CLR_LATER_THAN, 
DATE_TIME, IR_ID, ELS_ID, VEH_CAT, CH, DIR, CALLED, ARRIVED, CLEARED, RESPONSE AS RSP01, CLEARANCE AS CLR01, RECOVERY, CAUSE, ACTION, SOURCE, EWAY_NAME 

FROM EA_LATE_RESP
WHERE to_char(date_time,'yyyymm')=:ReportMonth 
AND eway_name=:CorridorName 
AND segment = 1 
ORDER by SEGROWS
]]>
      </select>
      <displayInfo x="0.40625" y="0.24988" width="0.69995" height="0.19995"/>
      <group name="G_ROWNUM">
        <displayInfo x="0.18616" y="0.82483" width="1.34839" height="1.62695"
        />
        <dataItem name="SEGROWS" oracleDatatype="number" columnOrder="51"
         width="22" defaultWidth="90000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Segrows">
          <dataDescriptor
           expression="row_number ( ) over ( partition by SEGMENT order by DATE_TIME )"
           descriptiveExpression="SEGROWS" order="2" oracleDatatype="number"
           width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="SEGMENT" oracleDatatype="number" columnOrder="52"
         width="22" defaultWidth="40000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Segment">
          <dataDescriptor expression="SEGMENT" descriptiveExpression="SEGMENT"
           order="3" oracleDatatype="number" width="22" precision="2"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="FROM_POINT" oracleDatatype="number" columnOrder="53"
         width="22" defaultWidth="60000" defaultHeight="10000" columnFlags="1"
         defaultLabel="From Point">
          <dataDescriptor expression="FROM_POINT"
           descriptiveExpression="FROM_POINT" order="4"
           oracleDatatype="number" width="22" scale="2" precision="4"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="TO_POINT" oracleDatatype="number" columnOrder="54"
         width="22" defaultWidth="60000" defaultHeight="10000" columnFlags="1"
         defaultLabel="To Point">
          <dataDescriptor expression="TO_POINT"
           descriptiveExpression="TO_POINT" order="5" oracleDatatype="number"
           width="22" scale="2" precision="4"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="RSP_LATER_THAN" oracleDatatype="number"
         columnOrder="55" width="22" defaultWidth="40000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Rsp Later Than">
          <dataDescriptor expression="RSP_LATER_THAN"
           descriptiveExpression="RSP_LATER_THAN" order="6"
           oracleDatatype="number" width="22" precision="3"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CLR_LATER_THAN" oracleDatatype="number"
         columnOrder="56" width="22" defaultWidth="40000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Clr Later Than">
          <dataDescriptor expression="CLR_LATER_THAN"
           descriptiveExpression="CLR_LATER_THAN" order="7"
           oracleDatatype="number" width="22" precision="3"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="ROWNUM" oracleDatatype="number" columnOrder="34"
         width="22" defaultWidth="90000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Rownum">
          <dataDescriptor expression="ROWNUM" descriptiveExpression="ROWNUM"
           order="1" oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="DATE_TIME" datatype="date" oracleDatatype="date"
         columnOrder="35" width="9" defaultWidth="90000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Date Time">
          <dataDescriptor expression="DATE_TIME"
           descriptiveExpression="DATE_TIME" order="8" oracleDatatype="date"
           width="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="IR_ID" oracleDatatype="number" columnOrder="36"
         width="22" defaultWidth="110000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Ir Id">
          <dataDescriptor expression="IR_ID" descriptiveExpression="IR_ID"
           order="9" oracleDatatype="number" width="22" precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="ELS_ID" datatype="vchar2" columnOrder="37" width="20"
         defaultWidth="100000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Els Id">
          <dataDescriptor expression="ELS_ID" descriptiveExpression="ELS_ID"
           order="10" width="20"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="VEH_CAT" oracleDatatype="number" columnOrder="38"
         width="22" defaultWidth="30000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Veh Cat">
          <dataDescriptor expression="VEH_CAT" descriptiveExpression="VEH_CAT"
           order="11" oracleDatatype="number" width="22" precision="1"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CH" oracleDatatype="number" columnOrder="39"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Ch">
          <dataDescriptor expression="CH" descriptiveExpression="CH"
           order="12" oracleDatatype="number" width="22" scale="2"
           precision="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="DIR" datatype="vchar2" columnOrder="40" width="20"
         defaultWidth="100000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Dir">
          <dataDescriptor expression="DIR" descriptiveExpression="DIR"
           order="13" width="20"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CALLED" datatype="vchar2" columnOrder="41" width="5"
         defaultWidth="50000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Called">
          <dataDescriptor expression="CALLED" descriptiveExpression="CALLED"
           order="14" width="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="ARRIVED" datatype="vchar2" columnOrder="42" width="5"
         defaultWidth="50000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Arrived">
          <dataDescriptor expression="ARRIVED" descriptiveExpression="ARRIVED"
           order="15" width="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CLEARED" datatype="vchar2" columnOrder="43" width="5"
         defaultWidth="50000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Cleared">
          <dataDescriptor expression="CLEARED" descriptiveExpression="CLEARED"
           order="16" width="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="RSP01" oracleDatatype="number" columnOrder="44"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Response">
          <xmlSettings xmlTag="RESPONSE"/>
          <dataDescriptor expression="RESPONSE" descriptiveExpression="RSP01"
           order="17" oracleDatatype="number" width="22" precision="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CLR01" oracleDatatype="number" columnOrder="45"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Clearance">
          <xmlSettings xmlTag="CLEARANCE"/>
          <dataDescriptor expression="CLEARANCE" descriptiveExpression="CLR01"
           order="18" oracleDatatype="number" width="22" precision="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="RECOVERY" oracleDatatype="number" columnOrder="46"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Recovery">
          <dataDescriptor expression="RECOVERY"
           descriptiveExpression="RECOVERY" order="19" oracleDatatype="number"
           width="22" precision="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CAUSE" datatype="vchar2" columnOrder="47" width="20"
         defaultWidth="100000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Cause">
          <dataDescriptor expression="CAUSE" descriptiveExpression="CAUSE"
           order="20" width="20"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="ACTION" datatype="vchar2" columnOrder="48" width="20"
         defaultWidth="100000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Action">
          <dataDescriptor expression="ACTION" descriptiveExpression="ACTION"
           order="21" width="20"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="SOURCE" datatype="vchar2" columnOrder="49" width="20"
         defaultWidth="100000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Source">
          <dataDescriptor expression="SOURCE" descriptiveExpression="SOURCE"
           order="22" width="20"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="EWAY_NAME" datatype="vchar2" columnOrder="50"
         width="250" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Eway Name">
          <dataDescriptor expression="EWAY_NAME"
           descriptiveExpression="EWAY_NAME" order="23" width="250"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_2">
      <select>
      <![CDATA[SELECT ROWNUM,  row_number() over (partition by SEGMENT order by DATE_TIME) AS SEGROWS, SEGMENT, FROM_POINT, TO_POINT, RSP_LATER_THAN, CLR_LATER_THAN, 
DATE_TIME, IR_ID, ELS_ID, VEH_CAT, CH, DIR, CALLED, ARRIVED, CLEARED, RESPONSE AS RSP02, CLEARANCE AS CLR02, RECOVERY, CAUSE, ACTION, SOURCE, EWAY_NAME 

FROM EA_LATE_RESP
WHERE to_char(date_time,'yyyymm')=:ReportMonth
AND eway_name=:CorridorName 
AND segment = 2
ORDER by SEGROWS
]]>
      </select>
      <displayInfo x="2.28125" y="0.19800" width="0.69995" height="0.19995"/>
      <group name="G_ROWNUM1">
        <displayInfo x="1.89453" y="0.81458" width="1.68176" height="1.62695"
        />
        <dataItem name="ROWNUM1" oracleDatatype="number" columnOrder="57"
         width="22" defaultWidth="90000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Rownum1">
          <dataDescriptor expression="ROWNUM" descriptiveExpression="ROWNUM"
           order="1" oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="SEGROWS1" oracleDatatype="number" columnOrder="58"
         width="22" defaultWidth="90000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Segrows1">
          <dataDescriptor
           expression="row_number ( ) over ( partition by SEGMENT order by DATE_TIME )"
           descriptiveExpression="SEGROWS" order="2" oracleDatatype="number"
           width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="SEGMENT1" oracleDatatype="number" columnOrder="59"
         width="22" defaultWidth="40000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Segment1">
          <dataDescriptor expression="SEGMENT" descriptiveExpression="SEGMENT"
           order="3" oracleDatatype="number" width="22" precision="2"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="FROM_POINT1" oracleDatatype="number" columnOrder="60"
         width="22" defaultWidth="60000" defaultHeight="10000" columnFlags="1"
         defaultLabel="From Point1">
          <dataDescriptor expression="FROM_POINT"
           descriptiveExpression="FROM_POINT" order="4"
           oracleDatatype="number" width="22" scale="2" precision="4"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="TO_POINT1" oracleDatatype="number" columnOrder="61"
         width="22" defaultWidth="60000" defaultHeight="10000" columnFlags="1"
         defaultLabel="To Point1">
          <dataDescriptor expression="TO_POINT"
           descriptiveExpression="TO_POINT" order="5" oracleDatatype="number"
           width="22" scale="2" precision="4"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="RSP_LATER_THAN1" oracleDatatype="number"
         columnOrder="62" width="22" defaultWidth="40000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Rsp Later Than1">
          <dataDescriptor expression="RSP_LATER_THAN"
           descriptiveExpression="RSP_LATER_THAN" order="6"
           oracleDatatype="number" width="22" precision="3"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CLR_LATER_THAN1" oracleDatatype="number"
         columnOrder="63" width="22" defaultWidth="40000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Clr Later Than1">
          <dataDescriptor expression="CLR_LATER_THAN"
           descriptiveExpression="CLR_LATER_THAN" order="7"
           oracleDatatype="number" width="22" precision="3"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="DATE_TIME1" datatype="date" oracleDatatype="date"
         columnOrder="64" width="9" defaultWidth="90000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Date Time1">
          <dataDescriptor expression="DATE_TIME"
           descriptiveExpression="DATE_TIME" order="8" oracleDatatype="date"
           width="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="IR_ID1" oracleDatatype="number" columnOrder="65"
         width="22" defaultWidth="110000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Ir Id1">
          <dataDescriptor expression="IR_ID" descriptiveExpression="IR_ID"
           order="9" oracleDatatype="number" width="22" precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="ELS_ID1" datatype="vchar2" columnOrder="66" width="20"
         defaultWidth="100000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Els Id1">
          <dataDescriptor expression="ELS_ID" descriptiveExpression="ELS_ID"
           order="10" width="20"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="VEH_CAT1" oracleDatatype="number" columnOrder="67"
         width="22" defaultWidth="30000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Veh Cat1">
          <dataDescriptor expression="VEH_CAT" descriptiveExpression="VEH_CAT"
           order="11" oracleDatatype="number" width="22" precision="1"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CH1" oracleDatatype="number" columnOrder="68"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Ch1">
          <dataDescriptor expression="CH" descriptiveExpression="CH"
           order="12" oracleDatatype="number" width="22" scale="2"
           precision="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="DIR1" datatype="vchar2" columnOrder="69" width="20"
         defaultWidth="100000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Dir1">
          <dataDescriptor expression="DIR" descriptiveExpression="DIR"
           order="13" width="20"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CALLED1" datatype="vchar2" columnOrder="70" width="5"
         defaultWidth="50000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Called1">
          <dataDescriptor expression="CALLED" descriptiveExpression="CALLED"
           order="14" width="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="ARRIVED1" datatype="vchar2" columnOrder="71" width="5"
         defaultWidth="50000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Arrived1">
          <dataDescriptor expression="ARRIVED" descriptiveExpression="ARRIVED"
           order="15" width="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CLEARED1" datatype="vchar2" columnOrder="72" width="5"
         defaultWidth="50000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Cleared1">
          <dataDescriptor expression="CLEARED" descriptiveExpression="CLEARED"
           order="16" width="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="RSP02" oracleDatatype="number" columnOrder="73"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Response6">
          <xmlSettings xmlTag="RESPONSE6"/>
          <dataDescriptor expression="RESPONSE" descriptiveExpression="RSP02"
           order="17" oracleDatatype="number" width="22" precision="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CLR02" oracleDatatype="number" columnOrder="74"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Clearance6">
          <xmlSettings xmlTag="CLEARANCE6"/>
          <dataDescriptor expression="CLEARANCE" descriptiveExpression="CLR02"
           order="18" oracleDatatype="number" width="22" precision="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="RECOVERY1" oracleDatatype="number" columnOrder="75"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Recovery1">
          <dataDescriptor expression="RECOVERY"
           descriptiveExpression="RECOVERY" order="19" oracleDatatype="number"
           width="22" precision="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CAUSE1" datatype="vchar2" columnOrder="76" width="20"
         defaultWidth="100000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Cause1">
          <dataDescriptor expression="CAUSE" descriptiveExpression="CAUSE"
           order="20" width="20"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="ACTION1" datatype="vchar2" columnOrder="77" width="20"
         defaultWidth="100000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Action1">
          <dataDescriptor expression="ACTION" descriptiveExpression="ACTION"
           order="21" width="20"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="SOURCE1" datatype="vchar2" columnOrder="78" width="20"
         defaultWidth="100000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Source1">
          <dataDescriptor expression="SOURCE" descriptiveExpression="SOURCE"
           order="22" width="20"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="EWAY_NAME1" datatype="vchar2" columnOrder="79"
         width="250" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Eway Name1">
          <dataDescriptor expression="EWAY_NAME"
           descriptiveExpression="EWAY_NAME" order="23" width="250"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_3">
      <select>
      <![CDATA[SELECT ROWNUM,  row_number() over (partition by SEGMENT order by DATE_TIME) AS SEGROWS, SEGMENT, FROM_POINT, TO_POINT, RSP_LATER_THAN, CLR_LATER_THAN, 
DATE_TIME, IR_ID, ELS_ID, VEH_CAT, CH, DIR, CALLED, ARRIVED, CLEARED, RESPONSE AS RSP03, CLEARANCE AS CLR03, RECOVERY, CAUSE, ACTION, SOURCE, EWAY_NAME 

FROM EA_LATE_RESP
WHERE to_char(date_time,'yyyymm')=:ReportMonth 
AND eway_name=:CorridorName 
AND segment = 3 
ORDER by SEGROWS
]]>
      </select>
      <displayInfo x="4.30212" y="0.19788" width="0.69995" height="0.19995"/>
      <group name="G_ROWNUM2">
        <displayInfo x="3.94678" y="0.83521" width="1.62610" height="1.62695"
        />
        <dataItem name="ROWNUM2" oracleDatatype="number" columnOrder="80"
         width="22" defaultWidth="90000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Rownum2">
          <dataDescriptor expression="ROWNUM" descriptiveExpression="ROWNUM"
           order="1" oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="SEGROWS2" oracleDatatype="number" columnOrder="81"
         width="22" defaultWidth="90000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Segrows2">
          <dataDescriptor
           expression="row_number ( ) over ( partition by SEGMENT order by DATE_TIME )"
           descriptiveExpression="SEGROWS" order="2" oracleDatatype="number"
           width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="SEGMENT2" oracleDatatype="number" columnOrder="82"
         width="22" defaultWidth="40000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Segment2">
          <dataDescriptor expression="SEGMENT" descriptiveExpression="SEGMENT"
           order="3" oracleDatatype="number" width="22" precision="2"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="FROM_POINT2" oracleDatatype="number" columnOrder="83"
         width="22" defaultWidth="60000" defaultHeight="10000" columnFlags="1"
         defaultLabel="From Point2">
          <dataDescriptor expression="FROM_POINT"
           descriptiveExpression="FROM_POINT" order="4"
           oracleDatatype="number" width="22" scale="2" precision="4"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="TO_POINT2" oracleDatatype="number" columnOrder="84"
         width="22" defaultWidth="60000" defaultHeight="10000" columnFlags="1"
         defaultLabel="To Point2">
          <dataDescriptor expression="TO_POINT"
           descriptiveExpression="TO_POINT" order="5" oracleDatatype="number"
           width="22" scale="2" precision="4"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="RSP_LATER_THAN2" oracleDatatype="number"
         columnOrder="85" width="22" defaultWidth="40000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Rsp Later Than2">
          <dataDescriptor expression="RSP_LATER_THAN"
           descriptiveExpression="RSP_LATER_THAN" order="6"
           oracleDatatype="number" width="22" precision="3"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CLR_LATER_THAN2" oracleDatatype="number"
         columnOrder="86" width="22" defaultWidth="40000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Clr Later Than2">
          <dataDescriptor expression="CLR_LATER_THAN"
           descriptiveExpression="CLR_LATER_THAN" order="7"
           oracleDatatype="number" width="22" precision="3"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="DATE_TIME2" datatype="date" oracleDatatype="date"
         columnOrder="87" width="9" defaultWidth="90000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Date Time2">
          <dataDescriptor expression="DATE_TIME"
           descriptiveExpression="DATE_TIME" order="8" oracleDatatype="date"
           width="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="IR_ID2" oracleDatatype="number" columnOrder="88"
         width="22" defaultWidth="110000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Ir Id2">
          <dataDescriptor expression="IR_ID" descriptiveExpression="IR_ID"
           order="9" oracleDatatype="number" width="22" precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="ELS_ID2" datatype="vchar2" columnOrder="89" width="20"
         defaultWidth="100000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Els Id2">
          <dataDescriptor expression="ELS_ID" descriptiveExpression="ELS_ID"
           order="10" width="20"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="VEH_CAT2" oracleDatatype="number" columnOrder="90"
         width="22" defaultWidth="30000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Veh Cat2">
          <dataDescriptor expression="VEH_CAT" descriptiveExpression="VEH_CAT"
           order="11" oracleDatatype="number" width="22" precision="1"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CH2" oracleDatatype="number" columnOrder="91"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Ch2">
          <dataDescriptor expression="CH" descriptiveExpression="CH"
           order="12" oracleDatatype="number" width="22" scale="2"
           precision="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="DIR2" datatype="vchar2" columnOrder="92" width="20"
         defaultWidth="100000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Dir2">
          <dataDescriptor expression="DIR" descriptiveExpression="DIR"
           order="13" width="20"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CALLED2" datatype="vchar2" columnOrder="93" width="5"
         defaultWidth="50000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Called2">
          <dataDescriptor expression="CALLED" descriptiveExpression="CALLED"
           order="14" width="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="ARRIVED2" datatype="vchar2" columnOrder="94" width="5"
         defaultWidth="50000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Arrived2">
          <dataDescriptor expression="ARRIVED" descriptiveExpression="ARRIVED"
           order="15" width="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CLEARED2" datatype="vchar2" columnOrder="95" width="5"
         defaultWidth="50000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Cleared2">
          <dataDescriptor expression="CLEARED" descriptiveExpression="CLEARED"
           order="16" width="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="RSP03" oracleDatatype="number" columnOrder="96"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Response7">
          <xmlSettings xmlTag="RESPONSE7"/>
          <dataDescriptor expression="RESPONSE" descriptiveExpression="RSP03"
           order="17" oracleDatatype="number" width="22" precision="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CLR03" oracleDatatype="number" columnOrder="97"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Clearance7">
          <xmlSettings xmlTag="CLEARANCE7"/>
          <dataDescriptor expression="CLEARANCE" descriptiveExpression="CLR03"
           order="18" oracleDatatype="number" width="22" precision="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="RECOVERY2" oracleDatatype="number" columnOrder="98"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Recovery2">
          <dataDescriptor expression="RECOVERY"
           descriptiveExpression="RECOVERY" order="19" oracleDatatype="number"
           width="22" precision="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CAUSE2" datatype="vchar2" columnOrder="99" width="20"
         defaultWidth="100000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Cause2">
          <dataDescriptor expression="CAUSE" descriptiveExpression="CAUSE"
           order="20" width="20"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="ACTION2" datatype="vchar2" columnOrder="100"
         width="20" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Action2">
          <dataDescriptor expression="ACTION" descriptiveExpression="ACTION"
           order="21" width="20"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="SOURCE2" datatype="vchar2" columnOrder="101"
         width="20" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Source2">
          <dataDescriptor expression="SOURCE" descriptiveExpression="SOURCE"
           order="22" width="20"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="EWAY_NAME2" datatype="vchar2" columnOrder="102"
         width="250" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Eway Name2">
          <dataDescriptor expression="EWAY_NAME"
           descriptiveExpression="EWAY_NAME" order="23" width="250"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_4">
      <select>
      <![CDATA[SELECT ROWNUM,  row_number() over (partition by SEGMENT order by DATE_TIME) AS SEGROWS, SEGMENT, FROM_POINT, TO_POINT, RSP_LATER_THAN, CLR_LATER_THAN, 
DATE_TIME, IR_ID, ELS_ID, VEH_CAT, CH, DIR, CALLED, ARRIVED, CLEARED, RESPONSE AS RSP04, CLEARANCE AS CLR04, RECOVERY, CAUSE, ACTION, SOURCE, EWAY_NAME 

FROM EA_LATE_RESP
WHERE to_char(date_time,'yyyymm')=:ReportMonth 
AND eway_name=:CorridorName 
AND segment = 4 
ORDER by SEGROWS
]]>
      </select>
      <displayInfo x="5.88538" y="0.20837" width="0.69995" height="0.19995"/>
      <group name="G_ROWNUM3">
        <displayInfo x="5.92578" y="0.81458" width="1.68176" height="1.62695"
        />
        <dataItem name="ROWNUM3" oracleDatatype="number" columnOrder="103"
         width="22" defaultWidth="90000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Rownum3">
          <dataDescriptor expression="ROWNUM" descriptiveExpression="ROWNUM"
           order="1" oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="SEGROWS3" oracleDatatype="number" columnOrder="104"
         width="22" defaultWidth="90000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Segrows3">
          <dataDescriptor
           expression="row_number ( ) over ( partition by SEGMENT order by DATE_TIME )"
           descriptiveExpression="SEGROWS" order="2" oracleDatatype="number"
           width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="SEGMENT3" oracleDatatype="number" columnOrder="105"
         width="22" defaultWidth="40000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Segment3">
          <dataDescriptor expression="SEGMENT" descriptiveExpression="SEGMENT"
           order="3" oracleDatatype="number" width="22" precision="2"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="FROM_POINT3" oracleDatatype="number" columnOrder="106"
         width="22" defaultWidth="60000" defaultHeight="10000" columnFlags="1"
         defaultLabel="From Point3">
          <dataDescriptor expression="FROM_POINT"
           descriptiveExpression="FROM_POINT" order="4"
           oracleDatatype="number" width="22" scale="2" precision="4"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="TO_POINT3" oracleDatatype="number" columnOrder="107"
         width="22" defaultWidth="60000" defaultHeight="10000" columnFlags="1"
         defaultLabel="To Point3">
          <dataDescriptor expression="TO_POINT"
           descriptiveExpression="TO_POINT" order="5" oracleDatatype="number"
           width="22" scale="2" precision="4"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="RSP_LATER_THAN3" oracleDatatype="number"
         columnOrder="108" width="22" defaultWidth="40000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Rsp Later Than3">
          <dataDescriptor expression="RSP_LATER_THAN"
           descriptiveExpression="RSP_LATER_THAN" order="6"
           oracleDatatype="number" width="22" precision="3"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CLR_LATER_THAN3" oracleDatatype="number"
         columnOrder="109" width="22" defaultWidth="40000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Clr Later Than3">
          <dataDescriptor expression="CLR_LATER_THAN"
           descriptiveExpression="CLR_LATER_THAN" order="7"
           oracleDatatype="number" width="22" precision="3"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="DATE_TIME3" datatype="date" oracleDatatype="date"
         columnOrder="110" width="9" defaultWidth="90000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Date Time3">
          <dataDescriptor expression="DATE_TIME"
           descriptiveExpression="DATE_TIME" order="8" oracleDatatype="date"
           width="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="IR_ID3" oracleDatatype="number" columnOrder="111"
         width="22" defaultWidth="110000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Ir Id3">
          <dataDescriptor expression="IR_ID" descriptiveExpression="IR_ID"
           order="9" oracleDatatype="number" width="22" precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="ELS_ID3" datatype="vchar2" columnOrder="112"
         width="20" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Els Id3">
          <dataDescriptor expression="ELS_ID" descriptiveExpression="ELS_ID"
           order="10" width="20"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="VEH_CAT3" oracleDatatype="number" columnOrder="113"
         width="22" defaultWidth="30000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Veh Cat3">
          <dataDescriptor expression="VEH_CAT" descriptiveExpression="VEH_CAT"
           order="11" oracleDatatype="number" width="22" precision="1"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CH3" oracleDatatype="number" columnOrder="114"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Ch3">
          <dataDescriptor expression="CH" descriptiveExpression="CH"
           order="12" oracleDatatype="number" width="22" scale="2"
           precision="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="DIR3" datatype="vchar2" columnOrder="115" width="20"
         defaultWidth="100000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Dir3">
          <dataDescriptor expression="DIR" descriptiveExpression="DIR"
           order="13" width="20"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CALLED3" datatype="vchar2" columnOrder="116" width="5"
         defaultWidth="50000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Called3">
          <dataDescriptor expression="CALLED" descriptiveExpression="CALLED"
           order="14" width="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="ARRIVED3" datatype="vchar2" columnOrder="117"
         width="5" defaultWidth="50000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Arrived3">
          <dataDescriptor expression="ARRIVED" descriptiveExpression="ARRIVED"
           order="15" width="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CLEARED3" datatype="vchar2" columnOrder="118"
         width="5" defaultWidth="50000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Cleared3">
          <dataDescriptor expression="CLEARED" descriptiveExpression="CLEARED"
           order="16" width="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="RSP04" oracleDatatype="number" columnOrder="119"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Response8">
          <xmlSettings xmlTag="RESPONSE8"/>
          <dataDescriptor expression="RESPONSE" descriptiveExpression="RSP04"
           order="17" oracleDatatype="number" width="22" precision="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CLR04" oracleDatatype="number" columnOrder="120"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Clearance8">
          <xmlSettings xmlTag="CLEARANCE8"/>
          <dataDescriptor expression="CLEARANCE" descriptiveExpression="CLR04"
           order="18" oracleDatatype="number" width="22" precision="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="RECOVERY3" oracleDatatype="number" columnOrder="121"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Recovery3">
          <dataDescriptor expression="RECOVERY"
           descriptiveExpression="RECOVERY" order="19" oracleDatatype="number"
           width="22" precision="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CAUSE3" datatype="vchar2" columnOrder="122" width="20"
         defaultWidth="100000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Cause3">
          <dataDescriptor expression="CAUSE" descriptiveExpression="CAUSE"
           order="20" width="20"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="ACTION3" datatype="vchar2" columnOrder="123"
         width="20" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Action3">
          <dataDescriptor expression="ACTION" descriptiveExpression="ACTION"
           order="21" width="20"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="SOURCE3" datatype="vchar2" columnOrder="124"
         width="20" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Source3">
          <dataDescriptor expression="SOURCE" descriptiveExpression="SOURCE"
           order="22" width="20"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="EWAY_NAME3" datatype="vchar2" columnOrder="125"
         width="250" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Eway Name3">
          <dataDescriptor expression="EWAY_NAME"
           descriptiveExpression="EWAY_NAME" order="23" width="250"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_5">
      <select>
      <![CDATA[SELECT ROWNUM,  row_number() over (partition by SEGMENT order by DATE_TIME) AS SEGROWS, SEGMENT, FROM_POINT, TO_POINT, RSP_LATER_THAN, CLR_LATER_THAN, 
DATE_TIME, IR_ID, ELS_ID, VEH_CAT, CH, DIR, CALLED, ARRIVED, CLEARED, RESPONSE AS RSP05, CLEARANCE AS CLR05, RECOVERY, CAUSE, ACTION, SOURCE, EWAY_NAME 

FROM EA_LATE_RESP
WHERE to_char(date_time,'yyyymm')=:ReportMonth 
AND eway_name=:CorridorName 
AND segment = 5  
ORDER by SEGROWS
]]>
      </select>
      <displayInfo x="0.70825" y="2.62500" width="0.69995" height="0.19995"/>
      <group name="G_ROWNUM4">
        <displayInfo x="0.29041" y="3.25195" width="1.68176" height="1.62695"
        />
        <dataItem name="ROWNUM4" oracleDatatype="number" columnOrder="126"
         width="22" defaultWidth="90000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Rownum4">
          <dataDescriptor expression="ROWNUM" descriptiveExpression="ROWNUM"
           order="1" oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="SEGROWS4" oracleDatatype="number" columnOrder="127"
         width="22" defaultWidth="90000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Segrows4">
          <dataDescriptor
           expression="row_number ( ) over ( partition by SEGMENT order by DATE_TIME )"
           descriptiveExpression="SEGROWS" order="2" oracleDatatype="number"
           width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="SEGMENT4" oracleDatatype="number" columnOrder="128"
         width="22" defaultWidth="40000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Segment4">
          <dataDescriptor expression="SEGMENT" descriptiveExpression="SEGMENT"
           order="3" oracleDatatype="number" width="22" precision="2"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="FROM_POINT4" oracleDatatype="number" columnOrder="129"
         width="22" defaultWidth="60000" defaultHeight="10000" columnFlags="1"
         defaultLabel="From Point4">
          <dataDescriptor expression="FROM_POINT"
           descriptiveExpression="FROM_POINT" order="4"
           oracleDatatype="number" width="22" scale="2" precision="4"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="TO_POINT4" oracleDatatype="number" columnOrder="130"
         width="22" defaultWidth="60000" defaultHeight="10000" columnFlags="1"
         defaultLabel="To Point4">
          <dataDescriptor expression="TO_POINT"
           descriptiveExpression="TO_POINT" order="5" oracleDatatype="number"
           width="22" scale="2" precision="4"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="RSP_LATER_THAN4" oracleDatatype="number"
         columnOrder="131" width="22" defaultWidth="40000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Rsp Later Than4">
          <dataDescriptor expression="RSP_LATER_THAN"
           descriptiveExpression="RSP_LATER_THAN" order="6"
           oracleDatatype="number" width="22" precision="3"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CLR_LATER_THAN4" oracleDatatype="number"
         columnOrder="132" width="22" defaultWidth="40000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Clr Later Than4">
          <dataDescriptor expression="CLR_LATER_THAN"
           descriptiveExpression="CLR_LATER_THAN" order="7"
           oracleDatatype="number" width="22" precision="3"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="DATE_TIME4" datatype="date" oracleDatatype="date"
         columnOrder="133" width="9" defaultWidth="90000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Date Time4">
          <dataDescriptor expression="DATE_TIME"
           descriptiveExpression="DATE_TIME" order="8" oracleDatatype="date"
           width="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="IR_ID4" oracleDatatype="number" columnOrder="134"
         width="22" defaultWidth="110000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Ir Id4">
          <dataDescriptor expression="IR_ID" descriptiveExpression="IR_ID"
           order="9" oracleDatatype="number" width="22" precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="ELS_ID4" datatype="vchar2" columnOrder="135"
         width="20" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Els Id4">
          <dataDescriptor expression="ELS_ID" descriptiveExpression="ELS_ID"
           order="10" width="20"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="VEH_CAT4" oracleDatatype="number" columnOrder="136"
         width="22" defaultWidth="30000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Veh Cat4">
          <dataDescriptor expression="VEH_CAT" descriptiveExpression="VEH_CAT"
           order="11" oracleDatatype="number" width="22" precision="1"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CH4" oracleDatatype="number" columnOrder="137"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Ch4">
          <dataDescriptor expression="CH" descriptiveExpression="CH"
           order="12" oracleDatatype="number" width="22" scale="2"
           precision="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="DIR4" datatype="vchar2" columnOrder="138" width="20"
         defaultWidth="100000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Dir4">
          <dataDescriptor expression="DIR" descriptiveExpression="DIR"
           order="13" width="20"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CALLED4" datatype="vchar2" columnOrder="139" width="5"
         defaultWidth="50000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Called4">
          <dataDescriptor expression="CALLED" descriptiveExpression="CALLED"
           order="14" width="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="ARRIVED4" datatype="vchar2" columnOrder="140"
         width="5" defaultWidth="50000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Arrived4">
          <dataDescriptor expression="ARRIVED" descriptiveExpression="ARRIVED"
           order="15" width="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CLEARED4" datatype="vchar2" columnOrder="141"
         width="5" defaultWidth="50000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Cleared4">
          <dataDescriptor expression="CLEARED" descriptiveExpression="CLEARED"
           order="16" width="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="RSP05" oracleDatatype="number" columnOrder="142"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Response9">
          <xmlSettings xmlTag="RESPONSE9"/>
          <dataDescriptor expression="RESPONSE" descriptiveExpression="RSP05"
           order="17" oracleDatatype="number" width="22" precision="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CLR05" oracleDatatype="number" columnOrder="143"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Clearance9">
          <xmlSettings xmlTag="CLEARANCE9"/>
          <dataDescriptor expression="CLEARANCE" descriptiveExpression="CLR05"
           order="18" oracleDatatype="number" width="22" precision="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="RECOVERY4" oracleDatatype="number" columnOrder="144"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Recovery4">
          <dataDescriptor expression="RECOVERY"
           descriptiveExpression="RECOVERY" order="19" oracleDatatype="number"
           width="22" precision="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CAUSE4" datatype="vchar2" columnOrder="145" width="20"
         defaultWidth="100000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Cause4">
          <dataDescriptor expression="CAUSE" descriptiveExpression="CAUSE"
           order="20" width="20"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="ACTION4" datatype="vchar2" columnOrder="146"
         width="20" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Action4">
          <dataDescriptor expression="ACTION" descriptiveExpression="ACTION"
           order="21" width="20"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="SOURCE4" datatype="vchar2" columnOrder="147"
         width="20" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Source4">
          <dataDescriptor expression="SOURCE" descriptiveExpression="SOURCE"
           order="22" width="20"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="EWAY_NAME4" datatype="vchar2" columnOrder="148"
         width="250" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Eway Name4">
          <dataDescriptor expression="EWAY_NAME"
           descriptiveExpression="EWAY_NAME" order="23" width="250"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
    </dataSource>
  </data>
  <programUnits>
    <function name="beforereport">
      <textSource>
      <![CDATA[function BeforeReport return boolean is
begin
    	    SP_EA_LATE_RESP(:startpoint1, :endpoint1, :startpoint2, :endpoint2, :startpoint3, :endpoint3,
:startpoint4, :endpoint4, :startpoint5, :endpoint5, :Response1, :Clearance1, 
:Response2, :Clearance2, :Response3, :Clearance3, :Response4, :Clearance4, 
:Response5, :Clearance5, :CorridorName, :ReportMonth);
  return (TRUE);
end;]]>
      </textSource>
    </function>
  </programUnits>
  <reportPrivate versionFlags2="0" templateName="rwbeige"/>
  <reportWebSettings>
  <![CDATA[]]>
  </reportWebSettings>
</report>
</rw:objects>
<HTML>
<HEAD>
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<TITLE>EMAS Arterial Late Response Cases</TITLE>
</HEAD>
<BODY>
<H1><CENTER><Font size=5>EMAS Arterial Late Response Cases</Font></CENTER></H1>
<!-- The following table was generated by the Internet Assistant Wizard for Microsoft Excel. -->
<!-- ------------------------- -->
<!-- START OF CONVERTED OUTPUT -->
<!-- ------------------------- -->

<!-- ---------- SEGMENT 1 -->

<TABLE>
<TR>
<TD WIDTH="125" ALIGN="left"><FONT FACE="Arial"><B>Segment 1</B>&nbsp;</FONT></TD>
<TD WIDTH="100" ALIGN="right"><FONT FACE="Arial"><B>From (km)</B>&nbsp;</FONT></TD>
<TD WIDTH="75" ALIGN="left"><FONT FACE="Arial"><B><rw:field id="startpoint1" src="startpoint1"> &Field </rw:field></B></FONT></TD>
<TD WIDTH="100" ALIGN="right"><FONT FACE="Arial"><B>To (km)</B>&nbsp;</FONT></TD>
<TD WIDTH="75" ALIGN="left"><FONT FACE="Arial"><B><rw:field id="endpoint1" src="endpoint1"> &Field </rw:field></B></FONT></TD>
<TD WIDTH="200" ALIGN="right"><FONT FACE="Arial"><B>Response (mins)</B>&nbsp;</FONT></TD>
<TD WIDTH="50" ALIGN="left"><FONT FACE="Arial"><B><rw:field id="Response_1" src="Response1"> &Field </rw:field></B></FONT></TD>
<TD WIDTH="200" ALIGN="right"><FONT FACE="Arial"><B>Clearance (mins)</B>&nbsp;</FONT></TD>
<TD WIDTH="50" ALIGN="left"><FONT FACE="Arial"><B><rw:field id="Clearance_1" src="Clearance1"> &Field </rw:field></B></FONT></TD>
</TR>

<TR>
<Table border>

<TR VALIGN="middle">
<TD rowspan=2 ALIGN="center"><FONT FACE="Arial"><B>S/N</B></FONT></TD>
<TD rowspan=2 ALIGN="center"><FONT FACE="Arial"><B>Date</B></FONT></TD>
<TD rowspan=2 ALIGN="center"><FONT FACE="Arial"><B>IR</B></FONT></TD>
<TD rowspan=2 ALIGN="center"><FONT FACE="Arial"><B>ELS_ID</B></FONT></TD>
<TD rowspan=2 ALIGN="center"><FONT FACE="Arial"><B>Vehicle Category</B></FONT></TD>

<TD ALIGN="center" COLSPAN=3><FONT FACE="Arial"><B>Loc</B></FONT></TD>
<TD ALIGN="center" COLSPAN=6><FONT FACE="Arial"><B>Time EMAS TC</B></FONT></TD>
<TD rowspan=2 ALIGN="center"><FONT FACE="Arial"><B>Cause</B></FONT></TD>
<TD rowspan=2 ALIGN="center"><FONT FACE="Arial"><B>Action</B></FONT></TD>
<TD rowspan=2 ALIGN="center"><FONT FACE="Arial"><B>Source of Info</B></FONT></TD>
<!--TD ALIGN="right"><FONT FACE="Arial"><B>&nbsp;</B></FONT></TD-->
<!--TD ALIGN="right"><FONT FACE="Arial"><B>&nbsp;</B></FONT></TD-->
<!--TD ALIGN="right"><FONT FACE="Arial"><B>&nbsp;</B></FONT></TD-->
</TR>
<TR VALIGN="middle">
<TD ALIGN="center"><FONT FACE="Arial"><B>EMAS Arterial</B></FONT></TD>
<TD ALIGN="center"><FONT FACE="Arial"><B>CH</B></FONT></TD>
<TD ALIGN="center"><FONT FACE="Arial"><B>Dir</B></FONT></TD>
<TD ALIGN="center"><FONT FACE="Arial"><B>Called</B></FONT></TD>
<TD ALIGN="center"><FONT FACE="Arial"><B>Arrived</B></FONT></TD>
<TD ALIGN="center"><FONT FACE="Arial"><B>Cleared</B></FONT></TD>
<TD ALIGN="center"><FONT FACE="Arial"><B>Response</B></FONT></TD>
<TD ALIGN="center"><FONT FACE="Arial"><B>Clearance</B></FONT></TD>
<TD ALIGN="center"><FONT FACE="Arial"><B>Recovery</B></FONT></TD>
<!--TD ALIGN="center"><FONT FACE="Arial"><B>Cause</B></FONT></TD-->
<!--TD ALIGN="center"><FONT FACE="Arial"><B>Action</B></FONT></TD-->
<!--TD ALIGN="center"><FONT FACE="Arial"><B>Source of Info</B></FONT></TD-->
</TR>

<rw:foreach id="Rownum" src="G_Rownum">

<TR ALIGN="center">
<TD VALIGN="middle"><FONT FACE="Arial"><rw:field id="S/N" src="Rownum"> &Field </rw:field></FONT></TD>
<TD VALIGN="middle"><FONT FACE="Arial" ><rw:field id="date1" src="date_time"> &Field </rw:field></FONT></TD>
<TD VALIGN="middle"><FONT FACE="Arial"><rw:field id="IR" src="IR_ID"> &Field </rw:field></FONT></TD>
<TD VALIGN="middle"><FONT FACE="Arial"><rw:field id="ELS" src="ELS_ID"> &Field </rw:field></FONT></TD>
<TD VALIGN="middle"><FONT FACE="Arial"><rw:field id="Vehcat" src="Veh_cat"> &Field </rw:field></FONT></TD>
<TD VALIGN="middle"><FONT FACE="Arial"><rw:field id="eway" src="eway_name"> &Field </rw:field></FONT></TD>
<TD VALIGN="middle"><FONT FACE="Arial"><rw:field id="CH" src="CH"> &Field </rw:field></FONT></TD>
<TD VALIGN="middle"><FONT FACE="Arial"><rw:field id="Dir" src="Dir"> &Field </rw:field></FONT></TD>
<TD VALIGN="middle" STYLE="vnd.ms-excel.numberformat:@"><FONT FACE="Arial"><rw:field id="Called" src="Called"> &Field </rw:field></FONT></TD>
<TD VALIGN="middle" STYLE="vnd.ms-excel.numberformat:@"><FONT FACE="Arial"><rw:field id="Arrived" src="Arrived"> &Field </rw:field></FONT></TD>
<TD VALIGN="middle" STYLE="vnd.ms-excel.numberformat:@"><FONT FACE="Arial"><rw:field id="Cleared" src="Cleared"> &Field </rw:field></FONT></TD>
<TD VALIGN="middle"><FONT FACE="Arial"><rw:field id="Response01" src="RSP01"> &Field </rw:field></FONT></TD>
<TD VALIGN="middle"><FONT FACE="Arial"><rw:field id="Clearance01" src="CLR01"> &Field </rw:field></FONT></TD>
<TD VALIGN="middle"><FONT FACE="Arial"><rw:field id="Recovery" src="Recovery"> &Field </rw:field></FONT></TD>
<TD VALIGN="middle"><FONT FACE="Arial"><rw:field id="cause" src="cause"> &Field </rw:field></FONT></TD>
<TD VALIGN="middle"><FONT FACE="Arial"><rw:field id="Action" src="action"> &Field </rw:field></FONT></TD>
<TD VALIGN="middle"><FONT FACE="Arial"><rw:field id="Source" src="Source"> &Field </rw:field></FONT></TD>
</TR>

</rw:foreach>
</Table> </TR></TABLE> <BR /><BR /> 


<!-- ---------- SEGMENT 2 -->
<TABLE>
<TR>
<TD WIDTH="125" ALIGN="left"><FONT FACE="Arial"><B>Segment 2</B>&nbsp;</FONT></TD>
<TD WIDTH="100" ALIGN="right"><FONT FACE="Arial"><B>From (km)</B>&nbsp;</FONT></TD>
<TD WIDTH="75" ALIGN="left"><FONT FACE="Arial"><B><rw:field id="startpoint2" src="startpoint2"> &Field </rw:field></B></FONT></TD>
<TD WIDTH="100" ALIGN="right"><FONT FACE="Arial"><B>To (km)</B>&nbsp;</FONT></TD>
<TD WIDTH="75" ALIGN="left"><FONT FACE="Arial"><B><rw:field id="endpoint2" src="endpoint2"> &Field </rw:field></B></FONT></TD>
<TD WIDTH="200" ALIGN="right"><FONT FACE="Arial"><B>Response (mins)</B>&nbsp;</FONT></TD>
<TD WIDTH="50" ALIGN="left"><FONT FACE="Arial"><B><rw:field id="Response_2" src="Response2"> &Field </rw:field></B></FONT></TD>
<TD WIDTH="200" ALIGN="right"><FONT FACE="Arial"><B>Clearance (mins)</B>&nbsp;</FONT></TD>
<TD WIDTH="50" ALIGN="left"><FONT FACE="Arial"><B><rw:field id="Clearance_2" src="Clearance2"> &Field </rw:field></B></FONT></TD>
</TR>

<TR>

<Table border>

<TR VALIGN="middle">
<TD rowspan=2 ALIGN="center"><FONT FACE="Arial"><B>S/N</B></FONT></TD>
<TD rowspan=2 ALIGN="center"><FONT FACE="Arial"><B>Date</B></FONT></TD>
<TD rowspan=2 ALIGN="center"><FONT FACE="Arial"><B>IR</B></FONT></TD>
<TD rowspan=2 ALIGN="center"><FONT FACE="Arial"><B>ELS_ID</B></FONT></TD>
<TD rowspan=2 ALIGN="center"><FONT FACE="Arial"><B>Vehicle Category</B></FONT></TD>

<TD ALIGN="center" COLSPAN=3><FONT FACE="Arial"><B>Loc</B></FONT></TD>
<TD ALIGN="center" COLSPAN=6><FONT FACE="Arial"><B>Time EMAS TC</B></FONT></TD>
<TD rowspan=2 ALIGN="center"><FONT FACE="Arial"><B>Cause</B></FONT></TD>
<TD rowspan=2 ALIGN="center"><FONT FACE="Arial"><B>Action</B></FONT></TD>
<TD rowspan=2 ALIGN="center"><FONT FACE="Arial"><B>Source of Info</B></FONT></TD>
<!--TD ALIGN="right"><FONT FACE="Arial"><B>&nbsp;</B></FONT></TD-->
<!--TD ALIGN="right"><FONT FACE="Arial"><B>&nbsp;</B></FONT></TD-->
<!--TD ALIGN="right"><FONT FACE="Arial"><B>&nbsp;</B></FONT></TD-->
</TR>
<TR VALIGN="middle">
<TD ALIGN="center"><FONT FACE="Arial"><B>EMAS Arterial</B></FONT></TD>
<TD ALIGN="center"><FONT FACE="Arial"><B>CH</B></FONT></TD>
<TD ALIGN="center"><FONT FACE="Arial"><B>Dir</B></FONT></TD>
<TD ALIGN="center"><FONT FACE="Arial"><B>Called</B></FONT></TD>
<TD ALIGN="center"><FONT FACE="Arial"><B>Arrived</B></FONT></TD>
<TD ALIGN="center"><FONT FACE="Arial"><B>Cleared</B></FONT></TD>
<TD ALIGN="center"><FONT FACE="Arial"><B>Response</B></FONT></TD>
<TD ALIGN="center"><FONT FACE="Arial"><B>Clearance</B></FONT></TD>
<TD ALIGN="center"><FONT FACE="Arial"><B>Recovery</B></FONT></TD>
<!--TD ALIGN="center"><FONT FACE="Arial"><B>Cause</B></FONT></TD-->
<!--TD ALIGN="center"><FONT FACE="Arial"><B>Action</B></FONT></TD-->
<!--TD ALIGN="center"><FONT FACE="Arial"><B>Source of Info</B></FONT></TD-->
</TR>

<rw:foreach id="Rownum1" src="G_Rownum1">


<TR ALIGN="center">
<TD VALIGN="middle"><FONT FACE="Arial"><rw:field id="S/N1" src="Rownum1"> &Field </rw:field></FONT></TD>
<TD VALIGN="middle"><FONT FACE="Arial" ><rw:field id="date11" src="date_time1"> &Field </rw:field></FONT></TD>
<TD VALIGN="middle"><FONT FACE="Arial"><rw:field id="IR1" src="IR_ID1"> &Field </rw:field></FONT></TD>
<TD VALIGN="middle"><FONT FACE="Arial"><rw:field id="ELS1" src="ELS_ID1"> &Field </rw:field></FONT></TD>
<TD VALIGN="middle"><FONT FACE="Arial"><rw:field id="Vehcat1" src="Veh_cat1"> &Field </rw:field></FONT></TD>
<TD VALIGN="middle"><FONT FACE="Arial"><rw:field id="eway1" src="eway_name1"> &Field </rw:field></FONT></TD>
<TD VALIGN="middle"><FONT FACE="Arial"><rw:field id="CH1" src="CH1"> &Field </rw:field></FONT></TD>
<TD VALIGN="middle"><FONT FACE="Arial"><rw:field id="Dir1" src="Dir1"> &Field </rw:field></FONT></TD>
<TD VALIGN="middle" STYLE="vnd.ms-excel.numberformat:@"><FONT FACE="Arial"><rw:field id="Called1" src="Called1"> &Field </rw:field></FONT></TD>
<TD VALIGN="middle" STYLE="vnd.ms-excel.numberformat:@"><FONT FACE="Arial"><rw:field id="Arrived1" src="Arrived1"> &Field </rw:field></FONT></TD>
<TD VALIGN="middle" STYLE="vnd.ms-excel.numberformat:@"><FONT FACE="Arial"><rw:field id="Cleared1" src="Cleared1"> &Field </rw:field></FONT></TD>
<TD VALIGN="middle"><FONT FACE="Arial"><rw:field id="Response02" src="RSP02"> &Field </rw:field></FONT></TD>
<TD VALIGN="middle"><FONT FACE="Arial"><rw:field id="Clearance02" src="CLR02"> &Field </rw:field></FONT></TD>
<TD VALIGN="middle"><FONT FACE="Arial"><rw:field id="Recovery1" src="Recovery1"> &Field </rw:field></FONT></TD>
<TD VALIGN="middle"><FONT FACE="Arial"><rw:field id="cause1" src="cause1"> &Field </rw:field></FONT></TD>
<TD VALIGN="middle"><FONT FACE="Arial"><rw:field id="Action1" src="action1"> &Field </rw:field></FONT></TD>
<TD VALIGN="middle"><FONT FACE="Arial"><rw:field id="Source1" src="Source1"> &Field </rw:field></FONT></TD>
</TR>

</rw:foreach>
</Table></TR></TABLE> <BR /><BR /> 

<!-- ---------- SEGMENT 3 -->
<TABLE>
<TR>
<TD WIDTH="125" ALIGN="left"><FONT FACE="Arial"><B>Segment 3</B>&nbsp;</FONT></TD>
<TD WIDTH="100" ALIGN="right"><FONT FACE="Arial"><B>From (km)</B>&nbsp;</FONT></TD>
<TD WIDTH="75" ALIGN="left"><FONT FACE="Arial"><B><rw:field id="startpoint3" src="startpoint3"> &Field </rw:field></B></FONT></TD>
<TD WIDTH="100" ALIGN="right"><FONT FACE="Arial"><B>To (km)</B>&nbsp;</FONT></TD>
<TD WIDTH="75" ALIGN="left"><FONT FACE="Arial"><B><rw:field id="endpoint3" src="endpoint3"> &Field </rw:field></B></FONT></TD>
<TD WIDTH="200" ALIGN="right"><FONT FACE="Arial"><B>Response (mins)</B>&nbsp;</FONT></TD>
<TD WIDTH="50" ALIGN="left"><FONT FACE="Arial"><B><rw:field id="Response_3" src="Response3"> &Field </rw:field></B></FONT></TD>
<TD WIDTH="200" ALIGN="right"><FONT FACE="Arial"><B>Clearance (mins)</B>&nbsp;</FONT></TD>
<TD WIDTH="50" ALIGN="left"><FONT FACE="Arial"><B><rw:field id="Clearance_3" src="Clearance3"> &Field </rw:field></B></FONT></TD>
</TR>

<TR>

<Table border>

<TR VALIGN="middle">
<TD rowspan=2 ALIGN="center"><FONT FACE="Arial"><B>S/N</B></FONT></TD>
<TD rowspan=2 ALIGN="center"><FONT FACE="Arial"><B>Date</B></FONT></TD>
<TD rowspan=2 ALIGN="center"><FONT FACE="Arial"><B>IR</B></FONT></TD>
<TD rowspan=2 ALIGN="center"><FONT FACE="Arial"><B>ELS_ID</B></FONT></TD>
<TD rowspan=2 ALIGN="center"><FONT FACE="Arial"><B>Vehicle Category</B></FONT></TD>

<TD ALIGN="center" COLSPAN=3><FONT FACE="Arial"><B>f</B></FONT></TD>
<TD ALIGN="center" COLSPAN=6><FONT FACE="Arial"><B>Time EMAS TC</B></FONT></TD>
<TD rowspan=2 ALIGN="center"><FONT FACE="Arial"><B>Cause</B></FONT></TD>
<TD rowspan=2 ALIGN="center"><FONT FACE="Arial"><B>Action</B></FONT></TD>
<TD rowspan=2 ALIGN="center"><FONT FACE="Arial"><B>Source of Info</B></FONT></TD>
<!--TD ALIGN="right"><FONT FACE="Arial"><B>&nbsp;</B></FONT></TD-->
<!--TD ALIGN="right"><FONT FACE="Arial"><B>&nbsp;</B></FONT></TD-->
<!--TD ALIGN="right"><FONT FACE="Arial"><B>&nbsp;</B></FONT></TD-->
</TR>
<TR VALIGN="middle">
<TD ALIGN="center"><FONT FACE="Arial"><B>EMAS Arterial</B></FONT></TD>
<TD ALIGN="center"><FONT FACE="Arial"><B>CH</B></FONT></TD>
<TD ALIGN="center"><FONT FACE="Arial"><B>Dir</B></FONT></TD>
<TD ALIGN="center"><FONT FACE="Arial"><B>Called</B></FONT></TD>
<TD ALIGN="center"><FONT FACE="Arial"><B>Arrived</B></FONT></TD>
<TD ALIGN="center"><FONT FACE="Arial"><B>Cleared</B></FONT></TD>
<TD ALIGN="center"><FONT FACE="Arial"><B>Response</B></FONT></TD>
<TD ALIGN="center"><FONT FACE="Arial"><B>Clearance</B></FONT></TD>
<TD ALIGN="center"><FONT FACE="Arial"><B>Recovery</B></FONT></TD>
<!--TD ALIGN="center"><FONT FACE="Arial"><B>Cause</B></FONT></TD-->
<!--TD ALIGN="center"><FONT FACE="Arial"><B>Action</B></FONT></TD-->
<!--TD ALIGN="center"><FONT FACE="Arial"><B>Source of Info</B></FONT></TD-->
</TR>

<rw:foreach id="Rownum2" src="G_Rownum2">


<TR ALIGN="center">
<TD VALIGN="middle"><FONT FACE="Arial"><rw:field id="S/N2" src="Rownum2"> &Field </rw:field></FONT></TD>
<TD VALIGN="middle"><FONT FACE="Arial" ><rw:field id="date12" src="date_time2"> &Field </rw:field></FONT></TD>
<TD VALIGN="middle"><FONT FACE="Arial"><rw:field id="IR2" src="IR_ID2"> &Field </rw:field></FONT></TD>
<TD VALIGN="middle"><FONT FACE="Arial"><rw:field id="ELS2" src="ELS_ID2"> &Field </rw:field></FONT></TD>
<TD VALIGN="middle"><FONT FACE="Arial"><rw:field id="Vehcat2" src="Veh_cat2"> &Field </rw:field></FONT></TD>
<TD VALIGN="middle"><FONT FACE="Arial"><rw:field id="eway2" src="eway_name2"> &Field </rw:field></FONT></TD>
<TD VALIGN="middle"><FONT FACE="Arial"><rw:field id="CH2" src="CH2"> &Field </rw:field></FONT></TD>
<TD VALIGN="middle"><FONT FACE="Arial"><rw:field id="Dir2" src="Dir2"> &Field </rw:field></FONT></TD>
<TD VALIGN="middle" STYLE="vnd.ms-excel.numberformat:@"><FONT FACE="Arial"><rw:field id="Called2" src="Called2"> &Field </rw:field></FONT></TD>
<TD VALIGN="middle" STYLE="vnd.ms-excel.numberformat:@"><FONT FACE="Arial"><rw:field id="Arrived2" src="Arrived2"> &Field </rw:field></FONT></TD>
<TD VALIGN="middle" STYLE="vnd.ms-excel.numberformat:@"><FONT FACE="Arial"><rw:field id="Cleared2" src="Cleared2"> &Field </rw:field></FONT></TD>
<TD VALIGN="middle"><FONT FACE="Arial"><rw:field id="Response03" src="RSP03"> &Field </rw:field></FONT></TD>
<TD VALIGN="middle"><FONT FACE="Arial"><rw:field id="Clearance03" src="CLR03"> &Field </rw:field></FONT></TD>
<TD VALIGN="middle"><FONT FACE="Arial"><rw:field id="Recovery2" src="Recovery2"> &Field </rw:field></FONT></TD>
<TD VALIGN="middle"><FONT FACE="Arial"><rw:field id="cause2" src="cause2"> &Field </rw:field></FONT></TD>
<TD VALIGN="middle"><FONT FACE="Arial"><rw:field id="Action2" src="action2"> &Field </rw:field></FONT></TD>
<TD VALIGN="middle"><FONT FACE="Arial"><rw:field id="Source2" src="Source2"> &Field </rw:field></FONT></TD>
</TR>

</rw:foreach>
</Table></TR></TABLE> <BR /><BR /> 

<!-- ---------- SEGMENT 4 -->
<TABLE>
<TR>
<TD WIDTH="125" ALIGN="left"><FONT FACE="Arial"><B>Segment 4</B>&nbsp;</FONT></TD>
<TD WIDTH="100" ALIGN="right"><FONT FACE="Arial"><B>From (km)</B>&nbsp;</FONT></TD>
<TD WIDTH="75" ALIGN="left"><FONT FACE="Arial"><B><rw:field id="startpoint4" src="startpoint4"> &Field </rw:field></B></FONT></TD>
<TD WIDTH="100" ALIGN="right"><FONT FACE="Arial"><B>To (km)</B>&nbsp;</FONT></TD>
<TD WIDTH="75" ALIGN="left"><FONT FACE="Arial"><B><rw:field id="endpoint4" src="endpoint4"> &Field </rw:field></B></FONT></TD>
<TD WIDTH="200" ALIGN="right"><FONT FACE="Arial"><B>Response (mins)</B>&nbsp;</FONT></TD>
<TD WIDTH="50" ALIGN="left"><FONT FACE="Arial"><B><rw:field id="Response_4" src="Response4"> &Field </rw:field></B></FONT></TD>
<TD WIDTH="200" ALIGN="right"><FONT FACE="Arial"><B>Clearance (mins)</B>&nbsp;</FONT></TD>
<TD WIDTH="50" ALIGN="left"><FONT FACE="Arial"><B><rw:field id="Clearance_4" src="Clearance4"> &Field </rw:field></B></FONT></TD>
</TR>

<TR>

<Table border>

<TR VALIGN="middle">
<TD rowspan=2 ALIGN="center"><FONT FACE="Arial"><B>S/N</B></FONT></TD>
<TD rowspan=2 ALIGN="center"><FONT FACE="Arial"><B>Date</B></FONT></TD>
<TD rowspan=2 ALIGN="center"><FONT FACE="Arial"><B>IR</B></FONT></TD>
<TD rowspan=2 ALIGN="center"><FONT FACE="Arial"><B>ELS_ID</B></FONT></TD>
<TD rowspan=2 ALIGN="center"><FONT FACE="Arial"><B>Vehicle Category</B></FONT></TD>

<TD ALIGN="center" COLSPAN=3><FONT FACE="Arial"><B>Loc</B></FONT></TD>
<TD ALIGN="center" COLSPAN=6><FONT FACE="Arial"><B>Time EMAS TC</B></FONT></TD>
<TD rowspan=2 ALIGN="center"><FONT FACE="Arial"><B>Cause</B></FONT></TD>
<TD rowspan=2 ALIGN="center"><FONT FACE="Arial"><B>Action</B></FONT></TD>
<TD rowspan=2 ALIGN="center"><FONT FACE="Arial"><B>Source of Info</B></FONT></TD>
<!--TD ALIGN="right"><FONT FACE="Arial"><B>&nbsp;</B></FONT></TD-->
<!--TD ALIGN="right"><FONT FACE="Arial"><B>&nbsp;</B></FONT></TD-->
<!--TD ALIGN="right"><FONT FACE="Arial"><B>&nbsp;</B></FONT></TD-->
</TR>
<TR VALIGN="middle">
<TD ALIGN="center"><FONT FACE="Arial"><B>EMAS Arterial</B></FONT></TD>
<TD ALIGN="center"><FONT FACE="Arial"><B>CH</B></FONT></TD>
<TD ALIGN="center"><FONT FACE="Arial"><B>Dir</B></FONT></TD>
<TD ALIGN="center"><FONT FACE="Arial"><B>Called</B></FONT></TD>
<TD ALIGN="center"><FONT FACE="Arial"><B>Arrived</B></FONT></TD>
<TD ALIGN="center"><FONT FACE="Arial"><B>Cleared</B></FONT></TD>
<TD ALIGN="center"><FONT FACE="Arial"><B>Response</B></FONT></TD>
<TD ALIGN="center"><FONT FACE="Arial"><B>Clearance</B></FONT></TD>
<TD ALIGN="center"><FONT FACE="Arial"><B>Recovery</B></FONT></TD>
<!--TD ALIGN="center"><FONT FACE="Arial"><B>Cause</B></FONT></TD-->
<!--TD ALIGN="center"><FONT FACE="Arial"><B>Action</B></FONT></TD-->
<!--TD ALIGN="center"><FONT FACE="Arial"><B>Source of Info</B></FONT></TD-->
</TR>

<rw:foreach id="Rownum3" src="G_Rownum3">


<TR ALIGN="center">
<TD VALIGN="middle"><FONT FACE="Arial"><rw:field id="S/N3" src="Rownum3"> &Field </rw:field></FONT></TD>
<TD VALIGN="middle"><FONT FACE="Arial" ><rw:field id="date13" src="date_time3"> &Field </rw:field></FONT></TD>
<TD VALIGN="middle"><FONT FACE="Arial"><rw:field id="IR3" src="IR_ID3"> &Field </rw:field></FONT></TD>
<TD VALIGN="middle"><FONT FACE="Arial"><rw:field id="ELS3" src="ELS_ID3"> &Field </rw:field></FONT></TD>
<TD VALIGN="middle"><FONT FACE="Arial"><rw:field id="Vehcat3" src="Veh_cat3"> &Field </rw:field></FONT></TD>
<TD VALIGN="middle"><FONT FACE="Arial"><rw:field id="eway3" src="eway_name3"> &Field </rw:field></FONT></TD>
<TD VALIGN="middle"><FONT FACE="Arial"><rw:field id="CH3" src="CH3"> &Field </rw:field></FONT></TD>
<TD VALIGN="middle"><FONT FACE="Arial"><rw:field id="Dir3" src="Dir3"> &Field </rw:field></FONT></TD>
<TD VALIGN="middle" STYLE="vnd.ms-excel.numberformat:@"><FONT FACE="Arial"><rw:field id="Called3" src="Called3"> &Field </rw:field></FONT></TD>
<TD VALIGN="middle" STYLE="vnd.ms-excel.numberformat:@"><FONT FACE="Arial"><rw:field id="Arrived3" src="Arrived3"> &Field </rw:field></FONT></TD>
<TD VALIGN="middle" STYLE="vnd.ms-excel.numberformat:@"><FONT FACE="Arial"><rw:field id="Cleared3" src="Cleared3"> &Field </rw:field></FONT></TD>
<TD VALIGN="middle"><FONT FACE="Arial"><rw:field id="Response04" src="RSP04"> &Field </rw:field></FONT></TD>
<TD VALIGN="middle"><FONT FACE="Arial"><rw:field id="Clearance04" src="CLR04"> &Field </rw:field></FONT></TD>
<TD VALIGN="middle"><FONT FACE="Arial"><rw:field id="Recovery3" src="Recovery3"> &Field </rw:field></FONT></TD>
<TD VALIGN="middle"><FONT FACE="Arial"><rw:field id="cause3" src="cause3"> &Field </rw:field></FONT></TD>
<TD VALIGN="middle"><FONT FACE="Arial"><rw:field id="Action3" src="action3"> &Field </rw:field></FONT></TD>
<TD VALIGN="middle"><FONT FACE="Arial"><rw:field id="Source3" src="Source3"> &Field </rw:field></FONT></TD>
</TR>

</rw:foreach>
</Table></TR></TABLE> <BR /><BR /> 

<!-- ---------- SEGMENT 5 -->
<TABLE>
<TR>
<TD WIDTH="125" ALIGN="left"><FONT FACE="Arial"><B>Segment 5</B>&nbsp;</FONT></TD>
<TD WIDTH="100" ALIGN="right"><FONT FACE="Arial"><B>From (km)</B>&nbsp;</FONT></TD>
<TD WIDTH="75" ALIGN="left"><FONT FACE="Arial"><B><rw:field id="startpoint5" src="startpoint5"> &Field </rw:field></B></FONT></TD>
<TD WIDTH="100" ALIGN="right"><FONT FACE="Arial"><B>To (km)</B>&nbsp;</FONT></TD>
<TD WIDTH="75" ALIGN="left"><FONT FACE="Arial"><B><rw:field id="endpoint5" src="endpoint5"> &Field </rw:field></B></FONT></TD>
<TD WIDTH="200" ALIGN="right"><FONT FACE="Arial"><B>Response (mins)</B>&nbsp;</FONT></TD>
<TD WIDTH="50" ALIGN="left"><FONT FACE="Arial"><B><rw:field id="Response_5" src="Response5"> &Field </rw:field></B></FONT></TD>
<TD WIDTH="200" ALIGN="right"><FONT FACE="Arial"><B>Clearance (mins)</B>&nbsp;</FONT></TD>
<TD WIDTH="50" ALIGN="left"><FONT FACE="Arial"><B><rw:field id="Clearance_5" src="Clearance5"> &Field </rw:field></B></FONT></TD>
</TR>

<TR>

<Table border>

<TR VALIGN="middle">
<TD rowspan=2 ALIGN="center"><FONT FACE="Arial"><B>S/N</B></FONT></TD>
<TD rowspan=2 ALIGN="center"><FONT FACE="Arial"><B>Date</B></FONT></TD>
<TD rowspan=2 ALIGN="center"><FONT FACE="Arial"><B>IR</B></FONT></TD>
<TD rowspan=2 ALIGN="center"><FONT FACE="Arial"><B>ELS_ID</B></FONT></TD>
<TD rowspan=2 ALIGN="center"><FONT FACE="Arial"><B>Vehicle Category</B></FONT></TD>

<TD ALIGN="center" COLSPAN=3><FONT FACE="Arial"><B>Loc</B></FONT></TD>
<TD ALIGN="center" COLSPAN=6><FONT FACE="Arial"><B>Time EMAS TC</B></FONT></TD>
<TD rowspan=2 ALIGN="center"><FONT FACE="Arial"><B>Cause</B></FONT></TD>
<TD rowspan=2 ALIGN="center"><FONT FACE="Arial"><B>Action</B></FONT></TD>
<TD rowspan=2 ALIGN="center"><FONT FACE="Arial"><B>Source of Info</B></FONT></TD>
<!--TD ALIGN="right"><FONT FACE="Arial"><B>&nbsp;</B></FONT></TD-->
<!--TD ALIGN="right"><FONT FACE="Arial"><B>&nbsp;</B></FONT></TD-->
<!--TD ALIGN="right"><FONT FACE="Arial"><B>&nbsp;</B></FONT></TD-->
</TR>
<TR VALIGN="middle">
<TD ALIGN="center"><FONT FACE="Arial"><B>EMAS Arterial</B></FONT></TD>
<TD ALIGN="center"><FONT FACE="Arial"><B>CH</B></FONT></TD>
<TD ALIGN="center"><FONT FACE="Arial"><B>Dir</B></FONT></TD>
<TD ALIGN="center"><FONT FACE="Arial"><B>Called</B></FONT></TD>
<TD ALIGN="center"><FONT FACE="Arial"><B>Arrived</B></FONT></TD>
<TD ALIGN="center"><FONT FACE="Arial"><B>Cleared</B></FONT></TD>
<TD ALIGN="center"><FONT FACE="Arial"><B>Response</B></FONT></TD>
<TD ALIGN="center"><FONT FACE="Arial"><B>Clearance</B></FONT></TD>
<TD ALIGN="center"><FONT FACE="Arial"><B>Recovery</B></FONT></TD>
<!--TD ALIGN="center"><FONT FACE="Arial"><B>Cause</B></FONT></TD-->
<!--TD ALIGN="center"><FONT FACE="Arial"><B>Action</B></FONT></TD-->
<!--TD ALIGN="center"><FONT FACE="Arial"><B>Source of Info</B></FONT></TD-->
</TR>

<rw:foreach id="Rownum4" src="G_Rownum4">


<TR ALIGN="center">
<TD VALIGN="middle"><FONT FACE="Arial"><rw:field id="S/N4" src="Rownum4"> &Field </rw:field></FONT></TD>
<TD VALIGN="middle"><FONT FACE="Arial" ><rw:field id="date14" src="date_time4"> &Field </rw:field></FONT></TD>
<TD VALIGN="middle"><FONT FACE="Arial"><rw:field id="IR4" src="IR_ID4"> &Field </rw:field></FONT></TD>
<TD VALIGN="middle"><FONT FACE="Arial"><rw:field id="ELS4" src="ELS_ID4"> &Field </rw:field></FONT></TD>
<TD VALIGN="middle"><FONT FACE="Arial"><rw:field id="Vehcat4" src="Veh_cat4"> &Field </rw:field></FONT></TD>
<TD VALIGN="middle"><FONT FACE="Arial"><rw:field id="eway4" src="eway_name4"> &Field </rw:field></FONT></TD>
<TD VALIGN="middle"><FONT FACE="Arial"><rw:field id="CH4" src="CH4"> &Field </rw:field></FONT></TD>
<TD VALIGN="middle"><FONT FACE="Arial"><rw:field id="Dir4" src="Dir4"> &Field </rw:field></FONT></TD>
<TD VALIGN="middle" STYLE="vnd.ms-excel.numberformat:@"><FONT FACE="Arial"><rw:field id="Called4" src="Called4"> &Field </rw:field></FONT></TD>
<TD VALIGN="middle" STYLE="vnd.ms-excel.numberformat:@"><FONT FACE="Arial"><rw:field id="Arrived4" src="Arrived4"> &Field </rw:field></FONT></TD>
<TD VALIGN="middle" STYLE="vnd.ms-excel.numberformat:@"><FONT FACE="Arial"><rw:field id="Cleared4" src="Cleared4"> &Field </rw:field></FONT></TD>
<TD VALIGN="middle"><FONT FACE="Arial"><rw:field id="Response05" src="RSP05"> &Field </rw:field></FONT></TD>
<TD VALIGN="middle"><FONT FACE="Arial"><rw:field id="Clearance05" src="CLR05"> &Field </rw:field></FONT></TD>
<TD VALIGN="middle"><FONT FACE="Arial"><rw:field id="Recovery4" src="Recovery4"> &Field </rw:field></FONT></TD>
<TD VALIGN="middle"><FONT FACE="Arial"><rw:field id="cause4" src="cause4"> &Field </rw:field></FONT></TD>
<TD VALIGN="middle"><FONT FACE="Arial"><rw:field id="Action4" src="action4"> &Field </rw:field></FONT></TD>
<TD VALIGN="middle"><FONT FACE="Arial"><rw:field id="Source4" src="Source4"> &Field </rw:field></FONT></TD>
</TR>

</rw:foreach>
</Table></TR></TABLE> <BR /><BR /> 

<!-- ------------------------- -->
<!-- END OF CONVERTED OUTPUT -->
<!-- ------------------------- -->
<FONT SIZE=-1><I>
<BR>Last Updated on <rw:field id="currentdate" src="Currentdate"> &Field </rw:field>
<BR>By Land Transport Authority
<FONT SIZE=+0></I>
</BODY>
</HTML>

</rw:report>
