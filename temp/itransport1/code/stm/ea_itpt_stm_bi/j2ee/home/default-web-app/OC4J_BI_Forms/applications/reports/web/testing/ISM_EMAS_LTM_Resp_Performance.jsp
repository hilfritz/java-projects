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
<report name="EMAS_LTM_RESP" DTDVersion="9.0.2.0.10">
  <xmlSettings xmlTag="EMAS_LTM_RESP" xmlPrologType="text">
  <![CDATA[<?xml version="1.0" encoding="&Encoding"?>]]>
  </xmlSettings>
  <data>
    <userParameter name="CorridorName" datatype="character" width="6"
     initialValue="AYE" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="ENDDATE" datatype="date" width="40"
     initialValue="30/12/2009" inputMask="DD/MM/RRRR" defaultWidth="0"
     defaultHeight="0"/>
    <userParameter name="startpoint1" datatype="number" precision="10"
     initialValue="0.15" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="endpoint1" datatype="number" precision="10"
     initialValue="4.25" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="startpoint2" datatype="number" precision="10"
     initialValue="4.25" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="endpoint2" datatype="number" precision="10"
     initialValue="6.40" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="startpoint3" datatype="number" precision="10"
     initialValue="6.40" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="endpoint3" datatype="number" precision="10"
     initialValue="8.00" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="startpoint4" datatype="number" precision="10"
     initialValue="8.00" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="endpoint4" datatype="number" precision="10"
     initialValue="10.75" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="startpoint5" datatype="number" precision="10"
     initialValue="10.75" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="endpoint5" datatype="number" precision="10"
     initialValue="12.50" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="Response1" datatype="number" precision="10"
     initialValue="12" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="Response2" datatype="number" precision="10"
     initialValue="10" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="Response3" datatype="number" precision="10"
     initialValue="12" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="Response4" datatype="number" precision="10"
     initialValue="13" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="Response5" datatype="number" precision="10"
     initialValue="14" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="Clearance1" datatype="number" precision="10"
     initialValue="999" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="Clearance2" datatype="number" precision="10"
     initialValue="999" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="Clearance3" datatype="number" precision="10"
     initialValue="999" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="Clearance4" datatype="number" precision="10"
     initialValue="999" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="Clearance5" datatype="number" precision="10"
     initialValue="999" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="STARTDATE" datatype="date" width="40"
     initialValue="01/12/2009" inputMask="DD/MM/RRRR" defaultWidth="0"
     defaultHeight="0"/>
    <userParameter name="DIRECTION" datatype="number" precision="10"
     defaultWidth="0" defaultHeight="0"/>
    <userParameter name="RESPONSE" datatype="character" width="40"
     defaultWidth="0" defaultHeight="0"/>
    <userParameter name="CLEARANCE" datatype="character" width="40"
     defaultWidth="0" defaultHeight="0"/>
    <dataSource name="Q_1">
      <select>
      <![CDATA[SELECT 
 DATE_TIME,
decode(EWAY_NAME,'TUN','CTE TUNNEL',EWAY_NAME) EWAY_NAME, 
IR_ID,
DECODE(CALLED,NULL,'-',TO_CHAR(CALLED,'DD/MM/YYYY HH24:MI'))  CALLED,
DECODE(ARRIVED,NULL,'-',TO_CHAR(ARRIVED,'DD/MM/YYYY HH24:MI'))  ARRIVED,
DECODE(CLEARED,NULL,'-',TO_CHAR(CLEARED,'DD/MM/YYYY HH24:MI'))  CLEARED,
RESPONSE RSP,
CLEARANCE CLR,
DIRECTION DIR,
KM,
LANE, NATURE, IR_TYPE_DESC, 
--DECODE(NATURE,0,'ACCIDENT',3,'BREAKDOWN','OTHERS') NATURE,  
LTM_ID,
REMARKS, DIR_ID    

FROM  EMAS_LTM_RESP 
WHERE EWAY_NAME = :CorridorName 
AND DIR_ID = :DIRECTION   
--AND RESPONSE <= :RESPONSE1
AND CLEARANCE <= :CLEARANCE1
AND CLEARANCE > 0
AND DATE_TIME >= :STARTDATE AND DATE_TIME < :ENDDATE + 1  AND   
(KM >= :STARTPOINT1 AND KM <= :ENDPOINT1)    
 ORDER BY DATE_TIME
 
 ]]>
      </select>
      <displayInfo x="0.65637" y="3.45837" width="0.69995" height="0.19995"/>
      <group name="G_DATE_TIME">
        <displayInfo x="0.33215" y="3.93958" width="1.34839" height="3.67773"
        />
        <dataItem name="DATE_TIME" datatype="date" oracleDatatype="date"
         columnOrder="37" width="9" defaultWidth="90000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Date Time">
          <dataDescriptor expression="DATE_TIME"
           descriptiveExpression="DATE_TIME" order="1" oracleDatatype="date"
           width="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="EWAY_NAME" datatype="vchar2" columnOrder="38"
         width="50" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Eway Name">
          <dataDescriptor
           expression="decode ( EWAY_NAME , &apos;TUN&apos; , &apos;CTE TUNNEL&apos; , EWAY_NAME )"
           descriptiveExpression="EWAY_NAME" order="2" width="50"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="IR_ID" oracleDatatype="number" columnOrder="39"
         width="22" defaultWidth="110000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Ir Id">
          <dataDescriptor expression="IR_ID" descriptiveExpression="IR_ID"
           order="3" oracleDatatype="number" width="22" precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CALLED" datatype="vchar2" columnOrder="40" width="16"
         defaultWidth="90000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Called">
          <dataDescriptor
           expression="DECODE ( CALLED , NULL , &apos;-&apos; , TO_CHAR ( CALLED , &apos;DD/MM/YYYY HH24:MI&apos; ) )"
           descriptiveExpression="CALLED" order="4" width="16"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="ARRIVED" datatype="vchar2" columnOrder="41" width="16"
         defaultWidth="90000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Arrived">
          <dataDescriptor
           expression="DECODE ( ARRIVED , NULL , &apos;-&apos; , TO_CHAR ( ARRIVED , &apos;DD/MM/YYYY HH24:MI&apos; ) )"
           descriptiveExpression="ARRIVED" order="5" width="16"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CLEARED" datatype="vchar2" columnOrder="42" width="16"
         defaultWidth="90000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Cleared">
          <dataDescriptor
           expression="DECODE ( CLEARED , NULL , &apos;-&apos; , TO_CHAR ( CLEARED , &apos;DD/MM/YYYY HH24:MI&apos; ) )"
           descriptiveExpression="CLEARED" order="6" width="16"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="RSP" oracleDatatype="number" columnOrder="43"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Response">
          <xmlSettings xmlTag="RESPONSE"/>
          <dataDescriptor expression="RESPONSE" descriptiveExpression="RSP"
           order="7" oracleDatatype="number" width="22" precision="7"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CLR" oracleDatatype="number" columnOrder="44"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Clearance">
          <xmlSettings xmlTag="CLEARANCE"/>
          <dataDescriptor expression="CLEARANCE" descriptiveExpression="CLR"
           order="8" oracleDatatype="number" width="22" precision="7"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="KM" oracleDatatype="number" columnOrder="45"
         width="22" defaultWidth="60000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Km">
          <dataDescriptor expression="KM" descriptiveExpression="KM"
           order="10" oracleDatatype="number" width="22" scale="2"
           precision="4"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="LANE" datatype="vchar2" columnOrder="46" width="4000"
         defaultWidth="100000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Lane">
          <dataDescriptor expression="LANE" descriptiveExpression="LANE"
           order="11" width="4000"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="LTM_ID" datatype="vchar2" columnOrder="47" width="50"
         defaultWidth="100000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Ltm Id">
          <dataDescriptor expression="LTM_ID" descriptiveExpression="LTM_ID"
           order="14" width="50"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="REMARKS" datatype="vchar2" columnOrder="48"
         width="2000" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Remarks">
          <dataDescriptor expression="REMARKS" descriptiveExpression="REMARKS"
           order="15" width="2000"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="DIR" datatype="vchar2" columnOrder="49" width="30"
         defaultWidth="100000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Dir">
          <dataDescriptor expression="DIRECTION" descriptiveExpression="DIR"
           order="9" width="30"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="NATURE" oracleDatatype="number" columnOrder="50"
         width="22" defaultWidth="40000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Ir Type">
          <xmlSettings xmlTag="IR_TYPE"/>
          <dataDescriptor expression="NATURE" descriptiveExpression="NATURE"
           order="12" oracleDatatype="number" width="22" precision="2"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="DIR_ID" oracleDatatype="number" columnOrder="51"
         width="22" defaultWidth="30000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Dir Id">
          <dataDescriptor expression="DIR_ID" descriptiveExpression="DIR_ID"
           order="16" oracleDatatype="number" width="22" precision="1"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="IR_TYPE_DESC" datatype="vchar2" columnOrder="52"
         width="50" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Ir Type Desc">
          <dataDescriptor expression="IR_TYPE_DESC"
           descriptiveExpression="IR_TYPE_DESC" order="13" width="50"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <formula name="CF_TOT_GT" source="cf_tot_gtformula" datatype="number"
         width="20" precision="10" defaultWidth="120000" defaultHeight="10000"
         columnFlags="16" defaultLabel="Cf Tot Gt" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_TOT_LT" source="cf_tot_ltformula" datatype="number"
         width="20" precision="10" defaultWidth="120000" defaultHeight="10000"
         columnFlags="16" defaultLabel="Cf Tot Lt" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_RSP_GT" source="cf_rsp_gtformula" datatype="number"
         width="20" precision="10" defaultWidth="120000" defaultHeight="10000"
         columnFlags="16" defaultLabel="Cf Rsp Gt" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_RSP_LT" source="cf_rsp_ltformula" datatype="number"
         width="20" precision="10" defaultWidth="120000" defaultHeight="10000"
         columnFlags="16" defaultLabel="Cf Rsp Lt" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_ACCIDENT" source="cf_accidentformula"
         datatype="number" width="20" precision="10" defaultWidth="120000"
         defaultHeight="10000" columnFlags="16" defaultLabel="Cf Accident"
         breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_BKDN" source="cf_bkdnformula" datatype="number"
         width="20" precision="10" defaultWidth="120000" defaultHeight="10000"
         columnFlags="16" defaultLabel="Cf Bkdn" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
      </group>
    </dataSource>
    <dataSource name="Q_2">
      <select>
      <![CDATA[SELECT 
DATE_TIME,
decode(EWAY_NAME,'TUN','CTE TUNNEL',EWAY_NAME) EWAY_NAME, 
IR_ID, 
DECODE(CALLED,NULL,'-',TO_CHAR(CALLED,'DD/MM/YYYY HH24:MI'))  CALLED,
DECODE(ARRIVED,NULL,'-',TO_CHAR(ARRIVED,'DD/MM/YYYY HH24:MI'))  ARRIVED,
DECODE(CLEARED,NULL,'-',TO_CHAR(CLEARED,'DD/MM/YYYY HH24:MI'))  CLEARED,
RESPONSE RSP,
CLEARANCE CLR,
DIRECTION DIR,
KM,
LANE, NATURE, IR_TYPE_DESC, 
--DECODE(NATURE,0,'ACCIDENT',3,'BREAKDOWN','OTHERS') NATURE, 
LTM_ID,
REMARKS, DIR_ID    

FROM  EMAS_LTM_RESP 
WHERE  EWAY_NAME = :CorridorName AND DIR_ID = :DIRECTION    AND      
DATE_TIME >= :STARTDATE AND DATE_TIME < :ENDDATE + 1  AND   
(KM > :STARTPOINT2 AND KM <= :ENDPOINT2)   
--AND RESPONSE <= :RESPONSE2
AND CLEARANCE <= :CLEARANCE2
AND CLEARANCE > 0
 ORDER BY DATE_TIME ]]>
      </select>
      <displayInfo x="2.23962" y="3.40625" width="0.69995" height="0.19995"/>
      <group name="G_DATE_TIME1">
        <displayInfo x="1.88416" y="3.94800" width="1.41089" height="3.67773"
        />
        <dataItem name="DATE_TIME1" datatype="date" oracleDatatype="date"
         columnOrder="59" width="9" defaultWidth="90000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Date Time1">
          <dataDescriptor expression="DATE_TIME"
           descriptiveExpression="DATE_TIME" order="1" oracleDatatype="date"
           width="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="EWAY_NAME1" datatype="vchar2" columnOrder="60"
         width="50" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Eway Name1">
          <dataDescriptor
           expression="decode ( EWAY_NAME , &apos;TUN&apos; , &apos;CTE TUNNEL&apos; , EWAY_NAME )"
           descriptiveExpression="EWAY_NAME" order="2" width="50"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="IR_ID1" oracleDatatype="number" columnOrder="61"
         width="22" defaultWidth="110000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Ir Id1">
          <dataDescriptor expression="IR_ID" descriptiveExpression="IR_ID"
           order="3" oracleDatatype="number" width="22" precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CALLED1" datatype="vchar2" columnOrder="62" width="16"
         defaultWidth="90000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Called1">
          <dataDescriptor
           expression="DECODE ( CALLED , NULL , &apos;-&apos; , TO_CHAR ( CALLED , &apos;DD/MM/YYYY HH24:MI&apos; ) )"
           descriptiveExpression="CALLED" order="4" width="16"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="ARRIVED1" datatype="vchar2" columnOrder="63"
         width="16" defaultWidth="90000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Arrived1">
          <dataDescriptor
           expression="DECODE ( ARRIVED , NULL , &apos;-&apos; , TO_CHAR ( ARRIVED , &apos;DD/MM/YYYY HH24:MI&apos; ) )"
           descriptiveExpression="ARRIVED" order="5" width="16"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CLEARED1" datatype="vchar2" columnOrder="64"
         width="16" defaultWidth="90000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Cleared1">
          <dataDescriptor
           expression="DECODE ( CLEARED , NULL , &apos;-&apos; , TO_CHAR ( CLEARED , &apos;DD/MM/YYYY HH24:MI&apos; ) )"
           descriptiveExpression="CLEARED" order="6" width="16"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="RSP1" oracleDatatype="number" columnOrder="65"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Response6">
          <xmlSettings xmlTag="RESPONSE6"/>
          <dataDescriptor expression="RESPONSE" descriptiveExpression="RSP"
           order="7" oracleDatatype="number" width="22" precision="7"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CLR1" oracleDatatype="number" columnOrder="66"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Clearance6">
          <xmlSettings xmlTag="CLEARANCE6"/>
          <dataDescriptor expression="CLEARANCE" descriptiveExpression="CLR"
           order="8" oracleDatatype="number" width="22" precision="7"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="DIR1" datatype="vchar2" columnOrder="67" width="30"
         defaultWidth="100000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Dir1">
          <dataDescriptor expression="DIRECTION" descriptiveExpression="DIR"
           order="9" width="30"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="KM1" oracleDatatype="number" columnOrder="68"
         width="22" defaultWidth="60000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Km1">
          <dataDescriptor expression="KM" descriptiveExpression="KM"
           order="10" oracleDatatype="number" width="22" scale="2"
           precision="4"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="LANE1" datatype="vchar2" columnOrder="69" width="4000"
         defaultWidth="100000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Lane1">
          <dataDescriptor expression="LANE" descriptiveExpression="LANE"
           order="11" width="4000"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="NATURE1" oracleDatatype="number" columnOrder="70"
         width="22" defaultWidth="40000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Nature1">
          <dataDescriptor expression="NATURE" descriptiveExpression="NATURE"
           order="12" oracleDatatype="number" width="22" precision="2"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="LTM_ID1" datatype="vchar2" columnOrder="71" width="50"
         defaultWidth="100000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Ltm Id1">
          <dataDescriptor expression="LTM_ID" descriptiveExpression="LTM_ID"
           order="14" width="50"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="REMARKS1" datatype="vchar2" columnOrder="72"
         width="2000" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Remarks1">
          <dataDescriptor expression="REMARKS" descriptiveExpression="REMARKS"
           order="15" width="2000"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="DIR_ID1" oracleDatatype="number" columnOrder="73"
         width="22" defaultWidth="30000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Dir Id1">
          <dataDescriptor expression="DIR_ID" descriptiveExpression="DIR_ID"
           order="16" oracleDatatype="number" width="22" precision="1"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="IR_TYPE_DESC1" datatype="vchar2" columnOrder="74"
         width="50" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Ir Type Desc1">
          <dataDescriptor expression="IR_TYPE_DESC"
           descriptiveExpression="IR_TYPE_DESC" order="13" width="50"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <formula name="CF_TOT_GT1" source="cf_tot_gt1formula"
         datatype="number" width="20" precision="10" defaultWidth="120000"
         defaultHeight="10000" columnFlags="16" defaultLabel="Cf Tot Gt1"
         breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_TOT_LT1" source="cf_tot_lt1formula"
         datatype="number" width="20" precision="10" defaultWidth="120000"
         defaultHeight="10000" columnFlags="16" defaultLabel="Cf Tot Lt1"
         breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_RSP_GT1" source="cf_rsp_gt1formula"
         datatype="number" width="20" precision="10" defaultWidth="120000"
         defaultHeight="10000" columnFlags="16" defaultLabel="Cf Rsp Gt1"
         breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_RSP_LT1" source="cf_rsp_lt1formula"
         datatype="number" width="20" precision="10" defaultWidth="120000"
         defaultHeight="10000" columnFlags="16" defaultLabel="Cf Rsp Lt1"
         breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_ACCIDENT1" source="cf_accident1formula"
         datatype="number" width="20" precision="10" defaultWidth="120000"
         defaultHeight="10000" columnFlags="16" defaultLabel="Cf Accident1"
         breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_BKDN1" source="cf_bkdn1formula" datatype="number"
         width="20" precision="10" defaultWidth="120000" defaultHeight="10000"
         columnFlags="16" defaultLabel="Cf Bkdn1" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
      </group>
    </dataSource>
    <dataSource name="Q_3">
      <select>
      <![CDATA[SELECT 

DATE_TIME,
decode(EWAY_NAME,'TUN','CTE TUNNEL',EWAY_NAME) EWAY_NAME, 
IR_ID,
DECODE(CALLED,NULL,'-',TO_CHAR(CALLED,'DD/MM/YYYY HH24:MI'))  CALLED,
DECODE(ARRIVED,NULL,'-',TO_CHAR(ARRIVED,'DD/MM/YYYY HH24:MI'))  ARRIVED,
DECODE(CLEARED,NULL,'-',TO_CHAR(CLEARED,'DD/MM/YYYY HH24:MI'))  CLEARED,
RESPONSE RSP,
CLEARANCE CLR,
DIRECTION DIR,
KM,
LANE, NATURE, IR_TYPE_DESC, 
--DECODE(NATURE,0,'ACCIDENT',3,'BREAKDOWN','OTHERS') NATURE, 
LTM_ID,
REMARKS, DIR_ID    

FROM  EMAS_LTM_RESP 
WHERE  EWAY_NAME = :CorridorName AND DIR_ID = :DIRECTION     AND       
DATE_TIME >= :STARTDATE AND DATE_TIME < :ENDDATE + 1  AND   
(KM > :STARTPOINT3 AND KM <= :ENDPOINT3)   
--AND RESPONSE <= :RESPONSE3
AND CLEARANCE <= :CLEARANCE3
AND CLEARANCE > 0
 ORDER BY DATE_TIME 
 ]]>
      </select>
      <displayInfo x="3.87488" y="3.41675" width="0.69995" height="0.19995"/>
      <group name="G_DATE_TIME2">
        <displayInfo x="3.51953" y="3.92920" width="1.41089" height="3.67773"
        />
        <dataItem name="DATE_TIME2" datatype="date" oracleDatatype="date"
         columnOrder="81" width="9" defaultWidth="90000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Date Time2">
          <dataDescriptor expression="DATE_TIME"
           descriptiveExpression="DATE_TIME" order="1" oracleDatatype="date"
           width="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="EWAY_NAME2" datatype="vchar2" columnOrder="82"
         width="50" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Eway Name2">
          <dataDescriptor
           expression="decode ( EWAY_NAME , &apos;TUN&apos; , &apos;CTE TUNNEL&apos; , EWAY_NAME )"
           descriptiveExpression="EWAY_NAME" order="2" width="50"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="IR_ID2" oracleDatatype="number" columnOrder="83"
         width="22" defaultWidth="110000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Ir Id2">
          <dataDescriptor expression="IR_ID" descriptiveExpression="IR_ID"
           order="3" oracleDatatype="number" width="22" precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CALLED2" datatype="vchar2" columnOrder="84" width="16"
         defaultWidth="90000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Called2">
          <dataDescriptor
           expression="DECODE ( CALLED , NULL , &apos;-&apos; , TO_CHAR ( CALLED , &apos;DD/MM/YYYY HH24:MI&apos; ) )"
           descriptiveExpression="CALLED" order="4" width="16"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="ARRIVED2" datatype="vchar2" columnOrder="85"
         width="16" defaultWidth="90000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Arrived2">
          <dataDescriptor
           expression="DECODE ( ARRIVED , NULL , &apos;-&apos; , TO_CHAR ( ARRIVED , &apos;DD/MM/YYYY HH24:MI&apos; ) )"
           descriptiveExpression="ARRIVED" order="5" width="16"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CLEARED2" datatype="vchar2" columnOrder="86"
         width="16" defaultWidth="90000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Cleared2">
          <dataDescriptor
           expression="DECODE ( CLEARED , NULL , &apos;-&apos; , TO_CHAR ( CLEARED , &apos;DD/MM/YYYY HH24:MI&apos; ) )"
           descriptiveExpression="CLEARED" order="6" width="16"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="RSP2" oracleDatatype="number" columnOrder="87"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Response7">
          <xmlSettings xmlTag="RESPONSE7"/>
          <dataDescriptor expression="RESPONSE" descriptiveExpression="RSP"
           order="7" oracleDatatype="number" width="22" precision="7"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CLR2" oracleDatatype="number" columnOrder="88"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Clearance7">
          <xmlSettings xmlTag="CLEARANCE7"/>
          <dataDescriptor expression="CLEARANCE" descriptiveExpression="CLR"
           order="8" oracleDatatype="number" width="22" precision="7"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="DIR2" datatype="vchar2" columnOrder="89" width="30"
         defaultWidth="100000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Dir2">
          <dataDescriptor expression="DIRECTION" descriptiveExpression="DIR"
           order="9" width="30"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="KM2" oracleDatatype="number" columnOrder="90"
         width="22" defaultWidth="60000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Km2">
          <dataDescriptor expression="KM" descriptiveExpression="KM"
           order="10" oracleDatatype="number" width="22" scale="2"
           precision="4"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="LANE2" datatype="vchar2" columnOrder="91" width="4000"
         defaultWidth="100000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Lane2">
          <dataDescriptor expression="LANE" descriptiveExpression="LANE"
           order="11" width="4000"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="NATURE2" oracleDatatype="number" columnOrder="92"
         width="22" defaultWidth="40000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Nature2">
          <dataDescriptor expression="NATURE" descriptiveExpression="NATURE"
           order="12" oracleDatatype="number" width="22" precision="2"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="LTM_ID2" datatype="vchar2" columnOrder="93" width="50"
         defaultWidth="100000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Ltm Id2">
          <dataDescriptor expression="LTM_ID" descriptiveExpression="LTM_ID"
           order="14" width="50"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="REMARKS2" datatype="vchar2" columnOrder="94"
         width="2000" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Remarks2">
          <dataDescriptor expression="REMARKS" descriptiveExpression="REMARKS"
           order="15" width="2000"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="DIR_ID2" oracleDatatype="number" columnOrder="95"
         width="22" defaultWidth="30000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Dir Id2">
          <dataDescriptor expression="DIR_ID" descriptiveExpression="DIR_ID"
           order="16" oracleDatatype="number" width="22" precision="1"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="IR_TYPE_DESC2" datatype="vchar2" columnOrder="96"
         width="50" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Ir Type Desc2">
          <dataDescriptor expression="IR_TYPE_DESC"
           descriptiveExpression="IR_TYPE_DESC" order="13" width="50"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <formula name="CF_TOT_GT2" source="cf_tot_gt2formula"
         datatype="number" width="20" precision="10" defaultWidth="120000"
         defaultHeight="10000" columnFlags="16" defaultLabel="Cf Tot Gt2"
         breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_TOT_LT2" source="cf_tot_lt2formula"
         datatype="number" width="20" precision="10" defaultWidth="120000"
         defaultHeight="10000" columnFlags="16" defaultLabel="Cf Tot Lt2"
         breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_RSP_GT2" source="cf_rsp_gt2formula"
         datatype="number" width="20" precision="10" defaultWidth="120000"
         defaultHeight="10000" columnFlags="16" defaultLabel="Cf Rsp Gt2"
         breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_RSP_LT2" source="cf_rsp_lt2formula"
         datatype="number" width="20" precision="10" defaultWidth="120000"
         defaultHeight="10000" columnFlags="16" defaultLabel="Cf Rsp Lt2"
         breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_ACCIDENT2" source="cf_accident2formula"
         datatype="number" width="20" precision="10" defaultWidth="120000"
         defaultHeight="10000" columnFlags="16" defaultLabel="Cf Accident2"
         breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_BKDN2" source="cf_bkdn2formula" datatype="number"
         width="20" precision="10" defaultWidth="120000" defaultHeight="10000"
         columnFlags="16" defaultLabel="Cf Bkdn2" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
      </group>
    </dataSource>
    <dataSource name="Q_4">
      <select>
      <![CDATA[SELECT 
DATE_TIME,
decode(EWAY_NAME,'TUN','CTE TUNNEL',EWAY_NAME) EWAY_NAME, 
IR_ID,
DECODE(CALLED,NULL,'-',TO_CHAR(CALLED,'DD/MM/YYYY HH24:MI'))  CALLED,
DECODE(ARRIVED,NULL,'-',TO_CHAR(ARRIVED,'DD/MM/YYYY HH24:MI'))  ARRIVED,
DECODE(CLEARED,NULL,'-',TO_CHAR(CLEARED,'DD/MM/YYYY HH24:MI'))  CLEARED,
RESPONSE RSP,
CLEARANCE CLR,
DIRECTION DIR,
KM,
LANE, NATURE, IR_TYPE_DESC, 
--DECODE(NATURE,0,'ACCIDENT',3,'BREAKDOWN','OTHERS') NATURE, 
LTM_ID,
REMARKS, DIR_ID    

FROM  EMAS_LTM_RESP 
WHERE  EWAY_NAME = :CorridorName AND DIR_ID = :DIRECTION     AND       
DATE_TIME >= :STARTDATE AND DATE_TIME < :ENDDATE + 1  AND    
(KM > :STARTPOINT4 AND KM <= :ENDPOINT4) 
--AND RESPONSE <= :RESPONSE4
AND CLEARANCE <= :CLEARANCE4      
AND CLEARANCE > 0
 ORDER BY DATE_TIME ]]>
      </select>
      <displayInfo x="5.45850" y="3.44812" width="0.69995" height="0.19995"/>
      <group name="G_DATE_TIME3">
        <displayInfo x="5.10303" y="3.92920" width="1.41089" height="3.67773"
        />
        <dataItem name="DATE_TIME3" datatype="date" oracleDatatype="date"
         columnOrder="103" width="9" defaultWidth="90000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Date Time3">
          <dataDescriptor expression="DATE_TIME"
           descriptiveExpression="DATE_TIME" order="1" oracleDatatype="date"
           width="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="EWAY_NAME3" datatype="vchar2" columnOrder="104"
         width="50" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Eway Name3">
          <dataDescriptor
           expression="decode ( EWAY_NAME , &apos;TUN&apos; , &apos;CTE TUNNEL&apos; , EWAY_NAME )"
           descriptiveExpression="EWAY_NAME" order="2" width="50"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="IR_ID3" oracleDatatype="number" columnOrder="105"
         width="22" defaultWidth="110000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Ir Id3">
          <dataDescriptor expression="IR_ID" descriptiveExpression="IR_ID"
           order="3" oracleDatatype="number" width="22" precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CALLED3" datatype="vchar2" columnOrder="106"
         width="16" defaultWidth="90000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Called3">
          <dataDescriptor
           expression="DECODE ( CALLED , NULL , &apos;-&apos; , TO_CHAR ( CALLED , &apos;DD/MM/YYYY HH24:MI&apos; ) )"
           descriptiveExpression="CALLED" order="4" width="16"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="ARRIVED3" datatype="vchar2" columnOrder="107"
         width="16" defaultWidth="90000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Arrived3">
          <dataDescriptor
           expression="DECODE ( ARRIVED , NULL , &apos;-&apos; , TO_CHAR ( ARRIVED , &apos;DD/MM/YYYY HH24:MI&apos; ) )"
           descriptiveExpression="ARRIVED" order="5" width="16"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CLEARED3" datatype="vchar2" columnOrder="108"
         width="16" defaultWidth="90000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Cleared3">
          <dataDescriptor
           expression="DECODE ( CLEARED , NULL , &apos;-&apos; , TO_CHAR ( CLEARED , &apos;DD/MM/YYYY HH24:MI&apos; ) )"
           descriptiveExpression="CLEARED" order="6" width="16"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="RSP3" oracleDatatype="number" columnOrder="109"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Response8">
          <xmlSettings xmlTag="RESPONSE8"/>
          <dataDescriptor expression="RESPONSE" descriptiveExpression="RSP"
           order="7" oracleDatatype="number" width="22" precision="7"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CLR3" oracleDatatype="number" columnOrder="110"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Clearance8">
          <xmlSettings xmlTag="CLEARANCE8"/>
          <dataDescriptor expression="CLEARANCE" descriptiveExpression="CLR"
           order="8" oracleDatatype="number" width="22" precision="7"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="DIR3" datatype="vchar2" columnOrder="111" width="30"
         defaultWidth="100000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Dir3">
          <dataDescriptor expression="DIRECTION" descriptiveExpression="DIR"
           order="9" width="30"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="KM3" oracleDatatype="number" columnOrder="112"
         width="22" defaultWidth="60000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Km3">
          <dataDescriptor expression="KM" descriptiveExpression="KM"
           order="10" oracleDatatype="number" width="22" scale="2"
           precision="4"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="LANE3" datatype="vchar2" columnOrder="113"
         width="4000" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Lane3">
          <dataDescriptor expression="LANE" descriptiveExpression="LANE"
           order="11" width="4000"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="NATURE3" oracleDatatype="number" columnOrder="114"
         width="22" defaultWidth="40000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Nature3">
          <dataDescriptor expression="NATURE" descriptiveExpression="NATURE"
           order="12" oracleDatatype="number" width="22" precision="2"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="LTM_ID3" datatype="vchar2" columnOrder="115"
         width="50" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Ltm Id3">
          <dataDescriptor expression="LTM_ID" descriptiveExpression="LTM_ID"
           order="14" width="50"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="REMARKS3" datatype="vchar2" columnOrder="116"
         width="2000" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Remarks3">
          <dataDescriptor expression="REMARKS" descriptiveExpression="REMARKS"
           order="15" width="2000"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="DIR_ID3" oracleDatatype="number" columnOrder="117"
         width="22" defaultWidth="30000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Dir Id3">
          <dataDescriptor expression="DIR_ID" descriptiveExpression="DIR_ID"
           order="16" oracleDatatype="number" width="22" precision="1"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="IR_TYPE_DESC3" datatype="vchar2" columnOrder="118"
         width="50" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Ir Type Desc3">
          <dataDescriptor expression="IR_TYPE_DESC"
           descriptiveExpression="IR_TYPE_DESC" order="13" width="50"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <formula name="CF_TOT_GT3" source="cf_tot_gt3formula"
         datatype="number" width="20" precision="10" defaultWidth="120000"
         defaultHeight="10000" columnFlags="16" defaultLabel="Cf Tot Gt3"
         breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_TOT_LT3" source="cf_tot_lt3formula"
         datatype="number" width="20" precision="10" defaultWidth="120000"
         defaultHeight="10000" columnFlags="16" defaultLabel="Cf Tot Lt3"
         breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_RSP_GT3" source="cf_rsp_gt3formula"
         datatype="number" width="20" precision="10" defaultWidth="120000"
         defaultHeight="10000" columnFlags="16" defaultLabel="Cf Rsp Gt3"
         breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_RSP_LT3" source="cf_rsp_lt3formula"
         datatype="number" width="20" precision="10" defaultWidth="120000"
         defaultHeight="10000" columnFlags="16" defaultLabel="Cf Rsp Lt3"
         breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_ACCIDENT3" source="cf_accident3formula"
         datatype="number" width="20" precision="10" defaultWidth="120000"
         defaultHeight="10000" columnFlags="16" defaultLabel="Cf Accident3"
         breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_BKDN3" source="cf_bkdn3formula" datatype="number"
         width="20" precision="10" defaultWidth="120000" defaultHeight="10000"
         columnFlags="16" defaultLabel="Cf Bkdn3" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
      </group>
    </dataSource>
    <dataSource name="Q_5">
      <select>
      <![CDATA[SELECT 
DATE_TIME,
decode(EWAY_NAME,'TUN','CTE TUNNEL',EWAY_NAME) EWAY_NAME, 
IR_ID,
DECODE(CALLED,NULL,'-',TO_CHAR(CALLED,'DD/MM/YYYY HH24:MI'))  CALLED,
DECODE(ARRIVED,NULL,'-',TO_CHAR(ARRIVED,'DD/MM/YYYY HH24:MI'))  ARRIVED,
DECODE(CLEARED,NULL,'-',TO_CHAR(CLEARED,'DD/MM/YYYY HH24:MI'))  CLEARED,
RESPONSE RSP,
CLEARANCE CLR,
DIRECTION DIR,
KM,
LANE, NATURE, IR_TYPE_DESC, 
--DECODE(NATURE,0,'ACCIDENT',3,'BREAKDOWN','OTHERS') NATURE, 
LTM_ID,
REMARKS, DIR_ID    

FROM  EMAS_LTM_RESP 
WHERE  EWAY_NAME = :CorridorName AND DIR_ID = :DIRECTION    AND        
DATE_TIME >= :STARTDATE AND DATE_TIME < :ENDDATE + 1  AND   
(KM > :STARTPOINT5 AND KM <= :ENDPOINT5)
--AND RESPONSE <= :RESPONSE5
AND CLEARANCE <= :CLEARANCE5      
AND CLEARANCE > 0
 ORDER BY DATE_TIME ]]>
      </select>
      <displayInfo x="7.09375" y="3.44824" width="0.69995" height="0.19995"/>
      <group name="G_DATE_TIME4">
        <displayInfo x="6.70715" y="3.91870" width="1.41089" height="3.67773"
        />
        <dataItem name="DATE_TIME4" datatype="date" oracleDatatype="date"
         columnOrder="125" width="9" defaultWidth="90000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Date Time4">
          <dataDescriptor expression="DATE_TIME"
           descriptiveExpression="DATE_TIME" order="1" oracleDatatype="date"
           width="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="EWAY_NAME4" datatype="vchar2" columnOrder="126"
         width="50" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Eway Name4">
          <dataDescriptor
           expression="decode ( EWAY_NAME , &apos;TUN&apos; , &apos;CTE TUNNEL&apos; , EWAY_NAME )"
           descriptiveExpression="EWAY_NAME" order="2" width="50"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="IR_ID4" oracleDatatype="number" columnOrder="127"
         width="22" defaultWidth="110000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Ir Id4">
          <dataDescriptor expression="IR_ID" descriptiveExpression="IR_ID"
           order="3" oracleDatatype="number" width="22" precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CALLED4" datatype="vchar2" columnOrder="128"
         width="16" defaultWidth="90000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Called4">
          <dataDescriptor
           expression="DECODE ( CALLED , NULL , &apos;-&apos; , TO_CHAR ( CALLED , &apos;DD/MM/YYYY HH24:MI&apos; ) )"
           descriptiveExpression="CALLED" order="4" width="16"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="ARRIVED4" datatype="vchar2" columnOrder="129"
         width="16" defaultWidth="90000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Arrived4">
          <dataDescriptor
           expression="DECODE ( ARRIVED , NULL , &apos;-&apos; , TO_CHAR ( ARRIVED , &apos;DD/MM/YYYY HH24:MI&apos; ) )"
           descriptiveExpression="ARRIVED" order="5" width="16"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CLEARED4" datatype="vchar2" columnOrder="130"
         width="16" defaultWidth="90000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Cleared4">
          <dataDescriptor
           expression="DECODE ( CLEARED , NULL , &apos;-&apos; , TO_CHAR ( CLEARED , &apos;DD/MM/YYYY HH24:MI&apos; ) )"
           descriptiveExpression="CLEARED" order="6" width="16"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="RSP4" oracleDatatype="number" columnOrder="131"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Response9">
          <xmlSettings xmlTag="RESPONSE9"/>
          <dataDescriptor expression="RESPONSE" descriptiveExpression="RSP"
           order="7" oracleDatatype="number" width="22" precision="7"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CLR4" oracleDatatype="number" columnOrder="132"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Clearance9">
          <xmlSettings xmlTag="CLEARANCE9"/>
          <dataDescriptor expression="CLEARANCE" descriptiveExpression="CLR"
           order="8" oracleDatatype="number" width="22" precision="7"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="DIR4" datatype="vchar2" columnOrder="133" width="30"
         defaultWidth="100000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Dir4">
          <dataDescriptor expression="DIRECTION" descriptiveExpression="DIR"
           order="9" width="30"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="KM4" oracleDatatype="number" columnOrder="134"
         width="22" defaultWidth="60000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Km4">
          <dataDescriptor expression="KM" descriptiveExpression="KM"
           order="10" oracleDatatype="number" width="22" scale="2"
           precision="4"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="LANE4" datatype="vchar2" columnOrder="135"
         width="4000" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Lane4">
          <dataDescriptor expression="LANE" descriptiveExpression="LANE"
           order="11" width="4000"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="NATURE4" oracleDatatype="number" columnOrder="136"
         width="22" defaultWidth="40000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Nature4">
          <dataDescriptor expression="NATURE" descriptiveExpression="NATURE"
           order="12" oracleDatatype="number" width="22" precision="2"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="LTM_ID4" datatype="vchar2" columnOrder="137"
         width="50" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Ltm Id4">
          <dataDescriptor expression="LTM_ID" descriptiveExpression="LTM_ID"
           order="14" width="50"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="REMARKS4" datatype="vchar2" columnOrder="138"
         width="2000" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Remarks4">
          <dataDescriptor expression="REMARKS" descriptiveExpression="REMARKS"
           order="15" width="2000"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="DIR_ID4" oracleDatatype="number" columnOrder="139"
         width="22" defaultWidth="30000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Dir Id4">
          <dataDescriptor expression="DIR_ID" descriptiveExpression="DIR_ID"
           order="16" oracleDatatype="number" width="22" precision="1"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="IR_TYPE_DESC4" datatype="vchar2" columnOrder="140"
         width="50" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Ir Type Desc4">
          <dataDescriptor expression="IR_TYPE_DESC"
           descriptiveExpression="IR_TYPE_DESC" order="13" width="50"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <formula name="CF_TOT_GT4" source="cf_tot_gt4formula"
         datatype="number" width="20" precision="10" defaultWidth="120000"
         defaultHeight="10000" columnFlags="16" defaultLabel="Cf Tot Gt4"
         breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_TOT_LT4" source="cf_tot_lt4formula"
         datatype="number" width="20" precision="10" defaultWidth="120000"
         defaultHeight="10000" columnFlags="16" defaultLabel="Cf Tot Lt4"
         breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_RSP_GT4" source="cf_rsp_gt4formula"
         datatype="number" width="20" precision="10" defaultWidth="120000"
         defaultHeight="10000" columnFlags="16" defaultLabel="Cf Rsp Gt4"
         breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_RSP_LT4" source="cf_rsp_lt4formula"
         datatype="number" width="20" precision="10" defaultWidth="120000"
         defaultHeight="10000" columnFlags="16" defaultLabel="Cf Rsp Lt4"
         breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_ACCIDENT4" source="cf_accident4formula"
         datatype="number" width="20" precision="10" defaultWidth="120000"
         defaultHeight="10000" columnFlags="16" defaultLabel="Cf Accident4"
         breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_BKDN4" source="cf_bkdn4formula" datatype="number"
         width="20" precision="10" defaultWidth="120000" defaultHeight="10000"
         columnFlags="16" defaultLabel="Cf Bkdn4" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
      </group>
    </dataSource>
    <placeholder name="CP_LT_PERCENT" datatype="number" width="20"
     precision="10" defaultWidth="120000" defaultHeight="10000"
     columnFlags="48" defaultLabel="Cp Lt Percent">
      <displayInfo x="0.53125" y="0.96887" width="1.26038" height="0.19995"/>
    </placeholder>
    <placeholder name="CP_GT_PERCENT" datatype="number" width="20"
     precision="10" defaultWidth="120000" defaultHeight="10000"
     columnFlags="48" defaultLabel="Cp Gt Percent">
      <displayInfo x="0.54163" y="0.73962" width="1.26050" height="0.19995"/>
    </placeholder>
    <summary name="CS_RSP_LT" source="CF_RSP_LT" function="sum" width="20"
     precision="10" reset="report" compute="report" defaultWidth="120000"
     defaultHeight="10000" columnFlags="40" defaultLabel="Cs Rsp Lt">
      <displayInfo x="0.54163" y="1.41675" width="1.23962" height="0.19995"/>
    </summary>
    <placeholder name="CP_OTHER" datatype="number" width="20" precision="10"
     defaultWidth="120000" defaultHeight="10000" columnFlags="48"
     defaultLabel="Cp Other">
      <displayInfo x="0.54163" y="3.04175" width="1.25000" height="0.19995"/>
    </placeholder>
    <summary name="CS_TOTAL_CASE" source="RSP" function="count" width="20"
     precision="10" reset="report" compute="report" defaultWidth="120000"
     defaultHeight="10000" columnFlags="40" defaultLabel="Cs Total Case">
      <displayInfo x="0.54175" y="0.05200" width="1.25000" height="0.19995"/>
    </summary>
    <summary name="CS_RSP_GT" source="CF_RSP_GT" function="sum" width="20"
     precision="10" reset="report" compute="report" defaultWidth="120000"
     defaultHeight="10000" columnFlags="40" defaultLabel="Cs Rsp Gt">
      <displayInfo x="0.54175" y="1.18750" width="1.26038" height="0.19995"/>
    </summary>
    <summary name="CS_BKDN" source="CF_BKDN" function="sum" width="20"
     precision="10" reset="report" compute="report" defaultWidth="120000"
     defaultHeight="10000" columnFlags="40" defaultLabel="Cs Bkdn">
      <displayInfo x="0.54175" y="2.81262" width="1.23950" height="0.19995"/>
    </summary>
    <summary name="CS_RSP_AVG" source="RSP" function="average" width="20"
     precision="10" reset="report" compute="report" defaultWidth="120000"
     defaultHeight="10000" columnFlags="40" defaultLabel="Cs Rsp Avg">
      <displayInfo x="0.55200" y="2.12512" width="1.23962" height="0.19995"/>
    </summary>
    <summary name="CS_ACCIDENT" source="CF_ACCIDENT" function="sum" width="20"
     precision="10" reset="report" compute="report" defaultWidth="120000"
     defaultHeight="10000" columnFlags="40" defaultLabel="Cs Accident">
      <displayInfo x="0.55200" y="2.58337" width="1.21887" height="0.19995"/>
    </summary>
    <summary name="CS_TOT_LT" source="CF_TOT_LT" function="sum" width="20"
     precision="10" reset="report" compute="report" defaultWidth="120000"
     defaultHeight="10000" columnFlags="40" defaultLabel="Cs Tot Lt">
      <displayInfo x="0.55212" y="0.51038" width="1.25000" height="0.19995"/>
    </summary>
    <placeholder name="CP_GT_MEAN" datatype="number" width="20" precision="10"
     defaultWidth="120000" defaultHeight="10000" columnFlags="48"
     defaultLabel="Cp Gt Mean">
      <displayInfo x="0.55212" y="1.64575" width="1.22913" height="0.19995"/>
    </placeholder>
    <placeholder name="CP_LT_MEAN" datatype="number" width="20" precision="10"
     defaultWidth="120000" defaultHeight="10000" columnFlags="48"
     defaultLabel="Cp Lt Mean">
      <displayInfo x="0.55212" y="1.88538" width="1.21875" height="0.19995"/>
    </placeholder>
    <summary name="CS_RSP_MAX" source="RSP" function="maximum" width="20"
     precision="10" reset="report" compute="report" defaultWidth="120000"
     defaultHeight="10000" columnFlags="40" defaultLabel="Cs Rsp Max">
      <displayInfo x="0.55212" y="2.35425" width="1.21875" height="0.19995"/>
    </summary>
    <summary name="CS_TOT_GT" source="CF_TOT_GT" function="sum" width="20"
     precision="10" reset="report" compute="report" defaultWidth="120000"
     defaultHeight="10000" columnFlags="40" defaultLabel="Cs Tot Gt">
      <displayInfo x="0.56250" y="0.28125" width="1.22913" height="0.19995"/>
    </summary>
    <formula name="CALCULATION" source="cf_gt_percentformula"
     datatype="number" width="20" precision="10" defaultWidth="120000"
     defaultHeight="10000" columnFlags="48" defaultLabel="Calculation"
     breakOrder="none">
      <displayInfo x="1.18787" y="3.68774" width="1.26025" height="0.19995"/>
    </formula>
    <summary name="CS_TOT_GT1" source="CF_TOT_GT1" function="sum" width="20"
     precision="10" reset="report" compute="report" defaultWidth="120000"
     defaultHeight="10000" columnFlags="40" defaultLabel="Cs Tot Gt1">
      <displayInfo x="2.03125" y="0.27075" width="1.28125" height="0.19995"/>
    </summary>
    <summary name="CS_TOT_LT1" source="CF_TOT_LT1" function="sum" width="20"
     precision="10" reset="report" compute="report" defaultWidth="120000"
     defaultHeight="10000" columnFlags="40" defaultLabel="Cs Tot Lt1">
      <displayInfo x="2.03125" y="0.50000" width="1.27087" height="0.19995"/>
    </summary>
    <summary name="CS_RSP_LT1" source="CF_RSP_LT1" function="sum" width="20"
     precision="10" reset="report" compute="report" defaultWidth="120000"
     defaultHeight="10000" columnFlags="40" defaultLabel="Cs Rsp Lt1">
      <displayInfo x="2.03125" y="1.41675" width="1.23962" height="0.19995"/>
    </summary>
    <placeholder name="CP_GT_MEAN1" datatype="number" width="20"
     precision="10" defaultWidth="120000" defaultHeight="10000"
     columnFlags="48" defaultLabel="Cp Gt Mean1">
      <displayInfo x="2.03125" y="1.64575" width="1.21875" height="0.19995"/>
    </placeholder>
    <placeholder name="CP_LT_MEAN1" datatype="number" width="20"
     precision="10" defaultWidth="120000" defaultHeight="10000"
     columnFlags="48" defaultLabel="Cp Lt Mean1">
      <displayInfo x="2.03125" y="1.88538" width="1.21875" height="0.19995"/>
    </placeholder>
    <summary name="CS_RSP_AVG1" source="RSP1" function="average" width="20"
     precision="10" reset="report" compute="report" defaultWidth="120000"
     defaultHeight="10000" columnFlags="40" defaultLabel="Cs Rsp Avg1">
      <displayInfo x="2.03125" y="2.12500" width="1.22913" height="0.19995"/>
    </summary>
    <placeholder name="CP_GT_PERCENT1" datatype="number" width="20"
     precision="10" defaultWidth="120000" defaultHeight="10000"
     columnFlags="48" defaultLabel="Cp Gt Percent1">
      <displayInfo x="2.04163" y="0.72913" width="1.25000" height="0.19995"/>
    </placeholder>
    <summary name="CS_RSP_GT1" source="CF_RSP_GT1" function="sum" width="20"
     precision="10" reset="report" compute="report" defaultWidth="120000"
     defaultHeight="10000" columnFlags="40" defaultLabel="Cs Rsp Gt1">
      <displayInfo x="2.04163" y="1.18738" width="1.25000" height="0.19995"/>
    </summary>
    <summary name="CS_RSP_MAX1" source="RSP1" function="maximum" width="20"
     precision="10" reset="report" compute="report" defaultWidth="120000"
     defaultHeight="10000" columnFlags="40" defaultLabel="Cs Rsp Max1">
      <displayInfo x="2.04163" y="2.35425" width="1.22925" height="0.19995"/>
    </summary>
    <summary name="CS_ACCIDENT1" source="CF_ACCIDENT1" function="sum"
     width="20" precision="10" reset="report" compute="report"
     defaultWidth="120000" defaultHeight="10000" columnFlags="40"
     defaultLabel="Cs Accident1">
      <displayInfo x="2.04163" y="2.58337" width="1.22925" height="0.19995"/>
    </summary>
    <summary name="CS_BKDN1" source="CF_BKDN1" function="sum" width="20"
     precision="10" reset="report" compute="report" defaultWidth="120000"
     defaultHeight="10000" columnFlags="40" defaultLabel="Cs Bkdn1">
      <displayInfo x="2.04163" y="2.81262" width="1.21875" height="0.19995"/>
    </summary>
    <summary name="CS_TOTAL_CASE1" source="RSP1" function="count" width="20"
     precision="10" reset="report" compute="report" defaultWidth="120000"
     defaultHeight="10000" columnFlags="40" defaultLabel="Cs Total Case1">
      <displayInfo x="2.04175" y="0.04163" width="1.29163" height="0.19995"/>
    </summary>
    <placeholder name="CP_LT_PERCENT1" datatype="number" width="20"
     precision="10" defaultWidth="120000" defaultHeight="10000"
     columnFlags="48" defaultLabel="Cp Lt Percent1">
      <displayInfo x="2.04175" y="0.95837" width="1.24988" height="0.19995"/>
    </placeholder>
    <placeholder name="CP_OTHER1" datatype="number" width="20" precision="10"
     defaultWidth="120000" defaultHeight="10000" columnFlags="48"
     defaultLabel="Cp Other1">
      <displayInfo x="2.04175" y="3.04175" width="1.21863" height="0.19995"/>
    </placeholder>
    <formula name="CF_DIRDESC" source="cf_dirdescformula" datatype="character"
     width="250" precision="10" defaultWidth="100000" defaultHeight="10000"
     columnFlags="48" defaultLabel="Cf Dirdesc" breakOrder="none">
      <displayInfo x="2.80212" y="3.68750" width="1.22913" height="0.19995"/>
    </formula>
    <summary name="CS_TOTAL_CASE2" source="RSP2" function="count" width="20"
     precision="10" reset="report" compute="report" defaultWidth="120000"
     defaultHeight="10000" columnFlags="40" defaultLabel="Cs Total Case2">
      <displayInfo x="3.58325" y="0.05200" width="1.39587" height="0.19995"/>
    </summary>
    <summary name="CS_TOT_GT2" source="CF_TOT_GT2" function="sum" width="20"
     precision="10" reset="report" compute="report" defaultWidth="120000"
     defaultHeight="10000" columnFlags="40" defaultLabel="Cs Tot Gt2">
      <displayInfo x="3.59375" y="0.28113" width="1.39587" height="0.19995"/>
    </summary>
    <placeholder name="CP_GT_PERCENT2" datatype="number" width="20"
     precision="10" defaultWidth="120000" defaultHeight="10000"
     columnFlags="48" defaultLabel="Cp Gt Percent2">
      <displayInfo x="3.59375" y="0.73962" width="1.37500" height="0.19995"/>
    </placeholder>
    <placeholder name="CP_LT_PERCENT2" datatype="number" width="20"
     precision="10" defaultWidth="120000" defaultHeight="10000"
     columnFlags="48" defaultLabel="Cp Lt Percent2">
      <displayInfo x="3.59375" y="0.96875" width="1.36462" height="0.19995"/>
    </placeholder>
    <summary name="CS_RSP_GT2" source="CF_RSP_GT2" function="sum" width="20"
     precision="10" reset="report" compute="report" defaultWidth="120000"
     defaultHeight="10000" columnFlags="40" defaultLabel="Cs Rsp Gt2">
      <displayInfo x="3.59375" y="1.19788" width="1.35413" height="0.19995"/>
    </summary>
    <summary name="CS_RSP_LT2" source="CF_RSP_LT2" function="sum" width="20"
     precision="10" reset="report" compute="report" defaultWidth="120000"
     defaultHeight="10000" columnFlags="40" defaultLabel="Cs Rsp Lt2">
      <displayInfo x="3.59375" y="1.42712" width="1.34375" height="0.19995"/>
    </summary>
    <summary name="CS_TOT_LT2" source="CF_TOT_LT2" function="sum" width="20"
     precision="10" reset="report" compute="report" defaultWidth="120000"
     defaultHeight="10000" columnFlags="40" defaultLabel="Cs Tot Lt2">
      <displayInfo x="3.59387" y="0.51050" width="1.38525" height="0.19995"/>
    </summary>
    <summary name="CS_ACCIDENT2" source="CF_ACCIDENT2" function="sum"
     width="20" precision="10" reset="report" compute="report"
     defaultWidth="120000" defaultHeight="10000" columnFlags="40"
     defaultLabel="Cs Accident2">
      <displayInfo x="3.60413" y="2.59387" width="1.32300" height="0.19995"/>
    </summary>
    <summary name="CS_BKDN2" source="CF_BKDN2" function="sum" width="20"
     precision="10" reset="report" compute="report" defaultWidth="120000"
     defaultHeight="10000" columnFlags="40" defaultLabel="Cs Bkdn2">
      <displayInfo x="3.60413" y="2.82300" width="1.33337" height="0.19995"/>
    </summary>
    <placeholder name="CP_OTHER2" datatype="number" width="20" precision="10"
     defaultWidth="120000" defaultHeight="10000" columnFlags="48"
     defaultLabel="Cp Other2">
      <displayInfo x="3.60413" y="3.05212" width="1.33337" height="0.19995"/>
    </placeholder>
    <placeholder name="CP_GT_MEAN2" datatype="number" width="20"
     precision="10" defaultWidth="120000" defaultHeight="10000"
     columnFlags="48" defaultLabel="Cp Gt Mean2">
      <displayInfo x="3.60425" y="1.65613" width="1.32288" height="0.19995"/>
    </placeholder>
    <summary name="CS_RSP_AVG2" source="RSP2" function="average" width="20"
     precision="10" reset="report" compute="report" defaultWidth="120000"
     defaultHeight="10000" columnFlags="40" defaultLabel="Cs Rsp Avg2">
      <displayInfo x="3.60425" y="2.13550" width="1.32288" height="0.19995"/>
    </summary>
    <summary name="CS_RSP_MAX2" source="RSP2" function="maximum" width="20"
     precision="10" reset="report" compute="report" defaultWidth="120000"
     defaultHeight="10000" columnFlags="40" defaultLabel="Cs Rsp Max2">
      <displayInfo x="3.60425" y="2.36475" width="1.31238" height="0.19995"/>
    </summary>
    <placeholder name="CP_LT_MEAN2" datatype="number" width="20"
     precision="10" defaultWidth="120000" defaultHeight="10000"
     columnFlags="48" defaultLabel="Cp Lt Mean2">
      <displayInfo x="3.61462" y="1.89587" width="1.31250" height="0.19995"/>
    </placeholder>
    <summary name="CS_TOT_GT3" source="CF_TOT_GT3" function="sum" width="20"
     precision="10" reset="report" compute="report" defaultWidth="120000"
     defaultHeight="10000" columnFlags="40" defaultLabel="Cs Tot Gt3">
      <displayInfo x="5.19788" y="0.27087" width="1.33337" height="0.19995"/>
    </summary>
    <summary name="CS_TOTAL_CASE3" source="RSP3" function="count" width="20"
     precision="10" reset="report" compute="report" defaultWidth="120000"
     defaultHeight="10000" columnFlags="40" defaultLabel="Cs Total Case3">
      <displayInfo x="5.19800" y="0.04163" width="1.33337" height="0.19995"/>
    </summary>
    <summary name="CS_TOT_LT3" source="CF_TOT_LT3" function="sum" width="20"
     precision="10" reset="report" compute="report" defaultWidth="120000"
     defaultHeight="10000" columnFlags="40" defaultLabel="Cs Tot Lt3">
      <displayInfo x="5.20825" y="0.50000" width="1.33337" height="0.19995"/>
    </summary>
    <placeholder name="CP_GT_PERCENT3" datatype="number" width="20"
     precision="10" defaultWidth="120000" defaultHeight="10000"
     columnFlags="48" defaultLabel="Cp Gt Percent3">
      <displayInfo x="5.20825" y="0.72913" width="1.32300" height="0.19995"/>
    </placeholder>
    <summary name="CS_RSP_GT3" source="CF_RSP_GT3" function="sum" width="20"
     precision="10" reset="report" compute="report" defaultWidth="120000"
     defaultHeight="10000" columnFlags="40" defaultLabel="Cs Rsp Gt3">
      <displayInfo x="5.20825" y="1.18750" width="1.30212" height="0.19995"/>
    </summary>
    <placeholder name="CP_LT_PERCENT3" datatype="number" width="20"
     precision="10" defaultWidth="120000" defaultHeight="10000"
     columnFlags="48" defaultLabel="Cp Lt Percent3">
      <displayInfo x="5.20837" y="0.95837" width="1.31250" height="0.19995"/>
    </placeholder>
    <summary name="CS_RSP_AVG3" source="RSP3" function="average" width="20"
     precision="10" reset="report" compute="report" defaultWidth="120000"
     defaultHeight="10000" columnFlags="40" defaultLabel="Cs Rsp Avg3">
      <displayInfo x="5.22913" y="2.12512" width="1.29175" height="0.19995"/>
    </summary>
    <summary name="CS_RSP_MAX3" source="RSP3" function="maximum" width="20"
     precision="10" reset="report" compute="report" defaultWidth="120000"
     defaultHeight="10000" columnFlags="40" defaultLabel="Cs Rsp Max3">
      <displayInfo x="5.22913" y="2.35425" width="1.30212" height="0.19995"/>
    </summary>
    <summary name="CS_ACCIDENT3" source="CF_ACCIDENT3" function="sum"
     width="20" precision="10" reset="report" compute="report"
     defaultWidth="120000" defaultHeight="10000" columnFlags="40"
     defaultLabel="Cs Accident3">
      <displayInfo x="5.22913" y="2.58337" width="1.30212" height="0.19995"/>
    </summary>
    <placeholder name="CP_OTHER3" datatype="number" width="20" precision="10"
     defaultWidth="120000" defaultHeight="10000" columnFlags="48"
     defaultLabel="Cp Other3">
      <displayInfo x="5.22913" y="3.04175" width="1.32300" height="0.19995"/>
    </placeholder>
    <summary name="CS_RSP_LT3" source="CF_RSP_LT3" function="sum" width="20"
     precision="10" reset="report" compute="report" defaultWidth="120000"
     defaultHeight="10000" columnFlags="40" defaultLabel="Cs Rsp Lt3">
      <displayInfo x="5.22925" y="1.41663" width="1.28113" height="0.19995"/>
    </summary>
    <placeholder name="CP_GT_MEAN3" datatype="number" width="20"
     precision="10" defaultWidth="120000" defaultHeight="10000"
     columnFlags="48" defaultLabel="Cp Gt Mean3">
      <displayInfo x="5.22925" y="1.64587" width="1.27075" height="0.19995"/>
    </placeholder>
    <placeholder name="CP_LT_MEAN3" datatype="number" width="20"
     precision="10" defaultWidth="120000" defaultHeight="10000"
     columnFlags="48" defaultLabel="Cp Lt Mean3">
      <displayInfo x="5.22925" y="1.88550" width="1.27075" height="0.19995"/>
    </placeholder>
    <summary name="CS_BKDN3" source="CF_BKDN3" function="sum" width="20"
     precision="10" reset="report" compute="report" defaultWidth="120000"
     defaultHeight="10000" columnFlags="40" defaultLabel="Cs Bkdn3">
      <displayInfo x="5.22925" y="2.81262" width="1.31238" height="0.19995"/>
    </summary>
    <summary name="CS_TOTAL_CASE4" source="RSP4" function="count" width="20"
     precision="10" reset="report" compute="report" defaultWidth="120000"
     defaultHeight="10000" columnFlags="40" defaultLabel="Cs Total Case4">
      <displayInfo x="6.78125" y="0.05212" width="1.40625" height="0.19995"/>
    </summary>
    <summary name="CS_TOT_GT4" source="CF_TOT_GT4" function="sum" width="20"
     precision="10" reset="report" compute="report" defaultWidth="120000"
     defaultHeight="10000" columnFlags="40" defaultLabel="Cs Tot Gt4">
      <displayInfo x="6.79175" y="0.28125" width="1.39575" height="0.19995"/>
    </summary>
    <summary name="CS_TOT_LT4" source="CF_TOT_LT4" function="sum" width="20"
     precision="10" reset="report" compute="report" defaultWidth="120000"
     defaultHeight="10000" columnFlags="40" defaultLabel="Cs Tot Lt4">
      <displayInfo x="6.80200" y="0.51050" width="1.36462" height="0.19995"/>
    </summary>
    <placeholder name="CP_GT_PERCENT4" datatype="number" width="20"
     precision="10" defaultWidth="120000" defaultHeight="10000"
     columnFlags="48" defaultLabel="Cp Gt Percent4">
      <displayInfo x="6.80200" y="0.73962" width="1.36462" height="0.19995"/>
    </placeholder>
    <summary name="CS_RSP_GT4" source="CF_RSP_GT4" function="sum" width="20"
     precision="10" reset="report" compute="report" defaultWidth="120000"
     defaultHeight="10000" columnFlags="40" defaultLabel="Cs Rsp Gt4">
      <displayInfo x="6.80200" y="1.19800" width="1.35425" height="0.19995"/>
    </summary>
    <placeholder name="CP_GT_MEAN4" datatype="number" width="20"
     precision="10" defaultWidth="120000" defaultHeight="10000"
     columnFlags="48" defaultLabel="Cp Gt Mean4">
      <displayInfo x="6.80200" y="1.65625" width="1.33337" height="0.19995"/>
    </placeholder>
    <placeholder name="CP_LT_MEAN4" datatype="number" width="20"
     precision="10" defaultWidth="120000" defaultHeight="10000"
     columnFlags="48" defaultLabel="Cp Lt Mean4">
      <displayInfo x="6.80200" y="1.89575" width="1.32300" height="0.19995"/>
    </placeholder>
    <placeholder name="CP_LT_PERCENT4" datatype="number" width="20"
     precision="10" defaultWidth="120000" defaultHeight="10000"
     columnFlags="48" defaultLabel="Cp Lt Percent4">
      <displayInfo x="6.80212" y="0.96875" width="1.36450" height="0.19995"/>
    </placeholder>
    <summary name="CS_RSP_LT4" source="CF_RSP_LT4" function="sum" width="20"
     precision="10" reset="report" compute="report" defaultWidth="120000"
     defaultHeight="10000" columnFlags="40" defaultLabel="Cs Rsp Lt4">
      <displayInfo x="6.80212" y="1.42712" width="1.34375" height="0.19995"/>
    </summary>
    <summary name="CS_RSP_AVG4" source="RSP4" function="average" width="20"
     precision="10" reset="report" compute="report" defaultWidth="120000"
     defaultHeight="10000" columnFlags="40" defaultLabel="Cs Rsp Avg4">
      <displayInfo x="6.80212" y="2.13550" width="1.33325" height="0.19995"/>
    </summary>
    <summary name="CS_RSP_MAX4" source="RSP4" function="maximum" width="20"
     precision="10" reset="report" compute="report" defaultWidth="120000"
     defaultHeight="10000" columnFlags="40" defaultLabel="Cs Rsp Max4">
      <displayInfo x="6.81250" y="2.36475" width="1.33337" height="0.19995"/>
    </summary>
    <summary name="CS_ACCIDENT4" source="CF_ACCIDENT4" function="sum"
     width="20" precision="10" reset="report" compute="report"
     defaultWidth="120000" defaultHeight="10000" columnFlags="40"
     defaultLabel="Cs Accident4">
      <displayInfo x="6.81250" y="2.59387" width="1.32288" height="0.19995"/>
    </summary>
    <summary name="CS_BKDN4" source="CF_BKDN4" function="sum" width="20"
     precision="10" reset="report" compute="report" defaultWidth="120000"
     defaultHeight="10000" columnFlags="40" defaultLabel="Cs Bkdn4">
      <displayInfo x="6.82288" y="2.82300" width="1.31250" height="0.19995"/>
    </summary>
    <placeholder name="CP_OTHER4" datatype="number" width="20" precision="10"
     defaultWidth="120000" defaultHeight="10000" columnFlags="48"
     defaultLabel="Cp Other4">
      <displayInfo x="6.83337" y="3.05212" width="1.29163" height="0.19995"/>
    </placeholder>
    <formula name="CF_roadname" source="cf_roadnameformula"
     datatype="character" width="50" precision="10" defaultWidth="100000"
     defaultHeight="10000" columnFlags="48" defaultLabel="Cf Roadname"
     breakOrder="none">
      <displayInfo x="8.43750" y="0.08337" width="0.88538" height="0.19995"/>
    </formula>
  </data>
  <programUnits>
    <function name="cf_tot_gtformula" returnType="number">
      <textSource>
      <![CDATA[function CF_TOT_GTFormula return Number is
begin
  IF :RSP > :RESPONSE1 THEN 
  	RETURN (1);
  ELSE
  	RETURN (0);
  END IF;
end;]]>
      </textSource>
    </function>
    <function name="cf_tot_gt1formula" returnType="number">
      <textSource>
      <![CDATA[function CF_TOT_GT1Formula return Number is
begin
  IF :RSP1 > :RESPONSE2 THEN 
  	RETURN (1);
  ELSE
  	RETURN (0);
  END IF;
end;]]>
      </textSource>
    </function>
    <function name="cf_tot_gt2formula" returnType="number">
      <textSource>
      <![CDATA[function CF_TOT_GT2Formula return Number is
begin
  IF :RSP2 > :RESPONSE3 THEN 
  	RETURN (1);
  ELSE
  	RETURN (0);
  END IF;
end;]]>
      </textSource>
    </function>
    <function name="cf_tot_gt3formula" returnType="number">
      <textSource>
      <![CDATA[function CF_TOT_GT3Formula return Number is
begin
  IF :RSP3 > :RESPONSE4 THEN 
  	RETURN (1);
  ELSE
  	RETURN (0);
  END IF;
end;]]>
      </textSource>
    </function>
    <function name="cf_tot_gt4formula" returnType="number">
      <textSource>
      <![CDATA[function CF_TOT_GT4Formula return Number is
begin
  IF :RSP4 > :RESPONSE5 THEN 
  	RETURN (1);
  ELSE
  	RETURN (0);
  END IF;
end;]]>
      </textSource>
    </function>
    <function name="cf_tot_ltformula" returnType="number">
      <textSource>
      <![CDATA[function CF_TOT_LTFormula return Number is
begin
  IF :RSP <= :RESPONSE1 THEN 
  	RETURN (1);
  ELSE
  	RETURN (0);
  END IF;
end;]]>
      </textSource>
    </function>
    <function name="cf_tot_lt1formula" returnType="number">
      <textSource>
      <![CDATA[function CF_TOT_LT1Formula return Number is
begin
  IF :RSP1 <= :RESPONSE2 THEN 
  	RETURN (1);
  ELSE
  	RETURN (0);
  END IF;
end;]]>
      </textSource>
    </function>
    <function name="cf_tot_lt2formula" returnType="number">
      <textSource>
      <![CDATA[function CF_TOT_LT2Formula return Number is
begin
  IF :RSP2 <= :RESPONSE3 THEN 
  	RETURN (1);
  ELSE
  	RETURN (0);
  END IF; 
end;]]>
      </textSource>
    </function>
    <function name="cf_tot_lt3formula" returnType="number">
      <textSource>
      <![CDATA[function CF_TOT_LT3Formula return Number is
begin
  IF :RSP3 <= :RESPONSE4 THEN 
  	RETURN (1);
  ELSE
  	RETURN (0);
  END IF;
end;]]>
      </textSource>
    </function>
    <function name="cf_tot_lt4formula" returnType="number">
      <textSource>
      <![CDATA[function CF_TOT_LT4Formula return Number is
begin
  IF :RSP4 <= :RESPONSE5 THEN 
  	RETURN (1);
  ELSE
  	RETURN (0);
  END IF;
end;]]>
      </textSource>
    </function>
    <function name="cf_gt_percentformula" returnType="number">
      <textSource>
      <![CDATA[function CF_GT_PERCENTFormula return Number is
begin 
	IF (:CS_TOTAL_CASE > 0) THEN 
		:CP_GT_PERCENT := (:CS_TOT_GT / :CS_TOTAL_CASE)*100;  
		:CP_LT_PERCENT := (:CS_TOT_LT / :CS_TOTAL_CASE)*100; 
	ELSE
		:CP_GT_PERCENT := 0;  
		:CP_LT_PERCENT := 0;
	END IF;
	
	IF (:CS_TOTAL_CASE1 > 0) THEN  
		:CP_GT_PERCENT1 := (:CS_TOT_GT1 / :CS_TOTAL_CASE1)*100;
		:CP_LT_PERCENT1 := (:CS_TOT_LT1 / :CS_TOTAL_CASE1)*100;
	ELSE
		:CP_GT_PERCENT1 := 0;
		:CP_LT_PERCENT1 := 0;
	END IF;
	
	IF (:CS_TOTAL_CASE2 > 0) THEN  
		:CP_GT_PERCENT2 := (:CS_TOT_GT2 / :CS_TOTAL_CASE2)*100;
		:CP_LT_PERCENT2 := (:CS_TOT_LT2 / :CS_TOTAL_CASE2)*100;
	ELSE
		:CP_GT_PERCENT2 := 0;
		:CP_LT_PERCENT2 := 0;
	END IF;
	
	IF (:CS_TOTAL_CASE3 > 0) THEN  
		:CP_GT_PERCENT3 := (:CS_TOT_GT3 / :CS_TOTAL_CASE3)*100;
		:CP_LT_PERCENT3 := (:CS_TOT_LT3 / :CS_TOTAL_CASE3)*100;
	ELSE
		:CP_GT_PERCENT3 := 0;
		:CP_LT_PERCENT3 := 0;
	END IF;
	
	IF (:CS_TOTAL_CASE4 > 0) THEN  
		:CP_GT_PERCENT4 := (:CS_TOT_GT4 / :CS_TOTAL_CASE4)*100;
		:CP_LT_PERCENT4 := (:CS_TOT_LT4 / :CS_TOTAL_CASE4)*100; 
	ELSE
		:CP_GT_PERCENT4 := 0;
		:CP_LT_PERCENT4 := 0;
	END IF;
	
	:CP_OTHER := (:CS_TOTAL_CASE - (:CS_ACCIDENT + :CS_BKDN));
	:CP_OTHER1 := (:CS_TOTAL_CASE1 - (:CS_ACCIDENT1 + :CS_BKDN1));
	:CP_OTHER2 := (:CS_TOTAL_CASE2 - (:CS_ACCIDENT2 + :CS_BKDN2));
	:CP_OTHER3 := (:CS_TOTAL_CASE3 - (:CS_ACCIDENT3 + :CS_BKDN3));
	:CP_OTHER4 := (:CS_TOTAL_CASE4 - (:CS_ACCIDENT4 + :CS_BKDN4));
	
	IF (:CS_TOT_GT > 0) THEN 
		:CP_GT_MEAN := (:CS_RSP_GT / :CS_TOT_GT);
	ELSE 
		:CP_GT_MEAN := 0;
	END IF;
	
	IF (:CS_TOT_GT1 > 0) THEN 
		:CP_GT_MEAN1 := (:CS_RSP_GT1 / :CS_TOT_GT1);
	ELSE 
		:CP_GT_MEAN1 := 0;
	END IF;
	
	IF (:CS_TOT_GT2 > 0) THEN 
		:CP_GT_MEAN2 := (:CS_RSP_GT2 / :CS_TOT_GT2);
	ELSE 
		:CP_GT_MEAN2 := 0;
	END IF;
	
	IF (:CS_TOT_GT3 > 0) THEN 
		:CP_GT_MEAN3 := (:CS_RSP_GT3 / :CS_TOT_GT3);
	ELSE 
		:CP_GT_MEAN3 := 0;
	END IF;

	IF (:CS_TOT_GT4 > 0) THEN 
		:CP_GT_MEAN4 := (:CS_RSP_GT4 / :CS_TOT_GT4);
	ELSE 
		:CP_GT_MEAN4 := 0;
	END IF;
	
	IF (:CS_TOT_LT > 0) THEN 
		:CP_LT_MEAN := (:CS_RSP_LT / :CS_TOT_LT);
	ELSE 
		:CP_LT_MEAN := 0;
	END IF;
	
	IF (:CS_TOT_LT1 > 0) THEN 
		:CP_LT_MEAN1 := (:CS_RSP_LT1 / :CS_TOT_LT1);
	ELSE 
		:CP_LT_MEAN1 := 0;
	END IF;
	
	IF (:CS_TOT_LT2 > 0) THEN 
		:CP_LT_MEAN2 := (:CS_RSP_LT2 / :CS_TOT_LT2);
	ELSE 
		:CP_LT_MEAN2 := 0;
	END IF;
	
	IF (:CS_TOT_LT3 > 0) THEN 
		:CP_LT_MEAN3 := (:CS_RSP_LT3 / :CS_TOT_LT3);
	ELSE 
		:CP_LT_MEAN3 := 0;
	END IF;
	
	IF (:CS_TOT_LT4 > 0) THEN 
		:CP_LT_MEAN4 := (:CS_RSP_LT4 / :CS_TOT_LT4);
	ELSE 
		:CP_LT_MEAN4 := 0;
	END IF;
	
  RETURN(1);
end;]]>
      </textSource>
    </function>
    <function name="cf_rsp_gtformula" returnType="number">
      <textSource>
      <![CDATA[function CF_RSP_GTFormula return Number is
begin
  IF :RSP > :RESPONSE1 THEN 
  	RETURN (:RSP);
  ELSE
  	RETURN (0);
  END IF; 
end;]]>
      </textSource>
    </function>
    <function name="cf_rsp_ltformula" returnType="number">
      <textSource>
      <![CDATA[function CF_RSP_LTFormula return Number is
begin
  IF :RSP <= :RESPONSE1 THEN 
  	RETURN (:RSP);
  ELSE
  	RETURN (0);
  END IF;
end;]]>
      </textSource>
    </function>
    <function name="cf_rsp_gt1formula" returnType="number">
      <textSource>
      <![CDATA[function CF_RSP_GT1Formula return Number is
begin
  IF :RSP1 > :RESPONSE2 THEN 
  	RETURN (:RSP1);
  ELSE
  	RETURN (0);
  END IF;   
end;]]>
      </textSource>
    </function>
    <function name="cf_rsp_gt3formula" returnType="number">
      <textSource>
      <![CDATA[function CF_RSP_GT3Formula return Number is
begin
  IF :RSP3 > :RESPONSE4 THEN 
  	RETURN (:RSP3);
  ELSE
  	RETURN (0);
  END IF; 
end;]]>
      </textSource>
    </function>
    <function name="cf_rsp_gt4formula" returnType="number">
      <textSource>
      <![CDATA[function CF_RSP_GT4Formula return Number is
begin
  IF :RSP4 > :RESPONSE5 THEN 
  	RETURN (:RSP4);
  ELSE
  	RETURN (0);
  END IF;  
end;]]>
      </textSource>
    </function>
    <function name="cf_rsp_gt2formula" returnType="number">
      <textSource>
      <![CDATA[function CF_RSP_GT2Formula return Number is
begin
  IF :RSP2 > :RESPONSE3 THEN 
  	RETURN (:RSP2);
  ELSE
  	RETURN (0);
  END IF; 
end;]]>
      </textSource>
    </function>
    <function name="cf_rsp_lt1formula" returnType="number">
      <textSource>
      <![CDATA[function CF_RSP_LT1Formula return Number is
begin
  IF :RSP1 <= :RESPONSE2 THEN 
  	RETURN (:RSP1);
  ELSE
  	RETURN (0);
  END IF; 
end;]]>
      </textSource>
    </function>
    <function name="cf_rsp_lt2formula" returnType="number">
      <textSource>
      <![CDATA[function CF_RSP_LT2Formula return Number is
begin
  IF :RSP2 <= :RESPONSE3 THEN 
  	RETURN (:RSP2);
  ELSE
  	RETURN (0);
  END IF; 
end;]]>
      </textSource>
    </function>
    <function name="cf_rsp_lt3formula" returnType="number">
      <textSource>
      <![CDATA[function CF_RSP_LT3Formula return Number is
begin
  IF :RSP3 <= :RESPONSE4 THEN 
  	RETURN (:RSP3);
  ELSE
  	RETURN (0);
  END IF;
end;]]>
      </textSource>
    </function>
    <function name="cf_rsp_lt4formula" returnType="number">
      <textSource>
      <![CDATA[function CF_RSP_LT4Formula return Number is
begin
  IF :RSP4 <= :RESPONSE5 THEN 
  	RETURN (:RSP4);
  ELSE
  	RETURN (0);
  END IF;
end;]]>
      </textSource>
    </function>
    <function name="cf_accidentformula" returnType="number">
      <textSource>
      <![CDATA[function CF_ACCIDENTFormula return Number is
begin
  IF :NATURE=0 AND :RSP IS NOT NULL THEN 
  	RETURN(1);
  ELSE
  	RETURN(0);
  END IF;
end;]]>
      </textSource>
    </function>
    <function name="cf_accident1formula" returnType="number">
      <textSource>
      <![CDATA[function CF_ACCIDENT1Formula return Number is
begin
  IF :NATURE1=0 AND :RSP1 IS NOT NULL THEN 
  	RETURN(1);
  ELSE
  	RETURN(0);
  END IF;
end;]]>
      </textSource>
    </function>
    <function name="cf_accident2formula" returnType="number">
      <textSource>
      <![CDATA[function CF_ACCIDENT2Formula return Number is
begin
  IF :NATURE2=0 AND :RSP2 IS NOT NULL THEN 
  	RETURN(1);
  ELSE
  	RETURN(0);
  END IF;
end;]]>
      </textSource>
    </function>
    <function name="cf_accident3formula" returnType="number">
      <textSource>
      <![CDATA[function CF_ACCIDENT3Formula return Number is
begin
  IF :NATURE3=0 AND :RSP3 IS NOT NULL THEN 
  	RETURN(1);
  ELSE
  	RETURN(0);
  END IF;
end;]]>
      </textSource>
    </function>
    <function name="cf_accident4formula" returnType="number">
      <textSource>
      <![CDATA[function CF_ACCIDENT4Formula return Number is
begin
  IF :NATURE4=0 AND :RSP4 IS NOT NULL THEN 
  	RETURN(1);
  ELSE
  	RETURN(0);
  END IF;
end;]]>
      </textSource>
    </function>
    <function name="cf_bkdnformula" returnType="number">
      <textSource>
      <![CDATA[function CF_BKDNFormula return Number is
begin
  IF :NATURE in(3,14) AND :RSP IS NOT NULL THEN 
  	RETURN(1);
  ELSE
  	RETURN(0);
  END IF;
end;]]>
      </textSource>
    </function>
    <function name="cf_bkdn1formula" returnType="number">
      <textSource>
      <![CDATA[function CF_BKDN1Formula return Number is
begin
  IF :NATURE1 IN(3,14) AND :RSP1 IS NOT NULL THEN 
  	RETURN(1);
  ELSE
  	RETURN(0);
  END IF;
end;]]>
      </textSource>
    </function>
    <function name="cf_bkdn2formula" returnType="number">
      <textSource>
      <![CDATA[function CF_BKDN2Formula return Number is
begin
  IF :NATURE2 IN(3,14) AND :RSP2 IS NOT NULL THEN 
  	RETURN(1);
  ELSE
  	RETURN(0);
  END IF;
end;]]>
      </textSource>
    </function>
    <function name="cf_bkdn3formula" returnType="number">
      <textSource>
      <![CDATA[function CF_BKDN3Formula return Number is
begin
  IF :NATURE3 IN(3,14) AND :RSP3 IS NOT NULL THEN 
  	RETURN(1);
  ELSE
  	RETURN(0);
  END IF;
end;]]>
      </textSource>
    </function>
    <function name="cf_bkdn4formula" returnType="number">
      <textSource>
      <![CDATA[function CF_BKDN4Formula return Number is
begin
  IF :NATURE4 IN(3,14) AND :RSP4 IS NOT NULL THEN 
  	RETURN(1);
  ELSE
  	RETURN(0);
  END IF;
end;]]>
      </textSource>
    </function>
    <function name="cf_dirdescformula" returnType="character">
      <textSource>
      <![CDATA[function CF_DIRDESCFormula return Char is   
l_desc varchar(250); 
begin
    select dir_desc into l_desc from ir_dir where eway_name = :corridorname and dir_id = :direction;
    return(l_desc);
    
		EXCEPTION

		WHEN NO_DATA_FOUND  THEN 
		   l_desc:= '-';
		   
			return(l_desc);
    
end;]]>
      </textSource>
    </function>
    <function name="cf_roadnameformula" returnType="character">
      <textSource>
      <![CDATA[function CF_roadnameFormula return Char is  
begin
		if :corridorname = 'TUN' then 
			return('CTE TUNNEL');
		else 
			return(:corridorname);
		end if;   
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

<html xmlns:o="urn:schemas-microsoft-com:office:office"
xmlns:x="urn:schemas-microsoft-com:office:excel"
xmlns="http://www.w3.org/TR/REC-html40">

<head>
<meta http-equiv=Content-Type content="text/html; charset=windows-1252">
<meta name=ProgId content=Excel.Sheet>
<meta name=Generator content="Microsoft Excel 9">

<!--[if gte mso 9]><xml>
 <o:DocumentProperties>
  <o:Author></o:Author>
  <o:LastAuthor></o:LastAuthor>
  <o:Created></o:Created>
  <o:LastSaved></o:LastSaved>
  <o:Company></o:Company>
  <o:Version></o:Version>
 </o:DocumentProperties>
 <o:OfficeDocumentSettings>
  <o:DownloadComponents/>
  <o:LocationOfComponents/>
 </o:OfficeDocumentSettings>
</xml><![endif]-->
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
	mso-protection:locked visible;
	mso-style-name:Normal;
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
	mso-protection:locked visible;
	white-space:nowrap;
	mso-rotate:0;}
.xl21
	{mso-style-parent:style0;
	text-align:center;
	mso-number-format:"0\.0_ ";
	font-family:Arial, sans-serif;
	mso-font-charset:0;
}
.xl22
	{mso-style-parent:style0;
	text-align:center;
	mso-number-format:"0\_ ";
	font-family:Arial, sans-serif;
	mso-font-charset:0;
}
.xl23
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:left;
}
.xl24
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	border-top:.5pt solid windowtext;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:.5pt solid windowtext;
}
.xl25
	{mso-style-parent:style0;
	text-align:center;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:.5pt solid windowtext;
	}
.xl26
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	border:.5pt solid windowtext;
	background:#FFCC99;
	mso-pattern:auto none;}
.xl27
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	border-top:.5pt solid windowtext;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:none;
	background:#FFCC99;
	mso-pattern:auto none;
	white-space:normal;}
.xl28
	{mso-style-parent:style0;
	mso-number-format:"h\:mm\:ss";
	text-align:center;
	border-top:none;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:.5pt solid windowtext;}
.xl29
	{mso-style-parent:style0;
	text-align:left;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:.5pt solid windowtext;
	}
.xl30
	{mso-style-parent:style0;
	color:red;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	border-top:none;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:.5pt solid windowtext;}
.xl31
	{mso-style-parent:style0;
	color:red;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	border-top:none;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:none;}
.xl32
	{mso-style-parent:style0;
	font-size:12.0pt;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:left;}
.xl33
	{mso-style-parent:style0;
	mso-number-format:"d\\-mm\\-yyyy h\:mm";
	text-align:center;
        }
.xl34
	{mso-style-parent:style0;
	mso-number-format:"dd\\-mm\\-yyyy";
	text-align:center;
}


.common, .highlight, .number_format, .fields, .sum_fields{
    border-top:.5pt solid windowtext;
    border-right:.5pt solid windowtext;
    border-bottom:.5pt solid windowtext;
    border-left:.5pt solid windowtext;
    mso-style-parent:style0;
    font-family:Arial, sans-serif;
    mso-font-charset:0;
    text-align:center;
    vertical-align:middle;
    mso-protection:unlocked visible;
    white-space:normal;
}

.title_heading, .common_heading{
    mso-style-parent:style0;
    font-family:Arial, sans-serif;
    mso-font-charset:0;
    text-align:center;
    vertical-align:middle;
    mso-protection:unlocked visible;
    white-space:normal;
    font-weight:700;
}

.sum_fields{
    font-weight:700;
}

.title_heading{
    font-size:14.0pt;
}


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
      <x:PaperSizeIndex>9</x:PaperSizeIndex>
      <x:HorizontalResolution>600</x:HorizontalResolution>
      <x:VerticalResolution>600</x:VerticalResolution>
     </x:Print>
     <x:Selected/>
     <x:Panes>
      <x:Pane>
       <x:Number>3</x:Number>
       <x:ActiveRow>11</x:ActiveRow>
       <x:ActiveCol>3</x:ActiveCol>
      </x:Pane>
     </x:Panes>
     <x:ProtectContents>False</x:ProtectContents>
     <x:ProtectObjects>False</x:ProtectObjects>
     <x:ProtectScenarios>False</x:ProtectScenarios>
    </x:WorksheetOptions>
   </x:ExcelWorksheet>
   <x:ExcelWorksheet>
    <x:Name>Sheet2</x:Name>
    <x:WorksheetOptions>
     <x:ProtectContents>False</x:ProtectContents>
     <x:ProtectObjects>False</x:ProtectObjects>
     <x:ProtectScenarios>False</x:ProtectScenarios>
    </x:WorksheetOptions>
   </x:ExcelWorksheet>
   <x:ExcelWorksheet>
    <x:Name>Sheet3</x:Name>
    <x:WorksheetOptions>
     <x:ProtectContents>False</x:ProtectContents>
     <x:ProtectObjects>False</x:ProtectObjects>
     <x:ProtectScenarios>False</x:ProtectScenarios>
    </x:WorksheetOptions>
   </x:ExcelWorksheet>
  </x:ExcelWorksheets>
  <x:WindowHeight>8580</x:WindowHeight>
  <x:WindowWidth>15180</x:WindowWidth>
  <x:WindowTopX>-15</x:WindowTopX>
  <x:WindowTopY>-30</x:WindowTopY>
  <x:ProtectStructure>False</x:ProtectStructure>
  <x:ProtectWindows>False</x:ProtectWindows>
 </x:ExcelWorkbook>
</xml><![endif]-->
</head>

<body link=blue vlink=purple>
<table>
    <tr>
        <td colspan="14" class=title_heading><b>LTM Expressway Response Performance Report</b></td>
    </tr>
</table>
    
<table>
    <tr>
        <td colspan="1" class="common_heading" x:str>Road Name:</td>
        <td colspan="1" class="common_heading" x:str><rw:field id="CorridorName" src="CF_roadname" nullValue="&nbsp;"> &Field </rw:field></td>
        <td colspan="5" class="common_heading" x:str></td>
        <td colspan="1" class="common_heading" x:str>Start Date:</td>
        <td colspan="1" class="common_heading" x:str><rw:field id="STARTDATE" src="STARTDATE" nullValue="&nbsp;"> &Field </rw:field></td>
    </tr>
        <tr>
        <td colspan="1" class="common_heading" x:str>Direction:</td>
        <td colspan="1" class="common_heading" x:str><rw:field id="DIRECTION" src="CF_DIRDESC" nullValue="&nbsp;"> &Field </rw:field></td>
        <td colspan="5" class="common_heading" x:str></td>
        <td colspan="1" class="common_heading" x:str>End Date:</td>
        <td colspan="1" class="common_heading" x:str><rw:field id="ENDDATE" src="ENDDATE" nullValue="&nbsp;"> &Field </rw:field></td>
    </tr>
</table>    
    
<table>
    <tr>
        <td>&nbsp;</td>
    </tr>
</table>
    
<table>
    
    <td class="common_heading" ><b> Segment 1 </b></td>
    <td class="common_heading" ><b> From (km) </b></td>
    <td class="common_heading" ><b> <rw:field id="s5startpoint1" src="startpoint1" nullValue="&nbsp;"> &Field </rw:field> </b></td>
    <td class="common_heading" ><b> To (km) </b></td>
    <td class="common_heading" ><b> <rw:field id="s5endpoint1" src="endpoint1" nullValue="&nbsp;"> &Field </rw:field> </b></td>
    <td class="common_heading" ><b> Response (mins) </b></td>
    <td class="common_heading" ><b> <rw:field id="s5RESPONSE1" src="RESPONSE1" nullValue="&nbsp;"> &Field </rw:field> </b></td>
    <td class="common_heading" ><b> Clearance (mins) </b></td>
    <td class="common_heading" ><b> <rw:field id="s5Clearance1" src="Clearance1" nullValue="&nbsp;"> &Field </rw:field> </b></td>
    
 <!-- Header -->
  <tr>
   <td class="common" ><b> Date </b></td>
   <td class="common" ><b> Notification Date/Time </b></td>
   <td class="common" ><b> Arrival Date/Time </b></td>
   <td class="common" ><b> Depart Date/Time </b></td>
   <td class="common" ><b> Response Time </b></td>
   <td class="common" ><b> Clearance Time </b></td>
   <td class="common" ><b> Location </b></td>
   <td class="common" ><b> Direction </b></td>
   <td class="common" ><b> KM Mark </b></td>
   <td class="common" ><b> Lane </b></td>
   <td class="common" ><b> Nature </b></td>
   <td class="common" ><b> LTM ID </b></td>
   <td class="common" ><b> IR </b></td>
   <td class="common" ><b> Remarks </b></td>
  </tr>
 <!-- Body -->
  <rw:foreach id="G_DATE_TIME" src="G_DATE_TIME">
   <tr>
    <td class=fields x:str><rw:field id="DATE_TIME" src="DATE_TIME" nullValue="&nbsp;"> &Field </rw:field></td>
    <td class=fields x:str><rw:field id="CALLED" src="CALLED" nullValue="&nbsp;"> &Field </rw:field></td>
    <td class=fields x:str><rw:field id="ARRIVED" src="ARRIVED" nullValue="&nbsp;"> &Field </rw:field></td>
    <td class=fields x:str><rw:field id="CLEARED" src="CLEARED" nullValue="&nbsp;"> &Field </rw:field></td>
    <td class=fields x:num><rw:field id="RSP" src="RSP" nullValue="&nbsp;"> &Field </rw:field></td>
    <td class=fields x:num><rw:field id="CLR" src="CLR" nullValue="&nbsp;"> &Field </rw:field></td>
    <td class=fields x:str><rw:field id="EWAY_NAME" src="EWAY_NAME" nullValue="&nbsp;"> &Field </rw:field></td>
	<td class=fields x:str><rw:field id="DIR" src="DIR" nullValue="&nbsp;"> &Field </rw:field></td>
    <td class=fields x:num><rw:field id="KM" src="KM" nullValue="&nbsp;"> &Field </rw:field></td>
    <td class=fields x:str><rw:field id="LANE" src="LANE" nullValue="&nbsp;"> &Field </rw:field></td>
    <td class=fields x:str><rw:field id="IR_TYPE_DESC" src="IR_TYPE_DESC" nullValue="&nbsp;"> &Field </rw:field></td>
	<td class=fields x:str><rw:field id="LTM_ID" src="LTM_ID" nullValue="&nbsp;"> &Field </rw:field></td>
    <td class=fields x:num><rw:field id="IR_ID" src="IR_ID" nullValue="&nbsp;"> &Field </rw:field></td>   
    <td class=fields x:str><rw:field id="REMARKS" src="REMARKS" nullValue="&nbsp;"> &Field </rw:field></td>
   </tr>
  </rw:foreach>
 </table>
 <table><tr><td>&nbsp;</td></tr></table>
 <table border=1>
 <!-- Report Level Summary -->
 <tr>
  <td class="sum_fields" >No. of responded cases </td>
  <td class=sum_fields x:num><rw:field id="CS_TOTAL_CASE" src="CS_TOTAL_CASE" nullValue="&nbsp;"> &Field </rw:field></td>
 </tr>
 <tr>
 <td class="sum_fields" >No. of responded cases &lt= <rw:field id="P_RESPONSE1" src="RESPONSE1" nullValue="&nbsp;"> &Field </rw:field></td>
 <td class=sum_fields x:num><rw:field id="CS_TOT_LT" src="CS_TOT_LT" nullValue="&nbsp;"> &Field </rw:field></td>
 </tr>
 <tr>
 <td class="sum_fields" >No. of responded cases &gt <rw:field id="P1_RESPONSE1" src="RESPONSE1" nullValue="&nbsp;"> &Field </rw:field></td>
 <td class=sum_fields x:num><rw:field id="CS_TOT_GT" src="CS_TOT_GT" nullValue="&nbsp;"> &Field </rw:field></td>
 </tr>
 <tr>
 <td class="sum_fields" >Percentage of responded cases &lt= <rw:field id="P2_RESPONSE1" src="RESPONSE1" nullValue="&nbsp;"> &Field </rw:field></td>
 <td class=sum_fields x:num><rw:field id="CP_LT_PERCENT" src="CP_LT_PERCENT" nullValue="&nbsp;"> &Field </rw:field></td>
 </tr>
 <tr>
 <td class="sum_fields" >Percentage of responded cases &gt <rw:field id="P3_RESPONSE1" src="RESPONSE1" nullValue="&nbsp;"> &Field </rw:field></td>
 <td class=sum_fields x:num><rw:field id="CP_GT_PERCENT" src="CP_GT_PERCENT" nullValue="&nbsp;"> &Field </rw:field></td>
 </tr>
 <tr>
 <td class="sum_fields" >Total Response Time &lt= <rw:field id="P4_RESPONSE1" src="RESPONSE1" nullValue="&nbsp;"> &Field </rw:field></td>
 <td class=sum_fields x:num><rw:field id="CS_RSP_LT" src="CS_RSP_LT" nullValue="&nbsp;"> &Field </rw:field></td>
 </tr>
 <tr>
 <td class="sum_fields" >Total Response Time &gt <rw:field id="P5_RESPONSE1" src="RESPONSE1" nullValue="&nbsp;"> &Field </rw:field></td>
 <td class=sum_fields x:num><rw:field id="CS_RSP_GT" src="CS_RSP_GT" nullValue="&nbsp;"> &Field </rw:field></td>
 </tr>
 <tr>
 <td class="sum_fields" >Mean Response Time &lt= <rw:field id="P6_RESPONSE1" src="RESPONSE1" nullValue="&nbsp;"> &Field </rw:field></td>
 <td class=sum_fields x:num><rw:field id="CP_LT_MEAN" src="CP_LT_MEAN" nullValue="&nbsp;"> &Field </rw:field></td>
 </tr>  
 <tr>
 <td class="sum_fields" >Mean Response Time &gt <rw:field id="P7_RESPONSE1" src="RESPONSE1" nullValue="&nbsp;"> &Field </rw:field></td>
 <td class=sum_fields x:num><rw:field id="CP_GT_MEAN" src="CP_GT_MEAN" nullValue="&nbsp;"> &Field </rw:field></td>
 </tr> 
 <tr>
 <td class="sum_fields" >Average Response Time (min)</td>
 <td class=sum_fields x:num><rw:field id="CS_RSP_AVG" src="CS_RSP_AVG" nullValue="&nbsp;"> &Field </rw:field></td>
 </tr>   
 <tr>
 <td class="sum_fields" >Longest Response Time (min)</td>
  <td class=sum_fields x:num><rw:field id="CS_RSP_MAX" src="CS_RSP_MAX" nullValue="&nbsp;"> &Field </rw:field></td>
 </tr>  
 <tr>
 <td class="sum_fields" >No. of accidents responded</td>
  <td class=sum_fields x:num><rw:field id="CS_ACCIDENT" src="CS_ACCIDENT" nullValue="&nbsp;"> &Field </rw:field></td>
 </tr>  
 <tr>
 <td class="sum_fields" >No. of breakdowns responded</td>
  <td class=sum_fields x:num><rw:field id="CS_BKDN" src="CS_BKDN" nullValue="&nbsp;"> &Field </rw:field></td>
 </tr>   
 <tr>
 <td class="sum_fields" >No. of other cases responded</td>
  <td class=sum_fields x:num><rw:field id="CP_OTHER" src="CP_OTHER" nullValue="&nbsp;"> &Field </rw:field></td>
 </tr>   
</table>
<table><tr><td>&nbsp;</td></tr></table>

<table>

    <td class="common_heading" ><b> Segment 2 </b></td>
    <td class="common_heading" ><b> From (km) </b></td>
    <td class="common_heading" ><b> <rw:field id="s5startpoint2" src="startpoint2" nullValue="&nbsp;"> &Field </rw:field> </b></td>
    <td class="common_heading" ><b> To (km) </b></td>
    <td class="common_heading" ><b> <rw:field id="s5endpoint2" src="endpoint2" nullValue="&nbsp;"> &Field </rw:field> </b></td>
    <td class="common_heading" ><b> Response (mins) </b></td>
    <td class="common_heading" ><b> <rw:field id="s5RESPONSE2" src="RESPONSE2" nullValue="&nbsp;"> &Field </rw:field> </b></td>
    <td class="common_heading" ><b> Clearance (mins) </b></td>
    <td class="common_heading" ><b> <rw:field id="s5Clearance2" src="Clearance2" nullValue="&nbsp;"> &Field </rw:field> </b></td>
    
 <!-- Header -->
  <tr>
   <td class="common" ><b> Date </b></td>
   <td class="common" ><b> Notification Date/Time </b></td>
   <td class="common" ><b> Arrival Date/Time </b></td>
   <td class="common" ><b> Depart Date/Time </b></td>
   <td class="common" ><b> Response Time </b></td>
   <td class="common" ><b> Clearance Time </b></td>
   <td class="common" ><b> Location </b></td>
   <td class="common" ><b> Direction </b></td>
   <td class="common" ><b> KM Mark </b></td>
   <td class="common" ><b> Lane </b></td>
   <td class="common" ><b> Nature </b></td>
   <td class="common" ><b> LTM ID </b></td>
   <td class="common" ><b> IR </b></td>
   <td class="common" ><b> Remarks </b></td>
  </tr>
 <!-- Body -->
  <rw:foreach id="G_DATE_TIME1" src="G_DATE_TIME1">
   <tr>
    <td class=fields x:str><rw:field id="DATE_TIME1" src="DATE_TIME1" nullValue="&nbsp;"> &Field </rw:field></td>
    <td class=fields x:str><rw:field id="CALLED1" src="CALLED1" nullValue="&nbsp;"> &Field </rw:field></td>
    <td class=fields x:str><rw:field id="ARRIVED1" src="ARRIVED1" nullValue="&nbsp;"> &Field </rw:field></td>
    <td class=fields x:str><rw:field id="CLEARED1" src="CLEARED1" nullValue="&nbsp;"> &Field </rw:field></td>
    <td class=fields x:num><rw:field id="RSP1" src="RSP1" nullValue="&nbsp;"> &Field </rw:field></td>
    <td class=fields x:num><rw:field id="CLR1" src="CLR1" nullValue="&nbsp;"> &Field </rw:field></td>
    <td class=fields x:str><rw:field id="EWAY_NAME1" src="EWAY_NAME1" nullValue="&nbsp;"> &Field </rw:field></td>
	<td class=fields x:str><rw:field id="DIR1" src="DIR1" nullValue="&nbsp;"> &Field </rw:field></td>
    <td class=fields x:num><rw:field id="KM1" src="KM1" nullValue="&nbsp;"> &Field </rw:field></td>
    <td class=fields x:str><rw:field id="LANE1" src="LANE1" nullValue="&nbsp;"> &Field </rw:field></td>
    <td class=fields x:str><rw:field id="IR_TYPE_DESC1" src="IR_TYPE_DESC1" nullValue="&nbsp;"> &Field </rw:field></td>
	<td class=fields x:str><rw:field id="LTM_ID1" src="LTM_ID1" nullValue="&nbsp;"> &Field </rw:field></td>
    <td class=fields x:num><rw:field id="IR_ID1" src="IR_ID1" nullValue="&nbsp;"> &Field </rw:field></td>   
    <td class=fields x:str><rw:field id="REMARKS1" src="REMARKS1" nullValue="&nbsp;"> &Field </rw:field></td>
   </tr>
  </rw:foreach>
 </table>
  <table><tr><td>&nbsp;</td></tr></table>
 <table border=1>
 <!-- Report Level Summary -->
 <tr>
  <td class="sum_fields" >No. of responded cases </td>
  <td class=sum_fields x:num><rw:field id="CS_TOTAL_CASE1" src="CS_TOTAL_CASE1" nullValue="&nbsp;"> &Field </rw:field></td>
 </tr>
 <tr>
 <td class="sum_fields" >No. of responded cases &lt= <rw:field id="P_RESPONSE2" src="RESPONSE2" nullValue="&nbsp;"> &Field </rw:field></td>
 <td class=sum_fields x:num><rw:field id="CS_TOT_LT1" src="CS_TOT_LT1" nullValue="&nbsp;"> &Field </rw:field></td>
 </tr>
 <tr>
 <td class="sum_fields" >No. of responded cases &gt <rw:field id="P1_RESPONSE2" src="RESPONSE2" nullValue="&nbsp;"> &Field </rw:field></td>
 <td class=sum_fields x:num><rw:field id="CS_TOT_GT1" src="CS_TOT_GT1" nullValue="&nbsp;"> &Field </rw:field></td>
 </tr>
 <tr>
 <td class="sum_fields" >Percentage of responded cases &lt= <rw:field id="P2_RESPONSE2" src="RESPONSE2" nullValue="&nbsp;"> &Field </rw:field></td>
 <td class=sum_fields x:num><rw:field id="CP_LT_PERCENT1" src="CP_LT_PERCENT1" nullValue="&nbsp;"> &Field </rw:field></td>
 </tr>
 <tr>
 <td class="sum_fields" >Percentage of responded cases &gt <rw:field id="P3_RESPONSE2" src="RESPONSE2" nullValue="&nbsp;"> &Field </rw:field></td>
 <td class=sum_fields x:num><rw:field id="CP_GT_PERCENT1" src="CP_GT_PERCENT1" nullValue="&nbsp;"> &Field </rw:field></td>
 </tr>
 <tr>
 <td class="sum_fields" >Total Response Time &lt= <rw:field id="P4_RESPONSE2" src="RESPONSE2" nullValue="&nbsp;"> &Field </rw:field></td>
 <td class=sum_fields x:num><rw:field id="CS_RSP_LT1" src="CS_RSP_LT1" nullValue="&nbsp;"> &Field </rw:field></td>
 </tr>
 <tr>
 <td class="sum_fields" >Total Response Time &gt <rw:field id="P5_RESPONSE2" src="RESPONSE2" nullValue="&nbsp;"> &Field </rw:field></td>
 <td class=sum_fields x:num><rw:field id="CS_RSP_GT1" src="CS_RSP_GT1" nullValue="&nbsp;"> &Field </rw:field></td>
 </tr>
 <tr>
 <td class="sum_fields" >Mean Response Time &lt= <rw:field id="P6_RESPONSE2" src="RESPONSE2" nullValue="&nbsp;"> &Field </rw:field></td>
 <td class=sum_fields x:num><rw:field id="CP_LT_MEAN1" src="CP_LT_MEAN1" nullValue="&nbsp;"> &Field </rw:field></td>
 </tr>  
 <tr>
 <td class="sum_fields" >Mean Response Time &gt <rw:field id="P7_RESPONSE2" src="RESPONSE2" nullValue="&nbsp;"> &Field </rw:field></td>
 <td class=sum_fields x:num><rw:field id="CP_GT_MEAN1" src="CP_GT_MEAN1" nullValue="&nbsp;"> &Field </rw:field></td>
 </tr> 
 <tr>
 <td class="sum_fields" >Average Response Time (min)</td>
 <td class=sum_fields x:num><rw:field id="CS_RSP_AVG1" src="CS_RSP_AVG1" nullValue="&nbsp;"> &Field </rw:field></td>
 </tr>   
 <tr>
 <td class="sum_fields" >Longest Response Time (min)</td>
  <td class=sum_fields x:num><rw:field id="CS_RSP_MAX1" src="CS_RSP_MAX1" nullValue="&nbsp;"> &Field </rw:field></td>
 </tr>  
 <tr>
 <td class="sum_fields" >No. of accidents responded</td>
  <td class=sum_fields x:num><rw:field id="CS_ACCIDENT1" src="CS_ACCIDENT1" nullValue="&nbsp;"> &Field </rw:field></td>
 </tr>  
 <tr>
 <td class="sum_fields" >No. of breakdowns responded</td>
  <td class=sum_fields x:num><rw:field id="CS_BKDN1" src="CS_BKDN1" nullValue="&nbsp;"> &Field </rw:field></td>
 </tr>   
 <tr>
 <td class="sum_fields" >No. of other cases responded</td>
  <td class=sum_fields x:num><rw:field id="CP_OTHER1" src="CP_OTHER1" nullValue="&nbsp;"> &Field </rw:field></td>
 </tr>   
</table>
<table><tr><td>&nbsp;</td></tr></table>


<table>
    
    <td class="common_heading" ><b> Segment 3 </b></td>
    <td class="common_heading" ><b> From (km) </b></td>
    <td class="common_heading" ><b> <rw:field id="s5startpoint3" src="startpoint3" nullValue="&nbsp;"> &Field </rw:field> </b></td>
    <td class="common_heading" ><b> To (km) </b></td>
    <td class="common_heading" ><b> <rw:field id="s5endpoint3" src="endpoint3" nullValue="&nbsp;"> &Field </rw:field> </b></td>
    <td class="common_heading" ><b> Response (mins) </b></td>
    <td class="common_heading" ><b> <rw:field id="s5RESPONSE3" src="RESPONSE3" nullValue="&nbsp;"> &Field </rw:field> </b></td>
    <td class="common_heading" ><b> Clearance (mins) </b></td>
    <td class="common_heading" ><b> <rw:field id="s5Clearance3" src="Clearance3" nullValue="&nbsp;"> &Field </rw:field> </b></td>
    
 <!-- Header -->
  <tr>
   <td class="common" ><b> Date </b></td>
   <td class="common" ><b> Notification Date/Time </b></td>
   <td class="common" ><b> Arrival Date/Time </b></td>
   <td class="common" ><b> Depart Date/Time </b></td>
   <td class="common" ><b> Response Time </b></td>
   <td class="common" ><b> Clearance Time </b></td>
   <td class="common" ><b> Location </b></td>
   <td class="common" ><b> Direction </b></td>
   <td class="common" ><b> KM Mark </b></td>
   <td class="common" ><b> Lane </b></td>
   <td class="common" ><b> Nature </b></td>
   <td class="common" ><b> LTM ID </b></td>
   <td class="common" ><b> IR </b></td>
   <td class="common" ><b> Remarks </b></td>
  </tr>
 <!-- Body -->
  <rw:foreach id="G_DATE_TIME2" src="G_DATE_TIME2">
   <tr>
    <td class=fields x:str><rw:field id="DATE_TIME2" src="DATE_TIME2" nullValue="&nbsp;"> &Field </rw:field></td>
    <td class=fields x:str><rw:field id="CALLED2" src="CALLED2" nullValue="&nbsp;"> &Field </rw:field></td>
    <td class=fields x:str><rw:field id="ARRIVED2" src="ARRIVED2" nullValue="&nbsp;"> &Field </rw:field></td>
    <td class=fields x:str><rw:field id="CLEARED2" src="CLEARED2" nullValue="&nbsp;"> &Field </rw:field></td>
    <td class=fields x:num><rw:field id="RSP2" src="RSP2" nullValue="&nbsp;"> &Field </rw:field></td>
    <td class=fields x:num><rw:field id="CLR2" src="CLR2" nullValue="&nbsp;"> &Field </rw:field></td>
    <td class=fields x:str><rw:field id="EWAY_NAME2" src="EWAY_NAME2" nullValue="&nbsp;"> &Field </rw:field></td>
	<td class=fields x:str><rw:field id="DIR2" src="DIR2" nullValue="&nbsp;"> &Field </rw:field></td>
    <td class=fields x:num><rw:field id="KM2" src="KM2" nullValue="&nbsp;"> &Field </rw:field></td>
    <td class=fields x:str><rw:field id="LANE2" src="LANE2" nullValue="&nbsp;"> &Field </rw:field></td>
    <td class=fields x:str><rw:field id="IR_TYPE_DESC2" src="IR_TYPE_DESC2" nullValue="&nbsp;"> &Field </rw:field></td>
	<td class=fields x:str><rw:field id="LTM_ID2" src="LTM_ID2" nullValue="&nbsp;"> &Field </rw:field></td>
    <td class=fields x:num><rw:field id="IR_ID2" src="IR_ID2" nullValue="&nbsp;"> &Field </rw:field></td>   
    <td class=fields x:str><rw:field id="REMARKS2" src="REMARKS2" nullValue="&nbsp;"> &Field </rw:field></td>
   </tr>
  </rw:foreach>
 </table>
 <table><tr><td>&nbsp;</td></tr></table>
 <table border=1>
 <!-- Report Level Summary -->
 <tr>
  <td class="sum_fields" >No. of responded cases </td>
  <td class=sum_fields x:num><rw:field id="CS_TOTAL_CASE2" src="CS_TOTAL_CASE2" nullValue="&nbsp;"> &Field </rw:field></td>
 </tr>
 <tr>
 <td class="sum_fields" >No. of responded cases &lt= <rw:field id="P_RESPONSE3" src="RESPONSE3" nullValue="&nbsp;"> &Field </rw:field></td>
 <td class=sum_fields x:num><rw:field id="CS_TOT_LT2" src="CS_TOT_LT2" nullValue="&nbsp;"> &Field </rw:field></td>
 </tr>
 <tr>
 <td class="sum_fields" >No. of responded cases &gt <rw:field id="P1_RESPONSE3" src="RESPONSE3" nullValue="&nbsp;"> &Field </rw:field></td>
 <td class=sum_fields x:num><rw:field id="CS_TOT_GT2" src="CS_TOT_GT2" nullValue="&nbsp;"> &Field </rw:field></td>
 </tr>
 <tr>
 <td class="sum_fields" >Percentage of responded cases &lt= <rw:field id="P2_RESPONSE3" src="RESPONSE3" nullValue="&nbsp;"> &Field </rw:field></td>
 <td class=sum_fields x:num><rw:field id="CP_LT_PERCENT2" src="CP_LT_PERCENT2" nullValue="&nbsp;"> &Field </rw:field></td>
 </tr>
 <tr>
 <td class="sum_fields" >Percentage of responded cases &gt <rw:field id="P3_RESPONSE3" src="RESPONSE3" nullValue="&nbsp;"> &Field </rw:field></td>
 <td class=sum_fields x:num><rw:field id="CP_GT_PERCENT2" src="CP_GT_PERCENT2" nullValue="&nbsp;"> &Field </rw:field></td>
 </tr>
 <tr>
 <td class="sum_fields" >Total Response Time &lt= <rw:field id="P4_RESPONSE3" src="RESPONSE3" nullValue="&nbsp;"> &Field </rw:field></td>
 <td class=sum_fields x:num><rw:field id="CS_RSP_LT2" src="CS_RSP_LT2" nullValue="&nbsp;"> &Field </rw:field></td>
 </tr>
 <tr>
 <td class="sum_fields" >Total Response Time &gt <rw:field id="P5_RESPONSE3" src="RESPONSE3" nullValue="&nbsp;"> &Field </rw:field></td>
 <td class=sum_fields x:num><rw:field id="CS_RSP_GT2" src="CS_RSP_GT2" nullValue="&nbsp;"> &Field </rw:field></td>
 </tr>
 <tr>
 <td class="sum_fields" >Mean Response Time &lt= <rw:field id="P6_RESPONSE3" src="RESPONSE3" nullValue="&nbsp;"> &Field </rw:field></td>
 <td class=sum_fields x:num><rw:field id="CP_LT_MEAN2" src="CP_LT_MEAN2" nullValue="&nbsp;"> &Field </rw:field></td>
 </tr>  
 <tr>
 <td class="sum_fields" >Mean Response Time &gt <rw:field id="P7_RESPONSE3" src="RESPONSE3" nullValue="&nbsp;"> &Field </rw:field></td>
 <td class=sum_fields x:num><rw:field id="CP_GT_MEAN2" src="CP_GT_MEAN2" nullValue="&nbsp;"> &Field </rw:field></td>
 </tr> 
 <tr>
 <td class="sum_fields" >Average Response Time (min)</td>
 <td class=sum_fields x:num><rw:field id="CS_RSP_AVG2" src="CS_RSP_AVG2" nullValue="&nbsp;"> &Field </rw:field></td>
 </tr>   
 <tr>
 <td class="sum_fields" >Longest Response Time (min)</td>
  <td class=sum_fields x:num><rw:field id="CS_RSP_MAX2" src="CS_RSP_MAX2" nullValue="&nbsp;"> &Field </rw:field></td>
 </tr>  
 <tr>
 <td class="sum_fields" >No. of accidents responded</td>
  <td class=sum_fields x:num><rw:field id="CS_ACCIDENT2" src="CS_ACCIDENT2" nullValue="&nbsp;"> &Field </rw:field></td>
 </tr>  
 <tr>
 <td class="sum_fields" >No. of breakdowns responded</td>
  <td class=sum_fields x:num><rw:field id="CS_BKDN2" src="CS_BKDN2" nullValue="&nbsp;"> &Field </rw:field></td>
 </tr>   
 <tr>
 <td class="sum_fields" >No. of other cases responded</td>
  <td class=sum_fields x:num><rw:field id="CP_OTHER2" src="CP_OTHER2" nullValue="&nbsp;"> &Field </rw:field></td>
 </tr>   
</table>
<table><tr><td>&nbsp;</td></tr></table>

<table>

    <td class="common_heading" ><b> Segment 4 </b></td>
    <td class="common_heading" ><b> From (km) </b></td>
    <td class="common_heading" ><b> <rw:field id="s5startpoint4" src="startpoint4" nullValue="&nbsp;"> &Field </rw:field> </b></td>
    <td class="common_heading" ><b> To (km) </b></td>
    <td class="common_heading" ><b> <rw:field id="s5endpoint4" src="endpoint4" nullValue="&nbsp;"> &Field </rw:field> </b></td>
    <td class="common_heading" ><b> Response (mins) </b></td>
    <td class="common_heading" ><b> <rw:field id="s5RESPONSE4" src="RESPONSE4" nullValue="&nbsp;"> &Field </rw:field> </b></td>
    <td class="common_heading" ><b> Clearance (mins) </b></td>
    <td class="common_heading" ><b> <rw:field id="s5Clearance4" src="Clearance4" nullValue="&nbsp;"> &Field </rw:field> </b></td>
    
 <!-- Header -->
  <tr>
   <td class="common" ><b> Date </b></td>
   <td class="common" ><b> Notification Date/Time </b></td>
   <td class="common" ><b> Arrival Date/Time </b></td>
   <td class="common" ><b> Depart Date/Time </b></td>
   <td class="common" ><b> Response Time </b></td>
   <td class="common" ><b> Clearance Time </b></td>
   <td class="common" ><b> Location </b></td>
   <td class="common" ><b> Direction </b></td>
   <td class="common" ><b> KM Mark </b></td>
   <td class="common" ><b> Lane </b></td>
   <td class="common" ><b> Nature </b></td>
   <td class="common" ><b> Ltm Id </b></td>
   <td class="common" ><b> IR </b></td>
   <td class="common" ><b> Remarks </b></td>
  </tr>
 <!-- Body -->
  <rw:foreach id="G_DATE_TIME3" src="G_DATE_TIME3">
   <tr>
    <td class=fields x:str><rw:field id="DATE_TIME3" src="DATE_TIME3" nullValue="&nbsp;"> &Field </rw:field></td>
    <td class=fields x:str><rw:field id="CALLED3" src="CALLED3" nullValue="&nbsp;"> &Field </rw:field></td>
    <td class=fields x:str><rw:field id="ARRIVED3" src="ARRIVED3" nullValue="&nbsp;"> &Field </rw:field></td>
    <td class=fields x:str><rw:field id="CLEARED3" src="CLEARED3" nullValue="&nbsp;"> &Field </rw:field></td>
    <td class=fields x:num><rw:field id="RSP3" src="RSP3" nullValue="&nbsp;"> &Field </rw:field></td>
    <td class=fields x:num><rw:field id="CLR3" src="CLR3" nullValue="&nbsp;"> &Field </rw:field></td>
    <td class=fields x:str><rw:field id="EWAY_NAME3" src="EWAY_NAME3" nullValue="&nbsp;"> &Field </rw:field></td>
	<td class=fields x:str><rw:field id="DIR3" src="DIR3" nullValue="&nbsp;"> &Field </rw:field></td>
    <td class=fields x:num><rw:field id="KM3" src="KM3" nullValue="&nbsp;"> &Field </rw:field></td>
    <td class=fields x:str><rw:field id="LANE3" src="LANE3" nullValue="&nbsp;"> &Field </rw:field></td>
    <td class=fields x:str><rw:field id="IR_TYPE_DESC3" src="IR_TYPE_DESC3" nullValue="&nbsp;"> &Field </rw:field></td>
	<td class=fields x:str><rw:field id="LTM_ID3" src="LTM_ID3" nullValue="&nbsp;"> &Field </rw:field></td>
    <td class=fields x:num><rw:field id="IR_ID3" src="IR_ID3" nullValue="&nbsp;"> &Field </rw:field></td>   
    <td class=fields x:str><rw:field id="REMARKS3" src="REMARKS3" nullValue="&nbsp;"> &Field </rw:field></td>
   </tr>
  </rw:foreach>
 </table>
 <table><tr><td>&nbsp;</td></tr></table>
 <table border=1>
 <!-- Report Level Summary -->
 <tr>
  <td class="sum_fields" >No. of responded cases </td>
  <td class=sum_fields x:num><rw:field id="CS_TOTAL_CASE3" src="CS_TOTAL_CASE3" nullValue="&nbsp;"> &Field </rw:field></td>
 </tr>
 <tr>
 <td class="sum_fields" >No. of responded cases &lt= <rw:field id="P_RESPONSE4" src="RESPONSE4" nullValue="&nbsp;"> &Field </rw:field></td>
 <td class=sum_fields x:num><rw:field id="CS_TOT_LT3" src="CS_TOT_LT3" nullValue="&nbsp;"> &Field </rw:field></td>
 </tr>
 <tr>
 <td class="sum_fields" >No. of responded cases &gt <rw:field id="P1_RESPONSE4" src="RESPONSE4" nullValue="&nbsp;"> &Field </rw:field></td>
 <td class=sum_fields x:num><rw:field id="CS_TOT_GT3" src="CS_TOT_GT3" nullValue="&nbsp;"> &Field </rw:field></td>
 </tr>
 <tr>
 <td class="sum_fields" >Percentage of responded cases &lt= <rw:field id="P2_RESPONSE4" src="RESPONSE4" nullValue="&nbsp;"> &Field </rw:field></td>
 <td class=sum_fields x:num><rw:field id="CP_LT_PERCENT3" src="CP_LT_PERCENT3" nullValue="&nbsp;"> &Field </rw:field></td>
 </tr>
 <tr>
 <td class="sum_fields" >Percentage of responded cases &gt <rw:field id="P3_RESPONSE4" src="RESPONSE4" nullValue="&nbsp;"> &Field </rw:field></td>
 <td class=sum_fields x:num><rw:field id="CP_GT_PERCENT3" src="CP_GT_PERCENT3" nullValue="&nbsp;"> &Field </rw:field></td>
 </tr>
 <tr>
 <td class="sum_fields" >Total Response Time &lt= <rw:field id="P4_RESPONSE4" src="RESPONSE4" nullValue="&nbsp;"> &Field </rw:field></td>
 <td class=sum_fields x:num><rw:field id="CS_RSP_LT3" src="CS_RSP_LT3" nullValue="&nbsp;"> &Field </rw:field></td>
 </tr>
 <tr>
 <td class="sum_fields" >Total Response Time &gt <rw:field id="P5_RESPONSE4" src="RESPONSE4" nullValue="&nbsp;"> &Field </rw:field></td>
 <td class=sum_fields x:num><rw:field id="CS_RSP_GT3" src="CS_RSP_GT3" nullValue="&nbsp;"> &Field </rw:field></td>
 </tr>
 <tr>
 <td class="sum_fields" >Mean Response Time &lt= <rw:field id="P6_RESPONSE4" src="RESPONSE4" nullValue="&nbsp;"> &Field </rw:field></td>
 <td class=sum_fields x:num><rw:field id="CP_LT_MEAN3" src="CP_LT_MEAN3" nullValue="&nbsp;"> &Field </rw:field></td>
 </tr>  
 <tr>
 <td class="sum_fields" >Mean Response Time &gt <rw:field id="P7_RESPONSE4" src="RESPONSE4" nullValue="&nbsp;"> &Field </rw:field></td>
 <td class=sum_fields x:num><rw:field id="CP_GT_MEAN3" src="CP_GT_MEAN3" nullValue="&nbsp;"> &Field </rw:field></td>
 </tr> 
 <tr>
 <td class="sum_fields" >Average Response Time (min)</td>
 <td class=sum_fields x:num><rw:field id="CS_RSP_AVG3" src="CS_RSP_AVG3" nullValue="&nbsp;"> &Field </rw:field></td>
 </tr>   
 <tr>
 <td class="sum_fields" >Longest Response Time (min)</td>
  <td class=sum_fields x:num><rw:field id="CS_RSP_MAX3" src="CS_RSP_MAX3" nullValue="&nbsp;"> &Field </rw:field></td>
 </tr>  
 <tr>
 <td class="sum_fields" >No. of accidents responded</td>
  <td class=xl22 x:num ><rw:field id="CS_ACCIDENT3" src="CS_ACCIDENT3" nullValue="&nbsp;"> &Field </rw:field></td>
 </tr>  
 <tr>
 <td class="sum_fields" >No. of breakdowns responded</td>
  <td class=sum_fields x:num><rw:field id="CS_BKDN3" src="CS_BKDN3" nullValue="&nbsp;"> &Field </rw:field></td>
 </tr>   
 <tr>
 <td class="sum_fields" >No. of other cases responded</td>
  <td class=sum_fields x:num><rw:field id="CP_OTHER3" src="CP_OTHER3" nullValue="&nbsp;"> &Field </rw:field></td>
 </tr>   
</table>
<table><tr><td>&nbsp;</td></tr></table>

<table >
    
    <td class="common_heading" ><b> Segment 5 </b></td>
    <td class="common_heading" ><b> From (km) </b></td>
    <td class="common_heading" ><b> <rw:field id="s5startpoint5" src="startpoint5" nullValue="&nbsp;"> &Field </rw:field> </b></td>
    <td class="common_heading" ><b> To (km) </b></td>
    <td class="common_heading" ><b> <rw:field id="s5endpoint5" src="endpoint5" nullValue="&nbsp;"> &Field </rw:field> </b></td>
    <td class="common_heading" ><b> Response (mins) </b></td>
    <td class="common_heading" ><b> <rw:field id="s5RESPONSE5" src="RESPONSE5" nullValue="&nbsp;"> &Field </rw:field> </b></td>
    <td class="common_heading" ><b> Clearance (mins) </b></td>
    <td class="common_heading" ><b> <rw:field id="s5Clearance5" src="Clearance5" nullValue="&nbsp;"> &Field </rw:field> </b></td>
    
 <!-- Header -->
  <tr>
   <td class="common" ><b> Date </b></td>
   <td class="common" ><b> Notification Date/Time </b></td>
   <td class="common" ><b> Arrival Date/Time </b></td>
   <td class="common" ><b> Depart Date/Time </b></td>
   <td class="common" ><b> Response Time </b></td>
   <td class="common" ><b> Clearance Time </b></td>
   <td class="common" ><b> Location </b></td>
   <td class="common" ><b> Direction </b></td>
   <td class="common" ><b> KM Mark </b></td>
   <td class="common" ><b> Lane </b></td>
   <td class="common" ><b> Nature </b></td>
   <td class="common" ><b> Ltm Id </b></td>
   <td class="common" ><b> IR </b></td>
   <td class="common" ><b> Remarks </b></td>
  </tr>
 <!-- Body -->
  <rw:foreach id="G_DATE_TIME4" src="G_DATE_TIME4">
   <tr>
    <td class=fields x:str><rw:field id="DATE_TIME4" src="DATE_TIME4" nullValue="&nbsp;"> &Field </rw:field></td>
    <td class=fields x:str><rw:field id="CALLED4" src="CALLED4" nullValue="&nbsp;"> &Field </rw:field></td>
    <td class=fields x:str><rw:field id="ARRIVED4" src="ARRIVED4" nullValue="&nbsp;"> &Field </rw:field></td>
    <td class=fields x:str><rw:field id="CLEARED4" src="CLEARED4" nullValue="&nbsp;"> &Field </rw:field></td>
    <td class=fields x:num><rw:field id="RSP4" src="RSP4" nullValue="&nbsp;"> &Field </rw:field></td>
    <td class=fields x:num><rw:field id="CLR4" src="CLR4" nullValue="&nbsp;"> &Field </rw:field></td>
    <td class=fields x:str><rw:field id="EWAY_NAME4" src="EWAY_NAME4" nullValue="&nbsp;"> &Field </rw:field></td>
	<td class=fields x:str><rw:field id="DIR4" src="DIR4" nullValue="&nbsp;"> &Field </rw:field></td>
    <td class=fields x:num><rw:field id="KM4" src="KM4" nullValue="&nbsp;"> &Field </rw:field></td>
    <td class=fields x:str><rw:field id="LANE4" src="LANE4" nullValue="&nbsp;"> &Field </rw:field></td>
    <td class=fields x:str><rw:field id="IR_TYPE_DESC4" src="IR_TYPE_DESC4" nullValue="&nbsp;"> &Field </rw:field></td>
	<td class=fields x:str><rw:field id="LTM_ID4" src="LTM_ID4" nullValue="&nbsp;"> &Field </rw:field></td>
    <td class=fields x:num><rw:field id="IR_ID4" src="IR_ID4" nullValue="&nbsp;"> &Field </rw:field></td>   
    <td class=fields x:str><rw:field id="REMARKS4" src="REMARKS4" nullValue="&nbsp;"> &Field </rw:field></td>
   </tr>
  </rw:foreach>
 </table >
 <table><tr><td>&nbsp;</td></tr></table>
 <table border=1>
 <!-- Report Level Summary -->
 <tr>
  <td class="sum_fields" >No. of responded cases </td>
  <td class=sum_fields x:num><rw:field id="CS_TOTAL_CASE4" src="CS_TOTAL_CASE4" nullValue="&nbsp;"> &Field </rw:field></td>
 </tr>
 <tr>
 <td class="sum_fields" >No. of responded cases &lt= <rw:field id="P_RESPONSE5" src="RESPONSE5" nullValue="&nbsp;"> &Field </rw:field></td>
 <td class=sum_fields x:num><rw:field id="CS_TOT_LT4" src="CS_TOT_LT4" nullValue="&nbsp;"> &Field </rw:field></td>
 </tr>
 <tr>
 <td class="sum_fields" >No. of responded cases &gt <rw:field id="P1_RESPONSE5" src="RESPONSE5" nullValue="&nbsp;"> &Field </rw:field></td>
 <td class=sum_fields x:num><rw:field id="CS_TOT_GT4" src="CS_TOT_GT4" nullValue="&nbsp;"> &Field </rw:field></td>
 </tr>
 <tr>
 <td class="sum_fields" >Percentage of responded cases &lt= <rw:field id="P2_RESPONSE5" src="RESPONSE5" nullValue="&nbsp;"> &Field </rw:field></td>
 <td class=sum_fields x:num><rw:field id="CP_LT_PERCENT4" src="CP_LT_PERCENT4" nullValue="&nbsp;"> &Field </rw:field></td>
 </tr>
 <tr>
 <td class="sum_fields" >Percentage of responded cases &gt <rw:field id="P3_RESPONSE5" src="RESPONSE5" nullValue="&nbsp;"> &Field </rw:field></td>
 <td class=sum_fields x:num><rw:field id="CP_GT_PERCENT4" src="CP_GT_PERCENT4" nullValue="&nbsp;"> &Field </rw:field></td>
 </tr>
 <tr>
 <td class="sum_fields" >Total Response Time &lt= <rw:field id="P4_RESPONSE5" src="RESPONSE5" nullValue="&nbsp;"> &Field </rw:field></td>
 <td class=sum_fields x:num><rw:field id="CS_RSP_LT4" src="CS_RSP_LT4" nullValue="&nbsp;"> &Field </rw:field></td>
 </tr>
 <tr>
 <td class="sum_fields" >Total Response Time &gt <rw:field id="P5_RESPONSE5" src="RESPONSE5" nullValue="&nbsp;"> &Field </rw:field></td>
 <td class=sum_fields x:num><rw:field id="CS_RSP_GT4" src="CS_RSP_GT4" nullValue="&nbsp;"> &Field </rw:field></td>
 </tr>
 <tr>
 <td class="sum_fields" >Mean Response Time &lt= <rw:field id="P6_RESPONSE5" src="RESPONSE5" nullValue="&nbsp;"> &Field </rw:field></td>
 <td class=sum_fields x:num><rw:field id="CP_LT_MEAN4" src="CP_LT_MEAN4" nullValue="&nbsp;"> &Field </rw:field></td>
 </tr>  
 <tr>
 <td class="sum_fields" >Mean Response Time &gt <rw:field id="P7_RESPONSE5" src="RESPONSE5" nullValue="&nbsp;"> &Field </rw:field></td>
 <td class=sum_fields x:num><rw:field id="CP_GT_MEAN4" src="CP_GT_MEAN4" nullValue="&nbsp;"> &Field </rw:field></td>
 </tr> 
 <tr>
 <td class="sum_fields" >Average Response Time (min)</td>
 <td class=sum_fields x:num><rw:field id="CS_RSP_AVG4" src="CS_RSP_AVG4" nullValue="&nbsp;"> &Field </rw:field></td>
 </tr>   
 <tr>
 <td class="sum_fields" >Longest Response Time (min)</td>
  <td class=sum_fields x:num><rw:field id="CS_RSP_MAX4" src="CS_RSP_MAX4" nullValue="&nbsp;"> &Field </rw:field></td>
 </tr>  
 <tr>
 <td class="sum_fields" >No. of accidents responded</td>
  <td class=sum_fields x:num><rw:field id="CS_ACCIDENT4" src="CS_ACCIDENT4" nullValue="&nbsp;"> &Field </rw:field></td>
 </tr>  
 <tr>
 <td class="sum_fields" >No. of breakdowns responded</td>
  <td class=sum_fields x:num><rw:field id="CS_BKDN4" src="CS_BKDN4" nullValue="&nbsp;"> &Field </rw:field></td>
 </tr>   
 <tr>
 <td class="sum_fields" >No. of other cases responded</td>
  <td class=sum_fields x:num><rw:field id="CP_OTHER4" src="CP_OTHER4" nullValue="&nbsp;"> &Field </rw:field></td>
 </tr>   
</table>
<table><tr><td>&nbsp;</td></tr></table>
</body>
</html>
</rw:report> 

