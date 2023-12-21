<%@ taglib uri="/WEB-INF/lib/reports_tld.jar" prefix="rw" %>
<%@ page language="java" import="java.io.*" errorPage="/rwerror.jsp" session="false" %>
<%@ page contentType="application/vnd.ms-excel"%>
<rw:report id="report">
<rw:objects id="objects">
<?xml version="1.0" encoding="WINDOWS-1252" ?>
<report name="EMAS_ELS_OtherInfo" DTDVersion="9.0.2.0.10"
 beforeReportTrigger="beforereport">
  <xmlSettings xmlTag="EMAS2.1_ZCHA" xmlPrologType="text">
  <![CDATA[<?xml version="1.0" encoding="&Encoding"?>]]>
  </xmlSettings>
  <data>
    <userParameter name="P_SELECTEDMONTH" datatype="character" width="40"
     initialValue="200408" inputMask="DD/MM/RRRR" defaultWidth="0"
     defaultHeight="0"/>
    <userParameter name="P_SELECTEDROAD" datatype="character" width="40"
     initialValue="AYE" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_SELECTEDSDATE" datatype="character" width="40"
     precision="10" initialValue="20040801" defaultWidth="0" defaultHeight="0"
    />
    <userParameter name="P_SELECTEDEDATE" datatype="character" width="40"
     precision="10" initialValue="20040810" defaultWidth="0" defaultHeight="0"
    />
    <userParameter name="P_STARTPOINT1" datatype="number" precision="10"
     initialValue="0.50" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_ENDPOINT1" datatype="number" precision="10"
     initialValue="4.25" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_STARTPOINT2" datatype="number" precision="10"
     initialValue="4.25" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_ENDPOINT2" datatype="number" precision="10"
     initialValue="6.50" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_STARTPOINT3" datatype="number" precision="10"
     initialValue="6.50" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_ENDPOINT3" datatype="number" precision="10"
     initialValue="8.00" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_STARTPOINT4" datatype="number" precision="10"
     initialValue="8.00" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_ENDPOINT4" datatype="number" precision="10"
     initialValue="12.00" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_STARTPOINT5" datatype="number" precision="10"
     initialValue="12.00" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_ENDPOINT5" datatype="number" precision="10"
     initialValue="16.00" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_RESPONSE1" datatype="number" precision="10"
     initialValue="12" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_CLEARANCE1" datatype="number" precision="10"
     initialValue="15" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_RESPONSE2" datatype="number" precision="10"
     initialValue="10" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_CLEARANCE2" datatype="number" precision="10"
     initialValue="12" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_RESPONSE3" datatype="number" precision="10"
     initialValue="12" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_CLEARANCE3" datatype="number" precision="10"
     initialValue="14" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_RESPONSE4" datatype="number" precision="10"
     initialValue="13" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_CLEARANCE4" datatype="number" precision="10"
     initialValue="15" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_RESPONSE5" datatype="number" precision="10"
     initialValue="14" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_CLEARANCE5" datatype="number" precision="10"
     initialValue="17" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="XML_HTTPS" datatype="character"
     pluginClass="oracle.reports.plugin.datasource.xmlpds.XMLDataSourceFactory"
     width="255" defaultWidth="0" defaultHeight="0" display="no"/>
    <dataSource name="Q_1">
      <select canParse="no">
      <![CDATA[select rownum, date_time,ir_id,els_id,rdwk,obs,misc,called,arrived,resp_time,departure,clear_time, detail
from (
SELECT
to_char(EMAS_ELS_OTHERINFO.DATE_TIME,'dd/mm/yyyy') date_time, 

EMAS_ELS_OTHERINFO.IR_ID, EMAS_ELS_OTHERINFO.ELS_ID as els_id, 

decode(EMAS_ELS_OTHERINFO.RDWK,null,0,1) RDWK,

decode(EMAS_ELS_OTHERINFO.OBS,null,0,1) OBS, 

decode(EMAS_ELS_OTHERINFO.MISC,null,0,1) MISC, 

to_char(EMAS_ELS_OTHERINFO.CALLED,'hh24:mi') called, 

to_char(EMAS_ELS_OTHERINFO.ARRIVED, 'hh24:mi') arrived,

EMAS_ELS_OTHERINFO.response as resp_time,

to_char(EMAS_ELS_OTHERINFO.DEPARTURE,'hh24:mi') departure, 

EMAS_ELS_OTHERINFO.clearance as clear_time, 

EMAS_ELS_OTHERINFO.DETAIL
 
FROM EMAS_ELS_OTHERINFO  

where (EMAS_ELS_OTHERINFO.date_time >= to_date(:p_selectedsdate,'YYYYMMDD') 
and EMAS_ELS_OTHERINFO.date_time < to_date(:p_selectededate,'YYYYMMDD') )    
and EMAS_ELS_OTHERINFO.eway_name=:p_selectedroad 
and (EMAS_ELS_OTHERINFO.DN_POINT >= :p_startpoint1 
and EMAS_ELS_OTHERINFO.DN_POINT <= :p_endpoint1)  

order by date_time,ir_id
)]]>
      </select>
      <displayInfo x="0.30225" y="0.06262" width="0.69995" height="0.19995"/>
      <group name="G_rownum">
        <displayInfo x="0.18726" y="0.62500" width="1.30225" height="2.65234"
        />
        <dataItem name="DETAIL" datatype="vchar2" columnOrder="48" width="200"
         defaultWidth="100000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Detail">
          <dataDescriptor expression="DETAIL" descriptiveExpression="DETAIL"
           order="13" width="200"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="rownum" oracleDatatype="number" columnOrder="36"
         width="22" defaultWidth="90000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Rownum">
          <dataDescriptor expression="ROWNUM" descriptiveExpression="ROWNUM"
           order="1" oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="date_time" datatype="vchar2" columnOrder="37"
         defaultWidth="100000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Date Time">
          <dataDescriptor expression="DATE_TIME"
           descriptiveExpression="DATE_TIME" order="2" width="10"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="IR_ID" oracleDatatype="number" columnOrder="38"
         width="22" defaultWidth="110000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Ir Id">
          <dataDescriptor expression="IR_ID" descriptiveExpression="IR_ID"
           order="3" oracleDatatype="number" width="22" precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="ELS_ID" datatype="vchar2" columnOrder="39" width="20"
         defaultWidth="100000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Els Id">
          <dataDescriptor expression="ELS_ID" descriptiveExpression="ELS_ID"
           order="4" width="20"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="RDWK" oracleDatatype="number" columnOrder="40"
         width="2" defaultWidth="10000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Rdwk">
          <dataDescriptor expression="RDWK" descriptiveExpression="RDWK"
           order="5" oracleDatatype="number" width="2" scale="-127"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="OBS" oracleDatatype="number" columnOrder="41"
         width="2" defaultWidth="10000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Obs">
          <dataDescriptor expression="OBS" descriptiveExpression="OBS"
           order="6" oracleDatatype="number" width="2" scale="-127"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="MISC" oracleDatatype="number" columnOrder="42"
         width="2" defaultWidth="10000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Misc">
          <dataDescriptor expression="MISC" descriptiveExpression="MISC"
           order="7" oracleDatatype="number" width="2" scale="-127"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="called" datatype="vchar2" columnOrder="43" width="5"
         defaultWidth="50000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Called">
          <dataDescriptor expression="CALLED" descriptiveExpression="CALLED"
           order="8" width="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="arrived" datatype="vchar2" columnOrder="44" width="5"
         defaultWidth="50000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Arrived">
          <dataDescriptor expression="ARRIVED" descriptiveExpression="ARRIVED"
           order="9" width="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="resp_time" oracleDatatype="number" columnOrder="45"
         width="22" defaultWidth="90000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Resp Time">
          <dataDescriptor expression="RESP_TIME"
           descriptiveExpression="RESP_TIME" order="10"
           oracleDatatype="number" width="22" precision="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="departure" datatype="vchar2" columnOrder="46"
         width="5" defaultWidth="50000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Departure">
          <dataDescriptor expression="DEPARTURE"
           descriptiveExpression="DEPARTURE" order="11" width="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="clear_time" oracleDatatype="number" columnOrder="47"
         width="22" defaultWidth="90000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Clear Time">
          <dataDescriptor expression="CLEAR_TIME"
           descriptiveExpression="CLEAR_TIME" order="12"
           oracleDatatype="number" width="22" precision="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <formula name="CF_total" source="cf_totalformula" datatype="number"
         width="20" precision="10" defaultWidth="120000" defaultHeight="10000"
         columnFlags="16" defaultLabel="Cf Total" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
      </group>
    </dataSource>
    <dataSource name="Q_2">
      <select canParse="no">
      <![CDATA[select rownum, date_time,ir_id,els_id,rdwk,obs,misc,called,arrived,resp_time,departure,clear_time, detail
from (
SELECT
to_char(EMAS_ELS_OTHERINFO.DATE_TIME,'dd/mm/yyyy') date_time, 

EMAS_ELS_OTHERINFO.IR_ID, EMAS_ELS_OTHERINFO.ELS_ID as els_id, 

decode(EMAS_ELS_OTHERINFO.RDWK,null,0,1) RDWK,

decode(EMAS_ELS_OTHERINFO.OBS,null,0,1) OBS, 

decode(EMAS_ELS_OTHERINFO.MISC,null,0,1) MISC, 

to_char(EMAS_ELS_OTHERINFO.CALLED,'hh24:mi') called, 

to_char(EMAS_ELS_OTHERINFO.ARRIVED, 'hh24:mi') arrived,

EMAS_ELS_OTHERINFO.response as resp_time,

to_char(EMAS_ELS_OTHERINFO.DEPARTURE,'hh24:mi') departure, 

EMAS_ELS_OTHERINFO.clearance as clear_time, 

EMAS_ELS_OTHERINFO.DETAIL
 
FROM EMAS_ELS_OTHERINFO 

where (EMAS_ELS_OTHERINFO.date_time >= to_date(:p_selectedsdate,'YYYYMMDD') 
and EMAS_ELS_OTHERINFO.date_time < to_date(:p_selectededate,'YYYYMMDD') )   
and EMAS_ELS_OTHERINFO.eway_name=:p_selectedroad 
and (EMAS_ELS_OTHERINFO.DN_POINT > :p_startpoint2 
and EMAS_ELS_OTHERINFO.DN_POINT <= :p_endpoint2)

order by date_time,ir_id
)]]>
      </select>
      <displayInfo x="1.92725" y="0.07288" width="0.71875" height="0.20825"/>
      <group name="G_ROWNUM1">
        <displayInfo x="1.63293" y="0.62500" width="1.35876" height="2.65234"
        />
        <dataItem name="ROWNUM1" oracleDatatype="number" columnOrder="50"
         width="22" defaultWidth="90000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Rownum1">
          <dataDescriptor expression="ROWNUM" descriptiveExpression="ROWNUM"
           order="1" oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="DATE_TIME1" datatype="vchar2" columnOrder="51"
         defaultWidth="100000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Date Time1">
          <dataDescriptor expression="DATE_TIME"
           descriptiveExpression="DATE_TIME" order="2" width="10"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="IR_ID1" oracleDatatype="number" columnOrder="52"
         width="22" defaultWidth="110000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Ir Id1">
          <dataDescriptor expression="IR_ID" descriptiveExpression="IR_ID"
           order="3" oracleDatatype="number" width="22" precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="ELS_ID1" datatype="vchar2" columnOrder="53" width="20"
         defaultWidth="100000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Els Id1">
          <dataDescriptor expression="ELS_ID" descriptiveExpression="ELS_ID"
           order="4" width="20"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="RDWK1" oracleDatatype="number" columnOrder="54"
         width="2" defaultWidth="10000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Rdwk1">
          <dataDescriptor expression="RDWK" descriptiveExpression="RDWK"
           order="5" oracleDatatype="number" width="2" scale="-127"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="OBS1" oracleDatatype="number" columnOrder="55"
         width="2" defaultWidth="10000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Obs1">
          <dataDescriptor expression="OBS" descriptiveExpression="OBS"
           order="6" oracleDatatype="number" width="2" scale="-127"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="MISC1" oracleDatatype="number" columnOrder="56"
         width="2" defaultWidth="10000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Misc1">
          <dataDescriptor expression="MISC" descriptiveExpression="MISC"
           order="7" oracleDatatype="number" width="2" scale="-127"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CALLED1" datatype="vchar2" columnOrder="57" width="5"
         defaultWidth="50000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Called1">
          <dataDescriptor expression="CALLED" descriptiveExpression="CALLED"
           order="8" width="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="ARRIVED1" datatype="vchar2" columnOrder="58" width="5"
         defaultWidth="50000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Arrived1">
          <dataDescriptor expression="ARRIVED" descriptiveExpression="ARRIVED"
           order="9" width="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="RESP_TIME1" oracleDatatype="number" columnOrder="59"
         width="22" defaultWidth="40000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Resp Time1">
          <dataDescriptor expression="RESP_TIME"
           descriptiveExpression="RESP_TIME" order="10"
           oracleDatatype="number" width="22" precision="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="DEPARTURE1" datatype="vchar2" columnOrder="60"
         width="5" defaultWidth="50000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Departure1">
          <dataDescriptor expression="DEPARTURE"
           descriptiveExpression="DEPARTURE" order="11" width="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CLEAR_TIME1" oracleDatatype="number" columnOrder="61"
         width="22" defaultWidth="40000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Clear Time1">
          <dataDescriptor expression="CLEAR_TIME"
           descriptiveExpression="CLEAR_TIME" order="12"
           oracleDatatype="number" width="22" precision="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="DETAIL1" datatype="vchar2" columnOrder="62"
         width="200" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Detail1">
          <dataDescriptor expression="DETAIL" descriptiveExpression="DETAIL"
           order="13" width="200"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <formula name="CF_total1" source="cf_1formula" datatype="number"
         width="20" precision="10" defaultWidth="120000" defaultHeight="10000"
         columnFlags="16" defaultLabel="Cf Total1" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
      </group>
    </dataSource>
    <dataSource name="Q_3">
      <select canParse="no">
      <![CDATA[select rownum, date_time,ir_id,els_id,rdwk,obs,misc,called,arrived,resp_time,departure,clear_time, detail
from (
SELECT
to_char(EMAS_ELS_OTHERINFO.DATE_TIME,'dd/mm/yyyy') date_time, 

EMAS_ELS_OTHERINFO.IR_ID, EMAS_ELS_OTHERINFO.ELS_ID as els_id, 

decode(EMAS_ELS_OTHERINFO.RDWK,null,0,1) RDWK,

decode(EMAS_ELS_OTHERINFO.OBS,null,0,1) OBS, 

decode(EMAS_ELS_OTHERINFO.MISC,null,0,1) MISC, 

to_char(EMAS_ELS_OTHERINFO.CALLED,'hh24:mi') called, 

to_char(EMAS_ELS_OTHERINFO.ARRIVED, 'hh24:mi') arrived,

EMAS_ELS_OTHERINFO.response as resp_time,

to_char(EMAS_ELS_OTHERINFO.DEPARTURE,'hh24:mi') departure, 

EMAS_ELS_OTHERINFO.clearance as clear_time, 

EMAS_ELS_OTHERINFO.DETAIL
 
FROM EMAS_ELS_OTHERINFO 

where (EMAS_ELS_OTHERINFO.date_time >= to_date(:p_selectedsdate,'YYYYMMDD') 
and EMAS_ELS_OTHERINFO.date_time < to_date(:p_selectededate,'YYYYMMDD') )  
and EMAS_ELS_OTHERINFO.eway_name=:p_selectedroad 
and (EMAS_ELS_OTHERINFO.DN_POINT > :p_startpoint3 
and EMAS_ELS_OTHERINFO.DN_POINT <= :p_endpoint3)  

order by date_time,ir_id
)]]>
      </select>
      <displayInfo x="3.41650" y="0.05212" width="0.69995" height="0.19995"/>
      <group name="G_ROWNUM2">
        <displayInfo x="3.13940" y="0.62695" width="1.35876" height="2.65234"
        />
        <dataItem name="ROWNUM2" oracleDatatype="number" columnOrder="64"
         width="22" defaultWidth="90000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Rownum2">
          <dataDescriptor expression="ROWNUM" descriptiveExpression="ROWNUM"
           order="1" oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="DATE_TIME2" datatype="vchar2" columnOrder="65"
         defaultWidth="100000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Date Time2">
          <dataDescriptor expression="DATE_TIME"
           descriptiveExpression="DATE_TIME" order="2" width="10"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="IR_ID2" oracleDatatype="number" columnOrder="66"
         width="22" defaultWidth="110000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Ir Id2">
          <dataDescriptor expression="IR_ID" descriptiveExpression="IR_ID"
           order="3" oracleDatatype="number" width="22" precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="ELS_ID2" datatype="vchar2" columnOrder="67" width="20"
         defaultWidth="100000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Els Id2">
          <dataDescriptor expression="ELS_ID" descriptiveExpression="ELS_ID"
           order="4" width="20"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="RDWK2" oracleDatatype="number" columnOrder="68"
         width="2" defaultWidth="20000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Rdwk2">
          <dataDescriptor expression="RDWK" descriptiveExpression="RDWK"
           order="5" oracleDatatype="number" width="2" scale="-127"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="OBS2" oracleDatatype="number" columnOrder="69"
         width="2" defaultWidth="20000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Obs2">
          <dataDescriptor expression="OBS" descriptiveExpression="OBS"
           order="6" oracleDatatype="number" width="2" scale="-127"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="MISC2" oracleDatatype="number" columnOrder="70"
         width="2" defaultWidth="20000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Misc2">
          <dataDescriptor expression="MISC" descriptiveExpression="MISC"
           order="7" oracleDatatype="number" width="2" scale="-127"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CALLED2" datatype="vchar2" columnOrder="71" width="5"
         defaultWidth="50000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Called2">
          <dataDescriptor expression="CALLED" descriptiveExpression="CALLED"
           order="8" width="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="ARRIVED2" datatype="vchar2" columnOrder="72" width="5"
         defaultWidth="50000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Arrived2">
          <dataDescriptor expression="ARRIVED" descriptiveExpression="ARRIVED"
           order="9" width="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="RESP_TIME2" oracleDatatype="number" columnOrder="73"
         width="22" defaultWidth="40000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Resp Time2">
          <dataDescriptor expression="RESP_TIME"
           descriptiveExpression="RESP_TIME" order="10"
           oracleDatatype="number" width="22" precision="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="DEPARTURE2" datatype="vchar2" columnOrder="74"
         width="5" defaultWidth="50000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Departure2">
          <dataDescriptor expression="DEPARTURE"
           descriptiveExpression="DEPARTURE" order="11" width="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CLEAR_TIME2" oracleDatatype="number" columnOrder="75"
         width="22" defaultWidth="40000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Clear Time2">
          <dataDescriptor expression="CLEAR_TIME"
           descriptiveExpression="CLEAR_TIME" order="12"
           oracleDatatype="number" width="22" precision="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="DETAIL2" datatype="vchar2" columnOrder="76"
         width="200" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Detail2">
          <dataDescriptor expression="DETAIL" descriptiveExpression="DETAIL"
           order="13" width="200"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <formula name="CF_total2" source="cf_2formula" datatype="number"
         width="20" precision="10" defaultWidth="120000" defaultHeight="10000"
         columnFlags="16" defaultLabel="Cf Total2" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
      </group>
    </dataSource>
    <dataSource name="Q_4">
      <select canParse="no">
      <![CDATA[select rownum, date_time,ir_id,els_id,rdwk,obs,misc,called,arrived,resp_time,departure,clear_time, detail
from (
SELECT
to_char(EMAS_ELS_OTHERINFO.DATE_TIME,'dd/mm/yyyy') date_time, 

EMAS_ELS_OTHERINFO.IR_ID, EMAS_ELS_OTHERINFO.ELS_ID as els_id, 

decode(EMAS_ELS_OTHERINFO.RDWK,null,0,1) RDWK,

decode(EMAS_ELS_OTHERINFO.OBS,null,0,1) OBS, 

decode(EMAS_ELS_OTHERINFO.MISC,null,0,1) MISC, 

to_char(EMAS_ELS_OTHERINFO.CALLED,'hh24:mi') called, 

to_char(EMAS_ELS_OTHERINFO.ARRIVED, 'hh24:mi') arrived,

EMAS_ELS_OTHERINFO.response as resp_time,

to_char(EMAS_ELS_OTHERINFO.DEPARTURE,'hh24:mi') departure, 

EMAS_ELS_OTHERINFO.clearance as clear_time, 

EMAS_ELS_OTHERINFO.DETAIL
 
FROM EMAS_ELS_OTHERINFO 

where (EMAS_ELS_OTHERINFO.date_time >= to_date(:p_selectedsdate,'YYYYMMDD') 
and EMAS_ELS_OTHERINFO.date_time < to_date(:p_selectededate,'YYYYMMDD') )    
and EMAS_ELS_OTHERINFO.eway_name=:p_selectedroad 
and (EMAS_ELS_OTHERINFO.DN_POINT > :p_startpoint4 
and EMAS_ELS_OTHERINFO.DN_POINT <= :p_endpoint4)  

order by date_time,ir_id
)]]>
      </select>
      <displayInfo x="4.91663" y="0.05200" width="0.69995" height="0.19995"/>
      <group name="G_ROWNUM3">
        <displayInfo x="4.63953" y="0.63745" width="1.35876" height="2.65234"
        />
        <dataItem name="ROWNUM3" oracleDatatype="number" columnOrder="78"
         width="22" defaultWidth="90000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Rownum3">
          <dataDescriptor expression="ROWNUM" descriptiveExpression="ROWNUM"
           order="1" oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="DATE_TIME3" datatype="vchar2" columnOrder="79"
         defaultWidth="100000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Date Time3">
          <dataDescriptor expression="DATE_TIME"
           descriptiveExpression="DATE_TIME" order="2" width="10"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="IR_ID3" oracleDatatype="number" columnOrder="80"
         width="22" defaultWidth="110000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Ir Id3">
          <dataDescriptor expression="IR_ID" descriptiveExpression="IR_ID"
           order="3" oracleDatatype="number" width="22" precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="ELS_ID3" datatype="vchar2" columnOrder="81" width="20"
         defaultWidth="100000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Els Id3">
          <dataDescriptor expression="ELS_ID" descriptiveExpression="ELS_ID"
           order="4" width="20"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="RDWK3" oracleDatatype="number" columnOrder="82"
         width="2" defaultWidth="20000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Rdwk3">
          <dataDescriptor expression="RDWK" descriptiveExpression="RDWK"
           order="5" oracleDatatype="number" width="2" scale="-127"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="OBS3" oracleDatatype="number" columnOrder="83"
         width="2" defaultWidth="20000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Obs3">
          <dataDescriptor expression="OBS" descriptiveExpression="OBS"
           order="6" oracleDatatype="number" width="2" scale="-127"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="MISC3" oracleDatatype="number" columnOrder="84"
         width="2" defaultWidth="20000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Misc3">
          <dataDescriptor expression="MISC" descriptiveExpression="MISC"
           order="7" oracleDatatype="number" width="2" scale="-127"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CALLED3" datatype="vchar2" columnOrder="85" width="5"
         defaultWidth="50000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Called3">
          <dataDescriptor expression="CALLED" descriptiveExpression="CALLED"
           order="8" width="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="ARRIVED3" datatype="vchar2" columnOrder="86" width="5"
         defaultWidth="50000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Arrived3">
          <dataDescriptor expression="ARRIVED" descriptiveExpression="ARRIVED"
           order="9" width="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="RESP_TIME3" oracleDatatype="number" columnOrder="87"
         width="22" defaultWidth="40000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Resp Time3">
          <dataDescriptor expression="RESP_TIME"
           descriptiveExpression="RESP_TIME" order="10"
           oracleDatatype="number" width="22" precision="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="DEPARTURE3" datatype="vchar2" columnOrder="88"
         width="5" defaultWidth="50000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Departure3">
          <dataDescriptor expression="DEPARTURE"
           descriptiveExpression="DEPARTURE" order="11" width="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CLEAR_TIME3" oracleDatatype="number" columnOrder="89"
         width="22" defaultWidth="40000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Clear Time3">
          <dataDescriptor expression="CLEAR_TIME"
           descriptiveExpression="CLEAR_TIME" order="12"
           oracleDatatype="number" width="22" precision="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="DETAIL3" datatype="vchar2" columnOrder="90"
         width="200" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Detail3">
          <dataDescriptor expression="DETAIL" descriptiveExpression="DETAIL"
           order="13" width="200"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <formula name="CF_total3" source="cf_total3formula" datatype="number"
         width="20" precision="10" defaultWidth="120000" defaultHeight="10000"
         columnFlags="16" defaultLabel="Cf Total3" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
      </group>
    </dataSource>
    <dataSource name="Q_5">
      <select canParse="no">
      <![CDATA[select rownum, date_time,ir_id,els_id,rdwk,obs,misc,called,arrived,resp_time,departure,clear_time, detail
from (
SELECT
to_char(EMAS_ELS_OTHERINFO.DATE_TIME,'dd/mm/yyyy') date_time, 

EMAS_ELS_OTHERINFO.IR_ID, EMAS_ELS_OTHERINFO.ELS_ID as els_id, 

decode(EMAS_ELS_OTHERINFO.RDWK,null,0,1) RDWK,

decode(EMAS_ELS_OTHERINFO.OBS,null,0,1) OBS, 

decode(EMAS_ELS_OTHERINFO.MISC,null,0,1) MISC, 

to_char(EMAS_ELS_OTHERINFO.CALLED,'hh24:mi') called, 

to_char(EMAS_ELS_OTHERINFO.ARRIVED, 'hh24:mi') arrived,

EMAS_ELS_OTHERINFO.response as resp_time,

to_char(EMAS_ELS_OTHERINFO.DEPARTURE,'hh24:mi') departure, 

EMAS_ELS_OTHERINFO.clearance as clear_time, 

EMAS_ELS_OTHERINFO.DETAIL
 
FROM EMAS_ELS_OTHERINFO 

where (EMAS_ELS_OTHERINFO.date_time >= to_date(:p_selectedsdate,'YYYYMMDD') 
and EMAS_ELS_OTHERINFO.date_time < to_date(:p_selectededate,'YYYYMMDD') )   
and EMAS_ELS_OTHERINFO.eway_name=:p_selectedroad 
and (EMAS_ELS_OTHERINFO.DN_POINT > :p_startpoint5 
and EMAS_ELS_OTHERINFO.DN_POINT <= :p_endpoint5)  

order by date_time,ir_id
)]]>
      </select>
      <displayInfo x="6.38525" y="0.06250" width="0.69995" height="0.19995"/>
      <group name="G_ROWNUM4">
        <displayInfo x="6.17065" y="0.62708" width="1.35876" height="2.65234"
        />
        <dataItem name="ROWNUM4" oracleDatatype="number" columnOrder="92"
         width="22" defaultWidth="90000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Rownum4">
          <dataDescriptor expression="ROWNUM" descriptiveExpression="ROWNUM"
           order="1" oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="DATE_TIME4" datatype="vchar2" columnOrder="93"
         defaultWidth="100000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Date Time4">
          <dataDescriptor expression="DATE_TIME"
           descriptiveExpression="DATE_TIME" order="2" width="10"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="IR_ID4" oracleDatatype="number" columnOrder="94"
         width="22" defaultWidth="110000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Ir Id4">
          <dataDescriptor expression="IR_ID" descriptiveExpression="IR_ID"
           order="3" oracleDatatype="number" width="22" precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="ELS_ID4" datatype="vchar2" columnOrder="95" width="20"
         defaultWidth="100000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Els Id4">
          <dataDescriptor expression="ELS_ID" descriptiveExpression="ELS_ID"
           order="4" width="20"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="RDWK4" oracleDatatype="number" columnOrder="96"
         width="2" defaultWidth="20000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Rdwk4">
          <dataDescriptor expression="RDWK" descriptiveExpression="RDWK"
           order="5" oracleDatatype="number" width="2" scale="-127"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="OBS4" oracleDatatype="number" columnOrder="97"
         width="2" defaultWidth="20000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Obs4">
          <dataDescriptor expression="OBS" descriptiveExpression="OBS"
           order="6" oracleDatatype="number" width="2" scale="-127"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="MISC4" oracleDatatype="number" columnOrder="98"
         width="2" defaultWidth="20000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Misc4">
          <dataDescriptor expression="MISC" descriptiveExpression="MISC"
           order="7" oracleDatatype="number" width="2" scale="-127"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CALLED4" datatype="vchar2" columnOrder="99" width="5"
         defaultWidth="50000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Called4">
          <dataDescriptor expression="CALLED" descriptiveExpression="CALLED"
           order="8" width="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="ARRIVED4" datatype="vchar2" columnOrder="100"
         width="5" defaultWidth="50000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Arrived4">
          <dataDescriptor expression="ARRIVED" descriptiveExpression="ARRIVED"
           order="9" width="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="RESP_TIME4" oracleDatatype="number" columnOrder="101"
         width="22" defaultWidth="40000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Resp Time4">
          <dataDescriptor expression="RESP_TIME"
           descriptiveExpression="RESP_TIME" order="10"
           oracleDatatype="number" width="22" precision="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="DEPARTURE4" datatype="vchar2" columnOrder="102"
         width="5" defaultWidth="50000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Departure4">
          <dataDescriptor expression="DEPARTURE"
           descriptiveExpression="DEPARTURE" order="11" width="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CLEAR_TIME4" oracleDatatype="number" columnOrder="103"
         width="22" defaultWidth="40000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Clear Time4">
          <dataDescriptor expression="CLEAR_TIME"
           descriptiveExpression="CLEAR_TIME" order="12"
           oracleDatatype="number" width="22" precision="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="DETAIL4" datatype="vchar2" columnOrder="104"
         width="200" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Detail4">
          <dataDescriptor expression="DETAIL" descriptiveExpression="DETAIL"
           order="13" width="200"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <formula name="CF_total4" source="cf_total4formula" datatype="number"
         width="20" precision="10" defaultWidth="120000" defaultHeight="10000"
         columnFlags="16" defaultLabel="Cf Total4" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
      </group>
    </dataSource>
    <summary name="CS_total1" source="CF_total1" function="sum" width="20"
     precision="10" reset="report" compute="report" defaultWidth="0"
     defaultHeight="0" columnFlags="8" defaultLabel="Cs Total1">
      <displayInfo x="0.09363" y="4.25000" width="0.79993" height="0.19995"/>
    </summary>
    <formula name="CF_Calculation1" source="cf_calculation1formula"
     datatype="number" width="20" precision="10" defaultWidth="0"
     defaultHeight="0" columnFlags="16" breakOrder="none">
      <displayInfo x="0.09375" y="4.47913" width="0.97913" height="0.20837"/>
    </formula>
    <summary name="CS_total3" source="CF_total3" function="sum" width="20"
     precision="10" reset="report" compute="report" defaultWidth="0"
     defaultHeight="0" columnFlags="8" defaultLabel="Cs Total3">
      <displayInfo x="0.09375" y="5.60425" width="0.79993" height="0.19995"/>
    </summary>
    <formula name="CF_Calculation3" source="cf_calculation3formula"
     datatype="number" width="20" precision="10" defaultWidth="0"
     defaultHeight="0" columnFlags="16" breakOrder="none">
      <displayInfo x="0.09375" y="5.83337" width="0.98962" height="0.19995"/>
    </formula>
    <summary name="CS_total4" source="CF_total4" function="sum" width="20"
     precision="10" reset="report" compute="report" defaultWidth="0"
     defaultHeight="0" columnFlags="8" defaultLabel="Cs Total4">
      <displayInfo x="0.10413" y="6.29163" width="0.79993" height="0.19995"/>
    </summary>
    <formula name="CF_Calculation4" source="cf_calculation4formula"
     datatype="number" width="20" precision="10" defaultWidth="0"
     defaultHeight="0" columnFlags="16" breakOrder="none">
      <displayInfo x="0.10413" y="6.52087" width="0.97925" height="0.19995"/>
    </formula>
    <summary name="CS_total2" source="CF_total2" function="sum" width="20"
     precision="10" reset="report" compute="report" defaultWidth="0"
     defaultHeight="0" columnFlags="8" defaultLabel="Cs Total2">
      <displayInfo x="0.11450" y="4.88525" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="CS_total" source="CF_total" function="sum" width="20"
     precision="10" reset="report" compute="report" defaultWidth="120000"
     defaultHeight="10000" columnFlags="40" defaultLabel="Cs Total">
      <displayInfo x="0.11462" y="3.53137" width="0.79993" height="0.19995"/>
    </summary>
    <formula name="CF_Calculation" source="cf_calculationformula"
     datatype="number" width="20" precision="10" defaultWidth="0"
     defaultHeight="0" columnFlags="16" breakOrder="none">
      <displayInfo x="0.11462" y="3.76025" width="0.96875" height="0.23975"/>
    </formula>
    <formula name="CF_Calculation2" source="cf_calculation2formula"
     datatype="number" width="20" precision="10" defaultWidth="0"
     defaultHeight="0" columnFlags="16" breakOrder="none">
      <displayInfo x="0.11462" y="5.11462" width="0.97913" height="0.19995"/>
    </formula>
    <summary name="CS_rdwk4" source="RDWK4" function="sum" width="20"
     precision="10" reset="report" compute="report" defaultWidth="0"
     defaultHeight="0" columnFlags="8" defaultLabel="Cs Rdwk4">
      <displayInfo x="0.77087" y="6.29163" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="CS_rdwk1" source="RDWK1" function="sum" width="20"
     precision="10" reset="report" compute="report" defaultWidth="0"
     defaultHeight="0" columnFlags="8" defaultLabel="Cs Rdwk1">
      <displayInfo x="0.78125" y="4.25000" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="CS_rdwk2" source="RDWK2" function="sum" width="20"
     precision="10" reset="report" compute="report" defaultWidth="0"
     defaultHeight="0" columnFlags="8" defaultLabel="Cs Rdwk2">
      <displayInfo x="0.78125" y="4.88550" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="CS_rdwk3" source="RDWK3" function="sum" width="20"
     precision="10" reset="report" compute="report" defaultWidth="0"
     defaultHeight="0" columnFlags="8" defaultLabel="Cs Rdwk3">
      <displayInfo x="0.78125" y="5.60413" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="CS_rdwk" source="RDWK" function="sum" width="20"
     precision="10" reset="report" compute="report" defaultWidth="120000"
     defaultHeight="10000" columnFlags="40" defaultLabel="Cs Rdwk">
      <displayInfo x="0.82288" y="3.53125" width="0.79993" height="0.19995"/>
    </summary>
    <placeholder name="CP_veh_moveoff3" datatype="number" width="20"
     precision="10" defaultWidth="0" defaultHeight="0" columnFlags="16">
      <displayInfo x="1.12488" y="5.84375" width="0.97925" height="0.19995"/>
    </placeholder>
    <placeholder name="CP_veh_moveoff1" datatype="number" width="20"
     precision="10" defaultWidth="0" defaultHeight="0" columnFlags="16">
      <displayInfo x="1.12500" y="4.47913" width="1.05212" height="0.19995"/>
    </placeholder>
    <placeholder name="CP_veh_moveoff2" datatype="number" width="20"
     precision="10" defaultWidth="0" defaultHeight="0" columnFlags="16">
      <displayInfo x="1.12500" y="5.11438" width="0.97913" height="0.19995"/>
    </placeholder>
    <placeholder name="CP_veh_moveoff4" datatype="number" width="20"
     precision="10" defaultWidth="0" defaultHeight="0" columnFlags="16">
      <displayInfo x="1.12512" y="6.53137" width="0.98950" height="0.19995"/>
    </placeholder>
    <placeholder name="CP_veh_moveoff" datatype="number" width="20"
     precision="10" defaultWidth="0" defaultHeight="0" columnFlags="16">
      <displayInfo x="1.13550" y="3.77087" width="1.04163" height="0.19995"/>
    </placeholder>
    <summary name="CS_obs4" source="OBS4" function="sum" width="20"
     precision="10" reset="report" compute="report" defaultWidth="0"
     defaultHeight="0" columnFlags="8" defaultLabel="Cs Obs4">
      <displayInfo x="1.41663" y="6.29163" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="CS_obs1" source="OBS1" function="sum" width="20"
     precision="10" reset="report" compute="report" defaultWidth="0"
     defaultHeight="0" columnFlags="8" defaultLabel="Cs Obs1">
      <displayInfo x="1.42712" y="4.25000" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="CS_obs3" source="OBS3" function="sum" width="20"
     precision="10" reset="report" compute="report" defaultWidth="0"
     defaultHeight="0" columnFlags="8" defaultLabel="Cs Obs3">
      <displayInfo x="1.42712" y="5.60413" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="CS_obs2" source="OBS2" function="sum" width="20"
     precision="10" reset="report" compute="report" defaultWidth="0"
     defaultHeight="0" columnFlags="8" defaultLabel="Cs Obs2">
      <displayInfo x="1.43750" y="4.88550" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="CS_obs" source="OBS" function="sum" width="20"
     precision="10" reset="report" compute="report" defaultWidth="120000"
     defaultHeight="10000" columnFlags="40" defaultLabel="Cs Obs">
      <displayInfo x="1.45825" y="3.53137" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="CS_misc1" source="MISC1" function="sum" width="20"
     precision="10" reset="report" compute="report" defaultWidth="0"
     defaultHeight="0" columnFlags="8" defaultLabel="Cs Misc1">
      <displayInfo x="2.06250" y="4.25000" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="CS_misc3" source="MISC3" function="sum" width="20"
     precision="10" reset="report" compute="report" defaultWidth="0"
     defaultHeight="0" columnFlags="8" defaultLabel="Cs Misc3">
      <displayInfo x="2.06250" y="5.60413" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="CS_misc4" source="MISC4" function="sum" width="20"
     precision="10" reset="report" compute="report" defaultWidth="0"
     defaultHeight="0" columnFlags="8" defaultLabel="Cs Misc4">
      <displayInfo x="2.06250" y="6.29163" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="CS_misc2" source="MISC2" function="sum" width="20"
     precision="10" reset="report" compute="report" defaultWidth="0"
     defaultHeight="0" columnFlags="8" defaultLabel="Cs Misc2">
      <displayInfo x="2.07288" y="4.88550" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="CS_misc" source="MISC" function="sum" width="20"
     precision="10" reset="report" compute="report" defaultWidth="120000"
     defaultHeight="10000" columnFlags="40" defaultLabel="Cs Misc">
      <displayInfo x="2.07300" y="3.53125" width="0.79993" height="0.20837"/>
    </summary>
    <summary name="CS_resp1" source="RESP_TIME1" function="sum" width="20"
     precision="10" reset="report" compute="report" defaultWidth="0"
     defaultHeight="0" columnFlags="8" defaultLabel="Cs Resp1">
      <displayInfo x="2.68762" y="4.25000" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="CS_clear1" source="CLEAR_TIME1" function="sum" width="20"
     precision="10" reset="report" compute="report" defaultWidth="0"
     defaultHeight="0" columnFlags="8" defaultLabel="Cs Clear1">
      <displayInfo x="2.69788" y="4.47900" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="CS_resp2" source="RESP_TIME2" function="sum" width="20"
     precision="10" reset="report" compute="report" defaultWidth="0"
     defaultHeight="0" columnFlags="8" defaultLabel="Cs Resp2">
      <displayInfo x="2.69788" y="4.88538" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="CS_clear2" source="CLEAR_TIME2" function="sum" width="20"
     precision="10" reset="report" compute="report" defaultWidth="0"
     defaultHeight="0" columnFlags="8" defaultLabel="Cs Clear2">
      <displayInfo x="2.69788" y="5.11462" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="CS_resp3" source="RESP_TIME3" function="sum" width="20"
     precision="10" reset="report" compute="report" defaultWidth="0"
     defaultHeight="0" columnFlags="8" defaultLabel="Cs Resp3">
      <displayInfo x="2.70825" y="5.60413" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="CS_clear3" source="CLEAR_TIME3" function="sum" width="20"
     precision="10" reset="report" compute="report" defaultWidth="0"
     defaultHeight="0" columnFlags="8" defaultLabel="Cs Clear3">
      <displayInfo x="2.70825" y="5.83337" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="CS_resp4" source="RESP_TIME4" function="sum" width="20"
     precision="10" reset="report" compute="report" defaultWidth="0"
     defaultHeight="0" columnFlags="8" defaultLabel="Cs Resp4">
      <displayInfo x="2.71863" y="6.29175" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="CS_resp" source="resp_time" function="sum" width="20"
     precision="10" reset="report" compute="report" defaultWidth="120000"
     defaultHeight="10000" columnFlags="40" defaultLabel="Cs Resp">
      <displayInfo x="2.71875" y="3.53137" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="CS_clear4" source="CLEAR_TIME4" function="sum" width="20"
     precision="10" reset="report" compute="report" defaultWidth="0"
     defaultHeight="0" columnFlags="8" defaultLabel="Cs Clear4">
      <displayInfo x="2.72913" y="6.52087" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="CS_clear" source="clear_time" function="sum" width="20"
     precision="10" reset="report" compute="report" defaultWidth="120000"
     defaultHeight="10000" columnFlags="40" defaultLabel="Cs Clear">
      <displayInfo x="2.72925" y="3.76062" width="0.79993" height="0.19995"/>
    </summary>
    <placeholder name="CP_respgtclear2" datatype="number" width="20"
     precision="10" defaultWidth="0" defaultHeight="0" columnFlags="16">
      <displayInfo x="3.35425" y="4.46875" width="0.91663" height="0.19995"/>
    </placeholder>
    <placeholder name="CP_respgtresp2" datatype="number" width="20"
     precision="10" defaultWidth="0" defaultHeight="0" columnFlags="16">
      <displayInfo x="3.36462" y="4.23962" width="0.89575" height="0.19995"/>
    </placeholder>
    <placeholder name="CP_respgtclear3" datatype="number" width="20"
     precision="10" defaultWidth="0" defaultHeight="0" columnFlags="16">
      <displayInfo x="3.36462" y="5.11462" width="0.90625" height="0.19995"/>
    </placeholder>
    <placeholder name="CP_respgtresp4" datatype="number" width="20"
     precision="10" defaultWidth="0" defaultHeight="0" columnFlags="16">
      <displayInfo x="3.37488" y="5.60413" width="0.91675" height="0.19995"/>
    </placeholder>
    <placeholder name="CP_respgtclear4" datatype="number" width="20"
     precision="10" defaultWidth="0" defaultHeight="0" columnFlags="16">
      <displayInfo x="3.37488" y="5.83337" width="0.92712" height="0.19995"/>
    </placeholder>
    <placeholder name="CP_respgtresp5" datatype="number" width="20"
     precision="10" defaultWidth="0" defaultHeight="0" columnFlags="16">
      <displayInfo x="3.37488" y="6.29175" width="0.93750" height="0.19995"/>
    </placeholder>
    <placeholder name="CP_respgtresp1" datatype="number" width="20"
     precision="10" defaultWidth="0" defaultHeight="0" columnFlags="16">
      <displayInfo x="3.37500" y="3.53125" width="0.91663" height="0.19995"/>
    </placeholder>
    <placeholder name="CP_respgtclear5" datatype="number" width="20"
     precision="10" defaultWidth="0" defaultHeight="0" columnFlags="16">
      <displayInfo x="3.37500" y="6.52087" width="0.93738" height="0.19995"/>
    </placeholder>
    <placeholder name="CP_respgtresp3" datatype="number" width="20"
     precision="10" defaultWidth="0" defaultHeight="0" columnFlags="16">
      <displayInfo x="3.38550" y="4.89600" width="0.88538" height="0.19995"/>
    </placeholder>
    <placeholder name="CP_respgtclear1" datatype="number" width="20"
     precision="10" defaultWidth="0" defaultHeight="0" columnFlags="16">
      <displayInfo x="3.39563" y="3.76050" width="0.91675" height="0.19995"/>
    </placeholder>
    <placeholder name="CP_cleargtresp2" datatype="number" width="20"
     precision="10" defaultWidth="0" defaultHeight="0" columnFlags="16">
      <displayInfo x="4.28125" y="4.25012" width="0.92712" height="0.19995"/>
    </placeholder>
    <placeholder name="CP_cleargtresp3" datatype="number" width="20"
     precision="10" defaultWidth="0" defaultHeight="0" columnFlags="16">
      <displayInfo x="4.29163" y="4.89575" width="0.90625" height="0.19995"/>
    </placeholder>
    <placeholder name="CP_cleargtclear3" datatype="number" width="20"
     precision="10" defaultWidth="0" defaultHeight="0" columnFlags="16">
      <displayInfo x="4.29163" y="5.12500" width="0.91675" height="0.19995"/>
    </placeholder>
    <placeholder name="CP_cleargtclear2" datatype="number" width="20"
     precision="10" defaultWidth="0" defaultHeight="0" columnFlags="16">
      <displayInfo x="4.29175" y="4.46875" width="0.91663" height="0.19995"/>
    </placeholder>
    <placeholder name="CP_cleargtresp4" datatype="number" width="20"
     precision="10" defaultWidth="0" defaultHeight="0" columnFlags="16">
      <displayInfo x="4.31238" y="5.60413" width="0.91675" height="0.19995"/>
    </placeholder>
    <placeholder name="CP_cleargtresp1" datatype="number" width="20"
     precision="10" defaultWidth="0" defaultHeight="0" columnFlags="16">
      <displayInfo x="4.31274" y="3.53137" width="0.91650" height="0.20825"/>
    </placeholder>
    <placeholder name="CP_cleargtclear1" datatype="number" width="20"
     precision="10" defaultWidth="0" defaultHeight="0" columnFlags="16">
      <displayInfo x="4.31335" y="3.76038" width="0.91577" height="0.19995"/>
    </placeholder>
    <placeholder name="CP_cleargtclear4" datatype="number" width="20"
     precision="10" defaultWidth="0" defaultHeight="0" columnFlags="16">
      <displayInfo x="4.32288" y="5.83337" width="0.91663" height="0.19995"/>
    </placeholder>
    <placeholder name="CP_cleargtresp5" datatype="number" width="20"
     precision="10" defaultWidth="0" defaultHeight="0" columnFlags="16">
      <displayInfo x="4.33325" y="6.29163" width="0.92712" height="0.19995"/>
    </placeholder>
    <placeholder name="CP_cleargtclear5" datatype="number" width="20"
     precision="10" defaultWidth="0" defaultHeight="0" columnFlags="16">
      <displayInfo x="4.33325" y="6.52075" width="0.92712" height="0.19995"/>
    </placeholder>
    <placeholder name="CP_respltresp3" datatype="number" width="20"
     precision="10" defaultWidth="0" defaultHeight="0" columnFlags="16">
      <displayInfo x="5.21875" y="4.90625" width="0.91663" height="0.19995"/>
    </placeholder>
    <placeholder name="CP_respltresp2" datatype="number" width="20"
     precision="10" defaultWidth="0" defaultHeight="0" columnFlags="16">
      <displayInfo x="5.22913" y="4.25000" width="0.88550" height="0.19995"/>
    </placeholder>
    <placeholder name="CP_respltclear3" datatype="number" width="20"
     precision="10" defaultWidth="0" defaultHeight="0" columnFlags="16">
      <displayInfo x="5.22913" y="5.13538" width="0.90625" height="0.19995"/>
    </placeholder>
    <placeholder name="CP_respltclear2" datatype="number" width="20"
     precision="10" defaultWidth="0" defaultHeight="0" columnFlags="16">
      <displayInfo x="5.22925" y="4.47925" width="0.89575" height="0.19995"/>
    </placeholder>
    <placeholder name="CP_respltclear1" datatype="number" width="20"
     precision="10" defaultWidth="0" defaultHeight="0" columnFlags="16">
      <displayInfo x="5.24976" y="3.76038" width="0.89587" height="0.21875"/>
    </placeholder>
    <placeholder name="CP_respltresp1" datatype="number" width="20"
     precision="10" defaultWidth="0" defaultHeight="0" columnFlags="16">
      <displayInfo x="5.25000" y="3.53125" width="0.87500" height="0.19995"/>
    </placeholder>
    <placeholder name="CP_respltresp4" datatype="number" width="20"
     precision="10" defaultWidth="0" defaultHeight="0" columnFlags="16">
      <displayInfo x="5.25012" y="5.60413" width="0.90613" height="0.19995"/>
    </placeholder>
    <placeholder name="CP_respltclear4" datatype="number" width="20"
     precision="10" defaultWidth="0" defaultHeight="0" columnFlags="16">
      <displayInfo x="5.26050" y="5.83337" width="0.90613" height="0.19995"/>
    </placeholder>
    <placeholder name="CP_respltresp5" datatype="number" width="20"
     precision="10" defaultWidth="0" defaultHeight="0" columnFlags="16">
      <displayInfo x="5.28125" y="6.29163" width="0.91663" height="0.19995"/>
    </placeholder>
    <placeholder name="CP_respltclear5" datatype="number" width="20"
     precision="10" defaultWidth="0" defaultHeight="0" columnFlags="16">
      <displayInfo x="5.28125" y="6.52087" width="0.92712" height="0.19995"/>
    </placeholder>
    <placeholder name="CP_clearltresp2" datatype="number" width="20"
     precision="10" defaultWidth="0" defaultHeight="0" columnFlags="16">
      <displayInfo x="6.13538" y="4.25012" width="0.92712" height="0.19995"/>
    </placeholder>
    <placeholder name="CP_clearltclear2" datatype="number" width="20"
     precision="10" defaultWidth="0" defaultHeight="0" columnFlags="16">
      <displayInfo x="6.14587" y="4.47913" width="0.91663" height="0.19995"/>
    </placeholder>
    <placeholder name="CP_clearltresp1" datatype="number" width="20"
     precision="10" defaultWidth="0" defaultHeight="0" columnFlags="16">
      <displayInfo x="6.14905" y="3.53113" width="0.94250" height="0.19995"/>
    </placeholder>
    <placeholder name="CP_clearltresp3" datatype="number" width="20"
     precision="10" defaultWidth="0" defaultHeight="0" columnFlags="16">
      <displayInfo x="6.15625" y="4.90613" width="0.91663" height="0.19995"/>
    </placeholder>
    <placeholder name="CP_clearltclear3" datatype="number" width="20"
     precision="10" defaultWidth="0" defaultHeight="0" columnFlags="16">
      <displayInfo x="6.15625" y="5.13538" width="0.91663" height="0.19995"/>
    </placeholder>
    <placeholder name="CP_clearltclear1" datatype="number" width="20"
     precision="10" defaultWidth="0" defaultHeight="0" columnFlags="16">
      <displayInfo x="6.15820" y="3.76038" width="0.92371" height="0.19995"/>
    </placeholder>
    <placeholder name="CP_clearltresp4" datatype="number" width="20"
     precision="10" defaultWidth="0" defaultHeight="0" columnFlags="16">
      <displayInfo x="6.17700" y="5.60413" width="0.93762" height="0.19995"/>
    </placeholder>
    <placeholder name="CP_clearltclear4" datatype="number" width="20"
     precision="10" defaultWidth="0" defaultHeight="0" columnFlags="16">
      <displayInfo x="6.18750" y="5.84375" width="0.91663" height="0.19995"/>
    </placeholder>
    <placeholder name="CP_clearltresp5" datatype="number" width="20"
     precision="10" defaultWidth="0" defaultHeight="0" columnFlags="16">
      <displayInfo x="6.21875" y="6.29175" width="0.90625" height="0.19995"/>
    </placeholder>
    <placeholder name="CP_clearltclear5" datatype="number" width="20"
     precision="10" defaultWidth="0" defaultHeight="0" columnFlags="16">
      <displayInfo x="6.22913" y="6.52075" width="0.89587" height="0.19995"/>
    </placeholder>
    <summary name="ave_resp_time1" source="RESP_TIME1" function="average"
     width="20" precision="10" reset="report" compute="report"
     defaultWidth="0" defaultHeight="0" columnFlags="8"
     defaultLabel="Ave Resp Time1">
      <displayInfo x="7.09375" y="4.25000" width="0.89575" height="0.19995"/>
    </summary>
    <summary name="ave_clear_time1" source="CLEAR_TIME1" function="average"
     width="20" precision="10" reset="report" compute="report"
     defaultWidth="0" defaultHeight="0" columnFlags="8"
     defaultLabel="Ave Clear Time1">
      <displayInfo x="7.10413" y="4.48962" width="0.89575" height="0.19995"/>
    </summary>
    <summary name="ave_clear_time2" source="CLEAR_TIME2" function="average"
     width="20" precision="10" reset="report" compute="report"
     defaultWidth="0" defaultHeight="0" columnFlags="8"
     defaultLabel="Ave Clear Time2">
      <displayInfo x="7.10413" y="5.13550" width="0.88538" height="0.19995"/>
    </summary>
    <summary name="ave_resp_time2" source="RESP_TIME2" function="average"
     width="20" precision="10" reset="report" compute="report"
     defaultWidth="0" defaultHeight="0" columnFlags="8"
     defaultLabel="Ave Resp Time2">
      <displayInfo x="7.10425" y="4.89600" width="0.88538" height="0.19995"/>
    </summary>
    <summary name="ave_clear_time" source="clear_time" function="average"
     width="20" precision="10" reset="report" compute="report"
     defaultWidth="120000" defaultHeight="10000" columnFlags="40"
     defaultLabel="Ave Clear Time">
      <displayInfo x="7.13525" y="3.78149" width="0.87512" height="0.19995"/>
    </summary>
    <summary name="ave_resp_time" source="resp_time" function="average"
     width="20" precision="10" reset="report" compute="report"
     defaultWidth="120000" defaultHeight="10000" columnFlags="40"
     defaultLabel="Ave Resp Time">
      <displayInfo x="7.13538" y="3.53113" width="0.87500" height="0.19995"/>
    </summary>
    <summary name="ave_clear_time3" source="CLEAR_TIME3" function="average"
     width="20" precision="10" reset="report" compute="report"
     defaultWidth="0" defaultHeight="0" columnFlags="8"
     defaultLabel="Ave Clear Time3">
      <displayInfo x="7.14575" y="5.82288" width="0.88550" height="0.19995"/>
    </summary>
    <summary name="ave_resp_time3" source="RESP_TIME3" function="average"
     width="20" precision="10" reset="report" compute="report"
     defaultWidth="0" defaultHeight="0" columnFlags="8"
     defaultLabel="Ave Resp Time3">
      <displayInfo x="7.14587" y="5.59363" width="0.88538" height="0.19995"/>
    </summary>
    <summary name="ave_resp_time4" source="RESP_TIME4" function="average"
     width="20" precision="10" reset="report" compute="report"
     defaultWidth="0" defaultHeight="0" columnFlags="8"
     defaultLabel="Ave Resp Time4">
      <displayInfo x="7.15625" y="6.28125" width="0.89587" height="0.19995"/>
    </summary>
    <summary name="ave_clear_time4" source="CLEAR_TIME4" function="average"
     width="20" precision="10" reset="report" compute="report"
     defaultWidth="0" defaultHeight="0" columnFlags="8"
     defaultLabel="Ave Clear Time4">
      <displayInfo x="7.15637" y="6.51038" width="0.89575" height="0.19995"/>
    </summary>
    <formula name="CF_locdesc" source="cf_locdescformula" datatype="character"
     width="50" precision="50" defaultWidth="0" defaultHeight="0"
     columnFlags="16" breakOrder="none">
      <displayInfo x="8.85413" y="0.44788" width="0.79993" height="0.19995"/>
    </formula>
  </data>
  <programUnits>
    <function name="cf_totalformula" returnType="number">
      <textSource>
      <![CDATA[function CF_totalFormula return Number is
begin
  return(:rdwk+:obs+:misc);
  
end;]]>
      </textSource>
    </function>
    <function name="cf_calculationformula" returnType="number">
      <textSource>
      <![CDATA[function CF_CalculationFormula return Number is

 l_clear_total int;
 l_resp_total  int;
 l_cnt				 int;
 	
begin
	
	--calculate total no of road_work, obstacles and miscellaneous(datalist 15)
 	select count(*) into l_resp_total
 	from EMAS_ELS_OTHERINFO
 	where eway_name=:p_selectedroad 
 	and date_time >= to_date(:p_selectedsdate,'YYYYMMDD') and date_time < to_date(:p_selectededate,'YYYYMMDD')  
 	and DN_POINT >= :p_startpoint1 and DN_POINT <= :p_endpoint1  
 	and arrived-called>=0;
 	
 	--and arrived is not null;

  select count(*) into l_clear_total
 	from EMAS_ELS_OTHERINFO
 	where eway_name=:p_selectedroad 
 	and date_time >= to_date(:p_selectedsdate,'YYYYMMDD') and date_time < to_date(:p_selectededate,'YYYYMMDD')  
 	and DN_POINT >= :p_startpoint1 and DN_POINT <= :p_endpoint1  
 	and		departure-arrived>=0;
 	
 	
 	---------------------------------------------------------------------------
  --calculate total no of cases whose response time > predefine clear time (datalist 18)
 	select count(*) into :cp_respgtclear1
 	from EMAS_ELS_OTHERINFO
 	where eway_name=:p_selectedroad 
  and date_time >= to_date(:p_selectedsdate,'YYYYMMDD') and date_time < to_date(:p_selectededate,'YYYYMMDD')  
  and DN_POINT >= :p_startpoint1 and DN_POINT <= :p_endpoint1 
 	and response>:P_CLEARANCE1;
 	
  --calculate total no of cases whose clearance time > predefine clear time
  select count(*) into :cp_cleargtclear1
 	from EMAS_ELS_OTHERINFO
 	where eway_name=:p_selectedroad 
 	and date_time >= to_date(:p_selectedsdate,'YYYYMMDD') and date_time < to_date(:p_selectededate,'YYYYMMDD')  
 	and DN_POINT >= :p_startpoint1 and DN_POINT <= :p_endpoint1  
 	and clearance>:P_CLEARANCE1;
 	
 		
 	--calculate total no of cases whose response time > predefine response time
 	select count(*) into :cp_respgtresp1
 	from EMAS_ELS_OTHERINFO
 	where eway_name=:p_selectedroad 
 	and date_time >= to_date(:p_selectedsdate,'YYYYMMDD') and date_time < to_date(:p_selectededate,'YYYYMMDD') 
 	and DN_POINT >= :p_startpoint1 and DN_POINT <= :p_endpoint1  
 	and response>:P_RESPONSE1;
 	
 	
 	--calculate total no of cases whose clearance time > predefine response time
  select count(*) into :cp_cleargtresp1
 	from EMAS_ELS_OTHERINFO
 	where eway_name=:p_selectedroad 
 	and date_time >= to_date(:p_selectedsdate,'YYYYMMDD') and date_time < to_date(:p_selectededate,'YYYYMMDD')  
 	and DN_POINT >= :p_startpoint1 and DN_POINT <= :p_endpoint1  
 	and clearance>:P_RESPONSE1;
 	
 	 	
  if l_resp_total>0 then
	 	select count(*)/l_resp_total  into :cp_respltclear1
	  from	EMAS_ELS_OTHERINFO
	 	where eway_name=:p_selectedroad 
	 	and date_time >= to_date(:p_selectedsdate,'YYYYMMDD') and date_time < to_date(:p_selectededate,'YYYYMMDD') 
	 	and DN_POINT >= :p_startpoint1 and DN_POINT <= :p_endpoint1  
	 	and		response<=:P_CLEARANCE1;
	 	
	 	
   	select count(*)/l_resp_total  into :cp_respltresp1
	  from	EMAS_ELS_OTHERINFO
	 	where eway_name=:p_selectedroad 
	 	and date_time >= to_date(:p_selectedsdate,'YYYYMMDD') and date_time < to_date(:p_selectededate,'YYYYMMDD')  
	 	and DN_POINT >= :p_startpoint1 and DN_POINT <= :p_endpoint1  
	 	and		response<=:P_RESPONSE1;
	 	
	 	
  
  else
  	:cp_respltclear1:=0;
  	:cp_respltresp1:=0;
  
  end if;
  
 	if l_clear_total>0 then
	 	select count(*)/l_clear_total  into :cp_clearltclear1
	  from	EMAS_ELS_OTHERINFO
	 	where eway_name=:p_selectedroad
	 	and date_time >= to_date(:p_selectedsdate,'YYYYMMDD') and date_time < to_date(:p_selectededate,'YYYYMMDD')  
	 	and DN_POINT >= :p_startpoint1 and DN_POINT <= :p_endpoint1  
	 	and	 clearance<=:P_CLEARANCE1;
	 	
	 	
   	select count(*)/l_clear_total  into :cp_clearltresp1
	  from	EMAS_ELS_OTHERINFO
	 	where eway_name=:p_selectedroad
	 	and date_time >= to_date(:p_selectedsdate,'YYYYMMDD') and date_time < to_date(:p_selectededate,'YYYYMMDD') 
	 	and DN_POINT >= :p_startpoint1 and DN_POINT <= :p_endpoint1  
	 	and	 clearance<=:P_RESPONSE1;
	 	
	 else
  	:cp_clearltclear1:=0;
  	:cp_clearltresp1:=0;
  end if;
  
 	select count(*) into :cp_veh_moveoff  
 	from EMAS_ELS_OTHERINFO
 	where eway_name=:p_selectedroad
 	and date_time >= to_date(:p_selectedsdate,'YYYYMMDD') and date_time < to_date(:p_selectededate,'YYYYMMDD')  
 	and DN_POINT >= :p_startpoint1 and DN_POINT <= :p_endpoint1  
 	and arrived is null;
 	--and (departure is null or arrived is null);

return(1);

end;]]>
      </textSource>
    </function>
    <function name="cf_1formula" returnType="number">
      <textSource>
      <![CDATA[function CF_1Formula return Number is
begin
  return(:rdwk1+:obs1+:misc1);
end;]]>
      </textSource>
    </function>
    <function name="cf_2formula" returnType="number">
      <textSource>
      <![CDATA[function CF_2FORMULA return Number is
begin
  return(:rdwk2+:obs2+:misc2);
end;]]>
      </textSource>
    </function>
    <function name="cf_total3formula" returnType="number">
      <textSource>
      <![CDATA[function CF_total3Formula return Number is
begin
  return(:rdwk3+:obs3+:misc3);
end;]]>
      </textSource>
    </function>
    <function name="cf_total4formula" returnType="number">
      <textSource>
      <![CDATA[function CF_total4Formula return Number is
begin
    return(:rdwk4+:obs4+:misc4);
end;]]>
      </textSource>
    </function>
    <function name="cf_calculation1formula" returnType="number">
      <textSource>
      <![CDATA[function CF_Calculation1Formula return Number is

 l_clear_total int;
 l_resp_total  int;
 l_cnt				 int;
 	
begin
	
	--calculate total no of road_work, obstacles and miscellaneous(datalist 15)
 	select count(*) into l_resp_total
 	from EMAS_ELS_OTHERINFO
 	where eway_name=:p_selectedroad 
 	and date_time >= to_date(:p_selectedsdate,'YYYYMMDD') and date_time < to_date(:p_selectededate,'YYYYMMDD')    
 	and DN_POINT > :p_startpoint2 and DN_POINT <= :p_endpoint2 
 	and arrived-called>=0;
 	
 	--and arrived is not null;

  select count(*) into l_clear_total
 	from EMAS_ELS_OTHERINFO
 	where eway_name=:p_selectedroad 
 	and date_time >= to_date(:p_selectedsdate,'YYYYMMDD') and date_time < to_date(:p_selectededate,'YYYYMMDD')   
 	and DN_POINT > :p_startpoint2 and DN_POINT <= :p_endpoint2  
 	and		departure-arrived>=0;
 	
 	
 	---------------------------------------------------------------------------
  --calculate total no of cases whose response time > predefine clear time (datalist 18)
 	select count(*) into :cp_respgtclear2
 	from EMAS_ELS_OTHERINFO
 	where eway_name=:p_selectedroad 
  and date_time >= to_date(:p_selectedsdate,'YYYYMMDD') and date_time < to_date(:p_selectededate,'YYYYMMDD')   
  and DN_POINT > :p_startpoint2 and DN_POINT <= :p_endpoint2  
 	and response>:P_CLEARANCE2;
 	
  --calculate total no of cases whose clearance time > predefine clear time
  select count(*) into :cp_cleargtclear2
 	from EMAS_ELS_OTHERINFO
 	where eway_name=:p_selectedroad 
 	and date_time >= to_date(:p_selectedsdate,'YYYYMMDD') and date_time < to_date(:p_selectededate,'YYYYMMDD')  
 	and DN_POINT > :p_startpoint2 and DN_POINT <= :p_endpoint2  
 	and clearance>:P_CLEARANCE2;
 	
 		
 	--calculate total no of cases whose response time > predefine response time
 	select count(*) into :cp_respgtresp2
 	from EMAS_ELS_OTHERINFO
 	where eway_name=:p_selectedroad 
 	and date_time >= to_date(:p_selectedsdate,'YYYYMMDD') and date_time < to_date(:p_selectededate,'YYYYMMDD')  
 	and DN_POINT > :p_startpoint2 and DN_POINT <= :p_endpoint2 
 	and response>:P_RESPONSE2;
 	
 	
 	--calculate total no of cases whose clearance time > predefine response time
  select count(*) into :cp_cleargtresp2
 	from EMAS_ELS_OTHERINFO
 	where eway_name=:p_selectedroad 
 	and date_time >= to_date(:p_selectedsdate,'YYYYMMDD') and date_time < to_date(:p_selectededate,'YYYYMMDD')  
 	and DN_POINT > :p_startpoint2 and DN_POINT <= :p_endpoint2 
 	and clearance>:P_RESPONSE2;
 	
 	 	
  if l_resp_total>0 then
	 	select count(*)/l_resp_total  into :cp_respltclear2
	  from	EMAS_ELS_OTHERINFO
	 	where eway_name=:p_selectedroad 
	 	and date_time >= to_date(:p_selectedsdate,'YYYYMMDD') and date_time < to_date(:p_selectededate,'YYYYMMDD')  
	 	and DN_POINT > :p_startpoint2 and DN_POINT <= :p_endpoint2 
	 	and		response<=:P_CLEARANCE2;
	 	
	 	
   	select count(*)/l_resp_total  into :cp_respltresp2
	  from	EMAS_ELS_OTHERINFO
	 	where eway_name=:p_selectedroad 
	 	and date_time >= to_date(:p_selectedsdate,'YYYYMMDD') and date_time < to_date(:p_selectededate,'YYYYMMDD')  
	 	and DN_POINT > :p_startpoint2 and DN_POINT <= :p_endpoint2 
	 	and		response<=:P_RESPONSE2;
	 	
	 	
  
  else
  	:cp_respltclear2:=0;
  	:cp_respltresp2:=0;
  
  end if;
  
 	if l_clear_total>0 then
	 	select count(*)/l_clear_total  into :cp_clearltclear2
	  from	EMAS_ELS_OTHERINFO
	 	where eway_name=:p_selectedroad
	 	and date_time >= to_date(:p_selectedsdate,'YYYYMMDD') and date_time < to_date(:p_selectededate,'YYYYMMDD')  
	 	and DN_POINT > :p_startpoint2 and DN_POINT <= :p_endpoint2  
	 	and	 clearance<=:P_CLEARANCE2;
	 	
	 	
   	select count(*)/l_clear_total  into :cp_clearltresp2
	  from	EMAS_ELS_OTHERINFO
	 	where eway_name=:p_selectedroad
	 	and date_time >= to_date(:p_selectedsdate,'YYYYMMDD') and date_time < to_date(:p_selectededate,'YYYYMMDD')  
	 	and DN_POINT > :p_startpoint2 and DN_POINT <= :p_endpoint2  
	 	and	 clearance<=:P_RESPONSE2;
	 	
	 else
  	:cp_clearltclear2:=0;
  	:cp_clearltresp2:=0;
  end if;
  
 	select count(*) into :cp_veh_moveoff1  
 	from EMAS_ELS_OTHERINFO
 	where eway_name=:p_selectedroad
 	and date_time >= to_date(:p_selectedsdate,'YYYYMMDD') and date_time < to_date(:p_selectededate,'YYYYMMDD')   
 	and DN_POINT > :p_startpoint2 and DN_POINT <= :p_endpoint2  
 	and arrived is null;
 	--and (departure is null or arrived is null);

return(1);

end;]]>
      </textSource>
    </function>
    <function name="cf_calculation2formula" returnType="number">
      <textSource>
      <![CDATA[
function CF_Calculation2Formula return Number is 

 l_clear_total int;
 l_resp_total  int;
 l_cnt				 int;
 	
begin
	
	--calculate total no of road_work, obstacles and miscellaneous(datalist 15)
 	select count(*) into l_resp_total
 	from EMAS_ELS_OTHERINFO
 	where eway_name=:p_selectedroad 
 	and date_time >= to_date(:p_selectedsdate,'YYYYMMDD') and date_time < to_date(:p_selectededate,'YYYYMMDD')  
 	and DN_POINT > :p_startpoint3 and DN_POINT <= :p_endpoint3 
 	and arrived-called>=0;
 	
 	--and arrived is not null;

  select count(*) into l_clear_total
 	from EMAS_ELS_OTHERINFO
 	where eway_name=:p_selectedroad 
 	and date_time >= to_date(:p_selectedsdate,'YYYYMMDD') and date_time < to_date(:p_selectededate,'YYYYMMDD')  
 	and DN_POINT > :p_startpoint3 and DN_POINT <= :p_endpoint3  
 	and		departure-arrived>=0;
 	
 	
 	---------------------------------------------------------------------------
  --calculate total no of cases whose response time > predefine clear time (datalist 18)
 	select count(*) into :cp_respgtclear3
 	from EMAS_ELS_OTHERINFO
 	where eway_name=:p_selectedroad 
  and date_time >= to_date(:p_selectedsdate,'YYYYMMDD') and date_time < to_date(:p_selectededate,'YYYYMMDD')  
  and DN_POINT > :p_startpoint3 and DN_POINT <= :p_endpoint3  
 	and response>:P_CLEARANCE3;
 	
  --calculate total no of cases whose clearance time > predefine clear time
  select count(*) into :cp_cleargtclear3
 	from EMAS_ELS_OTHERINFO
 	where eway_name=:p_selectedroad 
 	and date_time >= to_date(:p_selectedsdate,'YYYYMMDD') and date_time < to_date(:p_selectededate,'YYYYMMDD')  
 	and DN_POINT > :p_startpoint3 and DN_POINT <= :p_endpoint3  
 	and clearance>:P_CLEARANCE3;
 	
 		
 	--calculate total no of cases whose response time > predefine response time
 	select count(*) into :cp_respgtresp3
 	from EMAS_ELS_OTHERINFO
 	where eway_name=:p_selectedroad 
 	and date_time >= to_date(:p_selectedsdate,'YYYYMMDD') and date_time < to_date(:p_selectededate,'YYYYMMDD')  
 	and DN_POINT > :p_startpoint3 and DN_POINT <= :p_endpoint3 
 	and response>:P_RESPONSE3;
 	
 	
 	--calculate total no of cases whose clearance time > predefine response time
  select count(*) into :cp_cleargtresp3
 	from EMAS_ELS_OTHERINFO
 	where eway_name=:p_selectedroad 
 	and date_time >= to_date(:p_selectedsdate,'YYYYMMDD') and date_time < to_date(:p_selectededate,'YYYYMMDD')  
 	and DN_POINT > :p_startpoint3 and DN_POINT <= :p_endpoint3 
 	and clearance>:P_RESPONSE3;
 	
 	 	
  if l_resp_total>0 then
	 	select count(*)/l_resp_total  into :cp_respltclear3
	  from	EMAS_ELS_OTHERINFO
	 	where eway_name=:p_selectedroad 
	 	and date_time >= to_date(:p_selectedsdate,'YYYYMMDD') and date_time < to_date(:p_selectededate,'YYYYMMDD')  
	 	and DN_POINT > :p_startpoint3 and DN_POINT <= :p_endpoint3 
	 	and		response<=:P_CLEARANCE3;
	 	
	 	
   	select count(*)/l_resp_total  into :cp_respltresp3
	  from	EMAS_ELS_OTHERINFO
	 	where eway_name=:p_selectedroad 
	 	and date_time >= to_date(:p_selectedsdate,'YYYYMMDD') and date_time < to_date(:p_selectededate,'YYYYMMDD')  
	 	and DN_POINT > :p_startpoint3 and DN_POINT <= :p_endpoint3 
	 	and		response<=:P_RESPONSE3;
	 	
	 	
  
  else
  	:cp_respltclear3:=0;
  	:cp_respltresp3:=0;
  
  end if;
  
 	if l_clear_total>0 then
	 	select count(*)/l_clear_total  into :cp_clearltclear3
	  from	EMAS_ELS_OTHERINFO
	 	where eway_name=:p_selectedroad
	 	and date_time >= to_date(:p_selectedsdate,'YYYYMMDD') and date_time < to_date(:p_selectededate,'YYYYMMDD')  
	 	and DN_POINT > :p_startpoint3 and DN_POINT <= :p_endpoint3  
	 	and	 clearance<=:P_CLEARANCE3;
	 	
	 	
   	select count(*)/l_clear_total  into :cp_clearltresp3
	  from	EMAS_ELS_OTHERINFO
	 	where eway_name=:p_selectedroad
	 	and date_time >= to_date(:p_selectedsdate,'YYYYMMDD') and date_time < to_date(:p_selectededate,'YYYYMMDD')  
	 	and DN_POINT > :p_startpoint3 and DN_POINT <= :p_endpoint3  
	 	and	 clearance<=:P_RESPONSE3;
	 	
	 else
  	:cp_clearltclear3:=0;
  	:cp_clearltresp3:=0;
  end if;
  
 	select count(*) into :cp_veh_moveoff2  
 	from EMAS_ELS_OTHERINFO
 	where eway_name=:p_selectedroad
 	and date_time >= to_date(:p_selectedsdate,'YYYYMMDD') and date_time < to_date(:p_selectededate,'YYYYMMDD')  
 	and DN_POINT > :p_startpoint3 and DN_POINT <= :p_endpoint3  
 	and arrived is null;
 	--and (departure is null or arrived is null);

return(1);

end;]]>
      </textSource>
    </function>
    <function name="cf_calculation3formula" returnType="number">
      <textSource>
      <![CDATA[function CF_Calculation3Formula return Number is

 l_clear_total int;
 l_resp_total  int;
 l_cnt				 int;
 	
begin
	
	--calculate total no of road_work, obstacles and miscellaneous(datalist 15)
 	select count(*) into l_resp_total
 	from EMAS_ELS_OTHERINFO
 	where eway_name=:p_selectedroad 
 	and date_time >= to_date(:p_selectedsdate,'YYYYMMDD') and date_time < to_date(:p_selectededate,'YYYYMMDD')  
 	and DN_POINT > :p_startpoint4 and DN_POINT <= :p_endpoint4 
 	and arrived-called>=0;
 	
 	--and arrived is not null;

  select count(*) into l_clear_total
 	from EMAS_ELS_OTHERINFO
 	where eway_name=:p_selectedroad 
 	and date_time >= to_date(:p_selectedsdate,'YYYYMMDD') and date_time < to_date(:p_selectededate,'YYYYMMDD')  
 	and DN_POINT > :p_startpoint4 and DN_POINT <= :p_endpoint4  
 	and		departure-arrived>=0;
 	
 	
 	---------------------------------------------------------------------------
  --calculate total no of cases whose response time > predefine clear time (datalist 18)
 	select count(*) into :cp_respgtclear4
 	from EMAS_ELS_OTHERINFO
 	where eway_name=:p_selectedroad 
  and date_time >= to_date(:p_selectedsdate,'YYYYMMDD') and date_time < to_date(:p_selectededate,'YYYYMMDD')  
  and DN_POINT > :p_startpoint4 and DN_POINT <= :p_endpoint4  
 	and response>:P_CLEARANCE4;
 	
  --calculate total no of cases whose clearance time > predefine clear time
  select count(*) into :cp_cleargtclear4
 	from EMAS_ELS_OTHERINFO
 	where eway_name=:p_selectedroad 
 	and date_time >= to_date(:p_selectedsdate,'YYYYMMDD') and date_time < to_date(:p_selectededate,'YYYYMMDD')  
 	and DN_POINT > :p_startpoint4 and DN_POINT <= :p_endpoint4  
 	and clearance>:P_CLEARANCE4;
 	
 		
 	--calculate total no of cases whose response time > predefine response time
 	select count(*) into :cp_respgtresp4
 	from EMAS_ELS_OTHERINFO
 	where eway_name=:p_selectedroad 
 	and date_time >= to_date(:p_selectedsdate,'YYYYMMDD') and date_time < to_date(:p_selectededate,'YYYYMMDD')  
 	and DN_POINT > :p_startpoint4 and DN_POINT <= :p_endpoint4 
 	and response>:P_RESPONSE4;
 	
 	
 	--calculate total no of cases whose clearance time > predefine response time
  select count(*) into :cp_cleargtresp4
 	from EMAS_ELS_OTHERINFO
 	where eway_name=:p_selectedroad 
 	and date_time >= to_date(:p_selectedsdate,'YYYYMMDD') and date_time < to_date(:p_selectededate,'YYYYMMDD')  
 	and DN_POINT > :p_startpoint4 and DN_POINT <= :p_endpoint4 
 	and clearance>:P_RESPONSE4;
 	
 	 	
  if l_resp_total>0 then
	 	select count(*)/l_resp_total  into :cp_respltclear4
	  from	EMAS_ELS_OTHERINFO
	 	where eway_name=:p_selectedroad 
	 	and date_time >= to_date(:p_selectedsdate,'YYYYMMDD') and date_time < to_date(:p_selectededate,'YYYYMMDD')  
	 	and DN_POINT > :p_startpoint4 and DN_POINT <= :p_endpoint4 
	 	and		response<=:P_CLEARANCE4;
	 	
	 	
   	select count(*)/l_resp_total  into :cp_respltresp4
	  from	EMAS_ELS_OTHERINFO
	 	where eway_name=:p_selectedroad 
	 	and date_time >= to_date(:p_selectedsdate,'YYYYMMDD') and date_time < to_date(:p_selectededate,'YYYYMMDD')  
	 	and DN_POINT > :p_startpoint4 and DN_POINT <= :p_endpoint4 
	 	and		response<=:P_RESPONSE4;
	 	
	 	
  
  else
  	:cp_respltclear4:=0;
  	:cp_respltresp4:=0;
  
  end if;
  
 	if l_clear_total>0 then
	 	select count(*)/l_clear_total  into :cp_clearltclear4
	  from	EMAS_ELS_OTHERINFO
	 	where eway_name=:p_selectedroad
	 	and date_time >= to_date(:p_selectedsdate,'YYYYMMDD') and date_time < to_date(:p_selectededate,'YYYYMMDD')  
	 	and DN_POINT > :p_startpoint4 and DN_POINT <= :p_endpoint4  
	 	and	 clearance<=:P_CLEARANCE4;
	 	
	 	
   	select count(*)/l_clear_total  into :cp_clearltresp4
	  from	EMAS_ELS_OTHERINFO
	 	where eway_name=:p_selectedroad
	 	and date_time >= to_date(:p_selectedsdate,'YYYYMMDD') and date_time < to_date(:p_selectededate,'YYYYMMDD')  
	 	and DN_POINT > :p_startpoint4 and DN_POINT <= :p_endpoint4  
	 	and	 clearance<=:P_RESPONSE4;
	 	
	 else
  	:cp_clearltclear4:=0;
  	:cp_clearltresp4:=0;
  end if;
  
 	select count(*) into :cp_veh_moveoff3  
 	from EMAS_ELS_OTHERINFO
 	where eway_name=:p_selectedroad
 	and date_time >= to_date(:p_selectedsdate,'YYYYMMDD') and date_time < to_date(:p_selectededate,'YYYYMMDD')  
 	and DN_POINT > :p_startpoint4 and DN_POINT <= :p_endpoint4  
 	and arrived is null;
 	--and (departure is null or arrived is null);

return(1);

end;]]>
      </textSource>
    </function>
    <function name="cf_calculation4formula" returnType="number">
      <textSource>
      <![CDATA[function CF_Calculation4Formula return Number is 

 l_clear_total int;
 l_resp_total  int;
 l_cnt				 int;
 	
begin
	
	--calculate total no of road_work, obstacles and miscellaneous(datalist 15)
 	select count(*) into l_resp_total
 	from EMAS_ELS_OTHERINFO
 	where eway_name=:p_selectedroad 
 	and date_time >= to_date(:p_selectedsdate,'YYYYMMDD') and date_time < to_date(:p_selectededate,'YYYYMMDD')  
 	and DN_POINT > :p_startpoint5 and DN_POINT <= :p_endpoint5 
 	and arrived-called>=0;
 	
 	--and arrived is not null;

  select count(*) into l_clear_total
 	from EMAS_ELS_OTHERINFO
 	where eway_name=:p_selectedroad 
 	and date_time >= to_date(:p_selectedsdate,'YYYYMMDD') and date_time < to_date(:p_selectededate,'YYYYMMDD')  
 	and DN_POINT > :p_startpoint5 and DN_POINT <= :p_endpoint5  
 	and		departure-arrived>=0;
 	
 	
 	---------------------------------------------------------------------------
  --calculate total no of cases whose response time > predefine clear time (datalist 18)
 	select count(*) into :cp_respgtclear5
 	from EMAS_ELS_OTHERINFO
 	where eway_name=:p_selectedroad 
  and date_time >= to_date(:p_selectedsdate,'YYYYMMDD') and date_time < to_date(:p_selectededate,'YYYYMMDD')  
  and DN_POINT > :p_startpoint5 and DN_POINT <= :p_endpoint5  
 	and response>:P_CLEARANCE5;
 	
  --calculate total no of cases whose clearance time > predefine clear time
  select count(*) into :cp_cleargtclear5
 	from EMAS_ELS_OTHERINFO
 	where eway_name=:p_selectedroad 
 	and date_time >= to_date(:p_selectedsdate,'YYYYMMDD') and date_time < to_date(:p_selectededate,'YYYYMMDD')  
 	and DN_POINT > :p_startpoint5 and DN_POINT <= :p_endpoint5  
 	and clearance>:P_CLEARANCE5;
 	
 		
 	--calculate total no of cases whose response time > predefine response time
 	select count(*) into :cp_respgtresp5
 	from EMAS_ELS_OTHERINFO
 	where eway_name=:p_selectedroad 
 	and date_time >= to_date(:p_selectedsdate,'YYYYMMDD') and date_time < to_date(:p_selectededate,'YYYYMMDD')  
 	and DN_POINT > :p_startpoint5 and DN_POINT <= :p_endpoint5 
 	and response>:P_RESPONSE5;
 	
 	
 	--calculate total no of cases whose clearance time > predefine response time
  	select count(*) into :cp_cleargtresp5
 	from EMAS_ELS_OTHERINFO
 	where eway_name=:p_selectedroad 
 	and date_time >= to_date(:p_selectedsdate,'YYYYMMDD') and date_time < to_date(:p_selectededate,'YYYYMMDD')  
 	and DN_POINT > :p_startpoint5 and DN_POINT <= :p_endpoint5 
 	and clearance>:P_RESPONSE5;
 	
 	 	
  if l_resp_total>0 then
	 	select count(*)/l_resp_total  into :cp_respltclear5
	  from	EMAS_ELS_OTHERINFO
	 	where eway_name=:p_selectedroad 
	 	and date_time >= to_date(:p_selectedsdate,'YYYYMMDD') and date_time < to_date(:p_selectededate,'YYYYMMDD')  
	 	and DN_POINT > :p_startpoint5 and DN_POINT <= :p_endpoint5 
	 	and		response<=:P_CLEARANCE5;
	 	
	 	
   	select count(*)/l_resp_total  into :cp_respltresp5
	  from	EMAS_ELS_OTHERINFO
	 	where eway_name=:p_selectedroad 
	 	and date_time >= to_date(:p_selectedsdate,'YYYYMMDD') and date_time < to_date(:p_selectededate,'YYYYMMDD')  
	 	and DN_POINT > :p_startpoint5 and DN_POINT <= :p_endpoint5 
	 	and		response<=:P_RESPONSE5;
	 	
	 	
  
  else
  	:cp_respltclear5:=0;
  	:cp_respltresp5:=0;
  
  end if;
  
 	if l_clear_total>0 then
	 	select count(*)/l_clear_total  into :cp_clearltclear5
	  from	EMAS_ELS_OTHERINFO
	 	where eway_name=:p_selectedroad
	 	and date_time >= to_date(:p_selectedsdate,'YYYYMMDD') and date_time < to_date(:p_selectededate,'YYYYMMDD')  
	 	and DN_POINT > :p_startpoint5 and DN_POINT <= :p_endpoint5  
	 	and	 clearance<=:P_CLEARANCE5;
	 	
	 	
   	select count(*)/l_clear_total  into :cp_clearltresp5
	  from	EMAS_ELS_OTHERINFO
	 	where eway_name=:p_selectedroad
	 	and date_time >= to_date(:p_selectedsdate,'YYYYMMDD') and date_time < to_date(:p_selectededate,'YYYYMMDD')  
	 	and DN_POINT > :p_startpoint5 and DN_POINT <= :p_endpoint5  
	 	and	 clearance<=:P_RESPONSE5;
	 	
	 else
  	:cp_clearltclear5:=0;
  	:cp_clearltresp5:=0;
  end if;
  
 	select count(*) into :cp_veh_moveoff4  
 	from EMAS_ELS_OTHERINFO
 	where eway_name=:p_selectedroad
 	and date_time >= to_date(:p_selectedsdate,'YYYYMMDD') and date_time < to_date(:p_selectededate,'YYYYMMDD')  
 	and DN_POINT > :p_startpoint5 and DN_POINT <= :p_endpoint5  
 	and arrived is null;
 	--and (departure is null or arrived is null);

return(1);

end;]]>
      </textSource>
    </function>
    <function name="beforereport">
      <textSource>
      <![CDATA[function BeforeReport return boolean is
begin
  sp_EMAS_ELS_OTHERINFO(to_date(:P_SELECTEDSDATE,'YYYYMMDD'),to_date(:P_SELECTEDEDATE,'YYYYMMDD'));
  return (TRUE);
end;]]>
      </textSource>
    </function>
    <function name="cf_locdescformula" returnType="character">
      <textSource>
      <![CDATA[function CF_locdescFormula return Char is 
l_desc char(50);
begin
   select decode(:P_SELECTEDROAD,'TUN','CTE TUNNEL',:P_SELECTEDROAD) into l_desc from dual;
	 return l_desc;
		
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
<meta name=Generator content="Microsoft Excel 9">
<link rel=File-List href="./EMAS_ELS_OtherInfo_files/filelist.xml">
<link rel=Edit-Time-Data href="./EMAS_ELS_OtherInfo_files/editdata.mso">
<link rel=OLE-Object-Data href="./EMAS_ELS_OtherInfo_files/oledata.mso">
<!--[if gte mso 9]><xml>
 <o:DocumentProperties>
  <o:Author></o:Author>
  <o:LastAuthor>KHIN KHIN SU</o:LastAuthor>
  <o:Created>2010-12-17T15:05:00Z</o:Created>
  <o:LastSaved>2010-12-17T15:05:00Z</o:LastSaved>
  <o:Company>STERIA ASIA</o:Company>
  <o:Version></o:Version>
 </o:DocumentProperties>
 <o:OfficeDocumentSettings>
  <o:DownloadComponents/>
  <o:LocationOfComponents HRef="file:\\Printer%20server\BACKUP\Tools\Office2000_Disk\msowc.cab"/>
 </o:OfficeDocumentSettings>
</xml><![endif]-->
<style>
<!--table
	{mso-displayed-decimal-separator:"\.";
	mso-displayed-thousand-separator:"\,";}
@page
	{margin:.98in .16in .98in .16in;
	mso-header-margin:.51in;
	mso-footer-margin:.51in;}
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
	font-family:Arial, sans-serif;
	font-weight:400;
	font-style:normal;
	text-decoration:none;
	mso-generic-font-family:auto;
	mso-font-charset:0;
	border:none;
	mso-protection:unlocked visible;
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
	mso-protection:unlocked visible;
	white-space:nowrap;
	mso-rotate:0;}
.xl28
	{mso-style-parent:style0;
	vertical-align:middle;
	mso-protection:unlocked visible;}
.xl29
	{mso-style-parent:style0;
	text-align:center;
	vertical-align:middle;
	mso-protection:unlocked visible;}
.xl30
	{mso-style-parent:style0;
	vertical-align:middle;
	mso-protection:unlocked visible;}
.xl31
	{mso-style-parent:style0;
	text-align:center;
	vertical-align:middle;
	border:.5pt solid windowtext;
	mso-protection:unlocked visible;}
.xl32
	{mso-style-parent:style0;
	text-align:center;
	vertical-align:middle;
	border:.5pt solid windowtext;
	mso-protection:unlocked visible;}
.xl33
	{mso-style-parent:style0;
	text-align:center;
	vertical-align:middle;
	border-top:none;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:.5pt solid windowtext;
	mso-protection:unlocked visible;
	white-space:normal;}
.xl34
	{mso-style-parent:style0;
	text-align:center;
	vertical-align:middle;
	border-top:none;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:.5pt solid windowtext;
	mso-protection:unlocked visible;
    white-space:normal;}
.xl35
	{mso-style-parent:style0;
	mso-number-format:"Short Date";
	text-align:center;
	vertical-align:middle;
	border:.5pt solid windowtext;
	mso-protection:unlocked visible;}
.xl36
	{mso-style-parent:style0;
	mso-number-format:"Short Time";
	text-align:center;
	vertical-align:middle;
	border:.5pt solid windowtext;
	mso-protection:unlocked visible;}
.xl37
	{mso-style-parent:style0;
	text-align:center;
	vertical-align:middle;
	border:.5pt solid windowtext;
	mso-protection:unlocked visible;}
.xl38
	{mso-style-parent:style0;
	text-align:center;
	vertical-align:middle;
	border:.5pt solid windowtext;
	mso-protection:unlocked visible;
	white-space:normal;}
.xl39
	{mso-style-parent:style0;
	text-align:center;
	vertical-align:middle;
	mso-protection:unlocked visible;}
.xl40
	{mso-style-parent:style0;
	mso-number-format:"\@";
	text-align:center;
	vertical-align:middle;
	mso-protection:unlocked visible;}
.xl41
	{mso-style-parent:style0;
	vertical-align:middle;
	mso-protection:unlocked visible;}
.xl42
	{mso-style-parent:style0;
	mso-number-format:"\@";
	text-align:center;
	vertical-align:middle;
	mso-protection:unlocked visible;}
.xl43
	{mso-style-parent:style0;
	text-align:left;
	vertical-align:middle;
	mso-protection:unlocked visible;}
.xl44
	{mso-style-parent:style0;
	text-align:left;
	vertical-align:middle;
	mso-protection:unlocked visible;
	padding-left:108px;
	mso-char-indent-count:9;}
.xl45
	{mso-style-parent:style0;
	font-size:24.0pt;
	font-weight:700;
	text-decoration:underline;
	text-underline-style:single;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	mso-protection:unlocked visible;}
.xl46
	{mso-style-parent:style0;
	font-size:24.0pt;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:left;
	vertical-align:middle;
	mso-protection:unlocked visible;}
.xl47
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	mso-protection:unlocked visible;}
.xl48
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	mso-protection:unlocked visible;}
.xl49
	{mso-style-parent:style0;
	text-align:center-across;
	vertical-align:middle;
	mso-protection:unlocked visible;}
.xl50
	{mso-style-parent:style0;
	text-align:center-across;
	vertical-align:middle;
	mso-protection:unlocked visible;}
.xl51
	{mso-style-parent:style0;
	text-align:center;
	vertical-align:middle;
	mso-protection:unlocked visible;}
.xl52
	{mso-style-parent:style0;
	text-align:center;
	vertical-align:middle;
	mso-protection:unlocked visible;
	white-space:normal;}
.xl53
	{mso-style-parent:style0;
	mso-number-format:"Short Date";
	text-align:center;
	vertical-align:middle;
	mso-protection:unlocked visible;}
.xl54
	{mso-style-parent:style0;
	text-align:center;
	vertical-align:middle;
	border-top:.5pt solid windowtext;
	border-right:.5pt solid windowtext;
	border-bottom:none;
	border-left:none;
	mso-protection:unlocked visible;}
.xl55
	{mso-style-parent:style0;
	text-align:center;
	vertical-align:middle;
	border-top:none;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:none;
	mso-protection:unlocked visible;}
.xl56
	{mso-style-parent:style0;
    mso-number-format:"0";	
    font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border:.5pt solid windowtext;
	mso-protection:unlocked visible;}
.xl57
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border:.5pt solid windowtext;
	mso-protection:unlocked visible;}
.xl58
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
	mso-protection:unlocked visible;}
.xl59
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
	mso-protection:unlocked visible;}
.xl60
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:.5pt solid windowtext;
	border-right:none;
	border-bottom:.5pt solid windowtext;
	border-left:none;
	mso-protection:unlocked visible;}
.xl61
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:.5pt solid windowtext;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:none;
	mso-protection:unlocked visible;}
.xl62
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:.5pt solid windowtext;
	border-right:none;
	border-bottom:none;
	border-left:.5pt solid windowtext;
	mso-protection:unlocked visible;}
.xl63
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:.5pt solid windowtext;
	border-right:none;
	border-bottom:none;
	border-left:none;
	mso-protection:unlocked visible;}
.xl64
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:.5pt solid windowtext;
	border-right:.5pt solid windowtext;
	border-bottom:none;
	border-left:none;
	mso-protection:unlocked visible;}
.xl65
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:none;
	border-right:.5pt solid windowtext;
	border-bottom:none;
	border-left:.5pt solid windowtext;
	mso-protection:unlocked visible;}
.xl66
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:none;
	border-right:.5pt solid windowtext;
	border-bottom:none;
	border-left:.5pt solid windowtext;
	mso-protection:unlocked visible;
	white-space:normal;}
.xl67
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:none;
	border-right:none;
	border-bottom:.5pt solid windowtext;
	border-left:.5pt solid windowtext;
	mso-protection:unlocked visible;}
.xl68
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:none;
	border-right:none;
	border-bottom:.5pt solid windowtext;
	border-left:none;
	mso-protection:unlocked visible;}
.xl69
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:none;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:none;
	mso-protection:unlocked visible;}
.xl70
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:none;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:.5pt solid windowtext;
	mso-protection:unlocked visible;}
.xl71
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:none;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:.5pt solid windowtext;
	mso-protection:unlocked visible;
	white-space:normal;}
.xl72
	{mso-style-parent:style0;
	color:#003366;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	mso-protection:unlocked visible;}
.xl73
	{mso-style-parent:style0;
	text-align:center;
	vertical-align:middle;
	border-top:none;
	border-right:.5pt solid windowtext;
	border-bottom:none;
	border-left:none;
	mso-protection:unlocked visible;}
.xl74
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border:.5pt solid windowtext;
	mso-protection:unlocked visible;}
.xl75
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	mso-number-format:"0\.0%";
	text-align:center;
	vertical-align:middle;
	border:.5pt solid windowtext;
	mso-protection:unlocked visible;}
.xl76
	{mso-style-parent:style0;
	font-size:14.0pt;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
    border-top:none;
	border-right:none;
	border-bottom:none;
	border-left:none;
	vertical-align:middle;
	mso-protection:unlocked visible;}
.xl77
	{mso-style-parent:style0;
	text-align:left;
	vertical-align:middle;
	border-top:none;
	border-right:none;
	border-bottom:.5pt solid windowtext;
	border-left:none;
	mso-protection:unlocked visible;}
.xl78
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:.5pt solid windowtext;
	border-right:none;
	border-bottom:none;
	border-left:none;
	mso-protection:unlocked visible;}
.xl79
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:none;
	border-right:none;
	border-bottom:.5pt solid windowtext;
	border-left:none;
	mso-protection:unlocked visible;}
.xl80
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:.5pt solid windowtext;
	border-right:none;
	border-bottom:none;
	border-left:.5pt solid windowtext;
	mso-protection:unlocked visible;}
.xl81
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:.5pt solid windowtext;
	border-right:.5pt solid windowtext;
	border-bottom:none;
	border-left:none;
	mso-protection:unlocked visible;}
.xl82
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:none;
	border-right:none;
	border-bottom:none;
	border-left:.5pt solid windowtext;
	mso-protection:unlocked visible;}
.xl83
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:none;
	border-right:.5pt solid windowtext;
	border-bottom:none;
	border-left:none;
	mso-protection:unlocked visible;}
.xl84
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:none;
	border-right:none;
	border-bottom:.5pt solid windowtext;
	border-left:.5pt solid windowtext;
	mso-protection:unlocked visible;}
.xl85
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:none;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:none;
	mso-protection:unlocked visible;}
.xl86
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
	mso-protection:unlocked visible;}
.xl87
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:.5pt solid windowtext;
	border-right:none;
	border-bottom:.5pt solid windowtext;
	border-left:none;
	mso-protection:unlocked visible;}
.xl88
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:.5pt solid windowtext;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:none;
	mso-protection:unlocked visible;}
.x189
    {mso-style-parent:style0;
    mso-number-format:"0\.0_ ";	
    font-size:12.0pt;
    font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:left;
	vertical-align:middle;
	mso-protection:unlocked visible;}
.xl90
	{mso-style-parent:style0;
    mso-number-format:"0\.0_ ";	
    font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border:.5pt solid windowtext;
	mso-protection:unlocked visible;}
.xl91
	{mso-style-parent:style0;
    mso-number-format:"0\_ ";	
    font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border:.5pt solid windowtext;
	mso-protection:unlocked visible;}
-->
</style>
<!--[if gte mso 9]><xml>
 <x:ExcelWorkbook>
  <x:ExcelWorksheets>
   <x:ExcelWorksheet>
    <x:Name>ELS-Others</x:Name>
    <x:WorksheetOptions>
     <x:Print>
      <x:ValidPrinterInfo/>
      <x:PaperSizeIndex>9</x:PaperSizeIndex>
      <x:HorizontalResolution>-4</x:HorizontalResolution>
      <x:VerticalResolution>600</x:VerticalResolution>
      <x:RowColHeadings/>
     </x:Print>
     <x:CodeName>Sheet13</x:CodeName>
     <x:Zoom>85</x:Zoom>
     <x:Selected/>
     <x:Panes>
      <x:Pane>
       <x:Number>3</x:Number>
       <x:ActiveRow>23</x:ActiveRow>
       <x:ActiveCol>10</x:ActiveCol>
      </x:Pane>
     </x:Panes>
     <x:ProtectContents>False</x:ProtectContents>
     <x:ProtectObjects>False</x:ProtectObjects>
     <x:ProtectScenarios>False</x:ProtectScenarios>
    </x:WorksheetOptions>
    <x:Sorting>
     <x:Sort>Column A</x:Sort>
    </x:Sorting>
   </x:ExcelWorksheet>
  </x:ExcelWorksheets>
  <x:WindowHeight>6030</x:WindowHeight>
  <x:WindowWidth>11340</x:WindowWidth>
  <x:WindowTopX>360</x:WindowTopX>
  <x:WindowTopY>45</x:WindowTopY>
  <x:AcceptLabelsInFormulas/>
  <x:ProtectStructure>False</x:ProtectStructure>
  <x:ProtectWindows>False</x:ProtectWindows>
 </x:ExcelWorkbook>
 <x:ExcelName>
  <x:Name>_FilterDatabase</x:Name>
  <x:visible/>
  <x:SheetIndex>1</x:SheetIndex>
  <x:Formula>='ELS-Others'!$A$1:$M$14</x:Formula>
 </x:ExcelName>
 <x:ExcelName>
  <x:Name>ACTION</x:Name>
  <x:SheetIndex>1</x:SheetIndex>
  <x:Formula>='ELS-Others'!#REF!</x:Formula>
 </x:ExcelName>
 <x:ExcelName>
  <x:Name>ARR</x:Name>
  <x:SheetIndex>1</x:SheetIndex>
  <x:Formula>='ELS-Others'!#REF!</x:Formula>
 </x:ExcelName>
 <x:ExcelName>
  <x:Name>CALL</x:Name>
  <x:SheetIndex>1</x:SheetIndex>
  <x:Formula>='ELS-Others'!#REF!</x:Formula>
 </x:ExcelName>
 <x:ExcelName>
  <x:Name>CAT</x:Name>
  <x:SheetIndex>1</x:SheetIndex>
  <x:Formula>='ELS-Others'!#REF!</x:Formula>
 </x:ExcelName>
 <x:ExcelName>
  <x:Name>CAUSE</x:Name>
  <x:SheetIndex>1</x:SheetIndex>
  <x:Formula>='ELS-Others'!#REF!</x:Formula>
 </x:ExcelName>
 <x:ExcelName>
  <x:Name>CLEAR</x:Name>
  <x:SheetIndex>1</x:SheetIndex>
  <x:Formula>='ELS-Others'!#REF!</x:Formula>
 </x:ExcelName>
 <x:ExcelName>
  <x:Name>Clearance</x:Name>
  <x:SheetIndex>1</x:SheetIndex>
  <x:Formula>='ELS-Others'!#REF!</x:Formula>
 </x:ExcelName>
 <x:ExcelName>
  <x:Name>Clearance</x:Name>
  <x:Formula>=#REF!</x:Formula>
 </x:ExcelName>
 <x:ExcelName>
  <x:Name>DATE</x:Name>
  <x:SheetIndex>1</x:SheetIndex>
  <x:Formula>='ELS-Others'!#REF!</x:Formula>
 </x:ExcelName>
 <x:ExcelName>
  <x:Name>Details</x:Name>
  <x:SheetIndex>1</x:SheetIndex>
  <x:Formula>='ELS-Others'!#REF!</x:Formula>
 </x:ExcelName>
 <x:ExcelName>
  <x:Name>Details</x:Name>
  <x:Formula>=#REF!</x:Formula>
 </x:ExcelName>
 <x:ExcelName>
  <x:Name>ELS</x:Name>
  <x:SheetIndex>1</x:SheetIndex>
  <x:Formula>='ELS-Others'!#REF!</x:Formula>
 </x:ExcelName>
 <x:ExcelName>
  <x:Name>HTML_CodePage</x:Name>
  <x:visible/>
  <x:Formula>=1252</x:Formula>
 </x:ExcelName>
 <x:ExcelName>
  <x:Name>HTML_Control</x:Name>
  <x:visible/>
  <x:Formula>={&quot;'ELS-Others'!$K$14:$L$22&quot;}</x:Formula>
 </x:ExcelName>
 <x:ExcelName>
  <x:Name>HTML_Description</x:Name>
  <x:visible/>
  <x:Formula>=&quot;&quot;</x:Formula>
 </x:ExcelName>
 <x:ExcelName>
  <x:Name>HTML_Email</x:Name>
  <x:visible/>
  <x:Formula>=&quot;&quot;</x:Formula>
 </x:ExcelName>
 <x:ExcelName>
  <x:Name>HTML_Header</x:Name>
  <x:visible/>
  <x:Formula>=&quot;ELS-Others&quot;</x:Formula>
 </x:ExcelName>
 <x:ExcelName>
  <x:Name>HTML_LastUpdate</x:Name>
  <x:visible/>
  <x:Formula>=&quot;27/08/2003&quot;</x:Formula>
 </x:ExcelName>
 <x:ExcelName>
  <x:Name>HTML_LineAfter</x:Name>
  <x:visible/>
  <x:Formula>=FALSE</x:Formula>
 </x:ExcelName>
 <x:ExcelName>
  <x:Name>HTML_LineBefore</x:Name>
  <x:visible/>
  <x:Formula>=FALSE</x:Formula>
 </x:ExcelName>
 <x:ExcelName>
  <x:Name>HTML_Name</x:Name>
  <x:visible/>
  <x:Formula>=&quot;Land Transport Authority&quot;</x:Formula>
 </x:ExcelName>
 <x:ExcelName>
  <x:Name>HTML_OBDlg2</x:Name>
  <x:visible/>
  <x:Formula>=TRUE</x:Formula>
 </x:ExcelName>
 <x:ExcelName>
  <x:Name>HTML_OBDlg4</x:Name>
  <x:visible/>
  <x:Formula>=TRUE</x:Formula>
 </x:ExcelName>
 <x:ExcelName>
  <x:Name>HTML_OS</x:Name>
  <x:visible/>
  <x:Formula>=0</x:Formula>
 </x:ExcelName>
 <x:ExcelName>
  <x:Name>HTML_PathFile</x:Name>
  <x:visible/>
  <x:Formula>=&quot;C:\WINNT\Profiles\Administrator\Personal\MyHTML.htm&quot;</x:Formula>
 </x:ExcelName>
 <x:ExcelName>
  <x:Name>HTML_Title</x:Name>
  <x:visible/>
  <x:Formula>=&quot;emas2&quot;</x:Formula>
 </x:ExcelName>
 <x:ExcelName>
  <x:Name>Misc</x:Name>
  <x:SheetIndex>1</x:SheetIndex>
  <x:Formula>='ELS-Others'!#REF!</x:Formula>
 </x:ExcelName>
 <x:ExcelName>
  <x:Name>Misc</x:Name>
  <x:Formula>=#REF!</x:Formula>
 </x:ExcelName>
 <x:ExcelName>
  <x:Name>Month</x:Name>
  <x:Formula>=#REF!</x:Formula>
 </x:ExcelName>
 <x:ExcelName>
  <x:Name>Obstacle</x:Name>
  <x:SheetIndex>1</x:SheetIndex>
  <x:Formula>='ELS-Others'!#REF!</x:Formula>
 </x:ExcelName>
 <x:ExcelName>
  <x:Name>Obstacle</x:Name>
  <x:Formula>=#REF!</x:Formula>
 </x:ExcelName>
 <x:ExcelName>
  <x:Name>Other</x:Name>
  <x:SheetIndex>1</x:SheetIndex>
  <x:Formula>='ELS-Others'!#REF!</x:Formula>
 </x:ExcelName>
 <x:ExcelName>
  <x:Name>Other</x:Name>
  <x:Formula>=#REF!</x:Formula>
 </x:ExcelName>
 <x:ExcelName>
  <x:Name>Rdwork</x:Name>
  <x:SheetIndex>1</x:SheetIndex>
  <x:Formula>='ELS-Others'!#REF!</x:Formula>
 </x:ExcelName>
 <x:ExcelName>
  <x:Name>Rdwork</x:Name>
  <x:Formula>=#REF!</x:Formula>
 </x:ExcelName>
 <x:ExcelName>
  <x:Name>Res</x:Name>
  <x:SheetIndex>1</x:SheetIndex>
  <x:Formula>='ELS-Others'!#REF!</x:Formula>
 </x:ExcelName>
 <x:ExcelName>
  <x:Name>Response</x:Name>
  <x:SheetIndex>1</x:SheetIndex>
  <x:Formula>='ELS-Others'!#REF!</x:Formula>
 </x:ExcelName>
 <x:ExcelName>
  <x:Name>Response</x:Name>
  <x:Formula>=#REF!</x:Formula>
 </x:ExcelName>
</xml><![endif]-->
</head>


<body link=blue vlink=purple class=xl28>

<table x:str border=0>

 <col class=xl30 width=68 style='mso-width-source:userset;mso-width-alt:2486;width:51pt'>
 <col class=xl28 width=103 style='mso-width-source:userset;mso-width-alt:3766;width:77pt'>
 <col class=xl28 width=148 style='mso-width-source:userset;mso-width-alt:5412;width:111pt'>
 <col class=xl28 width=91 style='mso-width-source:userset;mso-width-alt:3328;width:68pt'>
 <col class=xl28 width=89 style='mso-width-source:userset;mso-width-alt:3254;width:67pt'>
 <col class=xl28 width=82 style='mso-width-source:userset;mso-width-alt:2998;width:62pt'>
 <col class=xl29 width=87 style='mso-width-source:userset;mso-width-alt:3181;width:65pt'>
 <col class=xl28 width=80 style='mso-width-source:userset;mso-width-alt:2925;width:60pt'>
 <col class=xl28 width=89 style='mso-width-source:userset;mso-width-alt:3254;width:67pt'>
 <col class=xl28 width=99 style='mso-width-source:userset;mso-width-alt:3620;width:74pt'>
 <col class=xl28 width=85 style='mso-width-source:userset;mso-width-alt:3108;width:64pt'>
 <col class=xl28 width=92 style='mso-width-source:userset;mso-width-alt:3364;width:69pt'>
 <col class=xl28 width=600 style='mso-width-source:userset;width:400pt;'>
 
 <tr class=xl28 height=31 style='mso-height-source:userset;height:23.25pt'>
  <td colspan=13 height=31 class=xl76 width=1252 style='height:23.25pt;width:939pt'> ELS - Other Information <rw:field id="field" src="CF_locdesc"> &Field </rw:field></td>
 <!-- <td class=xl28 width=60 style='width:45pt'></td> -->
 </tr>

<!-- Segment 1 -->

 <tr class=xl28 height=20 style='mso-height-source:userset;height:15.0pt'>
 <td colspan=13></td>
 </tr>

 <tr height=28 style='mso-height-source:userset;height:21.0pt'>
  <td colspan=3 height=28 class=x189 style='height:21.0pt'>Segment 1</td>
  <td colspan=3 height=28 class=x189 style='height:21.0pt'>From (km) <rw:field id="P_STARTPOINT1" src="P_STARTPOINT1"> &Field </rw:field></td>
  <td colspan=3 height=28 class=x189 style='height:21.0pt'>To (km) <rw:field id="P_ENDPOINT1" src="P_ENDPOINT1"> &Field </rw:field></td>
  <td colspan=3 height=28 class=x189 style='height:21.0pt'>Response (mins) <rw:field id="P_RESPONSE1" src="P_RESPONSE1"> &Field </rw:field></td>        
  <td height=28 class=x189 style='height:21.0pt'>Clearance (mins) <rw:field id="P_CLEARANCE1" src="P_CLEARANCE1"> &Field </rw:field></td>
 </tr>

 <tr class=xl28 height=28 style='mso-height-source:userset;height:21.0pt'>
  <td colspan=13 height=28 class=xl77 style='height:21.0pt'>Road Works /Obstacle / Miscellaneous etc</td>
 </tr>

 <tr class=xl47 height=20 style='mso-height-source:userset;height:15.0pt'>
  <td rowspan=3 height=66 class=xl56 style='height:49.5pt;border-top:none'>S/N</td>
  <td rowspan=3 class=xl57 style='border-top:none'>Date</td>
  <td rowspan=3 class=xl57 style='border-top:none'>ELS_ID</td>
  <td rowspan=3 class=xl58 style='border-bottom:.5pt solid black;border-top:none'>IR</td>
  <td colspan=3 class=xl59 style='border-right:.5pt solid black;border-left:none'>IR Type</td>
  <td colspan=5 rowspan=2 class=xl62 style='border-right:.5pt solid black;border-bottom:.5pt solid black'>EMAS Vehicle Recovery Service</td>
  <td rowspan=3 class=xl88 style='border-bottom:.5pt solid black;border-top:none'>Description / Details</td>
 </tr>

 <tr class=xl47 height=21 style='mso-height-source:userset;height:15.75pt'>
  <td rowspan=2 height=46 class=xl66 width=89 style='border-bottom:.5pt solid black;height:34.5pt;width:67pt' x:str="Road Work ">Road Work </td>
  <td rowspan=2 class=xl66 width=82 style='border-bottom:.5pt solid black;width:62pt'>Obstacle</td>
  <td rowspan=2 class=xl65 style='border-bottom:.5pt solid black'>Misc</td>
 </tr>

 <tr class=xl47 height=25 style='mso-height-source:userset;height:18.75pt'>
  <td height=25 class=xl57 style='height:18.75pt;border-top:none;border-left:none'>Called</td>
  <td class=xl57 style='border-top:none;border-left:none'>Arrived</td>
  <td class=xl57 style='border-top:none;border-left:none'>Cleared</td>
  <td class=xl57 style='border-top:none;border-left:none'>Response</td>
  <td class=xl57 style='border-top:none;border-left:none'>Clearance</td>
 </tr>

<!-- details -->
<rw:foreach id="g_rownum" src="g_rownum">

 <tr class=xl29 height=25 style='mso-height-source:auto'>
  <td height=25 class=xl31 style='height:18.75pt;border-top:none' x:num><rw:field id="SN" src="Rownum"> &Field </rw:field></td>
  <td class=xl32 style='border-top:none;border-left:none'><rw:field id="IRdate" src="date_time"> &Field </rw:field></td>
  <td class=xl32 style='border-top:none;border-left:none'><rw:field id="ELS" src="ELS_ID"> &Field </rw:field></td>
  <td class=xl34 style='border-left:none' x:num><rw:field id="IR" src="IR_ID"> &Field </rw:field></td>
  <td class=xl33 width=89 style='border-left:none;width:67pt'><rw:field id="Rdwork" src="rdwk"> &Field </rw:field></td>
  <td class=xl33 width=82 style='border-left:none;width:62pt'><rw:field id="Obs" src="obs"> &Field </rw:field></td>
  <td class=xl34 style='border-left:none'><rw:field id="Misc" src="misc"> &Field </rw:field></td>
  <td class=xl32 style='border-top:none;border-left:none' ><rw:field id="Called" src="called"> &Field </rw:field></td>
  <td class=xl32 style='border-top:none;border-left:none' ><rw:field id="Arrived" src="Arrived"> &Field </rw:field></td>
  <td class=xl32 style='border-top:none;border-left:none' ><rw:field id="Cleared" src="Departure"> &Field </rw:field></td>
  <td class=xl34 style='border-top:none;border-left:none' x:num><rw:field id="Response" src="Resp_time"> &Field </rw:field></td>
  <td class=xl34 style='border-top:none;border-left:none' x:num><rw:field id="Clearance" src="clear_time"> &Field </rw:field></td>
  <td class=xl34 style='border-top:none;border-left:none' ><rw:field id="Comments" src="detail"> &Field </rw:field></td>
 </tr>
 
</rw:foreach>

<!-- sub-total -->
<tr class=xl29 height=24 style='mso-height-source:userset;height:18.0pt'>
  <td colspan=4 height=24 class=xl59 style='border-right:.5pt solid black;
  height:18.0pt'>SUB-TOTAL</td>
  <td class=xl91 style='border-top:none;border-left:none' x:num><rw:field id="cs_rdwk" src="cs_rdwk"> &Field </rw:field></td>
  <td class=xl91 style='border-top:none;border-left:none' x:num><rw:field id="cs_obs" src="cs_obs"> &Field </rw:field></td>
  <td class=xl91 style='border-top:none;border-left:none' x:num><rw:field id="cs_misc" src="cs_misc"> &Field </rw:field></td>
  <td colspan=3 class=xl86 style='border-right:.5pt solid black;border-left:none'>Total</td>
  <td class=xl91 style='border-top:none;border-left:none' x:num><rw:field id="cs_resp" src="cs_resp"> &Field </rw:field></td>
  <td class=xl91 style='border-top:none;border-left:none' x:num><rw:field id="cs_clear" src="cs_clear"> &Field </rw:field></td>
  <td class=xl29 style='border-top:none;border-bottom:.5pt solid black;border-right:.5pt solid black'> </td>
</tr>

<!-- total -->
<tr class=xl29 height=24 style='mso-height-source:userset;height:18.0pt'>
  <td colspan=4 rowspan=6 height=144 class=xl59 style='border-right:.5pt solid black;height:108.0pt' x:str="TOTAL ">TOTAL </td>
  <td colspan=3 rowspan=6 class=xl80 style='border-right:.5pt solid black;border-bottom:.5pt solid black' x:num><rw:field id="cs_total" src="cs_total"> &Field </rw:field></td>

  <td colspan=3 class=xl86 style='border-right:.5pt solid black;height:18.0pt;border-left:none'>Response exceeds threshold</td>
  <td class=xl91 style='border-top:none;border-left:none' x:num><rw:field id="cp_respgtresp1" src="cp_respgtresp1"> &Field </rw:field></td>
  <td class=xl91 style='border-top:none;border-left:none' x:num><rw:field id="cp_cleargtresp1" src="cp_cleargtresp1"> &Field </rw:field></td>
  <td class=xl29 style='border-top:none;border-bottom:.5pt solid black;border-right:.5pt solid black'> </td>
 </tr>

<tr class=xl29 height=24 style='mso-height-source:userset;height:18.0pt'>  
  <td colspan=3 height=24 class=xl86 style='border-right:.5pt solid black;border-left:none'>Clearance exceeds threshold</td>
  <td class=xl91 style='border-top:none;border-left:none' x:num><rw:field id="cp_respgtclear1" src="cp_respgtclear1"> &Field </rw:field></td>
  <td class=xl91 style='border-top:none;border-left:none' x:num><rw:field id="cp_cleargtclear1" src="cp_cleargtclear1"> &Field </rw:field></td>
  <td class=xl29 style='border-top:none;border-bottom:.5pt solid black;border-right:.5pt solid black'> </td>
 </tr>

 <tr class=xl29 height=24 style='mso-height-source:userset;height:18.0pt'>
  <td colspan=3 height=24 class=xl86 style='border-right:.5pt solid black;height:18.0pt;border-left:none'>Response within threshold</td>
  <td class=xl75 style='border-top:none;border-left:none' x:num><rw:field id="cp_respltresp1" src="cp_respltresp1"> &Field </rw:field></td>
  <td class=xl75 style='border-top:none;border-left:none' x:num><rw:field id="cp_clearltresp1" src="cp_clearltresp1"> &Field </rw:field></td>
  <td class=xl29 style='border-top:none;border-bottom:.5pt solid black;border-right:.5pt solid black'> </td>
 </tr>

 <tr class=xl29 height=24 style='mso-height-source:userset;height:18.0pt'>
  <td colspan=3 height=24 class=xl86 style='border-right:.5pt solid black;height:18.0pt;border-left:none'>Clearance within threshold</td>
  <td class=xl75 style='border-top:none;border-left:none' x:num><rw:field id="cp_respltclear1" src="cp_respltclear1"> &Field </rw:field></td>
  <td class=xl75 style='border-top:none;border-left:none' x:num><rw:field id="cp_clearltclear1" src="cp_clearltclear1"> &Field </rw:field></td>
  <td class=xl29 style='border-top:none;border-bottom:.5pt solid black;border-right:.5pt solid black'> </td>
 </tr>

 <tr class=xl29 height=24 style='mso-height-source:userset;height:18.0pt'>
  <td colspan=3 height=24 class=xl86 style='border-right:.5pt solid black;height:18.0pt;border-left:none'>Average Time</td>
  <td class=xl90 style='border-top:none;border-left:none' x:num><rw:field id="ave_resp_time" src="ave_resp_time"> &Field </rw:field></td>
  <td class=xl90 style='border-top:none;border-left:none' x:num><rw:field id="ave_clear_time" src="ave_clear_time"> &Field </rw:field></td>
  <td class=xl29 style='border-top:none;border-bottom:.5pt solid black;border-right:.5pt solid black'> </td>
 </tr>

 <tr class=xl29 height=24 style='mso-height-source:userset;height:18.0pt'>
  <td colspan=3 height=24 class=xl86 style='border-right:.5pt solid black;height:18.0pt;border-left:none'>Vehicles moved off before TC arrival</td>
  <td colspan=2 class=xl74 style='border-left:none' x:num><rw:field id="cp_veh_moveoff" src="cp_veh_moveoff"> &Field </rw:field></td>
  <td class=xl29 style='border-top:none;border-bottom:.5pt solid black;border-right:.5pt solid black'> </td>
 </tr>

<!-- Segment 2 -->

<tr class=xl28 height=20 style='mso-height-source:userset;height:15.0pt'>
 <td colspan=13></td>
 </tr>

 <tr height=28 style='mso-height-source:userset;height:21.0pt'>
  <td colspan=3 height=28 class=x189 style='height:21.0pt'>Segment 2</td>
  <td colspan=3 height=28 class=x189 style='height:21.0pt'>From (km) <rw:field id="P_STARTPOINT2" src="P_STARTPOINT2"> &Field </rw:field></td>
  <td colspan=3 height=28 class=x189 style='height:21.0pt'>To (km) <rw:field id="P_ENDPOINT2" src="P_ENDPOINT2"> &Field </rw:field></td>
  <td colspan=3 height=28 class=x189 style='height:21.0pt'>Response (mins) <rw:field id="P_RESPONSE2" src="P_RESPONSE2"> &Field </rw:field></td>        
  <td height=28 class=x189 style='height:21.0pt'>Clearance (mins) <rw:field id="P_CLEARANCE2" src="P_CLEARANCE2"> &Field </rw:field></td>
 </tr>

 <tr class=xl28 height=28 style='mso-height-source:userset;height:21.0pt'>
  <td colspan=13 height=28 class=xl77 style='height:21.0pt'>Road Works /Obstacle / Miscellaneous etc</td>
 </tr>

 <tr class=xl47 height=20 style='mso-height-source:userset;height:15.0pt'>
  <td rowspan=3 height=66 class=xl56 style='height:49.5pt;border-top:none'>S/N</td>
  <td rowspan=3 class=xl57 style='border-top:none'>Date</td>
  <td rowspan=3 class=xl57 style='border-top:none'>ELS_ID</td>
  <td rowspan=3 class=xl58 style='border-bottom:.5pt solid black;border-top:none'>IR</td>
  <td colspan=3 class=xl59 style='border-right:.5pt solid black;border-left:none'>IR Type</td>
  <td colspan=5 rowspan=2 class=xl62 style='border-right:.5pt solid black;border-bottom:.5pt solid black'>EMAS Vehicle Recovery Service</td>
  <td rowspan=3 class=xl88 style='border-bottom:.5pt solid black;border-top:none'>Description / Details</td>
 </tr>

 <tr class=xl47 height=21 style='mso-height-source:userset;height:15.75pt'>
  <td rowspan=2 height=46 class=xl66 width=89 style='border-bottom:.5pt solid black;height:34.5pt;width:67pt' x:str="Road Work ">Road Work </td>
  <td rowspan=2 class=xl66 width=82 style='border-bottom:.5pt solid black;width:62pt'>Obstacle</td>
  <td rowspan=2 class=xl65 style='border-bottom:.5pt solid black'>Misc</td>
 </tr>

 <tr class=xl47 height=25 style='mso-height-source:userset;height:18.75pt'>
  <td height=25 class=xl57 style='height:18.75pt;border-top:none;border-left:none'>Called</td>
  <td class=xl57 style='border-top:none;border-left:none'>Arrived</td>
  <td class=xl57 style='border-top:none;border-left:none'>Cleared</td>
  <td class=xl57 style='border-top:none;border-left:none'>Response</td>
  <td class=xl57 style='border-top:none;border-left:none'>Clearance</td>
 </tr>

<!-- details -->
<rw:foreach id="g_rownum1" src="g_rownum1">

 <tr class=xl29 height=25 style='mso-height-source:auto'>
  <td height=25 class=xl31 style='height:18.75pt;border-top:none' x:num><rw:field id="SN1" src="Rownum1"> &Field </rw:field></td>
  <td class=xl32 style='border-top:none;border-left:none'><rw:field id="IRdate1" src="date_time1"> &Field </rw:field></td>
  <td class=xl32 style='border-top:none;border-left:none'><rw:field id="ELS1" src="ELS_ID1"> &Field </rw:field></td>
  <td class=xl34 style='border-left:none' x:num><rw:field id="IR1" src="IR_ID1"> &Field </rw:field></td>
  <td class=xl33 width=89 style='border-left:none;width:67pt'><rw:field id="Rdwork1" src="rdwk1"> &Field </rw:field></td>
  <td class=xl33 width=82 style='border-left:none;width:62pt'><rw:field id="Obs1" src="obs1"> &Field </rw:field></td>
  <td class=xl34 style='border-left:none'><rw:field id="Misc1" src="misc1"> &Field </rw:field></td>
  <td class=xl32 style='border-top:none;border-left:none' ><rw:field id="Called1" src="called1"> &Field </rw:field></td>
  <td class=xl32 style='border-top:none;border-left:none' ><rw:field id="Arrived1" src="Arrived1"> &Field </rw:field></td>
  <td class=xl32 style='border-top:none;border-left:none' ><rw:field id="Cleared1" src="Departure1"> &Field </rw:field></td>
  <td class=xl34 style='border-top:none;border-left:none' x:num><rw:field id="Response1" src="Resp_time1"> &Field </rw:field></td>
  <td class=xl34 style='border-top:none;border-left:none' x:num><rw:field id="Clearance1" src="clear_time1"> &Field </rw:field></td>
  <td class=xl34 style='border-top:none;border-left:none' ><rw:field id="Comments1" src="detail1"> &Field </rw:field></td>
 </tr>
 
</rw:foreach>

<!-- sub-total -->
<tr class=xl29 height=24 style='mso-height-source:userset;height:18.0pt'>
  <td colspan=4 height=24 class=xl59 style='border-right:.5pt solid black;
  height:18.0pt'>SUB-TOTAL</td>
  <td class=xl91 style='border-top:none;border-left:none' x:num><rw:field id="cs_rdwk1" src="cs_rdwk1"> &Field </rw:field></td>
  <td class=xl91 style='border-top:none;border-left:none' x:num><rw:field id="cs_obs1" src="cs_obs1"> &Field </rw:field></td>
  <td class=xl91 style='border-top:none;border-left:none' x:num><rw:field id="cs_misc1" src="cs_misc1"> &Field </rw:field></td>
  <td colspan=3 class=xl86 style='border-right:.5pt solid black;border-left:none'>Total</td>
  <td class=xl91 style='border-top:none;border-left:none' x:num><rw:field id="cs_resp1" src="cs_resp1"> &Field </rw:field></td>
  <td class=xl91 style='border-top:none;border-left:none' x:num><rw:field id="cs_clear1" src="cs_clear1"> &Field </rw:field></td>
  <td class=xl29 style='border-top:none;border-bottom:.5pt solid black;border-right:.5pt solid black'> </td>
</tr>

<!-- total -->
<tr class=xl29 height=24 style='mso-height-source:userset;height:18.0pt'>
  <td colspan=4 rowspan=6 height=144 class=xl59 style='border-right:.5pt solid black;height:108.0pt' x:str="TOTAL ">TOTAL </td>
  <td colspan=3 rowspan=6 class=xl80 style='border-right:.5pt solid black;border-bottom:.5pt solid black' x:num><rw:field id="cs_total1" src="cs_total1"> &Field </rw:field></td>

  <td colspan=3 class=xl86 style='border-right:.5pt solid black;height:18.0pt;border-left:none'>Response exceeds threshold</td>
  <td class=xl91 style='border-top:none;border-left:none' x:num><rw:field id="cp_respgtresp2" src="cp_respgtresp2"> &Field </rw:field></td>
  <td class=xl91 style='border-top:none;border-left:none' x:num><rw:field id="cp_cleargtresp2" src="cp_cleargtresp2"> &Field </rw:field></td>
  <td class=xl29 style='border-top:none;border-bottom:.5pt solid black;border-right:.5pt solid black'> </td>
 </tr>

<tr class=xl29 height=24 style='mso-height-source:userset;height:18.0pt'>  
  <td colspan=3 height=24 class=xl86 style='border-right:.5pt solid black;border-left:none'>Clearance exceeds threshold</td>
  <td class=xl91 style='border-top:none;border-left:none' x:num><rw:field id="cp_respgtclear2" src="cp_respgtclear2"> &Field </rw:field></td>
  <td class=xl91 style='border-top:none;border-left:none' x:num><rw:field id="cp_cleargtclear2" src="cp_cleargtclear2"> &Field </rw:field></td>
  <td class=xl29 style='border-top:none;border-bottom:.5pt solid black;border-right:.5pt solid black'> </td>
 </tr>

 <tr class=xl29 height=24 style='mso-height-source:userset;height:18.0pt'>
  <td colspan=3 height=24 class=xl86 style='border-right:.5pt solid black;height:18.0pt;border-left:none'>Response within threshold</td>
  <td class=xl75 style='border-top:none;border-left:none' x:num><rw:field id="cp_respltresp2" src="cp_respltresp2"> &Field </rw:field></td>
  <td class=xl75 style='border-top:none;border-left:none' x:num><rw:field id="cp_clearltresp2" src="cp_clearltresp2"> &Field </rw:field></td>
  <td class=xl29 style='border-top:none;border-bottom:.5pt solid black;border-right:.5pt solid black'> </td>
 </tr>

 <tr class=xl29 height=24 style='mso-height-source:userset;height:18.0pt'>
  <td colspan=3 height=24 class=xl86 style='border-right:.5pt solid black;height:18.0pt;border-left:none'>Clearance within threshold</td>
  <td class=xl75 style='border-top:none;border-left:none' x:num><rw:field id="cp_respltclear2" src="cp_respltclear2"> &Field </rw:field></td>
  <td class=xl75 style='border-top:none;border-left:none' x:num><rw:field id="cp_clearltclear2" src="cp_clearltclear2"> &Field </rw:field></td>
  <td class=xl29 style='border-top:none;border-bottom:.5pt solid black;border-right:.5pt solid black'> </td>
 </tr>

 <tr class=xl29 height=24 style='mso-height-source:userset;height:18.0pt'>
  <td colspan=3 height=24 class=xl86 style='border-right:.5pt solid black;height:18.0pt;border-left:none'>Average Time</td>
  <td class=xl90 style='border-top:none;border-left:none' x:num><rw:field id="ave_resp_time1" src="ave_resp_time1"> &Field </rw:field></td>
  <td class=xl90 style='border-top:none;border-left:none' x:num><rw:field id="ave_clear_time1" src="ave_clear_time1"> &Field </rw:field></td>
  <td class=xl29 style='border-top:none;border-bottom:.5pt solid black;border-right:.5pt solid black'> </td>
 </tr>

 <tr class=xl29 height=24 style='mso-height-source:userset;height:18.0pt'>
  <td colspan=3 height=24 class=xl86 style='border-right:.5pt solid black;height:18.0pt;border-left:none'>Vehicles moved off before TC arrival</td>
  <td colspan=2 class=xl74 style='border-left:none' x:num><rw:field id="cp_veh_moveoff1" src="cp_veh_moveoff1"> &Field </rw:field></td>
  <td class=xl29 style='border-top:none;border-bottom:.5pt solid black;border-right:.5pt solid black'> </td>
 </tr>

<!-- Segment 3 -->

<tr class=xl28 height=20 style='mso-height-source:userset;height:15.0pt'>
 <td colspan=13></td>
 </tr>

 <tr height=28 style='mso-height-source:userset;height:21.0pt'>
  <td colspan=3 height=28 class=x189 style='height:21.0pt'>Segment 3</td>
  <td colspan=3 height=28 class=x189 style='height:21.0pt'>From (km) <rw:field id="P_STARTPOINT3" src="P_STARTPOINT3"> &Field </rw:field></td>
  <td colspan=3 height=28 class=x189 style='height:21.0pt'>To (km) <rw:field id="P_ENDPOINT3" src="P_ENDPOINT3"> &Field </rw:field></td>
  <td colspan=3 height=28 class=x189 style='height:21.0pt'>Response (mins) <rw:field id="P_RESPONSE3" src="P_RESPONSE3"> &Field </rw:field></td>        
  <td height=28 class=x189 style='height:21.0pt'>Clearance (mins) <rw:field id="P_CLEARANCE3" src="P_CLEARANCE3"> &Field </rw:field></td>
 </tr>

 <tr class=xl28 height=28 style='mso-height-source:userset;height:21.0pt'>
  <td colspan=13 height=28 class=xl77 style='height:21.0pt'>Road Works /
  Obstacle / Miscellaneous etc</td>
 </tr>

 <tr class=xl47 height=20 style='mso-height-source:userset;height:15.0pt'>
  <td rowspan=3 height=66 class=xl56 style='height:49.5pt;border-top:none'>S/N</td>
  <td rowspan=3 class=xl57 style='border-top:none'>Date</td>
  <td rowspan=3 class=xl57 style='border-top:none'>ELS_ID</td>
  <td rowspan=3 class=xl58 style='border-bottom:.5pt solid black;border-top:none'>IR</td>
  <td colspan=3 class=xl59 style='border-right:.5pt solid black;border-left:none'>IR Type</td>
  <td colspan=5 rowspan=2 class=xl62 style='border-right:.5pt solid black;border-bottom:.5pt solid black'>EMAS Vehicle Recovery Service</td>
  <td rowspan=3 class=xl88 style='border-bottom:.5pt solid black;border-top:none'>Description / Details</td>
 </tr>

 <tr class=xl47 height=21 style='mso-height-source:userset;height:15.75pt'>
  <td rowspan=2 height=46 class=xl66 width=89 style='border-bottom:.5pt solid black;height:34.5pt;width:67pt' x:str="Road Work ">Road Work </td>
  <td rowspan=2 class=xl66 width=82 style='border-bottom:.5pt solid black;width:62pt'>Obstacle</td>
  <td rowspan=2 class=xl65 style='border-bottom:.5pt solid black'>Misc</td>
 </tr>

 <tr class=xl47 height=25 style='mso-height-source:userset;height:18.75pt'>
  <td height=25 class=xl57 style='height:18.75pt;border-top:none;border-left:none'>Called</td>
  <td class=xl57 style='border-top:none;border-left:none'>Arrived</td>
  <td class=xl57 style='border-top:none;border-left:none'>Cleared</td>
  <td class=xl57 style='border-top:none;border-left:none'>Response</td>
  <td class=xl57 style='border-top:none;border-left:none'>Clearance</td>
 </tr>

<!-- details -->
<rw:foreach id="g_rownum2" src="g_rownum2">

 <tr class=xl29 height=25 style='mso-height-source:auto'>
  <td height=25 class=xl31 style='height:18.75pt;border-top:none' x:num><rw:field id="SN2" src="Rownum2"> &Field </rw:field></td>
  <td class=xl32 style='border-top:none;border-left:none'><rw:field id="IRdate2" src="date_time2"> &Field </rw:field></td>
  <td class=xl32 style='border-top:none;border-left:none'><rw:field id="ELS2" src="ELS_ID2"> &Field </rw:field></td>
  <td class=xl34 style='border-left:none' x:num><rw:field id="IR2" src="IR_ID2"> &Field </rw:field></td>
  <td class=xl33 width=89 style='border-left:none;width:67pt'><rw:field id="Rdwork2" src="rdwk2"> &Field </rw:field></td>
  <td class=xl33 width=82 style='border-left:none;width:62pt'><rw:field id="Obs2" src="obs2"> &Field </rw:field></td>
  <td class=xl34 style='border-left:none'><rw:field id="Misc2" src="misc2"> &Field </rw:field></td>
  <td class=xl32 style='border-top:none;border-left:none' ><rw:field id="Called2" src="called2"> &Field </rw:field></td>
  <td class=xl32 style='border-top:none;border-left:none' ><rw:field id="Arrived2" src="Arrived2"> &Field </rw:field></td>
  <td class=xl32 style='border-top:none;border-left:none' ><rw:field id="Cleared2" src="Departure2"> &Field </rw:field></td>
  <td class=xl34 style='border-top:none;border-left:none' x:num><rw:field id="Response2" src="Resp_time2"> &Field </rw:field></td>
  <td class=xl34 style='border-top:none;border-left:none' x:num><rw:field id="Clearance2" src="clear_time2"> &Field </rw:field></td>
  <td class=xl34 style='border-top:none;border-left:none' ><rw:field id="Comments2" src="detail2"> &Field </rw:field></td>
 </tr>
 
</rw:foreach>

<!-- sub-total -->
<tr class=xl29 height=24 style='mso-height-source:userset;height:18.0pt'>
  <td colspan=4 height=24 class=xl59 style='border-right:.5pt solid black;
  height:18.0pt'>SUB-TOTAL</td>
  <td class=xl91 style='border-top:none;border-left:none' x:num><rw:field id="cs_rdwk2" src="cs_rdwk2"> &Field </rw:field></td>
  <td class=xl91 style='border-top:none;border-left:none' x:num><rw:field id="cs_obs2" src="cs_obs2"> &Field </rw:field></td>
  <td class=xl91 style='border-top:none;border-left:none' x:num><rw:field id="cs_misc2" src="cs_misc2"> &Field </rw:field></td>
  <td colspan=3 class=xl86 style='border-right:.5pt solid black;border-left:none'>Total</td>
  <td class=xl91 style='border-top:none;border-left:none' x:num><rw:field id="cs_resp2" src="cs_resp2"> &Field </rw:field></td>
  <td class=xl91 style='border-top:none;border-left:none' x:num><rw:field id="cs_clear2" src="cs_clear2"> &Field </rw:field></td>
  <td class=xl29 style='border-top:none;border-bottom:.5pt solid black;border-right:.5pt solid black'> </td>
</tr>

<!-- total -->
<tr class=xl29 height=24 style='mso-height-source:userset;height:18.0pt'>
  <td colspan=4 rowspan=6 height=144 class=xl59 style='border-right:.5pt solid black;height:108.0pt' x:str="TOTAL ">TOTAL </td>
  <td colspan=3 rowspan=6 class=xl80 style='border-right:.5pt solid black;border-bottom:.5pt solid black' x:num><rw:field id="cs_total2" src="cs_total2"> &Field </rw:field></td>

  <td colspan=3 class=xl86 style='border-right:.5pt solid black;height:18.0pt;border-left:none'>Response exceeds threshold</td>
  <td class=xl91 style='border-top:none;border-left:none' x:num><rw:field id="cp_respgtresp3" src="cp_respgtresp3"> &Field </rw:field></td>
  <td class=xl91 style='border-top:none;border-left:none' x:num><rw:field id="cp_cleargtresp3" src="cp_cleargtresp3"> &Field </rw:field></td>
  <td class=xl29 style='border-top:none;border-bottom:.5pt solid black;border-right:.5pt solid black'> </td>
 </tr>

<tr class=xl29 height=24 style='mso-height-source:userset;height:18.0pt'>  
  <td colspan=3 height=24 class=xl86 style='border-right:.5pt solid black;border-left:none'>Clearance exceeds threshold</td>
  <td class=xl91 style='border-top:none;border-left:none' x:num><rw:field id="cp_respgtclear3" src="cp_respgtclear3"> &Field </rw:field></td>
  <td class=xl91 style='border-top:none;border-left:none' x:num><rw:field id="cp_cleargtclear3" src="cp_cleargtclear3"> &Field </rw:field></td>
  <td class=xl29 style='border-top:none;border-bottom:.5pt solid black;border-right:.5pt solid black'> </td>
 </tr>

 <tr class=xl29 height=24 style='mso-height-source:userset;height:18.0pt'>
  <td colspan=3 height=24 class=xl86 style='border-right:.5pt solid black;height:18.0pt;border-left:none'>Response within threshold</td>
  <td class=xl75 style='border-top:none;border-left:none' x:num><rw:field id="cp_respltresp3" src="cp_respltresp3"> &Field </rw:field></td>
  <td class=xl75 style='border-top:none;border-left:none' x:num><rw:field id="cp_clearltresp3" src="cp_clearltresp3"> &Field </rw:field></td>
  <td class=xl29 style='border-top:none;border-bottom:.5pt solid black;border-right:.5pt solid black'> </td>
 </tr>

 <tr class=xl29 height=24 style='mso-height-source:userset;height:18.0pt'>
  <td colspan=3 height=24 class=xl86 style='border-right:.5pt solid black;height:18.0pt;border-left:none'>Clearance within threshold</td>
  <td class=xl75 style='border-top:none;border-left:none' x:num><rw:field id="cp_respltclear3" src="cp_respltclear3"> &Field </rw:field></td>
  <td class=xl75 style='border-top:none;border-left:none' x:num><rw:field id="cp_clearltclear3" src="cp_clearltclear3"> &Field </rw:field></td>
  <td class=xl29 style='border-top:none;border-bottom:.5pt solid black;border-right:.5pt solid black'> </td>
 </tr>

 <tr class=xl29 height=24 style='mso-height-source:userset;height:18.0pt'>
  <td colspan=3 height=24 class=xl86 style='border-right:.5pt solid black;height:18.0pt;border-left:none'>Average Time</td>
  <td class=xl90 style='border-top:none;border-left:none' x:num><rw:field id="ave_resp_time2" src="ave_resp_time2"> &Field </rw:field></td>
  <td class=xl90 style='border-top:none;border-left:none' x:num><rw:field id="ave_clear_time2" src="ave_clear_time2"> &Field </rw:field></td>
  <td class=xl29 style='border-top:none;border-bottom:.5pt solid black;border-right:.5pt solid black'> </td>
 </tr>

 <tr class=xl29 height=24 style='mso-height-source:userset;height:18.0pt'>
  <td colspan=3 height=24 class=xl86 style='border-right:.5pt solid black;height:18.0pt;border-left:none'>Vehicles moved off before TC arrival</td>
  <td colspan=2 class=xl74 style='border-left:none' x:num><rw:field id="cp_veh_moveoff2" src="cp_veh_moveoff2"> &Field </rw:field></td>
  <td class=xl29 style='border-top:none;border-bottom:.5pt solid black;border-right:.5pt solid black'> </td>
 </tr>


<!-- Segment 4 -->

<tr class=xl28 height=20 style='mso-height-source:userset;height:15.0pt'>
 <td colspan=13></td>
 </tr>

 <tr height=28 style='mso-height-source:userset;height:21.0pt'>
  <td colspan=3 height=28 class=x189 style='height:21.0pt'>Segment 4</td>
  <td colspan=3 height=28 class=x189 style='height:21.0pt'>From (km) <rw:field id="P_STARTPOINT4" src="P_STARTPOINT4"> &Field </rw:field></td>
  <td colspan=3 height=28 class=x189 style='height:21.0pt'>To (km) <rw:field id="P_ENDPOINT4" src="P_ENDPOINT4"> &Field </rw:field></td>
  <td colspan=3 height=28 class=x189 style='height:21.0pt'>Response (mins) <rw:field id="P_RESPONSE4" src="P_RESPONSE4"> &Field </rw:field></td>        
  <td height=28 class=x189 style='height:21.0pt'>Clearance (mins) <rw:field id="P_CLEARANCE4" src="P_CLEARANCE4"> &Field </rw:field></td>
 </tr>

 <tr class=xl28 height=28 style='mso-height-source:userset;height:21.0pt'>
  <td colspan=13 height=28 class=xl77 style='height:21.0pt'>Road Works /
  Obstacle / Miscellaneous etc</td>
 </tr>

 <tr class=xl47 height=20 style='mso-height-source:userset;height:15.0pt'>
  <td rowspan=3 height=66 class=xl56 style='height:49.5pt;border-top:none'>S/N</td>
  <td rowspan=3 class=xl57 style='border-top:none'>Date</td>
  <td rowspan=3 class=xl57 style='border-top:none'>ELS_ID</td>
  <td rowspan=3 class=xl58 style='border-bottom:.5pt solid black;border-top:none'>IR</td>
  <td colspan=3 class=xl59 style='border-right:.5pt solid black;border-left:none'>IR Type</td>
  <td colspan=5 rowspan=2 class=xl62 style='border-right:.5pt solid black;border-bottom:.5pt solid black'>EMAS Vehicle Recovery Service</td>
  <td rowspan=3 class=xl88 style='border-bottom:.5pt solid black;border-top:none'>Description / Details</td>
 </tr>

 <tr class=xl47 height=21 style='mso-height-source:userset;height:15.75pt'>
  <td rowspan=2 height=46 class=xl66 width=89 style='border-bottom:.5pt solid black;height:34.5pt;width:67pt' x:str="Road Work ">Road Work </td>
  <td rowspan=2 class=xl66 width=82 style='border-bottom:.5pt solid black;width:62pt'>Obstacle</td>
  <td rowspan=2 class=xl65 style='border-bottom:.5pt solid black'>Misc</td>
 </tr>

 <tr class=xl47 height=25 style='mso-height-source:userset;height:18.75pt'>
  <td height=25 class=xl57 style='height:18.75pt;border-top:none;border-left:none'>Called</td>
  <td class=xl57 style='border-top:none;border-left:none'>Arrived</td>
  <td class=xl57 style='border-top:none;border-left:none'>Cleared</td>
  <td class=xl57 style='border-top:none;border-left:none'>Response</td>
  <td class=xl57 style='border-top:none;border-left:none'>Clearance</td>
 </tr>

<!-- details -->
<rw:foreach id="g_rownum3" src="g_rownum3">

 <tr class=xl29 height=25 style='mso-height-source:auto'>
  <td height=25 class=xl31 style='height:18.75pt;border-top:none' x:num><rw:field id="SN3" src="Rownum3"> &Field </rw:field></td>
  <td class=xl32 style='border-top:none;border-left:none'><rw:field id="IRdate3" src="date_time3"> &Field </rw:field></td>
  <td class=xl32 style='border-top:none;border-left:none'><rw:field id="ELS3" src="ELS_ID3"> &Field </rw:field></td>
  <td class=xl34 style='border-left:none' x:num><rw:field id="IR3" src="IR_ID3"> &Field </rw:field></td>
  <td class=xl33 width=89 style='border-left:none;width:67pt'><rw:field id="Rdwork3" src="rdwk3"> &Field </rw:field></td>
  <td class=xl33 width=82 style='border-left:none;width:62pt'><rw:field id="Obs3" src="obs3"> &Field </rw:field></td>
  <td class=xl34 style='border-left:none'><rw:field id="Misc3" src="misc3"> &Field </rw:field></td>
  <td class=xl32 style='border-top:none;border-left:none' ><rw:field id="Called3" src="called3"> &Field </rw:field></td>
  <td class=xl32 style='border-top:none;border-left:none' ><rw:field id="Arrived3" src="Arrived3"> &Field </rw:field></td>
  <td class=xl32 style='border-top:none;border-left:none' ><rw:field id="Cleared3" src="Departure3"> &Field </rw:field></td>
  <td class=xl34 style='border-top:none;border-left:none' x:num><rw:field id="Response3" src="Resp_time3"> &Field </rw:field></td>
  <td class=xl34 style='border-top:none;border-left:none' x:num><rw:field id="Clearance3" src="clear_time3"> &Field </rw:field></td>
  <td class=xl34 style='border-top:none;border-left:none' ><rw:field id="Comments3" src="detail3"> &Field </rw:field></td>
 </tr>
 
</rw:foreach>

<!-- sub-total -->
<tr class=xl29 height=24 style='mso-height-source:userset;height:18.0pt'>
  <td colspan=4 height=24 class=xl59 style='border-right:.5pt solid black;
  height:18.0pt'>SUB-TOTAL</td>
  <td class=xl91 style='border-top:none;border-left:none' x:num><rw:field id="cs_rdwk3" src="cs_rdwk3"> &Field </rw:field></td>
  <td class=xl91 style='border-top:none;border-left:none' x:num><rw:field id="cs_obs3" src="cs_obs3"> &Field </rw:field></td>
  <td class=xl91 style='border-top:none;border-left:none' x:num><rw:field id="cs_misc3" src="cs_misc3"> &Field </rw:field></td>
  <td colspan=3 class=xl86 style='border-right:.5pt solid black;border-left:none'>Total</td>
  <td class=xl91 style='border-top:none;border-left:none' x:num><rw:field id="cs_resp3" src="cs_resp3"> &Field </rw:field></td>
  <td class=xl91 style='border-top:none;border-left:none' x:num><rw:field id="cs_clear3" src="cs_clear3"> &Field </rw:field></td>
  <td class=xl29 style='border-top:none;border-bottom:.5pt solid black;border-right:.5pt solid black'> </td>
</tr>

<!-- total -->
<tr class=xl29 height=24 style='mso-height-source:userset;height:18.0pt'>
  <td colspan=4 rowspan=6 height=144 class=xl59 style='border-right:.5pt solid black;height:108.0pt' x:str="TOTAL ">TOTAL </td>
  <td colspan=3 rowspan=6 class=xl80 style='border-right:.5pt solid black;border-bottom:.5pt solid black' x:num><rw:field id="cs_total3" src="cs_total3"> &Field </rw:field></td>

  <td colspan=3 class=xl86 style='border-right:.5pt solid black;height:18.0pt;border-left:none'>Response exceeds threshold</td>
  <td class=xl91 style='border-top:none;border-left:none' x:num><rw:field id="cp_respgtresp4" src="cp_respgtresp4"> &Field </rw:field></td>
  <td class=xl91 style='border-top:none;border-left:none' x:num><rw:field id="cp_cleargtresp4" src="cp_cleargtresp4"> &Field </rw:field></td>
  <td class=xl29 style='border-top:none;border-bottom:.5pt solid black;border-right:.5pt solid black'> </td>
 </tr>

<tr class=xl29 height=24 style='mso-height-source:userset;height:18.0pt'>  
  <td colspan=3 height=24 class=xl86 style='border-right:.5pt solid black;border-left:none'>Clearance exceeds threshold</td>
  <td class=xl91 style='border-top:none;border-left:none' x:num><rw:field id="cp_respgtclear4" src="cp_respgtclear4"> &Field </rw:field></td>
  <td class=xl91 style='border-top:none;border-left:none' x:num><rw:field id="cp_cleargtclear4" src="cp_cleargtclear4"> &Field </rw:field></td>
  <td class=xl29 style='border-top:none;border-bottom:.5pt solid black;border-right:.5pt solid black'> </td>
 </tr>

 <tr class=xl29 height=24 style='mso-height-source:userset;height:18.0pt'>
  <td colspan=3 height=24 class=xl86 style='border-right:.5pt solid black;height:18.0pt;border-left:none'>Response within threshold</td>
  <td class=xl75 style='border-top:none;border-left:none' x:num><rw:field id="cp_respltresp4" src="cp_respltresp4"> &Field </rw:field></td>
  <td class=xl75 style='border-top:none;border-left:none' x:num><rw:field id="cp_clearltresp4" src="cp_clearltresp4"> &Field </rw:field></td>
  <td class=xl29 style='border-top:none;border-bottom:.5pt solid black;border-right:.5pt solid black'> </td>
 </tr>

 <tr class=xl29 height=24 style='mso-height-source:userset;height:18.0pt'>
  <td colspan=3 height=24 class=xl86 style='border-right:.5pt solid black;height:18.0pt;border-left:none'>Clearance within threshold</td>
  <td class=xl75 style='border-top:none;border-left:none' x:num><rw:field id="cp_respltclear4" src="cp_respltclear4"> &Field </rw:field></td>
  <td class=xl75 style='border-top:none;border-left:none' x:num><rw:field id="cp_clearltclear4" src="cp_clearltclear4"> &Field </rw:field></td>
  <td class=xl29 style='border-top:none;border-bottom:.5pt solid black;border-right:.5pt solid black'> </td>
 </tr>

 <tr class=xl29 height=24 style='mso-height-source:userset;height:18.0pt'>
  <td colspan=3 height=24 class=xl86 style='border-right:.5pt solid black;height:18.0pt;border-left:none'>Average Time</td>
  <td class=xl90 style='border-top:none;border-left:none' x:num><rw:field id="ave_resp_time3" src="ave_resp_time3"> &Field </rw:field></td>
  <td class=xl90 style='border-top:none;border-left:none' x:num><rw:field id="ave_clear_time3" src="ave_clear_time3"> &Field </rw:field></td>
  <td class=xl29 style='border-top:none;border-bottom:.5pt solid black;border-right:.5pt solid black'> </td>
 </tr>

 <tr class=xl29 height=24 style='mso-height-source:userset;height:18.0pt'>
  <td colspan=3 height=24 class=xl86 style='border-right:.5pt solid black;height:18.0pt;border-left:none'>Vehicles moved off before TC arrival</td>
  <td colspan=2 class=xl74 style='border-left:none' x:num><rw:field id="cp_veh_moveoff3" src="cp_veh_moveoff3"> &Field </rw:field></td>
  <td class=xl29 style='border-top:none;border-bottom:.5pt solid black;border-right:.5pt solid black'> </td>
 </tr>


<!-- Segment 5 -->

<tr class=xl28 height=20 style='mso-height-source:userset;height:15.0pt'>
 <td colspan=13></td>
 </tr>

 <tr height=28 style='mso-height-source:userset;height:21.0pt'>
  <td colspan=3 height=28 class=x189 style='height:21.0pt'>Segment 5</td>
  <td colspan=3 height=28 class=x189 style='height:21.0pt'>From (km) <rw:field id="P_STARTPOINT5" src="P_STARTPOINT5"> &Field </rw:field></td>
  <td colspan=3 height=28 class=x189 style='height:21.0pt'>To (km) <rw:field id="P_ENDPOINT5" src="P_ENDPOINT5"> &Field </rw:field></td>
  <td colspan=3 height=28 class=x189 style='height:21.0pt'>Response (mins) <rw:field id="P_RESPONSE5" src="P_RESPONSE5"> &Field </rw:field></td>        
  <td height=28 class=x189 style='height:21.0pt'>Clearance (mins) <rw:field id="P_CLEARANCE5" src="P_CLEARANCE5"> &Field </rw:field></td>
 </tr>

 <tr class=xl28 height=28 style='mso-height-source:userset;height:21.0pt'>
  <td colspan=13 height=28 class=xl77 style='height:21.0pt'>Road Works /
  Obstacle / Miscellaneous etc</td>
 </tr>

 <tr class=xl47 height=20 style='mso-height-source:userset;height:15.0pt'>
  <td rowspan=3 height=66 class=xl56 style='height:49.5pt;border-top:none'>S/N</td>
  <td rowspan=3 class=xl57 style='border-top:none'>Date</td>
  <td rowspan=3 class=xl57 style='border-top:none'>ELS_ID</td>
  <td rowspan=3 class=xl58 style='border-bottom:.5pt solid black;border-top:none'>IR</td>
  <td colspan=3 class=xl59 style='border-right:.5pt solid black;border-left:none'>IR Type</td>
  <td colspan=5 rowspan=2 class=xl62 style='border-right:.5pt solid black;border-bottom:.5pt solid black'>EMAS Vehicle Recovery Service</td>
  <td rowspan=3 class=xl88 style='border-bottom:.5pt solid black;border-top:none'>Description / Details</td>
 </tr>

 <tr class=xl47 height=21 style='mso-height-source:userset;height:15.75pt'>
  <td rowspan=2 height=46 class=xl66 width=89 style='border-bottom:.5pt solid black;height:34.5pt;width:67pt' x:str="Road Work ">Road Work </td>
  <td rowspan=2 class=xl66 width=82 style='border-bottom:.5pt solid black;width:62pt'>Obstacle</td>
  <td rowspan=2 class=xl65 style='border-bottom:.5pt solid black'>Misc</td>
 </tr>

 <tr class=xl47 height=25 style='mso-height-source:userset;height:18.75pt'>
  <td height=25 class=xl57 style='height:18.75pt;border-top:none;border-left:none'>Called</td>
  <td class=xl57 style='border-top:none;border-left:none'>Arrived</td>
  <td class=xl57 style='border-top:none;border-left:none'>Cleared</td>
  <td class=xl57 style='border-top:none;border-left:none'>Response</td>
  <td class=xl57 style='border-top:none;border-left:none'>Clearance</td>
 </tr>

<!-- details -->
<rw:foreach id="g_rownum4" src="g_rownum4">

 <tr class=xl29 height=25 style='mso-height-source:auto'>
  <td height=25 class=xl31 style='height:18.75pt;border-top:none' x:num><rw:field id="SN4" src="Rownum4"> &Field </rw:field></td>
  <td class=xl32 style='border-top:none;border-left:none'><rw:field id="IRdate4" src="date_time4"> &Field </rw:field></td>
  <td class=xl32 style='border-top:none;border-left:none'><rw:field id="ELS4" src="ELS_ID4"> &Field </rw:field></td>
  <td class=xl34 style='border-left:none' x:num><rw:field id="IR4" src="IR_ID4"> &Field </rw:field></td>
  <td class=xl33 width=89 style='border-left:none;width:67pt'><rw:field id="Rdwork4" src="rdwk4"> &Field </rw:field></td>
  <td class=xl33 width=82 style='border-left:none;width:62pt'><rw:field id="Obs4" src="obs4"> &Field </rw:field></td>
  <td class=xl34 style='border-left:none'><rw:field id="Misc4" src="misc4"> &Field </rw:field></td>
  <td class=xl32 style='border-top:none;border-left:none' ><rw:field id="Called4" src="called4"> &Field </rw:field></td>
  <td class=xl32 style='border-top:none;border-left:none' ><rw:field id="Arrived4" src="Arrived4"> &Field </rw:field></td>
  <td class=xl32 style='border-top:none;border-left:none' ><rw:field id="Cleared4" src="Departure4"> &Field </rw:field></td>
  <td class=xl34 style='border-top:none;border-left:none' x:num><rw:field id="Response4" src="Resp_time4"> &Field </rw:field></td>
  <td class=xl34 style='border-top:none;border-left:none' x:num><rw:field id="Clearance4" src="clear_time4"> &Field </rw:field></td>
  <td class=xl34 style='border-top:none;border-left:none' ><rw:field id="Comments4" src="detail4"> &Field </rw:field></td>
 </tr>
 
</rw:foreach>

<!-- sub-total -->
<tr class=xl29 height=24 style='mso-height-source:userset;height:18.0pt'>
  <td colspan=4 height=24 class=xl59 style='border-right:.5pt solid black;
  height:18.0pt'>SUB-TOTAL</td>
  <td class=xl91 style='border-top:none;border-left:none' x:num><rw:field id="cs_rdwk4" src="cs_rdwk4"> &Field </rw:field></td>
  <td class=xl91 style='border-top:none;border-left:none' x:num><rw:field id="cs_obs4" src="cs_obs4"> &Field </rw:field></td>
  <td class=xl91 style='border-top:none;border-left:none' x:num><rw:field id="cs_misc4" src="cs_misc4"> &Field </rw:field></td>
  <td colspan=3 class=xl86 style='border-right:.5pt solid black;border-left:none'>Total</td>
  <td class=xl91 style='border-top:none;border-left:none' x:num><rw:field id="cs_resp4" src="cs_resp4"> &Field </rw:field></td>
  <td class=xl91 style='border-top:none;border-left:none' x:num><rw:field id="cs_clear4" src="cs_clear4"> &Field </rw:field></td>
  <td class=xl29 style='border-top:none;border-bottom:.5pt solid black;border-right:.5pt solid black'> </td>
</tr>

<!-- total -->
<tr class=xl29 height=24 style='mso-height-source:userset;height:18.0pt'>
  <td colspan=4 rowspan=6 height=144 class=xl59 style='border-right:.5pt solid black;height:108.0pt' x:str="TOTAL ">TOTAL </td>
  <td colspan=3 rowspan=6 class=xl80 style='border-right:.5pt solid black;border-bottom:.5pt solid black' x:num><rw:field id="cs_total4" src="cs_total4"> &Field </rw:field></td>

  <td colspan=3 class=xl86 style='border-right:.5pt solid black;height:18.0pt;border-left:none'>Response exceeds threshold</td>
  <td class=xl91 style='border-top:none;border-left:none' x:num><rw:field id="cp_respgtresp5" src="cp_respgtresp5"> &Field </rw:field></td>
  <td class=xl91 style='border-top:none;border-left:none' x:num><rw:field id="cp_cleargtresp5" src="cp_cleargtresp5"> &Field </rw:field></td>
  <td class=xl29 style='border-top:none;border-bottom:.5pt solid black;border-right:.5pt solid black'> </td>
 </tr>

<tr class=xl29 height=24 style='mso-height-source:userset;height:18.0pt'>  
  <td colspan=3 height=24 class=xl86 style='border-right:.5pt solid black;border-left:none'>Clearance exceeds threshold</td>
  <td class=xl91 style='border-top:none;border-left:none' x:num><rw:field id="cp_respgtclear5" src="cp_respgtclear5"> &Field </rw:field></td>
  <td class=xl91 style='border-top:none;border-left:none' x:num><rw:field id="cp_cleargtclear5" src="cp_cleargtclear5"> &Field </rw:field></td>
  <td class=xl29 style='border-top:none;border-bottom:.5pt solid black;border-right:.5pt solid black'> </td>
 </tr>

 <tr class=xl29 height=24 style='mso-height-source:userset;height:18.0pt'>
  <td colspan=3 height=24 class=xl86 style='border-right:.5pt solid black;height:18.0pt;border-left:none'>Response within threshold</td>
  <td class=xl75 style='border-top:none;border-left:none' x:num><rw:field id="cp_respltresp5" src="cp_respltresp5"> &Field </rw:field></td>
  <td class=xl75 style='border-top:none;border-left:none' x:num><rw:field id="cp_clearltresp5" src="cp_clearltresp5"> &Field </rw:field></td>
  <td class=xl29 style='border-top:none;border-bottom:.5pt solid black;border-right:.5pt solid black'> </td>
 </tr>

 <tr class=xl29 height=24 style='mso-height-source:userset;height:18.0pt'>
  <td colspan=3 height=24 class=xl86 style='border-right:.5pt solid black;height:18.0pt;border-left:none'>Clearance within threshold</td>
  <td class=xl75 style='border-top:none;border-left:none' x:num><rw:field id="cp_respltclear5" src="cp_respltclear5"> &Field </rw:field></td>
  <td class=xl75 style='border-top:none;border-left:none' x:num><rw:field id="cp_clearltclear5" src="cp_clearltclear5"> &Field </rw:field></td>
  <td class=xl29 style='border-top:none;border-bottom:.5pt solid black;border-right:.5pt solid black'> </td>
 </tr>

 <tr class=xl29 height=24 style='mso-height-source:userset;height:18.0pt'>
  <td colspan=3 height=24 class=xl86 style='border-right:.5pt solid black;height:18.0pt;border-left:none'>Average Time</td>
  <td class=xl90 style='border-top:none;border-left:none' x:num><rw:field id="ave_resp_time4" src="ave_resp_time4"> &Field </rw:field></td>
  <td class=xl90 style='border-top:none;border-left:none' x:num><rw:field id="ave_clear_time4" src="ave_clear_time4"> &Field </rw:field></td>
  <td class=xl29 style='border-top:none;border-bottom:.5pt solid black;border-right:.5pt solid black'> </td>
 </tr>

 <tr class=xl29 height=24 style='mso-height-source:userset;height:18.0pt'>
  <td colspan=3 height=24 class=xl86 style='border-right:.5pt solid black;height:18.0pt;border-left:none'>Vehicles moved off before TC arrival</td>
  <td colspan=2 class=xl74 style='border-left:none' x:num><rw:field id="cp_veh_moveoff4" src="cp_veh_moveoff4"> &Field </rw:field></td>
  <td class=xl29 style='border-top:none;border-bottom:.5pt solid black;border-right:.5pt solid black'> </td>
 </tr>

<!-- end of segment 5 -->

 <![if supportMisalignedColumns]>
 <tr height=0 style='display:none'>
  <td width=68 style='width:51pt'></td>
  <td width=103 style='width:77pt'></td>
  <td width=148 style='width:111pt'></td>
  <td width=91 style='width:68pt'></td>
  <td width=89 style='width:67pt'></td>
  <td width=82 style='width:62pt'></td>
  <td width=87 style='width:65pt'></td>
  <td width=80 style='width:60pt'></td>
  <td width=89 style='width:67pt'></td>
  <td width=99 style='width:74pt'></td>
  <td width=85 style='width:64pt'></td>
  <td width=92 style='width:69pt'></td>
  <td width=600 style='width:500pt'></td>
 </tr>
 <![endif]>

 
</table>

</body>

</html>

</rw:report>
    mso-number-format:"0";	
    font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border:.5pt solid windowtext;
	mso-protection:unlocked visible;}
.xl57
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border:.5pt solid windowtext;
	mso-protection:unlocked visible;}
.xl58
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
	mso-protection:unlocked visible;}
.xl59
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
	mso-protection:unlocked visible;}
.xl60
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:.5pt solid windowtext;
	border-right:none;
	border-bottom:.5pt solid windowtext;
	border-left:none;
	mso-protection:unlocked visible;}
.xl61
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:.5pt solid windowtext;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:none;
	mso-protection:unlocked visible;}
.xl62
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:.5pt solid windowtext;
	border-right:none;
	border-bottom:none;
	border-left:.5pt solid windowtext;
	mso-protection:unlocked visible;}
.xl63
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:.5pt solid windowtext;
	border-right:none;
	border-bottom:none;
	border-left:none;
	mso-protection:unlocked visible;}
.xl64
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:ce