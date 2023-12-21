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
<report name="TRAFFIC_MANAGEMENT_DATA" DTDVersion="9.0.2.0.10"
 beforeReportTrigger="beforereport">
  <xmlSettings xmlTag="TRAFFIC_MANAGEMENT_DATA" xmlPrologType="text">
  <![CDATA[<?xml version="1.0" encoding="&Encoding"?>]]>
  </xmlSettings>
  <data>
    <userParameter name="STARTDATE" datatype="date" width="10"
     initialValue="01/06/2011" inputMask="DD/MM/RRRR" defaultWidth="0"
     defaultHeight="0"/>
    <userParameter name="STARTTIME" datatype="character" width="5"
     initialValue="0600" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="DAY" datatype="character" width="7"
     initialValue="1111111" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="HOLIDAY" datatype="number" width="1" initialValue="1"
     defaultWidth="0" defaultHeight="0"/>
    <userParameter name="ENDTIME" datatype="character" width="5"
     initialValue="1800" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="ENDDATE" datatype="date" width="10"
     initialValue="01/06/2011" inputMask="DD/MM/RRRR" defaultWidth="0"
     defaultHeight="0"/>
    <userParameter name="EQUIPID" datatype="character" width="50"
     initialValue="DET_506001" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="INTERVAL" datatype="number" width="2" precision="2"
     initialValue="15" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_TYPE" datatype="character" width="3"
     initialValue="ALL" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="FUSSION" datatype="character" width="3"
     initialValue="15" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="SHOWIR" datatype="number" width="1" precision="1"
     initialValue="1" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_MTYPE" datatype="number" width="2" precision="2"
     initialValue="1" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_REPORT_TYPE" datatype="character" width="10"
     precision="10" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_AREA_TYPE" datatype="character" width="5"
     precision="10" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="p_veh_type" datatype="character" width="5"
     precision="10" defaultWidth="0" defaultHeight="0"/>
    <dataSource name="All_data">
      <select>
      <![CDATA[SELECT distinct a.lane_id as lane, a.date_time as date_time, a.mins as mins, decode(a.c_data,0,'NA',a.c_data) as speed, b.percent15 as percent15, b.percent85 as percent85, b.averagecalcdata as averagespeed, 
decode(a.cl1,0,'NA',a.cl1) as cl1, decode(b.avg_cl1,0,'NA',b.avg_cl1) as avgcl1, decode(b.tot_cl1,0,'NA',b.tot_cl1)  as totcl1, 
decode(a.cl2,0,'NA',a.cl2) as cl2, decode(b.avg_cl1,0,'NA',b.avg_cl2) as avgcl2, decode(b.tot_cl2,0,'NA',b.tot_cl2)  as totcl2, 
decode(a.cl3,0,'NA',a.cl3) as cl3, decode(b.avg_cl3,0,'NA',b.avg_cl3) as avgcl3, decode(b.tot_cl3,0,'NA',b.tot_cl3)  as totcl3, 
decode(a.cl4,0,'NA',a.cl4) as cl4, decode(b.avg_cl4,0,'NA',b.avg_cl4) as avgcl4, decode(b.tot_cl4,0,'NA',b.tot_cl4)  as totcl4, 
decode(a.cl5,0,'NA',a.cl5) as cl5, decode(b.avg_cl5,0,'NA',b.avg_cl5) as avgcl5, decode(b.tot_cl5,0,'NA',b.tot_cl5)  as totcl5
 FROM TM_DATA_BUFFER a,  TM_DATA_FUNCTIONS b
where a.lane_id=b.lane_id and a.mins=b.mins
order by 1, 2, 3 asc]]>
      </select>
      <displayInfo x="0.37866" y="0.56201" width="0.69995" height="0.21033"/>
      <group name="G_AllLane">
        <displayInfo x="0.17920" y="1.14807" width="1.09998" height="0.60156"
        />
        <dataItem name="lane" oracleDatatype="number" columnOrder="26"
         width="22" defaultWidth="50000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Lane">
          <dataDescriptor expression="a.lane_id" descriptiveExpression="LANE"
           order="1" oracleDatatype="number" width="22" precision="3"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <formula name="CF_LaneDesc" source="cf_1formula0185"
         datatype="character" width="20" precision="10" defaultWidth="100000"
         defaultHeight="10000" columnFlags="17" defaultLabel="Cf Lanedesc"
         breakOrder="ascending">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
      </group>
      <group name="G_AllTime">
        <displayInfo x="0.17932" y="2.04724" width="1.09998" height="0.43066"
        />
        <dataItem name="mins" datatype="vchar2" columnOrder="28" width="20"
         defaultWidth="100000" defaultHeight="10000" columnFlags="33"
         defaultLabel="Timerange">
          <xmlSettings xmlTag="TIMERANGE"/>
          <dataDescriptor expression="a.mins" descriptiveExpression="MINS"
           order="3" width="20"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
      <group name="G_AllData">
        <displayInfo x="0.00842" y="2.77087" width="1.44214" height="2.48145"
        />
        <dataItem name="percent1" oracleDatatype="number" columnOrder="30"
         width="22" defaultWidth="110000" defaultHeight="10000"
         columnFlags="33" defaultLabel="Percent1">
          <dataDescriptor expression="b.percent15"
           descriptiveExpression="PERCENT15" order="5" oracleDatatype="number"
           width="22" scale="1" precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="totcl1" datatype="vchar2" columnOrder="35" width="40"
         defaultWidth="110000" defaultHeight="10000" columnFlags="33"
         defaultLabel="Totcl1">
          <dataDescriptor
           expression="decode ( b.tot_cl1 , 0 , &apos;NA&apos; , b.tot_cl1 )"
           descriptiveExpression="TOTCL1" order="10" width="40"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="avgcl2" datatype="vchar2" columnOrder="37" width="40"
         defaultWidth="110000" defaultHeight="10000" columnFlags="33"
         defaultLabel="Avgcl2">
          <dataDescriptor
           expression="decode ( b.avg_cl1 , 0 , &apos;NA&apos; , b.avg_cl2 )"
           descriptiveExpression="AVGCL2" order="12" width="40"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="totcl2" datatype="vchar2" columnOrder="38" width="40"
         defaultWidth="110000" defaultHeight="10000" columnFlags="33"
         defaultLabel="Totcl2">
          <dataDescriptor
           expression="decode ( b.tot_cl2 , 0 , &apos;NA&apos; , b.tot_cl2 )"
           descriptiveExpression="TOTCL2" order="13" width="40"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="avgcl3" datatype="vchar2" columnOrder="40" width="40"
         defaultWidth="110000" defaultHeight="10000" columnFlags="33"
         defaultLabel="Avgcl3">
          <dataDescriptor
           expression="decode ( b.avg_cl3 , 0 , &apos;NA&apos; , b.avg_cl3 )"
           descriptiveExpression="AVGCL3" order="15" width="40"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="totcl3" datatype="vchar2" columnOrder="41" width="40"
         defaultWidth="90000" defaultHeight="10000" columnFlags="33"
         defaultLabel="Totcl3">
          <dataDescriptor
           expression="decode ( b.tot_cl3 , 0 , &apos;NA&apos; , b.tot_cl3 )"
           descriptiveExpression="TOTCL3" order="16" width="40"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="avgcl4" datatype="vchar2" columnOrder="43" width="40"
         defaultWidth="90000" defaultHeight="10000" columnFlags="33"
         defaultLabel="Avgcl4">
          <dataDescriptor
           expression="decode ( b.avg_cl4 , 0 , &apos;NA&apos; , b.avg_cl4 )"
           descriptiveExpression="AVGCL4" order="18" width="40"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="totcl4" datatype="vchar2" columnOrder="44" width="40"
         defaultWidth="90000" defaultHeight="10000" columnFlags="33"
         defaultLabel="Totcl4">
          <dataDescriptor
           expression="decode ( b.tot_cl4 , 0 , &apos;NA&apos; , b.tot_cl4 )"
           descriptiveExpression="TOTCL4" order="19" width="40"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="avgcl5" datatype="vchar2" columnOrder="46" width="40"
         defaultWidth="90000" defaultHeight="10000" columnFlags="33"
         defaultLabel="Avgcl5">
          <dataDescriptor
           expression="decode ( b.avg_cl5 , 0 , &apos;NA&apos; , b.avg_cl5 )"
           descriptiveExpression="AVGCL5" order="21" width="40"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="totcl5" datatype="vchar2" columnOrder="47" width="40"
         defaultWidth="90000" defaultHeight="10000" columnFlags="33"
         defaultLabel="Totcl5">
          <dataDescriptor
           expression="decode ( b.tot_cl5 , 0 , &apos;NA&apos; , b.tot_cl5 )"
           descriptiveExpression="TOTCL5" order="22" width="40"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="avgcl1" datatype="vchar2" columnOrder="34" width="40"
         defaultWidth="110000" defaultHeight="10000" columnFlags="33"
         defaultLabel="Avgcl1">
          <dataDescriptor
           expression="decode ( b.avg_cl1 , 0 , &apos;NA&apos; , b.avg_cl1 )"
           descriptiveExpression="AVGCL1" order="9" width="40"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="percent2" oracleDatatype="number" columnOrder="31"
         width="22" defaultWidth="110000" defaultHeight="10000"
         columnFlags="33" defaultLabel="Percent2">
          <dataDescriptor expression="b.percent85"
           descriptiveExpression="PERCENT85" order="6" oracleDatatype="number"
           width="22" scale="1" precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="averagespeed1" oracleDatatype="number"
         columnOrder="32" width="22" defaultWidth="110000"
         defaultHeight="10000" columnFlags="33" defaultLabel="Averagespeed1">
          <dataDescriptor expression="b.averagecalcdata"
           descriptiveExpression="AVERAGESPEED" order="7"
           oracleDatatype="number" width="22" scale="1" precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
      <group name="G_AllDates">
        <displayInfo x="0.16418" y="5.83362" width="1.12964" height="0.43066"
        />
        <dataItem name="date_time" datatype="date" oracleDatatype="date"
         columnOrder="27" width="9" defaultWidth="90000" defaultHeight="10000"
         columnFlags="33" defaultLabel="Date Time">
          <dataDescriptor expression="a.date_time"
           descriptiveExpression="DATE_TIME" order="2" oracleDatatype="date"
           width="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
      <group name="G_AllSpeedData">
        <displayInfo x="0.17957" y="6.59753" width="1.09998" height="1.28516"
        />
        <dataItem name="cl1" datatype="vchar2" columnOrder="33" width="40"
         defaultWidth="110000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Cl1">
          <dataDescriptor
           expression="decode ( a.cl1 , 0 , &apos;NA&apos; , a.cl1 )"
           descriptiveExpression="CL1" order="8" width="40"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="cl2" datatype="vchar2" columnOrder="36" width="40"
         defaultWidth="110000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Cl2">
          <dataDescriptor
           expression="decode ( a.cl2 , 0 , &apos;NA&apos; , a.cl1 )"
           descriptiveExpression="CL2" order="11" width="40"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="cl3" datatype="vchar2" columnOrder="39" width="40"
         defaultWidth="110000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Cl3">
          <dataDescriptor
           expression="decode ( a.cl3 , 0 , &apos;NA&apos; , a.cl3 )"
           descriptiveExpression="CL3" order="14" width="40"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="cl4" datatype="vchar2" columnOrder="42" width="40"
         defaultWidth="110000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Cl4">
          <dataDescriptor
           expression="decode ( a.cl4 , 0 , &apos;NA&apos; , a.cl4 )"
           descriptiveExpression="CL4" order="17" width="40"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="cl5" datatype="vchar2" columnOrder="45" width="40"
         defaultWidth="110000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Cl5">
          <dataDescriptor
           expression="decode ( a.cl5 , 0 , &apos;NA&apos; , a.cl5 )"
           descriptiveExpression="CL5" order="20" width="40"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="speed" datatype="vchar2" columnOrder="29" width="40"
         defaultWidth="110000" defaultHeight="10000" columnFlags="33"
         defaultLabel="Speed">
          <dataDescriptor
           expression="decode ( a.c_data , 0 , &apos;NA&apos; , a.c_data )"
           descriptiveExpression="SPEED" order="4" width="40"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Get_valid_dates">
      <select>
      <![CDATA[select distinct date_time from HIST_DATE_TIME_BUFFER order by 1 asc]]>
      </select>
      <displayInfo x="1.86462" y="0.57263" width="1.01050" height="0.19995"/>
      <group name="G_AllValidDates">
        <displayInfo x="1.76965" y="1.20972" width="1.19214" height="0.43066"
        />
        <dataItem name="date_time1" datatype="date" oracleDatatype="date"
         columnOrder="49" width="9" defaultWidth="90000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Date Time1">
          <dataDescriptor expression="date_time"
           descriptiveExpression="DATE_TIME" order="1" oracleDatatype="date"
           width="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Lane_by_lane">
      <select>
      <![CDATA[SELECT distinct lane_id as perLane, 
mins as perMin, percent15 as perPercent15, percent85 as perPercent85, averagecalcdata as perAverageSpeed,
decode(avg_cl1,0,'NA',avg_cl1) as avgcl1, tot_cl1 as totcl1, 
decode(avg_cl1,0,'NA',avg_cl1) as avgcl1, decode(tot_cl1,0,'NA',tot_cl1) as totcl1, 
decode(avg_cl2,0,'NA',avg_cl2) as avgcl2, decode(tot_cl2,0,'NA',tot_cl2) as totcl2, 
decode(avg_cl3,0,'NA',avg_cl3) as avgcl3, decode(tot_cl3,0,'NA',tot_cl3) as totcl3, 
decode(avg_cl4,0,'NA',avg_cl4) as avgcl4, decode(tot_cl4,0,'NA',tot_cl4) as totcl4, 
decode(avg_cl5,0,'NA',avg_cl5) as avgcl5, decode(tot_cl5,0,'NA',tot_cl5) as totcl5
 FROM TM_DATA_FUNCTIONS
order by 1, 2]]>
      </select>
      <displayInfo x="4.15564" y="2.52014" width="1.18323" height="0.19995"/>
      <group name="G_perTime">
        <displayInfo x="4.20007" y="3.09583" width="1.09998" height="0.43066"
        />
        <dataItem name="perMin" datatype="vchar2" columnOrder="51" width="20"
         defaultWidth="100000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Permin">
          <dataDescriptor expression="mins" descriptiveExpression="PERMIN"
           order="2" width="20"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
      <group name="G_perLane">
        <displayInfo x="4.20020" y="3.93262" width="1.09998" height="0.43066"
        />
        <dataItem name="perLane" oracleDatatype="number" columnOrder="50"
         width="22" defaultWidth="50000" defaultHeight="10000"
         columnFlags="33" defaultLabel="Perlane">
          <dataDescriptor expression="lane_id" descriptiveExpression="PERLANE"
           order="1" oracleDatatype="number" width="22" precision="3"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
      <group name="G_perData">
        <displayInfo x="3.96057" y="4.65491" width="1.57751" height="2.48145"
        />
        <dataItem name="avgcl11" datatype="vchar2" columnOrder="65" width="40"
         defaultWidth="100000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Avgcl11">
          <dataDescriptor
           expression="decode ( avg_cl1 , 0 , &apos;NA&apos; , avg_cl1 )"
           descriptiveExpression="AVGCL1" order="6" width="40"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="totcl11" datatype="vchar2" columnOrder="66" width="40"
         defaultWidth="100000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Totcl11">
          <dataDescriptor
           expression="decode ( tot_cl1 , 0 , &apos;NA&apos; , tot_cl1 )"
           descriptiveExpression="TOTCL1" order="9" width="40"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="avgcl6" datatype="vchar2" columnOrder="55" width="40"
         defaultWidth="110000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Avgcl6">
          <dataDescriptor
           expression="decode ( avg_cl1 , 0 , &apos;NA&apos; , avg_cl1 )"
           descriptiveExpression="AVGCL1" order="8" width="40"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="totcl6" oracleDatatype="number" columnOrder="56"
         width="22" defaultWidth="110000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Totcl6">
          <dataDescriptor expression="tot_cl1" descriptiveExpression="TOTCL1"
           order="7" oracleDatatype="number" width="22" scale="1"
           precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="avgcl7" datatype="vchar2" columnOrder="57" width="40"
         defaultWidth="110000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Avgcl7">
          <dataDescriptor
           expression="decode ( avg_cl2 , 0 , &apos;NA&apos; , avg_cl2 )"
           descriptiveExpression="AVGCL2" order="10" width="40"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="totcl7" datatype="vchar2" columnOrder="58" width="40"
         defaultWidth="110000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Totcl7">
          <dataDescriptor
           expression="decode ( tot_cl2 , 0 , &apos;NA&apos; , tot_cl2 )"
           descriptiveExpression="TOTCL2" order="11" width="40"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="avgcl8" datatype="vchar2" columnOrder="59" width="40"
         defaultWidth="110000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Avgcl8">
          <dataDescriptor
           expression="decode ( avg_cl3 , 0 , &apos;NA&apos; , avg_cl3 )"
           descriptiveExpression="AVGCL3" order="12" width="40"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="totcl8" datatype="vchar2" columnOrder="60" width="40"
         defaultWidth="90000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Totcl8">
          <dataDescriptor
           expression="decode ( tot_cl3 , 0 , &apos;NA&apos; , tot_cl3 )"
           descriptiveExpression="TOTCL3" order="13" width="40"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="avgcl9" datatype="vchar2" columnOrder="61" width="40"
         defaultWidth="90000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Avgcl9">
          <dataDescriptor
           expression="decode ( avg_cl4 , 0 , &apos;NA&apos; , avg_cl4 )"
           descriptiveExpression="AVGCL4" order="14" width="40"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="totcl9" datatype="vchar2" columnOrder="62" width="40"
         defaultWidth="90000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Totcl9">
          <dataDescriptor
           expression="decode ( tot_cl4 , 0 , &apos;NA&apos; , tot_cl4 )"
           descriptiveExpression="TOTCL4" order="15" width="40"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="avgcl10" datatype="vchar2" columnOrder="63" width="40"
         defaultWidth="90000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Avgcl10">
          <dataDescriptor
           expression="decode ( avg_cl5 , 0 , &apos;NA&apos; , avg_cl5 )"
           descriptiveExpression="AVGCL5" order="16" width="40"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="totcl10" datatype="vchar2" columnOrder="64" width="40"
         defaultWidth="90000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Totcl10">
          <dataDescriptor
           expression="decode ( tot_cl5 , 0 , &apos;NA&apos; , tot_cl5 )"
           descriptiveExpression="TOTCL5" order="17" width="40"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="perPercent15" oracleDatatype="number" columnOrder="52"
         width="22" defaultWidth="110000" defaultHeight="10000"
         columnFlags="33" defaultLabel="Perpercent15">
          <dataDescriptor expression="percent15"
           descriptiveExpression="PERPERCENT15" order="3"
           oracleDatatype="number" width="22" scale="1" precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="perPercent85" oracleDatatype="number" columnOrder="53"
         width="22" defaultWidth="110000" defaultHeight="10000"
         columnFlags="33" defaultLabel="Perpercent85">
          <dataDescriptor expression="percent85"
           descriptiveExpression="PERPERCENT85" order="4"
           oracleDatatype="number" width="22" scale="1" precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="perAverageSpeed" oracleDatatype="number"
         columnOrder="54" width="22" defaultWidth="110000"
         defaultHeight="10000" columnFlags="33" defaultLabel="Peraveragespeed">
          <dataDescriptor expression="averagecalcdata"
           descriptiveExpression="PERAVERAGESPEED" order="5"
           oracleDatatype="number" width="22" scale="1" precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Get_All_IR_Information">
      <select>
      <![CDATA[SELECT ALL TO_DATE(HIST_IR.START_TIME, 'dd/mm/yyyy') AS START_DATE, 
TO_CHAR(HIST_IR.START_TIME, 'hh24:mi') AS START_TIME, 
TO_CHAR(HIST_IR.END_TIME, 'hh24:mi') AS END_TIME, 
HIST_IR.IR_ID AS IR_REC, 
HIST_IR.TYPE AS GETIRTYPE, 
HIST_IR.UP_POINT AS START_PNT, 
HIST_IR.DN_POINT AS END_PNT, 
HIST_IR.Q_END_POINT AS CONG_END_PNT, 
HIST_IR.CONGT_STATUS AS CONG_STAT
 FROM 
(   SELECT a.* 
     FROM HIST_IR a, (SELECT distinct LINK_ID FROM EAC_KM_LINK_MAPPING) lnk 
     WHERE a.DN_LINK_ID = lnk.LINK_ID AND :P_AREA_TYPE='EA'
UNION
     SELECT * FROM HIST_IR where :P_AREA_TYPE='WVT') HIST_IR,  
(
SELECT DISTINCT GIS.ZONE_ID, GIS.EWAY_CODE, GIS.DIR, E.EWAY_LAB 
  FROM GIS_ST_CAMERA GIS, EWAY_CONFIG E 
  WHERE (GIS.EQT_ID = :EQUIPID AND :P_AREA_TYPE='WVT')
  AND GIS.EWAY_CODE = E.EWAY_CODE
UNION
SELECT DISTINCT gis.zone_id, gis.eac_code, gis.dir, ir_dir.eway_name 
  FROM gis_ea_fels_attr gis, ir_dir 
  WHERE (GIS.EQT_ID = :EQUIPID AND :P_AREA_TYPE='EA')
  AND gis.eac_code = ir_dir.eway_code 
    AND gis.dir = ir_dir.dir_id
    ) EWAY   
 WHERE HIST_IR.ROAD_NAME = EWAY.EWAY_LAB   
 AND HIST_IR.ZONE_ID = EWAY.ZONE_ID   
 AND :SHOWIR = 1
 AND (HIST_IR.START_TIME >= :startdate AND HIST_IR.START_TIME < (:enddate+1)  
 AND TO_CHAR(HIST_IR.START_TIME, 'hh24mi') BETWEEN :starttime AND :endtime)   
ORDER BY 1, 2, 3 ]]>
      </select>
      <displayInfo x="1.71948" y="2.33655" width="1.58325" height="0.19995"/>
      <group name="G_IR_Data">
        <displayInfo x="1.76392" y="3.04688" width="1.49426" height="2.13965"
        />
        <dataItem name="START_DATE" datatype="date" oracleDatatype="date"
         columnOrder="67" width="9" defaultWidth="90000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Start Date">
          <dataDescriptor
           expression="TO_DATE ( HIST_IR.START_TIME , &apos;dd/mm/yyyy&apos; )"
           descriptiveExpression="START_DATE" order="1" oracleDatatype="date"
           width="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="START_TIME" datatype="vchar2" columnOrder="68"
         width="5" defaultWidth="50000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Start Time">
          <dataDescriptor
           expression="TO_CHAR ( HIST_IR.START_TIME , &apos;hh24:mi&apos; )"
           descriptiveExpression="START_TIME" order="2" width="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="END_TIME" datatype="vchar2" columnOrder="69" width="5"
         defaultWidth="50000" defaultHeight="10000" columnFlags="1"
         defaultLabel="End Time">
          <dataDescriptor
           expression="TO_CHAR ( HIST_IR.END_TIME , &apos;hh24:mi&apos; )"
           descriptiveExpression="END_TIME" order="3" width="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="IR_REC" oracleDatatype="number" columnOrder="70"
         width="22" defaultWidth="110000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Ir Rec">
          <dataDescriptor expression="HIST_IR.IR_ID"
           descriptiveExpression="IR_REC" order="4" oracleDatatype="number"
           width="22" precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="GETIRTYPE" oracleDatatype="number" columnOrder="71"
         width="22" defaultWidth="40000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Getirtype">
          <dataDescriptor expression="HIST_IR.TYPE"
           descriptiveExpression="GETIRTYPE" order="5" oracleDatatype="number"
           width="22" precision="2"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="START_PNT" oracleDatatype="number" columnOrder="72"
         width="22" defaultWidth="60000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Start Pnt">
          <dataDescriptor expression="HIST_IR.UP_POINT"
           descriptiveExpression="START_PNT" order="6" oracleDatatype="number"
           width="22" scale="2" precision="4"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="END_PNT" oracleDatatype="number" columnOrder="73"
         width="22" defaultWidth="60000" defaultHeight="10000" columnFlags="1"
         defaultLabel="End Pnt">
          <dataDescriptor expression="HIST_IR.DN_POINT"
           descriptiveExpression="END_PNT" order="7" oracleDatatype="number"
           width="22" scale="2" precision="4"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CONG_END_PNT" oracleDatatype="number" columnOrder="74"
         width="22" defaultWidth="60000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Cong End Pnt">
          <dataDescriptor expression="HIST_IR.Q_END_POINT"
           descriptiveExpression="CONG_END_PNT" order="8"
           oracleDatatype="number" width="22" scale="2" precision="4"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CONG_STAT" oracleDatatype="number" columnOrder="75"
         width="22" defaultWidth="30000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Cong Stat">
          <dataDescriptor expression="HIST_IR.CONGT_STATUS"
           descriptiveExpression="CONG_STAT" order="9" oracleDatatype="number"
           width="22" precision="1"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <formula name="CF_GET_IR_DESC" source="cf_1formula0136"
         datatype="character" width="30" precision="10" defaultWidth="100000"
         defaultHeight="10000" columnFlags="16" defaultLabel="Cf Get Ir Desc"
         breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_GET_QUEUE" source="cf_get_queueformula"
         datatype="number" width="20" precision="10" defaultWidth="120000"
         defaultHeight="10000" columnFlags="16" defaultLabel="Cf Get Queue"
         breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
      </group>
    </dataSource>
    <formula name="TITLE_STARTDATE" source="title_rangeformula"
     datatype="character" width="40" precision="100" defaultWidth="90000"
     defaultHeight="10000" columnFlags="48" breakOrder="none">
      <displayInfo x="4.01038" y="0.18750" width="1.18750" height="0.19995"/>
    </formula>
    <formula name="CF_LocationDesc" source="cf_1formula0182"
     datatype="character" width="200" precision="10" defaultWidth="0"
     defaultHeight="0" columnFlags="16" breakOrder="none">
      <displayInfo x="4.01038" y="1.40625" width="1.16675" height="0.19995"/>
    </formula>
    <formula name="CF_EquipmentDesc" source="cf_equipmentdescformula"
     datatype="character" width="250" precision="10" defaultWidth="0"
     defaultHeight="0" columnFlags="16" breakOrder="none">
      <displayInfo x="4.01038" y="1.63599" width="1.16675" height="0.19995"/>
    </formula>
    <formula name="TITLE_INTERVAL" source="cf_1formula" datatype="character"
     width="40" precision="40" defaultWidth="90000" defaultHeight="10000"
     columnFlags="48" breakOrder="none">
      <displayInfo x="4.01050" y="0.42700" width="1.18750" height="0.19995"/>
    </formula>
    <formula name="TITLE_STARTTIME" source="title_timeformula"
     datatype="character" width="40" precision="100" defaultWidth="90000"
     defaultHeight="10000" columnFlags="48" breakOrder="none">
      <displayInfo x="4.01062" y="0.67700" width="1.17700" height="0.19995"/>
    </formula>
    <formula name="TITLE_ENDDATE" source="title_enddateformula"
     datatype="character" width="40" precision="40" defaultWidth="0"
     defaultHeight="0" columnFlags="16" breakOrder="none">
      <displayInfo x="4.01062" y="0.91675" width="1.17700" height="0.19995"/>
    </formula>
    <formula name="TITLE_ENDTIME" source="title_endtimeformula"
     datatype="character" width="42" precision="40" defaultWidth="0"
     defaultHeight="0" columnFlags="16" breakOrder="none">
      <displayInfo x="4.02075" y="1.15637" width="1.16467" height="0.19995"/>
    </formula>
  </data>
  <programUnits>
    <function name="cf_1formula" returnType="character">
      <textSource>
      <![CDATA[function CF_1Formula return char is
    begin		
            return ('Interval: '||to_char(:interval)||' mins');
    end;]]>
      </textSource>
    </function>
    <function name="title_rangeformula" returnType="character">
      <textSource>
      <![CDATA[function TITLE_RANGEFormula return char is
    begin
    return 'Start Date:  '||to_char(:startdate,'DD/MM/YYYY');
    end;]]>
      </textSource>
    </function>
    <function name="title_timeformula" returnType="character">
      <textSource>
      <![CDATA[function TITLE_TIMEFormula return char is
    begin
    return 'Start Time:  '||substr(:starttime,1,2)||':'||substr(:starttime,3,4);
    end;]]>
      </textSource>
    </function>
    <function name="title_enddateformula" returnType="character">
      <textSource>
      <![CDATA[function TITLE_ENDDATEFormula return Char is
    begin
    return 'End Date:  '||to_char(:enddate,'DD/MM/YYYY');
    end;]]>
      </textSource>
    </function>
    <function name="title_endtimeformula" returnType="character">
      <textSource>
      <![CDATA[function TITLE_ENDTIMEFormula return Char is
    begin
    return 'End Time:  '||substr(:endtime,1,2)||':'||substr(:endtime,3,4);
    end;]]>
      </textSource>
    </function>
    <function name="cf_1formula0182" returnType="character">
      <textSource>
      <![CDATA[function CF_1FORMULA0182 return character is
l_desc char(200);
begin
    if :p_area_type = 'WVT' then
        select loc_desc into l_desc from gis_st_camera where eqt_id = :equipid;
    elsif :p_area_type = 'EA' then
        select max(location_description) into l_desc from eac_equipment where eqpt_code = :equipid;
    end if;
    
    return l_desc;
		
end;]]>
      </textSource>
    </function>
    <function name="cf_equipmentdescformula" returnType="character">
      <textSource>
      <![CDATA[function CF_EquipmentDescFormula return character is
begin
  return 'Equipment:  '||:equipid||' - '||:CF_LocationDesc;
end;]]>
      </textSource>
    </function>
    <function name="cf_1formula0185" returnType="character">
      <textSource>
      <![CDATA[function CF_1FORMULA0185 return character is
begin
  return(case when :lane = '-99' then 'Main Carriage Way' else 'Lane '||:lane end);
end;]]>
      </textSource>
    </function>
    <function name="beforereport">
      <textSource>
      <![CDATA[function BeforeReport return boolean is
begin
  sp_tm_data(:startdate,:enddate,:day,:holiday,:interval,:p_mtype,:p_type,:equipid,:starttime,:endtime,:p_report_type,:p_area_type,:p_veh_type);
  return (TRUE);
end;]]>
      </textSource>
    </function>
    <function name="g_ir_datagroupfilter">
      <textSource>
      <![CDATA[function G_IR_DataGroupFilter return boolean is
begin
  
  return (TRUE);
end;]]>
      </textSource>
    </function>
    <function name="cf_1formula0136" returnType="character">
      <textSource>
      <![CDATA[function CF_1FORMULA0136 return character is
ir_desc char(30);
begin
  
	select type_desc into ir_desc from ir_type where type_id = :getirtype;
	
	return ir_desc;
end;]]>
      </textSource>
    </function>
    <function name="cf_get_queueformula" returnType="number">
      <textSource>
      <![CDATA[function CF_GET_QUEUEFormula return Number is
begin
  if :cong_stat=0 then
  	return 0;
  else
  	return abs(:cong_end_pnt - :end_pnt);
  end if;
end;]]>
      </textSource>
    </function>
  </programUnits>
  <reportPrivate defaultReportType="tabular" versionFlags2="0" templateName=""
   sectionTitle="WVT_SPEED_REPORT_NEWL"/>
  <reportWebSettings>
  <![CDATA[]]>
  </reportWebSettings>
</report>
</rw:objects>
-->


<html xmlns:o="urn:schemas-microsoft-com:office:office" 
xmlns:x="urn:schemas-microsoft-com:office:excel" 
xmlns="http://www.w3.org/TR/REC-html40">

<head >
    <meta http-equiv=Content-Type content="text/html; charset=windows-1252">
    <meta name=ProgId content=Excel.Sheet>
    <meta name=GENERATOR content="Microsoft Excel 9">

    <style>
    <!--table
            {mso-displayed-decimal-separator:"\.";
            mso-displayed-thousand-separator:"\,";}
    
    .common, .highlight, .number_format, .weight_bold, .highlight_bold{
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

    .header, .detailed_info{
        font-family:Arial, sans-serif;
    }
    
    .detailed_info{
        text-align:left;
    }
    
    .header{
        vertical-align:middle;
        text-align:center;
        font-size:14.0pt;
    }

    .highlight, .highlight_bold{
        background:#FFFFB3;
        mso-pattern:auto none;
    }


    .number_format{
        mso-number-format:"0\.0 ";
    }

    .weight_bold, .highlight_bold{
        font-weight:700;
    }

    -->

    </style>
    
</head>



<body>
    
<h3 class="header">
    <center>
	 <% if((request.getParameter("p_area_type")).equals("EA")){%>
        	EMAS Arterial 
        <%} else if((request.getParameter("p_area_type")).equals("WVT")){%> 
		Woodsville Tunnel
        <%} else if((request.getParameter("p_area_type")).equals("SGT")){%> 
		Sentosa Gateway Tunnel
        <%} else if((request.getParameter("p_area_type")).equals("MCE")){%> 
		Marina Coastal Expressway
	 <%}%> 
	 
        <% if((request.getParameter("p_report_type")).equals("Count")){%> 
            Vehicle Count 
            <% if((request.getParameter("p_veh_type")).equals("G")){%> 
                (General Vehicles)
            <%} else {%>(Classified Vehicles)<%}%> 
        <%} else if((request.getParameter("p_report_type")).equals("Occupancy")){%> 
            <% if((request.getParameter("p_area_type")).equals("EA")){%>
            Loop Occupancy
            <%} else {%>
            Occupancy
            <%}%> 
        <%} else {%> 
            <rw:field id="F_REPORT_TYPE" src="P_REPORT_TYPE" nullValue="&nbsp;"> &Field </rw:field> 
        <%}%> 
        Report
    </center>
</h3>

<table >
    <tr>
        <td class="detailed_info"> <rw:field id="F_TITLE_SRANGE" src="TITLE_STARTDATE" nullValue="&nbsp;"> &Field </rw:field></td>
        <td class="detailed_info"> <rw:field id="F_TITLE_ERANGE" src="TITLE_ENDDATE" nullValue="&nbsp;"> &Field </rw:field></td>
    </tr>
    <tr>
        <td class="detailed_info"> <rw:field id="F_TITLE_STIME" src="TITLE_STARTTIME" nullValue="&nbsp;"> &Field </rw:field></td>
        <td class="detailed_info"> <rw:field id="F_TITLE_ETIME" src="TITLE_ENDTIME" nullValue="&nbsp;"> &Field </rw:field></td>
    </tr>
    <tr>
        <td class="detailed_info"> <rw:field id="F_TITLE_INTERVAL" src="TITLE_INTERVAL" nullValue="&nbsp;"> &Field </rw:field></td>
        <% if((request.getParameter("p_area_type")).equals("EA")){%> 
            <% if((request.getParameter("p_mtype")).equals("1")){%> 
                <td class="detailed_info"> Measure Type: <rw:field id="F_MTYPE" src="P_MTYPE" nullValue="&nbsp;"> &Field </rw:field> mins </td>
            <%} else {%>
                <td class="detailed_info"> Measure Type: 5 mins </td>
            <%}%>
        <%} else {%> 
            <td class="detailed_info"> Measure Type: <rw:field id="F_MTYPE" src="P_MTYPE" nullValue="&nbsp;"> &Field </rw:field> mins </td>
        <%}%>
    </tr>
    <tr>
        <% if((request.getParameter("p_type")).equals("ALL")){%> 
            <td class="detailed_info"> Lane Type: Main Carriage Way </td>
        <%} else if((request.getParameter("p_type")).equals("ONE")){%> 
            <td class="detailed_info"> Lane Type: Lane by lane </td>
        <%}%> 
        
        <td class="detailed_info"> <rw:field id="F_EQPTDESC" src="CF_EquipmentDesc" nullValue="&nbsp;"> &Field </rw:field></td>
       
        
    </tr>
</table>

<% int line_cnt = 0;%>

<rw:foreach id="G_AllLane" src="G_AllLane">
    <% line_cnt = 0;%>
    
    <table >
        
        <tr>
            <td>&nbsp;</td> <!-- Empty Space -->
        </tr>
        
        <!-- Check whether the report is Speed/Occupancy/Headway and 
             displays the lane otherwise it will not display for the Count -->   
        <tr>
            <% if((request.getParameter("p_report_type")).equals("Speed") || 
                  (request.getParameter("p_report_type")).equals("Occupancy")||
                  (request.getParameter("p_report_type")).equals("Headway")){%> 
                <td class="highlight_bold">
                    <b><rw:field id="F_SLANE" src="CF_LaneDesc"> &Field </rw:field></b>
                </td>
            <%} else if((request.getParameter("p_report_type")).equals("Count")){%>
                 <% if((request.getParameter("p_veh_type")).equals("G")){%> 
                    <td class="highlight_bold">
                        <b><rw:field id="F_COUNT_C_LANE" src="CF_LaneDesc"> &Field </rw:field></b>
                    </td>
                <%} else if((request.getParameter("p_veh_type")).equals("C")){%> 
                    <td>&nbsp;</td>
                <%}%>
            <%}%>
        </tr>
        
    </table>
    
    <!--######## COUNT REPORT ########-->
    
    <% if((request.getParameter("p_report_type")).equals("Count") && (request.getParameter("p_veh_type")).equals("C")){%> 
    
        <!-- cl1 -->
        <table>
            
            <tr>
                <td class="highlight_bold">
                    <b><rw:field id="F_Cl1_SLANE" src="CF_LaneDesc"> &Field </rw:field></b>
                </td>
            </tr>
            
            <% if(line_cnt == 0){%>
                <tr>
                    <td class="weight_bold" x:str > Time (hrs) </td>
                    
                        <td class="highlight_bold" x:str> Class 1 (Motorcycle)  
                            <table>
                                <tr>
                                    <rw:foreach id="G_Cnt_Cl1_Date" src="G_AllValidDates">
                                        <td class="highlight_bold" x:str> <rw:field id="F_Cnt_Cl1_Date" src="date_time1"> &Field </rw:field> </td>
                                    </rw:foreach>
                                </tr>
                            </table>
                        </td>

                    <td class="highlight_bold" x:str> Average </td>
                    <td class="highlight_bold" x:str> Total </td>

                </tr>
            <% line_cnt = line_cnt +1 ;}%>

            <rw:foreach id="G_Cnt_Cl1_time" src="G_AllTime">
                <tr>
                    <td class="weight_bold" x:str><rw:field id="F_Cnt_Cl1_Time" src="mins"> &Field </rw:field></td> 

                    <td class="common" x:str> 
                        <table>
                            <tr>
                                <rw:foreach id="G_Cnt_Cl1_Dates_Loop" src="G_AllDates">

                                    <rw:foreach id="G_Cnt_Cl1_Date_Loop" src="G_AllSpeedData">
                                        <td class="common" x:num> <rw:field id="F_Cnt_Cl1_Val" src="cl1" > &Field </rw:field> </td>  
                                    </rw:foreach>

                                </rw:foreach>
                            </tr>
                        </table>
                    </td>

                    <rw:foreach id="G_Cnt_Cl1_Data_Loop" src="G_AllData">

                        <td class="common" x:num> <rw:field id="F_Cnt_Cl1_Avg" src="avgcl1" > &Field </rw:field> </td> 
                        <td class="common" x:num> <rw:field id="F_Cnt_Cl1_Tot" src="totcl1" > &Field </rw:field> </td> 

                    </rw:foreach>

                </tr>
            </rw:foreach> 

        </table>

        <% line_cnt = 0; %>
        
        <table ><tr><td>&nbsp;</td></tr><tr><td>&nbsp;</td></tr></table>
            
        <!-- cl2 -->
        <table>
            
            <tr>
                <td class="highlight_bold">
                    <b><rw:field id="F_Cl2_SLANE" src="CF_LaneDesc"> &Field </rw:field></b>
                </td>
            </tr>
            
            <% if(line_cnt == 0){%>
                <tr>
                    <td class="weight_bold" x:str > Time (hrs) </td>
                    
                        <td class="highlight_bold" x:str> Class 2 (Car and Taxi) 
                            <table>
                                <tr>
                                    <rw:foreach id="G_Cnt_cl2_Date" src="G_AllValidDates">
                                        <td class="highlight_bold" x:str> <rw:field id="F_Cnt_cl2_Date" src="date_time1"> &Field </rw:field> </td>
                                    </rw:foreach>
                                </tr>
                            </table>
                        </td>

                    <td class="highlight_bold" x:str> Average </td>
                    <td class="highlight_bold" x:str> Total </td>

                </tr>
            <% line_cnt = line_cnt +1 ;}%>

            <rw:foreach id="G_Cnt_cl2_time" src="G_AllTime">
                <tr>
                    <td class="weight_bold" x:str><rw:field id="F_Cnt_cl2_Time" src="mins"> &Field </rw:field></td> 

                    <td class="common" x:str> 
                        <table>
                            <tr>
                                <rw:foreach id="G_Cnt_Cl2_Dates_Loop" src="G_AllDates">

                                    <rw:foreach id="G_Cnt_Cl2_Date_Loop" src="G_AllSpeedData">
                                        <td class="common" x:num> <rw:field id="F_Cnt_Cl2_Val" src="cl2" > &Field </rw:field> </td>  
                                    </rw:foreach>

                                </rw:foreach>
                            </tr>
                        </table>
                    </td>

                    <rw:foreach id="G_Cnt_cl2_Data_Loop" src="G_AllData">

                        <td class="common" x:num> <rw:field id="F_Cnt_cl2_Avg" src="avgcl2" > &Field </rw:field> </td> 
                        <td class="common" x:num> <rw:field id="F_Cnt_cl2_Tot" src="totcl2" > &Field </rw:field> </td> 

                    </rw:foreach>

                </tr>
            </rw:foreach> 

        </table>

        <% line_cnt = 0; %>
        
        <table ><tr><td>&nbsp;</td></tr><tr><td>&nbsp;</td></tr></table>
            
        <!-- cl3 -->
        <table>
            
            <tr>
                <td class="highlight_bold">
                    <b><rw:field id="F_Cl3_SLANE" src="CF_LaneDesc"> &Field </rw:field></b>
                </td>
            </tr>
            
            <% if(line_cnt == 0){%>
                <tr>
                    <td class="weight_bold" x:str > Time (hrs) </td>
                    
                        <td class="highlight_bold" x:str> Class 3 (Lorry, Van and Pickup)
                            <table>
                                <tr>
                                    <rw:foreach id="G_Cnt_cl3_Date" src="G_AllValidDates">
                                        <td class="highlight_bold" x:str> <rw:field id="F_Cnt_cl3_Date" src="date_time1"> &Field </rw:field> </td>
                                    </rw:foreach>
                                </tr>
                            </table>
                        </td>

                    <td class="highlight_bold" x:str> Average </td>
                    <td class="highlight_bold" x:str> Total </td>

                </tr>
            <% line_cnt = line_cnt +1 ;}%>

            <rw:foreach id="G_Cnt_cl3_time" src="G_AllTime">
                <tr>
                    <td class="weight_bold" x:str><rw:field id="F_Cnt_cl3_Time" src="mins"> &Field </rw:field></td> 

                    <td class="common" x:str> 
                        <table>
                            <tr>
                                <rw:foreach id="G_Cnt_Cl3_Dates_Loop" src="G_AllDates">

                                    <rw:foreach id="G_Cnt_Cl3_Date_Loop" src="G_AllSpeedData">
                                        <td class="common" x:num> <rw:field id="F_Cnt_Cl3_Val" src="cl3" > &Field </rw:field> </td>  
                                    </rw:foreach>

                                </rw:foreach>
                            </tr>
                        </table>
                    </td>

                    <rw:foreach id="G_Cnt_cl3_Data_Loop" src="G_AllData">

                        <td class="common" x:num> <rw:field id="F_Cnt_cl3_Avg" src="avgcl3" > &Field </rw:field> </td> 
                        <td class="common" x:num> <rw:field id="F_Cnt_cl3_Tot" src="totcl3" > &Field </rw:field> </td> 

                    </rw:foreach>

                </tr>
            </rw:foreach> 

        </table>
         
        <% line_cnt = 0; %>
        
        <table ><tr><td>&nbsp;</td></tr><tr><td>&nbsp;</td></tr></table>
          
        <!-- cl4 -->
        <table>
            
            <tr>
                <td class="highlight_bold">
                    <b><rw:field id="F_Cl4_SLANE" src="CF_LaneDesc"> &Field </rw:field></b>
                </td>
            </tr>
            
            <% if(line_cnt == 0){%>
                <tr>
                    <td class="weight_bold" x:str > Time (hrs) </td>
                    
                        <td class="highlight_bold" x:str> Class 4 (Bus and Heavy Goods Vehicle)
                            <table>
                                <tr>
                                    <rw:foreach id="G_Cnt_cl4_Date" src="G_AllValidDates">
                                        <td class="highlight_bold" x:str> <rw:field id="F_Cnt_cl4_Date" src="date_time1"> &Field </rw:field> </td>
                                    </rw:foreach>
                                </tr>
                            </table>
                        </td>

                    <td class="highlight_bold" x:str> Average </td>
                    <td class="highlight_bold" x:str> Total </td>

                </tr>
            <% line_cnt = line_cnt +1 ;}%>

            <rw:foreach id="G_Cnt_cl4_time" src="G_AllTime">
                <tr>
                    <td class="weight_bold" x:str><rw:field id="F_Cnt_cl4_Time" src="mins"> &Field </rw:field></td> 

                    <td class="common" x:str> 
                        <table>
                            <tr>
                                <rw:foreach id="G_Cnt_Cl4_Dates_Loop" src="G_AllDates">

                                    <rw:foreach id="G_Cnt_Cl4_Date_Loop" src="G_AllSpeedData">
                                        <td class="common" x:num> <rw:field id="F_Cnt_Cl4_Val" src="cl4" > &Field </rw:field> </td>  
                                    </rw:foreach>

                                </rw:foreach>
                            </tr>
                        </table>
                    </td>

                    <rw:foreach id="G_Cnt_cl4_Data_Loop" src="G_AllData">

                        <td class="common" x:num> <rw:field id="F_Cnt_cl4_Avg" src="avgcl4" > &Field </rw:field> </td> 
                        <td class="common" x:num> <rw:field id="F_Cnt_cl4_Tot" src="totcl4" > &Field </rw:field> </td> 

                    </rw:foreach>

                </tr>
            </rw:foreach> 

        </table>
         
        <% line_cnt = 0; %>
        
        <table ><tr><td>&nbsp;</td></tr><tr><td>&nbsp;</td></tr></table>
          
        <!-- cl5 -->
        <table>
            
            <tr>
                <td class="highlight_bold">
                    <b><rw:field id="F_Cl5_SLANE" src="CF_LaneDesc"> &Field </rw:field></b>
                </td>
            </tr>
            
            <% if(line_cnt == 0){%>
                <tr>
                    <td class="weight_bold" x:str > Time (hrs) </td>
                    
                        <td class="highlight_bold" x:str> Class 5 (Very Heavy Goods Vehicle)
                            <table>
                                <tr>
                                    <rw:foreach id="G_Cnt_cl5_Date" src="G_AllValidDates">
                                        <td class="highlight_bold" x:str> <rw:field id="F_Cnt_cl5_Date" src="date_time1"> &Field </rw:field> </td>
                                    </rw:foreach>
                                </tr>
                            </table>
                        </td>

                    <td class="highlight_bold" x:str> Average </td>
                    <td class="highlight_bold" x:str> Total </td>

                </tr>
            <% line_cnt = line_cnt +1 ;}%>

            <rw:foreach id="G_Cnt_cl5_time" src="G_AllTime">
                <tr>
                    <td class="weight_bold" x:str><rw:field id="F_Cnt_cl5_Time" src="mins"> &Field </rw:field></td> 

                    <td class="common" x:str> 
                        <table>
                            <tr>
                                <rw:foreach id="G_Cnt_Cl5_Dates_Loop" src="G_AllDates">

                                    <rw:foreach id="G_Cnt_Cl5_Date_Loop" src="G_AllSpeedData">
                                        <td class="common" x:num> <rw:field id="F_Cnt_Cl5_Val" src="cl5" > &Field </rw:field> </td>  
                                    </rw:foreach>

                                </rw:foreach>
                            </tr>
                        </table>
                    </td>

                    <rw:foreach id="G_Cnt_cl5_Data_Loop" src="G_AllData">

                        <td class="common" x:num> <rw:field id="F_Cnt_cl5_Avg" src="avgcl5" > &Field </rw:field> </td> 
                        <td class="common" x:num> <rw:field id="F_Cnt_cl5_Tot" src="totcl5" > &Field </rw:field> </td> 

                    </rw:foreach>

                </tr>
            </rw:foreach> 

        </table>
            
            
    <!--######## NON COUNT REPORT ########-->
    
    <%} if((request.getParameter("p_report_type")).equals("Speed") || 
            (request.getParameter("p_report_type")).equals("Occupancy")||
            (request.getParameter("p_report_type")).equals("Headway") || 
            (request.getParameter("p_veh_type")).equals("G")){%> 
        
        <table>
            <% if(line_cnt == 0) {%>
            <tr>
                <td class="weight_bold" x:str > Time (hrs) </td>

                <rw:foreach id="G_Date" src="G_AllValidDates">
                    <td class="highlight_bold" x:str>
                        <rw:field id="F_Date" src="date_time1"> &Field </rw:field>
                    </td>
                </rw:foreach>

            <% if((request.getParameter("p_veh_type")).equals("G")){%>

                <td class="highlight_bold" x:str> Average </td>
                <td class="highlight_bold" x:str> Total </td>

            <%} if((request.getParameter("p_report_type")).equals("Speed") || 
                (request.getParameter("p_report_type")).equals("Occupancy")||
                (request.getParameter("p_report_type")).equals("Headway")){%>
                
                <%if(request.getParameter("fussion").equals("100")
                        || request.getParameter("fussion").equals("101") 
                        || request.getParameter("fussion").equals("110") 
                        || request.getParameter("fussion").equals("111")){%>
                    <td class="highlight_bold" x:str> Average </td>
                <%} if(request.getParameter("fussion").equals("110") 
                        || request.getParameter("fussion").equals("010") 
                        || request.getParameter("fussion").equals("011") 
                        || request.getParameter("fussion").equals("111")){%>
                    <td class="highlight_bold" x:str> 15th Percentile </td>
                <%} if(request.getParameter("fussion").equals("101") 
                        || request.getParameter("fussion").equals("001") 
                        || request.getParameter("fussion").equals("011") 
                        || request.getParameter("fussion").equals("111")){%>
                    <td class="highlight_bold" x:str> 85th Percentile </td>
                <%}%>
 
            <%}%>

            </tr>
            <% line_cnt = line_cnt +1 ;}%>

            <rw:foreach id="G_time" src="G_AllTime">
                <tr>
                    <td class="weight_bold" x:str><rw:field id="F_Time" src="mins"> &Field </rw:field></td> 

                    
                    <rw:foreach id="G_Val" src="G_AllDates">

                        <rw:foreach id="G_Date2" src="G_AllSpeedData">
                            <td class="common" x:num> <rw:field id="F_Val" src="speed" > &Field </rw:field> </td>  

                        </rw:foreach>

                    </rw:foreach>

                    <% if((request.getParameter("p_report_type")).equals("Count")){%>
                    
                        <rw:foreach id="G_Loop_CL1Data" src="G_AllData">

                            <td class="common" x:num> <rw:field id="F_avg_cl1_speed" src="averagespeed1" > &Field </rw:field> </td>
                            <td class="common" x:num> <rw:field id="F_tot_cl1_speed" src="totcl1" > &Field </rw:field> </td>

                        </rw:foreach>
                    
                    <%} if((request.getParameter("p_report_type")).equals("Speed") || 
                        (request.getParameter("p_report_type")).equals("Occupancy")||
                        (request.getParameter("p_report_type")).equals("Headway")){%>
                        
                        <rw:foreach id="G_LoopAllData" src="G_AllData">

                            <%if(request.getParameter("fussion").equals("100")
                                    || request.getParameter("fussion").equals("101") 
                                    || request.getParameter("fussion").equals("110") 
                                    || request.getParameter("fussion").equals("111")){%>
                                <td class="common" x:num> 
                                    <rw:field id="F_averagespeed" src="averagespeed1" > &Field </rw:field>
                                </td>
                            <%} if(request.getParameter("fussion").equals("110") 
                                    || request.getParameter("fussion").equals("010") 
                                    || request.getParameter("fussion").equals("011") 
                                    || request.getParameter("fussion").equals("111")){%>
                                <td class="common" x:num> 
                                    <rw:field id="F_percent15" src="percent1" > &Field </rw:field>
                                </td>
                            <%} if(request.getParameter("fussion").equals("101") 
                                    || request.getParameter("fussion").equals("001") 
                                    || request.getParameter("fussion").equals("011") 
                                    || request.getParameter("fussion").equals("111")){%>
                                <td class="common" x:num> 
                                    <rw:field id="F_percent85" src="percent2" > &Field </rw:field>
                                </td>
                            <%}%>  

                        </rw:foreach>
                    <%}%>
                    
                </tr>
            </rw:foreach> 

        </table>
    
    <%}%>        
            
</rw:foreach>


<% if((request.getParameter("p_type")).equals("ONE") && 
            ((request.getParameter("p_report_type")).equals("Speed") ||
              (request.getParameter("p_report_type")).equals("Occupancy") ||
              (request.getParameter("p_report_type")).equals("Headway") || 
              ((request.getParameter("p_report_type")).equals("Count") && 
               (request.getParameter("p_veh_type")).equals("G")))){%> 

<table><tr><td>&nbsp;</td></tr>
    <tr><td class="highlight_bold"><b>Summary</b></td></tr></table>

    <% line_cnt = 0;%>

    <table>
        <% if(line_cnt == 0) {%>
        <tr>
            <td class="weight_bold"> Time (hrs) </td>
            <td>
                <table>
                    <tr>
                        <% if((request.getParameter("p_veh_type")).equals("R")) {%>

                            <%if(request.getParameter("fussion").equals("100")
                                    || request.getParameter("fussion").equals("101") 
                                    || request.getParameter("fussion").equals("110") 
                                    || request.getParameter("fussion").equals("111")){%>
                                    <td class="highlight_bold" x:str> Average
                                        <table>
                                            <tr>
                                                <rw:foreach id="G_averagelane" src="G_AllLane">
                                                    <td class="highlight_bold">
                                                        <b><rw:field id="cf_averagelanes" src="cf_lanedesc"> &Field </rw:field></b>
                                                    </td>
                                                </rw:foreach>
                                            </tr>
                                        </table>
                                    </td>
                            <%} if(request.getParameter("fussion").equals("110") 
                                    || request.getParameter("fussion").equals("010") 
                                    || request.getParameter("fussion").equals("011") 
                                    || request.getParameter("fussion").equals("111")){%>
                                    <td class="highlight_bold" x:str> 15th Percentile
                                        <table>
                                            <tr>
                                                <rw:foreach id="G_AllData5lane" src="G_AllLane">
                                                    <td class="highlight_bold">
                                                        <b><rw:field id="cf_percent15lanes" src="cf_lanedesc"> &Field </rw:field></b>
                                                    </td>
                                                </rw:foreach>
                                            </tr>
                                        </table>
                                    </td>
                            <%} if(request.getParameter("fussion").equals("101") 
                                    || request.getParameter("fussion").equals("001") 
                                    || request.getParameter("fussion").equals("011") 
                                    || request.getParameter("fussion").equals("111")){%>
                                    <td class="highlight_bold" x:str> 85th Percentile
                                        <table>
                                            <tr>
                                                <rw:foreach id="G_percent85lane" src="G_AllLane">
                                                    <td class="highlight_bold">
                                                        <b><rw:field id="cf_percent85lanes" src="cf_lanedesc"> &Field </rw:field></b>
                                                    </td>
                                                </rw:foreach>
                                            </tr>
                                        </table>
                                    </td>
                            <%}%>
                            
                        <%} else if((request.getParameter("p_veh_type")).equals("G")){ %>
                            <td class="highlight_bold" x:str> Average
                                <table>
                                    <tr>
                                        <rw:foreach id="G_percent_avg_title_lane" src="G_AllLane">
                                            <td class="highlight_bold">
                                                <b><rw:field id="cf_average_title_lanes" src="cf_lanedesc"> &Field </rw:field></b>
                                            </td>
                                        </rw:foreach>
                                    </tr>
                                </table>
                            </td>
                            <td class="highlight_bold" x:str> Total
                                <table>
                                    <tr>
                                        <rw:foreach id="G_percent_total_title_lane" src="G_AllLane">
                                            <td class="highlight_bold">
                                                <b><rw:field id="cf_total_title_lanes" src="cf_lanedesc"> &Field </rw:field></b>
                                            </td>
                                        </rw:foreach>
                                    </tr>
                                </table>
                            </td>
                        <%}%>
                    </tr>
                </table>
            </td>
        </tr>
         <% line_cnt = line_cnt +1 ;}%>
    </table>
    
    <table>
        <rw:foreach id="G_PerTime" src="G_PerTime">
            <tr>
                <td class="weight_bold" x:str><rw:field id="F_perMin" src="perMin"> &Field </rw:field></td> 
                      
                    <% if((request.getParameter("p_veh_type")).equals("R")) {%>
                    
                    
                        <%if(request.getParameter("fussion").equals("100")
                                || request.getParameter("fussion").equals("101") 
                                || request.getParameter("fussion").equals("110") 
                                || request.getParameter("fussion").equals("111")){%>
                            <rw:foreach id="G_PerLane_Avg" src="G_PerLane">
                                <rw:foreach id="G_perData_Avg" src="G_perData">
                                    <td class="common" x:str> 
                                        <rw:field id="F_perAverageSpeed" src="perAverageSpeed" > &Field </rw:field>
                                    </td>
                                </rw:foreach>
                            </rw:foreach>
                        <%} if(request.getParameter("fussion").equals("110") 
                                || request.getParameter("fussion").equals("010") 
                                || request.getParameter("fussion").equals("011") 
                                || request.getParameter("fussion").equals("111")){%>
                            <rw:foreach id="G_PerLane_PCnt15" src="G_PerLane">
                                <rw:foreach id="G_perData_PCnt15" src="G_perData">
                                    <td class="common" x:str> 
                                        <rw:field id="F_perPercent15" src="perPercent15" > &Field </rw:field>
                                    </td>
                                </rw:foreach>
                            </rw:foreach>
                        <%} if(request.getParameter("fussion").equals("101") 
                                || request.getParameter("fussion").equals("001") 
                                || request.getParameter("fussion").equals("011") 
                                || request.getParameter("fussion").equals("111")){%>
                            <rw:foreach id="G_PerLane_PCnt85" src="G_PerLane">
                                <rw:foreach id="G_perData_PCnt85" src="G_perData">
                                    <td class="common" x:str> 
                                        <rw:field id="F_perPercent85" src="perPercent85" > &Field </rw:field>
                                    </td>
                                </rw:foreach>
                            </rw:foreach>
                        <%}%>  
                    <%} else if((request.getParameter("p_veh_type")).equals("G")){ %>
                        <rw:foreach id="G_average_count_lane" src="G_PerLane">
                            <rw:foreach id="G_perData_AvgC_Data" src="G_perData">
                                <td class="common"> <b><rw:field id="cf_average_gen_lanes" src="perAverageSpeed"> &Field </rw:field></b> </td>
                            </rw:foreach>
                        </rw:foreach>
                        <rw:foreach id="G_total_count_lane" src="G_PerLane">
                            <rw:foreach id="G_perData_TotC_Data" src="G_perData">
                                <td class="common"> <b><rw:field id="cf_perTotal_gen_Speed" src="totcl6"> &Field </rw:field></b> </td>
                            </rw:foreach>
                        </rw:foreach>
                    <%}%>
            </tr>
        </rw:foreach>
    </table>
                    
<%} else if ((request.getParameter("p_type")).equals("ONE") 
                && (request.getParameter("p_report_type")).equals("Count") 
                && (request.getParameter("p_veh_type")).equals("C")){%>
    
<table><tr><td>&nbsp;</td></tr>
    <tr><td class="highlight_bold"><b>Summary</b></td></tr></table>

    <% line_cnt = 0;%>

    <table>
        <% if(line_cnt == 0) {%>
        <tr>
            <td class="weight_bold"> Time (hrs) </td>
            <td>
                <table>
                    <tr>
                        <td class="highlight_bold" x:str> Average
                            <table>
                                <tr>
                                    <rw:foreach id="G_average_count_lane" src="G_AllLane">
                                        <td class="highlight_bold"> <b><rw:field id="cf_average_count_lanes" src="cf_lanedesc"> &Field </rw:field></b>
                                            <table>
                                                <tr>
                                                    <td class="highlight_bold"> Class 1 (Motorcycle)</td>
                                                    <td class="highlight_bold"> Class 2 (Car and Taxi)</td>
                                                    <td class="highlight_bold"> Class 3 (Lorry, Van, Pickup)</td>
                                                    <td class="highlight_bold"> Class 4 (Bus and Heavy Goods Vehicle)</td>
                                                    <td class="highlight_bold"> Class 5 (Very Heavy Goods Vehicle)</td>
                                                </tr>
                                            </table>
                                        </td>
                                    </rw:foreach>
                                </tr>
                            </table>
                        </td>
                    </tr>
                </table>
            </td>
        </tr>
         <% line_cnt = line_cnt +1 ;}%>
    </table>
    
    <table>
        <rw:foreach id="G_Per_Avg_Time" src="G_PerTime">
            <tr>
                <td class="weight_bold" x:str><rw:field id="F_per_Avg_Min" src="perMin"> &Field </rw:field></td> 
                <rw:foreach id="G_PerLane_count_Avg" src="G_PerLane">
                    <rw:foreach id="G_perData_count_Avg" src="G_perData">
                        <td class="common" x:str> <rw:field id="F_perAverage6_count_Speed" src="avgcl6" > &Field </rw:field> </td>
                        <td class="common" x:str> <rw:field id="F_perAverage7_count_Speed" src="avgcl7" > &Field </rw:field> </td>
                        <td class="common" x:str> <rw:field id="F_perAverage8_count_Speed" src="avgcl8" > &Field </rw:field> </td>
                        <td class="common" x:str> <rw:field id="F_perAverage9_count_Speed" src="avgcl9" > &Field </rw:field> </td>
                        <td class="common" x:str> <rw:field id="F_perAverage10_count_Speed" src="avgcl10" > &Field </rw:field> </td>
                    </rw:foreach>
                </rw:foreach>
            </tr>
        </rw:foreach>
    </table>
         
    <table><tr><td>&nbsp;</td></tr></table>
    
    <% line_cnt = 0;%>

    <table>
        <% if(line_cnt == 0) {%>
        <tr>
            <td class="weight_bold"> Time (hrs) </td>
            <td>
                <table>
                    <tr>
                        <td class="highlight_bold" x:str> Total
                            <table>
                                <tr>
                                    <rw:foreach id="G_total_count_lane" src="G_AllLane">
                                        <td class="highlight_bold"> <b><rw:field id="cf_total_count_lanes" src="cf_lanedesc"> &Field </rw:field></b>
                                            <table>
                                                <tr>
                                                    <td class="highlight_bold"> Class 1 (Motorcycle)</td>
                                                    <td class="highlight_bold"> Class 2 (Car and Taxi)</td>
                                                    <td class="highlight_bold"> Class 3 (Lorry, Van, Pickup)</td>
                                                    <td class="highlight_bold"> Class 4 (Bus and Heavy Goods Vehicle)</td>
                                                    <td class="highlight_bold"> Class 5 (Very Heavy Goods Vehicle)</td>
                                                </tr>
                                            </table>
                                        </td>
                                    </rw:foreach>
                                </tr>
                            </table>
                        </td>
                    </tr>
                </table>
            </td>
        </tr>
         <% line_cnt = line_cnt +1 ;}%>
    </table>
    
    <table>
        <rw:foreach id="G_Per_Tot_Time" src="G_PerTime">
            <tr>
                <td class="weight_bold" x:str><rw:field id="F_per_Tot_Min" src="perMin"> &Field </rw:field></td> 
                <rw:foreach id="G_PerLane_count_Tot" src="G_PerLane">
                    <rw:foreach id="G_perData_count_Tot" src="G_perData">
                        <td class="common" x:str> <rw:field id="F_perTotal6_count_Speed" src="totcl6" > &Field </rw:field> </td>
                        <td class="common" x:str> <rw:field id="F_perTotal7_count_Speed" src="totcl7" > &Field </rw:field> </td>
                        <td class="common" x:str> <rw:field id="F_perTotal8_count_Speed" src="totcl8" > &Field </rw:field> </td>
                        <td class="common" x:str> <rw:field id="F_perTotal9_count_Speed" src="totcl9" > &Field </rw:field> </td>
                        <td class="common" x:str> <rw:field id="F_perTotal10_count_Speed" src="totcl10" > &Field </rw:field> </td>
                    </rw:foreach>
                </rw:foreach>
            </tr>
        </rw:foreach>
    </table>
         
<%}%>

<% if(request.getParameter("showir").equals("1")){%> 
<table><tr><td>&nbsp;</td></tr></table>   

<table  border="1">
<tr><td class="highlight_bold" colspan="8"><b>IR Summary</b></td></tr>

 <!-- Header -->
  <tr>
   <th class="highlight_bold" > Date </th>
   <th class="highlight_bold" > Start Time </th>
   <th class="highlight_bold" > End Time </th>
   <th class="highlight_bold" > IR ID </th>
   <th class="highlight_bold" > Type </th>
   <th class="highlight_bold" > Start Point </th>
   <th class="highlight_bold" > End Point </th>
   <th class="highlight_bold" > Queue Length </th>
  </tr>
 <!-- Body -->
  <rw:foreach id="G_IR_DATA" src="G_IR_Data">
   <tr>
    <td class="common" x:str ><rw:field id="F_START_DATE" src="START_DATE" nullValue="&nbsp;"> &Field </rw:field></td>
    <td class="common" x:str ><rw:field id="F_START_TIME" src="START_TIME" nullValue="&nbsp;"> &Field </rw:field></td>
    <td class="common" x:str ><rw:field id="F_END_TIME" src="END_TIME" nullValue="&nbsp;"> &Field </rw:field></td>
    <td class="common" x:num ><rw:field id="F_IR_REC" src="IR_REC" nullValue="&nbsp;"> &Field </rw:field></td>
    <td class="common"><rw:field id="F_CF_GET_IR_DESC" src="CF_GET_IR_DESC"> &Field </rw:field></td>
    <td class="common" x:num ><rw:field id="F_START_PNT" src="START_PNT" nullValue="&nbsp;"> &Field </rw:field></td>
    <td class="common" x:num ><rw:field id="F_END_PNT" src="END_PNT" nullValue="&nbsp;"> &Field </rw:field></td>
    <td class="common"><rw:field id="F_CF_GET_QUEUE" src="CF_GET_QUEUE"> &Field </rw:field></td>
   </tr>
  </rw:foreach>
</table>
<%}%>

</body>
</html>

<!--
</rw:report> 
-->
