<%@ taglib uri="/WEB-INF/lib/reports_tld.jar" prefix="rw" %>
<%@ page language="java" import="java.io.*" errorPage="/rwerror.jsp" session="false" %>
<%@ page contentType="application/vnd.ms-excel" %>
<rw:report id="report">
<rw:objects id="objects">
<?xml version="1.0" encoding="WINDOWS-1252" ?>
<report name="EA_Counting_Station" DTDVersion="9.0.2.0.10"
 beforeReportTrigger="beforereport">
  <xmlSettings xmlTag="EA_COUNTING_STATION" xmlPrologType="text">
  <![CDATA[<?xml version="1.0" encoding="&Encoding"?>]]>
  </xmlSettings>
  <data>
    <userParameter name="P_SDATE" datatype="date" precision="10"
     initialValue="29/11/2010" inputMask="DD/MM/RRRR" defaultWidth="0"
     defaultHeight="0"/>
    <userParameter name="P_EQUIP_ID" datatype="character" width="40"
     precision="10" initialValue="test01" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_SROAD_ID" datatype="character" width="250"
     initialValue="Keppel/Westcoast Highway" defaultWidth="0"
     defaultHeight="0"/>
    <userParameter name="P_EDATE" datatype="date" precision="10"
     initialValue="30/11/2010" inputMask="DD/MM/RRRR" defaultWidth="0"
     defaultHeight="0"/>
    <userParameter name="P_INTERVAL" datatype="number" precision="10"
     initialValue="60" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_FROM_HR" datatype="number" precision="10"
     initialValue="1" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_FROM_MI" datatype="number" precision="10"
     initialValue="0" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_TO_HR" datatype="number" precision="10"
     initialValue="20" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_TO_MI" datatype="number" precision="10"
     initialValue="0" defaultWidth="0" defaultHeight="0"/>
    <dataSource name="Q_1">
      <select>
      <![CDATA[SELECT  
START_TIME, END_TIME, trunc(END_TIME) AS DT, LANE, 
FLOW1 Motorcycle, FLOW2 CarTaxi, FLOW3 LVP, FLOW4 HGV, FLOW5 VeryHGV, 
TOT_VOL, AVG_SPEED, AVG_OCC, AVG_HEADWAY 
FROM EA_COUNT_STN  
order by start_time ]]>
      </select>
      <displayInfo x="0.91663" y="0.06262" width="0.69995" height="0.19995"/>
      <group name="G_4">
        <displayInfo x="0.34143" y="0.61877" width="2.19214" height="1.62695"
        />
        <dataItem name="LANE" oracleDatatype="number" columnOrder="23"
         width="22" defaultWidth="100000" defaultHeight="10000"
         columnFlags="33" defaultLabel="Lane">
          <dataDescriptor expression="LANE" descriptiveExpression="LANE"
           order="4" oracleDatatype="number" width="22" precision="1"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <summary name="AvgLVPPerLANE" source="LVP" function="average"
         width="22" precision="9" scale="2" reset="G_4" compute="report"
         defaultWidth="110000" defaultHeight="10000" columnFlags="552"
         defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumMotorcyclePerLANE" source="Motorcycle"
         function="sum" width="22" precision="9" scale="2" reset="G_4"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="552" defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumTOT_VOLPerLANE" source="TOT_VOL" function="sum"
         width="22" precision="9" scale="2" reset="G_4" compute="report"
         defaultWidth="110000" defaultHeight="10000" columnFlags="552"
         defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgHGVPerLANE" source="HGV" function="average"
         width="22" precision="9" scale="2" reset="G_4" compute="report"
         defaultWidth="110000" defaultHeight="10000" columnFlags="552"
         defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumCarTaxiPerLANE" source="CarTaxi" function="sum"
         width="22" precision="9" scale="2" reset="G_4" compute="report"
         defaultWidth="110000" defaultHeight="10000" columnFlags="552"
         defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumAVG_SPEEDPerLANE" source="AVG_SPEED" function="sum"
         width="22" precision="9" scale="2" reset="G_4" compute="report"
         defaultWidth="110000" defaultHeight="10000" columnFlags="552"
         defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgVeryHGVPerLANE" source="VeryHGV" function="average"
         width="22" precision="9" scale="2" reset="G_4" compute="report"
         defaultWidth="110000" defaultHeight="10000" columnFlags="552"
         defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumLVPPerLANE" source="LVP" function="sum" width="22"
         precision="9" scale="2" reset="G_4" compute="report"
         defaultWidth="110000" defaultHeight="10000" columnFlags="552"
         defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumAVG_OCCPerLANE" source="AVG_OCC" function="sum"
         width="22" precision="9" scale="2" reset="G_4" compute="report"
         defaultWidth="110000" defaultHeight="10000" columnFlags="552"
         defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgTOT_VOLPerLANE" source="TOT_VOL" function="average"
         width="22" precision="9" scale="2" reset="G_4" compute="report"
         defaultWidth="110000" defaultHeight="10000" columnFlags="552"
         defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumHGVPerLANE" source="HGV" function="sum" width="22"
         precision="9" scale="2" reset="G_4" compute="report"
         defaultWidth="110000" defaultHeight="10000" columnFlags="552"
         defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumAVG_HEADWAYPerLANE" source="AVG_HEADWAY"
         function="sum" width="22" precision="9" scale="2" reset="G_4"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="552" defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgAVG_SPEEDPerLANE" source="AVG_SPEED"
         function="average" width="22" precision="9" scale="2" reset="G_4"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="552" defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumVeryHGVPerLANE" source="VeryHGV" function="sum"
         width="22" precision="9" scale="2" reset="G_4" compute="report"
         defaultWidth="110000" defaultHeight="10000" columnFlags="552"
         defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgMotorcyclePerLANE" source="Motorcycle"
         function="average" width="22" precision="9" scale="2" reset="G_4"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="552" defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgAVG_OCCPerLANE" source="AVG_OCC" function="average"
         width="22" precision="9" scale="2" reset="G_4" compute="report"
         defaultWidth="110000" defaultHeight="10000" columnFlags="552"
         defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgCarTaxiPerLANE" source="CarTaxi" function="average"
         width="22" precision="9" scale="2" reset="G_4" compute="report"
         defaultWidth="110000" defaultHeight="10000" columnFlags="552"
         defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgAVG_HEADWAYPerLANE" source="AVG_HEADWAY"
         function="average" width="22" precision="9" scale="2" reset="G_4"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="552" defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
      </group>
      <group name="G_3">
        <displayInfo x="0.40405" y="2.59973" width="2.04626" height="1.62695"
        />
        <dataItem name="DT" datatype="date" oracleDatatype="date"
         columnOrder="22" width="9" defaultWidth="90000" defaultHeight="10000"
         columnFlags="33" defaultLabel="Dt">
          <dataDescriptor expression="trunc ( END_TIME )"
           descriptiveExpression="DT" order="3" oracleDatatype="date"
           width="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <summary name="AvgLVPPerDT" source="LVP" function="average" width="22"
         precision="9" scale="2" reset="G_3" compute="report"
         defaultWidth="110000" defaultHeight="10000" columnFlags="552"
         defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumMotorcyclePerDT" source="Motorcycle" function="sum"
         width="22" precision="9" scale="2" reset="G_3" compute="report"
         defaultWidth="110000" defaultHeight="10000" columnFlags="552"
         defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumTOT_VOLPerDT" source="TOT_VOL" function="sum"
         width="22" precision="9" scale="2" reset="G_3" compute="report"
         defaultWidth="110000" defaultHeight="10000" columnFlags="552"
         defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgHGVPerDT" source="HGV" function="average" width="22"
         precision="9" scale="2" reset="G_3" compute="report"
         defaultWidth="110000" defaultHeight="10000" columnFlags="552"
         defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumCarTaxiPerDT" source="CarTaxi" function="sum"
         width="22" precision="9" scale="2" reset="G_3" compute="report"
         defaultWidth="110000" defaultHeight="10000" columnFlags="552"
         defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumAVG_SPEEDPerDT" source="AVG_SPEED" function="sum"
         width="22" precision="9" scale="2" reset="G_3" compute="report"
         defaultWidth="110000" defaultHeight="10000" columnFlags="552"
         defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgVeryHGVPerDT" source="VeryHGV" function="average"
         width="22" precision="9" scale="2" reset="G_3" compute="report"
         defaultWidth="110000" defaultHeight="10000" columnFlags="552"
         defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumLVPPerDT" source="LVP" function="sum" width="22"
         precision="9" scale="2" reset="G_3" compute="report"
         defaultWidth="110000" defaultHeight="10000" columnFlags="552"
         defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumAVG_OCCPerDT" source="AVG_OCC" function="sum"
         width="22" precision="9" scale="2" reset="G_3" compute="report"
         defaultWidth="110000" defaultHeight="10000" columnFlags="552"
         defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgTOT_VOLPerDT" source="TOT_VOL" function="average"
         width="22" precision="9" scale="2" reset="G_3" compute="report"
         defaultWidth="110000" defaultHeight="10000" columnFlags="552"
         defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumHGVPerDT" source="HGV" function="sum" width="22"
         precision="9" scale="2" reset="G_3" compute="report"
         defaultWidth="110000" defaultHeight="10000" columnFlags="552"
         defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumAVG_HEADWAYPerDT" source="AVG_HEADWAY"
         function="sum" width="22" precision="9" scale="2" reset="G_3"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="552" defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgAVG_SPEEDPerDT" source="AVG_SPEED"
         function="average" width="22" precision="9" scale="2" reset="G_3"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="552" defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="SumVeryHGVPerDT" source="VeryHGV" function="sum"
         width="22" precision="9" scale="2" reset="G_3" compute="report"
         defaultWidth="110000" defaultHeight="10000" columnFlags="552"
         defaultLabel="Total:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgMotorcyclePerDT" source="Motorcycle"
         function="average" width="22" precision="9" scale="2" reset="G_3"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="552" defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgAVG_OCCPerDT" source="AVG_OCC" function="average"
         width="22" precision="9" scale="2" reset="G_3" compute="report"
         defaultWidth="110000" defaultHeight="10000" columnFlags="552"
         defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgCarTaxiPerDT" source="CarTaxi" function="average"
         width="22" precision="9" scale="2" reset="G_3" compute="report"
         defaultWidth="110000" defaultHeight="10000" columnFlags="552"
         defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
        <summary name="AvgAVG_HEADWAYPerDT" source="AVG_HEADWAY"
         function="average" width="22" precision="9" scale="2" reset="G_3"
         compute="report" defaultWidth="110000" defaultHeight="10000"
         columnFlags="552" defaultLabel="Average:">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </summary>
      </group>
      <group name="G_1">
        <displayInfo x="0.41431" y="4.50793" width="2.07520" height="0.94336"
        />
        <dataItem name="START_TIME" datatype="date" oracleDatatype="date"
         columnOrder="20" width="9" defaultWidth="90000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Start Time">
          <dataDescriptor expression="START_TIME"
           descriptiveExpression="START_TIME" order="1" oracleDatatype="date"
           width="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="END_TIME" datatype="date" oracleDatatype="date"
         columnOrder="21" width="9" defaultWidth="90000" defaultHeight="10000"
         columnFlags="1" defaultLabel="End Time">
          <dataDescriptor expression="END_TIME"
           descriptiveExpression="END_TIME" order="2" oracleDatatype="date"
           width="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="Motorcycle" oracleDatatype="number" columnOrder="24"
         width="22" defaultWidth="110000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Motorcycle">
          <dataDescriptor expression="FLOW1"
           descriptiveExpression="MOTORCYCLE" order="5"
           oracleDatatype="number" width="22" scale="2" precision="11"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CarTaxi" oracleDatatype="number" columnOrder="25"
         width="22" defaultWidth="110000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Cartaxi">
          <dataDescriptor expression="FLOW2" descriptiveExpression="CARTAXI"
           order="6" oracleDatatype="number" width="22" scale="2"
           precision="11"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="LVP" oracleDatatype="number" columnOrder="26"
         width="22" defaultWidth="110000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Lvp">
          <dataDescriptor expression="FLOW3" descriptiveExpression="LVP"
           order="7" oracleDatatype="number" width="22" scale="2"
           precision="11"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="HGV" oracleDatatype="number" columnOrder="27"
         width="22" defaultWidth="110000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Hgv">
          <dataDescriptor expression="FLOW4" descriptiveExpression="HGV"
           order="8" oracleDatatype="number" width="22" scale="2"
           precision="11"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="VeryHGV" oracleDatatype="number" columnOrder="28"
         width="22" defaultWidth="110000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Veryhgv">
          <dataDescriptor expression="FLOW5" descriptiveExpression="VERYHGV"
           order="9" oracleDatatype="number" width="22" scale="2"
           precision="11"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="TOT_VOL" oracleDatatype="number" columnOrder="29"
         width="22" defaultWidth="110000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Tot Vol">
          <dataDescriptor expression="TOT_VOL" descriptiveExpression="TOT_VOL"
           order="10" oracleDatatype="number" width="22" scale="2"
           precision="11"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="AVG_SPEED" oracleDatatype="number" columnOrder="30"
         width="22" defaultWidth="110000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Avg Speed">
          <dataDescriptor expression="AVG_SPEED"
           descriptiveExpression="AVG_SPEED" order="11"
           oracleDatatype="number" width="22" scale="2" precision="11"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="AVG_OCC" oracleDatatype="number" columnOrder="31"
         width="22" defaultWidth="110000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Avg Occ">
          <dataDescriptor expression="AVG_OCC" descriptiveExpression="AVG_OCC"
           order="12" oracleDatatype="number" width="22" scale="2"
           precision="11"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="AVG_HEADWAY" oracleDatatype="number" columnOrder="32"
         width="22" defaultWidth="110000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Avg Headway">
          <dataDescriptor expression="AVG_HEADWAY"
           descriptiveExpression="AVG_HEADWAY" order="13"
           oracleDatatype="number" width="22" scale="2" precision="11"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <formula name="CEND_TIME" source="cend_timeformula"
         datatype="character" width="20" precision="10" defaultWidth="0"
         defaultHeight="0" columnFlags="16" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
      </group>
    </dataSource>
	<formula name="CF_locdesc" source="cf_locdescformula" datatype="character"
     width="200" precision="10" defaultWidth="0" defaultHeight="0"
     columnFlags="16" breakOrder="none">
      <displayInfo x="2.41663" y="0.42712" width="0.79993" height="0.19995"/>
    </formula>
    <summary name="AvgLVPPerReport" source="LVP" function="average" width="22"
     precision="9" scale="2" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Average:">
      <displayInfo x="3.10425" y="1.02283" width="1.30200" height="0.19995"/>
    </summary>
    <summary name="SumMotorcyclePerReport" source="Motorcycle" function="sum"
     width="22" precision="9" scale="2" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Total:">
      <displayInfo x="3.14575" y="0.41675" width="1.32227" height="0.19995"/>
    </summary>
    <summary name="AvgAVG_SPEEDPerReport" source="AVG_SPEED"
     function="average" width="22" precision="9" scale="2" reset="report"
     compute="report" defaultWidth="110000" defaultHeight="10000"
     columnFlags="552" defaultLabel="Average:">
      <displayInfo x="3.18933" y="1.30408" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="SumTOT_VOLPerReport" source="TOT_VOL" function="sum"
     width="22" precision="9" scale="2" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Total:">
      <displayInfo x="3.19922" y="0.64587" width="1.26965" height="0.19995"/>
    </summary>
    <formula name="CF_SDATE" source="cf_dateformula" datatype="character"
     width="20" precision="10" defaultWidth="0" defaultHeight="0"
     columnFlags="16" breakOrder="none">
      <displayInfo x="3.81250" y="0.12500" width="0.79993" height="0.19995"/>
    </formula>
    <summary name="AvgHGVPerReport" source="HGV" function="average" width="22"
     precision="9" scale="2" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Average:">
      <displayInfo x="4.44592" y="1.02283" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="SumCarTaxiPerReport" source="CarTaxi" function="sum"
     width="22" precision="9" scale="2" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Total:">
      <displayInfo x="4.50977" y="0.40625" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="SumAVG_HEADWAYPerReport" source="AVG_HEADWAY"
     function="sum" width="22" precision="9" scale="2" reset="report"
     compute="report" defaultWidth="110000" defaultHeight="10000"
     columnFlags="552" defaultLabel="Total:">
      <displayInfo x="4.51550" y="0.63538" width="0.79993" height="0.19995"/>
    </summary>
    <formula name="CF_EDATE" source="cf_edateformula" datatype="character"
     width="20" precision="10" defaultWidth="0" defaultHeight="0"
     columnFlags="16" breakOrder="none">
      <displayInfo x="4.64587" y="0.12500" width="0.79993" height="0.19995"/>
    </formula>
    <summary name="AvgAVG_OCCPerReport" source="AVG_OCC" function="average"
     width="22" precision="9" scale="2" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Average:">
      <displayInfo x="5.31213" y="1.02283" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="SumLVPPerReport" source="LVP" function="sum" width="22"
     precision="9" scale="2" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Total:">
      <displayInfo x="5.32007" y="0.40625" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="SumAVG_OCCPerReport" source="AVG_OCC" function="sum"
     width="22" precision="9" scale="2" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Total:">
      <displayInfo x="5.37183" y="0.64600" width="0.79993" height="0.19995"/>
    </summary>
    <formula name="CF_STIME" source="cf_stimeformula" datatype="character"
     width="20" precision="10" defaultWidth="0" defaultHeight="0"
     columnFlags="16" breakOrder="none">
      <displayInfo x="5.46875" y="0.13550" width="0.79993" height="0.19995"/>
    </formula>
    <summary name="AvgTOT_VOLPerReport" source="TOT_VOL" function="average"
     width="22" precision="9" scale="2" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Average:">
      <displayInfo x="6.15625" y="1.00195" width="1.15625" height="0.19995"/>
    </summary>
    <summary name="SumHGVPerReport" source="HGV" function="sum" width="22"
     precision="9" scale="2" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Total:">
      <displayInfo x="6.18250" y="0.40625" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="SumAVG_SPEEDPerReport" source="AVG_SPEED" function="sum"
     width="22" precision="9" scale="2" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Total:">
      <displayInfo x="6.20715" y="0.63550" width="0.79993" height="0.19995"/>
    </summary>
    <formula name="CF_ETIME" source="cf_etimeformula" datatype="character"
     width="20" precision="10" defaultWidth="0" defaultHeight="0"
     columnFlags="16" breakOrder="none">
      <displayInfo x="6.27075" y="0.14587" width="0.79993" height="0.19995"/>
    </formula>
    <summary name="AvgMotorcyclePerReport" source="Motorcycle"
     function="average" width="22" precision="9" scale="2" reset="report"
     compute="report" defaultWidth="110000" defaultHeight="10000"
     columnFlags="552" defaultLabel="Average:">
      <displayInfo x="7.03406" y="0.64587" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="SumVeryHGVPerReport" source="VeryHGV" function="sum"
     width="22" precision="9" scale="2" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Total:">
      <displayInfo x="7.03455" y="0.41675" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="AvgVeryHGVPerReport" source="VeryHGV" function="average"
     width="22" precision="9" scale="2" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Average:">
      <displayInfo x="7.32910" y="1.01245" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="AvgCarTaxiPerReport" source="CarTaxi" function="average"
     width="22" precision="9" scale="2" reset="report" compute="report"
     defaultWidth="110000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Average:">
      <displayInfo x="7.85486" y="0.63550" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="AvgAVG_HEADWAYPerReport" source="AVG_HEADWAY"
     function="average" width="22" precision="9" scale="2" reset="report"
     compute="report" defaultWidth="110000" defaultHeight="10000"
     columnFlags="552" defaultLabel="Average:">
      <displayInfo x="8.17468" y="1.03320" width="0.79993" height="0.19995"/>
    </summary>
  </data>
  <programUnits>
    <function name="beforereport">
      <textSource>
      <![CDATA[function BeforeReport return boolean is
begin
   SP_EA_COUNT_STN(:P_EQUIP_ID,:P_SDATE,:P_EDATE,:P_INTERVAL,:P_FROM_HR,:P_FROM_MI,:P_TO_HR,:P_TO_MI);
  return (TRUE);
end;]]>
      </textSource>
    </function>
    <function name="cf_dateformula" returnType="character">
      <textSource>
      <![CDATA[function CF_DATEFormula return Char is
begin
  return to_char(:p_sdate,'dd/mm/yyyy');
end;]]>
      </textSource>
    </function>
    <function name="cf_edateformula" returnType="character">
      <textSource>
      <![CDATA[function CF_EDATEFormula return Char is
begin
  return to_char(:p_edate,'dd/mm/yyyy');
end;]]>
      </textSource>
    </function>
    <function name="cf_stimeformula" returnType="character">
      <textSource>
      <![CDATA[function CF_STIMEFormula return char is
begin
  RETURN to_char(:p_sdate+((:p_from_hr*60)/1440)+(:p_from_mi/1440),'hh24:mi');
end;]]>
      </textSource>
    </function>
    <function name="cf_etimeformula" returnType="character">
      <textSource>
      <![CDATA[function CF_ETIMEFormula return char is
begin
  RETURN to_char(:p_sdate+((:p_to_hr*60)/1440)+(:p_to_mi/1440),'hh24:mi');
end;]]>
      </textSource>
    </function>
    <function name="cend_timeformula" returnType="character">
      <textSource>
      <![CDATA[function CEND_TIMEFormula return CHAR is
begin
  RETURN (TO_CHAR(:END_TIME,'DD/MM/YYYY HH24:MI'));
end;]]>
      </textSource>
    </function>
    <function name="cf_locdescformula" returnType="character">
      <textSource>
      <![CDATA[function CF_locdescFormula return Char is 
l_desc char(200);
begin
   --select loc_desc into l_desc from gis_ea_fels_attr where eqt_id = :P_EQUIP_ID;
   select max(location_description) into l_desc from eac_equipment where eqpt_code = :P_EQUIP_ID;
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
	mso-protection:unlocked visible;
}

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
	font-family:Arial, sans-serif;
	font-weight:700;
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
 <col width=64 style='width:48pt'>
 <col width=130 style='mso-width-source:userset;mso-width-alt:4754;width:98pt'>
 <col width=100 style='mso-width-source:userset;mso-width-alt:3657;width:75pt'>
 <col width=95 style='mso-width-source:userset;mso-width-alt:3474;width:71pt'>
 <col width=64 span=3 style='width:48pt'>
 <col width=111 style='mso-width-source:userset;mso-width-alt:4059;width:83pt'>

<!-- TITLE -->

 <tr height=36 style='mso-height-source:userset;height:27.0pt'>
  <td height=36 width=64 style='height:27.0pt;width:48pt'></td>
  <td colspan=12 class=xl31 width=628 style='width:471pt'>EMAS Arterial Counting Station
  Information</td>
 </tr>

 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=13 style='height:12.75pt;mso-ignore:colspan'></td>
 </tr>
</table>
<table>
 <tr height=17 style='height:12.75pt'>
  <td  style='height:12.75pt'></td>
  <td  class=xl24>Camera ID</td>
  <td ><rw:field id="P_EQUIP_ID" src="P_EQUIP_ID"> &Field </rw:field></td>
 </tr>
</table>
<table>
 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td  class=xl24>Road Name</td>
  <td ><rw:field id="p_locdesc" src="CF_locdesc"> &Field </rw:field></td>
 </tr>
</table>
<table>
 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td  class=xl24>From Date</td>
  <td ><rw:field id="sdate" src="CF_SDATE"> &Field </rw:field></td>
  <td  class=xl24>To Date</td>
  <td ><rw:field id="edate" src="CF_EDATE"> &Field </rw:field></td>
 </tr>
</table>
<table>
 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td  class=xl24>From Time</td>
  <td ><rw:field id="stime" src="CF_STIME"> &Field </rw:field></td>
  <td  class=xl24>To Time</td>
  <td ><rw:field id="etime" src="CF_ETIME"> &Field </rw:field></td>
 </tr>
</table>
<table>
 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td  class=xl24>Data Source</td>
  <td ><span style='mso-spacerun:yes'></span>EMAS ARTERIAL</td>
  <td class=xl24>Interval</td>
  <td><rw:field id="P_INTERVAL" src="P_INTERVAL"> &Field </rw:field>&nbsp;mins</td>
 </tr>
 </table>

 <table>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=13 style='height:12.75pt;mso-ignore:colspan'></td>
 </tr>
 </table>
 
<table x:str border=0 cellpadding=0 cellspacing=0 width=692 style='border-collapse:
 collapse;table-layout:auto;width:519pt'>
 <col width=64 style='width:48pt'>
 <col width=130 style='mso-width-source:userset;mso-width-alt:4754;width:98pt'>
 <col width=100 style='mso-width-source:userset;mso-width-alt:3657;width:75pt'>
 <col width=95 style='mso-width-source:userset;mso-width-alt:3474;width:71pt'>
 <col width=64 span=3 style='width:48pt'>
 <col width=111 style='mso-width-source:userset;mso-width-alt:4059;width:83pt'>
 
 <tr height=33 style='mso-height-source:userset;height:24.75pt'>
  <td height=33 style='height:24.75pt'></td>
  <td class=xl25 width=100 style='border-bottom:.5pt solid black;
  width:98pt'>Lane ID</td>
  <td class=xl25 width=195 style='border-bottom:.5pt solid black;
  width:75pt'>Detection Time </td>
  <!-- <td class=xl32 width=95 style='border-bottom:.5pt solid black;width:71pt'></td> -->
  <td class=xl25 width=64 style='width:48pt'>Motorcycle</td>
  <td class=xl25 width=64 style='width:48pt'>&nbsp;Car/Taxi&nbsp;</td>
  <td class=xl25 width=64 style='width:48pt'>Lorry/ Van/ Pickup</td>
  <td class=xl25 width=64 style='width:83pt'>Bus/ HGV</td>
  <td class=xl25 width=64 style='width:83pt'>Very HGV</td>
  <td class=xl25 width=64 style='width:48pt'>Total Volume</td>
  <td class=xl25 width=64 style='width:83pt'>Average Speed</td>
  <td class=xl25 width=64 style='width:83pt'>Average Occupancy</td>
  <td class=xl25 width=64 style='width:83pt'>Average Headway</td>
 </tr>

<rw:foreach id="foreach2" src="G_4"> <!-- LANE -->

<rw:foreach id="foreach" src="G_3">  <!-- DATE -->

<rw:foreach id="foreach3" src="G_1">  <!-- TIME -->

 <tr height=19 style='mso-height-source:userset;height:14.25pt'>
  <td height=19 style='height:14.25pt'></td> 
  <td class=xl32><rw:field id="LANE" src="LANE"> &Field </rw:field>&nbsp;</td>
  <td class=xl27><rw:field id="CEND_TIME" src="CEND_TIME"> &Field </rw:field>&nbsp;</td>
<!--  <td class=xl28><rw:field id="time" src="time"> &Field </rw:field>&nbsp;</td>  -->
  <td class=xl27 x:num><rw:field id="Motorcycle" src="Motorcycle"> &Field </rw:field></td>
  <td class=xl27 x:num><rw:field id="CarTaxi" src="CarTaxi"> &Field </rw:field></td>
  <td class=xl27 x:num><rw:field id="LVP" src="LVP"> &Field </rw:field></td>
  <td class=xl27 x:num><rw:field id="HGV" src="HGV"> &Field </rw:field></td>
  <td class=xl27 x:num><rw:field id="VeryHGV" src="VeryHGV"> &Field </rw:field></td>
  <td class=xl27 x:num><rw:field id="TOT_VOL" src="TOT_VOL"> &Field </rw:field></td>
  <td class=x440 x:num><rw:field id="AVG_SPEED" src="AVG_SPEED"> &Field </rw:field></td>
  <td class=x440 x:num><rw:field id="AVG_OCC" src="AVG_OCC"> &Field </rw:field></td>
  <td class=x440 x:num><rw:field id="AVG_HEADWAY" src="AVG_HEADWAY"> &Field </rw:field></td>
 </tr>

</rw:foreach>

 <tr height=34 style='height:25.5pt'>
  <td height=34 style='height:25.5pt'></td>
  <td class=xl35 style='border-right:.5pt solid black'>&nbsp;</td>
  <td class=xl29>Daily Total Volume</td>
  <td class=xl27 x:num><rw:field id="SumMotorcyclePerDT" src="SumMotorcyclePerDT"> &Field </rw:field></td>
  <td class=xl27 x:num><rw:field id="SumCarTaxiPerDT" src="SumCarTaxiPerDT"> &Field </rw:field></td>
  <td class=xl27 x:num><rw:field id="SumLVPPerDT" src="SumLVPPerDT"> &Field </rw:field></td>
  <td class=xl27 x:num><rw:field id="SumHGVPerDT" src="SumHGVPerDT"> &Field </rw:field></td>
  <td class=xl27 x:num><rw:field id="SumVeryHGVPerDT" src="SumVeryHGVPerDT"> &Field </rw:field></td>
  <td class=xl27 x:num><rw:field id="SumTOT_VOLPerDT" src="SumTOT_VOLPerDT"> &Field </rw:field></td>
  <td class=x440 x:num><rw:field id="SumAVG_SPEEDPerDT" src="SumAVG_SPEEDPerDT"> &Field </rw:field></td>
  <td class=x440 x:num><rw:field id="SumAVG_OCCPerDT" src="SumAVG_OCCPerDT"> &Field </rw:field></td>
  <td class=x440 x:num><rw:field id="SumAVG_HEADWAYPerDT" src="SumAVG_HEADWAYPerDT"> &Field </rw:field></td>
 </tr>

 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td colspan=11 class=xl35 style='border-right:.5pt solid black'>&nbsp;</td>
 </tr>

</rw:foreach>
</rw:foreach>

 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td colspan=11>&nbsp;</td>
 </tr>

<tr height=34 style='height:25.5pt'>
  <td height=34 style='height:25.5pt'></td>
  <td class=xl25>Date&nbsp;</td>
  <td class=xl25>Total Volume</td>
  <td class=xl25>Motorcycle&nbsp;</td>
  <td class=xl25>Car/ Taxi&nbsp;</td>
  <td class=xl25>Lorry/ Van/ Pickup&nbsp;</td>
  <td class=xl25>Bus/ HGV&nbsp;</td>
  <td class=xl25>Very HeavyGV</td>
  <td colspan=4>&nbsp;</td>
</tr>

<tr height=34 style='height:25.5pt'>
  <td height=34 style='height:25.5pt'></td>
  <td class=xl30><rw:field id="sdate1" src="CF_SDATE"> &Field </rw:field> - <rw:field id="edate1" src="CF_EDATE"> &Field </rw:field>&nbsp;</td>
  <td class=xl27 x:num><rw:field id="tottotal" src="SumTOT_VOLPerReport"> &Field </rw:field></td>
  <td class=xl27 x:num><rw:field id="totmotorcycle" src="SumMotorcyclePerReport"> &Field </rw:field> </td>
  <td class=xl27 x:num><rw:field id="totcartaxi" src="SumCarTaxiPerReport"> &Field </rw:field></td>
  <td class=xl27 x:num><rw:field id="totlvp" src="SumLVPPerReport"> &Field </rw:field></td>
  <td class=xl27 x:num><rw:field id="tothgv" src="SumHGVPerReport"> &Field </rw:field></td>
  <td class=xl27 x:num><rw:field id="totveryhgv" src="SumVeryHGVPerReport"> &Field </rw:field></td>
  <td colspan=4>&nbsp;</td>
 </tr>

 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td colspan=11>&nbsp;</td>
 </tr>

<tr height=34 style='height:25.5pt'>
  <td height=34 style='height:25.5pt'></td>
  <td class=xl25>Date&nbsp;</td>
  <td class=xl25>Average Daily Volume</td>
  <td class=xl25>Motorcycle&nbsp;</td>
  <td class=xl25>Car/ Taxi&nbsp;</td>
  <td class=xl25>Lorry/ Van/ Pickup&nbsp;</td>
  <td class=xl25>Bus/ HGV&nbsp;</td>
  <td class=xl25>Very HeavyGV</td>
  <td colspan=4>&nbsp;</td>
 </tr>

<tr height=34 style='height:25.5pt'>
  <td height=34 style='height:25.5pt'></td>
  <td class=xl30><rw:field id="sdate2" src="CF_SDATE"> &Field </rw:field> - <rw:field id="edate2" src="CF_EDATE"> &Field </rw:field>&nbsp;</td>
  <td class=x440 x:num><rw:field id="avgtotvol" src="AvgTOT_VOLPerReport"> &Field </rw:field></td>
  <td class=x440 x:num><rw:field id="avgmotorcycle" src="AvgMotorcyclePerReport"> &Field </rw:field> </td>
  <td class=x440 x:num><rw:field id="avgcartaxi" src="AvgCarTaxiPerReport"> &Field </rw:field></td>
  <td class=x440 x:num><rw:field id="avglvp" src="AvgLVPPerReport"> &Field </rw:field></td>
  <td class=x440 x:num><rw:field id="avghgv" src="AvgHGVPerReport"> &Field </rw:field></td>
  <td class=x440 x:num><rw:field id="avgveryhgv" src="AvgVeryHGVPerReport"> &Field </rw:field> </td>
  <td colspan=4>&nbsp;</td>
 </tr>

 <![if supportMisalignedColumns]>
 <tr height=0 style='display:none'>
  <td style='width:48pt'></td>
  <td width=100 style='width:98pt'></td>
  <td width=195 style='width:75pt'></td>
  <td width=64 style='width:71pt'></td>
  <td width=64 style='width:48pt'></td>
  <td width=64 style='width:48pt'></td>
  <td width=64 style='width:48pt'></td>
  <td width=64 style='width:83pt'></td>
  <td width=64 style='width:71pt'></td>
  <td width=64 style='width:48pt'></td>
  <td width=64 style='width:48pt'></td>
  <td width=64 style='width:48pt'></td>
 </tr>
 <![endif]>
</table>

</br> </br>
<table><tr><td></td></tr></table>

<table border=0 cellpadding=0 cellspacing=0 width=564 style='border-collapse:
 collapse;table-layout:auto;width:564pt'>

<tr>
<td height=36 width=64 style='height:27.0pt;width:48pt'></td>
<td width=100 class=xl26>class1:</td>
<td width=400 class=xl26 colspan=4>Value of flow of class 1 vehicles (Motorcycle), in vehicles/hour</td>
</tr>

<tr>
<td height=36 width=64 style='height:27.0pt;width:48pt'></td>
<td width=100 class=xl26>class2:</td>
<td width=400 class=xl26 colspan=4>Value of flow of class 2 vehicles (Car and Taxi), in vehicles/hour</td>
</tr>

<tr>
<td height=36 width=64 style='height:27.0pt;width:48pt'></td> 
<td width=100 class=xl26>class3:</td> 
<td width=400 class=xl26 colspan=4>Value of flow of class 3 vehicles (Lorry, Van, Pickup), in vehicles/hour</td>
</tr>

<tr>
<td height=36 width=64 style='height:27.0pt;width:48pt'></td>
<td width=100 class=xl26>class4:</td>
<td width=400 class=xl26 colspan=4>Value of flow of class 4 vehicles (Bus, Heavy Goods Vehicle), in vehicles/hour</td>
</tr>

<tr>
<td height=36 width=64 style='height:27.0pt;width:48pt'></td>
<td width=100 class=xl26>class5:</td>
<td width=400 class=xl26 colspan=4>Value of flow of class 5 vehicles (Very Heavy Goods Vehicle), in vehicles/hour</td>
</tr>
</table>

</body>

</html>

</rw:report>