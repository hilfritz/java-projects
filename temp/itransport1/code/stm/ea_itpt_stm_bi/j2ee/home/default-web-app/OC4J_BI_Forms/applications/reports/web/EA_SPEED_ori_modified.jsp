<%@ taglib uri="/WEB-INF/lib/reports_tld.jar" prefix="rw" %> 
<%@ page language="java" import="java.io.*" errorPage="/rwerror.jsp" session="false" %>
<%@ page contentType="application/vnd.ms-excel;charset=ISO-8859-1" %>
<!--
<rw:report id="report"> 
<rw:objects id="objects">
<?xml version="1.0" encoding="WINDOWS-1252" ?>
<report name="EA_SPEED" DTDVersion="9.0.2.0.10"
 beforeReportTrigger="beforereport">
  <xmlSettings xmlTag="EA_SPEED_BK" xmlPrologType="text">
  <![CDATA[<?xml version="1.0" encoding="&Encoding"?>]]>
  </xmlSettings>
  <data>
    <userParameter name="USERNAME" datatype="character" precision="10"
     initialValue="demo" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="STARTDATE" datatype="date" width="40" precision="10"
     initialValue="11/02/2011" inputMask="DD/MM/RRRR" defaultWidth="0"
     defaultHeight="0"/>
    <userParameter name="STARTTIME" datatype="character" precision="10"
     initialValue="0600" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="DAY" datatype="character" precision="10"
     initialValue="1111111" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="HOLIDAY" datatype="number" precision="10"
     initialValue="1" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="ENDTIME" datatype="character" precision="10"
     initialValue="1800" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="ENDDATE" datatype="date" precision="10"
     initialValue="28/02/2011" inputMask="DD/MM/RRRR" defaultWidth="0"
     defaultHeight="0"/>
    <userParameter name="EQUIPID" datatype="character" precision="10"
     initialValue="DET_566002" validationTrigger="p_9validtrigger"
     defaultWidth="0" defaultHeight="0"/>
    <userParameter name="INTERVAL" datatype="number" precision="10"
     initialValue="15" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="TYPE" datatype="character" precision="10"
     initialValue="ALL" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="FUSSION" datatype="character" precision="10"
     initialValue="15" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="SHOWIR" datatype="number" width="1" precision="10"
     initialValue="0" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="TEXT_HTTPS" datatype="character"
     pluginClass="oracle.reports.plugin.datasource.textpds.TextDataSourceFactory"
     width="255" defaultWidth="0" defaultHeight="0" display="no"/>
    <dataSource name="Q_1">
      <select>
      <![CDATA[SELECT ALL TM_EA_MEASURE.USERNAME, TM_EA_MEASURE.CAL_DATE, 
TM_EA_MEASURE.CAL_TIME, TM_EA_MEASURE.LANE, TM_EA_MEASURE.VAL
FROM TM_EA_MEASURE
WHERE (TM_EA_MEASURE.USERNAME = :username
 AND (TM_EA_MEASURE.CAL_DATE BETWEEN TO_DATE(:startdate, 'dd/mm/yyyy') AND TO_DATE(:enddate, 'dd/mm/yyyy')
 OR TM_EA_MEASURE.CAL_DATE IS NULL)
 AND TM_EA_MEASURE.CAL_TIME BETWEEN :starttime AND :endtime)
ORDER BY TM_EA_MEASURE.CAL_DATE asc, TM_EA_MEASURE.CAL_TIME]]>
      </select>
      <displayInfo x="0.80212" y="0.98962" width="0.69995" height="0.19995"/>
      <group name="G_3">
        <displayInfo x="1.45007" y="1.93958" width="1.09998" height="0.43066"
        />
        <dataItem name="LANE" datatype="vchar2" columnOrder="27" width="4"
         defaultWidth="40000" defaultHeight="10000" columnFlags="33"
         defaultLabel="Lane">
          <dataDescriptor expression="TM_EA_MEASURE.LANE"
           descriptiveExpression="LANE" order="4" width="4"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
      <group name="G_2">
        <displayInfo x="1.41956" y="3.12024" width="1.16089" height="0.43066"
        />
        <dataItem name="CAL_TIME" datatype="vchar2" columnOrder="26"
         width="13" defaultWidth="140000" defaultHeight="10000"
         columnFlags="33" defaultLabel="Time (hrs)">
          <dataDescriptor expression="TM_EA_MEASURE.CAL_TIME"
           descriptiveExpression="CAL_TIME" order="3" width="13"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
      <group name="G_1">
        <displayInfo x="1.39355" y="4.30090" width="1.21301" height="0.60156"
        />
        <formula name="CAL_DATE1" source="cal_date1formula"
         datatype="character" width="40" precision="10" defaultWidth="250000"
         defaultHeight="10000" columnFlags="49" breakOrder="ascending">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
      </group>
      <group name="G_USERNAME1">
        <displayInfo x="1.35193" y="5.48157" width="1.29626" height="0.77246"
        />
        <dataItem name="VAL" oracleDatatype="number" columnOrder="28"
         width="22" defaultWidth="250000" defaultHeight="10000"
         columnFlags="32" defaultLabel="Val" breakOrder="none">
          <dataDescriptor expression="TM_EA_MEASURE.VAL"
           descriptiveExpression="VAL" order="5" oracleDatatype="number"
           width="22" scale="-127"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CAL_DATE" datatype="date" oracleDatatype="date"
         columnOrder="25" width="9" defaultWidth="90000" defaultHeight="10000"
         columnFlags="0" defaultLabel="Cal Date" breakOrder="none">
          <dataDescriptor expression="TM_EA_MEASURE.CAL_DATE"
           descriptiveExpression="CAL_DATE" order="2" oracleDatatype="date"
           width="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="USERNAME1" datatype="vchar2" columnOrder="24"
         width="50" defaultWidth="100000" defaultHeight="10000"
         columnFlags="0" defaultLabel="Username1" breakOrder="none">
          <dataDescriptor expression="TM_EA_MEASURE.USERNAME"
           descriptiveExpression="USERNAME" order="1" width="50"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_3">
      <select>
      <![CDATA[SELECT ALL TO_DATE(HIST_IR.START_TIME, 'dd/mm/yyyy') DISPLAY_COL1, 
TO_CHAR(HIST_IR.START_TIME, 'hh24:mi') DISPLAY_COL2, TO_CHAR(HIST_IR.END_TIME, 'hh24:mi') DISPLAY_COL3, 
HIST_IR.IR_ID, HIST_IR.TYPE, HIST_IR.UP_POINT, 
HIST_IR.DN_POINT, HIST_IR.Q_END_POINT, HIST_IR.CONGT_STATUS
FROM HIST_IR
WHERE (HIST_IR.START_TIME BETWEEN :startdate AND (:enddate+1)
 AND TO_CHAR(HIST_IR.START_TIME, 'hh24mi') BETWEEN :starttime AND :endtime
 AND :showir = 1)
ORDER BY 1, 2, 3 ]]>
      </select>
      <displayInfo x="6.63538" y="1.03125" width="0.69995" height="0.19995"/>
      <group name="G_DISPLAY_COL1">
        <displayInfo x="6.16553" y="1.66870" width="1.45251" height="1.62695"
        />
        <dataItem name="DISPLAY_COL1" datatype="date" oracleDatatype="date"
         columnOrder="30" width="9" defaultWidth="120000"
         defaultHeight="10000" columnFlags="33" defaultLabel="Date">
          <dataDescriptor
           expression="TO_DATE ( HIST_IR.START_TIME , &apos;dd/mm/yyyy&apos; )"
           descriptiveExpression="DISPLAY_COL1" order="1"
           oracleDatatype="date" width="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="DISPLAY_COL2" datatype="vchar2" columnOrder="31"
         width="5" defaultWidth="120000" defaultHeight="10000"
         columnFlags="33" defaultLabel="Start Time">
          <dataDescriptor
           expression="TO_CHAR ( HIST_IR.START_TIME , &apos;hh24:mi&apos; )"
           descriptiveExpression="DISPLAY_COL2" order="2" width="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="DISPLAY_COL3" datatype="vchar2" columnOrder="32"
         width="5" defaultWidth="120000" defaultHeight="10000"
         columnFlags="33" defaultLabel="End Time">
          <dataDescriptor
           expression="TO_CHAR ( HIST_IR.END_TIME , &apos;hh24:mi&apos; )"
           descriptiveExpression="DISPLAY_COL3" order="3" width="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="IR_ID" oracleDatatype="number" columnOrder="33"
         width="22" defaultWidth="100000" defaultHeight="10000"
         columnFlags="33" defaultLabel="IR ID">
          <dataDescriptor expression="HIST_IR.IR_ID"
           descriptiveExpression="IR_ID" order="4" oracleDatatype="number"
           width="22" precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="UP_POINT" oracleDatatype="number" columnOrder="35"
         width="22" defaultWidth="100000" defaultHeight="10000"
         columnFlags="33" defaultLabel="Start Point">
          <dataDescriptor expression="HIST_IR.UP_POINT"
           descriptiveExpression="UP_POINT" order="6" oracleDatatype="number"
           width="22" scale="2" precision="4"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="DN_POINT" oracleDatatype="number" columnOrder="36"
         width="22" defaultWidth="100000" defaultHeight="10000"
         columnFlags="33" defaultLabel="End Point">
          <dataDescriptor expression="HIST_IR.DN_POINT"
           descriptiveExpression="DN_POINT" order="7" oracleDatatype="number"
           width="22" scale="2" precision="4"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="TYPE1" oracleDatatype="number" columnOrder="34"
         width="22" defaultWidth="40000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Type1">
          <dataDescriptor expression="HIST_IR.TYPE"
           descriptiveExpression="TYPE" order="5" oracleDatatype="number"
           width="22" precision="2"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="Q_END_POINT" oracleDatatype="number" columnOrder="37"
         width="22" defaultWidth="60000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Q End Point">
          <dataDescriptor expression="HIST_IR.Q_END_POINT"
           descriptiveExpression="Q_END_POINT" order="8"
           oracleDatatype="number" width="22" scale="2" precision="4"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="congt_status" oracleDatatype="number" columnOrder="38"
         width="22" defaultWidth="30000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Congt Status">
          <dataDescriptor expression="HIST_IR.CONGT_STATUS"
           descriptiveExpression="CONGT_STATUS" order="9"
           oracleDatatype="number" width="22" precision="1"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <formula name="IR_TYPE" source="ir_typeformula" datatype="character"
         width="20" precision="10" defaultWidth="200000" defaultHeight="10000"
         columnFlags="48" defaultLabel="Type" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="Queue" source="queueformula" datatype="number"
         width="20" precision="10" defaultWidth="150000" defaultHeight="10000"
         columnFlags="48" defaultLabel="Queue Length" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
      </group>
    </dataSource>
    <dataSource name="Q_2">
      <select>
      <![CDATA[SELECT ALL TM_EA_MEASURE.CAL_TIME, TM_EA_MEASURE.LANE, TM_EA_MEASURE.VAL
FROM TM_EA_MEASURE
WHERE (TM_EA_MEASURE.CAL_DATE IS NULL
 AND TM_EA_MEASURE.CAL_TIME BETWEEN :starttime AND :endtime
 AND :type = 'ONE')
ORDER BY TM_EA_MEASURE.CAL_TIME ]]>
      </select>
      <displayInfo x="3.68750" y="1.04175" width="0.69995" height="0.19995"/>
      <group name="G_6">
        <displayInfo x="3.92920" y="1.83545" width="1.09998" height="0.43066"
        />
        <dataItem name="CAL_TIME1" datatype="vchar2" columnOrder="41"
         width="13" defaultWidth="100000" defaultHeight="10000"
         columnFlags="33" defaultLabel="Time (hrs)">
          <dataDescriptor expression="TM_EA_MEASURE.CAL_TIME"
           descriptiveExpression="CAL_TIME" order="1" width="13"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
      <group name="G_5">
        <displayInfo x="3.86743" y="3.01611" width="1.22339" height="0.43066"
        />
        <dataItem name="LANE1" datatype="vchar2" columnOrder="42" width="4"
         defaultWidth="40000" defaultHeight="10000" columnFlags="33"
         defaultLabel="Lane">
          <dataDescriptor expression="TM_EA_MEASURE.LANE"
           descriptiveExpression="LANE" order="2" width="4"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
      <group name="G_USERNAME2">
        <displayInfo x="3.76257" y="3.98840" width="1.09998" height="0.43066"
        />
        <dataItem name="VAL1" oracleDatatype="number" columnOrder="43"
         width="22" defaultWidth="20000" defaultHeight="10000"
         columnFlags="32" defaultLabel="Val1" breakOrder="none">
          <dataDescriptor expression="TM_EA_MEASURE.VAL"
           descriptiveExpression="VAL" order="3" oracleDatatype="number"
           width="22" scale="-127"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
    </dataSource>
    <crossProduct name="G_4">
      <displayInfo x="1.09363" y="2.82031" width="1.81287" height="2.13965"/>
      <dimension>
        <group name="G_2"/>
      </dimension>
      <dimension>
        <group name="G_1"/>
      </dimension>
    </crossProduct>
    <crossProduct name="G_8">
      <xmlSettings xmlTag="G_7" OuterXmlTag="LIST_G_7"/>
      <displayInfo x="3.56750" y="1.53552" width="1.82324" height="2.13965"/>
      <dimension>
        <group name="G_5"/>
      </dimension>
      <dimension>
        <group name="G_6"/>
      </dimension>
    </crossProduct>
    <formula name="TITLE_INTERVAL" source="cf_1formula" datatype="character"
     width="40" precision="40" defaultWidth="90000" defaultHeight="10000"
     columnFlags="48" breakOrder="none">
      <displayInfo x="5.17712" y="4.79163" width="0.79993" height="0.19995"/>
    </formula>
    <formula name="TITLE_STARTTIME" source="title_timeformula"
     datatype="character" width="40" precision="100" defaultWidth="90000"
     defaultHeight="10000" columnFlags="48" breakOrder="none">
      <displayInfo x="5.19788" y="5.21875" width="0.79993" height="0.19995"/>
    </formula>
    <formula name="TITLE_DET" source="cf_1formula0018" datatype="character"
     width="62" precision="60" defaultWidth="90000" defaultHeight="10000"
     columnFlags="48" breakOrder="none">
      <displayInfo x="6.23962" y="4.78125" width="0.79993" height="0.19995"/>
    </formula>
    <formula name="TITLE_ENDDATE" source="title_enddateformula"
     datatype="character" width="40" precision="40" defaultWidth="0"
     defaultHeight="0" columnFlags="16" breakOrder="none">
      <displayInfo x="6.31250" y="5.21875" width="0.79993" height="0.19995"/>
    </formula>
    <formula name="TITLE_STARTDATE" source="title_rangeformula"
     datatype="character" width="40" precision="100" defaultWidth="90000"
     defaultHeight="10000" columnFlags="48" breakOrder="none">
      <displayInfo x="7.42712" y="4.76038" width="0.79993" height="0.19995"/>
    </formula>
    <formula name="TITLE_ENDTIME" source="title_endtimeformula"
     datatype="character" width="42" precision="40" defaultWidth="0"
     defaultHeight="0" columnFlags="16" breakOrder="none">
      <displayInfo x="7.45837" y="5.22913" width="0.79993" height="0.19995"/>
    </formula>
  </data>
  <layout>
  <section name="header" width="11.00000" height="8.50000">
    <body width="10.00000" height="6.50000"/>
  </section>
  <section name="trailer" width="11.00000">
    <body width="10.00000"/>
  </section>
  <section name="main" width="11.00000">
    <body width="10.00000" height="7.00000">
      <location y="1.62500"/>
      <frame name="M_G_3_GRPFR">
        <geometryInfo x="0.00000" y="2.06250" width="3.37500" height="0.75000"
        />
        <generalLayout verticalElasticity="variable"
         horizontalElasticity="variable"/>
        <repeatingFrame name="R_G_3" source="G_3" printDirection="down"
         minWidowRecords="1" columnMode="no">
          <geometryInfo x="0.00000" y="2.06250" width="3.37500"
           height="0.75000"/>
          <generalLayout verticalElasticity="variable"
           horizontalElasticity="variable"/>
          <field name="F_LANE" source="LANE" minWidowLines="1" spacing="0"
           alignment="start">
            <font face="Courier New" size="10" bold="yes"/>
            <geometryInfo x="0.37500" y="2.06250" width="0.37500"
             height="0.18750"/>
            <generalLayout verticalElasticity="expand"/>
            <advancedLayout printObjectOnPage="allPage"
             basePrintingOn="enclosingObject"/>
          </field>
          <frame name="M_G_4_GRPFR">
            <geometryInfo x="0.00000" y="2.25000" width="3.37500"
             height="0.56250"/>
            <generalLayout verticalElasticity="variable"
             horizontalElasticity="variable"/>
            <repeatingFrame name="R_G_2" source="G_2" printDirection="down"
             minWidowRecords="1" columnMode="no">
              <geometryInfo x="0.00000" y="2.62500" width="3.37500"
               height="0.18750"/>
              <generalLayout verticalElasticity="expand"/>
              <field name="F_CAL_TIME" source="CAL_TIME" minWidowLines="1"
               spacing="0" alignment="center">
                <font face="Courier New" size="10"/>
                <geometryInfo x="0.00000" y="2.62500" width="1.25000"
                 height="0.18750"/>
                <generalLayout verticalElasticity="expand"/>
                <advancedLayout printObjectOnPage="allPage"
                 basePrintingOn="enclosingObject"/>
                <visualSettings fillBackgroundColor="r100g75b50"
                 linePattern="solid"/>
              </field>
            </repeatingFrame>
            <frame name="M_G_2_HDR">
              <geometryInfo x="0.00000" y="2.43750" width="1.25000"
               height="0.18750"/>
              <advancedLayout printObjectOnPage="allPage"
               basePrintingOn="anchoringObject"/>
              <text name="B_CAL_TIME" minWidowLines="1">
                <textSettings spacing="0"/>
                <geometryInfo x="0.00000" y="2.43750" width="1.25000"
                 height="0.18750"/>
                <textSegment>
                  <font face="Courier New" size="10"/>
                  <string>
                  <![CDATA[Time (hrs)]]>
                  </string>
                </textSegment>
              </text>
            </frame>
            <repeatingFrame name="R_G_1" source="G_1" printDirection="across"
             minWidowRecords="1" columnMode="no">
              <geometryInfo x="1.25000" y="2.25000" width="2.12500"
               height="0.56250"/>
              <generalLayout verticalElasticity="expand"
               horizontalElasticity="expand"/>
              <field name="F_CAL_DATE1" source="CAL_DATE1" minWidowLines="1"
               spacing="0" alignment="center">
                <font face="Courier New" size="9" bold="yes"/>
                <geometryInfo x="1.25000" y="2.25000" width="1.25000"
                 height="0.18750"/>
                <generalLayout verticalElasticity="expand"/>
                <visualSettings fillBackgroundColor="r100g75b50"
                 linePattern="solid"/>
              </field>
              <repeatingFrame name="R_G_USERNAME1" source="G_USERNAME1"
               printDirection="down" minWidowRecords="1" columnMode="no">
                <geometryInfo x="1.25000" y="2.62500" width="0.87500"
                 height="0.18750"/>
                <generalLayout verticalElasticity="expand"/>
                <field name="F_VAL" source="VAL" minWidowLines="1" spacing="0"
                 alignment="center">
                  <font face="Courier New" size="10"/>
                  <geometryInfo x="1.25000" y="2.62500" width="0.87500"
                   height="0.18750"/>
                  <generalLayout verticalElasticity="expand"/>
                  <visualSettings linePattern="solid"/>
                </field>
              </repeatingFrame>
            </repeatingFrame>
          </frame>
          <text name="B_LANE" minWidowLines="1">
            <textSettings spacing="0"/>
            <geometryInfo x="0.00000" y="2.06250" width="0.37500"
             height="0.18750"/>
            <advancedLayout printObjectOnPage="allPage"
             basePrintingOn="enclosingObject"/>
            <textSegment>
              <font face="Courier New" size="10"/>
              <string>
              <![CDATA[Lane]]>
              </string>
            </textSegment>
          </text>
        </repeatingFrame>
      </frame>
      <frame name="M_G_8_GRPFR">
        <geometryInfo x="0.00000" y="3.25000" width="2.25000" height="0.56250"
        />
        <generalLayout verticalElasticity="variable"
         horizontalElasticity="variable"/>
        <repeatingFrame name="R_G_6" source="G_6" printDirection="down"
         minWidowRecords="1" columnMode="no">
          <geometryInfo x="0.00000" y="3.62500" width="2.25000"
           height="0.18750"/>
          <generalLayout verticalElasticity="expand"/>
          <field name="F_CAL_TIME1" source="CAL_TIME1" minWidowLines="1"
           spacing="0" alignment="center">
            <font face="Courier New" size="10"/>
            <geometryInfo x="0.00000" y="3.62500" width="1.12500"
             height="0.18750"/>
            <generalLayout verticalElasticity="expand"/>
            <advancedLayout printObjectOnPage="allPage"
             basePrintingOn="enclosingObject"/>
          </field>
        </repeatingFrame>
        <frame name="M_G_6_HDR">
          <geometryInfo x="0.00000" y="3.43750" width="1.12500"
           height="0.18750"/>
          <advancedLayout printObjectOnPage="allPage"
           basePrintingOn="anchoringObject"/>
          <text name="B_CAL_TIME1" minWidowLines="1">
            <textSettings justify="center" spacing="0"/>
            <geometryInfo x="0.00000" y="3.43750" width="1.12500"
             height="0.18750"/>
            <textSegment>
              <font face="Courier New" size="10"/>
              <string>
              <![CDATA[Time (hrs)]]>
              </string>
            </textSegment>
          </text>
        </frame>
        <repeatingFrame name="R_G_5" source="G_5" printDirection="across"
         minWidowRecords="1" columnMode="no">
          <geometryInfo x="1.43750" y="3.25000" width="0.81250"
           height="0.56250"/>
          <generalLayout verticalElasticity="expand"
           horizontalElasticity="expand"/>
          <field name="F_LANE1" source="LANE1" minWidowLines="1" spacing="0"
           alignment="start">
            <font face="Courier New" size="10"/>
            <geometryInfo x="1.43750" y="3.25000" width="0.37500"
             height="0.18750"/>
            <generalLayout verticalElasticity="expand"/>
          </field>
          <repeatingFrame name="R_G_USERNAME2" source="G_USERNAME2"
           printDirection="down" minWidowRecords="1" columnMode="no">
            <geometryInfo x="1.43750" y="3.62500" width="0.81250"
             height="0.18750"/>
            <generalLayout verticalElasticity="expand"/>
            <field name="F_VAL1" source="VAL1" minWidowLines="1" spacing="0"
             alignment="center">
              <font face="Courier New" size="10"/>
              <geometryInfo x="1.43750" y="3.62500" width="0.81250"
               height="0.18750"/>
              <generalLayout verticalElasticity="expand"/>
            </field>
          </repeatingFrame>
        </repeatingFrame>
        <frame name="M_G_5_HDR">
          <geometryInfo x="0.50000" y="3.25000" width="0.62500"
           height="0.18750"/>
          <advancedLayout printObjectOnPage="allPage"
           basePrintingOn="anchoringObject"/>
          <text name="B_LANE1" minWidowLines="1">
            <textSettings spacing="0"/>
            <geometryInfo x="0.50000" y="3.25000" width="0.62500"
             height="0.18750"/>
            <textSegment>
              <font face="Courier New" size="10"/>
              <string>
              <![CDATA[Lane]]>
              </string>
            </textSegment>
          </text>
        </frame>
      </frame>
      <frame name="M_G_DISPLAY_COL1_GRPFR">
        <geometryInfo x="0.00000" y="4.31250" width="8.87500" height="0.43750"
        />
        <generalLayout verticalElasticity="variable"/>
        <repeatingFrame name="R_G_DISPLAY_COL1" source="G_DISPLAY_COL1"
         printDirection="down" minWidowRecords="1" columnMode="no">
          <geometryInfo x="0.00000" y="4.56250" width="8.87500"
           height="0.18750"/>
          <generalLayout verticalElasticity="expand"/>
          <field name="F_DISPLAY_COL1" source="DISPLAY_COL1" minWidowLines="1"
           spacing="0" alignment="center">
            <font face="Courier New" size="10"/>
            <geometryInfo x="0.00000" y="4.56250" width="1.06250"
             height="0.18750"/>
            <generalLayout verticalElasticity="expand"/>
            <visualSettings linePattern="solid"/>
          </field>
          <field name="F_DISPLAY_COL2" source="DISPLAY_COL2" minWidowLines="1"
           spacing="0" alignment="center">
            <font face="Courier New" size="10"/>
            <geometryInfo x="1.06250" y="4.56250" width="1.06250"
             height="0.18750"/>
            <generalLayout verticalElasticity="expand"/>
            <visualSettings linePattern="solid"/>
          </field>
          <field name="F_DISPLAY_COL3" source="DISPLAY_COL3" minWidowLines="1"
           spacing="0" alignment="center">
            <font face="Courier New" size="10"/>
            <geometryInfo x="2.12500" y="4.56250" width="1.06250"
             height="0.18750"/>
            <generalLayout verticalElasticity="expand"/>
            <visualSettings linePattern="solid"/>
          </field>
          <field name="F_IR_ID" source="IR_ID" minWidowLines="1" spacing="0"
           alignment="center">
            <font face="Courier New" size="10"/>
            <geometryInfo x="3.18750" y="4.56250" width="0.87500"
             height="0.18750"/>
            <generalLayout verticalElasticity="expand"/>
            <visualSettings linePattern="solid"/>
          </field>
          <field name="F_IR_TYPE" source="IR_TYPE" minWidowLines="1"
           spacing="0" alignment="center">
            <font face="Courier New" size="10"/>
            <geometryInfo x="4.06250" y="4.56250" width="1.68750"
             height="0.18750"/>
            <generalLayout verticalElasticity="expand"/>
            <visualSettings linePattern="solid"/>
          </field>
          <field name="F_UP_POINT" source="UP_POINT" minWidowLines="1"
           spacing="0" alignment="center">
            <font face="Courier New" size="10"/>
            <geometryInfo x="5.75000" y="4.56250" width="0.93750"
             height="0.18750"/>
            <generalLayout verticalElasticity="expand"/>
            <visualSettings linePattern="solid"/>
          </field>
          <field name="F_DN_POINT" source="DN_POINT" minWidowLines="1"
           spacing="0" alignment="center">
            <font face="Courier New" size="10"/>
            <geometryInfo x="6.68750" y="4.56250" width="0.87500"
             height="0.18750"/>
            <generalLayout verticalElasticity="expand"/>
            <visualSettings linePattern="solid"/>
          </field>
          <field name="F_Queue" source="Queue" minWidowLines="1" spacing="0"
           alignment="center">
            <font face="Courier New" size="10"/>
            <geometryInfo x="7.56250" y="4.56250" width="1.31250"
             height="0.18750"/>
            <generalLayout verticalElasticity="expand"/>
            <visualSettings linePattern="solid"/>
          </field>
        </repeatingFrame>
        <frame name="M_G_DISPLAY_COL1_HDR">
          <geometryInfo x="0.00000" y="4.31250" width="8.87500"
           height="0.18750"/>
          <advancedLayout printObjectOnPage="allPage"
           basePrintingOn="anchoringObject"/>
          <text name="B_DISPLAY_COL1" minWidowLines="1">
            <textSettings spacing="0"/>
            <geometryInfo x="0.00000" y="4.31250" width="1.06250"
             height="0.18750"/>
            <textSegment>
              <font face="Courier New" size="10"/>
              <string>
              <![CDATA[Date]]>
              </string>
            </textSegment>
          </text>
          <text name="B_DISPLAY_COL2" minWidowLines="1">
            <textSettings spacing="0"/>
            <geometryInfo x="1.06250" y="4.31250" width="1.06250"
             height="0.18750"/>
            <textSegment>
              <font face="Courier New" size="10"/>
              <string>
              <![CDATA[Start Time]]>
              </string>
            </textSegment>
          </text>
          <text name="B_DISPLAY_COL3" minWidowLines="1">
            <textSettings spacing="0"/>
            <geometryInfo x="2.12500" y="4.31250" width="1.06250"
             height="0.18750"/>
            <textSegment>
              <font face="Courier New" size="10"/>
              <string>
              <![CDATA[End Time]]>
              </string>
            </textSegment>
          </text>
          <text name="B_IR_ID" minWidowLines="1">
            <textSettings spacing="0"/>
            <geometryInfo x="3.18750" y="4.31250" width="0.87500"
             height="0.18750"/>
            <textSegment>
              <font face="Courier New" size="10"/>
              <string>
              <![CDATA[IR ID]]>
              </string>
            </textSegment>
          </text>
          <text name="B_IR_TYPE" minWidowLines="1">
            <textSettings spacing="0"/>
            <geometryInfo x="4.06250" y="4.31250" width="1.68750"
             height="0.18750"/>
            <textSegment>
              <font face="Courier New" size="10"/>
              <string>
              <![CDATA[Type]]>
              </string>
            </textSegment>
          </text>
          <text name="B_UP_POINT" minWidowLines="1">
            <textSettings spacing="0"/>
            <geometryInfo x="5.75000" y="4.31250" width="0.93750"
             height="0.18750"/>
            <textSegment>
              <font face="Courier New" size="10"/>
              <string>
              <![CDATA[Start Point]]>
              </string>
            </textSegment>
          </text>
          <text name="B_DN_POINT" minWidowLines="1">
            <textSettings spacing="0"/>
            <geometryInfo x="6.68750" y="4.31250" width="0.87500"
             height="0.18750"/>
            <textSegment>
              <font face="Courier New" size="10"/>
              <string>
              <![CDATA[End Point]]>
              </string>
            </textSegment>
          </text>
          <text name="B_Queue" minWidowLines="1">
            <textSettings spacing="0"/>
            <geometryInfo x="7.56250" y="4.31250" width="1.31250"
             height="0.18750"/>
            <textSegment>
              <font face="Courier New" size="10"/>
              <string>
              <![CDATA[Queue Length]]>
              </string>
            </textSegment>
          </text>
        </frame>
      </frame>
      <matrix name="X_G_4" horizontalFrame="R_G_2" verticalFrame="R_G_1"
       xProductGroup="G_4">
        <geometryInfo x="1.25000" y="2.62500" width="2.12500" height="0.18750"
        />
      </matrix>
      <matrix name="X_G_8" horizontalFrame="R_G_6" verticalFrame="R_G_5"
       xProductGroup="G_8">
        <geometryInfo x="1.43750" y="3.62500" width="0.81250" height="0.18750"
        />
      </matrix>
    </body>
    <margin>
      <text name="B_OR$BODY_SECTION" minWidowLines="1">
        <textSettings justify="center" spacing="0"/>
        <geometryInfo x="1.25000" y="0.25000" width="8.31250" height="0.25000"
        />
        <textSegment>
          <font face="Courier New" size="16" bold="yes"/>
          <string>
          <![CDATA[EMAS Arterial Speed Report]]>
          </string>
        </textSegment>
      </text>
      <field name="F_1" source="TITLE_STARTDATE" minWidowLines="1"
       spacing="single" alignment="start">
        <font face="Courier New" size="10"/>
        <geometryInfo x="0.62500" y="0.62500" width="3.93750" height="0.31250"
        />
        <visualSettings lineWidth="4"/>
      </field>
      <field name="F_2" source="TITLE_STARTTIME" minWidowLines="1"
       spacing="single" alignment="start">
        <font face="Courier New" size="10"/>
        <geometryInfo x="0.62500" y="1.00000" width="3.93750" height="0.31250"
        />
        <visualSettings lineWidth="4"/>
      </field>
      <field name="F_3" source="TITLE_INTERVAL" minWidowLines="1"
       spacing="single" alignment="start">
        <font face="Courier New" size="10"/>
        <geometryInfo x="5.31250" y="0.62500" width="2.62500" height="0.31250"
        />
      </field>
      <field name="F_4" source="TITLE_DET" minWidowLines="1" spacing="single"
       alignment="start">
        <font face="Courier New" size="10"/>
        <geometryInfo x="5.31250" y="1.00000" width="2.62500" height="0.31250"
        />
      </field>
    </margin>
  </section>
  </layout>
  <programUnits>
    <function name="p_9validtrigger">
      <textSource>
      <![CDATA[function P_9ValidTrigger return boolean is
begin
  
  return (TRUE);
end;]]>
      </textSource>
    </function>
    <function name="beforereport">
      <textSource>
      <![CDATA[function BeforeReport return boolean is
begin
  sp_ea_speed(:username,:equipid,:startdate,:enddate,:starttime,:endtime,:day,:holiday,:interval,:type,:fussion);
  return (TRUE);
end;]]>
      </textSource>
    </function>
    <function name="cal_date1formula" returnType="character">
      <textSource>
      <![CDATA[function CAL_DATE1Formula return Char is
begin
  if :cal_date is null then
  	if :fussion='AVG' then
  		return 'Average';
  	elsif :fussion='15' then
  		return '15th Percentile';
  	elsif :fussion='85' then
  		return '85th Percentile';
  	end if;
  else
  	return ' '||to_char(:cal_date);
  end if;		  		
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
      <![CDATA[function QueueFormula return Number is
begin
  if :congt_status=0 then
  	return 0;
  else
  	return abs(:q_end_point-:dn_point);
  end if;
end;]]>
      </textSource>
    </function>
    <function name="cf_1formula" returnType="character">
      <textSource>
      <![CDATA[function CF_1Formula return char is
begin		
  	return ('Interval:'||to_char(:interval)||' mins');
end;]]>
      </textSource>
    </function>
    <function name="cf_1formula0018" returnType="character">
      <textSource>
      <![CDATA[function CF_1FORMULA0018 return char is
begin
  return 'Detector Location: '||:equipid;
end;]]>
      </textSource>
    </function>
    <function name="title_rangeformula" returnType="character">
      <textSource>
      <![CDATA[function TITLE_RANGEFormula return char is
begin
  return 'Start Date: '||to_char(:startdate,'DD/MM/YYYY');
end;]]>
      </textSource>
    </function>
    <function name="title_timeformula" returnType="character">
      <textSource>
      <![CDATA[function TITLE_TIMEFormula return char is
begin
  return 'Start Time: '||substr(:starttime,1,2)||':'||substr(:starttime,3,4);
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
    <function name="title_endtimeformula" returnType="character">
      <textSource>
      <![CDATA[function TITLE_ENDTIMEFormula return Char is
begin
  return 'End Time: '||substr(:endtime,1,2)||':'||substr(:endtime,3,4);
end;]]>
      </textSource>
    </function>
  </programUnits>
  <reportPrivate defaultReportType="matrixBreak" versionFlags2="0"
   templateName="" sectionTitle="EMAS Arterial Speed Report"/>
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
<h3><center>EMAS Arterial Speed Report</center></h3>
<table summary="EMAS Arterial Speed Report">
<tr>
 <td>  <b><rw:field id="F_TITLE_SRANGE" src="TITLE_STARTDATE" nullValue="&nbsp;"> F_TITLE_STARTDATE </rw:field></b></td>
 <td>  <b><rw:field id="F_TITLE_ERANGE" src="TITLE_ENDDATE" nullValue="&nbsp;"> F_TITLE_ENDDATE </rw:field></b></td>
</tr>
<tr>
 <td>  <b><rw:field id="F_TITLE_STIME" src="TITLE_STARTTIME" nullValue="&nbsp;"> F_TITLE_STARTTIME </rw:field><b></td>
 <td>  <b><rw:field id="F_TITLE_ETIME" src="TITLE_ENDTIME" nullValue="&nbsp;"> F_TITLE_ENDTIME </rw:field><b></td>
</tr>
<tr>
 <td>  <b><rw:field id="F_TITLE_INTERVAL" src="TITLE_INTERVAL" nullValue="&nbsp;"> F_TITLE_INTERVAL </rw:field></b></td>
</tr>
<tr>
 <td>  <b><rw:field id="F_TITLE_DET" src="TITLE_DET" nullValue="&nbsp;"> F_TITLE_DET </rw:field></b></td>
</tr>
</table>
<!-- Data Area Generated by Reports Developer -->
<rw:dataArea id="MG3GRPFR87">
<rw:foreach id="RG3871" src="G_3">
<!-- Start GetGroupHeader/n --> 
<table border="1">
 <caption>Lane <rw:field id="F_LANE" src="LANE" breakLevel="RG3871" breakValue="&nbsp;"> F_LANE </rw:field><br>
 </caption>
<!-- End GetGroupHeader/n --> <!-- Header -->
 <tr>
  <th <rw:id id="HCALDATE187" asArray="no"/>>  </th>
  <rw:foreach id="RG1871" src="G_1">
   <th <rw:headers id="HFCALDATE187" src="HCALDATE187"/>><rw:field id="FCALDATE187" src="CAL_DATE1" breakLevel="RG1871" breakValue="&nbsp;"> F_CAL_DATE1 </rw:field></th>
  </rw:foreach>
 </tr>
 <tr>
  <th <rw:id id="HBCALTIME87" asArray="no"/>> Time (hrs) </th>
  <rw:foreach id="RG1872" src="G_1">
   <th <rw:id id="HVAL87" asArray="no"/>>  </th>
  </rw:foreach>
 </tr>
 <!-- Body -->
 <rw:foreach id="RG2873" src="G_2">
  <tr>
   <th <rw:id id="HFCALTIME87" breakLevel="RG2873" asArray="yes"/>><rw:field id="FCALTIME87" src="CAL_TIME" breakLevel="RG2873" breakValue="&nbsp;"> F_CAL_TIME </rw:field></th>
   <rw:foreach id="RG1874" src="G_1">
    <td valign="top">
     <table border="1">
      <rw:foreach id="RGUSERNAME1874" src="G_USERNAME1">
       <tr>
        <td <rw:headers id="HFVAL87" src="HVAL87"/>><rw:field id="FVAL87" src="VAL" nullValue="&nbsp;"> F_VAL </rw:field></td>
       </tr>
      </rw:foreach>
     </table>
    </td>
   </rw:foreach>
  </tr>
 </rw:foreach>
 <tr>
  <td> &nbsp; </td>
  <rw:foreach id="RG1875" src="G_1">
   <td> &nbsp; </td>
  </rw:foreach>
 </tr>
</table>
</rw:foreach>
</rw:dataArea> <!-- id="MG3GRPFR87" -->
<!-- End of Data Area Generated by Reports Developer -->
<!-- Data Area Generated by Reports Developer -->
<br /><br />
<% if(request.getParameter("type").equals("ONE")){%>
<rw:dataArea id="MG8GRPFR87">
<table border="1">
<caption> <b>Summary<b> </caption>
 <!-- Header -->
 <tr>
  <th <rw:id id="HBLANE187" asArray="no"/>> Lane </th>
  <rw:foreach id="RG5871" src="G_5">
   <th <rw:headers id="HFLANE187" src="HBLANE187"/>><rw:field id="FLANE187" src="LANE1" breakLevel="RG5871" breakValue="&nbsp;"> F_LANE1 </rw:field></th>
  </rw:foreach>
 </tr>
 <tr>
  <th <rw:id id="HBCALTIME187" asArray="no"/>> Time (hrs) </th>
  <rw:foreach id="RG5872" src="G_5">
   <th <rw:id id="HVAL187" asArray="no"/>>  </th>
  </rw:foreach>
 </tr>
 <!-- Body -->
 <rw:foreach id="RG6873" src="G_6">
  <tr>
   <th <rw:id id="HFCALTIME187" breakLevel="RG6873" asArray="yes"/>><rw:field id="FCALTIME187" src="CAL_TIME1" breakLevel="RG6873" breakValue="&nbsp;"> F_CAL_TIME1 </rw:field></th>
   <rw:foreach id="RG5874" src="G_5">
    <td valign="top">
     <table border="1">
      <rw:foreach id="RGUSERNAME2874" src="G_USERNAME2">
       <tr>
        <td style="{mso-number-format:"0\.00_ ";}"<rw:headers id="HFVAL187" src="HVAL187"/>><rw:field id="FVAL187" src="VAL1" nullValue="&nbsp;"> F_VAL1 </rw:field></td>
       </tr>
      </rw:foreach>
     </table>
    </td>
   </rw:foreach>
  </tr>
 </rw:foreach>
 <tr>
  <td> &nbsp; </td>
  <rw:foreach id="RG5875" src="G_5">
   <td> &nbsp; </td>
  </rw:foreach>
 </tr>
</table>
</rw:dataArea> <!-- id="MG8GRPFR87" -->
<%}%>
<!-- End of Data Area Generated by Reports Developer -->
<!-- Data Area Generated by Reports Developer -->
<br /><br />
<% if(request.getParameter("showir").equals("1")){%>
<rw:dataArea id="MGDISPLAYCOL1GRPFR87">
<table summary="EMAS Arterial Speed Report" border="1">
<caption> <b>IR Summary<b> </caption>
 <!-- Header -->
 <thead>
  <tr>
   <th align="center"<rw:id id="HBDISPLAYCOL187" asArray="no"/>> Date </th>
   <th align="center"<rw:id id="HBDISPLAYCOL287" asArray="no"/>> Start Time </th>
   <th align="center"<rw:id id="HBDISPLAYCOL387" asArray="no"/>> End Time </th>
   <th align="center"<rw:id id="HBIRID87" asArray="no"/>> IR ID </th>
   <th align="center"<rw:id id="HBIRTYPE87" asArray="no"/>> Type </th>
   <th align="center"<rw:id id="HBUPPOINT87" asArray="no"/>> Start Point </th>
   <th align="center"<rw:id id="HBDNPOINT87" asArray="no"/>> End Point </th>
   <th align="center"<rw:id id="HBQueue87" asArray="no"/>> Queue Length </th>
  </tr>
 </thead>
 <!-- Body -->
 <tbody>
  <rw:foreach id="RGDISPLAYCOL1871" src="G_DISPLAY_COL1">
   <tr>
    <td align="center" <rw:headers id="HFDISPLAYCOL187" src="HBDISPLAYCOL187"/>><rw:field id="FDISPLAYCOL187" src="DISPLAY_COL1" nullValue="&nbsp;"> F_DISPLAY_COL1 </rw:field></td>
    <td align="center"<rw:headers id="HFDISPLAYCOL287" src="HBDISPLAYCOL287"/>><rw:field id="FDISPLAYCOL287" src="DISPLAY_COL2" nullValue="&nbsp;"> F_DISPLAY_COL2 </rw:field></td>
    <td align="center"<rw:headers id="HFDISPLAYCOL387" src="HBDISPLAYCOL387"/>><rw:field id="FDISPLAYCOL387" src="DISPLAY_COL3" nullValue="&nbsp;"> F_DISPLAY_COL3 </rw:field></td>
    <td align="center"<rw:headers id="HFIRID87" src="HBIRID87"/>><rw:field id="FIRID87" src="IR_ID" nullValue="&nbsp;"> F_IR_ID </rw:field></td>
    <td align="center"<rw:headers id="HFIRTYPE87" src="HBIRTYPE87"/>><rw:field id="FIRTYPE87" src="IR_TYPE" nullValue="&nbsp;"> F_IR_TYPE </rw:field></td>
    <td align="center"<rw:headers id="HFUPPOINT87" src="HBUPPOINT87"/>><rw:field id="FUPPOINT87" src="UP_POINT" nullValue="&nbsp;"> F_UP_POINT </rw:field></td>
    <td align="center"<rw:headers id="HFDNPOINT87" src="HBDNPOINT87"/>><rw:field id="FDNPOINT87" src="DN_POINT" nullValue="&nbsp;"> F_DN_POINT </rw:field></td>
    <td align="center"<rw:headers id="HFQueue87" src="HBQueue87"/>><rw:field id="FQueue87" src="Queue" nullValue="&nbsp;"> F_Queue </rw:field></td>
   </tr>
  </rw:foreach>
 </tbody>
 <tr>
 </tr>
</table>
</rw:dataArea> <!-- id="MGDISPLAYCOL1GRPFR87" -->
<%}%>
<!-- End of Data Area Generated by Reports Developer -->
</body>
</html>

<!--
</rw:report> 
-->
