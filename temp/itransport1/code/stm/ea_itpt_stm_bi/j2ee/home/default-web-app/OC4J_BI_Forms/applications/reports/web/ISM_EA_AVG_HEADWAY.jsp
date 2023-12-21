<%@ taglib uri="/WEB-INF/lib/reports_tld.jar" prefix="rw" %> 
<%@ page language="java" import="java.io.*" errorPage="/rwerror.jsp" session="false" %>
<%@ page contentType="application/vnd.ms-excel" %>

<rw:report id="report"> 
<rw:objects id="objects">
<?xml version="1.0" encoding="WINDOWS-1252" ?>
<report name="EA_AVG_HEADWAY" DTDVersion="9.0.2.0.10"
 beforeReportTrigger="beforereport">
  <xmlSettings xmlTag="EA_AVG_HEADWAY" xmlPrologType="text">
  <![CDATA[<?xml version="1.0" encoding="&Encoding"?>]]>
  </xmlSettings>
  <data>
    <userParameter name="STARTDATE" datatype="date" width="10" precision="10"
     initialValue="01/06/2011" inputMask="DD/MM/RRRR" defaultWidth="0"
     defaultHeight="0"/>
    <userParameter name="ENDDATE" datatype="date" width="10" precision="10"
     initialValue="02/06/2011" inputMask="DD/MM/RRRR" defaultWidth="0"
     defaultHeight="0"/>
    <userParameter name="STARTTIME" datatype="character" width="5"
     precision="10" initialValue="0000" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="ENDTIME" datatype="character" width="5"
     precision="10" initialValue="2300" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="TYPE" datatype="character" width="3" precision="10"
     initialValue="ONE" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="INTERVAL" datatype="number" width="2" precision="10"
     initialValue="60" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="DAY" datatype="character" width="7" precision="7"
     initialValue="1111111" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="HOLIDAY" datatype="number" width="1" precision="10"
     initialValue="1" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="EQUIPID" datatype="character" width="50"
     precision="10" initialValue="DET_506001" defaultWidth="0"
     defaultHeight="0"/>
    <userParameter name="SHOWIR" datatype="number" width="1" precision="10"
     initialValue="1" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_MTYPE" datatype="number" width="2" precision="2"
     initialValue="1" defaultWidth="0" defaultHeight="0"/>	
    <userParameter name="XML_HTTPS" datatype="character"
     pluginClass="oracle.reports.plugin.datasource.xmlpds.XMLDataSourceFactory"
     width="255" defaultWidth="0" defaultHeight="0" display="no"/>
    <dataSource name="Q_4">
      <select>
      <![CDATA[SELECT ALL TO_DATE(HIST_IR.START_TIME, 'dd/mm/yyyy') DISPLAY_COL1, 
TO_CHAR(HIST_IR.START_TIME, 'hh24:mi') DISPLAY_COL2, TO_CHAR(HIST_IR.END_TIME, 'hh24:mi') DISPLAY_COL3, 
HIST_IR.IR_ID, HIST_IR.TYPE, HIST_IR.UP_POINT, 
HIST_IR.DN_POINT, HIST_IR.Q_END_POINT, HIST_IR.CONGT_STATUS
 FROM 
    (select a.* from hist_ir a, (SELECT distinct LINK_ID FROM EAC_KM_LINK_MAPPING) lnk   
 where a.DN_LINK_ID = lnk.LINK_ID) hist_ir, 
 (select distinct gis.zone_id, gis.eac_code, gis.dir, ir_dir.eway_name from gis_ea_fels_attr gis, ir_dir 
 where gis.eqt_id=:EQUIPID   
 and gis.eac_code = ir_dir.eway_code 
 and gis.dir = ir_dir.dir_id 
 ) ea     
 where upper(hist_ir.road_name) = upper(ea.eway_name)  
 and hist_ir.zone_id = ea.zone_id and hist_ir.dir= ea.dir  
 and :SHOWIR = 1    AND   
((HIST_IR.START_TIME >= :startdate AND HIST_IR.START_TIME < (:enddate+1) )  
 AND TO_CHAR(HIST_IR.START_TIME, 'hh24mi') BETWEEN :starttime AND :endtime)  
 
 ORDER BY 1, 2, 3 ]]>
      </select>
      <displayInfo x="5.20947" y="0.41663" width="0.69995" height="0.19995"/>
      <group name="G_DISPLAY_COL3">
        <displayInfo x="4.73975" y="1.11658" width="1.64709" height="2.31055"
        />
        <dataItem name="DISPLAY_COL3" datatype="date" oracleDatatype="date"
         columnOrder="22" width="9" defaultWidth="90000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Date">
          <dataDescriptor
           expression="TO_DATE ( HIST_IR.START_TIME , &apos;dd/mm/yyyy&apos; )"
           descriptiveExpression="DISPLAY_COL1" order="1"
           oracleDatatype="date" width="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="DISPLAY_COL4" datatype="vchar2" columnOrder="23"
         width="5" defaultWidth="50000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Start Time">
          <dataDescriptor
           expression="TO_CHAR ( HIST_IR.START_TIME , &apos;hh24:mi&apos; )"
           descriptiveExpression="DISPLAY_COL2" order="2" width="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="DISPLAY_COL7" datatype="vchar2" columnOrder="24"
         width="5" defaultWidth="50000" defaultHeight="10000" columnFlags="1"
         defaultLabel="End Time">
          <dataDescriptor
           expression="TO_CHAR ( HIST_IR.END_TIME , &apos;hh24:mi&apos; )"
           descriptiveExpression="DISPLAY_COL3" order="3" width="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="IR_ID" oracleDatatype="number" columnOrder="25"
         width="22" defaultWidth="110000" defaultHeight="10000"
         columnFlags="1" defaultLabel="IR ID">
          <dataDescriptor expression="HIST_IR.IR_ID"
           descriptiveExpression="IR_ID" order="4" oracleDatatype="number"
           width="22" precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="UP_POINT" oracleDatatype="number" columnOrder="27"
         width="22" defaultWidth="60000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Start Point">
          <dataDescriptor expression="HIST_IR.UP_POINT"
           descriptiveExpression="UP_POINT" order="6" oracleDatatype="number"
           width="22" scale="2" precision="4"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="DN_POINT" oracleDatatype="number" columnOrder="28"
         width="22" defaultWidth="60000" defaultHeight="10000" columnFlags="1"
         defaultLabel="End Point">
          <dataDescriptor expression="HIST_IR.DN_POINT"
           descriptiveExpression="DN_POINT" order="7" oracleDatatype="number"
           width="22" scale="2" precision="4"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="TYPE1" oracleDatatype="number" columnOrder="26"
         width="22" defaultWidth="40000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Type">
          <dataDescriptor expression="HIST_IR.TYPE"
           descriptiveExpression="TYPE" order="5" oracleDatatype="number"
           width="22" precision="2"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="Q_END_POINT" oracleDatatype="number" columnOrder="29"
         width="22" defaultWidth="60000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Q Length">
          <dataDescriptor expression="HIST_IR.Q_END_POINT"
           descriptiveExpression="Q_END_POINT" order="8"
           oracleDatatype="number" width="22" scale="2" precision="4"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CONGT_STATUS" oracleDatatype="number" columnOrder="30"
         width="22" defaultWidth="30000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Congt Status">
          <dataDescriptor expression="HIST_IR.CONGT_STATUS"
           descriptiveExpression="CONGT_STATUS" order="9"
           oracleDatatype="number" width="22" precision="1"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <formula name="IR_TYPE" source="ir_typeformula" datatype="character"
         width="30" precision="10" defaultWidth="100000" defaultHeight="10000"
         columnFlags="16" defaultLabel="Ir Type" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="QUEUE" source="queueformula" datatype="number"
         width="20" precision="10" defaultWidth="120000" defaultHeight="10000"
         columnFlags="16" defaultLabel="Queue" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
      </group>
    </dataSource>
    <dataSource name="Q_1">
      <select>
      <![CDATA[SELECT ALL  CAL_DATE, 
CAL_TIME, LANE, VAL     
 FROM TM_EA_MEASURE_HEADWAY    ]]>
      </select>
      <displayInfo x="0.64587" y="0.43994" width="0.69995" height="0.19995"/>
      <group name="G_1">
        <displayInfo x="0.23730" y="0.97339" width="1.54626" height="0.77246"
        />
        <dataItem name="LANE" datatype="vchar2" columnOrder="35" width="4"
         defaultWidth="40000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Lane">
          <dataDescriptor expression="LANE" descriptiveExpression="LANE"
           order="3" width="4"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <formula name="CF_lanedesc" source="cf_lanedescformula"
         datatype="character" width="20" precision="10" defaultWidth="100000"
         defaultHeight="10000" columnFlags="16" defaultLabel="Cf Lanedesc"
         breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <summary name="SumVALPerLANE" source="VAL" function="sum" width="22"
         precision="10" scale="2" reset="G_1" compute="report"
         defaultWidth="120000" defaultHeight="10000" columnFlags="520"
         defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgVALPerLANE" source="VAL" function="average"
         width="22" precision="10" scale="2" reset="G_1" compute="report"
         defaultWidth="120000" defaultHeight="10000" columnFlags="520"
         defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
      </group>
      <group name="G_2">
        <displayInfo x="0.11243" y="2.05811" width="1.77551" height="0.77246"
        />
        <dataItem name="CAL_TIME" datatype="vchar2" columnOrder="34"
         width="15" defaultWidth="100000" defaultHeight="10000"
         columnFlags="33" defaultLabel="Cal Time">
          <dataDescriptor expression="CAL_TIME"
           descriptiveExpression="CAL_TIME" order="2" width="15"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <summary name="SumVALPerCAL_TIME" source="VAL" function="sum"
         width="22" precision="10" scale="2" reset="G_2" compute="report"
         defaultWidth="120000" defaultHeight="10000" columnFlags="552"
         defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgVALPerCAL_TIME" source="VAL" function="average"
         width="22" precision="10" scale="2" reset="G_2" compute="report"
         defaultWidth="120000" defaultHeight="10000" columnFlags="552"
         defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
      </group>
      <group name="G_3">
        <displayInfo x="0.10718" y="3.10156" width="1.82751" height="0.77246"
        />
        <dataItem name="CAL_DATE" datatype="date" oracleDatatype="date"
         columnOrder="33" width="9" defaultWidth="90000" defaultHeight="10000"
         columnFlags="33" defaultLabel="Cal Date">
          <dataDescriptor expression="CAL_DATE"
           descriptiveExpression="CAL_DATE" order="1" oracleDatatype="date"
           width="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <summary name="SumVALPerCAL_DATE" source="VAL" function="sum"
         width="22" precision="10" scale="2" reset="G_3" compute="report"
         defaultWidth="120000" defaultHeight="10000" columnFlags="552"
         defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgVALPerCAL_DATE" source="VAL" function="average"
         width="22" precision="10" scale="2" reset="G_3" compute="report"
         defaultWidth="120000" defaultHeight="10000" columnFlags="552"
         defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
      </group>
      <group name="G_CAL_DATE">
        <displayInfo x="0.46057" y="4.11353" width="1.09998" height="0.43066"
        />
        <dataItem name="VAL" oracleDatatype="number" columnOrder="36"
         width="22" defaultWidth="120000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Val">
          <dataDescriptor expression="VAL" descriptiveExpression="VAL"
           order="4" oracleDatatype="number" width="22" scale="2"
           precision="10"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_2">
      <select>
      <![CDATA[SELECT ALL  
CAL_TIME, LANE, VAL   
 FROM TM_EA_MEASURE_HEADWAY   ]]>
      </select>
      <displayInfo x="2.96887" y="0.34375" width="0.69995" height="0.19995"/>
      <group name="G_5">
        <displayInfo x="2.49768" y="0.83545" width="1.90051" height="0.77246"
        />
        <dataItem name="CAL_TIME1" datatype="vchar2" columnOrder="44"
         width="15" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Cal Time1">
          <dataDescriptor expression="CAL_TIME"
           descriptiveExpression="CAL_TIME" order="1" width="15"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <summary name="SumVAL1PerCAL_TIME1" source="VAL1" function="sum"
         width="22" precision="10" scale="2" reset="G_5" compute="report"
         defaultWidth="120000" defaultHeight="10000" columnFlags="520"
         defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgVAL1PerCAL_TIME1" source="VAL1" function="average"
         width="22" precision="10" scale="2" reset="G_5" compute="report"
         defaultWidth="120000" defaultHeight="10000" columnFlags="520"
         defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
      </group>
      <group name="G_6">
        <displayInfo x="2.54993" y="1.95154" width="1.67126" height="0.77246"
        />
        <dataItem name="LANE1" datatype="vchar2" columnOrder="45" width="4"
         defaultWidth="40000" defaultHeight="10000" columnFlags="33"
         defaultLabel="Lane1">
          <dataDescriptor expression="LANE" descriptiveExpression="LANE"
           order="2" width="4"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <formula name="CF_lanedesc1" source="cf_lanedesc1formula"
         datatype="character" width="20" precision="10" defaultWidth="0"
         defaultHeight="0" columnFlags="16" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <summary name="SumVAL1PerLANE1" source="VAL1" function="sum"
         width="22" precision="10" scale="2" reset="G_6" compute="report"
         defaultWidth="120000" defaultHeight="10000" columnFlags="552"
         defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgVAL1PerLANE1" source="VAL1" function="average"
         width="22" precision="10" scale="2" reset="G_6" compute="report"
         defaultWidth="120000" defaultHeight="10000" columnFlags="552"
         defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
      </group>
      <group name="G_CAL_TIME1">
        <displayInfo x="2.86682" y="2.99500" width="1.09998" height="0.43066"
        />
        <dataItem name="VAL1" oracleDatatype="number" columnOrder="46"
         width="22" defaultWidth="120000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Val1">
          <dataDescriptor expression="VAL" descriptiveExpression="VAL"
           order="3" oracleDatatype="number" width="22" scale="2"
           precision="10"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
    </dataSource>
    <summary name="SumVALPerReport" source="VAL" function="sum" width="22"
     precision="10" scale="2" reset="report" compute="report"
     defaultWidth="120000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Total:">
      <displayInfo x="0.00000" y="0.00000" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="AvgVALPerReport" source="VAL" function="average" width="22"
     precision="10" scale="2" reset="report" compute="report"
     defaultWidth="120000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Average:">
      <displayInfo x="0.79993" y="0.00000" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="SumVAL1PerReport" source="VAL1" function="sum" width="22"
     precision="10" scale="2" reset="report" compute="report"
     defaultWidth="120000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Total:">
      <displayInfo x="1.59985" y="0.00000" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="AvgVAL1PerReport" source="VAL1" function="average"
     width="22" precision="10" scale="2" reset="report" compute="report"
     defaultWidth="120000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Average:">
      <displayInfo x="2.39978" y="0.00000" width="0.79993" height="0.19995"/>
    </summary>
    <formula name="TITLE_ENDTIME" source="title_endtimeformula"
     datatype="character" width="30" precision="10" defaultWidth="100000"
     defaultHeight="10000" columnFlags="48" defaultLabel="Title Endtime"
     breakOrder="none">
      <displayInfo x="2.90625" y="4.23950" width="0.79993" height="0.19995"/>
    </formula>
    <formula name="TITLE_STARTDATE" source="title_startdateformula"
     datatype="character" width="40" precision="10" defaultWidth="100000"
     defaultHeight="10000" columnFlags="48" defaultLabel="Title Startdate"
     breakOrder="none">
      <displayInfo x="2.91675" y="3.84375" width="0.79993" height="0.19995"/>
    </formula>
    <formula name="CF_locdesc" source="cf_locdescformula" datatype="character"
     width="200" precision="10" defaultWidth="0" defaultHeight="0"
     columnFlags="16" breakOrder="none">
      <displayInfo x="3.71875" y="0.09375" width="0.79993" height="0.19995"/>
    </formula>
    <formula name="TITLE_INTERVAL" source="title_intervalformula"
     datatype="character" width="20" precision="10" defaultWidth="100000"
     defaultHeight="10000" columnFlags="48" defaultLabel="Title Interval"
     breakOrder="none">
      <displayInfo x="4.21875" y="4.28125" width="0.79993" height="0.19995"/>
    </formula>
    <formula name="TITLE_ENDDATE" source="title_enddateformula"
     datatype="character" width="40" precision="10" defaultWidth="100000"
     defaultHeight="10000" columnFlags="48" defaultLabel="Title Enddate"
     breakOrder="none">
      <displayInfo x="4.22925" y="3.86450" width="0.79993" height="0.19995"/>
    </formula>
    <formula name="TITLE_STARTTIME" source="title_starttimeformula"
     datatype="character" width="30" precision="10" defaultWidth="100000"
     defaultHeight="10000" columnFlags="48" defaultLabel="Title Starttime"
     breakOrder="none">
      <displayInfo x="5.42712" y="3.85413" width="0.79993" height="0.19995"/>
    </formula>
    <formula name="TITLE_EQT" source="title_eqtformula" datatype="character"
     width="250" precision="250" defaultWidth="100000" defaultHeight="10000"
     columnFlags="48" defaultLabel="Title Eqt" breakOrder="none">
      <displayInfo x="5.44800" y="4.29163" width="0.79993" height="0.19995"/>
    </formula>
    <formula name="CF_days" source="cf_daysformula" datatype="character"
     width="100" precision="10" defaultWidth="0" defaultHeight="0"
     columnFlags="16" breakOrder="none">
      <displayInfo x="0.88538" y="0.45837" width="0.79993" height="0.19995"/>
    </formula>
  </data>
  <layout>
  <section name="header" width="11.00000" height="8.50000">
    <body width="10.00000" height="6.50000"/>
  </section>
  <section name="trailer" width="11.00000" height="8.50000">
    <body width="10.00000" height="6.50000"/>
  </section>
  <section name="main" width="11.00000" height="8.50000">
    <body width="10.00000" height="6.25000">
      <location y="1.25000"/>
    </body>
    <margin>
      <text name="B_OR$BODY_SECTION" minWidowLines="1">
        <textSettings justify="center" spacing="0"/>
        <geometryInfo x="0.00000" y="0.06250" width="11.00000"
         height="0.31250"/>
        <textSegment>
          <font face="Courier New" size="16" bold="yes" underline="yes"/>
          <string>
          <![CDATA[EA VAverage Occupancy Report]]>
          </string>
        </textSegment>
      </text>
      <text name="B_11" minWidowLines="1">
        <textSettings spacing="single"/>
        <geometryInfo x="0.50000" y="0.56250" width="1.06250" height="0.18750"
        />
        <textSegment>
          <font face="Courier New" size="10"/>
          <string>
          <![CDATA[Start Date:]]>
          </string>
        </textSegment>
      </text>
      <text name="B_12" minWidowLines="1">
        <textSettings spacing="single"/>
        <geometryInfo x="3.18750" y="0.56250" width="1.04163" height="0.18750"
        />
        <textSegment>
          <font face="Courier New" size="10"/>
          <string>
          <![CDATA[End Date:]]>
          </string>
        </textSegment>
      </text>
      <text name="B_13" minWidowLines="1">
        <textSettings spacing="single"/>
        <geometryInfo x="0.50000" y="0.75000" width="1.06250" height="0.18750"
        />
        <textSegment>
          <font face="Courier New" size="10"/>
          <string>
          <![CDATA[Start Time:]]>
          </string>
        </textSegment>
      </text>
      <text name="B_14" minWidowLines="1">
        <textSettings spacing="single"/>
        <geometryInfo x="3.18750" y="0.75000" width="0.93750" height="0.18750"
        />
        <textSegment>
          <font face="Courier New" size="10"/>
          <string>
          <![CDATA[End Time:]]>
          </string>
        </textSegment>
      </text>
      <text name="B_15" minWidowLines="1">
        <textSettings spacing="single"/>
        <geometryInfo x="0.50000" y="0.93750" width="1.04163" height="0.18750"
        />
        <textSegment>
          <font face="Courier New" size="10"/>
          <string>
          <![CDATA[Equipment:]]>
          </string>
        </textSegment>
      </text>
      <field name="F_1" source="STARTDATE" minWidowLines="1" spacing="0"
       alignment="start">
        <font face="Courier New" size="10" bold="yes"/>
        <geometryInfo x="1.68750" y="0.56250" width="1.25000" height="0.18750"
        />
      </field>
      <field name="F_2" source="STARTTIME" minWidowLines="1" spacing="0"
       alignment="start">
        <font face="Courier New" size="10" bold="yes"/>
        <geometryInfo x="1.68750" y="0.75000" width="1.25000" height="0.18750"
        />
      </field>
      <field name="F_3" source="EQUIPID" minWidowLines="1" spacing="single"
       alignment="start">
        <font face="Courier New" size="10" bold="yes"/>
        <geometryInfo x="1.68750" y="0.93750" width="1.25000" height="0.18750"
        />
      </field>
      <field name="F_4" source="ENDDATE" minWidowLines="1" spacing="single"
       alignment="start">
        <font face="Courier New" size="10" bold="yes"/>
        <geometryInfo x="4.18750" y="0.56250" width="1.25000" height="0.18750"
        />
      </field>
      <field name="F_5" source="ENDTIME" minWidowLines="1" spacing="0"
       alignment="start">
        <font face="Courier New" size="10" bold="yes"/>
        <geometryInfo x="4.18750" y="0.75000" width="1.25000" height="0.18750"
        />
      </field>
    </margin>
  </section>
  </layout>
  <programUnits>
    <function name="beforereport">
      <textSource>
      <![CDATA[function BeforeReport return boolean is
begin
  Sp_Ea_Avg_Headway(:equipid,:startdate,:enddate,:starttime,:endtime,:day,:holiday,:interval,:type,:p_mtype);
  return (TRUE);
end;]]>
      </textSource>
    </function>
    <function name="ir_typeformula" returnType="character">
      <textSource>
      <![CDATA[function IR_TYPEFormula return Char is
begin
  if :type1=0 then
  	return 'Accident';
  elsif :type1=1 then
  	return 'Road Works';
  elsif :type1=3 then
  	return 'Vehicle Breakdown';
  elsif :type1=5 then
  	return 'Obstacles';
  elsif :type1=8 then
  	return 'Heavy Traffic';
  elsif :type1=14 then
  	return 'Unattended Vehicle';
  else
  	return 'Unknown';
  end if;
end;]]>
      </textSource>
    </function>
    <function name="queueformula" returnType="number">
      <textSource>
      <![CDATA[function QUEUEFormula return Number is
begin
  if :congt_status=0 then
  	return 0;
  else
  	return abs(:q_end_point-:dn_point);
  end if;
end;]]>
      </textSource>
    </function>
    <function name="title_startdateformula" returnType="character">
      <textSource>
      <![CDATA[function TITLE_STARTDATEFormula return Char is
begin
  return 'Start Date: '||to_char(:startdate,'DD/MM/YYYY');
end;]]>
      </textSource>
    </function>
    <function name="title_enddateformula" returnType="character">
      <textSource>
      <![CDATA[function TITLE_ENDDATEFormula return Char is
begin
  return 'End Date: '||to_char(:enddate,'DD/MM/YYYY');
end;]]>
      </textSource>
    </function>
    <function name="title_starttimeformula" returnType="character">
      <textSource>
      <![CDATA[function TITLE_STARTTIMEFormula return Char is
begin
  return 'Start Time: '||substr(:starttime,1,2)||':'||substr(:starttime,3,4);
end;]]>
      </textSource>
    </function>
    <function name="title_endtimeformula" returnType="character">
      <textSource>
      <![CDATA[function TITLE_ENDTIMEFormula return Char is
begin
  return 'End Time: '||substr(:endtime,1,2)||':'||substr(:endtime,3,4);
end;]]>
      </textSource>
    </function>
    <function name="title_intervalformula" returnType="character">
      <textSource>
      <![CDATA[function TITLE_INTERVALFormula return Char is
begin
  return 'Interval: '||:interval||' mins';
end;]]>
      </textSource>
    </function>
    <function name="title_eqtformula" returnType="character">
      <textSource>
      <![CDATA[function TITLE_EQTFormula return Char is
begin
  return 'Equipment: '||:EQUIPID||' - '||:CF_locdesc;
end;]]>
      </textSource>
    </function>
    <function name="cf_lanedescformula" returnType="character">
      <textSource>
      <![CDATA[function CF_lanedescFormula return Char is
begin
  return(case when :lane = 'ALL' then '' else 'Lane '||:lane end);
end;]]>
      </textSource>
    </function>
    <function name="cf_lanedesc1formula" returnType="character">
      <textSource>
      <![CDATA[function CF_lanedesc1Formula return Char is
begin
  		return 'Lane '||:lane1;
end;]]>
      </textSource>
    </function>
    <function name="cf_locdescformula" returnType="character">
      <textSource>
      <![CDATA[function CF_locdescFormula return Char is
l_desc char(200);
begin
   --select loc_desc into l_desc from gis_ea_fels_attr where eqt_id = :equipid;
   select max(location_description) into l_desc from eac_equipment where eqpt_code = :equipid;
	 return l_desc;
		
end;]]>
      </textSource>
    </function>
    <function name="cf_daysformula" returnType="character">
      <textSource>
      <![CDATA[function CF_daysFormula return Char is
l_desc char(100);	  
begin
	select 'Days: '||decode(substr(:day,1,1),'1','Sunday,','')||decode(substr(:day,2,1),'1','Monday,','')||decode(substr(:day,3,1),'1','Tuesday,','')||decode(substr(:day,4,1),'1','Wednesday,','')||decode(substr(:day,5,1),'1','Thursday,','')||decode(substr(:day,6,1),'1','Friday,','')||decode(substr(:day,7,1),'1','Saturday,','')||decode(to_char(:holiday),'1','Public Holiday,','') into l_desc from dual ;
	select substr(l_desc,1,length(trim(l_desc))-1) into l_desc from dual;
	return l_desc;

end;]]>
      </textSource>
    </function>
  </programUnits>
  <colorPalette>
    <color index="190" displayName="TextColor" value="#336699"/>
    <color index="191" displayName="TableHeading" value="#cccc99"/>
    <color index="192" displayName="TableCell" value="#f7f7e7"/>
    <color index="193" displayName="Totals" value="#ffffcc"/>
  </colorPalette>
  <reportPrivate defaultReportType="matrixBreak" versionFlags2="0"
   templateName=""/>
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
<meta name=Generator content = "Microsoft Excel 9" /> 
<!--
<link rel=File-List href="./EA_AVG_HEADWAY_files/filelist.xml">
<link rel=Edit-Time-Data href="./EA_AVG_HEADWAY_files/editdata.mso">
<link rel=OLE-Object-Data href="./EA_AVG_HEADWAY_fiels/oledata.mso">
-->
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
.x125
	{mso-style-parent:style0;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:middle;
	border-top:.5pt solid windowtext;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:.5pt solid windowtext;
	mso-pattern:auto none;
	white-space:normal;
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
.x134
	{mso-style-parent:style0;
    mso-number-format:"dd\\-mmm\\-yy";
	font-family:Arial, sans-serif;
	text-align:center;
	vertical-align:middle;
	border-top:.5pt solid windowtext;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:.5pt solid windowtext;   
	mso-protection:unlocked visible;}
.x440
	{mso-style-parent:style0;
	mso-number-format:"0\.00_ ";
	font-family:Arial, sans-serif;
	text-align:center;
	vertical-align:middle;
	border-top:.5pt solid windowtext;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:.5pt solid windowtext;   
	mso-protection:unlocked visible;}
-->
</style>
<!--[if gte mso 9]><xml>
 <x:ExcelWorkbook>
  <x:ExcelWorksheets>
   <x:ExcelWorksheet>
    <x:Name>Sheet1</x:Name>
    <x:WorksheetOptions>
     <x:DefaultRowHeight>204</x:DefaultRowHeight>
     <x:Print>
      <x:ValidPrinterInfo/>
      <x:HorizontalResolution>600</x:HorizontalResolution>
      <x:VerticalResolution>600</x:VerticalResolution>
     </x:Print>
     <x:Selected/>
     <x:Panes>
      <x:Pane>
       <x:Number>3</x:Number>
       <x:ActiveRow>9</x:ActiveRow>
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
     <x:DefaultRowHeight>264</x:DefaultRowHeight>
     <x:ProtectContents>False</x:ProtectContents>
     <x:ProtectObjects>False</x:ProtectObjects>
     <x:ProtectScenarios>False</x:ProtectScenarios>
    </x:WorksheetOptions>
   </x:ExcelWorksheet>
   <x:ExcelWorksheet>
    <x:Name>Sheet3</x:Name>
    <x:WorksheetOptions>
     <x:DefaultRowHeight>264</x:DefaultRowHeight>
     <x:ProtectContents>False</x:ProtectContents>
     <x:ProtectObjects>False</x:ProtectObjects>
     <x:ProtectScenarios>False</x:ProtectScenarios>
    </x:WorksheetOptions>
   </x:ExcelWorksheet>
  </x:ExcelWorksheets>
  <x:WindowHeight>7512</x:WindowHeight>
  <x:WindowWidth>11328</x:WindowWidth>
  <x:WindowTopX>480</x:WindowTopX>
  <x:WindowTopY>72</x:WindowTopY>
  <x:ProtectStructure>False</x:ProtectStructure>
  <x:ProtectWindows>False</x:ProtectWindows>
 </x:ExcelWorkbook>
</xml><![endif]-->

</head>


<body>
<h3> EMAS Arterial Average Headway Report </h3>
<table >
<tr>
 <th><rw:field id="F_TITLE_STARTDATE" src="TITLE_STARTDATE" nullValue="&nbsp;"> &Field </rw:field></th>
 <th><rw:field id="F_TITLE_ENDDATE" src="TITLE_ENDDATE" nullValue="&nbsp;"> &Field </rw:field></th>
</tr>
<tr>
 <th><rw:field id="F_TITLE_STARTTIME" src="TITLE_STARTTIME" nullValue="&nbsp;"> &Field </rw:field></th>
 <th><rw:field id="F_TITLE_ENDTIME" src="TITLE_ENDTIME" nullValue="&nbsp;">&Field </rw:field></th>
</tr>
<tr>
 <th><rw:field id="F_TITLE_INTERVAL" src="TITLE_INTERVAL" nullValue="&nbsp;"> &Field </rw:field></th>
  <th> <rw:field id="F_TITLE_DAYS" src="CF_days" nullValue="&nbsp;"> &Field </rw:field></th>
</tr>
<tr>
 <th><rw:field id="F_TITLE_EQT" src="TITLE_EQT" nullValue="&nbsp;"> &Field </rw:field></th>
</tr>
</table>

<% int line_cnt = 0;%>
<rw:foreach id="G_lane" src="G_1">
<% line_cnt = 0;%>
 <table>
 <tr><td><td></tr>
 <tr><td><b><rw:field id="F_LANE" src="CF_lanedesc"> &Field </rw:field></b></td></tr>
 </table>
<table border="0">
 <!--<caption><rw:field id="F_LANE" src="CF_lanedesc"> &Field </rw:field>&nbsp;&nbsp;</caption> -->

 <rw:foreach id="G_time" src="G_2">
 <% if(line_cnt == 0) {%>
 <tr>
    <td class=x125 x:str > Time (hrs) </td>
	
    <rw:foreach id="G_Date" src="G_3">
      <td class=x134 x:str ><rw:field id="F_Date" src="CAL_DATE" > &Field </rw:field></td>
    </rw:foreach>

    <td class=x125 x:str> Average </td>
    <td class=x125 x:str> Total </td>
 </tr>
 <% line_cnt = line_cnt +1 ;}%>
 <tr>
    <td class=x125 x:str><rw:field id="F_Time" src="CAL_TIME" > &Field </rw:field></td> 
    <rw:foreach id="G_Date2" src="G_3">
        <rw:foreach id="G_Val" src="G_CAL_DATE">

               <td class=x440 x:num >
                   <rw:field id="F_Val" src="VAL" nullValue="&nbsp;"> &Field </rw:field>
               </td>
        </rw:foreach>
    </rw:foreach>  

    <td class=x440 x:num><rw:field id="FavgVal" src="AvgVALPerCAL_TIME" > &Field </rw:field></td>
    <td class=x440 x:num><rw:field id="FsumVal" src="SumVALPerCAL_TIME" > &Field </rw:field></td> 
 </tr>
 </rw:foreach> 

</table>
</rw:foreach>

<% if((request.getParameter("type")).equals("ONE")){%> 
<table><tr><td>&nbsp;</td></tr>
<tr><td><b>Summary</b></td></tr>
</table>

<% line_cnt = 0;%>
<table border="1" cellpadding=0 cellspacing=0>
<!--<caption> <b>Summary</b> </caption>-->

    <rw:foreach id="G_time2" src="G_5">
	 <% if(line_cnt == 0) {%>
      <tr>
         <td class=x125 x:str rowspan="2"> Time (hrs) </td>
		 <td class=x125 x:str> Average </td>
		 <td class=x125 x:str> Total </td>
      </tr>
      <tr><td class=x125><table border="1" cellpadding=0 cellspacing=0><tr>
               <rw:foreach id="G_lane2" src="G_6">
                  <td class=x125 x:str><rw:field id="F_Lane2" src="CF_lanedesc1"> &Field </rw:field></td>
               </rw:foreach>
          </tr></table ></td>
          <td class=x125><table border="1" cellpadding=0 cellspacing=0><tr>
               <rw:foreach id="G_lane21" src="G_6">
                  <td class=x125 x:str><rw:field id="F_Lane21" src="CF_lanedesc1"> &Field </rw:field></td>
               </rw:foreach>
          </tr></table></td>
      </tr>
	 <% line_cnt = line_cnt +1 ;}%>
      <tr>
               <td class=x125 x:str><rw:field id="F_Time2" src="CAL_TIME1"> &Field </rw:field></td> 
               <td class=x125><table border="1" cellpadding=0 cellspacing=0><tr>
                  <rw:foreach id="G_lane3" src="G_6">

                         <td class=x440 x:num>
                           <rw:field id="F_Val2" src="AvgVAL1PerLANE1" > &Field </rw:field>
                         </td>

                  </rw:foreach>
              </tr></table></td>
               <td class=x125><table border="1" cellpadding=0 cellspacing=0><tr>
                  <rw:foreach id="G_lane31" src="G_6">
                         <td class=x440 x:num>
                           <rw:field id="F_Val21" src="SumVAL1PerLANE1" > &Field </rw:field>
                         </td>
                  </rw:foreach>
              </tr></table></td>
      </tr>
    </rw:foreach> 

 </table>
<%}%>

<% if(request.getParameter("showir").equals("1")){%> 
<table><tr><td></td></tr></table>

<table >
<caption><b> IR Summary </b></caption>
 <!-- Header -->
  <tr>
   <th class=x125 x:str> Date </th>
   <th class=x125 x:str> Start Time </th>
   <th class=x125 x:str> End Time </th>
   <th class=x125 x:str> IR ID </th>
   <th class=x125 x:str> Ir Type </th>
   <th class=x125 x:str> Start Point </th>
   <th class=x125 x:str> End Point </th>
   <th class=x125 x:str> Queue </th>
  </tr>
 <!-- Body -->
  <rw:foreach id="RGDISPLAYCOL32481" src="G_DISPLAY_COL3">
   <tr>
    <td class=x134 x:str><rw:field id="FDISPLAYCOL3248" src="DISPLAY_COL3" nullValue="&nbsp;"> &Field </rw:field></td>
    <td class=x125 x:str><rw:field id="FDISPLAYCOL4248" src="DISPLAY_COL4" nullValue="&nbsp;"> &Field </rw:field></td>
    <td class=x125 x:str><rw:field id="FDISPLAYCOL7248" src="DISPLAY_COL7" nullValue="&nbsp;"> &Field </rw:field></td>
    <td class=x125 x:num><rw:field id="FIRID248" src="IR_ID" nullValue="&nbsp;"> &Field </rw:field></td>
    <td class=x125 x:str><rw:field id="FIRTYPE248" src="IR_TYPE" nullValue="&nbsp;"> &Field </rw:field></td>
    <td class=x125 x:num><rw:field id="FUPPOINT248" src="UP_POINT" nullValue="&nbsp;"> &Field </rw:field></td>
    <td class=x125 x:num><rw:field id="FDNPOINT248" src="DN_POINT" nullValue="&nbsp;"> &Field </rw:field></td>
    <td class=x125 x:num><rw:field id="FQUEUE248" src="QUEUE" nullValue="&nbsp;"> &Field </rw:field></td>
   </tr>
  </rw:foreach>
</table>  
<%}%>

</body>
</html>


</rw:report> 

