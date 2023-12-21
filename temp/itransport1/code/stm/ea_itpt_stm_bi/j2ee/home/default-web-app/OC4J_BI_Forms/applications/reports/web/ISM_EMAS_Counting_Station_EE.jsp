<%@ taglib uri="/WEB-INF/lib/reports_tld.jar" prefix="rw" %>
<%@ page language="java" import="java.io.*" errorPage="/rwerror.jsp" session="false" %>
<%@ page contentType="application/vnd.ms-excel" %>
<rw:report id="report">
<rw:objects id="objects">
<?xml version="1.0" encoding="WINDOWS-1252" ?>
<report name="EMAS_Counting_Station_TT187" DTDVersion="9.0.2.0.10"
 beforeReportTrigger="beforereport">
  <xmlSettings xmlTag="EMAS_Counting_Station" xmlPrologType="text">
  <![CDATA[<?xml version="1.0" encoding="&Encoding"?>]]>
  </xmlSettings>
  <data>
    <userParameter name="P_SDATE" datatype="date" precision="10"
     inputMask="DD/MM/RRRR" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_DET_ID" datatype="character" width="50"
     precision="10" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_SROAD_ID" datatype="character" width="100"
     defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_EDATE" datatype="date" precision="10"
     inputMask="DD/MM/RRRR" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_DIR_ID" datatype="character" width="50"
     precision="10" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_EROADA" datatype="character" width="50"
     precision="10" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_EROADB" datatype="character" width="50"
     precision="10" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_SelLane" datatype="character" precision="10"
     initialValue="ALL" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_SelIntervalType" datatype="number" precision="10"
     initialValue="2" defaultWidth="0" defaultHeight="0"/>
    <dataSource name="Q_5">
      <select>
      <![CDATA[select OBJ_ID,REF_POINT, NVL(OBJ_DESC,' ') AS OBJ_DESC from (select OBJ_ID,REF_POINT,OBJ_DESC from EWAY_ENT_EXT_DESC WHERE EWAY_NAME = :p_sroad_id AND REF_POINT= :p_eroadB AND OBJ_ID LIKE '%exi_%' UNION ALL SELECT 'End Km' AS OBJ_ID, ENDPT AS REF_POINT, '' AS OBJ_DESC FROM EWAY_ROAD_CONFIG WHERE ROADNAME=:p_sroad_id AND ENDPT=:p_eroadB)]]>
      </select>
      <displayInfo x="9.15002" y="3.07288" width="0.69995" height="0.19995"/>
      <group name="G_OBJ_ID1">
        <displayInfo x="8.91431" y="3.82495" width="1.27551" height="0.77246"
        />
        <dataItem name="OBJ_ID1" datatype="vchar2" columnOrder="20" width="25"
         defaultWidth="100000" defaultHeight="10000" columnFlags="33"
         defaultLabel="Obj Id1">
          <dataDescriptor expression="OBJ_ID" descriptiveExpression="OBJ_ID"
           order="1" width="25"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="REF_POINT1" oracleDatatype="number" columnOrder="21"
         width="22" defaultWidth="60000" defaultHeight="10000"
         columnFlags="33" defaultLabel="Ref Point1">
          <dataDescriptor expression="REF_POINT"
           descriptiveExpression="REF_POINT" order="2" width="22" scale="2"
           precision="4"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="OBJ_DESC1" datatype="vchar2" columnOrder="22"
         width="50" defaultWidth="100000" defaultHeight="10000"
         columnFlags="33" defaultLabel="Obj Desc1">
          <dataDescriptor expression="OBJ_DESC"
           descriptiveExpression="OBJ_DESC" order="3" width="50"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_4">
      <select>
      <![CDATA[select OBJ_ID,REF_POINT, NVL(OBJ_DESC,' ') AS OBJ_DESC from (select OBJ_ID,REF_POINT,OBJ_DESC from EWAY_ENT_EXT_DESC WHERE EWAY_NAME = :p_sroad_id AND REF_POINT= :p_eroadA AND OBJ_ID LIKE '%exi_%' UNION ALL SELECT 'Start Km' AS OBJ_ID, STARTPT AS REF_POINT, '' AS OBJ_DESC FROM EWAY_ROAD_CONFIG WHERE ROADNAME=:p_sroad_id AND STARTPT =:p_eroadA)]]>
      </select>
      <displayInfo x="9.16052" y="1.07300" width="0.69995" height="0.19995"/>
      <group name="G_OBJ_ID">
        <displayInfo x="9.12280" y="1.85620" width="1.21301" height="0.77246"
        />
        <dataItem name="OBJ_ID" datatype="vchar2" columnOrder="23" width="25"
         defaultWidth="100000" defaultHeight="10000" columnFlags="33"
         defaultLabel="Obj Id">
          <dataDescriptor expression="OBJ_ID" descriptiveExpression="OBJ_ID"
           order="1" width="25"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="REF_POINT" oracleDatatype="number" columnOrder="24"
         width="22" defaultWidth="60000" defaultHeight="10000"
         columnFlags="33" defaultLabel="Ref Point">
          <dataDescriptor expression="REF_POINT"
           descriptiveExpression="REF_POINT" order="2" width="22" scale="2"
           precision="4"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="OBJ_DESC" datatype="vchar2" columnOrder="25"
         width="50" defaultWidth="100000" defaultHeight="10000"
         columnFlags="33" defaultLabel="Obj Desc">
          <dataDescriptor expression="OBJ_DESC"
           descriptiveExpression="OBJ_DESC" order="3" width="50"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_3">
      <select>
      <![CDATA[select distinct(to_date(date_val,'dd-MON-yyyy')) count_date_val from ROAD_SAFETY_DATA_TT187_STAGED where to_date(DATE_VAL,'dd-MOn-rr') >= to_date(:p_sdate,'dd-MOn-rr')
       and to_date(DATE_VAL,'dd-MOn-rr') < to_date(:p_edate+1,'dd-MOn-rr')]]>
      </select>
      <displayInfo x="7.52527" y="2.11450" width="0.69995" height="0.19995"/>
      <group name="G_count_date_val">
        <displayInfo x="7.16455" y="2.72083" width="1.42126" height="0.43066"
        />
        <dataItem name="count_date_val" datatype="date" oracleDatatype="date"
         columnOrder="26" width="9" defaultWidth="90000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Count Date Val">
          <dataDescriptor
           expression="( to_date ( date_val , &apos;dd-MON-yyyy&apos; ) )"
           descriptiveExpression="COUNT_DATE_VAL" order="1"
           oracleDatatype="date" width="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_2">
      <select>
      <![CDATA[SELECT decode(EWAY_NAME,'TUN','CTE TUNNEL',EWAY_NAME) EWAY_NAME, DIR_DESC FROM  IR_DIR 
  WHERE EWAY_CODE||DIR_ID = :P_DIR_ID]]>
      </select>
      <displayInfo x="5.57312" y="2.05115" width="0.98950" height="0.23962"/>
      <group name="G_EWAY_NAME">
        <displayInfo x="5.39368" y="2.60510" width="1.34839" height="0.60156"
        />
        <dataItem name="EWAY_NAME" datatype="vchar2" columnOrder="27"
         width="20" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Eway Name">
          <dataDescriptor expression="EWAY_NAME"
           descriptiveExpression="EWAY_NAME" order="1" width="20"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="DIR_DESC" datatype="vchar2" columnOrder="28"
         width="20" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Dir Desc">
          <dataDescriptor expression="DIR_DESC"
           descriptiveExpression="DIR_DESC" order="2" width="20"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_1">
      <select>
      <![CDATA[SELECT line_break, to_char(date_val,'dd-MON-rr') as dt, time_val as time,FLOW1_1,FLOW2_1,FLOW3_1,TOT_VOL_1,FLOW1_2,FLOW2_2,FLOW3_2,TOT_VOL_2,FLOW1_3,FLOW2_3,FLOW3_3,TOT_VOL_3,FLOW1_4,FLOW2_4,FLOW3_4,TOT_VOL_4,FLOW1_5,FLOW2_5,FLOW3_5,TOT_VOL_5,FLOW1_6,FLOW2_6,FLOW3_6,TOT_VOL_6,FLOW1_7,FLOW2_7,FLOW3_7,TOT_VOL_7,FLOW1_8,FLOW2_8,FLOW3_8,TOT_VOL_8
FROM ROAD_SAFETY_DATA_TT187_PREF
ORDER BY line_break,dt, time]]>
      </select>
      <displayInfo x="1.65002" y="1.00000" width="0.69995" height="0.19995"/>
      <group name="G_line_break">
        <displayInfo x="1.38037" y="1.57483" width="1.23438" height="0.77246"
        />
        <dataItem name="line_break" datatype="vchar2" columnOrder="29"
         width="20" defaultWidth="100000" defaultHeight="10000"
         columnFlags="33" defaultLabel="Line Break">
          <dataDescriptor expression="line_break"
           descriptiveExpression="LINE_BREAK" order="1" width="20"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <formula name="CF_1" source="cf_1formula" datatype="number" width="20"
         precision="10" defaultWidth="0" defaultHeight="0" columnFlags="16"
         breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_2" source="cf_2formula" datatype="number" width="20"
         precision="10" defaultWidth="0" defaultHeight="0" columnFlags="16"
         breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_3" source="cf_3formula" datatype="number" width="20"
         precision="10" defaultWidth="0" defaultHeight="0" columnFlags="16"
         breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_4" source="cf_4formula" datatype="number" width="20"
         precision="10" defaultWidth="0" defaultHeight="0" columnFlags="16"
         breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_5" source="cf_5formula" datatype="number" width="20"
         precision="10" defaultWidth="0" defaultHeight="0" columnFlags="16"
         breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_6" source="cf_6formula" datatype="number" width="20"
         precision="10" defaultWidth="0" defaultHeight="0" columnFlags="16"
         breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_7" source="cf_7formula" datatype="number" width="20"
         precision="10" defaultWidth="0" defaultHeight="0" columnFlags="16"
         breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_8" source="cf_8formula" datatype="number" width="20"
         precision="10" defaultWidth="0" defaultHeight="0" columnFlags="16"
         breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_9" source="cf_9formula" datatype="number" width="20"
         precision="10" defaultWidth="0" defaultHeight="0" columnFlags="16"
         breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_10" source="cf_10formula" datatype="number"
         width="20" precision="10" defaultWidth="0" defaultHeight="0"
         columnFlags="16" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_11" source="cf_11formula" datatype="number"
         width="20" precision="10" defaultWidth="0" defaultHeight="0"
         columnFlags="16" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_12" source="cf_12formula" datatype="number"
         width="20" precision="10" defaultWidth="0" defaultHeight="0"
         columnFlags="16" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_13" source="cf_13formula" datatype="number"
         width="20" precision="10" defaultWidth="0" defaultHeight="0"
         columnFlags="16" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_14" source="cf_14formula" datatype="number"
         width="20" precision="10" defaultWidth="0" defaultHeight="0"
         columnFlags="16" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_15" source="cf_15formula" datatype="number"
         width="20" precision="10" defaultWidth="0" defaultHeight="0"
         columnFlags="16" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_16" source="cf_16formula" datatype="number"
         width="20" precision="10" defaultWidth="0" defaultHeight="0"
         columnFlags="16" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_17" source="cf_17formula" datatype="number"
         width="20" precision="10" defaultWidth="0" defaultHeight="0"
         columnFlags="16" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_18" source="cf_18formula" datatype="number"
         width="20" precision="10" defaultWidth="0" defaultHeight="0"
         columnFlags="16" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_19" source="cf_19formula" datatype="number"
         width="20" precision="10" defaultWidth="0" defaultHeight="0"
         columnFlags="16" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_20" source="cf_20formula" datatype="number"
         width="20" precision="10" defaultWidth="0" defaultHeight="0"
         columnFlags="16" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_21" source="cf_21formula" datatype="number"
         width="20" precision="10" defaultWidth="0" defaultHeight="0"
         columnFlags="16" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_22" source="cf_22formula" datatype="number"
         width="20" precision="10" defaultWidth="0" defaultHeight="0"
         columnFlags="16" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_23" source="cf_23formula" datatype="number"
         width="20" precision="10" defaultWidth="0" defaultHeight="0"
         columnFlags="16" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_24" source="cf_24formula" datatype="number"
         width="20" precision="10" defaultWidth="0" defaultHeight="0"
         columnFlags="16" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_25" source="cf_25formula" datatype="number"
         width="20" precision="10" defaultWidth="0" defaultHeight="0"
         columnFlags="16" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_26" source="cf_26formula" datatype="number"
         width="20" precision="10" defaultWidth="0" defaultHeight="0"
         columnFlags="16" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_27" source="cf_27formula" datatype="number"
         width="20" precision="10" defaultWidth="0" defaultHeight="0"
         columnFlags="16" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_28" source="cf_28formula" datatype="number"
         width="20" precision="10" defaultWidth="0" defaultHeight="0"
         columnFlags="16" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_29" source="cf_29formula" datatype="number"
         width="20" precision="10" defaultWidth="0" defaultHeight="0"
         columnFlags="16" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_30" source="cf_30formula" datatype="number"
         width="20" precision="10" defaultWidth="0" defaultHeight="0"
         columnFlags="16" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_31" source="cf_31formula" datatype="number"
         width="20" precision="10" defaultWidth="0" defaultHeight="0"
         columnFlags="16" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_32" source="cf_32formula" datatype="number"
         width="20" precision="10" defaultWidth="0" defaultHeight="0"
         columnFlags="16" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <summary name="SumFLOW1_1Perline_break" source="FLOW1_1"
         function="sum" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="552" defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgFLOW1_1Perline_break" source="FLOW1_1"
         function="average" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="552" defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumFLOW2_1Perline_break" source="FLOW2_1"
         function="sum" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="552" defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgFLOW2_1Perline_break" source="FLOW2_1"
         function="average" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="552" defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumFLOW3_1Perline_break" source="FLOW3_1"
         function="sum" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="552" defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgFLOW3_1Perline_break" source="FLOW3_1"
         function="average" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="552" defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumTOT_VOL_1Perline_break" source="TOT_VOL_1"
         function="sum" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="552" defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgTOT_VOL_1Perline_break" source="TOT_VOL_1"
         function="average" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="552" defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumFLOW1_2Perline_break" source="FLOW1_2"
         function="sum" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="552" defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgFLOW1_2Perline_break" source="FLOW1_2"
         function="average" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="552" defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumFLOW2_2Perline_break" source="FLOW2_2"
         function="sum" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="552" defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgFLOW2_2Perline_break" source="FLOW2_2"
         function="average" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="552" defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumFLOW3_2Perline_break" source="FLOW3_2"
         function="sum" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="552" defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgFLOW3_2Perline_break" source="FLOW3_2"
         function="average" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="552" defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumTOT_VOL_2Perline_break" source="TOT_VOL_2"
         function="sum" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="552" defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgTOT_VOL_2Perline_break" source="TOT_VOL_2"
         function="average" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="552" defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumFLOW1_3Perline_break" source="FLOW1_3"
         function="sum" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="552" defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgFLOW1_3Perline_break" source="FLOW1_3"
         function="average" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="552" defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumFLOW2_3Perline_break" source="FLOW2_3"
         function="sum" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="552" defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgFLOW2_3Perline_break" source="FLOW2_3"
         function="average" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="552" defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumFLOW3_3Perline_break" source="FLOW3_3"
         function="sum" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="552" defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgFLOW3_3Perline_break" source="FLOW3_3"
         function="average" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="552" defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumTOT_VOL_3Perline_break" source="TOT_VOL_3"
         function="sum" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="552" defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgTOT_VOL_3Perline_break" source="TOT_VOL_3"
         function="average" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="552" defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumFLOW1_4Perline_break" source="FLOW1_4"
         function="sum" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="552" defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgFLOW1_4Perline_break" source="FLOW1_4"
         function="average" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="552" defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumFLOW2_4Perline_break" source="FLOW2_4"
         function="sum" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="552" defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgFLOW2_4Perline_break" source="FLOW2_4"
         function="average" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="552" defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumFLOW3_4Perline_break" source="FLOW3_4"
         function="sum" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="552" defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgFLOW3_4Perline_break" source="FLOW3_4"
         function="average" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="552" defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumTOT_VOL_4Perline_break" source="TOT_VOL_4"
         function="sum" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="552" defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgTOT_VOL_4Perline_break" source="TOT_VOL_4"
         function="average" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="552" defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumFLOW1_5Perline_break" source="FLOW1_5"
         function="sum" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="552" defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgFLOW1_5Perline_break" source="FLOW1_5"
         function="average" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="552" defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumFLOW2_5Perline_break" source="FLOW2_5"
         function="sum" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="552" defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgFLOW2_5Perline_break" source="FLOW2_5"
         function="average" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="552" defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumFLOW3_5Perline_break" source="FLOW3_5"
         function="sum" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="552" defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgFLOW3_5Perline_break" source="FLOW3_5"
         function="average" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="552" defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumTOT_VOL_5Perline_break" source="TOT_VOL_5"
         function="sum" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="552" defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgTOT_VOL_5Perline_break" source="TOT_VOL_5"
         function="average" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="552" defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumFLOW1_6Perline_break" source="FLOW1_6"
         function="sum" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="552" defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgFLOW1_6Perline_break" source="FLOW1_6"
         function="average" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="552" defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumFLOW2_6Perline_break" source="FLOW2_6"
         function="sum" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="552" defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgFLOW2_6Perline_break" source="FLOW2_6"
         function="average" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="552" defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumFLOW3_6Perline_break" source="FLOW3_6"
         function="sum" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="552" defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgFLOW3_6Perline_break" source="FLOW3_6"
         function="average" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="552" defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumTOT_VOL_6Perline_break" source="TOT_VOL_6"
         function="sum" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="552" defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgTOT_VOL_6Perline_break" source="TOT_VOL_6"
         function="average" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="552" defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumFLOW1_7Perline_break" source="FLOW1_7"
         function="sum" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="552" defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgFLOW1_7Perline_break" source="FLOW1_7"
         function="average" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="552" defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumFLOW2_7Perline_break" source="FLOW2_7"
         function="sum" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="552" defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgFLOW2_7Perline_break" source="FLOW2_7"
         function="average" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="552" defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumFLOW3_7Perline_break" source="FLOW3_7"
         function="sum" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="552" defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgFLOW3_7Perline_break" source="FLOW3_7"
         function="average" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="552" defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumTOT_VOL_7Perline_break" source="TOT_VOL_7"
         function="sum" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="552" defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgTOT_VOL_7Perline_break" source="TOT_VOL_7"
         function="average" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="552" defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumFLOW1_8Perline_break" source="FLOW1_8"
         function="sum" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="552" defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgFLOW1_8Perline_break" source="FLOW1_8"
         function="average" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="552" defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumFLOW2_8Perline_break" source="FLOW2_8"
         function="sum" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="552" defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgFLOW2_8Perline_break" source="FLOW2_8"
         function="average" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="552" defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumFLOW3_8Perline_break" source="FLOW3_8"
         function="sum" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="552" defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgFLOW3_8Perline_break" source="FLOW3_8"
         function="average" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="552" defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumTOT_VOL_8Perline_break" source="TOT_VOL_8"
         function="sum" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="552" defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgTOT_VOL_8Perline_break" source="TOT_VOL_8"
         function="average" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="552" defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
      </group>
      <group name="G_dt">
        <displayInfo x="1.26294" y="2.76587" width="1.46655" height="0.77246"
        />
        <dataItem name="dt" datatype="vchar2" columnOrder="30" width="9"
         defaultWidth="90000" defaultHeight="10000" columnFlags="33"
         defaultLabel="Dt">
          <dataDescriptor
           expression="to_char ( date_val , &apos;dd-MON-rr&apos; )"
           descriptiveExpression="DT" order="2" width="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <formula name="CF_Summc" source="cf_33formula" datatype="number"
         width="20" precision="10" defaultWidth="0" defaultHeight="0"
         columnFlags="16" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_Sumlight" source="cf_sumlightformula"
         datatype="number" width="20" precision="10" defaultWidth="0"
         defaultHeight="0" columnFlags="16" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_Sumheavy" source="cf_sumheavyformula"
         datatype="number" width="20" precision="10" defaultWidth="0"
         defaultHeight="0" columnFlags="16" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_Sumtotal" source="cf_sumtotalformula"
         datatype="number" width="20" precision="10" defaultWidth="0"
         defaultHeight="0" columnFlags="16" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <summary name="SumFLOW1_1Perdt" source="FLOW1_1" function="sum"
         width="22" precision="9" reset="G_dt" compute="report"
         defaultWidth="110000" defaultHeight="10000" columnFlags="552"
         defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgFLOW1_1Perdt" source="FLOW1_1" function="average"
         width="22" precision="9" reset="G_dt" compute="report"
         defaultWidth="110000" defaultHeight="10000" columnFlags="552"
         defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumFLOW2_1Perdt" source="FLOW2_1" function="sum"
         width="22" precision="9" reset="G_dt" compute="report"
         defaultWidth="110000" defaultHeight="10000" columnFlags="552"
         defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgFLOW2_1Perdt" source="FLOW2_1" function="average"
         width="22" precision="9" reset="G_dt" compute="report"
         defaultWidth="110000" defaultHeight="10000" columnFlags="552"
         defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumFLOW3_1Perdt" source="FLOW3_1" function="sum"
         width="22" precision="9" reset="G_dt" compute="report"
         defaultWidth="110000" defaultHeight="10000" columnFlags="552"
         defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgFLOW3_1Perdt" source="FLOW3_1" function="average"
         width="22" precision="9" reset="G_dt" compute="report"
         defaultWidth="110000" defaultHeight="10000" columnFlags="552"
         defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumTOT_VOL_1Perdt" source="TOT_VOL_1" function="sum"
         width="22" precision="9" reset="G_dt" compute="report"
         defaultWidth="110000" defaultHeight="10000" columnFlags="552"
         defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgTOT_VOL_1Perdt" source="TOT_VOL_1"
         function="average" width="22" precision="9" reset="G_dt"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="552" defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumFLOW1_2Perdt" source="FLOW1_2" function="sum"
         width="22" precision="9" reset="G_dt" compute="report"
         defaultWidth="110000" defaultHeight="10000" columnFlags="552"
         defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgFLOW1_2Perdt" source="FLOW1_2" function="average"
         width="22" precision="9" reset="G_dt" compute="report"
         defaultWidth="110000" defaultHeight="10000" columnFlags="552"
         defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumFLOW2_2Perdt" source="FLOW2_2" function="sum"
         width="22" precision="9" reset="G_dt" compute="report"
         defaultWidth="110000" defaultHeight="10000" columnFlags="552"
         defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgFLOW2_2Perdt" source="FLOW2_2" function="average"
         width="22" precision="9" reset="G_dt" compute="report"
         defaultWidth="110000" defaultHeight="10000" columnFlags="552"
         defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumFLOW3_2Perdt" source="FLOW3_2" function="sum"
         width="22" precision="9" reset="G_dt" compute="report"
         defaultWidth="110000" defaultHeight="10000" columnFlags="552"
         defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgFLOW3_2Perdt" source="FLOW3_2" function="average"
         width="22" precision="9" reset="G_dt" compute="report"
         defaultWidth="110000" defaultHeight="10000" columnFlags="552"
         defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumTOT_VOL_2Perdt" source="TOT_VOL_2" function="sum"
         width="22" precision="9" reset="G_dt" compute="report"
         defaultWidth="110000" defaultHeight="10000" columnFlags="552"
         defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgTOT_VOL_2Perdt" source="TOT_VOL_2"
         function="average" width="22" precision="9" reset="G_dt"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="552" defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumFLOW1_3Perdt" source="FLOW1_3" function="sum"
         width="22" precision="9" reset="G_dt" compute="report"
         defaultWidth="110000" defaultHeight="10000" columnFlags="552"
         defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgFLOW1_3Perdt" source="FLOW1_3" function="average"
         width="22" precision="9" reset="G_dt" compute="report"
         defaultWidth="110000" defaultHeight="10000" columnFlags="552"
         defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumFLOW2_3Perdt" source="FLOW2_3" function="sum"
         width="22" precision="9" reset="G_dt" compute="report"
         defaultWidth="110000" defaultHeight="10000" columnFlags="552"
         defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgFLOW2_3Perdt" source="FLOW2_3" function="average"
         width="22" precision="9" reset="G_dt" compute="report"
         defaultWidth="110000" defaultHeight="10000" columnFlags="552"
         defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumFLOW3_3Perdt" source="FLOW3_3" function="sum"
         width="22" precision="9" reset="G_dt" compute="report"
         defaultWidth="110000" defaultHeight="10000" columnFlags="552"
         defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgFLOW3_3Perdt" source="FLOW3_3" function="average"
         width="22" precision="9" reset="G_dt" compute="report"
         defaultWidth="110000" defaultHeight="10000" columnFlags="552"
         defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumTOT_VOL_3Perdt" source="TOT_VOL_3" function="sum"
         width="22" precision="9" reset="G_dt" compute="report"
         defaultWidth="110000" defaultHeight="10000" columnFlags="552"
         defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgTOT_VOL_3Perdt" source="TOT_VOL_3"
         function="average" width="22" precision="9" reset="G_dt"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="552" defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumFLOW1_4Perdt" source="FLOW1_4" function="sum"
         width="22" precision="9" reset="G_dt" compute="report"
         defaultWidth="110000" defaultHeight="10000" columnFlags="552"
         defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgFLOW1_4Perdt" source="FLOW1_4" function="average"
         width="22" precision="9" reset="G_dt" compute="report"
         defaultWidth="110000" defaultHeight="10000" columnFlags="552"
         defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumFLOW2_4Perdt" source="FLOW2_4" function="sum"
         width="22" precision="9" reset="G_dt" compute="report"
         defaultWidth="110000" defaultHeight="10000" columnFlags="552"
         defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgFLOW2_4Perdt" source="FLOW2_4" function="average"
         width="22" precision="9" reset="G_dt" compute="report"
         defaultWidth="110000" defaultHeight="10000" columnFlags="552"
         defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumFLOW3_4Perdt" source="FLOW3_4" function="sum"
         width="22" precision="9" reset="G_dt" compute="report"
         defaultWidth="110000" defaultHeight="10000" columnFlags="552"
         defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgFLOW3_4Perdt" source="FLOW3_4" function="average"
         width="22" precision="9" reset="G_dt" compute="report"
         defaultWidth="110000" defaultHeight="10000" columnFlags="552"
         defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumTOT_VOL_4Perdt" source="TOT_VOL_4" function="sum"
         width="22" precision="9" reset="G_dt" compute="report"
         defaultWidth="110000" defaultHeight="10000" columnFlags="552"
         defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgTOT_VOL_4Perdt" source="TOT_VOL_4"
         function="average" width="22" precision="9" reset="G_dt"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="552" defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumFLOW1_5Perdt" source="FLOW1_5" function="sum"
         width="22" precision="9" reset="G_dt" compute="report"
         defaultWidth="110000" defaultHeight="10000" columnFlags="552"
         defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgFLOW1_5Perdt" source="FLOW1_5" function="average"
         width="22" precision="9" reset="G_dt" compute="report"
         defaultWidth="110000" defaultHeight="10000" columnFlags="552"
         defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumFLOW2_5Perdt" source="FLOW2_5" function="sum"
         width="22" precision="9" reset="G_dt" compute="report"
         defaultWidth="110000" defaultHeight="10000" columnFlags="552"
         defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgFLOW2_5Perdt" source="FLOW2_5" function="average"
         width="22" precision="9" reset="G_dt" compute="report"
         defaultWidth="110000" defaultHeight="10000" columnFlags="552"
         defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumFLOW3_5Perdt" source="FLOW3_5" function="sum"
         width="22" precision="9" reset="G_dt" compute="report"
         defaultWidth="110000" defaultHeight="10000" columnFlags="552"
         defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgFLOW3_5Perdt" source="FLOW3_5" function="average"
         width="22" precision="9" reset="G_dt" compute="report"
         defaultWidth="110000" defaultHeight="10000" columnFlags="552"
         defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumTOT_VOL_5Perdt" source="TOT_VOL_5" function="sum"
         width="22" precision="9" reset="G_dt" compute="report"
         defaultWidth="110000" defaultHeight="10000" columnFlags="552"
         defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgTOT_VOL_5Perdt" source="TOT_VOL_5"
         function="average" width="22" precision="9" reset="G_dt"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="552" defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumFLOW1_6Perdt" source="FLOW1_6" function="sum"
         width="22" precision="9" reset="G_dt" compute="report"
         defaultWidth="110000" defaultHeight="10000" columnFlags="552"
         defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgFLOW1_6Perdt" source="FLOW1_6" function="average"
         width="22" precision="9" reset="G_dt" compute="report"
         defaultWidth="110000" defaultHeight="10000" columnFlags="552"
         defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumFLOW2_6Perdt" source="FLOW2_6" function="sum"
         width="22" precision="9" reset="G_dt" compute="report"
         defaultWidth="110000" defaultHeight="10000" columnFlags="552"
         defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgFLOW2_6Perdt" source="FLOW2_6" function="average"
         width="22" precision="9" reset="G_dt" compute="report"
         defaultWidth="110000" defaultHeight="10000" columnFlags="552"
         defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumFLOW3_6Perdt" source="FLOW3_6" function="sum"
         width="22" precision="9" reset="G_dt" compute="report"
         defaultWidth="110000" defaultHeight="10000" columnFlags="552"
         defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgFLOW3_6Perdt" source="FLOW3_6" function="average"
         width="22" precision="9" reset="G_dt" compute="report"
         defaultWidth="110000" defaultHeight="10000" columnFlags="552"
         defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumTOT_VOL_6Perdt" source="TOT_VOL_6" function="sum"
         width="22" precision="9" reset="G_dt" compute="report"
         defaultWidth="110000" defaultHeight="10000" columnFlags="552"
         defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgTOT_VOL_6Perdt" source="TOT_VOL_6"
         function="average" width="22" precision="9" reset="G_dt"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="552" defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumFLOW1_7Perdt" source="FLOW1_7" function="sum"
         width="22" precision="9" reset="G_dt" compute="report"
         defaultWidth="110000" defaultHeight="10000" columnFlags="552"
         defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgFLOW1_7Perdt" source="FLOW1_7" function="average"
         width="22" precision="9" reset="G_dt" compute="report"
         defaultWidth="110000" defaultHeight="10000" columnFlags="552"
         defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumFLOW2_7Perdt" source="FLOW2_7" function="sum"
         width="22" precision="9" reset="G_dt" compute="report"
         defaultWidth="110000" defaultHeight="10000" columnFlags="552"
         defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgFLOW2_7Perdt" source="FLOW2_7" function="average"
         width="22" precision="9" reset="G_dt" compute="report"
         defaultWidth="110000" defaultHeight="10000" columnFlags="552"
         defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumFLOW3_7Perdt" source="FLOW3_7" function="sum"
         width="22" precision="9" reset="G_dt" compute="report"
         defaultWidth="110000" defaultHeight="10000" columnFlags="552"
         defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgFLOW3_7Perdt" source="FLOW3_7" function="average"
         width="22" precision="9" reset="G_dt" compute="report"
         defaultWidth="110000" defaultHeight="10000" columnFlags="552"
         defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumTOT_VOL_7Perdt" source="TOT_VOL_7" function="sum"
         width="22" precision="9" reset="G_dt" compute="report"
         defaultWidth="110000" defaultHeight="10000" columnFlags="552"
         defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgTOT_VOL_7Perdt" source="TOT_VOL_7"
         function="average" width="22" precision="9" reset="G_dt"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="552" defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumFLOW1_8Perdt" source="FLOW1_8" function="sum"
         width="22" precision="9" reset="G_dt" compute="report"
         defaultWidth="110000" defaultHeight="10000" columnFlags="552"
         defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgFLOW1_8Perdt" source="FLOW1_8" function="average"
         width="22" precision="9" reset="G_dt" compute="report"
         defaultWidth="110000" defaultHeight="10000" columnFlags="552"
         defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumFLOW2_8Perdt" source="FLOW2_8" function="sum"
         width="22" precision="9" reset="G_dt" compute="report"
         defaultWidth="110000" defaultHeight="10000" columnFlags="552"
         defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgFLOW2_8Perdt" source="FLOW2_8" function="average"
         width="22" precision="9" reset="G_dt" compute="report"
         defaultWidth="110000" defaultHeight="10000" columnFlags="552"
         defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumFLOW3_8Perdt" source="FLOW3_8" function="sum"
         width="22" precision="9" reset="G_dt" compute="report"
         defaultWidth="110000" defaultHeight="10000" columnFlags="552"
         defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgFLOW3_8Perdt" source="FLOW3_8" function="average"
         width="22" precision="9" reset="G_dt" compute="report"
         defaultWidth="110000" defaultHeight="10000" columnFlags="552"
         defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumTOT_VOL_8Perdt" source="TOT_VOL_8" function="sum"
         width="22" precision="9" reset="G_dt" compute="report"
         defaultWidth="110000" defaultHeight="10000" columnFlags="552"
         defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgTOT_VOL_8Perdt" source="TOT_VOL_8"
         function="average" width="22" precision="9" reset="G_dt"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="552" defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
      </group>
      <group name="G_FLOW1_1">
        <displayInfo x="1.36255" y="3.81616" width="1.27551" height="1.62695"
        />
        <dataItem name="FLOW1_1" oracleDatatype="number" columnOrder="32"
         width="22" defaultWidth="110000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Flow1 1">
          <dataDescriptor expression="FLOW1_1" descriptiveExpression="FLOW1_1"
           order="4" oracleDatatype="number" width="22" precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="FLOW2_1" oracleDatatype="number" columnOrder="33"
         width="22" defaultWidth="110000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Flow2 1">
          <dataDescriptor expression="FLOW2_1" descriptiveExpression="FLOW2_1"
           order="5" oracleDatatype="number" width="22" precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="FLOW3_1" oracleDatatype="number" columnOrder="34"
         width="22" defaultWidth="110000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Flow3 1">
          <dataDescriptor expression="FLOW3_1" descriptiveExpression="FLOW3_1"
           order="6" oracleDatatype="number" width="22" precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="TOT_VOL_1" oracleDatatype="number" columnOrder="35"
         width="22" defaultWidth="110000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Tot Vol 1">
          <dataDescriptor expression="TOT_VOL_1"
           descriptiveExpression="TOT_VOL_1" order="7" oracleDatatype="number"
           width="22" precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="FLOW1_2" oracleDatatype="number" columnOrder="36"
         width="22" defaultWidth="110000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Flow1 2">
          <dataDescriptor expression="FLOW1_2" descriptiveExpression="FLOW1_2"
           order="8" oracleDatatype="number" width="22" precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="FLOW2_2" oracleDatatype="number" columnOrder="37"
         width="22" defaultWidth="110000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Flow2 2">
          <dataDescriptor expression="FLOW2_2" descriptiveExpression="FLOW2_2"
           order="9" oracleDatatype="number" width="22" precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="FLOW3_2" oracleDatatype="number" columnOrder="38"
         width="22" defaultWidth="110000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Flow3 2">
          <dataDescriptor expression="FLOW3_2" descriptiveExpression="FLOW3_2"
           order="10" oracleDatatype="number" width="22" precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="TOT_VOL_2" oracleDatatype="number" columnOrder="39"
         width="22" defaultWidth="110000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Tot Vol 2">
          <dataDescriptor expression="TOT_VOL_2"
           descriptiveExpression="TOT_VOL_2" order="11"
           oracleDatatype="number" width="22" precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="FLOW1_3" oracleDatatype="number" columnOrder="40"
         width="22" defaultWidth="110000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Flow1 3">
          <dataDescriptor expression="FLOW1_3" descriptiveExpression="FLOW1_3"
           order="12" oracleDatatype="number" width="22" precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="FLOW2_3" oracleDatatype="number" columnOrder="41"
         width="22" defaultWidth="110000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Flow2 3">
          <dataDescriptor expression="FLOW2_3" descriptiveExpression="FLOW2_3"
           order="13" oracleDatatype="number" width="22" precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="FLOW3_3" oracleDatatype="number" columnOrder="42"
         width="22" defaultWidth="110000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Flow3 3">
          <dataDescriptor expression="FLOW3_3" descriptiveExpression="FLOW3_3"
           order="14" oracleDatatype="number" width="22" precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="TOT_VOL_3" oracleDatatype="number" columnOrder="43"
         width="22" defaultWidth="110000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Tot Vol 3">
          <dataDescriptor expression="TOT_VOL_3"
           descriptiveExpression="TOT_VOL_3" order="15"
           oracleDatatype="number" width="22" precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="FLOW1_4" oracleDatatype="number" columnOrder="44"
         width="22" defaultWidth="110000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Flow1 4">
          <dataDescriptor expression="FLOW1_4" descriptiveExpression="FLOW1_4"
           order="16" oracleDatatype="number" width="22" precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="FLOW2_4" oracleDatatype="number" columnOrder="45"
         width="22" defaultWidth="110000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Flow2 4">
          <dataDescriptor expression="FLOW2_4" descriptiveExpression="FLOW2_4"
           order="17" oracleDatatype="number" width="22" precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="FLOW3_4" oracleDatatype="number" columnOrder="46"
         width="22" defaultWidth="110000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Flow3 4">
          <dataDescriptor expression="FLOW3_4" descriptiveExpression="FLOW3_4"
           order="18" oracleDatatype="number" width="22" precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="TOT_VOL_4" oracleDatatype="number" columnOrder="47"
         width="22" defaultWidth="110000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Tot Vol 4">
          <dataDescriptor expression="TOT_VOL_4"
           descriptiveExpression="TOT_VOL_4" order="19"
           oracleDatatype="number" width="22" precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="FLOW1_5" oracleDatatype="number" columnOrder="48"
         width="22" defaultWidth="110000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Flow1 5">
          <dataDescriptor expression="FLOW1_5" descriptiveExpression="FLOW1_5"
           order="20" oracleDatatype="number" width="22" precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="FLOW2_5" oracleDatatype="number" columnOrder="49"
         width="22" defaultWidth="110000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Flow2 5">
          <dataDescriptor expression="FLOW2_5" descriptiveExpression="FLOW2_5"
           order="21" oracleDatatype="number" width="22" precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="FLOW3_5" oracleDatatype="number" columnOrder="50"
         width="22" defaultWidth="110000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Flow3 5">
          <dataDescriptor expression="FLOW3_5" descriptiveExpression="FLOW3_5"
           order="22" oracleDatatype="number" width="22" precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="TOT_VOL_5" oracleDatatype="number" columnOrder="51"
         width="22" defaultWidth="110000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Tot Vol 5">
          <dataDescriptor expression="TOT_VOL_5"
           descriptiveExpression="TOT_VOL_5" order="23"
           oracleDatatype="number" width="22" precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="FLOW1_6" oracleDatatype="number" columnOrder="52"
         width="22" defaultWidth="110000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Flow1 6">
          <dataDescriptor expression="FLOW1_6" descriptiveExpression="FLOW1_6"
           order="24" oracleDatatype="number" width="22" precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="FLOW2_6" oracleDatatype="number" columnOrder="53"
         width="22" defaultWidth="110000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Flow2 6">
          <dataDescriptor expression="FLOW2_6" descriptiveExpression="FLOW2_6"
           order="25" oracleDatatype="number" width="22" precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="FLOW3_6" oracleDatatype="number" columnOrder="54"
         width="22" defaultWidth="110000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Flow3 6">
          <dataDescriptor expression="FLOW3_6" descriptiveExpression="FLOW3_6"
           order="26" oracleDatatype="number" width="22" precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="TOT_VOL_6" oracleDatatype="number" columnOrder="55"
         width="22" defaultWidth="110000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Tot Vol 6">
          <dataDescriptor expression="TOT_VOL_6"
           descriptiveExpression="TOT_VOL_6" order="27"
           oracleDatatype="number" width="22" precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="FLOW1_7" oracleDatatype="number" columnOrder="56"
         width="22" defaultWidth="110000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Flow1 7">
          <dataDescriptor expression="FLOW1_7" descriptiveExpression="FLOW1_7"
           order="28" oracleDatatype="number" width="22" precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="FLOW2_7" oracleDatatype="number" columnOrder="57"
         width="22" defaultWidth="110000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Flow2 7">
          <dataDescriptor expression="FLOW2_7" descriptiveExpression="FLOW2_7"
           order="29" oracleDatatype="number" width="22" precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="FLOW3_7" oracleDatatype="number" columnOrder="58"
         width="22" defaultWidth="110000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Flow3 7">
          <dataDescriptor expression="FLOW3_7" descriptiveExpression="FLOW3_7"
           order="30" oracleDatatype="number" width="22" precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="TOT_VOL_7" oracleDatatype="number" columnOrder="59"
         width="22" defaultWidth="110000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Tot Vol 7">
          <dataDescriptor expression="TOT_VOL_7"
           descriptiveExpression="TOT_VOL_7" order="31"
           oracleDatatype="number" width="22" precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="FLOW1_8" oracleDatatype="number" columnOrder="60"
         width="22" defaultWidth="110000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Flow1 8">
          <dataDescriptor expression="FLOW1_8" descriptiveExpression="FLOW1_8"
           order="32" oracleDatatype="number" width="22" precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="FLOW2_8" oracleDatatype="number" columnOrder="61"
         width="22" defaultWidth="110000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Flow2 8">
          <dataDescriptor expression="FLOW2_8" descriptiveExpression="FLOW2_8"
           order="33" oracleDatatype="number" width="22" precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="FLOW3_8" oracleDatatype="number" columnOrder="62"
         width="22" defaultWidth="110000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Flow3 8">
          <dataDescriptor expression="FLOW3_8" descriptiveExpression="FLOW3_8"
           order="34" oracleDatatype="number" width="22" precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="time" datatype="vchar2" columnOrder="31" width="4"
         defaultWidth="40000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Time">
          <dataDescriptor expression="time_val" descriptiveExpression="TIME"
           order="3" width="4"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="TOT_VOL_8" oracleDatatype="number" columnOrder="63"
         width="22" defaultWidth="110000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Tot Vol 8">
          <dataDescriptor expression="TOT_VOL_8"
           descriptiveExpression="TOT_VOL_8" order="35"
           oracleDatatype="number" width="22" precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_6">
      <select>
      <![CDATA[select to_char(date_val,'dd-MON-rr') dtv, line_break, sum(flow1_1),sum(flow2_1),sum(flow3_1),sum(tot_vol_1),sum(flow1_2),sum(flow2_2),sum(flow3_2),sum(tot_vol_2),sum(flow1_3),sum(flow2_3),sum(flow3_3),sum(tot_vol_3),sum(flow1_4),sum(flow2_4),sum(flow3_4),sum(tot_vol_4),sum(flow1_5),sum(flow2_5),sum(flow3_5),sum(tot_vol_5),sum(flow1_6),sum(flow2_6),sum(flow3_6),sum(tot_vol_6),sum(flow1_7),sum(flow2_7),sum(flow3_7),sum(tot_vol_7),sum(flow1_8),sum(flow2_8),sum(flow3_8),sum(tot_vol_8) from ROAD_SAFETY_DATA_TT187_PREF 
group by to_char(date_val,'dd-MON-rr'), line_break order by 1 asc]]>
      </select>
      <displayInfo x="3.65002" y="1.00000" width="0.69995" height="0.19995"/>
      <group name="G_to_char_date_val_dd_MON_rr_">
        <displayInfo x="3.10242" y="1.66455" width="1.79626" height="1.62695"
        />
        <formula name="CF_Overall_Summc" source="cf_overall_summcformula"
         datatype="number" width="20" precision="10" defaultWidth="120000"
         defaultHeight="10000" columnFlags="16"
         defaultLabel="Cf Overall Summc" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_Overall_Sumlight"
         source="cf_overall_sumlightformula" datatype="number" width="20"
         precision="10" defaultWidth="120000" defaultHeight="10000"
         columnFlags="16" defaultLabel="Cf Overall Sumlight" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_Overall_Sumheavy"
         source="cf_overall_sumheavyformula" datatype="number" width="20"
         precision="10" defaultWidth="120000" defaultHeight="10000"
         columnFlags="16" defaultLabel="Cf Overall Sumheavy" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_Overall_Sumtotal"
         source="cf_overall_sumtotalformula" datatype="number" width="20"
         precision="10" defaultWidth="120000" defaultHeight="10000"
         columnFlags="16" defaultLabel="Cf Overall Sumtotal" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <dataItem name="sum_flow1_1_" oracleDatatype="number"
         columnOrder="298" width="22" defaultWidth="90000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Sum Flow1 1">
          <dataDescriptor expression="sum ( flow1_1 )"
           descriptiveExpression="SUM(FLOW1_1)" order="3"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="sum_flow2_1_" oracleDatatype="number"
         columnOrder="299" width="22" defaultWidth="90000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Sum Flow2 1">
          <dataDescriptor expression="sum ( flow2_1 )"
           descriptiveExpression="SUM(FLOW2_1)" order="4"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="sum_flow3_1_" oracleDatatype="number"
         columnOrder="300" width="22" defaultWidth="90000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Sum Flow3 1">
          <dataDescriptor expression="sum ( flow3_1 )"
           descriptiveExpression="SUM(FLOW3_1)" order="5"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="sum_tot_vol_1_" oracleDatatype="number"
         columnOrder="301" width="22" defaultWidth="90000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Sum Tot Vol 1">
          <dataDescriptor expression="sum ( tot_vol_1 )"
           descriptiveExpression="SUM(TOT_VOL_1)" order="6"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="sum_flow1_2_" oracleDatatype="number"
         columnOrder="302" width="22" defaultWidth="90000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Sum Flow1 2">
          <dataDescriptor expression="sum ( flow1_2 )"
           descriptiveExpression="SUM(FLOW1_2)" order="7"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="sum_flow2_2_" oracleDatatype="number"
         columnOrder="303" width="22" defaultWidth="90000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Sum Flow2 2">
          <dataDescriptor expression="sum ( flow2_2 )"
           descriptiveExpression="SUM(FLOW2_2)" order="8"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="sum_flow3_2_" oracleDatatype="number"
         columnOrder="304" width="22" defaultWidth="90000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Sum Flow3 2">
          <dataDescriptor expression="sum ( flow3_2 )"
           descriptiveExpression="SUM(FLOW3_2)" order="9"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="sum_tot_vol_2_" oracleDatatype="number"
         columnOrder="305" width="22" defaultWidth="90000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Sum Tot Vol 2">
          <dataDescriptor expression="sum ( tot_vol_2 )"
           descriptiveExpression="SUM(TOT_VOL_2)" order="10"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="sum_flow1_3_" oracleDatatype="number"
         columnOrder="306" width="22" defaultWidth="90000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Sum Flow1 3">
          <dataDescriptor expression="sum ( flow1_3 )"
           descriptiveExpression="SUM(FLOW1_3)" order="11"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="sum_flow2_3_" oracleDatatype="number"
         columnOrder="307" width="22" defaultWidth="90000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Sum Flow2 3">
          <dataDescriptor expression="sum ( flow2_3 )"
           descriptiveExpression="SUM(FLOW2_3)" order="12"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="sum_flow3_3_" oracleDatatype="number"
         columnOrder="308" width="22" defaultWidth="90000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Sum Flow3 3">
          <dataDescriptor expression="sum ( flow3_3 )"
           descriptiveExpression="SUM(FLOW3_3)" order="13"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="sum_tot_vol_3_" oracleDatatype="number"
         columnOrder="309" width="22" defaultWidth="90000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Sum Tot Vol 3">
          <dataDescriptor expression="sum ( tot_vol_3 )"
           descriptiveExpression="SUM(TOT_VOL_3)" order="14"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="sum_flow1_4_" oracleDatatype="number"
         columnOrder="310" width="22" defaultWidth="90000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Sum Flow1 4">
          <dataDescriptor expression="sum ( flow1_4 )"
           descriptiveExpression="SUM(FLOW1_4)" order="15"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="sum_flow2_4_" oracleDatatype="number"
         columnOrder="311" width="22" defaultWidth="90000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Sum Flow2 4">
          <dataDescriptor expression="sum ( flow2_4 )"
           descriptiveExpression="SUM(FLOW2_4)" order="16"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="sum_flow3_4_" oracleDatatype="number"
         columnOrder="312" width="22" defaultWidth="90000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Sum Flow3 4">
          <dataDescriptor expression="sum ( flow3_4 )"
           descriptiveExpression="SUM(FLOW3_4)" order="17"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="sum_tot_vol_4_" oracleDatatype="number"
         columnOrder="313" width="22" defaultWidth="90000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Sum Tot Vol 4">
          <dataDescriptor expression="sum ( tot_vol_4 )"
           descriptiveExpression="SUM(TOT_VOL_4)" order="18"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="sum_flow1_5_" oracleDatatype="number"
         columnOrder="314" width="22" defaultWidth="90000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Sum Flow1 5">
          <dataDescriptor expression="sum ( flow1_5 )"
           descriptiveExpression="SUM(FLOW1_5)" order="19"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="sum_flow2_5_" oracleDatatype="number"
         columnOrder="315" width="22" defaultWidth="90000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Sum Flow2 5">
          <dataDescriptor expression="sum ( flow2_5 )"
           descriptiveExpression="SUM(FLOW2_5)" order="20"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="sum_flow3_5_" oracleDatatype="number"
         columnOrder="316" width="22" defaultWidth="90000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Sum Flow3 5">
          <dataDescriptor expression="sum ( flow3_5 )"
           descriptiveExpression="SUM(FLOW3_5)" order="21"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="sum_tot_vol_5_" oracleDatatype="number"
         columnOrder="317" width="22" defaultWidth="90000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Sum Tot Vol 5">
          <dataDescriptor expression="sum ( tot_vol_5 )"
           descriptiveExpression="SUM(TOT_VOL_5)" order="22"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="sum_flow1_6_" oracleDatatype="number"
         columnOrder="318" width="22" defaultWidth="90000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Sum Flow1 6">
          <dataDescriptor expression="sum ( flow1_6 )"
           descriptiveExpression="SUM(FLOW1_6)" order="23"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="sum_flow2_6_" oracleDatatype="number"
         columnOrder="319" width="22" defaultWidth="90000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Sum Flow2 6">
          <dataDescriptor expression="sum ( flow2_6 )"
           descriptiveExpression="SUM(FLOW2_6)" order="24"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="sum_flow3_6_" oracleDatatype="number"
         columnOrder="320" width="22" defaultWidth="90000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Sum Flow3 6">
          <dataDescriptor expression="sum ( flow3_6 )"
           descriptiveExpression="SUM(FLOW3_6)" order="25"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="sum_tot_vol_6_" oracleDatatype="number"
         columnOrder="321" width="22" defaultWidth="90000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Sum Tot Vol 6">
          <dataDescriptor expression="sum ( tot_vol_6 )"
           descriptiveExpression="SUM(TOT_VOL_6)" order="26"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="sum_flow1_7_" oracleDatatype="number"
         columnOrder="322" width="22" defaultWidth="90000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Sum Flow1 7">
          <dataDescriptor expression="sum ( flow1_7 )"
           descriptiveExpression="SUM(FLOW1_7)" order="27"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="sum_flow2_7_" oracleDatatype="number"
         columnOrder="323" width="22" defaultWidth="90000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Sum Flow2 7">
          <dataDescriptor expression="sum ( flow2_7 )"
           descriptiveExpression="SUM(FLOW2_7)" order="28"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="sum_flow3_7_" oracleDatatype="number"
         columnOrder="324" width="22" defaultWidth="90000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Sum Flow3 7">
          <dataDescriptor expression="sum ( flow3_7 )"
           descriptiveExpression="SUM(FLOW3_7)" order="29"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="sum_tot_vol_7_" oracleDatatype="number"
         columnOrder="325" width="22" defaultWidth="90000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Sum Tot Vol 7">
          <dataDescriptor expression="sum ( tot_vol_7 )"
           descriptiveExpression="SUM(TOT_VOL_7)" order="30"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="sum_flow1_8_" oracleDatatype="number"
         columnOrder="326" width="22" defaultWidth="90000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Sum Flow1 8">
          <dataDescriptor expression="sum ( flow1_8 )"
           descriptiveExpression="SUM(FLOW1_8)" order="31"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="sum_flow2_8_" oracleDatatype="number"
         columnOrder="327" width="22" defaultWidth="90000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Sum Flow2 8">
          <dataDescriptor expression="sum ( flow2_8 )"
           descriptiveExpression="SUM(FLOW2_8)" order="32"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="sum_flow3_8_" oracleDatatype="number"
         columnOrder="328" width="22" defaultWidth="90000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Sum Flow3 8">
          <dataDescriptor expression="sum ( flow3_8 )"
           descriptiveExpression="SUM(FLOW3_8)" order="33"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="dtv" datatype="vchar2" columnOrder="297" width="9"
         defaultWidth="90000" defaultHeight="10000" columnFlags="1"
         defaultLabel="To Char Date Val Dd Mon Rr">
          <xmlSettings xmlTag="TO_CHAR_DATE_VAL_DD_MON_RR_"/>
          <dataDescriptor
           expression="to_char ( date_val , &apos;dd-MON-rr&apos; )"
           descriptiveExpression="DTV" order="1" width="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="sum_tot_vol_8_" oracleDatatype="number"
         columnOrder="329" width="22" defaultWidth="90000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Sum Tot Vol 8">
          <dataDescriptor expression="sum ( tot_vol_8 )"
           descriptiveExpression="SUM(TOT_VOL_8)" order="34"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="line_break1" datatype="vchar2" columnOrder="347"
         width="20" defaultWidth="100000" defaultHeight="10000"
         columnFlags="33" defaultLabel="Line Break1">
          <dataDescriptor expression="line_break"
           descriptiveExpression="LINE_BREAK" order="2" width="20"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
    </dataSource>
    <summary name="SumFLOW1_1PerReport" source="FLOW1_1" function="sum"
     width="22" precision="9" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Total:">
      <displayInfo x="0.00000" y="0.00000" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="SumFLOW3_3PerReport" source="FLOW3_3" function="sum"
     width="22" precision="9" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Total:">
      <displayInfo x="0.00000" y="0.19995" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="SumFLOW1_6PerReport" source="FLOW1_6" function="sum"
     width="22" precision="9" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Total:">
      <displayInfo x="0.00000" y="0.39990" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="SumFLOW3_8PerReport" source="FLOW3_8" function="sum"
     width="22" precision="9" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Total:">
      <displayInfo x="0.00000" y="0.59985" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="AvgFLOW1_1PerReport" source="FLOW1_1" function="average"
     width="22" precision="9" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Average:">
      <displayInfo x="0.79993" y="0.00000" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="AvgFLOW3_3PerReport" source="FLOW3_3" function="average"
     width="22" precision="9" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Average:">
      <displayInfo x="0.79993" y="0.19995" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="AvgFLOW1_6PerReport" source="FLOW1_6" function="average"
     width="22" precision="9" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Average:">
      <displayInfo x="0.79993" y="0.39990" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="AvgFLOW3_8PerReport" source="FLOW3_8" function="average"
     width="22" precision="9" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Average:">
      <displayInfo x="0.79993" y="0.59985" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="SumFLOW2_1PerReport" source="FLOW2_1" function="sum"
     width="22" precision="9" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Total:">
      <displayInfo x="1.59985" y="0.00000" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="SumTOT_VOL_3PerReport" source="TOT_VOL_3" function="sum"
     width="22" precision="9" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Total:">
      <displayInfo x="1.59985" y="0.19995" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="SumFLOW2_6PerReport" source="FLOW2_6" function="sum"
     width="22" precision="9" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Total:">
      <displayInfo x="1.59985" y="0.39990" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="SumTOT_VOL_8PerReport" source="TOT_VOL_8" function="sum"
     width="22" precision="9" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Total:">
      <displayInfo x="1.59985" y="0.59985" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="AvgFLOW2_1PerReport" source="FLOW2_1" function="average"
     width="22" precision="9" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Average:">
      <displayInfo x="2.39978" y="0.00000" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="AvgTOT_VOL_3PerReport" source="TOT_VOL_3"
     function="average" width="22" precision="9" reset="report"
     compute="report" defaultWidth="110000" defaultHeight="10000"
     columnFlags="552" defaultLabel="Average:">
      <displayInfo x="2.39978" y="0.19995" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="AvgFLOW2_6PerReport" source="FLOW2_6" function="average"
     width="22" precision="9" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Average:">
      <displayInfo x="2.39978" y="0.39990" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="AvgTOT_VOL_8PerReport" source="TOT_VOL_8"
     function="average" width="22" precision="9" reset="report"
     compute="report" defaultWidth="110000" defaultHeight="10000"
     columnFlags="552" defaultLabel="Average:">
      <displayInfo x="2.39978" y="0.59985" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="SumFLOW3_1PerReport" source="FLOW3_1" function="sum"
     width="22" precision="9" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Total:">
      <displayInfo x="3.19971" y="0.00000" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="SumFLOW1_4PerReport" source="FLOW1_4" function="sum"
     width="22" precision="9" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Total:">
      <displayInfo x="3.19971" y="0.19995" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="SumFLOW3_6PerReport" source="FLOW3_6" function="sum"
     width="22" precision="9" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Total:">
      <displayInfo x="3.19971" y="0.39990" width="0.79993" height="0.19995"/>
    </summary>
    <formula name="AvgTime_CF_Overall_Sumheavy"
     source="avgtime_cf_overall_sumheavyfor" datatype="number" width="20"
     precision="10" defaultWidth="0" defaultHeight="0" columnFlags="16"
     breakOrder="none">
      <displayInfo x="3.58337" y="5.97913" width="1.38538" height="0.19995"/>
    </formula>
    <summary name="SumCF_Overall_Sumtotal" source="CF_Sumtotal" function="sum"
     width="20" precision="10" reset="report" compute="report"
     defaultWidth="0" defaultHeight="0" columnFlags="8">
      <displayInfo x="3.59363" y="6.29175" width="1.38550" height="0.19995"/>
    </summary>
    <formula name="AvgCF_Overall_Sumtotal"
     source="avgcf_overall_sumtotalformula" datatype="number" width="20"
     precision="10" defaultWidth="0" defaultHeight="0" columnFlags="16"
     breakOrder="none">
      <displayInfo x="3.59375" y="6.59387" width="1.38538" height="0.19995"/>
    </formula>
    <formula name="AvgCF_Overall_Summc" source="avgcf_overall_summcformula"
     datatype="number" width="20" precision="10" defaultWidth="0"
     defaultHeight="0" columnFlags="16" breakOrder="none">
      <displayInfo x="3.60413" y="4.01074" width="1.38550" height="0.19995"/>
    </formula>
    <summary name="SumCF_Overall_Sumlight" source="CF_Overall_Sumlight"
     function="sum" width="20" precision="10" reset="report" compute="report"
     defaultWidth="0" defaultHeight="0" columnFlags="8">
      <displayInfo x="3.60413" y="4.53125" width="1.39587" height="0.19995"/>
    </summary>
    <formula name="AvgCF_Overall_Sumheavy"
     source="avgcf_overall_sumheavyformula" datatype="number" width="20"
     precision="10" defaultWidth="0" defaultHeight="0" columnFlags="16"
     breakOrder="none">
      <displayInfo x="3.60413" y="5.67712" width="1.36462" height="0.19995"/>
    </formula>
    <formula name="AvgTime_CF_Overall_Sumtotal"
     source="avgtime_cf_overall_sumtotalfor" datatype="number" width="20"
     precision="10" defaultWidth="0" defaultHeight="0" columnFlags="16"
     breakOrder="none">
      <displayInfo x="3.60413" y="6.92712" width="1.37500" height="0.19995"/>
    </formula>
    <formula name="AvgTime_CF_Overall_Summc"
     source="avgtime_cf_overall_summcformul" datatype="number" width="20"
     precision="10" defaultWidth="0" defaultHeight="0" columnFlags="16"
     breakOrder="none">
      <displayInfo x="3.60425" y="4.26050" width="1.38538" height="0.19995"/>
    </formula>
    <summary name="SumCF_Overall_Summc" source="CF_Overall_Summc"
     function="sum" width="20" precision="10" reset="report" compute="report"
     defaultWidth="0" defaultHeight="0" columnFlags="8">
      <displayInfo x="3.61450" y="3.73950" width="1.37512" height="0.19995"/>
    </summary>
    <summary name="SumCF_Overall_Sumheavy" source="CF_Overall_Sumheavy"
     function="sum" width="20" precision="10" reset="report" compute="report"
     defaultWidth="0" defaultHeight="0" columnFlags="8">
      <displayInfo x="3.61462" y="5.37500" width="1.35413" height="0.19995"/>
    </summary>
    <formula name="AvgCF_Overall_Sumlight"
     source="avgcf_overall_sumlightformula" datatype="number" width="20"
     precision="10" defaultWidth="0" defaultHeight="0" columnFlags="16"
     breakOrder="none">
      <displayInfo x="3.62500" y="4.82300" width="1.36462" height="0.19995"/>
    </formula>
    <formula name="AvgTime_CF_Overall_Sumlight"
     source="avgtime_cf_overall_sumlightfor" datatype="number" width="20"
     precision="10" defaultWidth="0" defaultHeight="0" columnFlags="16"
     breakOrder="none">
      <displayInfo x="3.62500" y="5.09375" width="1.33337" height="0.19995"/>
    </formula>
    <summary name="AvgFLOW3_1PerReport" source="FLOW3_1" function="average"
     width="22" precision="9" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Average:">
      <displayInfo x="3.99963" y="0.00000" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="AvgFLOW1_4PerReport" source="FLOW1_4" function="average"
     width="22" precision="9" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Average:">
      <displayInfo x="3.99963" y="0.19995" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="AvgFLOW3_6PerReport" source="FLOW3_6" function="average"
     width="22" precision="9" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Average:">
      <displayInfo x="3.99963" y="0.39990" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="SumTOT_VOL_1PerReport" source="TOT_VOL_1" function="sum"
     width="22" precision="9" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Total:">
      <displayInfo x="4.79956" y="0.00000" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="SumFLOW2_4PerReport" source="FLOW2_4" function="sum"
     width="22" precision="9" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Total:">
      <displayInfo x="4.79956" y="0.19995" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="SumTOT_VOL_6PerReport" source="TOT_VOL_6" function="sum"
     width="22" precision="9" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Total:">
      <displayInfo x="4.79956" y="0.39990" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="count_date_PerReport" source="dt" function="count"
     width="20" precision="10" reset="report" compute="report"
     defaultWidth="0" defaultHeight="0" columnFlags="8"
     defaultLabel="Count Date Perreport">
      <displayInfo x="5.55212" y="1.26038" width="1.65405" height="0.19995"/>
    </summary>
    <summary name="count_time_PerReport" source="time" function="count"
     width="20" precision="10" reset="report" compute="report"
     defaultWidth="0" defaultHeight="0" columnFlags="8">
      <displayInfo x="5.55212" y="1.62500" width="1.65625" height="0.19995"/>
    </summary>
    <summary name="AvgTOT_VOL_1PerReport" source="TOT_VOL_1"
     function="average" width="22" precision="9" reset="report"
     compute="report" defaultWidth="110000" defaultHeight="10000"
     columnFlags="552" defaultLabel="Average:">
      <displayInfo x="5.59949" y="0.00000" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="AvgFLOW2_4PerReport" source="FLOW2_4" function="average"
     width="22" precision="9" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Average:">
      <displayInfo x="5.59949" y="0.19995" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="AvgTOT_VOL_6PerReport" source="TOT_VOL_6"
     function="average" width="22" precision="9" reset="report"
     compute="report" defaultWidth="110000" defaultHeight="10000"
     columnFlags="552" defaultLabel="Average:">
      <displayInfo x="5.59949" y="0.39990" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="SumFLOW1_2PerReport" source="FLOW1_2" function="sum"
     width="22" precision="9" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Total:">
      <displayInfo x="6.39941" y="0.00000" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="SumFLOW3_4PerReport" source="FLOW3_4" function="sum"
     width="22" precision="9" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Total:">
      <displayInfo x="6.39941" y="0.19995" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="SumFLOW1_7PerReport" source="FLOW1_7" function="sum"
     width="22" precision="9" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Total:">
      <displayInfo x="6.39941" y="0.39990" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="AvgFLOW1_2PerReport" source="FLOW1_2" function="average"
     width="22" precision="9" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Average:">
      <displayInfo x="7.19934" y="0.00000" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="AvgFLOW3_4PerReport" source="FLOW3_4" function="average"
     width="22" precision="9" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Average:">
      <displayInfo x="7.19934" y="0.19995" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="AvgFLOW1_7PerReport" source="FLOW1_7" function="average"
     width="22" precision="9" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Average:">
      <displayInfo x="7.19934" y="0.39990" width="0.79993" height="0.19995"/>
    </summary>
    <formula name="CF_SDATE" source="cf_dateformula" datatype="character"
     width="20" precision="10" defaultWidth="0" defaultHeight="0"
     columnFlags="16" breakOrder="none">
      <displayInfo x="7.34387" y="5.72913" width="0.79993" height="0.19995"/>
    </formula>
    <formula name="CF_datasource" source="cf_datasourceformula"
     datatype="character" width="50" precision="50" defaultWidth="0"
     defaultHeight="0" columnFlags="16" breakOrder="none">
      <displayInfo x="7.35217" y="6.26050" width="0.79993" height="0.19995"/>
    </formula>
    <formula name="CF_EDATE" source="cf_edateformula" datatype="character"
     width="20" precision="10" defaultWidth="0" defaultHeight="0"
     columnFlags="16" breakOrder="none">
      <displayInfo x="7.35425" y="5.96863" width="0.79993" height="0.19995"/>
    </formula>
    <formula name="CF_locdesc" source="cf_locdescformula" datatype="character"
     width="200" precision="200" defaultWidth="0" defaultHeight="0"
     columnFlags="16" breakOrder="none">
      <displayInfo x="7.36450" y="6.56238" width="0.79993" height="0.19995"/>
    </formula>
    <summary name="SumFLOW2_2PerReport" source="FLOW2_2" function="sum"
     width="22" precision="9" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Total:">
      <displayInfo x="7.99927" y="0.00000" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="SumTOT_VOL_4PerReport" source="TOT_VOL_4" function="sum"
     width="22" precision="9" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Total:">
      <displayInfo x="7.99927" y="0.19995" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="SumFLOW2_7PerReport" source="FLOW2_7" function="sum"
     width="22" precision="9" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Total:">
      <displayInfo x="7.99927" y="0.39990" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="AvgFLOW2_2PerReport" source="FLOW2_2" function="average"
     width="22" precision="9" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Average:">
      <displayInfo x="8.79919" y="0.00000" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="AvgTOT_VOL_4PerReport" source="TOT_VOL_4"
     function="average" width="22" precision="9" reset="report"
     compute="report" defaultWidth="110000" defaultHeight="10000"
     columnFlags="552" defaultLabel="Average:">
      <displayInfo x="8.79919" y="0.19995" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="AvgFLOW2_7PerReport" source="FLOW2_7" function="average"
     width="22" precision="9" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Average:">
      <displayInfo x="8.79919" y="0.39990" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="SumFLOW3_2PerReport" source="FLOW3_2" function="sum"
     width="22" precision="9" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Total:">
      <displayInfo x="9.59912" y="0.00000" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="SumFLOW1_5PerReport" source="FLOW1_5" function="sum"
     width="22" precision="9" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Total:">
      <displayInfo x="9.59912" y="0.19995" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="SumFLOW3_7PerReport" source="FLOW3_7" function="sum"
     width="22" precision="9" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Total:">
      <displayInfo x="9.59912" y="0.39990" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="AvgFLOW3_2PerReport" source="FLOW3_2" function="average"
     width="22" precision="9" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Average:">
      <displayInfo x="10.39905" y="0.00000" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="AvgFLOW1_5PerReport" source="FLOW1_5" function="average"
     width="22" precision="9" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Average:">
      <displayInfo x="10.39905" y="0.19995" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="AvgFLOW3_7PerReport" source="FLOW3_7" function="average"
     width="22" precision="9" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Average:">
      <displayInfo x="10.39905" y="0.39990" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="SumTOT_VOL_2PerReport" source="TOT_VOL_2" function="sum"
     width="22" precision="9" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Total:">
      <displayInfo x="11.19897" y="0.00000" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="SumFLOW2_5PerReport" source="FLOW2_5" function="sum"
     width="22" precision="9" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Total:">
      <displayInfo x="11.19897" y="0.19995" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="SumTOT_VOL_7PerReport" source="TOT_VOL_7" function="sum"
     width="22" precision="9" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Total:">
      <displayInfo x="11.19897" y="0.39990" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="AvgTOT_VOL_2PerReport" source="TOT_VOL_2"
     function="average" width="22" precision="9" reset="report"
     compute="report" defaultWidth="110000" defaultHeight="10000"
     columnFlags="552" defaultLabel="Average:">
      <displayInfo x="11.99890" y="0.00000" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="AvgFLOW2_5PerReport" source="FLOW2_5" function="average"
     width="22" precision="9" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Average:">
      <displayInfo x="11.99890" y="0.19995" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="AvgTOT_VOL_7PerReport" source="TOT_VOL_7"
     function="average" width="22" precision="9" reset="report"
     compute="report" defaultWidth="110000" defaultHeight="10000"
     columnFlags="552" defaultLabel="Average:">
      <displayInfo x="11.99890" y="0.39990" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="SumFLOW1_3PerReport" source="FLOW1_3" function="sum"
     width="22" precision="9" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Total:">
      <displayInfo x="12.79883" y="0.00000" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="SumFLOW3_5PerReport" source="FLOW3_5" function="sum"
     width="22" precision="9" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Total:">
      <displayInfo x="12.79883" y="0.19995" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="SumFLOW1_8PerReport" source="FLOW1_8" function="sum"
     width="22" precision="9" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Total:">
      <displayInfo x="12.79883" y="0.39990" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="AvgFLOW1_3PerReport" source="FLOW1_3" function="average"
     width="22" precision="9" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Average:">
      <displayInfo x="13.59875" y="0.00000" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="AvgFLOW3_5PerReport" source="FLOW3_5" function="average"
     width="22" precision="9" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Average:">
      <displayInfo x="13.59875" y="0.19995" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="AvgFLOW1_8PerReport" source="FLOW1_8" function="average"
     width="22" precision="9" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Average:">
      <displayInfo x="13.59875" y="0.39990" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="SumFLOW2_3PerReport" source="FLOW2_3" function="sum"
     width="22" precision="9" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Total:">
      <displayInfo x="14.39868" y="0.00000" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="SumTOT_VOL_5PerReport" source="TOT_VOL_5" function="sum"
     width="22" precision="9" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Total:">
      <displayInfo x="14.39868" y="0.19995" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="SumFLOW2_8PerReport" source="FLOW2_8" function="sum"
     width="22" precision="9" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Total:">
      <displayInfo x="14.39868" y="0.39990" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="AvgFLOW2_3PerReport" source="FLOW2_3" function="average"
     width="22" precision="9" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Average:">
      <displayInfo x="15.19861" y="0.00000" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="AvgTOT_VOL_5PerReport" source="TOT_VOL_5"
     function="average" width="22" precision="9" reset="report"
     compute="report" defaultWidth="110000" defaultHeight="10000"
     columnFlags="552" defaultLabel="Average:">
      <displayInfo x="15.19861" y="0.19995" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="AvgFLOW2_8PerReport" source="FLOW2_8" function="average"
     width="22" precision="9" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Average:">
      <displayInfo x="15.19861" y="0.39990" width="0.79993" height="0.19995"/>
    </summary>
  </data>
  <programUnits>
    <function name="beforereport">
      <textSource>
      <![CDATA[function BeforeReport return boolean is
begin
   --sp_rdseu701_exway(:p_sroad_id,:p_det_id,:p_sdate,:p_edate);
   SP_RD_SFTY_EXWAY_TT187_PREF(:p_sroad_id,:p_det_id,:p_sdate,:p_edate,:p_sellane,:p_selintervaltype);
  return (TRUE);
end;]]>
      </textSource>
    </function>
    <function name="cf_dateformula" returnType="character">
      <textSource>
      <![CDATA[function CF_DATEFormula return Char is
begin
  return to_char(:p_sdate,'dd/mm/yy');
end;]]>
      </textSource>
    </function>
    <function name="cf_edateformula" returnType="character">
      <textSource>
      <![CDATA[function CF_EDATEFormula return Char is
begin
  return to_char(:p_edate,'dd/mm/yy');
end;]]>
      </textSource>
    </function>
    <function name="cf_locdescformula" returnType="character">
      <textSource>
      <![CDATA[function CF_locdescFormula return Char is 
l_desc char(200);
begin 
	l_desc:='';
	if :P_SROAD_ID = 'WVT' or :P_SROAD_ID = 'FCT' then 
		select loc_desc into l_desc from gis_st_camera where eqt_id = :P_DET_ID;
	elsif :P_SROAD_ID = 'KPE' then 	
		select loc_desc into l_desc from GIS_KPE_OPEN_AIDC where eqt_id = :P_DET_ID;
	elsif :P_SROAD_ID = 'MCE' then 	
		select loc_desc into l_desc from GIS_KPE_OPEN_AIDC where eqt_id = :P_DET_ID;	
	else  
		select loc_desc into l_desc from gis_fels_traffic_attr where eqt_id = :P_DET_ID;
	end if;
	 return l_desc;
end;]]>
      </textSource>
    </function>
    <function name="cf_datasourceformula" returnType="character">
      <textSource>
      <![CDATA[function CF_datasourceFormula return Char is 
l_desc char(50);
begin 
	l_desc:='';
	if :P_SROAD_ID in ('WVT','FCT','TUN') then 
		l_desc:='Short Tunnel';
	elsif :P_SROAD_ID = 'KPE' then 	
		l_desc:='KPE';
	elsif :P_SROAD_ID = 'MCE' then 	
		l_desc:='MCE';
	else  
		l_desc:='EMAS';
	end if;
	 return l_desc;
end;]]>
      </textSource>
    </function>
    <function name="cf_1formula" returnType="number">
      <textSource>
      <![CDATA[function CF_1Formula return Number is
begin
    return(:SumFLOW1_1Perline_break / :count_date_PerReport);
end;]]>
      </textSource>
    </function>
    <function name="cf_2formula" returnType="number">
      <textSource>
      <![CDATA[function CF_2Formula return Number is
begin
  return(:SumFLOW2_1Perline_break / :count_date_PerReport);
end;]]>
      </textSource>
    </function>
    <function name="cf_20formula" returnType="number">
      <textSource>
      <![CDATA[function CF_20Formula return Number is
begin
  return(:SumTOT_VOL_5Perline_break / :count_date_PerReport);
end;]]>
      </textSource>
    </function>
    <function name="cf_3formula" returnType="number">
      <textSource>
      <![CDATA[function CF_3Formula return Number is
begin
  return(:SumFLOW3_1Perline_break / :count_date_PerReport);
end;]]>
      </textSource>
    </function>
    <function name="cf_4formula" returnType="number">
      <textSource>
      <![CDATA[function CF_4Formula return Number is
begin
  return(:SumTOT_VOL_1Perline_break / :count_date_PerReport);
end;]]>
      </textSource>
    </function>
    <function name="cf_5formula" returnType="number">
      <textSource>
      <![CDATA[function CF_5Formula return Number is
begin
    return(:SumFLOW1_2Perline_break / :count_date_PerReport);
end;]]>
      </textSource>
    </function>
    <function name="cf_6formula" returnType="number">
      <textSource>
      <![CDATA[function CF_6Formula return Number is
begin
  return(:SumFLOW2_2Perline_break / :count_date_PerReport);
end;]]>
      </textSource>
    </function>
    <function name="cf_7formula" returnType="number">
      <textSource>
      <![CDATA[function CF_7Formula return Number is
begin
  return(:SumFLOW3_2Perline_break / :count_date_PerReport);
end;]]>
      </textSource>
    </function>
    <function name="cf_8formula" returnType="number">
      <textSource>
      <![CDATA[function CF_8Formula return Number is
begin
  return(:SumTOT_VOL_2Perline_break / :count_date_PerReport);
end;]]>
      </textSource>
    </function>
    <function name="cf_9formula" returnType="number">
      <textSource>
      <![CDATA[function CF_9Formula return Number is
begin
    return(:SumFLOW1_3Perline_break / :count_date_PerReport);
end;]]>
      </textSource>
    </function>
    <function name="cf_10formula" returnType="number">
      <textSource>
      <![CDATA[function CF_10Formula return Number is
begin
  return(:SumFLOW2_3Perline_break / :count_date_PerReport);
end;]]>
      </textSource>
    </function>
    <function name="cf_11formula" returnType="number">
      <textSource>
      <![CDATA[function CF_11Formula return Number is
begin
  return(:SumFLOW3_3Perline_break / :count_date_PerReport);
end;]]>
      </textSource>
    </function>
    <function name="cf_12formula" returnType="number">
      <textSource>
      <![CDATA[function CF_12Formula return Number is
begin
  return(:SumTOT_VOL_3Perline_break / :count_date_PerReport);
end;]]>
      </textSource>
    </function>
    <function name="cf_13formula" returnType="number">
      <textSource>
      <![CDATA[function CF_13Formula return Number is
begin
    return(:SumFLOW1_4Perline_break / :count_date_PerReport);
end;]]>
      </textSource>
    </function>
    <function name="cf_14formula" returnType="number">
      <textSource>
      <![CDATA[function CF_14Formula return Number is
begin
  return(:SumFLOW2_4Perline_break / :count_date_PerReport);
end;]]>
      </textSource>
    </function>
    <function name="cf_15formula" returnType="number">
      <textSource>
      <![CDATA[function CF_15Formula return Number is
begin
  return(:SumFLOW3_4Perline_break / :count_date_PerReport);
end;]]>
      </textSource>
    </function>
    <function name="cf_16formula" returnType="number">
      <textSource>
      <![CDATA[function CF_16Formula return Number is
begin
  return(:SumTOT_VOL_4Perline_break / :count_date_PerReport);
end;]]>
      </textSource>
    </function>
    <function name="cf_17formula" returnType="number">
      <textSource>
      <![CDATA[function CF_17Formula return Number is
begin
    return(:SumFLOW1_5Perline_break / :count_date_PerReport);
end;]]>
      </textSource>
    </function>
    <function name="cf_18formula" returnType="number">
      <textSource>
      <![CDATA[function CF_18Formula return Number is
begin
    return(:SumFLOW2_5Perline_break / :count_date_PerReport);
end;]]>
      </textSource>
    </function>
    <function name="cf_19formula" returnType="number">
      <textSource>
      <![CDATA[function CF_19Formula return Number is
begin
  return(:SumFLOW3_5Perline_break / :count_date_PerReport);
end;]]>
      </textSource>
    </function>
    <function name="cf_21formula" returnType="number">
      <textSource>
      <![CDATA[function CF_21Formula return Number is
begin
    return(:SumFLOW1_6Perline_break / :count_date_PerReport);
end;]]>
      </textSource>
    </function>
    <function name="cf_22formula" returnType="number">
      <textSource>
      <![CDATA[function CF_22Formula return Number is
begin
  return(:SumFLOW2_6Perline_break / :count_date_PerReport);
end;]]>
      </textSource>
    </function>
    <function name="cf_23formula" returnType="number">
      <textSource>
      <![CDATA[function CF_23Formula return Number is
begin
  return(:SumFLOW3_6Perline_break / :count_date_PerReport);
end;]]>
      </textSource>
    </function>
    <function name="cf_24formula" returnType="number">
      <textSource>
      <![CDATA[function CF_24Formula return Number is
begin
  return(:SumTOT_VOL_6Perline_break / :count_date_PerReport);
end;]]>
      </textSource>
    </function>
    <function name="cf_25formula" returnType="number">
      <textSource>
      <![CDATA[function CF_25Formula return Number is
begin
    return(:SumFLOW1_7Perline_break / :count_date_PerReport);
end;]]>
      </textSource>
    </function>
    <function name="cf_26formula" returnType="number">
      <textSource>
      <![CDATA[function CF_26Formula return Number is
begin
  return(:SumFLOW2_7Perline_break / :count_date_PerReport);
end;]]>
      </textSource>
    </function>
    <function name="cf_27formula" returnType="number">
      <textSource>
      <![CDATA[function CF_27Formula return Number is
begin
  return(:SumFLOW3_7Perline_break / :count_date_PerReport);
end;]]>
      </textSource>
    </function>
    <function name="cf_28formula" returnType="number">
      <textSource>
      <![CDATA[function CF_28Formula return Number is
begin
  return(:SumTOT_VOL_7Perline_break / :count_date_PerReport);
end;]]>
      </textSource>
    </function>
    <function name="cf_29formula" returnType="number">
      <textSource>
      <![CDATA[function CF_29Formula return Number is
begin
    return(:SumFLOW1_8Perline_break / :count_date_PerReport);
end;]]>
      </textSource>
    </function>
    <function name="cf_30formula" returnType="number">
      <textSource>
      <![CDATA[function CF_30Formula return Number is
begin
  return(:SumFLOW2_8Perline_break / :count_date_PerReport);
end;]]>
      </textSource>
    </function>
    <function name="cf_31formula" returnType="number">
      <textSource>
      <![CDATA[function CF_31Formula return Number is
begin
  return(:SumFLOW3_8Perline_break / :count_date_PerReport);
end;]]>
      </textSource>
    </function>
    <function name="cf_32formula" returnType="number">
      <textSource>
      <![CDATA[function CF_32Formula return Number is
begin
  return(:SumTOT_VOL_8Perline_break / :count_date_PerReport);
end;]]>
      </textSource>
    </function>
    <function name="cf_33formula" returnType="number">
      <textSource>
      <![CDATA[function CF_33Formula return Number is
begin
  return(:SumFLOW1_1Perdt + :SumFLOW1_2Perdt + :SumFLOW1_3Perdt + :SumFLOW1_4Perdt + :SumFLOW1_5Perdt + :SumFLOW1_6Perdt + :SumFLOW1_7Perdt + :SumFLOW1_8Perdt);
end;]]>
      </textSource>
    </function>
    <function name="cf_sumlightformula" returnType="number">
      <textSource>
      <![CDATA[function CF_SumlightFormula return Number is
begin
  return(:SumFLOW2_1Perdt + :SumFLOW2_2Perdt + :SumFLOW2_3Perdt + :SumFLOW2_4Perdt + :SumFLOW2_5Perdt + :SumFLOW2_6Perdt + :SumFLOW2_7Perdt + :SumFLOW2_8Perdt);
end;]]>
      </textSource>
    </function>
    <function name="cf_sumheavyformula" returnType="number">
      <textSource>
      <![CDATA[function CF_SumheavyFormula return Number is
begin
  return(:SumFLOW3_1Perdt + :SumFLOW3_2Perdt + :SumFLOW3_3Perdt + :SumFLOW3_4Perdt + :SumFLOW3_5Perdt + :SumFLOW3_6Perdt + :SumFLOW3_7Perdt + :SumFLOW3_8Perdt);
end;]]>
      </textSource>
    </function>
    <function name="cf_sumtotalformula" returnType="number">
      <textSource>
      <![CDATA[function CF_SumtotalFormula return Number is
begin
  return(:SumTOT_VOL_1Perdt + :SumTOT_VOL_2Perdt + :SumTOT_VOL_3Perdt + :SumTOT_VOL_4Perdt + :SumTOT_VOL_5Perdt + :SumTOT_VOL_6Perdt + :SumTOT_VOL_7Perdt + :SumTOT_VOL_8Perdt);
end;]]>
      </textSource>
    </function>
    <function name="cf_overall_summcformula" returnType="number">
      <textSource>
      <![CDATA[function CF_Overall_SummcFormula return Number is
begin
  return ( :sum_flow1_1_ +  :sum_flow1_2_ +  :sum_flow1_3_ +  :sum_flow1_4_ +  :sum_flow1_5_ +  :sum_flow1_6_ +  :sum_flow1_7_ +  :sum_flow1_8_ );
end;]]>
      </textSource>
    </function>
    <function name="cf_overall_sumlightformula" returnType="number">
      <textSource>
      <![CDATA[function CF_Overall_SumlightFormula return Number is
begin
  return ( :sum_flow2_1_ +  :sum_flow2_2_ +  :sum_flow2_3_ +  :sum_flow2_4_ +  :sum_flow2_5_ +  :sum_flow2_6_ +  :sum_flow2_7_ +  :sum_flow2_8_ );
end;]]>
      </textSource>
    </function>
    <function name="cf_overall_sumheavyformula" returnType="number">
      <textSource>
      <![CDATA[function CF_Overall_SumheavyFormula return Number is
begin
  return ( :sum_flow3_1_ +  :sum_flow3_2_ +  :sum_flow3_3_ +  :sum_flow3_4_ +  :sum_flow3_5_ +  :sum_flow3_6_ +  :sum_flow3_7_ +  :sum_flow3_8_ );
end;]]>
      </textSource>
    </function>
    <function name="cf_overall_sumtotalformula" returnType="number">
      <textSource>
      <![CDATA[function CF_Overall_SumtotalFormula return Number is
begin
  return ( :sum_tot_vol_1_ +  :sum_tot_vol_2_ +  :sum_tot_vol_3_ +  :sum_tot_vol_4_ +  :sum_tot_vol_5_ +  :sum_tot_vol_6_ +  :sum_tot_vol_7_ +  :sum_tot_vol_8_ );
end;]]>
      </textSource>
    </function>
    <function name="avgcf_overall_summcformula" returnType="number">
      <textSource>
      <![CDATA[function AvgCF_Overall_SummcFormula return Number is
begin
   return(:SumCF_Overall_Summc / :count_date_PerReport);
end;]]>
      </textSource>
    </function>
    <function name="avgcf_overall_sumlightformula" returnType="number">
      <textSource>
      <![CDATA[function AvgCF_Overall_SumlightFormula return Number is
begin
  return(:SumCF_Overall_Sumlight / :count_date_PerReport);
end;]]>
      </textSource>
    </function>
    <function name="avgcf_overall_sumheavyformula" returnType="number">
      <textSource>
      <![CDATA[function AvgCF_Overall_SumheavyFormula return Number is
begin
  return(:SumCF_Overall_Sumheavy / :count_date_PerReport);
end;]]>
      </textSource>
    </function>
    <function name="avgcf_overall_sumtotalformula" returnType="number">
      <textSource>
      <![CDATA[function AvgCF_Overall_SumtotalFormula return Number is
begin
  return(:SumCF_Overall_Sumtotal / :count_date_PerReport);
end;]]>
      </textSource>
    </function>
    <function name="avgtime_cf_overall_summcformul" returnType="number">
      <textSource>
      <![CDATA[function AvgTime_CF_Overall_SummcFormul return Number is
begin
  return(:SumCF_Overall_Summc / :count_time_PerReport);
end;]]>
      </textSource>
    </function>
    <function name="avgtime_cf_overall_sumlightfor" returnType="number">
      <textSource>
      <![CDATA[function AvgTime_CF_Overall_SumlightFor return Number is
begin
  return(:SumCF_Overall_Sumlight / :count_time_PerReport);
end;]]>
      </textSource>
    </function>
    <function name="avgtime_cf_overall_sumheavyfor" returnType="number">
      <textSource>
      <![CDATA[function AvgTime_CF_Overall_SumheavyFor return Number is
begin
  return(:SumCF_Overall_Sumheavy / :count_time_PerReport);
end;]]>
      </textSource>
    </function>
    <function name="avgtime_cf_overall_sumtotalfor" returnType="number">
      <textSource>
      <![CDATA[function AvgTime_CF_Overall_SumtotalFor return Number is
begin
  return(:SumCF_Overall_Sumtotal / :count_time_PerReport);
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

<html xmlns:o="urn:schemas-microsoft-com:office:office"
xmlns:x="urn:schemas-microsoft-com:office:excel"
xmlns="http://www.w3.org/TR/REC-html40">

<head>
<meta http-equiv=Content-Type content="text/html; charset=windows-1252">
<meta name=ProgId content=Excel.Sheet>
<meta name=Generator content="Microsoft Excel 10">

<style>
<!--table
	{mso-displayed-decimal-separator:"\.";
	mso-displayed-thousand-separator:"\,";}
@page
	{margin:1.0in .75in 1.0in .75in;
	mso-header-margin:.5in;
	mso-footer-margin:.5in;}
tr
	{mso-height-source:auto;}
col
	{mso-width-source:auto;}
br
	{mso-data-placement:same-cell;}

.style0
	{mso-number-format:General;
	text-align:general;
	vertical-align:bottom;
	white-space:nowrap;
	mso-rotate:0;
	mso-background-source:auto;
	mso-pattern:auto;
	color:windowtext;
	font-size:10.0pt;
	font-weight:400;
	font-style:normal;
	text-decoration:none;
	font-family:Arial;
	mso-generic-font-family:auto;
	mso-font-charset:0;
	border:none;
	mso-style-name:Normal;
    mso-protection:unlocked visible;
	mso-style-id:0;}

td
	{mso-style-parent:style0;
	padding-top:1px;
	padding-right:1px;
	padding-left:1px;
	mso-ignore:padding;
	color:windowtext;
	font-size:10.0pt;
	font-weight:400;
	font-style:normal;
	text-decoration:none;
	font-family:Arial;
	mso-generic-font-family:auto;
	mso-font-charset:0;
	mso-number-format:General;
	text-align:general;
	vertical-align:bottom;
	border:none;
	mso-background-source:auto;
	mso-pattern:auto;
	mso-protection:unlocked visible;
	white-space:nowrap;
	mso-rotate:0;}

.xl24
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	mso-protection:unlocked visible;}

.xl25
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:.5pt solid windowtext;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:.5pt solid windowtext;
	background:#FFCC99;
	mso-pattern:auto none;
	white-space:normal;
	mso-protection:unlocked visible;}

.xl26
	{mso-style-parent:style0;
	text-align:center;
	vertical-align:middle;
	border-top:.5pt solid windowtext;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:.5pt solid windowtext;
	mso-protection:unlocked visible;}
.xl27
	{mso-style-parent:style0;
	text-align:center;
	vertical-align:middle;
	border-top:.5pt solid windowtext;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:none;
	mso-protection:unlocked visible;}
.xl28
	{mso-style-parent:style0;
	mso-number-format:"0\#\#00";
	text-align:center;
	vertical-align:middle;
	border-top:none;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:none;
	mso-protection:unlocked visible;}
.xl29
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:.5pt solid windowtext;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:.5pt solid windowtext;
	white-space:normal;
	mso-protection:unlocked visible;}

.xl30
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:.5pt solid windowtext;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:.5pt solid windowtext;
    mso-number-format:"0\.0_ ";
	mso-protection:unlocked visible;}
.xl31
	{mso-style-parent:style0;
	font-size:14.0pt;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	mso-protection:unlocked visible;}
.xl32
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:.5pt solid windowtext;
	border-right:.5pt solid windowtext;
	border-bottom:none;
	border-left:.5pt solid windowtext;
	background:#FFCC99;
	mso-pattern:auto;
	white-space:normal;
	mso-protection:unlocked visible;}
.xl33
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:none;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid black;
	border-left:.5pt solid windowtext;
	background:#FFCC99;
	mso-pattern:auto none;
	white-space:normal;
	mso-protection:unlocked visible;}
.xl34
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:.5pt solid windowtext;
	border-right:none;
	border-bottom:.5pt solid windowtext;
	border-left:.5pt solid windowtext;
	background:#FFCC99;
	mso-pattern:auto none;
	white-space:normal;
	mso-protection:unlocked visible;}
.xl35
	{mso-style-parent:style0;
	border-top:.5pt solid windowtext;
	border-right:none;
	border-bottom:.5pt solid windowtext;
	border-left:.5pt solid windowtext;
	mso-protection:unlocked visible;}
.xl36
	{mso-style-parent:style0;
	border-top:.5pt solid windowtext;
	border-right:.5pt solid black;
	border-bottom:.5pt solid windowtext;
	border-left:none;
	mso-protection:unlocked visible;}
.xl37
	{mso-style-parent:style0;
	border-top:.5pt solid windowtext;
	border-right:none;
	border-bottom:.5pt solid windowtext;
	border-left:none;
	mso-protection:unlocked visible;}
.xl38
	{mso-style-parent:style0;
	text-align:center;
	vertical-align:middle;
	border-top:.5pt solid windowtext;
	border-right:none;
	border-bottom:.5pt solid windowtext;
	border-left:none;
	white-space:normal;
	mso-protection:unlocked visible;}
.xl39
	{mso-style-parent:style0;
	text-align:center;
	vertical-align:middle;
	border-top:.5pt solid windowtext;
	border-right:.5pt solid black;
	border-bottom:.5pt solid windowtext;
	border-left:none;
	white-space:normal;
	mso-protection:unlocked visible;}
.xl40
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:.5pt solid windowtext;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:.5pt solid windowtext;
	mso-number-format:dd\/mm\/yyyy;
	mso-protection:unlocked visible;}
.x440
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:.5pt solid windowtext;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:.5pt solid windowtext;
    mso-number-format:"0\.0 ";
	mso-protection:unlocked visible;}
	
.x441
	{mso-style-parent:style0;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
    font-size:8.0pt; 
	text-align:left;
	vertical-align:middle;
	border-top:.5pt solid windowtext;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:.5pt solid windowtext;
	white-space:normal;
	mso-protection:unlocked visible;}

.x442
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:.5pt solid windowtext;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:.5pt solid windowtext;
	background:#99dbee;
	mso-pattern:auto none;
	white-space:normal;
	mso-protection:unlocked visible;}
	
-->

</style>
<!--[if gte mso 9]><xml>
 <x:ExcelWorkbook>
  <x:ExcelWorksheets>
   <x:ExcelWorksheet>
    <x:Name>Sheet1</x:Name>
    <x:WorksheetOptions>
     <x:Print>
      <x:ValidPrinterInfo/>
      <x:HorizontalResolution>600</x:HorizontalResolution>
      <x:VerticalResolution>600</x:VerticalResolution>
     </x:Print>
     <x:Selected/>
     <x:Panes>
      <x:Pane>
       <x:Number>3</x:Number>
       <x:ActiveRow>18</x:ActiveRow>
       <x:ActiveCol>6</x:ActiveCol>
      </x:Pane>
     </x:Panes>
     <x:ProtectContents>False</x:ProtectContents>
     <x:ProtectObjects>False</x:ProtectObjects>
     <x:ProtectScenarios>False</x:ProtectScenarios>
    </x:WorksheetOptions>
   </x:ExcelWorksheet>
  </x:ExcelWorksheets>
  <x:WindowHeight>9210</x:WindowHeight>
  <x:WindowWidth>11355</x:WindowWidth>
  <x:WindowTopX>480</x:WindowTopX>
  <x:WindowTopY>30</x:WindowTopY>
  <x:ProtectStructure>False</x:ProtectStructure>
  <x:ProtectWindows>False</x:ProtectWindows>
 </x:ExcelWorkbook>
</xml><![endif]-->
</head>


<body link=blue vlink=purple>

<table x:str border=0 cellpadding=0 cellspacing=0 width=692 style='border-collapse:
 collapse;table-layout:auto;width:519pt'>

 <tr height=36 style='mso-height-source:userset;height:27.0pt'>
  <td height=36 width=64 style='height:27.0pt;width:48pt'></td>
  <td colspan=7 class=xl31 width=628 style='width:471pt'>Counting Station  Information</td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=8 style='height:12.75pt;mso-ignore:colspan'></td>
 </tr>
 </table>
 
<table>
<rw:foreach id="foreach1" src="g_eway_name">
 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td class=xl24>Road Name</td>
  <td colspan="2"><rw:field id="eway_name" src="eway_name"> &Field </rw:field></td>
  <td height=17 style='height:12.75pt'></td>
  <td class=xl24>Direction</td>
  <td colspan="2"><rw:field id="dir_desc" src="dir_desc"> &Field </rw:field></td>
 </tr>
</rw:foreach>

 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td class=xl24>From Date</td>
  <td colspan="2"><rw:field id="sdate" src="CF_SDATE"> &Field </rw:field>&nbsp;00:00</td>
  <td height=17 style='height:12.75pt'></td>
  <td class=xl24>To Date</td>
  <td colspan="2"><rw:field id="edate" src="CF_EDATE"> &Field </rw:field>&nbsp;23:59</td>
 </tr>
 
 
 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td class=xl24>Data Source</td>
  <td colspan="2"><rw:field id="CF_datasource" src="CF_datasource"> &Field </rw:field></td>
  <td height=17 style='height:12.75pt'></td>
  <td class=xl24>Camera</td>
  <td colspan="2"><rw:field id="p_det_id" src="p_det_id"> &Field </rw:field>&nbsp;-&nbsp;<rw:field id="p_det_desc" src="CF_locdesc"> &Field </rw:field></td>
 </tr>
 

 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td class=xl24>From (Exit A)</td>
  <td colspan="2">
    <rw:foreach id="g_obj_id_item" src="g_obj_id">
        <rw:field id="ref_point" src="ref_point"> &Field </rw:field>&nbsp;-&nbsp;
        <rw:field id="obj_desc" src="obj_desc"> &Field </rw:field>&nbsp;(<rw:field id="obj_id" src="obj_id"> &Field </rw:field>)
    </rw:foreach>
 </td>
 <td height=17 style='height:12.75pt'></td>
 <td class=xl24>To (Exit B)</td>
 <td colspan="2">
    <rw:foreach id="g_obj_id_item1" src="g_obj_id1">
        <rw:field id="ref_point1" src="ref_point1"> &Field </rw:field>&nbsp;-&nbsp;
        <rw:field id="obj_desc1" src="obj_desc1"> &Field </rw:field>&nbsp;(<rw:field id="obj_id1" src="obj_id1"> &Field </rw:field>)
    </rw:foreach>
 </td>
 </tr>
 
 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt;mso-ignore:colspan'></td>
 </tr>
 </table>
 
 <table x:str border=0 cellpadding=0 cellspacing=0 width=692 style='border-collapse:
 collapse;table-layout:auto;width:519pt'>
 <col width=64   style='width:48pt'>
 <col width=130 style='mso-width-source:userset;mso-width-alt:4754;width:98pt'>
 <col width=100 style='mso-width-source:userset;mso-width-alt:3657;width:75pt'>
 <col width=95 style='mso-width-source:userset;mso-width-alt:3474;width:71pt'>
 <col width=64 style='width:48pt'>
 <col width=111 style='mso-width-source:userset;mso-width-alt:4059;width:83pt'>

 <rw:foreach id="g_line_break_foreach" src="g_line_break">
  <tr height=17 style='mso-height-source:userset;'>
	<td height=17 style='height:42.75pt'></td>
  </tr>
 <tr height=17 style='mso-height-source:userset;height:42.75pt'>
  <td height=57 style='height:42.75pt'></td>
	<td class=x442 width=64 style='width:48pt'>LANE: 1</td>
	<td height=33 style='height:24.75pt'></td>
	<td height=33 style='height:24.75pt'></td>
	<td height=33 style='height:24.75pt'></td>
	<td height=33 style='height:24.75pt'></td>
	<td height=33 style='height:24.75pt'></td>
	<td height=33 style='height:24.75pt'></td>
	<td height=33 style='height:24.75pt'></td>
	<td class=x442 width=64 style='width:48pt'>LANE: 2</td>
	<td height=33 style='height:24.75pt'></td>
	<td height=33 style='height:24.75pt'></td>
	<td height=33 style='height:24.75pt'></td>
	<td height=33 style='height:24.75pt'></td>
	<td height=33 style='height:24.75pt'></td>
	<td height=33 style='height:24.75pt'></td>
	<td height=33 style='height:24.75pt'></td>
	<td class=x442 width=64 style='width:48pt'>LANE: 3</td>
	<td height=33 style='height:24.75pt'></td>
	<td height=33 style='height:24.75pt'></td>
	<td height=33 style='height:24.75pt'></td>
	<td height=33 style='height:24.75pt'></td>
	<td height=33 style='height:24.75pt'></td>
	<td height=33 style='height:24.75pt'></td>
	<td height=33 style='height:24.75pt'></td>
	<td class=x442 width=64 style='width:48pt'>LANE: 4</td>
	<td height=33 style='height:24.75pt'></td>
	<td height=33 style='height:24.75pt'></td>
	<td height=33 style='height:24.75pt'></td>
	<td height=33 style='height:24.75pt'></td>
	<td height=33 style='height:24.75pt'></td>
	<td height=33 style='height:24.75pt'></td>
	<td height=33 style='height:24.75pt'></td>
	<td class=x442 width=64 style='width:48pt'>LANE: 5</td>
	<td height=33 style='height:24.75pt'></td>
	<td height=33 style='height:24.75pt'></td>
	<td height=33 style='height:24.75pt'></td>
	<td height=33 style='height:24.75pt'></td>
	<td height=33 style='height:24.75pt'></td>
	<td height=33 style='height:24.75pt'></td>
	<td height=33 style='height:24.75pt'></td>
	<td class=x442 width=64 style='width:48pt'>LANE: 6</td>
	<td height=33 style='height:24.75pt'></td>
	<td height=33 style='height:24.75pt'></td>
	<td height=33 style='height:24.75pt'></td>
	<td height=33 style='height:24.75pt'></td>
	<td height=33 style='height:24.75pt'></td>
	<td height=33 style='height:24.75pt'></td>
	<td height=33 style='height:24.75pt'></td>
	<td class=x442 width=64 style='width:48pt'>LANE: 7</td>
	<td height=33 style='height:24.75pt'></td>
	<td height=33 style='height:24.75pt'></td>
	<td height=33 style='height:24.75pt'></td>
	<td height=33 style='height:24.75pt'></td>
	<td height=33 style='height:24.75pt'></td>
	<td height=33 style='height:24.75pt'></td>
	<td height=33 style='height:24.75pt'></td>
	<td class=x442 width=64 style='width:48pt'>LANE: 8</td>
 </tr>
 
 <tr height=33 style='mso-height-source:userset;height:24.75pt'>
  <td height=33 style='height:24.75pt'></td>
  <td rowspan=2 class=xl32 width=130 style='border-bottom:.5pt solid black;
  width:98pt'>Camera ID</td>
  <td rowspan=2 class=xl32 width=100 style='border-bottom:.5pt solid black;
  width:75pt'>Survey Date</td>
  <td rowspan=2 class=xl32 width=95 style='border-bottom:.5pt solid black;
  width:71pt'>Time of Day (Ending Hour)</td>
  <td colspan=4 class=xl34 style='border-right:.5pt solid black;
  border-left:none;width:227pt'>Vehicle Category</td>
  <td height=57 style='height:42.75pt'></td>
  <td rowspan=2 class=xl32 width=130 style='border-bottom:.5pt solid black;
  width:98pt'>Camera ID</td>
  <td rowspan=2 class=xl32 width=100 style='border-bottom:.5pt solid black;
  width:75pt'>Survey Date</td>
  <td rowspan=2 class=xl32 width=95 style='border-bottom:.5pt solid black;
  width:71pt'>Time of Day (Ending Hour)</td>
  <td colspan=4 class=xl34 style='border-right:.5pt solid black;
  border-left:none;width:227pt'>Vehicle Category</td>
  <td height=57 style='height:42.75pt'></td>
  <td rowspan=2 class=xl32 width=130 style='border-bottom:.5pt solid black;
  width:98pt'>Camera ID</td>
  <td rowspan=2 class=xl32 width=100 style='border-bottom:.5pt solid black;
  width:75pt'>Survey Date</td>
  <td rowspan=2 class=xl32 width=95 style='border-bottom:.5pt solid black;
  width:71pt'>Time of Day (Ending Hour)</td>
  <td colspan=4 class=xl34 style='border-right:.5pt solid black;
  border-left:none;width:227pt'>Vehicle Category</td>
  <td height=57 style='height:42.75pt'></td>
  <td rowspan=2 class=xl32 width=130 style='border-bottom:.5pt solid black;
  width:98pt'>Camera ID</td>
  <td rowspan=2 class=xl32 width=100 style='border-bottom:.5pt solid black;
  width:75pt'>Survey Date</td>
  <td rowspan=2 class=xl32 width=95 style='border-bottom:.5pt solid black;
  width:71pt'>Time of Day (Ending Hour)</td>
  <td colspan=4 class=xl34 style='border-right:.5pt solid black;
  border-left:none;width:227pt'>Vehicle Category</td>
  <td height=57 style='height:42.75pt'></td>
  <td rowspan=2 class=xl32 width=130 style='border-bottom:.5pt solid black;
  width:98pt'>Camera ID</td>
  <td rowspan=2 class=xl32 width=100 style='border-bottom:.5pt solid black;
  width:75pt'>Survey Date</td>
  <td rowspan=2 class=xl32 width=95 style='border-bottom:.5pt solid black;
  width:71pt'>Time of Day (Ending Hour)</td>
  <td colspan=4 class=xl34 style='border-right:.5pt solid black;
  border-left:none;width:227pt'>Vehicle Category</td>
  <td height=57 style='height:42.75pt'></td>
  <td rowspan=2 class=xl32 width=130 style='border-bottom:.5pt solid black;
  width:98pt'>Camera ID</td>
  <td rowspan=2 class=xl32 width=100 style='border-bottom:.5pt solid black;
  width:75pt'>Survey Date</td>
  <td rowspan=2 class=xl32 width=95 style='border-bottom:.5pt solid black;
  width:71pt'>Time of Day (Ending Hour)</td>
  <td colspan=4 class=xl34 style='border-right:.5pt solid black;
  border-left:none;width:227pt'>Vehicle Category</td>
  <td height=57 style='height:42.75pt'></td>
  <td rowspan=2 class=xl32 width=130 style='border-bottom:.5pt solid black;
  width:98pt'>Camera ID</td>
  <td rowspan=2 class=xl32 width=100 style='border-bottom:.5pt solid black;
  width:75pt'>Survey Date</td>
  <td rowspan=2 class=xl32 width=95 style='border-bottom:.5pt solid black;
  width:71pt'>Time of Day (Ending Hour)</td>
  <td colspan=4 class=xl34 style='border-right:.5pt solid black;
  border-left:none;width:227pt'>Vehicle Category</td>
  <td height=57 style='height:42.75pt'></td>
  <td rowspan=2 class=xl32 width=130 style='border-bottom:.5pt solid black;
  width:98pt'>Camera ID</td>
  <td rowspan=2 class=xl32 width=100 style='border-bottom:.5pt solid black;
  width:75pt'>Survey Date</td>
  <td rowspan=2 class=xl32 width=95 style='border-bottom:.5pt solid black;
  width:71pt'>Time of Day (Ending Hour)</td>
  <td colspan=4 class=xl34 style='border-right:.5pt solid black;
  border-left:none;width:227pt'>Vehicle Category</td>
  <td height=57 style='height:42.75pt'></td>
 </tr>
 
 <tr height=57 style='mso-height-source:userset;height:42.75pt'>
  <td height=57 style='height:42.75pt'></td>
  <td class=xl25 width=64 style='width:48pt'>M/C</td>
  <td class=xl25 width=64 style='width:48pt'>Light</td>
  <td class=xl25 width=64 style='width:48pt'>Heavy</td>
  <td class=xl25 width=111 style='width:83pt'>All Vehicles</td>
  <td height=57 style='height:42.75pt'></td>
  <td class=xl25 width=64 style='width:48pt'>M/C</td>
  <td class=xl25 width=64 style='width:48pt'>Light</td>
  <td class=xl25 width=64 style='width:48pt'>Heavy</td>
  <td class=xl25 width=111 style='width:83pt'>All Vehicles</td>
  <td height=57 style='height:42.75pt'></td>
  <td class=xl25 width=64 style='width:48pt'>M/C</td>
  <td class=xl25 width=64 style='width:48pt'>Light</td>
  <td class=xl25 width=64 style='width:48pt'>Heavy</td>
  <td class=xl25 width=111 style='width:83pt'>All Vehicles</td>
  <td height=57 style='height:42.75pt'></td>
  <td class=xl25 width=64 style='width:48pt'>M/C</td>
  <td class=xl25 width=64 style='width:48pt'>Light</td>
  <td class=xl25 width=64 style='width:48pt'>Heavy</td>
  <td class=xl25 width=111 style='width:83pt'>All Vehicles</td>
  <td height=57 style='height:42.75pt'></td>
  <td class=xl25 width=64 style='width:48pt'>M/C</td>
  <td class=xl25 width=64 style='width:48pt'>Light</td>
  <td class=xl25 width=64 style='width:48pt'>Heavy</td>
  <td class=xl25 width=111 style='width:83pt'>All Vehicles</td>
  <td height=57 style='height:42.75pt'></td>
  <td class=xl25 width=64 style='width:48pt'>M/C</td>
  <td class=xl25 width=64 style='width:48pt'>Light</td>
  <td class=xl25 width=64 style='width:48pt'>Heavy</td>
  <td class=xl25 width=111 style='width:83pt'>All Vehicles</td>
  <td height=57 style='height:42.75pt'></td>
  <td class=xl25 width=64 style='width:48pt'>M/C</td>
  <td class=xl25 width=64 style='width:48pt'>Light</td>
  <td class=xl25 width=64 style='width:48pt'>Heavy</td>
  <td class=xl25 width=111 style='width:83pt'>All Vehicles</td>
  <td height=57 style='height:42.75pt'></td>
  <td class=xl25 width=64 style='width:48pt'>M/C</td>
  <td class=xl25 width=64 style='width:48pt'>Light</td>
  <td class=xl25 width=64 style='width:48pt'>Heavy</td>
  <td class=xl25 width=111 style='width:83pt'>All Vehicles</td>
  <td height=57 style='height:42.75pt'></td>
 </tr>
 
<rw:foreach id="g_dt_foreach" src="g_dt">
	<rw:foreach id="g_flow1_1_foreach" src="g_flow1_1">

		<tr height=19 style='mso-height-source:userset;height:14.25pt'>
		 <td height=19 style='height:14.25pt'></td>
		 <td class=xl26><rw:field id="equip_id1" src="P_DET_ID"> &Field </rw:field>&nbsp;</td>
		 <td class=xl27><rw:field id="dt1" src="dt"> &Field </rw:field>&nbsp;</td>
		 <td class=xl28><rw:field id="time1" src="time"> &Field </rw:field>&nbsp;</td>
		 <td class=xl27 x:num><rw:field id="mc1" src="FLOW1_1"> &Field </rw:field></td>
		 <td class=xl27 x:num><rw:field id="light1" src="FLOW2_1"> &Field </rw:field></td>
		 <td class=xl27 x:num><rw:field id="heavy1" src="FLOW3_1"> &Field </rw:field></td>
		 <td class=xl27 x:num><rw:field id="total1" src="TOT_VOL_1"> &Field </rw:field></td>
		 <td height=19 style='height:14.25pt'></td>
		 <td class=xl26><rw:field id="equip_id2" src="P_DET_ID"> &Field </rw:field>&nbsp;</td>
		 <td class=xl27><rw:field id="dt2" src="dt"> &Field </rw:field>&nbsp;</td>
		 <td class=xl28><rw:field id="time2" src="time"> &Field </rw:field>&nbsp;</td>
		 <td class=xl27 x:num><rw:field id="mc2" src="FLOW1_2"> &Field </rw:field></td>
		 <td class=xl27 x:num><rw:field id="light2" src="FLOW2_2"> &Field </rw:field></td>
		 <td class=xl27 x:num><rw:field id="heavy2" src="FLOW3_2"> &Field </rw:field></td>
		 <td class=xl27 x:num><rw:field id="total2" src="TOT_VOL_2"> &Field </rw:field></td>
		 <td height=19 style='height:14.25pt'></td>
		 <td class=xl26><rw:field id="equip_id3" src="P_DET_ID"> &Field </rw:field>&nbsp;</td>
		 <td class=xl27><rw:field id="dt3" src="dt"> &Field </rw:field>&nbsp;</td>
		 <td class=xl28><rw:field id="time3" src="time"> &Field </rw:field>&nbsp;</td>
		 <td class=xl27 x:num><rw:field id="mc3" src="FLOW1_3"> &Field </rw:field></td>
		 <td class=xl27 x:num><rw:field id="light3" src="FLOW2_3"> &Field </rw:field></td>
		 <td class=xl27 x:num><rw:field id="heavy3" src="FLOW3_3"> &Field </rw:field></td>
		 <td class=xl27 x:num><rw:field id="total3" src="TOT_VOL_3"> &Field </rw:field></td>
		 <td height=19 style='height:14.25pt'></td>
		 <td class=xl26><rw:field id="equip_id4" src="P_DET_ID"> &Field </rw:field>&nbsp;</td>
		 <td class=xl27><rw:field id="dt4" src="dt"> &Field </rw:field>&nbsp;</td>
		 <td class=xl28><rw:field id="time4" src="time"> &Field </rw:field>&nbsp;</td>
		 <td class=xl27 x:num><rw:field id="mc4" src="FLOW1_4"> &Field </rw:field></td>
		 <td class=xl27 x:num><rw:field id="light4" src="FLOW2_4"> &Field </rw:field></td>
		 <td class=xl27 x:num><rw:field id="heavy4" src="FLOW3_4"> &Field </rw:field></td>
		 <td class=xl27 x:num><rw:field id="total4" src="TOT_VOL_4"> &Field </rw:field></td>
		 <td height=19 style='height:14.25pt'></td>
		 <td class=xl26><rw:field id="equip_id5" src="P_DET_ID"> &Field </rw:field>&nbsp;</td>
		 <td class=xl27><rw:field id="dt5" src="dt"> &Field </rw:field>&nbsp;</td>
		 <td class=xl28><rw:field id="time5" src="time"> &Field </rw:field>&nbsp;</td>
		 <td class=xl27 x:num><rw:field id="mc5" src="FLOW1_5"> &Field </rw:field></td>
		 <td class=xl27 x:num><rw:field id="light5" src="FLOW2_5"> &Field </rw:field></td>
		 <td class=xl27 x:num><rw:field id="heavy5" src="FLOW3_5"> &Field </rw:field></td>
		 <td class=xl27 x:num><rw:field id="total5" src="TOT_VOL_5"> &Field </rw:field></td>
		 <td height=19 style='height:14.25pt'></td>
		 <td class=xl26><rw:field id="equip_id6" src="P_DET_ID"> &Field </rw:field>&nbsp;</td>
		 <td class=xl27><rw:field id="dt6" src="dt"> &Field </rw:field>&nbsp;</td>
		 <td class=xl28><rw:field id="time6" src="time"> &Field </rw:field>&nbsp;</td>
		 <td class=xl27 x:num><rw:field id="mc6" src="FLOW1_6"> &Field </rw:field></td>
		 <td class=xl27 x:num><rw:field id="light6" src="FLOW2_6"> &Field </rw:field></td>
		 <td class=xl27 x:num><rw:field id="heavy6" src="FLOW3_6"> &Field </rw:field></td>
		 <td class=xl27 x:num><rw:field id="total6" src="TOT_VOL_6"> &Field </rw:field></td>
		 <td height=19 style='height:14.25pt'></td>
		 <td class=xl26><rw:field id="equip_id7" src="P_DET_ID"> &Field </rw:field>&nbsp;</td>
		 <td class=xl27><rw:field id="dt7" src="dt"> &Field </rw:field>&nbsp;</td>
		 <td class=xl28><rw:field id="time7" src="time"> &Field </rw:field>&nbsp;</td>
		 <td class=xl27 x:num><rw:field id="mc7" src="FLOW1_7"> &Field </rw:field></td>
		 <td class=xl27 x:num><rw:field id="light7" src="FLOW2_7"> &Field </rw:field></td>
		 <td class=xl27 x:num><rw:field id="heavy7" src="FLOW3_7"> &Field </rw:field></td>
		 <td class=xl27 x:num><rw:field id="total7" src="TOT_VOL_7"> &Field </rw:field></td>
		 <td height=19 style='height:14.25pt'></td>
		 <td class=xl26><rw:field id="equip_id8" src="P_DET_ID"> &Field </rw:field>&nbsp;</td>
		 <td class=xl27><rw:field id="dt8" src="dt"> &Field </rw:field>&nbsp;</td>
		 <td class=xl28><rw:field id="time8" src="time"> &Field </rw:field>&nbsp;</td>
		 <td class=xl27 x:num><rw:field id="mc8" src="FLOW1_8"> &Field </rw:field></td>
		 <td class=xl27 x:num><rw:field id="light8" src="FLOW2_8"> &Field </rw:field></td>
		 <td class=xl27 x:num><rw:field id="heavy8" src="FLOW3_8"> &Field </rw:field></td>
		 <td class=xl27 x:num><rw:field id="total8" src="TOT_VOL_8"> &Field </rw:field></td>
		</tr>
		
	</rw:foreach>

	<tr height=34 style='height:25.5pt'>
	 <td height=34 style='height:25.5pt'></td>
	 <td colspan=2 class=xl35 style='border-right:.5pt solid black'>&nbsp;</td>
	 <td class=xl29>Daily Total Volume</td>
	 <td class=xl27 x:num><rw:field id="summc" src="SUMFLOW1_1PERDT"> &Field </rw:field></td>
	 <td class=xl27 x:num><rw:field id="sumlight" src="SUMFLOW2_1PERDT"> &Field </rw:field></td>
	 <td class=xl27 x:num><rw:field id="sumheavy" src="SUMFLOW3_1PERDT"> &Field </rw:field></td>
	 <td class=xl27 x:num><rw:field id="sumtotal" src="SUMTOT_VOL_1PERDT"> &Field </rw:field></td>
	 <td height=34 style='height:25.5pt'></td>
	 <td colspan=2 class=xl35 style='border-right:.5pt solid black'>&nbsp;</td>
	 <td class=xl29>Daily Total Volume</td>
	 <td class=xl27 x:num><rw:field id="sumflow1_2perdt" src="SUMFLOW1_2PERDT"> &Field </rw:field></td>
	 <td class=xl27 x:num><rw:field id="sumflow2_2perdt" src="SUMFLOW2_2PERDT"> &Field </rw:field></td>
	 <td class=xl27 x:num><rw:field id="sumflow3_2perdt" src="SUMFLOW3_2PERDT"> &Field </rw:field></td>
	 <td class=xl27 x:num><rw:field id="sumtot_vol_2perdt" src="SUMTOT_VOL_2PERDT"> &Field </rw:field></td>
	 <td height=34 style='height:25.5pt'></td>
	 <td colspan=2 class=xl35 style='border-right:.5pt solid black'>&nbsp;</td>
	 <td class=xl29>Daily Total Volume</td>
	 <td class=xl27 x:num><rw:field id="sumflow1_3perdt" src="SUMFLOW1_3PERDT"> &Field </rw:field></td>
	 <td class=xl27 x:num><rw:field id="sumflow2_3perdt" src="SUMFLOW2_3PERDT"> &Field </rw:field></td>
	 <td class=xl27 x:num><rw:field id="sumflow3_3perdt" src="SUMFLOW3_3PERDT"> &Field </rw:field></td>
	 <td class=xl27 x:num><rw:field id="sumtot_vol_3perdt" src="SUMTOT_VOL_3PERDT"> &Field </rw:field></td>
	 <td height=34 style='height:25.5pt'></td>
	 <td colspan=2 class=xl35 style='border-right:.5pt solid black'>&nbsp;</td>
	 <td class=xl29>Daily Total Volume</td>
	 <td class=xl27 x:num><rw:field id="sumflow1_4perdt" src="SUMFLOW1_4PERDT"> &Field </rw:field></td>
	 <td class=xl27 x:num><rw:field id="sumflow2_4perdt" src="SUMFLOW2_4PERDT"> &Field </rw:field></td>
	 <td class=xl27 x:num><rw:field id="sumflow3_4perdt" src="SUMFLOW3_4PERDT"> &Field </rw:field></td>
	 <td class=xl27 x:num><rw:field id="sumtot_vol_4perdt" src="SUMTOT_VOL_4PERDT"> &Field </rw:field></td>
	 <td height=34 style='height:25.5pt'></td>
	 <td colspan=2 class=xl35 style='border-right:.5pt solid black'>&nbsp;</td>
	 <td class=xl29>Daily Total Volume</td>
	 <td class=xl27 x:num><rw:field id="sumflow1_5perdt" src="SUMFLOW1_5PERDT"> &Field </rw:field></td>
	 <td class=xl27 x:num><rw:field id="sumflow2_5perdt" src="SUMFLOW2_5PERDT"> &Field </rw:field></td>
	 <td class=xl27 x:num><rw:field id="sumflow3_5perdt" src="SUMFLOW3_5PERDT"> &Field </rw:field></td>
	 <td class=xl27 x:num><rw:field id="sumtot_vol_5perdt" src="SUMTOT_VOL_5PERDT"> &Field </rw:field></td>
	 <td height=34 style='height:25.5pt'></td>
	 <td colspan=2 class=xl35 style='border-right:.5pt solid black'>&nbsp;</td>
	 <td class=xl29>Daily Total Volume</td>
	 <td class=xl27 x:num><rw:field id="sumflow1_6perdt" src="SUMFLOW1_6PERDT"> &Field </rw:field></td>
	 <td class=xl27 x:num><rw:field id="sumflow2_6perdt" src="SUMFLOW2_6PERDT"> &Field </rw:field></td>
	 <td class=xl27 x:num><rw:field id="sumflow3_6perdt" src="SUMFLOW3_6PERDT"> &Field </rw:field></td>
	 <td class=xl27 x:num><rw:field id="sumtot_vol_6perdt" src="SUMTOT_VOL_6PERDT"> &Field </rw:field></td>
	 <td height=34 style='height:25.5pt'></td>
	 <td colspan=2 class=xl35 style='border-right:.5pt solid black'>&nbsp;</td>
	 <td class=xl29>Daily Total Volume</td>
	 <td class=xl27 x:num><rw:field id="sumflow1_7perdt" src="SUMFLOW1_7PERDT"> &Field </rw:field></td>
	 <td class=xl27 x:num><rw:field id="sumflow2_7perdt" src="SUMFLOW2_7PERDT"> &Field </rw:field></td>
	 <td class=xl27 x:num><rw:field id="sumflow3_7perdt" src="SUMFLOW3_7PERDT"> &Field </rw:field></td>
	 <td class=xl27 x:num><rw:field id="sumtot_vol_7perdt" src="SUMTOT_VOL_7PERDT"> &Field </rw:field></td>
	 <td height=34 style='height:25.5pt'></td>
	 <td colspan=2 class=xl35 style='border-right:.5pt solid black'>&nbsp;</td>
	 <td class=xl29>Daily Total Volume</td>
	 <td class=xl27 x:num><rw:field id="sumflow1_8perdt" src="SUMFLOW1_8PERDT"> &Field </rw:field></td>
	 <td class=xl27 x:num><rw:field id="sumflow2_8perdt" src="SUMFLOW2_8PERDT"> &Field </rw:field></td>
	 <td class=xl27 x:num><rw:field id="sumflow3_8perdt" src="SUMFLOW3_8PERDT"> &Field </rw:field></td>
	 <td class=xl27 x:num><rw:field id="sumtot_vol_8perdt" src="SUMTOT_VOL_8PERDT"> &Field </rw:field></td>


	</tr>

	<tr height=17 style='height:12.75pt'>
	<td height=17 style='height:12.75pt'></td>
	<td colspan=7 class=xl35 style='border-right:.5pt solid black'>&nbsp;</td>
	</tr>

</rw:foreach>

	<tr height=17 style='height:12.75pt'>
	  <td height=17 style='height:12.75pt'></td>
	  <td colspan=7>&nbsp;</td>
	  <td height=17 style='height:12.75pt'></td>
	  <td colspan=7>&nbsp;</td>
	  <td height=17 style='height:12.75pt'></td>
	  <td colspan=7>&nbsp;</td>
	  <td height=17 style='height:12.75pt'></td>
	  <td colspan=7>&nbsp;</td>
	 </tr>

	  <tr height=34 style='height:25.5pt'>
	   <td height=34 style='height:25.5pt'></td>
	   <td colspan="1" rowspan="2" class=xl25>Date</td>
	   <td colspan="2" rowspan="2" class=xl25>Volume Type</td>
	   <td colspan="4" class=xl25>Vehicle Category</td>
	   <td height=34 style='height:25.5pt'></td>
	   <td colspan="1" rowspan="2" class=xl25>Date</td>
	   <td colspan="2" rowspan="2" class=xl25>Volume Type</td>
	   <td colspan="4" class=xl25>Vehicle Category</td>
	   <td height=34 style='height:25.5pt'></td>
	   <td colspan="1" rowspan="2" class=xl25>Date</td>
	   <td colspan="2" rowspan="2" class=xl25>Volume Type</td>
	   <td colspan="4" class=xl25>Vehicle Category</td>
	   <td height=34 style='height:25.5pt'></td>
	   <td colspan="1" rowspan="2" class=xl25>Date</td>
	   <td colspan="2" rowspan="2" class=xl25>Volume Type</td>
	   <td colspan="4" class=xl25>Vehicle Category</td>
	   <td height=34 style='height:25.5pt'></td>
	   <td colspan="1" rowspan="2" class=xl25>Date</td>
	   <td colspan="2" rowspan="2" class=xl25>Volume Type</td>
	   <td colspan="4" class=xl25>Vehicle Category</td>
	   <td height=34 style='height:25.5pt'></td>
	   <td colspan="1" rowspan="2" class=xl25>Date</td>
	   <td colspan="2" rowspan="2" class=xl25>Volume Type</td>
	   <td colspan="4" class=xl25>Vehicle Category</td>
	   <td height=34 style='height:25.5pt'></td>
	   <td colspan="1" rowspan="2" class=xl25>Date</td>
	   <td colspan="2" rowspan="2" class=xl25>Volume Type</td>
	   <td colspan="4" class=xl25>Vehicle Category</td>
	   <td height=34 style='height:25.5pt'></td>
	   <td colspan="1" rowspan="2" class=xl25>Date</td>
	   <td colspan="2" rowspan="2" class=xl25>Volume Type</td>
	   <td colspan="4" class=xl25>Vehicle Category</td>
	 </tr>
	  
	<tr height=34 style='height:25.5pt'>
	  <td height=34 style='height:25.5pt'></td>
	  <td class=xl25>M/C&nbsp;</td>
	  <td class=xl25>Light&nbsp;</td>
	  <td class=xl25>Heavy&nbsp;</td>
	  <td class=xl25>All Vehicles&nbsp;</td>
	  <td height=34 style='height:25.5pt'></td>
	  <td class=xl25>M/C&nbsp;</td>
	  <td class=xl25>Light&nbsp;</td>
	  <td class=xl25>Heavy&nbsp;</td>
	  <td class=xl25>All Vehicles&nbsp;</td>
	  <td height=34 style='height:25.5pt'></td>
	  <td class=xl25>M/C&nbsp;</td>
	  <td class=xl25>Light&nbsp;</td>
	  <td class=xl25>Heavy&nbsp;</td>
	  <td class=xl25>All Vehicles&nbsp;</td>
	  <td height=34 style='height:25.5pt'></td>
	  <td class=xl25>M/C&nbsp;</td>
	  <td class=xl25>Light&nbsp;</td>
	  <td class=xl25>Heavy&nbsp;</td>
	  <td class=xl25>All Vehicles&nbsp;</td>
	  <td height=34 style='height:25.5pt'></td>
	  <td class=xl25>M/C&nbsp;</td>
	  <td class=xl25>Light&nbsp;</td>
	  <td class=xl25>Heavy&nbsp;</td>
	  <td class=xl25>All Vehicles&nbsp;</td>
	  <td height=34 style='height:25.5pt'></td>
	  <td class=xl25>M/C&nbsp;</td>
	  <td class=xl25>Light&nbsp;</td>
	  <td class=xl25>Heavy&nbsp;</td>
	  <td class=xl25>All Vehicles&nbsp;</td>
	  <td height=34 style='height:25.5pt'></td>
	  <td class=xl25>M/C&nbsp;</td>
	  <td class=xl25>Light&nbsp;</td>
	  <td class=xl25>Heavy&nbsp;</td>
	  <td class=xl25>All Vehicles&nbsp;</td>
	  <td height=34 style='height:25.5pt'></td>
	  <td class=xl25>M/C&nbsp;</td>
	  <td class=xl25>Light&nbsp;</td>
	  <td class=xl25>Heavy&nbsp;</td>
	  <td class=xl25>All Vehicles&nbsp;</td>
	 </tr>
 <tr height=34 style='height:25.5pt'>
  <td height=34 style='height:25.5pt'></td>
  <td colspan=1 rowspan ="3" class=xl30><rw:field id="sdate1" src="CF_SDATE"> &Field </rw:field> - <rw:field id="edate1" src="CF_EDATE"> &Field </rw:field>&nbsp;</td>
  <td colspan=2 class=xl30>Total Volume Per Lane</td>
<td class=x440 x:num><rw:field id="sumflow1_1perreport" src="SUMFLOW1_1PERREPORT"> &Field </rw:field> </td>
<td class=x440 x:num><rw:field id="sumflow2_1perreport" src="SUMFLOW2_1PERREPORT"> &Field </rw:field> </td>
<td class=x440 x:num><rw:field id="sumflow3_1perreport" src="SUMFLOW3_1PERREPORT"> &Field </rw:field> </td>
<td class=x440 x:num><rw:field id="sumtot_vol_1perreport" src="SUMTOT_VOL_1PERREPORT"> &Field </rw:field> </td>

  <td height=34 style='height:25.5pt'></td>
  <td colspan=1 rowspan ="3" class=xl30><rw:field id="sdate2" src="CF_SDATE"> &Field </rw:field> - <rw:field id="edate1" src="CF_EDATE"> &Field </rw:field>&nbsp;</td>
  <td colspan=2 class=xl30>Total Volume Per Lane</td>
<td class=x440 x:num><rw:field id="sumflow1_2perreport" src="SUMFLOW1_2PERREPORT"> &Field </rw:field> </td>
<td class=x440 x:num><rw:field id="sumflow2_2perreport" src="SUMFLOW2_2PERREPORT"> &Field </rw:field> </td>
<td class=x440 x:num><rw:field id="sumflow3_2perreport" src="SUMFLOW3_2PERREPORT"> &Field </rw:field> </td>
<td class=x440 x:num><rw:field id="sumtot_vol_2perreport" src="SUMTOT_VOL_2PERREPORT"> &Field </rw:field> </td>
  
  <td height=34 style='height:25.5pt'></td>
  <td colspan=1 rowspan ="3" class=xl30><rw:field id="sdate3" src="CF_SDATE"> &Field </rw:field> - <rw:field id="edate1" src="CF_EDATE"> &Field </rw:field>&nbsp;</td>
  <td colspan=2 class=xl30>Total Volume Per Lane</td>
<td class=x440 x:num><rw:field id="sumflow1_3perreport" src="SUMFLOW1_3PERREPORT"> &Field </rw:field> </td>
<td class=x440 x:num><rw:field id="sumflow2_3perreport" src="SUMFLOW2_3PERREPORT"> &Field </rw:field> </td>
<td class=x440 x:num><rw:field id="sumflow3_3perreport" src="SUMFLOW3_3PERREPORT"> &Field </rw:field> </td>
<td class=x440 x:num><rw:field id="sumtot_vol_3perreport" src="SUMTOT_VOL_3PERREPORT"> &Field </rw:field> </td>
  
  <td height=34 style='height:25.5pt'></td>
  <td colspan=1 rowspan ="3" class=xl30><rw:field id="sdate4" src="CF_SDATE"> &Field </rw:field> - <rw:field id="edate1" src="CF_EDATE"> &Field </rw:field>&nbsp;</td>
  <td colspan=2 class=xl30>Total Volume Per Lane</td>
<td class=x440 x:num><rw:field id="sumflow1_4perreport" src="SUMFLOW1_4PERREPORT"> &Field </rw:field> </td>
<td class=x440 x:num><rw:field id="sumflow2_4perreport" src="SUMFLOW2_4PERREPORT"> &Field </rw:field> </td>
<td class=x440 x:num><rw:field id="sumflow3_4perreport" src="SUMFLOW3_4PERREPORT"> &Field </rw:field> </td>
<td class=x440 x:num><rw:field id="sumtot_vol_4perreport" src="SUMTOT_VOL_4PERREPORT"> &Field </rw:field> </td>

  <td height=34 style='height:25.5pt'></td>
  <td colspan=1 rowspan ="3" class=xl30><rw:field id="sdate5" src="CF_SDATE"> &Field </rw:field> - <rw:field id="edate1" src="CF_EDATE"> &Field </rw:field>&nbsp;</td>
  <td colspan=2 class=xl30>Total Volume Per Lane</td>
<td class=x440 x:num><rw:field id="sumflow1_5perreport" src="SUMFLOW1_5PERREPORT"> &Field </rw:field> </td>
<td class=x440 x:num><rw:field id="sumflow2_5perreport" src="SUMFLOW2_5PERREPORT"> &Field </rw:field> </td>
<td class=x440 x:num><rw:field id="sumflow3_5perreport" src="SUMFLOW3_5PERREPORT"> &Field </rw:field> </td>
<td class=x440 x:num><rw:field id="sumtot_vol_5perreport" src="SUMTOT_VOL_5PERREPORT"> &Field </rw:field> </td>

  <td height=34 style='height:25.5pt'></td>
  <td colspan=1 rowspan ="3" class=xl30><rw:field id="sdate6" src="CF_SDATE"> &Field </rw:field> - <rw:field id="edate1" src="CF_EDATE"> &Field </rw:field>&nbsp;</td>
  <td colspan=2 class=xl30>Total Volume Per Lane</td>
<td class=x440 x:num><rw:field id="sumflow1_6perreport" src="SUMFLOW1_6PERREPORT"> &Field </rw:field> </td>
<td class=x440 x:num><rw:field id="sumflow2_6perreport" src="SUMFLOW2_6PERREPORT"> &Field </rw:field> </td>
<td class=x440 x:num><rw:field id="sumflow3_6perreport" src="SUMFLOW3_6PERREPORT"> &Field </rw:field> </td>
<td class=x440 x:num><rw:field id="sumtot_vol_6perreport" src="SUMTOT_VOL_6PERREPORT"> &Field </rw:field> </td>

  <td height=34 style='height:25.5pt'></td>
  <td colspan=1 rowspan ="3" class=xl30><rw:field id="sdate7" src="CF_SDATE"> &Field </rw:field> - <rw:field id="edate1" src="CF_EDATE"> &Field </rw:field>&nbsp;</td>
  <td colspan=2 class=xl30>Total Volume Per Lane</td>
<td class=x440 x:num><rw:field id="sumflow1_7perreport" src="SUMFLOW1_7PERREPORT"> &Field </rw:field> </td>
<td class=x440 x:num><rw:field id="sumflow2_7perreport" src="SUMFLOW2_7PERREPORT"> &Field </rw:field> </td>
<td class=x440 x:num><rw:field id="sumflow3_7perreport" src="SUMFLOW3_7PERREPORT"> &Field </rw:field> </td>
<td class=x440 x:num><rw:field id="sumtot_vol_7perreport" src="SUMTOT_VOL_7PERREPORT"> &Field </rw:field> </td>

  <td height=34 style='height:25.5pt'></td>
  <td colspan=1 rowspan ="3" class=xl30><rw:field id="sdate8" src="CF_SDATE"> &Field </rw:field> - <rw:field id="edate1" src="CF_EDATE"> &Field </rw:field>&nbsp;</td>
  <td colspan=2 class=xl30>Total Volume Per Lane</td>
<td class=x440 x:num><rw:field id="sumflow1_8perreport" src="SUMFLOW1_8PERREPORT"> &Field </rw:field> </td>
<td class=x440 x:num><rw:field id="sumflow2_8perreport" src="SUMFLOW2_8PERREPORT"> &Field </rw:field> </td>
<td class=x440 x:num><rw:field id="sumflow3_8perreport" src="SUMFLOW3_8PERREPORT"> &Field </rw:field> </td>
<td class=x440 x:num><rw:field id="sumtot_vol_8perreport" src="SUMTOT_VOL_8PERREPORT"> &Field </rw:field> </td>

 </tr>
 <tr height=34 style='height:25.5pt'>
  <td height=34 style='height:25.5pt'></td>
  <td colspan=2 class=xl30>Average Daily Volume Per Lane</td>
<td class=x440 x:num><rw:field id="cf_1" src="CF_1"> &Field </rw:field> </td>
<td class=x440 x:num><rw:field id="cf_2" src="CF_2"> &Field </rw:field> </td>
<td class=x440 x:num><rw:field id="cf_3" src="CF_3"> &Field </rw:field> </td>
<td class=x440 x:num><rw:field id="cf_4" src="CF_4"> &Field </rw:field> </td>

  <td height=34 style='height:25.5pt'></td>
  <td colspan=2 class=xl30>Average Daily Volume Per Lane</td>
<td class=x440 x:num><rw:field id="cf_5" src="CF_5"> &Field </rw:field> </td>
<td class=x440 x:num><rw:field id="cf_6" src="CF_6"> &Field </rw:field> </td>
<td class=x440 x:num><rw:field id="cf_7" src="CF_7"> &Field </rw:field> </td>
<td class=x440 x:num><rw:field id="cf_8" src="CF_8"> &Field </rw:field> </td>

  <td height=34 style='height:25.5pt'></td>
  <td colspan=2 class=xl30>Average Daily Volume Per Lane</td>
<td class=x440 x:num><rw:field id="cf_9" src="CF_9"> &Field </rw:field> </td>
<td class=x440 x:num><rw:field id="cf_10" src="CF_10"> &Field </rw:field> </td>
<td class=x440 x:num><rw:field id="cf_11" src="CF_11"> &Field </rw:field> </td>
<td class=x440 x:num><rw:field id="cf_12" src="CF_12"> &Field </rw:field> </td>

  <td height=34 style='height:25.5pt'></td>
  <td colspan=2 class=xl30>Average Daily Volume Per Lane</td>
<td class=x440 x:num><rw:field id="cf_13" src="CF_13"> &Field </rw:field> </td>
<td class=x440 x:num><rw:field id="cf_14" src="CF_14"> &Field </rw:field> </td>
<td class=x440 x:num><rw:field id="cf_15" src="CF_15"> &Field </rw:field> </td>
<td class=x440 x:num><rw:field id="cf_16" src="CF_16"> &Field </rw:field> </td>

  <td height=34 style='height:25.5pt'></td>
  <td colspan=2 class=xl30>Average Daily Volume Per Lane</td>
<td class=x440 x:num><rw:field id="cf_17" src="CF_17"> &Field </rw:field> </td>
<td class=x440 x:num><rw:field id="cf_18" src="CF_18"> &Field </rw:field> </td>
<td class=x440 x:num><rw:field id="cf_19" src="CF_19"> &Field </rw:field> </td>
<td class=x440 x:num><rw:field id="cf_20" src="CF_20"> &Field </rw:field> </td>

  <td height=34 style='height:25.5pt'></td>
  <td colspan=2 class=xl30>Average Daily Volume Per Lane</td>
<td class=x440 x:num><rw:field id="cf_21" src="CF_21"> &Field </rw:field> </td>
<td class=x440 x:num><rw:field id="cf_22" src="CF_22"> &Field </rw:field> </td>
<td class=x440 x:num><rw:field id="cf_23" src="CF_23"> &Field </rw:field> </td>
<td class=x440 x:num><rw:field id="cf_24" src="CF_24"> &Field </rw:field> </td>

  <td height=34 style='height:25.5pt'></td>
  <td colspan=2 class=xl30>Average Daily Volume Per Lane</td>
<td class=x440 x:num><rw:field id="cf_25" src="CF_25"> &Field </rw:field> </td>
<td class=x440 x:num><rw:field id="cf_26" src="CF_26"> &Field </rw:field> </td>
<td class=x440 x:num><rw:field id="cf_27" src="CF_27"> &Field </rw:field> </td>
<td class=x440 x:num><rw:field id="cf_28" src="CF_28"> &Field </rw:field> </td>
  
  <td height=34 style='height:25.5pt'></td>
  <td colspan=2 class=xl30>Average Daily Volume Per Lane</td>
<td class=x440 x:num><rw:field id="cf_29" src="CF_29"> &Field </rw:field> </td>
<td class=x440 x:num><rw:field id="cf_30" src="CF_30"> &Field </rw:field> </td>
<td class=x440 x:num><rw:field id="cf_31" src="CF_31"> &Field </rw:field> </td>
<td class=x440 x:num><rw:field id="cf_32" src="CF_32"> &Field </rw:field> </td>

 </tr>
 <tr height=34 style='height:25.5pt'>
   <td height=34 style='height:25.5pt'></td>
   <td colspan=2 class=xl30>Average Hourly Volume Per Lane</td>
<td class=x440 x:num><rw:field id="avgflow1_1perreport" src="AVGFLOW1_1PERREPORT"> &Field </rw:field> </td>
<td class=x440 x:num><rw:field id="avgflow2_1perreport" src="AVGFLOW2_1PERREPORT"> &Field </rw:field> </td>
<td class=x440 x:num><rw:field id="avgflow3_1perreport" src="AVGFLOW3_1PERREPORT"> &Field </rw:field> </td>
<td class=x440 x:num><rw:field id="avgtot_vol_1perreport" src="AVGTOT_VOL_1PERREPORT"> &Field </rw:field> </td>

  <td height=34 style='height:25.5pt'></td>
  <td colspan=2 class=xl30>Average Hourly Volume Per Lane</td>
<td class=x440 x:num><rw:field id="avgflow1_2perreport" src="AVGFLOW1_2PERREPORT"> &Field </rw:field> </td>
<td class=x440 x:num><rw:field id="avgflow2_2perreport" src="AVGFLOW2_2PERREPORT"> &Field </rw:field> </td>
<td class=x440 x:num><rw:field id="avgflow3_2perreport" src="AVGFLOW3_2PERREPORT"> &Field </rw:field> </td>
<td class=x440 x:num><rw:field id="avgtot_vol_2perreport" src="AVGTOT_VOL_2PERREPORT"> &Field </rw:field> </td>
  
  <td height=34 style='height:25.5pt'></td>
  <td colspan=2 class=xl30>Average Hourly Volume Per Lane</td>
<td class=x440 x:num><rw:field id="avgflow1_3perreport" src="AVGFLOW1_3PERREPORT"> &Field </rw:field> </td>
<td class=x440 x:num><rw:field id="avgflow2_3perreport" src="AVGFLOW2_3PERREPORT"> &Field </rw:field> </td>
<td class=x440 x:num><rw:field id="avgflow3_3perreport" src="AVGFLOW3_3PERREPORT"> &Field </rw:field> </td>
<td class=x440 x:num><rw:field id="avgtot_vol_3perreport" src="AVGTOT_VOL_3PERREPORT"> &Field </rw:field> </td>

  <td height=34 style='height:25.5pt'></td>
  <td colspan=2 class=xl30>Average Hourly Volume Per Lane</td>
<td class=x440 x:num><rw:field id="avgflow1_4perreport" src="AVGFLOW1_4PERREPORT"> &Field </rw:field> </td>
<td class=x440 x:num><rw:field id="avgflow2_4perreport" src="AVGFLOW2_4PERREPORT"> &Field </rw:field> </td>
<td class=x440 x:num><rw:field id="avgflow3_4perreport" src="AVGFLOW3_4PERREPORT"> &Field </rw:field> </td>
<td class=x440 x:num><rw:field id="avgtot_vol_4perreport" src="AVGTOT_VOL_4PERREPORT"> &Field </rw:field> </td>
   
  <td height=34 style='height:25.5pt'></td>
  <td colspan=2 class=xl30>Average Hourly Volume Per Lane</td>
<td class=x440 x:num><rw:field id="avgflow1_5perreport" src="AVGFLOW1_5PERREPORT"> &Field </rw:field> </td>
<td class=x440 x:num><rw:field id="avgflow2_5perreport" src="AVGFLOW2_5PERREPORT"> &Field </rw:field> </td>
<td class=x440 x:num><rw:field id="avgflow3_5perreport" src="AVGFLOW3_5PERREPORT"> &Field </rw:field> </td>
<td class=x440 x:num><rw:field id="avgtot_vol_5perreport" src="AVGTOT_VOL_5PERREPORT"> &Field </rw:field> </td>
   
  <td height=34 style='height:25.5pt'></td>
  <td colspan=2 class=xl30>Average Hourly Volume Per Lane</td>
<td class=x440 x:num><rw:field id="avgflow1_6perreport" src="AVGFLOW1_6PERREPORT"> &Field </rw:field> </td>
<td class=x440 x:num><rw:field id="avgflow2_6perreport" src="AVGFLOW2_6PERREPORT"> &Field </rw:field> </td>
<td class=x440 x:num><rw:field id="avgflow3_6perreport" src="AVGFLOW3_6PERREPORT"> &Field </rw:field> </td>
<td class=x440 x:num><rw:field id="avgtot_vol_6perreport" src="AVGTOT_VOL_6PERREPORT"> &Field </rw:field> </td>

  <td height=34 style='height:25.5pt'></td>
  <td colspan=2 class=xl30>Average Hourly Volume Per Lane</td>
<td class=x440 x:num><rw:field id="avgflow1_7perreport" src="AVGFLOW1_7PERREPORT"> &Field </rw:field> </td>
<td class=x440 x:num><rw:field id="avgflow2_7perreport" src="AVGFLOW2_7PERREPORT"> &Field </rw:field> </td>
<td class=x440 x:num><rw:field id="avgflow3_7perreport" src="AVGFLOW3_7PERREPORT"> &Field </rw:field> </td>
<td class=x440 x:num><rw:field id="avgtot_vol_7perreport" src="AVGTOT_VOL_7PERREPORT"> &Field </rw:field> </td>

  <td height=34 style='height:25.5pt'></td>
  <td colspan=2 class=xl30>Average Hourly Volume Per Lane</td>
<td class=x440 x:num><rw:field id="avgflow1_8perreport" src="AVGFLOW1_8PERREPORT"> &Field </rw:field> </td>
<td class=x440 x:num><rw:field id="avgflow2_8perreport" src="AVGFLOW2_8PERREPORT"> &Field </rw:field> </td>
<td class=x440 x:num><rw:field id="avgflow3_8perreport" src="AVGFLOW3_8PERREPORT"> &Field </rw:field> </td>
<td class=x440 x:num><rw:field id="avgtot_vol_8perreport" src="AVGTOT_VOL_8PERREPORT"> &Field </rw:field> </td>

 </tr>
</rw:foreach>
</table>

<table>
	 <tr height=17 style='height:12.75pt'>
	  <td height=17 style='height:12.75pt'></td>
	  <td colspan=7>&nbsp;</td>
	 </tr>
	 <tr height=17 style='height:12.75pt'>
	  <td height=17 style='height:12.75pt'></td>
	  <td colspan=7>&nbsp;</td>
	 </tr>
	 <tr height=17 style='mso-height-source:userset;height:42.75pt'>
	  <td height=57 style='height:42.75pt'></td>
	  <td class=x442 width=64 style='width:48pt'>OVERALL COMPUTATION</td>
	 </tr>
  
  <tr height=34 style='height:25.5pt'>
   <td height=34 style='height:25.5pt'></td>
   <td colspan="1" rowspan="2" class=xl25>Date</td>
   <td colspan="2" rowspan="2" class=xl25>Volume Type</td>
   <td colspan="4" class=xl25>Vehicle Category</td>
 </tr>
  
<tr height=34 style='height:25.5pt'>
  <td height=34 style='height:25.5pt'></td>
  <td class=xl25>M/C&nbsp;</td>
  <td class=xl25>Light&nbsp;</td>
  <td class=xl25>Heavy&nbsp;</td>
  <td class=xl25>All Vehicles&nbsp;</td>
 </tr>

<rw:foreach id="G_to_char_date_val_dd_MON_rr__foreach" src="G_to_char_date_val_dd_MON_rr_">

 <tr height=34 style='height:25.5pt'>
	<td height=34 style='height:25.5pt'></td>
	<td class=xl40 x:num><rw:field id="dtv1" src="dtv"> &Field </rw:field> </td>
	<td colspan=2 class=xl30>Daily Total Volume</td>
	<td class=x440 x:num><rw:field id="cf_overall_summc" src="CF_OVERALL_SUMMC"> &Field </rw:field> </td>
	<td class=x440 x:num><rw:field id="cf_overall_sumlight" src="CF_OVERALL_SUMLIGHT"> &Field </rw:field> </td>
	<td class=x440 x:num><rw:field id="cf_overall_sumheavy" src="CF_OVERALL_SUMHEAVY"> &Field </rw:field> </td>
	<td class=x440 x:num><rw:field id="cf_overall_sumtotal" src="CF_OVERALL_SUMTOTAL"> &Field </rw:field> </td>
 </tr>
 
</rw:foreach>
 
  <tr height=34 style='height:25.5pt'>
	<td height=34 style='height:25.5pt'></td>
	<td colspan=1 rowspan ="3" class=xl30><rw:field id="sdate4" src="CF_SDATE"> &Field </rw:field> - <rw:field id="edate1" src="CF_EDATE"> &Field </rw:field>&nbsp;</td>
	<td colspan=2 class=xl30>Total Volume</td>
	<td class=x440 x:num><rw:field id="sumcf_overall_summc" src="SUMCF_OVERALL_SUMMC"> &Field </rw:field> </td>
	<td class=x440 x:num><rw:field id="sumcf_overall_sumlight" src="SUMCF_OVERALL_SUMLIGHT"> &Field </rw:field> </td>
	<td class=x440 x:num><rw:field id="sumcf_overall_sumheavy" src="SUMCF_OVERALL_SUMHEAVY"> &Field </rw:field> </td>
	<td class=x440 x:num><rw:field id="sumcf_overall_sumtotal" src="SUMCF_OVERALL_SUMTOTAL"> &Field </rw:field> </td>
 </tr>
 
  <tr height=34 style='height:25.5pt'>
	<td height=34 style='height:25.5pt'></td>
	<td colspan=2 class=xl30>Average Daily Volume</td>
	<td class=x440 x:num><rw:field id="avgcf_overall_summc" src="AVGCF_OVERALL_SUMMC"> &Field </rw:field> </td>
	<td class=x440 x:num><rw:field id="avgcf_overall_sumlight" src="AVGCF_OVERALL_SUMLIGHT"> &Field </rw:field> </td>
	<td class=x440 x:num><rw:field id="avgcf_overall_sumheavy" src="AVGCF_OVERALL_SUMHEAVY"> &Field </rw:field> </td>
	<td class=x440 x:num><rw:field id="avgcf_overall_sumtotal" src="AVGCF_OVERALL_SUMTOTAL"> &Field </rw:field> </td>
 </tr>
 <tr height=34 style='height:25.5pt'>
	<td height=34 style='height:25.5pt'></td>
	<td colspan=2 class=xl30>Average Hourly Volume</td>
	<td class=x440 x:num><rw:field id="avgtime_cf_overall_summc" src="AVGTIME_CF_OVERALL_SUMMC"> &Field </rw:field> </td>
	<td class=x440 x:num><rw:field id="avgtime_cf_overall_sumlight" src="AVGTIME_CF_OVERALL_SUMLIGHT"> &Field </rw:field> </td>
	<td class=x440 x:num><rw:field id="avgtime_cf_overall_sumheavy" src="AVGTIME_CF_OVERALL_SUMHEAVY"> &Field </rw:field> </td>
	<td class=x440 x:num><rw:field id="avgtime_cf_overall_sumtotal" src="AVGTIME_CF_OVERALL_SUMTOTAL"> &Field </rw:field> </td>
 </tr>
 
  
<!--
 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td colspan=7>&nbsp;</td>
 </tr>

 <tr height=34 style='height:25.5pt'>
   <td height=34 style='height:25.5pt'></td>
   <td colspan="2" rowspan="2" class=xl25>Date&nbsp;</td>
   <td colspan="4" class=xl25>Average Daily Volume</td>
 </tr>
  
<tr height=34 style='height:25.5pt'>
  <td height=34 style='height:25.5pt'></td>
  <td class=xl25>M/C&nbsp;</td>
  <td class=xl25>Light&nbsp;</td>
  <td class=xl25>Heavy&nbsp;</td>
  <td class=xl25>All Vehicles&nbsp;</td>
 </tr>

<tr height=34 style='height:25.5pt'>
  <td height=34 style='height:25.5pt'></td>
  <td colspan=2 class=xl30><rw:field id="sdate2" src="CF_SDATE"> &Field </rw:field> - <rw:field id="edate2" src="CF_EDATE"> &Field </rw:field>&nbsp;</td>
  <td class=x440 x:num><rw:field id="avgmc" src="AvgmcPerReport"> &Field </rw:field> </td>
  <td class=x440 x:num><rw:field id="avglight" src="AvglightPerReport"> &Field </rw:field></td>
  <td class=x440 x:num><rw:field id="avgheavy" src="AvgheavyPerReport"> &Field </rw:field></td>
  <td class=x440 x:num><rw:field id="avgtotal" src="AvgtotalPerReport"> &Field </rw:field></td>
 </tr>
 -->
 
 <![if supportMisalignedColumns]>
 <tr height=0 style='display:none'>
  <td width=64 style='width:48pt'></td>
  <td width=130 style='width:98pt'></td>
  <td width=100 style='width:75pt'></td>
  <td width=95 style='width:71pt'></td>
  <td width=64 style='width:48pt'></td>
  <td width=64 style='width:48pt'></td>
  <td width=64 style='width:48pt'></td>
  <td width=111 style='width:83pt'></td>
 </tr>
 <![endif]>
</table>

</br> </br>

<table><tr><td>&nbsp;</td></tr></table>

<table border=0 cellpadding=0 cellspacing=0 width=564 style='border-collapse:
 collapse;table-layout:auto;width:564pt'>
<tr>
<td height=36 width=64 style='height:27.0pt;width:48pt'></td>
<td width=100 class=x441>FHWA class 1:</td>
<td width=400 class=x441 colspan=4>Motorcycles</td>
</tr>

<tr>
<td height=36 width=64 style='height:27.0pt;width:48pt'></td>
<td width=100 class=x441>FHWA class 2-3:</td>
<td width=400 class=x441 colspan=4>Light Vehicles (Passenger Cars; 2 Axles, 4-Tire Single Units; Pickup/Van - with 1 or 2 Axle Trailers)</td>
</tr>

<tr>
<td height=36 width=64 style='height:27.0pt;width:48pt'></td> 
<td width=100 class=x441>FHWA class 4-13:</td> 
<td width=400 class=x441 colspan=4>Heavy Vehicles (Bus or other Heavy Goods Vehicles)</td>
</tr>
</table>

</body>

 </html>

</rw:report>