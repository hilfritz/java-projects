<%@ taglib uri="/WEB-INF/lib/reports_tld.jar" prefix="rw" %>
<%@ page language="java" import="java.io.*" errorPage="/rwerror.jsp" session="false" %>
<%@ page contentType="application/vnd.ms-excel" %>
<%
String token = (request.getParameter("token") == null) ? "00001" : request.getParameter("token");
javax.servlet.http.Cookie cookie = new javax.servlet.http.Cookie("fileDownloadToken", token);
cookie.setPath("/");
response.addCookie(cookie);
%>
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
      <displayInfo x="5.16052" y="2.18750" width="0.69995" height="0.19995"/>
      <group name="G_count_date_val">
        <displayInfo x="4.77905" y="2.79382" width="1.42126" height="0.43066"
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
      <displayInfo x="4.58337" y="0.64575" width="0.98950" height="0.23962"/>
      <group name="G_EWAY_NAME">
        <displayInfo x="4.42480" y="1.26050" width="1.34839" height="0.60156"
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
      <![CDATA[SELECT lane, date_val as dt, time_val as time, 
flow1 as mc, flow2 as light,  flow3 as heavy,  tot_vol as total
FROM ROAD_SAFETY_DATA_TT187_STAGED
ORDER BY lane, dt, time]]>
      </select>
      <displayInfo x="0.80212" y="0.42712" width="0.69995" height="0.20825"/>
      <group name="G_lane">
        <displayInfo x="0.38745" y="0.87476" width="1.96667" height="2.65234"
        />
        <dataItem name="lane" datatype="vchar2" columnOrder="35" width="20"
         defaultWidth="100000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Lane">
          <dataDescriptor expression="lane" descriptiveExpression="LANE"
           order="1" width="20"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <summary name="SummcPerlane" source="mc" function="sum" width="22"
         precision="9" reset="G_lane" compute="report" defaultWidth="110000"
         defaultHeight="10000" columnFlags="520" defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgmcPerlane" source="mc" function="average" width="22"
         precision="9" reset="G_lane" compute="report" defaultWidth="110000"
         defaultHeight="10000" columnFlags="520" defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumlightPerlane" source="light" function="sum"
         width="22" precision="9" reset="G_lane" compute="report"
         defaultWidth="110000" defaultHeight="10000" columnFlags="520"
         defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvglightPerlane" source="light" function="average"
         width="22" precision="9" reset="G_lane" compute="report"
         defaultWidth="110000" defaultHeight="10000" columnFlags="520"
         defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumheavyPerlane" source="heavy" function="sum"
         width="22" precision="9" reset="G_lane" compute="report"
         defaultWidth="110000" defaultHeight="10000" columnFlags="520"
         defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgheavyPerlane" source="heavy" function="average"
         width="22" precision="9" reset="G_lane" compute="report"
         defaultWidth="110000" defaultHeight="10000" columnFlags="520"
         defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumtotalPerlane" source="total" function="sum"
         width="22" precision="9" reset="G_lane" compute="report"
         defaultWidth="110000" defaultHeight="10000" columnFlags="520"
         defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgtotalPerlane" source="total" function="average"
         width="22" precision="9" reset="G_lane" compute="report"
         defaultWidth="110000" defaultHeight="10000" columnFlags="520"
         defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <formula name="CF_Lane_Mc" source="cf_lane_mcformula"
         datatype="number" width="20" precision="10" defaultWidth="120000"
         defaultHeight="10000" columnFlags="16" defaultLabel="Cf Lane Mc"
         breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_Lane_Light" source="cf_lane_lightformula"
         datatype="number" width="20" precision="10" defaultWidth="120000"
         defaultHeight="10000" columnFlags="16" defaultLabel="Cf Lane Light"
         breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_Lane_Heavy" source="cf_lane_heavyformula"
         datatype="number" width="20" precision="10" defaultWidth="120000"
         defaultHeight="10000" columnFlags="16" defaultLabel="Cf Lane Heavy"
         breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <summary name="CS_Lane_Mc" source="mc" function="average" width="20"
         precision="10" reset="G_lane" compute="report" defaultWidth="0"
         defaultHeight="0" columnFlags="8" defaultLabel="Cs Lane Mc">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <formula name="CF_Lane_Total" source="cf_lane_totalformula"
         datatype="number" width="20" precision="10" defaultWidth="120000"
         defaultHeight="10000" columnFlags="16" defaultLabel="Cf Lane Total"
         breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <summary name="CS_Lane_Light" source="light" function="average"
         width="20" precision="10" reset="G_lane" compute="report"
         defaultWidth="0" defaultHeight="0" columnFlags="8"
         defaultLabel="Cs Lane Light">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="CS_Lane_Heavy" source="heavy" function="average"
         width="20" precision="10" reset="G_lane" compute="report"
         defaultWidth="0" defaultHeight="0" columnFlags="8"
         defaultLabel="Cs Lane Heavy">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="CS_Lane_Total" source="total" function="average"
         width="20" precision="10" reset="G_lane" compute="report"
         defaultWidth="0" defaultHeight="0" columnFlags="8"
         defaultLabel="Cs Lane Total">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
      </group>
      <group name="G_1">
        <displayInfo x="0.40381" y="3.72083" width="1.93982" height="1.79785"
        />
        <dataItem name="dt" datatype="date" oracleDatatype="date"
         columnOrder="29" width="9" defaultWidth="80000" defaultHeight="10000"
         columnFlags="33" defaultLabel="Dt">
          <dataDescriptor expression="date_val" descriptiveExpression="DT"
           order="2" oracleDatatype="date" width="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <summary name="SummcPerdate_val" source="mc" function="sum" width="22"
         precision="9" reset="G_1" compute="report" defaultWidth="110000"
         defaultHeight="10000" columnFlags="520" defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgmcPerdate_val" source="mc" function="average"
         width="22" precision="9" reset="G_1" compute="report"
         defaultWidth="110000" defaultHeight="10000" columnFlags="520"
         defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumlightPerdate_val" source="light" function="sum"
         width="22" precision="9" reset="G_1" compute="report"
         defaultWidth="110000" defaultHeight="10000" columnFlags="520"
         defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvglightPerdate_val" source="light" function="average"
         width="22" precision="9" reset="G_1" compute="report"
         defaultWidth="110000" defaultHeight="10000" columnFlags="520"
         defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumheavyPerdate_val" source="heavy" function="sum"
         width="22" precision="9" reset="G_1" compute="report"
         defaultWidth="110000" defaultHeight="10000" columnFlags="520"
         defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgheavyPerdate_val" source="heavy" function="average"
         width="22" precision="9" reset="G_1" compute="report"
         defaultWidth="110000" defaultHeight="10000" columnFlags="520"
         defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumtotalPerdate_val" source="total" function="sum"
         width="22" precision="38" reset="G_1" compute="report"
         defaultWidth="90000" defaultHeight="10000" columnFlags="520"
         defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgtotalPerdate_val" source="total" function="average"
         width="22" precision="38" reset="G_1" compute="report"
         defaultWidth="90000" defaultHeight="10000" columnFlags="520"
         defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
      </group>
      <group name="G_date_val">
        <displayInfo x="3.08545" y="2.72803" width="1.09998" height="1.28516"
        />
        <dataItem name="time" datatype="vchar2" columnOrder="30" width="4"
         defaultWidth="40000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Time">
          <dataDescriptor expression="time_val" descriptiveExpression="TIME"
           order="3" width="4"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="mc" oracleDatatype="number" columnOrder="31"
         width="22" defaultWidth="110000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Mc">
          <dataDescriptor expression="flow1" descriptiveExpression="MC"
           order="4" oracleDatatype="number" width="22" precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="light" oracleDatatype="number" columnOrder="32"
         width="22" defaultWidth="110000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Light">
          <dataDescriptor expression="flow2" descriptiveExpression="LIGHT"
           order="5" oracleDatatype="number" width="22" precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="heavy" oracleDatatype="number" columnOrder="33"
         width="22" defaultWidth="110000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Heavy">
          <dataDescriptor expression="flow3" descriptiveExpression="HEAVY"
           order="6" oracleDatatype="number" width="22" precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="total" oracleDatatype="number" columnOrder="34"
         width="22" defaultWidth="90000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Total">
          <dataDescriptor expression="tot_vol" descriptiveExpression="TOTAL"
           order="7" oracleDatatype="number" width="22" precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
    </dataSource>
    <summary name="SummcPerReport" source="mc" function="sum" width="22"
     precision="9" reset="report" compute="report" defaultWidth="110000"
     defaultHeight="10000" columnFlags="552" defaultLabel="Total:">
      <displayInfo x="0.20337" y="0.05212" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="AvgmcPerReport" source="mc" function="average" width="22"
     precision="9" reset="report" compute="report" defaultWidth="110000"
     defaultHeight="10000" columnFlags="552" defaultLabel="Average:">
      <displayInfo x="1.00330" y="0.05212" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="SumlightPerReport" source="light" function="sum" width="22"
     precision="9" reset="report" compute="report" defaultWidth="110000"
     defaultHeight="10000" columnFlags="552" defaultLabel="Total:">
      <displayInfo x="1.80322" y="0.05212" width="0.79993" height="0.19995"/>
    </summary>
    <formula name="CF_datasource" source="cf_datasourceformula"
     datatype="character" width="50" precision="50" defaultWidth="0"
     defaultHeight="0" columnFlags="16" breakOrder="none">
      <displayInfo x="2.21667" y="0.42712" width="0.79993" height="0.19995"/>
    </formula>
    <summary name="AvglightPerReport" source="light" function="average"
     width="22" precision="9" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Average:">
      <displayInfo x="2.60315" y="0.05212" width="0.79993" height="0.19995"/>
    </summary>
    <formula name="CF_locdesc" source="cf_locdescformula" datatype="character"
     width="200" precision="200" defaultWidth="0" defaultHeight="0"
     columnFlags="16" breakOrder="none">
      <displayInfo x="2.97913" y="0.78125" width="0.79993" height="0.19995"/>
    </formula>
    <summary name="SumheavyPerReport" source="heavy" function="sum" width="22"
     precision="9" reset="report" compute="report" defaultWidth="110000"
     defaultHeight="10000" columnFlags="552" defaultLabel="Total:">
      <displayInfo x="3.40308" y="0.05212" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="AvgheavyPerReport" source="heavy" function="average"
     width="22" precision="9" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Average:">
      <displayInfo x="4.20300" y="0.05212" width="0.79993" height="0.19995"/>
    </summary>
    <formula name="CF_Mc" source="cf_1formula" datatype="number" width="20"
     precision="10" defaultWidth="0" defaultHeight="0" columnFlags="16"
     breakOrder="none">
      <displayInfo x="4.55212" y="4.04163" width="0.79993" height="0.19995"/>
    </formula>
    <summary name="SumtotalPerReport" source="total" function="sum" width="22"
     precision="38" reset="report" compute="report" defaultWidth="90000"
     defaultHeight="10000" columnFlags="552" defaultLabel="Total:">
      <displayInfo x="5.00293" y="0.05212" width="0.79993" height="0.19995"/>
    </summary>
    <formula name="CF_Light" source="cf_1formula0012" datatype="number"
     width="20" precision="10" defaultWidth="0" defaultHeight="0"
     columnFlags="16" breakOrder="none">
      <displayInfo x="5.38550" y="4.04163" width="0.79993" height="0.19995"/>
    </formula>
    <summary name="AvgtotalPerReport" source="total" function="average"
     width="22" precision="38" reset="report" compute="report"
     defaultWidth="90000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Average:">
      <displayInfo x="5.80286" y="0.05212" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="count_date_PerReport" source="count_date_val"
     function="count" precision="8" reset="report" compute="report"
     defaultWidth="100000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Count:">
      <displayInfo x="6.10413" y="0.28125" width="1.69800" height="0.19995"/>
    </summary>
    <formula name="CF_Heavy" source="cf_1formula0014" datatype="number"
     width="20" precision="10" defaultWidth="0" defaultHeight="0"
     columnFlags="16" breakOrder="none">
      <displayInfo x="6.20825" y="4.04175" width="0.79993" height="0.19995"/>
    </formula>
    <formula name="CF_EDATE" source="cf_edateformula" datatype="character"
     width="20" precision="10" defaultWidth="0" defaultHeight="0"
     columnFlags="16" breakOrder="none">
      <displayInfo x="6.40625" y="1.33325" width="0.79993" height="0.19995"/>
    </formula>
    <formula name="CF_SDATE" source="cf_dateformula" datatype="character"
     width="20" precision="10" defaultWidth="0" defaultHeight="0"
     columnFlags="16" breakOrder="none">
      <displayInfo x="6.42712" y="0.62500" width="0.79993" height="0.35425"/>
    </formula>
    <formula name="CF_Total" source="cf_1formula0016" datatype="number"
     width="20" precision="10" defaultWidth="0" defaultHeight="0"
     columnFlags="16" breakOrder="none">
      <displayInfo x="7.05212" y="4.04163" width="0.79993" height="0.19995"/>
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
    <function name="cf_1formula" returnType="number">
      <textSource>
      <![CDATA[function CF_1Formula return Number is
begin
  return(:SummcPerReport / :count_date_PerReport);
end;]]>
      </textSource>
    </function>
    <function name="cf_1formula0012" returnType="number">
      <textSource>
      <![CDATA[function CF_1FORMULA0012 return Number is
begin
    return(:SumlightPerReport / :count_date_PerReport);
end;]]>
      </textSource>
    </function>
    <function name="cf_1formula0014" returnType="number">
      <textSource>
      <![CDATA[function CF_1FORMULA0014 return Number is
begin
    return(:SumheavyPerReport / :count_date_PerReport);
end;]]>
      </textSource>
    </function>
    <function name="cf_1formula0016" returnType="number">
      <textSource>
      <![CDATA[function CF_1FORMULA0016 return Number is
begin
    return(:SumtotalPerReport / :count_date_PerReport);
end;]]>
      </textSource>
    </function>
    <function name="cf_lane_heavyformula" returnType="number">
      <textSource>
      <![CDATA[function CF_Lane_HeavyFormula return Number is
begin
  return(:SumheavyPerlane / :count_date_PerReport);
end;]]>
      </textSource>
    </function>
    <function name="cf_lane_mcformula" returnType="number">
      <textSource>
      <![CDATA[function CF_Lane_McFormula return Number is
begin
  return(:SummcPerlane / :count_date_PerReport);
end;]]>
      </textSource>
    </function>
    <function name="cf_lane_lightformula" returnType="number">
      <textSource>
      <![CDATA[function CF_Lane_LightFormula return Number is
begin
  return(:SumlightPerlane / :count_date_PerReport);
end;]]>
      </textSource>
    </function>
    <function name="cf_lane_totalformula" returnType="number">
      <textSource>
      <![CDATA[function CF_Lane_TotalFormula return Number is
begin
  return(:SumtotalPerlane / :count_date_PerReport);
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



 <rw:foreach id="g_lane_foreach" src="g_lane">
  <tr height=17 style='mso-height-source:userset;'>
	<td height=17 style='height:42.75pt'></td>
  </tr>
 <tr height=17 style='mso-height-source:userset;height:42.75pt'>
  <td height=57 style='height:42.75pt'></td>
  <%if((request.getParameter("p_SelLane")).equals("ALL")){%>
	<td class=x442 width=64 style='width:48pt'>LANE: CARRIAGE WAY</td>
  <%} else {%>
	<td class=x442 width=64 style='width:48pt'>LANE: <rw:field id="get_lane" src="lane"> &Field </rw:field></td>
  <%}%>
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
 </tr>
 <tr height=57 style='mso-height-source:userset;height:42.75pt'>
  <td height=57 style='height:42.75pt'></td>
  <td class=xl25 width=64 style='width:48pt'>M/C</td>
  <td class=xl25 width=64 style='width:48pt'>Light</td>
  <td class=xl25 width=64 style='width:48pt'>Heavy</td>
  <td class=xl25 width=111 style='width:83pt'>All Vehicles</td>
 </tr>
 
<rw:foreach id="g1_foreach" src="g_1">
<rw:foreach id="g_date_val_foreach" src="g_date_val">

 <tr height=19 style='mso-height-source:userset;height:14.25pt'>
  <td height=19 style='height:14.25pt'></td>
  <td class=xl26><rw:field id="equip_id" src="P_DET_ID"> &Field </rw:field>&nbsp;</td>
  <td class=xl27><rw:field id="dt" src="dt"> &Field </rw:field>&nbsp;</td>
  <td class=xl28><rw:field id="time" src="time"> &Field </rw:field>&nbsp;</td>
  <td class=xl27 x:num><rw:field id="mc" src="mc"> &Field </rw:field></td>
  <td class=xl27 x:num><rw:field id="light" src="light"> &Field </rw:field></td>
  <td class=xl27 x:num><rw:field id="heavy" src="heavy"> &Field </rw:field></td>
  <td class=xl27 x:num><rw:field id="total" src="total"> &Field </rw:field></td>
 </tr>

</rw:foreach>

 <tr height=34 style='height:25.5pt'>
  <td height=34 style='height:25.5pt'></td>
  <td colspan=2 class=xl35 style='border-right:.5pt solid black'>&nbsp;</td>
  <td class=xl29>Daily Total Volume</td>
  <td class=xl27 x:num><rw:field id="summc" src="SummcPerdate_val"> &Field </rw:field></td>
  <td class=xl27 x:num><rw:field id="sumlight" src="SumlightPerdate_val"> &Field </rw:field></td>
  <td class=xl27 x:num><rw:field id="sumheavy" src="SumheavyPerdate_val"> &Field </rw:field></td>
  <td class=xl27 x:num><rw:field id="sumtotal" src="SumtotalPerdate_val"> &Field </rw:field></td>
 </tr>

 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td colspan=7 class=xl35 style='border-right:.5pt solid black'>&nbsp;</td>
 </tr>

</rw:foreach>

  <%if((request.getParameter("p_SelLane")).equals("ONE")){%>
	<tr height=17 style='height:12.75pt'>
	  <td height=17 style='height:12.75pt'></td>
	  <td colspan=7>&nbsp;</td>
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
	  <td colspan=2 class=xl30>Total Volume Per Lane</td>
	  <td class=x440 x:num><rw:field id="totmcPerLane" src="SummcPerlane"> &Field </rw:field> </td>
	  <td class=x440 x:num><rw:field id="totlightPerLane" src="SumlightPerlane"> &Field </rw:field></td>
	  <td class=x440 x:num><rw:field id="totheavyPerLane" src="SumheavyPerlane"> &Field </rw:field></td>
	  <td class=x440 x:num><rw:field id="tottotalPerLane" src="SumtotalPerlane"> &Field </rw:field></td>
	 </tr>
	 <tr height=34 style='height:25.5pt'>
	  <td height=34 style='height:25.5pt'></td>
	  <td colspan=2 class=xl30>Average Daily Volume Per Lane</td>
	  <td class=x440 x:num><rw:field id="avgdmcPerLane" src="CF_Lane_Mc"> &Field </rw:field> </td>
	  <td class=x440 x:num><rw:field id="avgdlightPerLane" src="CF_Lane_Light"> &Field </rw:field></td>
	  <td class=x440 x:num><rw:field id="avgdheavyPerLane" src="CF_Lane_Heavy"> &Field </rw:field></td>
	  <td class=x440 x:num><rw:field id="avgdtotalPerLane" src="CF_Lane_Total"> &Field </rw:field></td>
	 </tr>
	 <tr height=34 style='height:25.5pt'>
	  <td height=34 style='height:25.5pt'></td>
	  <td colspan=2 class=xl30>Average Hourly Volume Per Lane</td>
	  <td class=x440 x:num><rw:field id="avgmcPerLane" src="CS_Lane_Mc"> &Field </rw:field> </td>
	  <td class=x440 x:num><rw:field id="avglightPerLane" src="CS_Lane_Light"> &Field </rw:field></td>
	  <td class=x440 x:num><rw:field id="avgheavyPerLane" src="CS_Lane_Heavy"> &Field </rw:field></td>
	  <td class=x440 x:num><rw:field id="avgtotalPerLane" src="CS_Lane_Total"> &Field </rw:field></td>
	 </tr>
  <%}%>


</rw:foreach>
</table>

<table>

  <%if((request.getParameter("p_SelLane")).equals("ONE")){%>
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
  <%} else {%>
	 <tr height=17 style='height:12.75pt'>
	  <td height=17 style='height:12.75pt'></td>
	  <td colspan=7>&nbsp;</td>
	 </tr>

  <%}%>
  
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

</rw:report>                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               