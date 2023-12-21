<%@ taglib uri="/WEB-INF/lib/reports_tld.jar" prefix="rw" %>
<%@ page language="java" import="java.io.*" errorPage="/rwerror.jsp" session="false" %>
<%@ page contentType="application/vnd.ms-excel" %>
<rw:report id="report">
<rw:objects id="objects">
<?xml version="1.0" encoding="WINDOWS-1252" ?>
<report name="EMAS_Counting_Station_TT187_LA" DTDVersion="9.0.2.0.10"
 beforeReportTrigger="beforereport">
  <xmlSettings xmlTag="EMAS_COUNTING_STATION_TT187_LA" xmlPrologType="text">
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
      <displayInfo x="6.95203" y="5.06238" width="0.69995" height="0.19995"/>
      <group name="G_OBJ_ID1">
        <displayInfo x="6.64429" y="5.58606" width="1.27551" height="0.77246"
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
      <displayInfo x="6.94177" y="3.06250" width="0.69995" height="0.19995"/>
      <group name="G_OBJ_ID">
        <displayInfo x="6.90405" y="3.84570" width="1.21301" height="0.77246"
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
      <displayInfo x="5.34790" y="3.03113" width="0.69995" height="0.19995"/>
      <group name="G_count_date_val">
        <displayInfo x="5.00806" y="3.61670" width="1.42126" height="0.43066"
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
      <displayInfo x="3.28125" y="3.01025" width="0.98950" height="0.23962"/>
      <group name="G_EWAY_NAME">
        <displayInfo x="3.12268" y="3.62500" width="1.34839" height="0.60156"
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
      <![CDATA[SELECT line_break, date_val as dt, time_val as time,FLOW1_1,FLOW2_1,FLOW3_1,TOT_VOL_1,FLOW1_2,FLOW2_2,FLOW3_2,TOT_VOL_2,FLOW1_3,FLOW2_3,FLOW3_3,TOT_VOL_3,FLOW1_4,FLOW2_4,FLOW3_4,TOT_VOL_4,FLOW1_5,FLOW2_5,FLOW3_5,TOT_VOL_5,FLOW1_6,FLOW2_6,FLOW3_6,TOT_VOL_6,FLOW1_7,FLOW2_7,FLOW3_7,TOT_VOL_7,FLOW1_8,FLOW2_8,FLOW3_8,TOT_VOL_8
FROM ROAD_SAFETY_DATA_TT187_PREF
ORDER BY line_break,dt, time]]>
      </select>
      <displayInfo x="1.03101" y="2.51953" width="0.69995" height="0.22913"/>
      <group name="G_line_break">
        <displayInfo x="0.39807" y="3.09277" width="1.96667" height="1.62695"
        />
        <dataItem name="line_break" datatype="vchar2" columnOrder="63"
         width="20" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Line Break">
          <dataDescriptor expression="line_break"
           descriptiveExpression="LINE_BREAK" order="1" width="20"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <summary name="CS_Lane_1_1" source="FLOW1_1" function="average"
         width="20" precision="10" reset="G_line_break" compute="report"
         defaultWidth="0" defaultHeight="0" columnFlags="8"
         defaultLabel="Cs Lane Mc">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="CS_Lane_1_2" source="FLOW2_1" function="average"
         width="20" precision="10" reset="G_line_break" compute="report"
         defaultWidth="0" defaultHeight="0" columnFlags="8"
         defaultLabel="Cs Lane 1 2">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="CS_Lane_1_3" source="FLOW3_1" function="average"
         width="20" precision="10" reset="G_line_break" compute="report"
         defaultWidth="0" defaultHeight="0" columnFlags="8"
         defaultLabel="Cs Lane 1 3">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="CS_Lane_1_4" source="TOT_VOL_1" function="average"
         width="20" precision="10" reset="G_line_break" compute="report"
         defaultWidth="0" defaultHeight="0" columnFlags="8"
         defaultLabel="Cs Lane 1 4">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="CS_Lane_2_1" source="FLOW1_2" function="average"
         width="20" precision="10" reset="G_line_break" compute="report"
         defaultWidth="0" defaultHeight="0" columnFlags="8"
         defaultLabel="Cs Lane 2 1">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="CS_Lane_2_2" source="FLOW2_2" function="average"
         width="20" precision="10" reset="G_line_break" compute="report"
         defaultWidth="0" defaultHeight="0" columnFlags="8"
         defaultLabel="Cs Lane 2 2">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="CS_Lane_2_3" source="FLOW3_2" function="average"
         width="20" precision="10" reset="G_line_break" compute="report"
         defaultWidth="0" defaultHeight="0" columnFlags="8"
         defaultLabel="Cs Lane 2 3">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="CS_Lane_2_4" source="TOT_VOL_2" function="average"
         width="20" precision="10" reset="G_line_break" compute="report"
         defaultWidth="0" defaultHeight="0" columnFlags="8"
         defaultLabel="Cs Lane 2 4">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="CS_Lane_3_1" source="FLOW1_3" function="average"
         width="20" precision="10" reset="G_line_break" compute="report"
         defaultWidth="0" defaultHeight="0" columnFlags="8"
         defaultLabel="Cs Lane 3 1">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="CS_Lane_3_2" source="FLOW2_3" function="average"
         width="20" precision="10" reset="G_line_break" compute="report"
         defaultWidth="0" defaultHeight="0" columnFlags="8"
         defaultLabel="Cs Lane 3 2">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="CS_Lane_3_3" source="FLOW3_3" function="average"
         width="20" precision="10" reset="G_line_break" compute="report"
         defaultWidth="0" defaultHeight="0" columnFlags="8"
         defaultLabel="Cs Lane 3 3">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="CS_Lane_3_4" source="TOT_VOL_3" function="average"
         width="20" precision="10" reset="G_line_break" compute="report"
         defaultWidth="0" defaultHeight="0" columnFlags="8"
         defaultLabel="Cs Lane 3 4">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="CS_Lane_4_1" source="FLOW1_4" function="average"
         width="20" precision="10" reset="G_line_break" compute="report"
         defaultWidth="0" defaultHeight="0" columnFlags="8"
         defaultLabel="Cs Lane 4 1">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="CS_Lane_4_2" source="FLOW2_4" function="average"
         width="20" precision="10" reset="G_line_break" compute="report"
         defaultWidth="0" defaultHeight="0" columnFlags="8"
         defaultLabel="Cs Lane 4 2">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="CS_Lane_4_3" source="FLOW3_4" function="average"
         width="20" precision="10" reset="G_line_break" compute="report"
         defaultWidth="0" defaultHeight="0" columnFlags="8"
         defaultLabel="Cs Lane 4 3">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="CS_Lane_4_4" source="TOT_VOL_4" function="average"
         width="20" precision="10" reset="G_line_break" compute="report"
         defaultWidth="0" defaultHeight="0" columnFlags="8"
         defaultLabel="Cs Lane 4 4">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="CS_Lane_5_1" source="FLOW1_5" function="average"
         width="20" precision="10" reset="G_line_break" compute="report"
         defaultWidth="0" defaultHeight="0" columnFlags="8"
         defaultLabel="Cs Lane 5 1">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="CS_Lane_5_2" source="FLOW2_5" function="average"
         width="20" precision="10" reset="G_line_break" compute="report"
         defaultWidth="0" defaultHeight="0" columnFlags="8"
         defaultLabel="Cs Lane 5 2">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="CS_Lane_5_3" source="FLOW3_5" function="average"
         width="20" precision="10" reset="G_line_break" compute="report"
         defaultWidth="0" defaultHeight="0" columnFlags="8"
         defaultLabel="Cs Lane 5 3">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="CS_Lane_5_4" source="TOT_VOL_5" function="average"
         width="20" precision="10" reset="G_line_break" compute="report"
         defaultWidth="0" defaultHeight="0" columnFlags="8"
         defaultLabel="Cs Lane 5 4">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="CS_Lane_6_1" source="FLOW1_6" function="average"
         width="20" precision="10" reset="G_line_break" compute="report"
         defaultWidth="0" defaultHeight="0" columnFlags="8"
         defaultLabel="Cs Lane 6 1">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="CS_Lane_6_2" source="FLOW2_6" function="average"
         width="20" precision="10" reset="G_line_break" compute="report"
         defaultWidth="0" defaultHeight="0" columnFlags="8"
         defaultLabel="Cs Lane 6 2">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="CS_Lane_6_3" source="FLOW3_6" function="average"
         width="20" precision="10" reset="G_line_break" compute="report"
         defaultWidth="0" defaultHeight="0" columnFlags="8"
         defaultLabel="Cs Lane 6 3">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="CS_Lane_6_4" source="TOT_VOL_6" function="average"
         width="20" precision="10" reset="G_line_break" compute="report"
         defaultWidth="0" defaultHeight="0" columnFlags="8"
         defaultLabel="Cs Lane 6 4">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="CS_Lane_7_1" source="FLOW1_7" function="average"
         width="20" precision="10" reset="G_line_break" compute="report"
         defaultWidth="0" defaultHeight="0" columnFlags="8"
         defaultLabel="Cs Lane 7 1">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="CS_Lane_7_2" source="FLOW2_7" function="average"
         width="20" precision="10" reset="G_line_break" compute="report"
         defaultWidth="0" defaultHeight="0" columnFlags="8"
         defaultLabel="Cs Lane 7 2">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="CS_Lane_7_3" source="FLOW3_7" function="average"
         width="20" precision="10" reset="G_line_break" compute="report"
         defaultWidth="0" defaultHeight="0" columnFlags="8"
         defaultLabel="Cs Lane 7 3">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="CS_Lane_7_4" source="TOT_VOL_7" function="average"
         width="20" precision="10" reset="G_line_break" compute="report"
         defaultWidth="0" defaultHeight="0" columnFlags="8"
         defaultLabel="Cs Lane 7 4">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="CS_Lane_8_1" source="FLOW1_8" function="average"
         width="20" precision="10" reset="G_line_break" compute="report"
         defaultWidth="0" defaultHeight="0" columnFlags="8"
         defaultLabel="Cs Lane 8 1">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="CS_Lane_8_2" source="FLOW2_8" function="average"
         width="20" precision="10" reset="G_line_break" compute="report"
         defaultWidth="0" defaultHeight="0" columnFlags="8"
         defaultLabel="Cs Lane 8 2">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="CS_Lane_8_3" source="FLOW3_8" function="average"
         width="20" precision="10" reset="G_line_break" compute="report"
         defaultWidth="0" defaultHeight="0" columnFlags="8"
         defaultLabel="Cs Lane 8 3">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="CS_Lane_8_4" source="TOT_VOL_8" function="average"
         width="20" precision="10" reset="G_line_break" compute="report"
         defaultWidth="0" defaultHeight="0" columnFlags="8"
         defaultLabel="Cs Lane 8 4">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <formula name="CF_1" source="cf_1formula0119" datatype="number"
         width="20" precision="10" defaultWidth="120000" defaultHeight="10000"
         columnFlags="16" defaultLabel="Cf 1" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_2" source="cf_2formula" datatype="number" width="20"
         precision="10" defaultWidth="120000" defaultHeight="10000"
         columnFlags="16" defaultLabel="Cf 2" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_3" source="cf_3formula" datatype="number" width="20"
         precision="10" defaultWidth="120000" defaultHeight="10000"
         columnFlags="16" defaultLabel="Cf 3" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_4" source="cf_4formula" datatype="number" width="20"
         precision="10" defaultWidth="120000" defaultHeight="10000"
         columnFlags="16" defaultLabel="Cf 4" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_5" source="cf_5formula" datatype="number" width="20"
         precision="10" defaultWidth="120000" defaultHeight="10000"
         columnFlags="16" defaultLabel="Cf 5" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_6" source="cf_6formula" datatype="number" width="20"
         precision="10" defaultWidth="120000" defaultHeight="10000"
         columnFlags="16" defaultLabel="Cf 6" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_7" source="cf_7formula" datatype="number" width="20"
         precision="10" defaultWidth="120000" defaultHeight="10000"
         columnFlags="16" defaultLabel="Cf 7" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_8" source="cf_8formula" datatype="number" width="20"
         precision="10" defaultWidth="120000" defaultHeight="10000"
         columnFlags="16" defaultLabel="Cf 8" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_9" source="cf_9formula" datatype="number" width="20"
         precision="10" defaultWidth="120000" defaultHeight="10000"
         columnFlags="16" defaultLabel="Cf 9" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_10" source="cf_10formula" datatype="number"
         width="20" precision="10" defaultWidth="120000" defaultHeight="10000"
         columnFlags="16" defaultLabel="Cf 10" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_11" source="cf_11formula" datatype="number"
         width="20" precision="10" defaultWidth="120000" defaultHeight="10000"
         columnFlags="16" defaultLabel="Cf 11" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_12" source="cf_12formula" datatype="number"
         width="20" precision="10" defaultWidth="120000" defaultHeight="10000"
         columnFlags="16" defaultLabel="Cf 12" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_13" source="cf_13formula" datatype="number"
         width="20" precision="10" defaultWidth="120000" defaultHeight="10000"
         columnFlags="16" defaultLabel="Cf 13" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_14" source="cf_14formula" datatype="number"
         width="20" precision="10" defaultWidth="120000" defaultHeight="10000"
         columnFlags="16" defaultLabel="Cf 14" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_15" source="cf_15formula" datatype="number"
         width="20" precision="10" defaultWidth="120000" defaultHeight="10000"
         columnFlags="16" defaultLabel="Cf 15" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_16" source="cf_16formula" datatype="number"
         width="20" precision="10" defaultWidth="120000" defaultHeight="10000"
         columnFlags="16" defaultLabel="Cf 16" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_17" source="cf_17formula" datatype="number"
         width="20" precision="10" defaultWidth="120000" defaultHeight="10000"
         columnFlags="16" defaultLabel="Cf 17" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_18" source="cf_18formula" datatype="number"
         width="20" precision="10" defaultWidth="120000" defaultHeight="10000"
         columnFlags="16" defaultLabel="Cf 18" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_19" source="cf_19formula" datatype="number"
         width="20" precision="10" defaultWidth="120000" defaultHeight="10000"
         columnFlags="16" defaultLabel="Cf 19" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_20" source="cf_20formula" datatype="number"
         width="20" precision="10" defaultWidth="120000" defaultHeight="10000"
         columnFlags="16" defaultLabel="Cf 20" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_21" source="cf_21formula" datatype="number"
         width="20" precision="10" defaultWidth="120000" defaultHeight="10000"
         columnFlags="16" defaultLabel="Cf 21" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_22" source="cf_22formula" datatype="number"
         width="20" precision="10" defaultWidth="120000" defaultHeight="10000"
         columnFlags="16" defaultLabel="Cf 22" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_23" source="cf_23formula" datatype="number"
         width="20" precision="10" defaultWidth="120000" defaultHeight="10000"
         columnFlags="16" defaultLabel="Cf 23" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_24" source="cf_24formula" datatype="number"
         width="20" precision="10" defaultWidth="120000" defaultHeight="10000"
         columnFlags="16" defaultLabel="Cf 24" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_25" source="cf_25formula" datatype="number"
         width="20" precision="10" defaultWidth="120000" defaultHeight="10000"
         columnFlags="16" defaultLabel="Cf 25" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_26" source="cf_26formula" datatype="number"
         width="20" precision="10" defaultWidth="120000" defaultHeight="10000"
         columnFlags="16" defaultLabel="Cf 26" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_27" source="cf_27formula" datatype="number"
         width="20" precision="10" defaultWidth="120000" defaultHeight="10000"
         columnFlags="16" defaultLabel="Cf 27" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_28" source="cf_28formula" datatype="number"
         width="20" precision="10" defaultWidth="120000" defaultHeight="10000"
         columnFlags="16" defaultLabel="Cf 28" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_29" source="cf_29formula" datatype="number"
         width="20" precision="10" defaultWidth="120000" defaultHeight="10000"
         columnFlags="16" defaultLabel="Cf 29" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_30" source="cf_30formula" datatype="number"
         width="20" precision="10" defaultWidth="120000" defaultHeight="10000"
         columnFlags="16" defaultLabel="Cf 30" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_31" source="cf_31formula" datatype="number"
         width="20" precision="10" defaultWidth="120000" defaultHeight="10000"
         columnFlags="16" defaultLabel="Cf 31" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_32" source="cf_32formula" datatype="number"
         width="20" precision="10" defaultWidth="120000" defaultHeight="10000"
         columnFlags="16" defaultLabel="Cf 32" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <summary name="SumFLOW1_1Perline_break" source="FLOW1_1"
         function="sum" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="520" defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgFLOW1_1Perline_break" source="FLOW1_1"
         function="average" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="520" defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumFLOW2_1Perline_break" source="FLOW2_1"
         function="sum" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="520" defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgFLOW2_1Perline_break" source="FLOW2_1"
         function="average" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="520" defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumFLOW3_1Perline_break" source="FLOW3_1"
         function="sum" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="520" defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgFLOW3_1Perline_break" source="FLOW3_1"
         function="average" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="520" defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumTOT_VOL_1Perline_break" source="TOT_VOL_1"
         function="sum" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="520" defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgTOT_VOL_1Perline_break" source="TOT_VOL_1"
         function="average" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="520" defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumFLOW1_2Perline_break" source="FLOW1_2"
         function="sum" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="520" defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgFLOW1_2Perline_break" source="FLOW1_2"
         function="average" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="520" defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumFLOW2_2Perline_break" source="FLOW2_2"
         function="sum" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="520" defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgFLOW2_2Perline_break" source="FLOW2_2"
         function="average" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="520" defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumFLOW3_2Perline_break" source="FLOW3_2"
         function="sum" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="520" defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgFLOW3_2Perline_break" source="FLOW3_2"
         function="average" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="520" defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumTOT_VOL_2Perline_break" source="TOT_VOL_2"
         function="sum" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="520" defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgTOT_VOL_2Perline_break" source="TOT_VOL_2"
         function="average" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="520" defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumFLOW1_3Perline_break" source="FLOW1_3"
         function="sum" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="520" defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgFLOW1_3Perline_break" source="FLOW1_3"
         function="average" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="520" defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumFLOW2_3Perline_break" source="FLOW2_3"
         function="sum" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="520" defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgFLOW2_3Perline_break" source="FLOW2_3"
         function="average" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="520" defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumFLOW3_3Perline_break" source="FLOW3_3"
         function="sum" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="520" defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgFLOW3_3Perline_break" source="FLOW3_3"
         function="average" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="520" defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumTOT_VOL_3Perline_break" source="TOT_VOL_3"
         function="sum" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="520" defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgTOT_VOL_3Perline_break" source="TOT_VOL_3"
         function="average" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="520" defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumFLOW1_4Perline_break" source="FLOW1_4"
         function="sum" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="520" defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgFLOW1_4Perline_break" source="FLOW1_4"
         function="average" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="520" defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumFLOW2_4Perline_break" source="FLOW2_4"
         function="sum" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="520" defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgFLOW2_4Perline_break" source="FLOW2_4"
         function="average" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="520" defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumFLOW3_4Perline_break" source="FLOW3_4"
         function="sum" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="520" defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgFLOW3_4Perline_break" source="FLOW3_4"
         function="average" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="520" defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumTOT_VOL_4Perline_break" source="TOT_VOL_4"
         function="sum" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="520" defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgTOT_VOL_4Perline_break" source="TOT_VOL_4"
         function="average" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="520" defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumFLOW1_5Perline_break" source="FLOW1_5"
         function="sum" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="520" defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgFLOW1_5Perline_break" source="FLOW1_5"
         function="average" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="520" defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumFLOW2_5Perline_break" source="FLOW2_5"
         function="sum" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="520" defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgFLOW2_5Perline_break" source="FLOW2_5"
         function="average" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="520" defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumFLOW3_5Perline_break" source="FLOW3_5"
         function="sum" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="520" defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgFLOW3_5Perline_break" source="FLOW3_5"
         function="average" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="520" defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumTOT_VOL_5Perline_break" source="TOT_VOL_5"
         function="sum" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="520" defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgTOT_VOL_5Perline_break" source="TOT_VOL_5"
         function="average" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="520" defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumFLOW1_6Perline_break" source="FLOW1_6"
         function="sum" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="520" defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgFLOW1_6Perline_break" source="FLOW1_6"
         function="average" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="520" defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumFLOW2_6Perline_break" source="FLOW2_6"
         function="sum" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="520" defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgFLOW2_6Perline_break" source="FLOW2_6"
         function="average" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="520" defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumFLOW3_6Perline_break" source="FLOW3_6"
         function="sum" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="520" defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgFLOW3_6Perline_break" source="FLOW3_6"
         function="average" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="520" defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumTOT_VOL_6Perline_break" source="TOT_VOL_6"
         function="sum" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="520" defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgTOT_VOL_6Perline_break" source="TOT_VOL_6"
         function="average" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="520" defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumFLOW1_7Perline_break" source="FLOW1_7"
         function="sum" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="520" defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgFLOW1_7Perline_break" source="FLOW1_7"
         function="average" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="520" defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumFLOW2_7Perline_break" source="FLOW2_7"
         function="sum" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="520" defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgFLOW2_7Perline_break" source="FLOW2_7"
         function="average" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="520" defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumFLOW3_7Perline_break" source="FLOW3_7"
         function="sum" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="520" defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgFLOW3_7Perline_break" source="FLOW3_7"
         function="average" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="520" defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumTOT_VOL_7Perline_break" source="TOT_VOL_7"
         function="sum" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="520" defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgTOT_VOL_7Perline_break" source="TOT_VOL_7"
         function="average" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="520" defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumFLOW1_8Perline_break" source="FLOW1_8"
         function="sum" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="520" defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgFLOW1_8Perline_break" source="FLOW1_8"
         function="average" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="520" defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumFLOW2_8Perline_break" source="FLOW2_8"
         function="sum" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="520" defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgFLOW2_8Perline_break" source="FLOW2_8"
         function="average" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="520" defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumFLOW3_8Perline_break" source="FLOW3_8"
         function="sum" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="520" defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgFLOW3_8Perline_break" source="FLOW3_8"
         function="average" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="520" defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumTOT_VOL_8Perline_break" source="TOT_VOL_8"
         function="sum" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="520" defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgTOT_VOL_8Perline_break" source="TOT_VOL_8"
         function="average" width="22" precision="9" reset="G_line_break"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="520" defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
      </group>
      <group name="G_dt">
        <displayInfo x="0.42468" y="4.90637" width="1.93982" height="0.94336"
        />
        <dataItem name="dt" datatype="date" oracleDatatype="date"
         columnOrder="29" width="9" defaultWidth="80000" defaultHeight="10000"
         columnFlags="33" defaultLabel="Dt">
          <dataDescriptor expression="date_val" descriptiveExpression="DT"
           order="2" oracleDatatype="date" width="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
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
      <group name="G_time">
        <displayInfo x="0.43970" y="6.22791" width="2.00830" height="3.84863"
        />
        <dataItem name="time" datatype="vchar2" columnOrder="30" width="4"
         defaultWidth="40000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Time">
          <dataDescriptor expression="time_val" descriptiveExpression="TIME"
           order="3" width="4"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="FLOW1_1" oracleDatatype="number" columnOrder="31"
         width="22" defaultWidth="110000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Flow1 1">
          <dataDescriptor expression="FLOW1_1" descriptiveExpression="FLOW1_1"
           order="4" oracleDatatype="number" width="22" precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="FLOW2_1" oracleDatatype="number" columnOrder="32"
         width="22" defaultWidth="110000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Flow2 1">
          <dataDescriptor expression="FLOW2_1" descriptiveExpression="FLOW2_1"
           order="5" oracleDatatype="number" width="22" precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="FLOW3_1" oracleDatatype="number" columnOrder="33"
         width="22" defaultWidth="110000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Flow3 1">
          <dataDescriptor expression="FLOW3_1" descriptiveExpression="FLOW3_1"
           order="6" oracleDatatype="number" width="22" precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="TOT_VOL_1" oracleDatatype="number" columnOrder="34"
         width="22" defaultWidth="110000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Tot Vol 1">
          <dataDescriptor expression="TOT_VOL_1"
           descriptiveExpression="TOT_VOL_1" order="7" oracleDatatype="number"
           width="22" precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="FLOW1_2" oracleDatatype="number" columnOrder="35"
         width="22" defaultWidth="110000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Flow1 2">
          <dataDescriptor expression="FLOW1_2" descriptiveExpression="FLOW1_2"
           order="8" oracleDatatype="number" width="22" precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="FLOW2_2" oracleDatatype="number" columnOrder="36"
         width="22" defaultWidth="110000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Flow2 2">
          <dataDescriptor expression="FLOW2_2" descriptiveExpression="FLOW2_2"
           order="9" oracleDatatype="number" width="22" precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="FLOW3_2" oracleDatatype="number" columnOrder="37"
         width="22" defaultWidth="110000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Flow3 2">
          <dataDescriptor expression="FLOW3_2" descriptiveExpression="FLOW3_2"
           order="10" oracleDatatype="number" width="22" precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="TOT_VOL_2" oracleDatatype="number" columnOrder="38"
         width="22" defaultWidth="110000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Tot Vol 2">
          <dataDescriptor expression="TOT_VOL_2"
           descriptiveExpression="TOT_VOL_2" order="11"
           oracleDatatype="number" width="22" precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="FLOW1_3" oracleDatatype="number" columnOrder="39"
         width="22" defaultWidth="110000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Flow1 3">
          <dataDescriptor expression="FLOW1_3" descriptiveExpression="FLOW1_3"
           order="12" oracleDatatype="number" width="22" precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="FLOW2_3" oracleDatatype="number" columnOrder="40"
         width="22" defaultWidth="110000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Flow2 3">
          <dataDescriptor expression="FLOW2_3" descriptiveExpression="FLOW2_3"
           order="13" oracleDatatype="number" width="22" precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="FLOW3_3" oracleDatatype="number" columnOrder="41"
         width="22" defaultWidth="110000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Flow3 3">
          <dataDescriptor expression="FLOW3_3" descriptiveExpression="FLOW3_3"
           order="14" oracleDatatype="number" width="22" precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="TOT_VOL_3" oracleDatatype="number" columnOrder="42"
         width="22" defaultWidth="110000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Tot Vol 3">
          <dataDescriptor expression="TOT_VOL_3"
           descriptiveExpression="TOT_VOL_3" order="15"
           oracleDatatype="number" width="22" precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="FLOW1_4" oracleDatatype="number" columnOrder="43"
         width="22" defaultWidth="110000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Flow1 4">
          <dataDescriptor expression="FLOW1_4" descriptiveExpression="FLOW1_4"
           order="16" oracleDatatype="number" width="22" precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="FLOW2_4" oracleDatatype="number" columnOrder="44"
         width="22" defaultWidth="110000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Flow2 4">
          <dataDescriptor expression="FLOW2_4" descriptiveExpression="FLOW2_4"
           order="17" oracleDatatype="number" width="22" precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="FLOW3_4" oracleDatatype="number" columnOrder="45"
         width="22" defaultWidth="110000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Flow3 4">
          <dataDescriptor expression="FLOW3_4" descriptiveExpression="FLOW3_4"
           order="18" oracleDatatype="number" width="22" precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="TOT_VOL_4" oracleDatatype="number" columnOrder="46"
         width="22" defaultWidth="110000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Tot Vol 4">
          <dataDescriptor expression="TOT_VOL_4"
           descriptiveExpression="TOT_VOL_4" order="19"
           oracleDatatype="number" width="22" precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="FLOW1_5" oracleDatatype="number" columnOrder="47"
         width="22" defaultWidth="110000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Flow1 5">
          <dataDescriptor expression="FLOW1_5" descriptiveExpression="FLOW1_5"
           order="20" oracleDatatype="number" width="22" precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="FLOW2_5" oracleDatatype="number" columnOrder="48"
         width="22" defaultWidth="110000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Flow2 5">
          <dataDescriptor expression="FLOW2_5" descriptiveExpression="FLOW2_5"
           order="21" oracleDatatype="number" width="22" precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="FLOW3_5" oracleDatatype="number" columnOrder="49"
         width="22" defaultWidth="110000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Flow3 5">
          <dataDescriptor expression="FLOW3_5" descriptiveExpression="FLOW3_5"
           order="22" oracleDatatype="number" width="22" precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="TOT_VOL_5" oracleDatatype="number" columnOrder="50"
         width="22" defaultWidth="110000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Tot Vol 5">
          <dataDescriptor expression="TOT_VOL_5"
           descriptiveExpression="TOT_VOL_5" order="23"
           oracleDatatype="number" width="22" precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="FLOW1_6" oracleDatatype="number" columnOrder="51"
         width="22" defaultWidth="110000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Flow1 6">
          <dataDescriptor expression="FLOW1_6" descriptiveExpression="FLOW1_6"
           order="24" oracleDatatype="number" width="22" precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="FLOW2_6" oracleDatatype="number" columnOrder="52"
         width="22" defaultWidth="110000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Flow2 6">
          <dataDescriptor expression="FLOW2_6" descriptiveExpression="FLOW2_6"
           order="25" oracleDatatype="number" width="22" precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="FLOW3_6" oracleDatatype="number" columnOrder="53"
         width="22" defaultWidth="110000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Flow3 6">
          <dataDescriptor expression="FLOW3_6" descriptiveExpression="FLOW3_6"
           order="26" oracleDatatype="number" width="22" precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="TOT_VOL_6" oracleDatatype="number" columnOrder="54"
         width="22" defaultWidth="110000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Tot Vol 6">
          <dataDescriptor expression="TOT_VOL_6"
           descriptiveExpression="TOT_VOL_6" order="27"
           oracleDatatype="number" width="22" precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="FLOW1_7" oracleDatatype="number" columnOrder="55"
         width="22" defaultWidth="110000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Flow1 7">
          <dataDescriptor expression="FLOW1_7" descriptiveExpression="FLOW1_7"
           order="28" oracleDatatype="number" width="22" precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="FLOW2_7" oracleDatatype="number" columnOrder="56"
         width="22" defaultWidth="110000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Flow2 7">
          <dataDescriptor expression="FLOW2_7" descriptiveExpression="FLOW2_7"
           order="29" oracleDatatype="number" width="22" precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="FLOW3_7" oracleDatatype="number" columnOrder="57"
         width="22" defaultWidth="110000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Flow3 7">
          <dataDescriptor expression="FLOW3_7" descriptiveExpression="FLOW3_7"
           order="30" oracleDatatype="number" width="22" precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="TOT_VOL_7" oracleDatatype="number" columnOrder="58"
         width="22" defaultWidth="110000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Tot Vol 7">
          <dataDescriptor expression="TOT_VOL_7"
           descriptiveExpression="TOT_VOL_7" order="31"
           oracleDatatype="number" width="22" precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="FLOW1_8" oracleDatatype="number" columnOrder="59"
         width="22" defaultWidth="110000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Flow1 8">
          <dataDescriptor expression="FLOW1_8" descriptiveExpression="FLOW1_8"
           order="32" oracleDatatype="number" width="22" precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="FLOW2_8" oracleDatatype="number" columnOrder="60"
         width="22" defaultWidth="110000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Flow2 8">
          <dataDescriptor expression="FLOW2_8" descriptiveExpression="FLOW2_8"
           order="33" oracleDatatype="number" width="22" precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="FLOW3_8" oracleDatatype="number" columnOrder="61"
         width="22" defaultWidth="110000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Flow3 8">
          <dataDescriptor expression="FLOW3_8" descriptiveExpression="FLOW3_8"
           order="34" oracleDatatype="number" width="22" precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="TOT_VOL_8" oracleDatatype="number" columnOrder="62"
         width="22" defaultWidth="110000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Tot Vol 8">
          <dataDescriptor expression="TOT_VOL_8"
           descriptiveExpression="TOT_VOL_8" order="35"
           oracleDatatype="number" width="22" precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
    </dataSource>
    <summary name="AvgFLOW2_6PerReport" source="FLOW2_6" function="average"
     width="22" precision="9" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Average:">
      <displayInfo x="8.79919" y="1.59961" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="AvgFLOW3_7PerReport" source="FLOW3_7" function="average"
     width="22" precision="9" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Average:">
      <displayInfo x="0.79993" y="1.79956" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="SumFLOW3_6PerReport" source="FLOW3_6" function="sum"
     width="22" precision="9" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Total:">
      <displayInfo x="9.59912" y="1.59961" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="SumTOT_VOL_4PerReport" source="TOT_VOL_4" function="sum"
     width="22" precision="9" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Total:">
      <displayInfo x="14.39868" y="1.39966" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="AvgFLOW3_4PerReport" source="FLOW3_4" function="average"
     width="22" precision="9" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Average:">
      <displayInfo x="13.59875" y="1.39966" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="SumFLOW2_8PerReport" source="FLOW2_8" function="sum"
     width="22" precision="9" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Total:">
      <displayInfo x="4.79956" y="1.79956" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="SumFLOW3_4PerReport" source="FLOW3_4" function="sum"
     width="22" precision="9" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Total:">
      <displayInfo x="12.79883" y="1.39966" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="AvgFLOW3_8PerReport" source="FLOW3_8" function="average"
     width="22" precision="9" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Average:">
      <displayInfo x="7.19934" y="1.79956" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="AvgTOT_VOL_8PerReport" source="TOT_VOL_8"
     function="average" width="22" precision="9" reset="report"
     compute="report" defaultWidth="110000" defaultHeight="10000"
     columnFlags="552" defaultLabel="Average:">
      <displayInfo x="8.79919" y="1.79956" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="SumFLOW1_1PerReport" source="FLOW1_1" function="sum"
     width="22" precision="9" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Total:">
      <displayInfo x="6.39941" y="1.19971" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="AvgFLOW2_8PerReport" source="FLOW2_8" function="average"
     width="22" precision="9" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Average:">
      <displayInfo x="5.59949" y="1.79956" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="SumFLOW2_1PerReport" source="FLOW2_1" function="sum"
     width="22" precision="9" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Total:">
      <displayInfo x="7.99927" y="1.19971" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="AvgTOT_VOL_4PerReport" source="TOT_VOL_4"
     function="average" width="22" precision="9" reset="report"
     compute="report" defaultWidth="110000" defaultHeight="10000"
     columnFlags="552" defaultLabel="Average:">
      <displayInfo x="15.19861" y="1.39966" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="AvgFLOW2_4PerReport" source="FLOW2_4" function="average"
     width="22" precision="9" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Average:">
      <displayInfo x="11.99890" y="1.39966" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="SumFLOW1_5PerReport" source="FLOW1_5" function="sum"
     width="22" precision="9" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Total:">
      <displayInfo x="0.00000" y="1.59961" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="AvgTOT_VOL_1PerReport" source="TOT_VOL_1"
     function="average" width="22" precision="9" reset="report"
     compute="report" defaultWidth="110000" defaultHeight="10000"
     columnFlags="552" defaultLabel="Average:">
      <displayInfo x="11.99890" y="1.19971" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="AvgFLOW1_5PerReport" source="FLOW1_5" function="average"
     width="22" precision="9" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Average:">
      <displayInfo x="0.79993" y="1.59961" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="SumTOT_VOL_1PerReport" source="TOT_VOL_1" function="sum"
     width="22" precision="9" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Total:">
      <displayInfo x="11.19897" y="1.19971" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="SumFLOW2_5PerReport" source="FLOW2_5" function="sum"
     width="22" precision="9" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Total:">
      <displayInfo x="1.59985" y="1.59961" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="SumTOT_VOL_7PerReport" source="TOT_VOL_7" function="sum"
     width="22" precision="9" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Total:">
      <displayInfo x="1.59985" y="1.79956" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="AvgFLOW2_5PerReport" source="FLOW2_5" function="average"
     width="22" precision="9" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Average:">
      <displayInfo x="2.39978" y="1.59961" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="SumFLOW2_2PerReport" source="FLOW2_2" function="sum"
     width="22" precision="9" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Total:">
      <displayInfo x="14.39868" y="1.19971" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="SumFLOW3_5PerReport" source="FLOW3_5" function="sum"
     width="22" precision="9" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Total:">
      <displayInfo x="3.19971" y="1.59961" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="AvgTOT_VOL_2PerReport" source="TOT_VOL_2"
     function="average" width="22" precision="9" reset="report"
     compute="report" defaultWidth="110000" defaultHeight="10000"
     columnFlags="552" defaultLabel="Average:">
      <displayInfo x="2.39978" y="1.39966" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="AvgFLOW3_5PerReport" source="FLOW3_5" function="average"
     width="22" precision="9" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Average:">
      <displayInfo x="3.99963" y="1.59961" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="SumTOT_VOL_2PerReport" source="TOT_VOL_2" function="sum"
     width="22" precision="9" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Total:">
      <displayInfo x="1.59985" y="1.39966" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="SumTOT_VOL_5PerReport" source="TOT_VOL_5" function="sum"
     width="22" precision="9" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Total:">
      <displayInfo x="4.79956" y="1.59961" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="AvgTOT_VOL_7PerReport" source="TOT_VOL_7"
     function="average" width="22" precision="9" reset="report"
     compute="report" defaultWidth="110000" defaultHeight="10000"
     columnFlags="552" defaultLabel="Average:">
      <displayInfo x="2.39978" y="1.79956" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="AvgTOT_VOL_5PerReport" source="TOT_VOL_5"
     function="average" width="22" precision="9" reset="report"
     compute="report" defaultWidth="110000" defaultHeight="10000"
     columnFlags="552" defaultLabel="Average:">
      <displayInfo x="5.59949" y="1.59961" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="SumFLOW2_3PerReport" source="FLOW2_3" function="sum"
     width="22" precision="9" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Total:">
      <displayInfo x="4.79956" y="1.39966" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="SumFLOW1_6PerReport" source="FLOW1_6" function="sum"
     width="22" precision="9" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Total:">
      <displayInfo x="6.39941" y="1.59961" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="AvgTOT_VOL_3PerReport" source="TOT_VOL_3"
     function="average" width="22" precision="9" reset="report"
     compute="report" defaultWidth="110000" defaultHeight="10000"
     columnFlags="552" defaultLabel="Average:">
      <displayInfo x="8.79919" y="1.39966" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="AvgFLOW1_6PerReport" source="FLOW1_6" function="average"
     width="22" precision="9" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Average:">
      <displayInfo x="7.19934" y="1.59961" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="SumTOT_VOL_3PerReport" source="TOT_VOL_3" function="sum"
     width="22" precision="9" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Total:">
      <displayInfo x="7.99927" y="1.39966" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="SumFLOW2_6PerReport" source="FLOW2_6" function="sum"
     width="22" precision="9" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Total:">
      <displayInfo x="7.99927" y="1.59961" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="SumFLOW1_8PerReport" source="FLOW1_8" function="sum"
     width="22" precision="9" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Total:">
      <displayInfo x="3.19971" y="1.79956" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="SumTOT_VOL_8PerReport" source="TOT_VOL_8" function="sum"
     width="22" precision="9" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Total:">
      <displayInfo x="7.99927" y="1.79956" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="AvgFLOW3_6PerReport" source="FLOW3_6" function="average"
     width="22" precision="9" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Average:">
      <displayInfo x="10.39905" y="1.59961" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="AvgFLOW1_1PerReport" source="FLOW1_1" function="average"
     width="22" precision="9" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Average:">
      <displayInfo x="7.19934" y="1.19971" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="SumTOT_VOL_6PerReport" source="TOT_VOL_6" function="sum"
     width="22" precision="9" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Total:">
      <displayInfo x="11.19897" y="1.59961" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="AvgFLOW3_1PerReport" source="FLOW3_1" function="average"
     width="22" precision="9" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Average:">
      <displayInfo x="10.39905" y="1.19971" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="SumFLOW3_3PerReport" source="FLOW3_3" function="sum"
     width="22" precision="9" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Total:">
      <displayInfo x="6.39941" y="1.39966" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="SumFLOW2_4PerReport" source="FLOW2_4" function="sum"
     width="22" precision="9" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Total:">
      <displayInfo x="11.19897" y="1.39966" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="AvgFLOW1_2PerReport" source="FLOW1_2" function="average"
     width="22" precision="9" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Average:">
      <displayInfo x="13.59875" y="1.19971" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="AvgFLOW2_1PerReport" source="FLOW2_1" function="average"
     width="22" precision="9" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Average:">
      <displayInfo x="8.79919" y="1.19971" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="AvgFLOW3_2PerReport" source="FLOW3_2" function="average"
     width="22" precision="9" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Average:">
      <displayInfo x="0.79993" y="1.39966" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="SumFLOW1_2PerReport" source="FLOW1_2" function="sum"
     width="22" precision="9" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Total:">
      <displayInfo x="12.79883" y="1.19971" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="AvgFLOW1_3PerReport" source="FLOW1_3" function="average"
     width="22" precision="9" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Average:">
      <displayInfo x="3.99963" y="1.39966" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="AvgFLOW1_8PerReport" source="FLOW1_8" function="average"
     width="22" precision="9" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Average:">
      <displayInfo x="3.99963" y="1.79956" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="AvgFLOW3_3PerReport" source="FLOW3_3" function="average"
     width="22" precision="9" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Average:">
      <displayInfo x="7.19934" y="1.39966" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="SumFLOW1_3PerReport" source="FLOW1_3" function="sum"
     width="22" precision="9" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Total:">
      <displayInfo x="3.19971" y="1.39966" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="AvgFLOW1_4PerReport" source="FLOW1_4" function="average"
     width="22" precision="9" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Average:">
      <displayInfo x="10.39905" y="1.39966" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="AvgFLOW2_3PerReport" source="FLOW2_3" function="average"
     width="22" precision="9" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Average:">
      <displayInfo x="5.59949" y="1.39966" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="SumFLOW3_8PerReport" source="FLOW3_8" function="sum"
     width="22" precision="9" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Total:">
      <displayInfo x="6.39941" y="1.79956" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="SumFLOW1_4PerReport" source="FLOW1_4" function="sum"
     width="22" precision="9" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Total:">
      <displayInfo x="9.59912" y="1.39966" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="SumFLOW1_7PerReport" source="FLOW1_7" function="sum"
     width="22" precision="9" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Total:">
      <displayInfo x="12.79883" y="1.59961" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="AvgFLOW2_2PerReport" source="FLOW2_2" function="average"
     width="22" precision="9" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Average:">
      <displayInfo x="15.19861" y="1.19971" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="SumFLOW2_7PerReport" source="FLOW2_7" function="sum"
     width="22" precision="9" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Total:">
      <displayInfo x="14.39868" y="1.59961" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="SumFLOW3_2PerReport" source="FLOW3_2" function="sum"
     width="22" precision="9" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Total:">
      <displayInfo x="0.00000" y="1.39966" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="SumFLOW3_7PerReport" source="FLOW3_7" function="sum"
     width="22" precision="9" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Total:">
      <displayInfo x="0.00000" y="1.79956" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="SumFLOW3_1PerReport" source="FLOW3_1" function="sum"
     width="22" precision="9" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Total:">
      <displayInfo x="9.59912" y="1.19971" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="AvgFLOW1_7PerReport" source="FLOW1_7" function="average"
     width="22" precision="9" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Average:">
      <displayInfo x="13.59875" y="1.59961" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="AvgTOT_VOL_6PerReport" source="TOT_VOL_6"
     function="average" width="22" precision="9" reset="report"
     compute="report" defaultWidth="110000" defaultHeight="10000"
     columnFlags="552" defaultLabel="Average:">
      <displayInfo x="11.99890" y="1.59961" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="AvgFLOW2_7PerReport" source="FLOW2_7" function="average"
     width="22" precision="9" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Average:">
      <displayInfo x="15.19861" y="1.59961" width="0.79993" height="0.19995"/>
    </summary>
    <formula name="CF_datasource" source="cf_datasourceformula"
     datatype="character" width="50" precision="50" defaultWidth="0"
     defaultHeight="0" columnFlags="16" breakOrder="none">
      <displayInfo x="4.76880" y="5.34387" width="0.79993" height="0.19995"/>
    </formula>
    <formula name="CF_locdesc" source="cf_locdescformula" datatype="character"
     width="200" precision="200" defaultWidth="0" defaultHeight="0"
     columnFlags="16" breakOrder="none">
      <displayInfo x="5.58325" y="5.35425" width="0.79993" height="0.19995"/>
    </formula>
    <summary name="count_date_PerReport" source="count_date_val"
     function="count" precision="8" reset="report" compute="report"
     defaultWidth="100000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Count:">
      <displayInfo x="8.45837" y="5.87512" width="1.69800" height="0.19995"/>
    </summary>
    <formula name="CF_EDATE" source="cf_edateformula" datatype="character"
     width="20" precision="10" defaultWidth="0" defaultHeight="0"
     columnFlags="16" breakOrder="none">
      <displayInfo x="8.81250" y="5.51050" width="0.79993" height="0.19995"/>
    </formula>
    <formula name="CF_SDATE" source="cf_dateformula" datatype="character"
     width="20" precision="10" defaultWidth="0" defaultHeight="0"
     columnFlags="16" breakOrder="none">
      <displayInfo x="8.81262" y="5.05225" width="0.79993" height="0.35425"/>
    </formula>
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
    <function name="cf_1formula0119" returnType="number">
      <textSource>
      <![CDATA[function CF_1FORMULA0119 return Number is
begin
  return(:SUMFLOW1_1PERLINE_BREAK / :count_date_PerReport);
end;]]>
      </textSource>
    </function>
    <function name="cf_2formula" returnType="number">
      <textSource>
      <![CDATA[function CF_2Formula return Number is
begin
  return(:SUMFLOW2_1PERLINE_BREAK / :count_date_PerReport);
end;]]>
      </textSource>
    </function>
    <function name="cf_3formula" returnType="number">
      <textSource>
      <![CDATA[function CF_3Formula return Number is
begin
  return(:SUMFLOW3_1PERLINE_BREAK / :count_date_PerReport);
end;]]>
      </textSource>
    </function>
    <function name="cf_4formula" returnType="number">
      <textSource>
      <![CDATA[function CF_4Formula return Number is
begin
  return(:SUMTOT_VOL_1PERLINE_BREAK / :count_date_PerReport);
end;]]>
      </textSource>
    </function>
    <function name="cf_5formula" returnType="number">
      <textSource>
      <![CDATA[function CF_5Formula return Number is
begin
  return(:SUMFLOW1_2PERLINE_BREAK / :count_date_PerReport);
end;]]>
      </textSource>
    </function>
    <function name="cf_6formula" returnType="number">
      <textSource>
      <![CDATA[function CF_6Formula return Number is
begin
  return(:SUMFLOW2_2PERLINE_BREAK / :count_date_PerReport);
end;]]>
      </textSource>
    </function>
    <function name="cf_7formula" returnType="number">
      <textSource>
      <![CDATA[function CF_7Formula return Number is
begin
  return(:SUMFLOW3_2PERLINE_BREAK / :count_date_PerReport);
end;]]>
      </textSource>
    </function>
    <function name="cf_10formula" returnType="number">
      <textSource>
      <![CDATA[function CF_10Formula return Number is
begin
  return(:SUMFLOW2_3PERLINE_BREAK / :count_date_PerReport);
end;]]>
      </textSource>
    </function>
    <function name="cf_8formula" returnType="number">
      <textSource>
      <![CDATA[function CF_8Formula return Number is
begin
  return(:SUMTOT_VOL_2PERLINE_BREAK / :count_date_PerReport);
end;]]>
      </textSource>
    </function>
    <function name="cf_9formula" returnType="number">
      <textSource>
      <![CDATA[function CF_9Formula return Number is
begin
  return(:SUMFLOW1_3PERLINE_BREAK / :count_date_PerReport);
end;]]>
      </textSource>
    </function>
    <function name="cf_11formula" returnType="number">
      <textSource>
      <![CDATA[function CF_11Formula return Number is
begin
  return(:SUMFLOW3_3PERLINE_BREAK / :count_date_PerReport);
end;]]>
      </textSource>
    </function>
    <function name="cf_12formula" returnType="number">
      <textSource>
      <![CDATA[function CF_12Formula return Number is
begin
  return(:SUMTOT_VOL_3PERLINE_BREAK / :count_date_PerReport);
end;]]>
      </textSource>
    </function>
    <function name="cf_13formula" returnType="number">
      <textSource>
      <![CDATA[function CF_13Formula return Number is
begin
  return(:SUMFLOW1_4PERLINE_BREAK / :count_date_PerReport);
end;]]>
      </textSource>
    </function>
    <function name="cf_14formula" returnType="number">
      <textSource>
      <![CDATA[function CF_14Formula return Number is
begin
  return(:SUMFLOW2_4PERLINE_BREAK / :count_date_PerReport);
end;]]>
      </textSource>
    </function>
    <function name="cf_15formula" returnType="number">
      <textSource>
      <![CDATA[function CF_15Formula return Number is
begin
  return(:SUMFLOW3_4PERLINE_BREAK / :count_date_PerReport);
end;]]>
      </textSource>
    </function>
    <function name="cf_16formula" returnType="number">
      <textSource>
      <![CDATA[function CF_16Formula return Number is
begin
  return(:SUMTOT_VOL_4PERLINE_BREAK / :count_date_PerReport);
end;]]>
      </textSource>
    </function>
    <function name="cf_17formula" returnType="number">
      <textSource>
      <![CDATA[function CF_17Formula return Number is
begin
  return(:SUMFLOW1_5PERLINE_BREAK / :count_date_PerReport);
end;]]>
      </textSource>
    </function>
    <function name="cf_18formula" returnType="number">
      <textSource>
      <![CDATA[function CF_18Formula return Number is
begin
  return(:SUMFLOW2_5PERLINE_BREAK / :count_date_PerReport);
end;]]>
      </textSource>
    </function>
    <function name="cf_19formula" returnType="number">
      <textSource>
      <![CDATA[function CF_19Formula return Number is
begin
  return(:SUMFLOW3_5PERLINE_BREAK / :count_date_PerReport);
end;]]>
      </textSource>
    </function>
    <function name="cf_20formula" returnType="number">
      <textSource>
      <![CDATA[function CF_20Formula return Number is
begin
  return(:SUMTOT_VOL_5PERLINE_BREAK / :count_date_PerReport);
end;]]>
      </textSource>
    </function>
    <function name="cf_21formula" returnType="number">
      <textSource>
      <![CDATA[function CF_21Formula return Number is
begin
  return(:SUMFLOW1_6PERLINE_BREAK / :count_date_PerReport);
end;]]>
      </textSource>
    </function>
    <function name="cf_22formula" returnType="number">
      <textSource>
      <![CDATA[function CF_22Formula return Number is
begin
  return(:SUMFLOW2_6PERLINE_BREAK / :count_date_PerReport);
end;]]>
      </textSource>
    </function>
    <function name="cf_23formula" returnType="number">
      <textSource>
      <![CDATA[function CF_23Formula return Number is
begin
  return(:SUMFLOW3_6PERLINE_BREAK / :count_date_PerReport);
end;]]>
      </textSource>
    </function>
    <function name="cf_24formula" returnType="number">
      <textSource>
      <![CDATA[function CF_24Formula return Number is
begin
  return(:SUMTOT_VOL_6PERLINE_BREAK / :count_date_PerReport);
end;]]>
      </textSource>
    </function>
    <function name="cf_25formula" returnType="number">
      <textSource>
      <![CDATA[function CF_25Formula return Number is
begin
  return(:SUMFLOW1_7PERLINE_BREAK / :count_date_PerReport);
end;]]>
      </textSource>
    </function>
    <function name="cf_26formula" returnType="number">
      <textSource>
      <![CDATA[function CF_26Formula return Number is
begin
  return(:SUMFLOW2_7PERLINE_BREAK / :count_date_PerReport);
end;]]>
      </textSource>
    </function>
    <function name="cf_27formula" returnType="number">
      <textSource>
      <![CDATA[function CF_27Formula return Number is
begin
  return(:SUMFLOW3_7PERLINE_BREAK / :count_date_PerReport);
end;]]>
      </textSource>
    </function>
    <function name="cf_28formula" returnType="number">
      <textSource>
      <![CDATA[function CF_28Formula return Number is
begin
  return(:SUMTOT_VOL_7PERLINE_BREAK / :count_date_PerReport);
end;]]>
      </textSource>
    </function>
    <function name="cf_29formula" returnType="number">
      <textSource>
      <![CDATA[function CF_29Formula return Number is
begin
  return(:SUMFLOW1_8PERLINE_BREAK / :count_date_PerReport);
end;]]>
      </textSource>
    </function>
    <function name="cf_30formula" returnType="number">
      <textSource>
      <![CDATA[function CF_30Formula return Number is
begin
  return(:SUMFLOW2_8PERLINE_BREAK / :count_date_PerReport);
end;]]>
      </textSource>
    </function>
    <function name="cf_31formula" returnType="number">
      <textSource>
      <![CDATA[function CF_31Formula return Number is
begin
  return(:SUMFLOW3_8PERLINE_BREAK / :count_date_PerReport);
end;]]>
      </textSource>
    </function>
    <function name="cf_32formula" returnType="number">
      <textSource>
      <![CDATA[function CF_32Formula return Number is
begin
  return(:SUMTOT_VOL_8PERLINE_BREAK / :count_date_PerReport);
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
	border-top:none;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:.5pt solid windowtext;
	mso-protection:unlocked visible;}
.xl27
	{mso-style-parent:style0;
	text-align:center;
	vertical-align:middle;
	border-top:none;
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

 <rw:foreach id="g_lane_foreach" src="g_line_break">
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
	<rw:foreach id="g_time_foreach" src="g_time">

		<tr height=19 style='mso-height-source:userset;height:14.25pt'>
		 <td height=19 style='height:14.25pt'></td>
		 <td class=xl26><rw:field id="equip_id" src="P_DET_ID"> &Field </rw:field>&nbsp;</td>
		 <td class=xl27><rw:field id="dt" src="dt"> &Field </rw:field>&nbsp;</td>
		 <td class=xl28><rw:field id="time" src="time"> &Field </rw:field>&nbsp;</td>
		 <td class=xl27 x:num><rw:field id="mc" src="FLOW1_1"> &Field </rw:field></td>
		 <td class=xl27 x:num><rw:field id="light" src="FLOW2_1"> &Field </rw:field></td>
		 <td class=xl27 x:num><rw:field id="heavy" src="FLOW3_1"> &Field </rw:field></td>
		 <td class=xl27 x:num><rw:field id="total" src="TOT_VOL_1"> &Field </rw:field></td>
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
	  <td colspan=1 rowspan ="3" class=xl30><rw:field id="sdateLane1" src="CF_SDATE"> &Field </rw:field> - <rw:field id="edate1" src="CF_EDATE"> &Field </rw:field>&nbsp;</td>
	  <td colspan=2 class=xl30>Total Volume Per Lane</td>
	  <td class=x440 x:num><rw:field id="totmcPerLane1" src="CS_Summc_Lane1"> &Field </rw:field> </td>
	  <td class=x440 x:num><rw:field id="totlightPerLane1" src="CS_Sumlight_Lane1"> &Field </rw:field></td>
	  <td class=x440 x:num><rw:field id="totheavyPerLane1" src="CS_Sumheavy_Lane1"> &Field </rw:field></td>
	  <td class=x440 x:num><rw:field id="tottotalPerLane1" src="CS_Sumtotal_Lane1"> &Field </rw:field></td>
	  <td height=34 style='height:25.5pt'></td>
	  <td colspan=1 rowspan ="3" class=xl30><rw:field id="sdateLane2" src="CF_SDATE"> &Field </rw:field> - <rw:field id="edate1" src="CF_EDATE"> &Field </rw:field>&nbsp;</td>
	  <td colspan=2 class=xl30>Total Volume Per Lane</td>
	  <td class=x440 x:num><rw:field id="totmcPerLane2" src="CS_Summc_Lane2"> &Field </rw:field> </td>
	  <td class=x440 x:num><rw:field id="totlightPerLane2" src="CS_Sumlight_Lane2"> &Field </rw:field></td>
	  <td class=x440 x:num><rw:field id="totheavyPerLane2" src="CS_Sumheavy_Lane2"> &Field </rw:field></td>
	  <td class=x440 x:num><rw:field id="tottotalPerLane2" src="CS_Sumtotal_Lane2"> &Field </rw:field></td>
	  <td height=34 style='height:25.5pt'></td>
	  <td colspan=1 rowspan ="3" class=xl30><rw:field id="sdateLane3" src="CF_SDATE"> &Field </rw:field> - <rw:field id="edate1" src="CF_EDATE"> &Field </rw:field>&nbsp;</td>
	  <td colspan=2 class=xl30>Total Volume Per Lane</td>
	  <td class=x440 x:num><rw:field id="totmcPerLane3" src="CS_Summc_Lane3"> &Field </rw:field> </td>
	  <td class=x440 x:num><rw:field id="totlightPerLane3" src="CS_Sumlight_Lane3"> &Field </rw:field></td>
	  <td class=x440 x:num><rw:field id="totheavyPerLane3" src="CS_Sumheavy_Lane3"> &Field </rw:field></td>
	  <td class=x440 x:num><rw:field id="tottotalPerLane3" src="CS_Sumtotal_Lane3"> &Field </rw:field></td>
	  <td height=34 style='height:25.5pt'></td>
	  <td colspan=1 rowspan ="3" class=xl30><rw:field id="sdateLane4" src="CF_SDATE"> &Field </rw:field> - <rw:field id="edate1" src="CF_EDATE"> &Field </rw:field>&nbsp;</td>
	  <td colspan=2 class=xl30>Total Volume Per Lane</td>
	  <td class=x440 x:num><rw:field id="totmcPerLane4" src="CS_Summc_Lane4"> &Field </rw:field> </td>
	  <td class=x440 x:num><rw:field id="totlightPerLane4" src="CS_Sumlight_Lane4"> &Field </rw:field></td>
	  <td class=x440 x:num><rw:field id="totheavyPerLane4" src="CS_Sumheavy_Lane4"> &Field </rw:field></td>
	  <td class=x440 x:num><rw:field id="tottotalPerLane4" src="CS_Sumtotal_Lane4"> &Field </rw:field></td>
	  <td height=34 style='height:25.5pt'></td>
	  <td colspan=1 rowspan ="3" class=xl30><rw:field id="sdateLane5" src="CF_SDATE"> &Field </rw:field> - <rw:field id="edate1" src="CF_EDATE"> &Field </rw:field>&nbsp;</td>
	  <td colspan=2 class=xl30>Total Volume Per Lane</td>
	  <td class=x440 x:num><rw:field id="totmcPerLane5" src="CS_Summc_Lane5"> &Field </rw:field> </td>
	  <td class=x440 x:num><rw:field id="totlightPerLane5" src="CS_Sumlight_Lane5"> &Field </rw:field></td>
	  <td class=x440 x:num><rw:field id="totheavyPerLane5" src="CS_Sumheavy_Lane5"> &Field </rw:field></td>
	  <td class=x440 x:num><rw:field id="tottotalPerLane5" src="CS_Sumtotal_Lane5"> &Field </rw:field></td>
	  <td height=34 style='height:25.5pt'></td>
	  <td colspan=1 rowspan ="3" class=xl30><rw:field id="sdateLane6" src="CF_SDATE"> &Field </rw:field> - <rw:field id="edate1" src="CF_EDATE"> &Field </rw:field>&nbsp;</td>
	  <td colspan=2 class=xl30>Total Volume Per Lane</td>
	  <td class=x440 x:num><rw:field id="totmcPerLane6" src="CS_Summc_Lane6"> &Field </rw:field> </td>
	  <td class=x440 x:num><rw:field id="totlightPerLane6" src="CS_Sumlight_Lane6"> &Field </rw:field></td>
	  <td class=x440 x:num><rw:field id="totheavyPerLane6" src="CS_Sumheavy_Lane6"> &Field </rw:field></td>
	  <td class=x440 x:num><rw:field id="tottotalPerLane6" src="CS_Sumtotal_Lane6"> &Field </rw:field></td>
	  <td height=34 style='height:25.5pt'></td>
	  <td colspan=1 rowspan ="3" class=xl30><rw:field id="sdateLane7" src="CF_SDATE"> &Field </rw:field> - <rw:field id="edate1" src="CF_EDATE"> &Field </rw:field>&nbsp;</td>
	  <td colspan=2 class=xl30>Total Volume Per Lane</td>
	  <td class=x440 x:num><rw:field id="totmcPerLane7" src="CS_Summc_Lane7"> &Field </rw:field> </td>
	  <td class=x440 x:num><rw:field id="totlightPerLane7" src="CS_Sumlight_Lane7"> &Field </rw:field></td>
	  <td class=x440 x:num><rw:field id="totheavyPerLane7" src="CS_Sumheavy_Lane7"> &Field </rw:field></td>
	  <td class=x440 x:num><rw:field id="tottotalPerLane7" src="CS_Sumtotal_Lane7"> &Field </rw:field></td>
	  <td height=34 style='height:25.5pt'></td>
	  <td colspan=1 rowspan ="3" class=xl30><rw:field id="sdateLane8" src="CF_SDATE"> &Field </rw:field> - <rw:field id="edate1" src="CF_EDATE"> &Field </rw:field>&nbsp;</td>
	  <td colspan=2 class=xl30>Total Volume Per Lane</td>
	  <td class=x440 x:num><rw:field id="totmcPerLane8" src="CS_Summc_Lane8"> &Field </rw:field> </td>
	  <td class=x440 x:num><rw:field id="totlightPerLane8" src="CS_Sumlight_Lane8"> &Field </rw:field></td>
	  <td class=x440 x:num><rw:field id="totheavyPerLane8" src="CS_Sumheavy_Lane8"> &Field </rw:field></td>
	  <td class=x440 x:num><rw:field id="tottotalPerLane8" src="CS_Sumtotal_Lane8"> &Field </rw:field></td>
	 </tr>
	 <tr height=34 style='height:25.5pt'>
	  <td height=34 style='height:25.5pt'></td>
	  <td colspan=2 class=xl30>Average Daily Volume Per Lane</td>
	  <td class=x440 x:num><rw:field id="avgdmcPerLane1" src="CF_1"> &Field </rw:field> </td>
	  <td class=x440 x:num><rw:field id="avgdlightPerLane1" src="CF_2"> &Field </rw:field></td>
	  <td class=x440 x:num><rw:field id="avgdheavyPerLane1" src="CF_3"> &Field </rw:field></td>
	  <td class=x440 x:num><rw:field id="avgdtotalPerLane1" src="CF_4"> &Field </rw:field></td>
	  <td height=34 style='height:25.5pt'></td>
	  <td colspan=2 class=xl30>Average Daily Volume Per Lane</td>
	  <td class=x440 x:num><rw:field id="avgdmcPerLane2" src="CF_4"> &Field </rw:field> </td>
	  <td class=x440 x:num><rw:field id="avgdlightPerLane2" src="CF_5"> &Field </rw:field></td>
	  <td class=x440 x:num><rw:field id="avgdheavyPerLane2" src="CF_6"> &Field </rw:field></td>
	  <td class=x440 x:num><rw:field id="avgdtotalPerLane2" src="CF_7"> &Field </rw:field></td>
	  <td height=34 style='height:25.5pt'></td>
	  <td colspan=2 class=xl30>Average Daily Volume Per Lane</td>
	  <td class=x440 x:num><rw:field id="avgdmcPerLane3" src="CF_8"> &Field </rw:field> </td>
	  <td class=x440 x:num><rw:field id="avgdlightPerLane3" src="CF_9"> &Field </rw:field></td>
	  <td class=x440 x:num><rw:field id="avgdheavyPerLane3" src="CF_10"> &Field </rw:field></td>
	  <td class=x440 x:num><rw:field id="avgdtotalPerLane3" src="CF_11"> &Field </rw:field></td>
	  <td height=34 style='height:25.5pt'></td>
	  <td colspan=2 class=xl30>Average Daily Volume Per Lane</td>
	  <td class=x440 x:num><rw:field id="avgdmcPerLane4" src="CF_12"> &Field </rw:field> </td>
	  <td class=x440 x:num><rw:field id="avgdlightPerLane4" src="CF_13"> &Field </rw:field></td>
	  <td class=x440 x:num><rw:field id="avgdheavyPerLane4" src="CF_14"> &Field </rw:field></td>
	  <td class=x440 x:num><rw:field id="avgdtotalPerLane4" src="CF_15"> &Field </rw:field></td>
	  <td height=34 style='height:25.5pt'></td>
	  <td colspan=2 class=xl30>Average Daily Volume Per Lane</td>
	  <td class=x440 x:num><rw:field id="avgdmcPerLane5" src="CF_16"> &Field </rw:field> </td>
	  <td class=x440 x:num><rw:field id="avgdlightPerLane5" src="CF_17"> &Field </rw:field></td>
	  <td class=x440 x:num><rw:field id="avgdheavyPerLane5" src="CF_18"> &Field </rw:field></td>
	  <td class=x440 x:num><rw:field id="avgdtotalPerLane5" src="CF_19"> &Field </rw:field></td>
	  <td height=34 style='height:25.5pt'></td>
	  <td colspan=2 class=xl30>Average Daily Volume Per Lane</td>
	  <td class=x440 x:num><rw:field id="avgdmcPerLane6" src="CF_20"> &Field </rw:field> </td>
	  <td class=x440 x:num><rw:field id="avgdlightPerLane6" src="CF_21"> &Field </rw:field></td>
	  <td class=x440 x:num><rw:field id="avgdheavyPerLane6" src="CF_22"> &Field </rw:field></td>
	  <td class=x440 x:num><rw:field id="avgdtotalPerLane6" src="CF_23"> &Field </rw:field></td>
	  <td height=34 style='height:25.5pt'></td>
	  <td colspan=2 class=xl30>Average Daily Volume Per Lane</td>
	  <td class=x440 x:num><rw:field id="avgdmcPerLane7" src="CF_24"> &Field </rw:field> </td>
	  <td class=x440 x:num><rw:field id="avgdlightPerLane7" src="CF_25"> &Field </rw:field></td>
	  <td class=x440 x:num><rw:field id="avgdheavyPerLane7" src="CF_26"> &Field </rw:field></td>
	  <td class=x440 x:num><rw:field id="avgdtotalPerLane7" src="CF_27"> &Field </rw:field></td>
	  <td height=34 style='height:25.5pt'></td>
	  <td colspan=2 class=xl30>Average Daily Volume Per Lane</td>
	  <td class=x440 x:num><rw:field id="avgdmcPerLane8" src="CF_28"> &Field </rw:field> </td>
	  <td class=x440 x:num><rw:field id="avgdlightPerLane8" src="CF_29"> &Field </rw:field></td>
	  <td class=x440 x:num><rw:field id="avgdheavyPerLane8" src="CF_30"> &Field </rw:field></td>
	  <td class=x440 x:num><rw:field id="avgdtotalPerLane8" src="CF_31"> &Field </rw:field></td>
	 </tr>
	 <tr height=34 style='height:25.5pt'>
	  <td height=34 style='height:25.5pt'></td>
	  <td colspan=2 class=xl30>Average Hourly Volume Per Lane</td>
	  <td class=x440 x:num><rw:field id="avgmcPerLane1" src="CS_Lane_1_1"> &Field </rw:field> </td>
	  <td class=x440 x:num><rw:field id="avglightPerLane1" src="CS_Lane_1_2"> &Field </rw:field></td>
	  <td class=x440 x:num><rw:field id="avgheavyPerLane1" src="CS_Lane_1_3"> &Field </rw:field></td>
	  <td class=x440 x:num><rw:field id="avgtotalPerLane1" src="CS_Lane_1_4"> &Field </rw:field></td>
	  <td height=34 style='height:25.5pt'></td>
	  <td colspan=2 class=xl30>Average Hourly Volume Per Lane</td>
	  <td class=x440 x:num><rw:field id="avgmcPerLane2" src="CS_Lane_2_1"> &Field </rw:field> </td>
	  <td class=x440 x:num><rw:field id="avglightPerLane2" src="CS_Lane_2_2"> &Field </rw:field></td>
	  <td class=x440 x:num><rw:field id="avgheavyPerLane2" src="CS_Lane_2_3"> &Field </rw:field></td>
	  <td class=x440 x:num><rw:field id="avgtotalPerLane2" src="CS_Lane_2_4"> &Field </rw:field></td>
	  <td height=34 style='height:25.5pt'></td>
	  <td colspan=2 class=xl30>Average Hourly Volume Per Lane</td>
	  <td class=x440 x:num><rw:field id="avgmcPerLane3" src="CS_Lane_3_1"> &Field </rw:field> </td>
	  <td class=x440 x:num><rw:field id="avglightPerLane3" src="CS_Lane_3_2"> &Field </rw:field></td>
	  <td class=x440 x:num><rw:field id="avgheavyPerLane3" src="CS_Lane_3_3"> &Field </rw:field></td>
	  <td class=x440 x:num><rw:field id="avgtotalPerLane3" src="CS_Lane_3_4"> &Field </rw:field></td>
	  <td height=34 style='height:25.5pt'></td>
	  <td colspan=2 class=xl30>Average Hourly Volume Per Lane</td>
	  <td class=x440 x:num><rw:field id="avgmcPerLane4" src="CS_Lane_4_1"> &Field </rw:field> </td>
	  <td class=x440 x:num><rw:field id="avglightPerLane4" src="CS_Lane_4_2"> &Field </rw:field></td>
	  <td class=x440 x:num><rw:field id="avgheavyPerLane4" src="CS_Lane_4_3"> &Field </rw:field></td>
	  <td class=x440 x:num><rw:field id="avgtotalPerLane4" src="CS_Lane_4_4"> &Field </rw:field></td>
	  <td height=34 style='height:25.5pt'></td>
	  <td colspan=2 class=xl30>Average Hourly Volume Per Lane</td>
	  <td class=x440 x:num><rw:field id="avgmcPerLane5" src="CS_Lane_5_1"> &Field </rw:field> </td>
	  <td class=x440 x:num><rw:field id="avglightPerLane5" src="CS_Lane_5_2"> &Field </rw:field></td>
	  <td class=x440 x:num><rw:field id="avgheavyPerLane5" src="CS_Lane_5_3"> &Field </rw:field></td>
	  <td class=x440 x:num><rw:field id="avgtotalPerLane5" src="CS_Lane_5_4"> &Field </rw:field></td>
	  <td height=34 style='height:25.5pt'></td>
	  <td colspan=2 class=xl30>Average Hourly Volume Per Lane</td>
	  <td class=x440 x:num><rw:field id="avgmcPerLane6" src="CS_Lane_6_1"> &Field </rw:field> </td>
	  <td class=x440 x:num><rw:field id="avglightPerLane6" src="CS_Lane_6_2"> &Field </rw:field></td>
	  <td class=x440 x:num><rw:field id="avgheavyPerLane6" src="CS_Lane_6_3"> &Field </rw:field></td>
	  <td class=x440 x:num><rw:field id="avgtotalPerLane6" src="CS_Lane_6_4"> &Field </rw:field></td>
	  <td height=34 style='height:25.5pt'></td>
	  <td colspan=2 class=xl30>Average Hourly Volume Per Lane</td>
	  <td class=x440 x:num><rw:field id="avgmcPerLane7" src="CS_Lane_7_1"> &Field </rw:field> </td>
	  <td class=x440 x:num><rw:field id="avglightPerLane7" src="CS_Lane_7_2"> &Field </rw:field></td>
	  <td class=x440 x:num><rw:field id="avgheavyPerLane7" src="CS_Lane_7_3"> &Field </rw:field></td>
	  <td class=x440 x:num><rw:field id="avgtotalPerLane7" src="CS_Lane_7_4"> &Field </rw:field></td>
	  <td height=34 style='height:25.5pt'></td>
	  <td colspan=2 class=xl30>Average Hourly Volume Per Lane</td>
	  <td class=x440 x:num><rw:field id="avgmcPerLane8" src="CS_Lane_8_1"> &Field </rw:field> </td>
	  <td class=x440 x:num><rw:field id="avglightPerLane8" src="CS_Lane_8_2"> &Field </rw:field></td>
	  <td class=x440 x:num><rw:field id="avgheavyPerLane8" src="CS_Lane_8_3"> &Field </rw:field></td>
	  <td class=x440 x:num><rw:field id="avgtotalPerLane8" src="CS_Lane_8_4"> &Field </rw:field></td>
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

 <tr height=34 style='height:25.5pt'>
  <td height=34 style='height:25.5pt'></td>
  <td colspan=1 rowspan ="3" class=xl30><rw:field id="sdate1" src="CF_SDATE"> &Field </rw:field> - <rw:field id="edate1" src="CF_EDATE"> &Field </rw:field>&nbsp;</td>
  <td colspan=2 class=xl30>Total Volume</td>
  <td class=x440 x:num><rw:field id="totmc" src="SummcPerReport"> &Field </rw:field> </td>
  <td class=x440 x:num><rw:field id="totlight" src="SumlightPerReport"> &Field </rw:field></td>
  <td class=x440 x:num><rw:field id="totheavy" src="SumheavyPerReport"> &Field </rw:field></td>
  <td class=x440 x:num><rw:field id="tottotal" src="SumtotalPerReport"> &Field </rw:field></td>
 </tr>
 <tr height=34 style='height:25.5pt'>
  <td height=34 style='height:25.5pt'></td>
  <td colspan=2 class=xl30>Average Daily Volume</td>
  <td class=x440 x:num><rw:field id="avgdmc" src="CF_Mc"> &Field </rw:field> </td>
  <td class=x440 x:num><rw:field id="avgdlight" src="CF_Light"> &Field </rw:field></td>
  <td class=x440 x:num><rw:field id="avgdheavy" src="CF_Heavy"> &Field </rw:field></td>
  <td class=x440 x:num><rw:field id="avgdtotal" src="CF_Total"> &Field </rw:field></td>
 </tr>
 <tr height=34 style='height:25.5pt'>
  <td height=34 style='height:25.5pt'></td>
  <td colspan=2 class=xl30>Average Hourly Volume</td>
  <td class=x440 x:num><rw:field id="avgmc" src="AvgmcPerReport"> &Field </rw:field> </td>
  <td class=x440 x:num><rw:field id="avglight" src="AvglightPerReport"> &Field </rw:field></td>
  <td class=x440 x:num><rw:field id="avgheavy" src="AvgheavyPerReport"> &Field </rw:field></td>
  <td class=x440 x:num><rw:field id="avgtotal" src="AvgtotalPerReport"> &Field </rw:field></td>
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