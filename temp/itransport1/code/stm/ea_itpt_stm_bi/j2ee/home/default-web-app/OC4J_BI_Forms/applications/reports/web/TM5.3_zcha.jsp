<%@ taglib uri="/WEB-INF/lib/reports_tld.jar" prefix="rw" %>
<%@ page language="java" import="java.io.*" errorPage="/rwerror.jsp" session="false" %>

<%@ page contentType="application/vnd.ms-excel" %>

<rw:report id="report">
<rw:objects id="objects">
<?xml version="1.0" encoding="WINDOWS-1252" ?>
<report name="TM5.3_zcha" DTDVersion="9.0.2.0.0"
 beforeReportTrigger="beforereport">
  <xmlSettings xmlTag="TM5.3_ZCHA" xmlPrologType="text">
  <![CDATA[<?xml version="1.0" encoding="&Encoding"?>]]>
  </xmlSettings>
  <data>
    <userParameter name="P_SDATE" datatype="date" precision="10"
     initialValue="01/04/2004" inputMask="DD/MM/YYYY" defaultWidth="0"
     defaultHeight="0"/>
    <userParameter name="P_EDATE" datatype="date" precision="10"
     initialValue="30/04/2004" inputMask="DD/MM/YYYY" defaultWidth="0"
     defaultHeight="0"/>
    <userParameter name="P_configdate" datatype="date" precision="10"
     initialValue="16/09/2003 13:06:57" inputMask=" dd/mm/yyyy hh24:mi:ss "
     defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_ds2" datatype="character" precision="10"
     initialValue="EMAS" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_d_unwanted" datatype="character" width="100"
     precision="10" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_d_selected" datatype="character" width="4"
     precision="10" initialValue="1111" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_inv" datatype="number" width="2" precision="10"
     initialValue="30" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_stime1" datatype="character" width="5"
     precision="10" initialValue="07:00" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_etime1" datatype="character" width="5"
     precision="10" initialValue="12:00" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_stime2" datatype="character" width="5"
     precision="10" initialValue="07:00" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_etime2" datatype="character" width="5"
     precision="10" initialValue="13:00" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_ds1" datatype="character" precision="10"
     initialValue="EMAS" defaultWidth="0" defaultHeight="0"/>
    <dataSource name="Q_1">
      <select>
      <![CDATA[SELECT TM53.RATE1, TM53.PROS_RATE1, 
PROS_CHANGE1_TXT,
TM53.SPEED1, TM53.TIME_PERIOD
FROM TM53  where roadname = 'AYE' 
order by TM53.TIME_PERIOD]]>
      </select>
      <displayInfo x="0.59387" y="0.11450" width="0.69995" height="0.19995"/>
      <group name="G_aye">
        <displayInfo x="0.14587" y="0.78320" width="1.65967" height="2.13965"
        />
        <dataItem name="TIME_PERIOD" datatype="vchar2" columnOrder="26"
         width="15" defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="TM53.TIME_PERIOD"
           descriptiveExpression="TIME_PERIOD" order="5" width="15"/>
        </dataItem>
        <dataItem name="PROS_CHANGE1_TXT" datatype="vchar2" columnOrder="27"
         width="20" defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="PROS_CHANGE1_TXT"
           descriptiveExpression="PROS_CHANGE1_TXT" order="3" width="20"/>
        </dataItem>
        <dataItem name="RATE1" datatype="vchar2" columnOrder="23" width="50"
         defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="TM53.RATE1"
           descriptiveExpression="RATE1" order="1" width="50"/>
        </dataItem>
        <dataItem name="PROS_RATE1" oracleDatatype="number" columnOrder="24"
         width="22" defaultWidth="60000" defaultHeight="10000">
          <dataDescriptor expression="TM53.PROS_RATE1"
           descriptiveExpression="PROS_RATE1" order="2"
           oracleDatatype="number" width="22" scale="2" precision="4"/>
        </dataItem>
        <dataItem name="SPEED1" oracleDatatype="number" columnOrder="25"
         width="22" defaultWidth="60000" defaultHeight="10000">
          <dataDescriptor expression="TM53.SPEED1"
           descriptiveExpression="SPEED1" order="4" oracleDatatype="number"
           width="22" scale="1" precision="4"/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_2">
      <select>
      <![CDATA[SELECT TM53.SPEED1,TM53.SPEED2, 
TM53.SPEED3 AVG_SPEED,
TM53.RATE1, TM53.PROS_RATE1, 
PROS_CHANGE1_TXT,
TM53.RATE2, TM53.PROS_RATE2,
 PROS_CHANGE2_TXT,
TM53.TIME_PERIOD
FROM TM53  
where roadname = 'CTE' 
order by TM53.TIME_PERIOD]]>
      </select>
      <displayInfo x="2.21875" y="0.08337" width="0.69995" height="0.19995"/>
      <group name="G_CTE">
        <displayInfo x="1.89587" y="0.77271" width="1.69788" height="2.13965"
        />
        <dataItem name="TIME_PERIOD1" datatype="vchar2" columnOrder="35"
         width="15" defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="TM53.TIME_PERIOD"
           descriptiveExpression="TIME_PERIOD" order="10" width="15"/>
        </dataItem>
        <dataItem name="PROS_CHANGE1_TXT1" datatype="vchar2" columnOrder="36"
         width="20" defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="PROS_CHANGE1_TXT"
           descriptiveExpression="PROS_CHANGE1_TXT" order="6" width="20"/>
        </dataItem>
        <dataItem name="PROS_CHANGE2_TXT" datatype="vchar2" columnOrder="37"
         width="20" defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="PROS_CHANGE2_TXT"
           descriptiveExpression="PROS_CHANGE2_TXT" order="9" width="20"/>
        </dataItem>
        <dataItem name="SPEED2" oracleDatatype="number" columnOrder="28"
         width="22" defaultWidth="60000" defaultHeight="10000">
          <dataDescriptor expression="TM53.SPEED1"
           descriptiveExpression="SPEED1" order="1" oracleDatatype="number"
           width="22" scale="1" precision="4"/>
        </dataItem>
        <dataItem name="SPEED3" oracleDatatype="number" columnOrder="29"
         width="22" defaultWidth="60000" defaultHeight="10000">
          <dataDescriptor expression="TM53.SPEED2"
           descriptiveExpression="SPEED2" order="2" oracleDatatype="number"
           width="22" scale="1" precision="4"/>
        </dataItem>
        <dataItem name="AVG_SPEED" oracleDatatype="number" columnOrder="30"
         width="22" defaultWidth="90000" defaultHeight="10000">
          <dataDescriptor expression="TM53.SPEED3"
           descriptiveExpression="AVG_SPEED" order="3" oracleDatatype="number"
           width="22" scale="1" precision="4"/>
        </dataItem>
        <dataItem name="RATE2" datatype="vchar2" columnOrder="31" width="50"
         defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="TM53.RATE1"
           descriptiveExpression="RATE1" order="4" width="50"/>
        </dataItem>
        <dataItem name="PROS_RATE2" oracleDatatype="number" columnOrder="32"
         width="22" defaultWidth="60000" defaultHeight="10000">
          <dataDescriptor expression="TM53.PROS_RATE1"
           descriptiveExpression="PROS_RATE1" order="5"
           oracleDatatype="number" width="22" scale="2" precision="4"/>
        </dataItem>
        <dataItem name="RATE3" oracleDatatype="number" columnOrder="33"
         width="22" defaultWidth="60000" defaultHeight="10000">
          <dataDescriptor expression="TM53.RATE2"
           descriptiveExpression="RATE2" order="7" oracleDatatype="number"
           width="22" scale="2" precision="4"/>
        </dataItem>
        <dataItem name="PROS_RATE3" oracleDatatype="number" columnOrder="34"
         width="22" defaultWidth="60000" defaultHeight="10000">
          <dataDescriptor expression="TM53.PROS_RATE2"
           descriptiveExpression="PROS_RATE2" order="8"
           oracleDatatype="number" width="22" scale="2" precision="4"/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_3">
      <select>
      <![CDATA[SELECT TM53.RATE1, TM53.PROS_RATE1, 
PROS_CHANGE1_TXT,
TM53.SPEED1, TM53.TIME_PERIOD
FROM TM53  where roadname = 'PIE(KALLANG BAHRU)' 
order by TM53.TIME_PERIOD]]>
      </select>
      <displayInfo x="4.20825" y="0.15637" width="0.69995" height="0.19995"/>
      <group name="G_PIE1">
        <displayInfo x="3.65625" y="0.76245" width="1.62830" height="2.13965"
        />
        <dataItem name="TIME_PERIOD2" datatype="vchar2" columnOrder="41"
         width="15" defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="TM53.TIME_PERIOD"
           descriptiveExpression="TIME_PERIOD" order="5" width="15"/>
        </dataItem>
        <dataItem name="PROS_CHANGE1_TXT2" datatype="vchar2" columnOrder="42"
         width="20" defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="PROS_CHANGE1_TXT"
           descriptiveExpression="PROS_CHANGE1_TXT" order="3" width="20"/>
        </dataItem>
        <dataItem name="RATE4" datatype="vchar2" columnOrder="38" width="50"
         defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="TM53.RATE1"
           descriptiveExpression="RATE1" order="1" width="50"/>
        </dataItem>
        <dataItem name="PROS_RATE4" oracleDatatype="number" columnOrder="39"
         width="22" defaultWidth="60000" defaultHeight="10000">
          <dataDescriptor expression="TM53.PROS_RATE1"
           descriptiveExpression="PROS_RATE1" order="2"
           oracleDatatype="number" width="22" scale="2" precision="4"/>
        </dataItem>
        <dataItem name="SPEED4" oracleDatatype="number" columnOrder="40"
         width="22" defaultWidth="60000" defaultHeight="10000">
          <dataDescriptor expression="TM53.SPEED1"
           descriptiveExpression="SPEED1" order="4" oracleDatatype="number"
           width="22" scale="1" precision="4"/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_4">
      <select>
      <![CDATA[SELECT TM53.RATE1, TM53.PROS_RATE1, 
PROS_CHANGE1_TXT,
TM53.SPEED1, TM53.TIME_PERIOD
FROM TM53  where roadname = 'PIE(SLIP ROAD INTO CTE)' 
order by TM53.TIME_PERIOD]]>
      </select>
      <displayInfo x="5.75000" y="0.10413" width="0.69995" height="0.19995"/>
      <group name="G_PIE2">
        <displayInfo x="5.50916" y="0.75195" width="1.70959" height="2.13965"
        />
        <dataItem name="TIME_PERIOD3" datatype="vchar2" columnOrder="46"
         width="15" defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="TM53.TIME_PERIOD"
           descriptiveExpression="TIME_PERIOD" order="5" width="15"/>
        </dataItem>
        <dataItem name="PROS_CHANGE1_TXT3" datatype="vchar2" columnOrder="47"
         width="20" defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="PROS_CHANGE1_TXT"
           descriptiveExpression="PROS_CHANGE1_TXT" order="3" width="20"/>
        </dataItem>
        <dataItem name="RATE5" datatype="vchar2" columnOrder="43" width="50"
         defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="TM53.RATE1"
           descriptiveExpression="RATE1" order="1" width="50"/>
        </dataItem>
        <dataItem name="PROS_RATE5" oracleDatatype="number" columnOrder="44"
         width="22" defaultWidth="60000" defaultHeight="10000">
          <dataDescriptor expression="TM53.PROS_RATE1"
           descriptiveExpression="PROS_RATE1" order="2"
           oracleDatatype="number" width="22" scale="2" precision="4"/>
        </dataItem>
        <dataItem name="SPEED5" oracleDatatype="number" columnOrder="45"
         width="22" defaultWidth="60000" defaultHeight="10000">
          <dataDescriptor expression="TM53.SPEED1"
           descriptiveExpression="SPEED1" order="4" oracleDatatype="number"
           width="22" scale="1" precision="4"/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_5">
      <select>
      <![CDATA[SELECT TM53.RATE1, TM53.PROS_RATE1, 
PROS_CHANGE1_TXT,
TM53.SPEED1, TM53.TIME_PERIOD
FROM TM53  where roadname = 'PIE(ADAM)' 
order by TM53.TIME_PERIOD]]>
      </select>
      <displayInfo x="7.75000" y="0.11462" width="0.69995" height="0.19995"/>
      <group name="G_PIE3">
        <displayInfo x="7.38538" y="0.74170" width="1.68054" height="2.13965"
        />
        <dataItem name="TIME_PERIOD4" datatype="vchar2" columnOrder="51"
         width="15" defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="TM53.TIME_PERIOD"
           descriptiveExpression="TIME_PERIOD" order="5" width="15"/>
        </dataItem>
        <dataItem name="PROS_CHANGE1_TXT4" datatype="vchar2" columnOrder="52"
         width="20" defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="PROS_CHANGE1_TXT"
           descriptiveExpression="PROS_CHANGE1_TXT" order="3" width="20"/>
        </dataItem>
        <dataItem name="RATE6" datatype="vchar2" columnOrder="48" width="50"
         defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="TM53.RATE1"
           descriptiveExpression="RATE1" order="1" width="50"/>
        </dataItem>
        <dataItem name="PROS_RATE6" oracleDatatype="number" columnOrder="49"
         width="22" defaultWidth="60000" defaultHeight="10000">
          <dataDescriptor expression="TM53.PROS_RATE1"
           descriptiveExpression="PROS_RATE1" order="2"
           oracleDatatype="number" width="22" scale="2" precision="4"/>
        </dataItem>
        <dataItem name="SPEED6" oracleDatatype="number" columnOrder="50"
         width="22" defaultWidth="60000" defaultHeight="10000">
          <dataDescriptor expression="TM53.SPEED1"
           descriptiveExpression="SPEED1" order="4" oracleDatatype="number"
           width="22" scale="1" precision="4"/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_6">
      <select>
      <![CDATA[SELECT TM53.RATE1, TM53.PROS_RATE1, 
PROS_CHANGE1_TXT,
TM53.RATE2, TM53.PROS_RATE2, 
PROS_CHANGE2_TXT,
TM53.SPEED1, TM53.SPEED2, TM53.SPEED3 AVG_SPEED,
TM53.TIME_PERIOD
FROM TM53  where roadname = 'ECP' 
order by TM53.TIME_PERIOD]]>
      </select>
      <displayInfo x="0.64575" y="3.01050" width="0.69995" height="0.19995"/>
      <group name="G_ECP">
        <displayInfo x="0.06250" y="3.48120" width="1.85413" height="1.96875"
        />
        <dataItem name="TIME_PERIOD5" datatype="vchar2" columnOrder="59"
         width="15" defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="TM53.TIME_PERIOD"
           descriptiveExpression="TIME_PERIOD" order="10" width="15"/>
        </dataItem>
        <dataItem name="PROS_CHANGE1_TXT5" datatype="vchar2" columnOrder="61"
         width="20" defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="PROS_CHANGE1_TXT"
           descriptiveExpression="PROS_CHANGE1_TXT" order="3" width="20"/>
        </dataItem>
        <dataItem name="PROS_CHANGE2_TXT1" datatype="vchar2" columnOrder="62"
         width="20" defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="PROS_CHANGE2_TXT"
           descriptiveExpression="PROS_CHANGE2_TXT" order="6" width="20"/>
        </dataItem>
        <dataItem name="AVG_SPEED1" oracleDatatype="number" columnOrder="60"
         width="22" defaultWidth="90000" defaultHeight="10000">
          <dataDescriptor expression="TM53.SPEED3"
           descriptiveExpression="AVG_SPEED" order="9" oracleDatatype="number"
           width="22" scale="1" precision="4"/>
        </dataItem>
        <dataItem name="RATE7" datatype="vchar2" columnOrder="53" width="50"
         defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="TM53.RATE1"
           descriptiveExpression="RATE1" order="1" width="50"/>
        </dataItem>
        <dataItem name="PROS_RATE7" oracleDatatype="number" columnOrder="54"
         width="22" defaultWidth="60000" defaultHeight="10000">
          <dataDescriptor expression="TM53.PROS_RATE1"
           descriptiveExpression="PROS_RATE1" order="2"
           oracleDatatype="number" width="22" scale="2" precision="4"/>
        </dataItem>
        <dataItem name="RATE8" oracleDatatype="number" columnOrder="55"
         width="22" defaultWidth="60000" defaultHeight="10000">
          <dataDescriptor expression="TM53.RATE2"
           descriptiveExpression="RATE2" order="4" oracleDatatype="number"
           width="22" scale="2" precision="4"/>
        </dataItem>
        <dataItem name="PROS_RATE8" oracleDatatype="number" columnOrder="56"
         width="22" defaultWidth="60000" defaultHeight="10000">
          <dataDescriptor expression="TM53.PROS_RATE2"
           descriptiveExpression="PROS_RATE2" order="5"
           oracleDatatype="number" width="22" scale="2" precision="4"/>
        </dataItem>
        <dataItem name="SPEED7" oracleDatatype="number" columnOrder="57"
         width="22" defaultWidth="60000" defaultHeight="10000">
          <dataDescriptor expression="TM53.SPEED1"
           descriptiveExpression="SPEED1" order="7" oracleDatatype="number"
           width="22" scale="1" precision="4"/>
        </dataItem>
        <dataItem name="SPEED8" oracleDatatype="number" columnOrder="58"
         width="22" defaultWidth="60000" defaultHeight="10000">
          <dataDescriptor expression="TM53.SPEED2"
           descriptiveExpression="SPEED2" order="8" oracleDatatype="number"
           width="22" scale="1" precision="4"/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_7">
      <select>
      <![CDATA[SELECT TM53.RATE1, TM53.PROS_RATE1, 
PROS_CHANGE1_TXT,
TM53.SPEED1, TM53.TIME_PERIOD
FROM TM53  where roadname = 'BENDEMEER ROAD' 
order by TM53.TIME_PERIOD]]>
      </select>
      <displayInfo x="2.50000" y="3.02075" width="0.69995" height="0.19995"/>
      <group name="G_BENDEMEER">
        <displayInfo x="2.00916" y="3.62695" width="1.67834" height="1.79785"
        />
        <dataItem name="TIME_PERIOD6" datatype="vchar2" columnOrder="66"
         width="15" defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="TM53.TIME_PERIOD"
           descriptiveExpression="TIME_PERIOD" order="5" width="15"/>
        </dataItem>
        <dataItem name="PROS_CHANGE1_TXT6" datatype="vchar2" columnOrder="67"
         width="20" defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="PROS_CHANGE1_TXT"
           descriptiveExpression="PROS_CHANGE1_TXT" order="3" width="20"/>
        </dataItem>
        <dataItem name="RATE9" datatype="vchar2" columnOrder="63" width="50"
         defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="TM53.RATE1"
           descriptiveExpression="RATE1" order="1" width="50"/>
        </dataItem>
        <dataItem name="PROS_RATE9" oracleDatatype="number" columnOrder="64"
         width="22" defaultWidth="60000" defaultHeight="10000">
          <dataDescriptor expression="TM53.PROS_RATE1"
           descriptiveExpression="PROS_RATE1" order="2"
           oracleDatatype="number" width="22" scale="2" precision="4"/>
        </dataItem>
        <dataItem name="SPEED9" oracleDatatype="number" columnOrder="65"
         width="22" defaultWidth="60000" defaultHeight="10000">
          <dataDescriptor expression="TM53.SPEED1"
           descriptiveExpression="SPEED1" order="4" oracleDatatype="number"
           width="22" scale="1" precision="4"/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_8">
      <select>
      <![CDATA[SELECT TM53.RATE1, TM53.PROS_RATE1, 
PROS_CHANGE1_TXT,
TM53.SPEED1, TM53.TIME_PERIOD
FROM TM53  where roadname = 'KALLANG ROAD' 
order by TM53.TIME_PERIOD]]>
      </select>
      <displayInfo x="4.17700" y="2.97925" width="0.69995" height="0.19995"/>
      <group name="G_KALLANG">
        <displayInfo x="3.73828" y="3.61670" width="1.57751" height="1.79785"
        />
        <dataItem name="TIME_PERIOD7" datatype="vchar2" columnOrder="71"
         width="15" defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="TM53.TIME_PERIOD"
           descriptiveExpression="TIME_PERIOD" order="5" width="15"/>
        </dataItem>
        <dataItem name="PROS_CHANGE1_TXT7" datatype="vchar2" columnOrder="72"
         width="20" defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="PROS_CHANGE1_TXT"
           descriptiveExpression="PROS_CHANGE1_TXT" order="3" width="20"/>
        </dataItem>
        <dataItem name="RATE10" datatype="vchar2" columnOrder="68" width="50"
         defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="TM53.RATE1"
           descriptiveExpression="RATE1" order="1" width="50"/>
        </dataItem>
        <dataItem name="PROS_RATE10" oracleDatatype="number" columnOrder="69"
         width="22" defaultWidth="60000" defaultHeight="10000">
          <dataDescriptor expression="TM53.PROS_RATE1"
           descriptiveExpression="PROS_RATE1" order="2"
           oracleDatatype="number" width="22" scale="2" precision="4"/>
        </dataItem>
        <dataItem name="SPEED10" oracleDatatype="number" columnOrder="70"
         width="22" defaultWidth="60000" defaultHeight="10000">
          <dataDescriptor expression="TM53.SPEED1"
           descriptiveExpression="SPEED1" order="4" oracleDatatype="number"
           width="22" scale="1" precision="4"/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_9">
      <select>
      <![CDATA[SELECT TM53.RATE1, TM53.PROS_RATE1, 
PROS_CHANGE1_TXT,
TM53.SPEED1, TM53.TIME_PERIOD
FROM TM53  where roadname = 'THOMSON ROAD' 
order by TM53.TIME_PERIOD]]>
      </select>
      <displayInfo x="5.92712" y="2.98962" width="0.69995" height="0.19995"/>
      <group name="G_THOMSON">
        <displayInfo x="5.42712" y="3.59363" width="1.69788" height="1.79785"
        />
        <dataItem name="TIME_PERIOD8" datatype="vchar2" columnOrder="76"
         width="15" defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="TM53.TIME_PERIOD"
           descriptiveExpression="TIME_PERIOD" order="5" width="15"/>
        </dataItem>
        <dataItem name="PROS_CHANGE1_TXT8" datatype="vchar2" columnOrder="77"
         width="20" defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="PROS_CHANGE1_TXT"
           descriptiveExpression="PROS_CHANGE1_TXT" order="3" width="20"/>
        </dataItem>
        <dataItem name="RATE11" datatype="vchar2" columnOrder="73" width="50"
         defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="TM53.RATE1"
           descriptiveExpression="RATE1" order="1" width="50"/>
        </dataItem>
        <dataItem name="PROS_RATE11" oracleDatatype="number" columnOrder="74"
         width="22" defaultWidth="60000" defaultHeight="10000">
          <dataDescriptor expression="TM53.PROS_RATE1"
           descriptiveExpression="PROS_RATE1" order="2"
           oracleDatatype="number" width="22" scale="2" precision="4"/>
        </dataItem>
        <dataItem name="SPEED11" oracleDatatype="number" columnOrder="75"
         width="22" defaultWidth="60000" defaultHeight="10000">
          <dataDescriptor expression="TM53.SPEED1"
           descriptiveExpression="SPEED1" order="4" oracleDatatype="number"
           width="22" scale="1" precision="4"/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_10">
      <select>
      <![CDATA[SELECT TM53.RATE1, TM53.PROS_RATE1, 
PROS_CHANGE1_TXT,
TM53.SPEED1, TM53.TIME_PERIOD
FROM TM53  where roadname = 'DUNEARN ROAD' 
order by TM53.TIME_PERIOD]]>
      </select>
      <displayInfo x="7.77075" y="2.96887" width="0.69995" height="0.19995"/>
      <group name="G_DUNEARN">
        <displayInfo x="7.28003" y="3.57483" width="1.69910" height="1.79785"
        />
        <dataItem name="TIME_PERIOD9" datatype="vchar2" columnOrder="81"
         width="15" defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="TM53.TIME_PERIOD"
           descriptiveExpression="TIME_PERIOD" order="5" width="15"/>
        </dataItem>
        <dataItem name="PROS_CHANGE1_TXT9" datatype="vchar2" columnOrder="82"
         width="20" defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="PROS_CHANGE1_TXT"
           descriptiveExpression="PROS_CHANGE1_TXT" order="3" width="20"/>
        </dataItem>
        <dataItem name="RATE12" datatype="vchar2" columnOrder="78" width="50"
         defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="TM53.RATE1"
           descriptiveExpression="RATE1" order="1" width="50"/>
        </dataItem>
        <dataItem name="PROS_RATE12" oracleDatatype="number" columnOrder="79"
         width="22" defaultWidth="60000" defaultHeight="10000">
          <dataDescriptor expression="TM53.PROS_RATE1"
           descriptiveExpression="PROS_RATE1" order="2"
           oracleDatatype="number" width="22" scale="2" precision="4"/>
        </dataItem>
        <dataItem name="SPEED12" oracleDatatype="number" columnOrder="80"
         width="22" defaultWidth="60000" defaultHeight="10000">
          <dataDescriptor expression="TM53.SPEED1"
           descriptiveExpression="SPEED1" order="4" oracleDatatype="number"
           width="22" scale="1" precision="4"/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_11">
      <select>
      <![CDATA[SELECT TM53.RATE1, TM53.PROS_RATE1, 
PROS_CHANGE1_TXT,
TM53.SPEED1, TM53.TIME_PERIOD
FROM TM53  where roadname = 'RESTRICTED ZONE(CBD) ON WEEKDAYS' 
order by TM53.TIME_PERIOD]]>
      </select>
      <displayInfo x="0.67664" y="5.66663" width="0.69995" height="0.19995"/>
      <group name="G_RZ_CBD_W">
        <displayInfo x="0.07288" y="6.21033" width="1.83337" height="1.28516"
        />
        <dataItem name="TIME_PERIOD10" datatype="vchar2" columnOrder="86"
         width="15" defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="TM53.TIME_PERIOD"
           descriptiveExpression="TIME_PERIOD" order="5" width="15"/>
        </dataItem>
        <dataItem name="PROS_CHANGE1_TXT10" datatype="vchar2" columnOrder="87"
         width="20" defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="PROS_CHANGE1_TXT"
           descriptiveExpression="PROS_CHANGE1_TXT" order="3" width="20"/>
        </dataItem>
        <dataItem name="RATE13" datatype="vchar2" columnOrder="83" width="50"
         defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="TM53.RATE1"
           descriptiveExpression="RATE1" order="1" width="50"/>
        </dataItem>
        <dataItem name="PROS_RATE13" oracleDatatype="number" columnOrder="84"
         width="22" defaultWidth="60000" defaultHeight="10000">
          <dataDescriptor expression="TM53.PROS_RATE1"
           descriptiveExpression="PROS_RATE1" order="2"
           oracleDatatype="number" width="22" scale="2" precision="4"/>
        </dataItem>
        <dataItem name="SPEED13" oracleDatatype="number" columnOrder="85"
         width="22" defaultWidth="60000" defaultHeight="10000">
          <dataDescriptor expression="TM53.SPEED1"
           descriptiveExpression="SPEED1" order="4" oracleDatatype="number"
           width="22" scale="1" precision="4"/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_15">
      <select>
      <![CDATA[SELECT 
TM53_SUM.S_NO,
TM53_SUM.GANTRY_LOC, 
TM53_SUM.RATE, TM53_SUM.PROS_RATE, 
PROS_CHANGE_TXT,
TM53_SUM.TIME_PERIOD
FROM TM53_SUM  
ORDER BY S_NO,TM53_SUM.GANTRY_LOC,TIME_PERIOD ]]>
      </select>
      <displayInfo x="4.39587" y="5.53125" width="0.69995" height="0.19995"/>
      <group name="G_GANTRY_SUM">
        <displayInfo x="3.85291" y="5.98120" width="1.57751" height="1.28516"
        />
        <dataItem name="S_NO" oracleDatatype="number" columnOrder="93"
         width="22" defaultWidth="40000" defaultHeight="10000">
          <dataDescriptor expression="TM53_SUM.S_NO"
           descriptiveExpression="S_NO" order="1" oracleDatatype="number"
           width="22" precision="2"/>
        </dataItem>
        <dataItem name="GANTRY_LOC" datatype="vchar2" columnOrder="88"
         width="100" defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="TM53_SUM.GANTRY_LOC"
           descriptiveExpression="GANTRY_LOC" order="2" width="100"/>
        </dataItem>
        <dataItem name="TIME_PERIOD13" datatype="vchar2" columnOrder="91"
         width="15" defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="TM53_SUM.TIME_PERIOD"
           descriptiveExpression="TIME_PERIOD" order="6" width="15"/>
        </dataItem>
        <dataItem name="PROS_CHANGE_TXT" datatype="vchar2" columnOrder="92"
         width="20" defaultWidth="100000" defaultHeight="10000"
         breakOrder="none">
          <dataDescriptor expression="PROS_CHANGE_TXT"
           descriptiveExpression="PROS_CHANGE_TXT" order="5" width="20"/>
        </dataItem>
        <dataItem name="RATE" oracleDatatype="number" columnOrder="89"
         width="22" defaultWidth="100000" defaultHeight="10000"
         breakOrder="none">
          <dataDescriptor expression="TM53_SUM.RATE"
           descriptiveExpression="RATE" order="3" oracleDatatype="number"
           width="22" scale="2" precision="4"/>
        </dataItem>
        <dataItem name="PROS_RATE" oracleDatatype="number" columnOrder="90"
         width="22" defaultWidth="60000" defaultHeight="10000"
         breakOrder="none">
          <dataDescriptor expression="TM53_SUM.PROS_RATE"
           descriptiveExpression="PROS_RATE" order="4" oracleDatatype="number"
           width="22" scale="2" precision="4"/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_12">
      <select>
      <![CDATA[select stretch1,stretch2,stretch3 from  tm53 where roadname='ECP' and rownum=1]]>
      </select>
      <displayInfo x="5.85425" y="5.64575" width="0.69995" height="0.19995"/>
      <group name="G_ECP_STRETCH">
        <displayInfo x="5.51880" y="6.23120" width="1.09998" height="0.77246"
        />
        <dataItem name="stretch1" datatype="vchar2" columnOrder="94"
         width="100" defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="stretch1"
           descriptiveExpression="STRETCH1" order="1" width="100"/>
        </dataItem>
        <dataItem name="stretch2" datatype="vchar2" columnOrder="95"
         width="100" defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="stretch2"
           descriptiveExpression="STRETCH2" order="2" width="100"/>
        </dataItem>
        <dataItem name="stretch3" datatype="vchar2" columnOrder="96"
         width="100" defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="stretch3"
           descriptiveExpression="STRETCH3" order="3" width="100"/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_13">
      <select>
      <![CDATA[select stretch1,stretch2,stretch3 from  tm53 where roadname='CTE' and rownum=1]]>
      </select>
      <displayInfo x="7.19800" y="5.61450" width="0.69995" height="0.19995"/>
      <group name="G_cte_stretch">
        <displayInfo x="6.95630" y="6.16858" width="1.09998" height="0.77246"
        />
        <dataItem name="stretch4" datatype="vchar2" columnOrder="97"
         width="100" defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="stretch1"
           descriptiveExpression="STRETCH1" order="1" width="100"/>
        </dataItem>
        <dataItem name="stretch5" datatype="vchar2" columnOrder="98"
         width="100" defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="stretch2"
           descriptiveExpression="STRETCH2" order="2" width="100"/>
        </dataItem>
        <dataItem name="stretch6" datatype="vchar2" columnOrder="99"
         width="100" defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="stretch3"
           descriptiveExpression="STRETCH3" order="3" width="100"/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_16">
      <select>
      <![CDATA[SELECT TM53.RATE1, TM53.PROS_RATE1, 
PROS_CHANGE1_TXT,
TM53.SPEED1, TM53.TIME_PERIOD
FROM TM53  where roadname = 'RESTRICTED ZONE(NIC) ON WEEKDAYS' 
order by TM53.TIME_PERIOD]]>
      </select>
      <displayInfo x="2.65625" y="5.61450" width="0.69995" height="0.19995"/>
      <group name="G_RZ_NIC_W">
        <displayInfo x="2.15625" y="6.16870" width="1.56067" height="1.11426"
        />
        <dataItem name="TIME_PERIOD11" datatype="vchar2" columnOrder="104"
         width="15" defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="TM53.TIME_PERIOD"
           descriptiveExpression="TIME_PERIOD" order="5" width="15"/>
        </dataItem>
        <dataItem name="RATE14" datatype="vchar2" columnOrder="100" width="50"
         defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="TM53.RATE1"
           descriptiveExpression="RATE1" order="1" width="50"/>
        </dataItem>
        <dataItem name="PROS_RATE14" oracleDatatype="number" columnOrder="101"
         width="22" defaultWidth="60000" defaultHeight="10000">
          <dataDescriptor expression="TM53.PROS_RATE1"
           descriptiveExpression="PROS_RATE1" order="2" width="22" scale="2"
           precision="4"/>
        </dataItem>
        <dataItem name="PROS_CHANGE1_TXT11" datatype="vchar2"
         columnOrder="102" width="20" defaultWidth="100000"
         defaultHeight="10000">
          <dataDescriptor expression="PROS_CHANGE1_TXT"
           descriptiveExpression="PROS_CHANGE1_TXT" order="3" width="20"/>
        </dataItem>
        <dataItem name="SPEED14" oracleDatatype="number" columnOrder="103"
         width="22" defaultWidth="60000" defaultHeight="10000">
          <dataDescriptor expression="TM53.SPEED1"
           descriptiveExpression="SPEED1" order="4" width="22" scale="1"
           precision="4"/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_17">
      <select>
      <![CDATA[SELECT TM53.RATE1, TM53.PROS_RATE1, 
PROS_CHANGE1_TXT,
TM53.SPEED1, TM53.TIME_PERIOD
FROM TM53  where roadname = 'RESTRICTED ZONE(CBD) ON SATURDAYS' 
order by TM53.TIME_PERIOD]]>
      </select>
      <displayInfo x="0.80225" y="7.70825" width="0.69995" height="0.19995"/>
      <group name="G_RZ_CBD_S">
        <displayInfo x="0.32703" y="8.30396" width="1.74585" height="1.11426"
        />
        <dataItem name="TIME_PERIOD12" datatype="vchar2" columnOrder="109"
         width="15" defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="TM53.TIME_PERIOD"
           descriptiveExpression="TIME_PERIOD" order="5" width="15"/>
        </dataItem>
        <dataItem name="RATE15" oracleDatatype="number" columnOrder="105"
         width="22" defaultWidth="60000" defaultHeight="10000">
          <dataDescriptor expression="TM53.RATE1"
           descriptiveExpression="RATE1" order="1" width="22" scale="2"
           precision="4"/>
        </dataItem>
        <dataItem name="PROS_RATE15" oracleDatatype="number" columnOrder="106"
         width="22" defaultWidth="60000" defaultHeight="10000">
          <dataDescriptor expression="TM53.PROS_RATE1"
           descriptiveExpression="PROS_RATE1" order="2" width="22" scale="2"
           precision="4"/>
        </dataItem>
        <dataItem name="PROS_CHANGE1_TXT12" datatype="vchar2"
         columnOrder="107" width="20" defaultWidth="100000"
         defaultHeight="10000">
          <dataDescriptor expression="PROS_CHANGE1_TXT"
           descriptiveExpression="PROS_CHANGE1_TXT" order="3" width="20"/>
        </dataItem>
        <dataItem name="SPEED15" oracleDatatype="number" columnOrder="108"
         width="22" defaultWidth="60000" defaultHeight="10000">
          <dataDescriptor expression="TM53.SPEED1"
           descriptiveExpression="SPEED1" order="4" width="22" scale="1"
           precision="4"/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_18">
      <select>
      <![CDATA[SELECT TM53.RATE1, TM53.PROS_RATE1, 
PROS_CHANGE1_TXT,
TM53.SPEED1, TM53.TIME_PERIOD
FROM TM53  where roadname = 'RESTRICTED ZONE(NIC) ON SATURDAYS' 
order by TM53.TIME_PERIOD]]>
      </select>
      <displayInfo x="3.15637" y="7.64575" width="0.69995" height="0.19995"/>
      <group name="G_RZ_NIC_S">
        <displayInfo x="2.51440" y="8.32495" width="1.90051" height="1.11426"
        />
        <dataItem name="TIME_PERIOD14" datatype="vchar2" columnOrder="114"
         width="15" defaultWidth="100000" defaultHeight="10000">
          <dataDescriptor expression="TM53.TIME_PERIOD"
           descriptiveExpression="TIME_PERIOD" order="5" width="15"/>
        </dataItem>
        <dataItem name="RATE16" oracleDatatype="number" columnOrder="110"
         width="22" defaultWidth="60000" defaultHeight="10000">
          <dataDescriptor expression="TM53.RATE1"
           descriptiveExpression="RATE1" order="1" width="22" scale="2"
           precision="4"/>
        </dataItem>
        <dataItem name="PROS_RATE16" oracleDatatype="number" columnOrder="111"
         width="22" defaultWidth="60000" defaultHeight="10000">
          <dataDescriptor expression="TM53.PROS_RATE1"
           descriptiveExpression="PROS_RATE1" order="2" width="22" scale="2"
           precision="4"/>
        </dataItem>
        <dataItem name="PROS_CHANGE1_TXT13" datatype="vchar2"
         columnOrder="112" width="20" defaultWidth="100000"
         defaultHeight="10000">
          <dataDescriptor expression="PROS_CHANGE1_TXT"
           descriptiveExpression="PROS_CHANGE1_TXT" order="3" width="20"/>
        </dataItem>
        <dataItem name="SPEED16" oracleDatatype="number" columnOrder="113"
         width="22" defaultWidth="60000" defaultHeight="10000">
          <dataDescriptor expression="TM53.SPEED1"
           descriptiveExpression="SPEED1" order="4" width="22" scale="1"
           precision="4"/>
        </dataItem>
      </group>
    </dataSource>
    <formula name="CF_mmyy" source="cf_mmyyformula" datatype="character"
     width="20" precision="10" breakOrder="none">
      <displayInfo x="7.12500" y="7.71875" width="0.79993" height="0.19995"/>
    </formula>
  </data>
  <programUnits>
    <function name="beforereport">
      <textSource>
      <![CDATA[function BeforeReport return boolean is
begin
  erp.ERP_RATE_REVIEW_5_3(:p_configdate,:p_ds1,
	:p_ds2,:p_sdate,:p_edate,:p_d_unwanted,:p_d_selected,
	:p_stime1,:p_etime1,:p_stime2,:p_etime2,:p_inv);
  return (TRUE);
end;]]>
      </textSource>
    </function>
    <function name="cf_mmyyformula" returnType="character">
      <textSource>
      <![CDATA[function CF_mmyyFormula return Char is
begin
  return(TO_CHAR(:P_SDATE,'Month YYYY'));
end;]]>
      </textSource>
    </function>
  </programUnits>
  <reportPrivate templateName="rwbeige"/>
</report>
</rw:objects>

<html xmlns:o="urn:schemas-microsoft-com:office:office"
xmlns:x="urn:schemas-microsoft-com:office:excel"
xmlns="http://www.w3.org/TR/REC-html40">

<head>
<meta http-equiv=Content-Type content="text/html; charset=windows-1252">
<meta name=ProgId content=Excel.Sheet>
<meta name=Generator content="Microsoft Excel 9">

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
	vertical-align:top;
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
	vertical-align:top;
	border:none;
	mso-background-source:auto;
	mso-pattern:auto;
	mso-protection:locked visible;
	white-space:nowrap;
	mso-rotate:0;}
.xl24
	{mso-style-parent:style0;
	text-align:center;
	border-top:none;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:.5pt solid windowtext;
	mso-number-format:"$0\.00";}
.xl25
	{mso-style-parent:style0;
	text-align:center;
	border-top:none;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:none;
	mso-number-format:"$0\.00";}
.xl26
	{mso-style-parent:style0;
	text-align:center;
	border:.5pt solid windowtext;}
.xl27
	{mso-style-parent:style0;
	border-top:none;
	border-right:.5pt solid windowtext;
	border-bottom:none;
	border-left:.5pt solid windowtext;
    background:#FFCC99;
    mso-pattern:auto none;}

.xl28
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;}
.xl29
	{mso-style-parent:style0;
	text-align:center;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	border-top:.5pt solid windowtext;
	border-right:.5pt solid windowtext;
	border-bottom:none;
	border-left:.5pt solid windowtext;
    background:#FFCC99;
    mso-pattern:auto none;}

.xl30
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center-across;
	border-top:.5pt solid windowtext;
	border-right:none;
	border-bottom:.5pt solid windowtext;
	border-left:none;
	white-space:normal;
    background:#FFCC99;
    mso-pattern:auto none;}

.xl31
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center-across;
	border-top:.5pt solid windowtext;
	border-right:none;
	border-bottom:.5pt solid windowtext;
	border-left:none;
    background:#FFCC99;
    mso-pattern:auto none;}

.xl32
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center-across;
	border-top:.5pt solid windowtext;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:none;}
.xl33
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	border-top:none;
	border-right:.5pt solid windowtext;
	border-bottom:none;
	border-left:.5pt solid windowtext;
    background:#FFCC99;
    mso-pattern:auto none;}

.xl34
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:top;
	border-top:.5pt solid windowtext;
	border-right:.5pt solid windowtext;
	border-bottom:none;
	border-left:.5pt solid windowtext;
    background:#FFCC99;
    mso-pattern:auto none;}

.xl35
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:top;
	border-top:.5pt solid windowtext;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:.5pt solid windowtext;
	white-space:normal;
    background:#FFCC99;
    mso-pattern:auto none;}

.xl36
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:top;
	border:.5pt solid windowtext;
    background:#FFCC99;
    mso-pattern:auto none;}

.xl37
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:top;
	border:.5pt solid windowtext;
	white-space:normal;
    background:#FFCC99;
    mso-pattern:auto none;}

.xl38
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	vertical-align:top;
	border-top:.5pt solid windowtext;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:none;
	white-space:normal;
    background:#FFCC99;
    mso-pattern:auto none;}

.xl39
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;
	border:.5pt solid windowtext;
    white-space:normal;
    background:#FFCC99;
    mso-pattern:auto none;}

.xl40
	{mso-style-parent:style0;
	text-align:center;}
.xl41
	{mso-style-parent:style0;
	text-align:center;
	border-top:none;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:.5pt solid windowtext;
	mso-number-format:"$0\.00";}
.xl42
	{mso-style-parent:style0;
	text-align:center;
	border:.5pt solid windowtext;}
.xl43
	{mso-style-parent:style0;
	text-align:center;
	border-top:none;
	border-right:.5pt solid windowtext;
	border-bottom:.5pt solid windowtext;
	border-left:none;
	mso-number-format:"$0\.00";}
.xl44
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:center;}
.xl45
	{mso-style-parent:style0;
	font-weight:700;
	font-family:Arial, sans-serif;
	mso-font-charset:0;
	text-align:left;}
-->
</style>

</head>

<body link=blue vlink=purple>

<table x:str border=0 cellpadding=0 cellspacing=0 width=1000 style='border-collapse:
 collapse;width:806pt'>
 <col width=96 style='mso-width-source:userset;mso-width-alt:3510;width:72pt'>
 <col width=100 style='mso-width-source:userset;mso-width-alt:4022;width:72pt'>
 <col width=135 style='mso-width-source:userset;mso-width-alt:4822;width:105pt'>
 <col width=135 style='mso-width-source:userset;mso-width-alt:4822;width:105pt'>
 <col width=135 style='mso-width-source:userset;mso-width-alt:4822;width:105pt'>
 <col width=135 style='mso-width-source:userset;mso-width-alt:4822;width:105pt'>
 <col width=135 style='mso-width-source:userset;mso-width-alt:4822;width:105pt'>
 <col width=135 style='mso-width-source:userset;mso-width-alt:4822;width:105pt'>

 <tr height=17 style='height:12.75pt'>
  <td height=17 width=64 style='height:12.75pt;width:48pt'></td>
  <td colspan=5 class=xl44 width=547 style='width:411pt'>ERP RATE REVIEW</td>
  <td width=86 style='width:65pt'></td>
  <td width=109 style='width:82pt'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=2 style='height:12.75pt;mso-ignore:colspan'></td>
  <td class=xl28></td>
  <td colspan=5 style='mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=8 style='height:12.75pt;mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td colspan=5 class=xl45>EXPRESSWAYS</td>
  <td colspan=2 style='mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=8 style='height:12.75pt;mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td colspan=5 class=xl44>TABLE 1<span style="mso-spacerun: yes">  </span>-
  AYE</td>
  <td colspan=2 style='mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=8 style='height:12.75pt;mso-ignore:colspan'></td>
 </tr>

 <tr height=51 style='height:38.25pt'>
  <td height=51 style='height:38.25pt'></td>
  <td class=xl36>Time Period</td>
  <td class=xl37 width=120 style='border-left:none;width:90pt'>Current ERP
  Rates (per PCU)</td>
  <td class=xl37 width=120 style='border-left:none;width:90pt'>Ave <rw:field id="cf_mmyy_1" src="cf_mmyy"> &Field </rw:field> Speeds(kph)</td>
  <td class=xl37 width=110 style='border-left:none;width:83pt'>Proposed Change</td>
  <td class=xl37 width=119 style='border-left:none;width:89pt'>Proposed
  Rates (per PCU)</td>
  <td colspan=2 style='mso-ignore:colspan'></td>
 </tr>

<rw:foreach id="G_AYE" src="G_AYE">
 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td class=xl24><rw:field id="TIME_PERIOD" src="TIME_PERIOD"> &Field </rw:field></td>
  <td class=xl41 style='border-left:none' x:num><rw:field id="RATE1" src="RATE1"> &Field </rw:field>
  </td>
  <td class=xl43><rw:field id="SPEED1" src="SPEED1"> &Field </rw:field></td>
  <td class=xl41 style='border-left:none'><rw:field id="PROS_CHANGE1_TXT" src="PROS_CHANGE1_TXT"> &Field </rw:field></td>
  <td class=xl43 x:num><rw:field id="PROS_RATE1" src="PROS_RATE1"> &Field </rw:field></td>
  <td colspan=2 style='mso-ignore:colspan'></td>
 </tr>
</rw:foreach>

 <tr height=34 style='height:25.5pt;mso-xlrowspan:2'>
  <td height=34 colspan=8 style='height:25.5pt;mso-ignore:colspan'></td>
 </tr>

 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td colspan=4 class=xl44>TABLE 2 - CTE AVERAGE SPEEDS in <rw:field id="cf_mmyy_2" src="cf_mmyy"> &Field </rw:field></td>
  <td colspan=3 style='mso-ignore:colspan'></td>
 </tr>

 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=8 style='height:12.75pt;mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td class=xl39>Time Period</td>

 <rw:foreach id="g_cte_stretch" src="g_cte_stretch">
  <td class=xl39 style='border-left:none'><rw:field id="stretch4" src="stretch4"> &Field </rw:field></td>
  <td class=xl39 style='border-left:none'><rw:field id="stretch5" src="stretch5"> &Field </rw:field></td>
  <td class=xl39 style='border-left:none'><rw:field id="stretch6" src="stretch6"> &Field </rw:field></td>
 </rw:foreach>

  <td colspan=3 style='mso-ignore:colspan'></td>
 </tr>

 <rw:foreach id="G_CTE" src="G_CTE">
 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td class=xl26 style='border-top:none'><rw:field id="TIME_PERIOD1" src="TIME_PERIOD1"> &Field </rw:field></td>
  <td class=xl26 style='border-top:none;border-left:none'><rw:field id="SPEED2" src="SPEED2"> &Field </rw:field></td>
  <td class=xl26 style='border-top:none;border-left:none'><rw:field id="SPEED3" src="SPEED3"> &Field </rw:field></td>
  <td class=xl26 style='border-top:none;border-left:none'><rw:field id="AVG_SPEED" src="AVG_SPEED"> &Field </rw:field></td>
  <td colspan=3 style='mso-ignore:colspan'></td>
 </tr>
 </rw:foreach>

 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td colspan=4 class=xl40 style='mso-ignore:colspan'></td>
  <td colspan=3 style='mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=8 style='height:12.75pt;mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td colspan=7 class=xl44>TABLE 3 - CTE</td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=8 style='height:12.75pt;mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td class=xl29>Time Period</td>
  <td colspan=3 class=xl30 align=center width=332 style='mso-ignore:colspan;
  border-right:.5pt solid black;width:250pt'>Gantry north of Braddell Rd</td>
  <td colspan=3 class=xl31 align=center style='mso-ignore:colspan;border-right:
  .5pt solid black'>3 gantries south of Braddell Rd</td>
 </tr>
 <tr height=51 style='height:38.25pt'>
  <td height=51 style='height:38.25pt'></td>
  <td class=xl33>&nbsp;</td>
  <td class=xl37 width=120 style='border-top:none;border-left:none;width:90pt'>Current
  ERP Rates (per PCU)</td>
  <td class=xl37 width=102 style='border-top:none;border-left:none;width:77pt'>Proposed
  Change</td>
  <td class=xl37 width=110 style='border-top:none;border-left:none;width:83pt'>Proposed
  rates (per PCU)</td>
  <td class=xl37 width=120 style='border-top:none;border-left:none;width:90pt'>Current
  ERP rates (per PCU)</td>
  <td class=xl37 width=86 style='border-top:none;border-left:none;width:65pt'>Proposed
  Change</td>
  <td class=xl37 width=109 style='border-top:none;border-left:none;width:82pt'>Proposed
  rates (per PCU)</td>
 </tr>

 <rw:foreach id="G_CTE_1" src="G_CTE">
 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td class=xl26><rw:field id="TIME_PERIOD1_0" src="TIME_PERIOD1"> &Field </rw:field></td>
  <td class=xl41 style='border-left:none' x:num><rw:field id="RATE2" src="RATE2"> &Field </rw:field></td>
  <td class=xl41 style='border-left:none'><rw:field id="PROS_CHANGE1_TXT1" src="PROS_CHANGE1_TXT1"> &Field </rw:field></td>
  <td class=xl43 x:num><rw:field id="PROS_RATE2" src="PROS_RATE2"> &Field </rw:field></td>
  <td class=xl41 style='border-left:none' x:num><rw:field id="RATE3" src="RATE3"> &Field </rw:field></td>
  <td class=xl41 style='border-left:none'><rw:field id="PROS_CHANGE2_TXT" src="PROS_CHANGE2_TXT"> &Field </rw:field></td>
  <td class=xl43 x:num><rw:field id="PROS_RATE3" src="PROS_RATE3"> &Field </rw:field></td>
 </tr>

 </rw:foreach>

 <tr height=34 style='height:25.5pt;mso-xlrowspan:2'>
  <td height=34 colspan=8 style='height:25.5pt;mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td colspan=5 class=xl44>TABLE 4<span style="mso-spacerun: yes">  </span>-
  PIE (KALLANG BAHRU)</td>
  <td colspan=2 style='mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=8 style='height:12.75pt;mso-ignore:colspan'></td>
 </tr>
 <tr height=51 style='height:38.25pt'>
  <td height=51 style='height:38.25pt'></td>
  <td class=xl35 width=96 style='width:72pt'>Time Period</td>
  <td class=xl37 width=120 style='border-left:none;width:90pt'>Current ERP
  Rates (per PCU)</td>
  <td class=xl37 width=120 style='border-left:none;width:90pt'>Ave <rw:field id="cf_mmyy_4" src="cf_mmyy"> &Field </rw:field> Speeds(kph)</td>
  <td class=xl37 width=110 style='border-left:none;width:83pt'>Proposed Change</td>
  <td class=xl37 width=119 style='border-left:none;width:89pt'>Proposed
  Rates (per PCU)</td>
  <td colspan=2 style='mso-ignore:colspan'></td>
 </tr>

<rw:foreach id="G_PIE1" src="G_PIE1">

 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td class=xl26><rw:field id="TIME_PERIOD2" src="TIME_PERIOD2"> &Field </rw:field></td>
  <td class=xl41 style='border-left:none' x:num><rw:field id="RATE4" src="RATE4"> &Field </rw:field></td>
  <td class=xl43><rw:field id="AVG_SPEED2" src="SPEED4"> &Field </rw:field></td>
  <td class=xl41 style='border-left:none'><rw:field id="PROS_CHANGE1_TXT2" src="PROS_CHANGE1_TXT2"> &Field </rw:field></td>
  <td class=xl43 x:num><rw:field id="PROS_RATE4" src="PROS_RATE4"> &Field </rw:field></td>
  <td colspan=2 style='mso-ignore:colspan'></td>
 </tr>

</rw:foreach>

 <tr height=34 style='height:25.5pt;mso-xlrowspan:2'>
  <td height=34 colspan=8 style='height:25.5pt;mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td colspan=5 class=xl44>TABLE 5<span style="mso-spacerun: yes">  </span>-
  PIE (SLIP ROAD INTO CTE)</td>
  <td colspan=2 style='mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=8 style='height:12.75pt;mso-ignore:colspan'></td>
 </tr>
 <tr height=51 style='height:38.25pt'>
  <td height=51 style='height:38.25pt'></td>
  <td class=xl35 width=96 style='width:72pt'>Time Period</td>
  <td class=xl37 width=120 style='border-left:none;width:90pt'>Current ERP
  Rates (per PCU)</td>
  <td class=xl37 width=110 style='border-left:none;width:83pt'>Proposed Change</td>
  <td class=xl37 width=119 style='border-left:none;width:89pt'>Proposed
  Rates (per PCU)</td>
  <td colspan=2 style='mso-ignore:colspan'></td>
 </tr>

<rw:foreach id="G_PIE2" src="G_PIE2">
 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td class=xl26><rw:field id="TIME_PERIOD3" src="TIME_PERIOD3"> &Field </rw:field></td>
  <td class=xl41 style='border-left:none' x:num><rw:field id="RATE5" src="RATE5"> &Field </rw:field></td>
  <td class=xl41 style='border-left:none'><rw:field id="PROS_CHANGE1_TXT3" src="PROS_CHANGE1_TXT3"> &Field </rw:field></td>
  <td class=xl43 x:num><rw:field id="PROS_RATE5" src="PROS_RATE5"> &Field </rw:field></td>
  <td colspan=2 style='mso-ignore:colspan'></td>
 </tr>
</rw:foreach>

 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=8 style='height:12.75pt;mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td colspan=5 class=xl44>TABLE 6 - PIE (ADAM)</td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=8 style='height:12.75pt;mso-ignore:colspan'></td>
 </tr>
 <tr height=51 style='height:38.25pt'>
  <td height=51 style='height:38.25pt'></td>
  <td class=xl35 width=96 style='width:72pt'>Time Period</td>
  <td class=xl37 width=120 style='border-left:none;width:90pt'>Current ERP
  Rates (per PCU)</td>
  <td class=xl37 width=120 style='border-left:none;width:90pt'>Ave <rw:field id="cf_mmyy_6" src="cf_mmyy"> &Field </rw:field> Speeds(kph)</td>
  <td class=xl37 width=110 style='border-left:none;width:83pt'>Proposed Change</td>
  <td class=xl37 width=119 style='border-left:none;width:89pt'>Proposed
  Rates (per PCU)</td>
  <td colspan=2 style='mso-ignore:colspan'></td>
 </tr>

<rw:foreach id="G_PIE3" src="G_PIE3">

 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td class=xl26><rw:field id="TIME_PERIOD4" src="TIME_PERIOD4"> &Field </rw:field></td>
  <td class=xl24 style='border-left:none' x:num><rw:field id="RATE6" src="RATE6"> &Field </rw:field></td>
  <td class=xl25><rw:field id="SPEED6" src="SPEED6"> &Field </rw:field></td>
  <td class=xl24 style='border-left:none'><rw:field id="PROS_CHANGE1_TXT4" src="PROS_CHANGE1_TXT4"> &Field </rw:field></td>
  <td class=xl25 x:num><rw:field id="PROS_RATE6" src="PROS_RATE6"> &Field </rw:field></td>
  <td colspan=2 style='mso-ignore:colspan'></td>
 </tr>
</rw:foreach>

 <tr height=34 style='height:25.5pt;mso-xlrowspan:2'>
  <td height=34 colspan=8 style='height:25.5pt;mso-ignore:colspan'></td>
 </tr>

 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td colspan=4 class=xl44>TABLE 7 - ECP AVERAGE SPEEDS in <rw:field id="cf_mmyy_7" src="cf_mmyy"> &Field </rw:field></td>
  <td colspan=3 style='mso-ignore:colspan'></td>
 </tr>

 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=8 style='height:12.75pt;mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td class=xl39>Time Period</td>

 <rw:foreach id="g_ecp_stretch" src="g_ecp_stretch">
  <td class=xl39 style='border-left:none'><rw:field id="stretch1" src="stretch1"> &Field </rw:field></td>
  <td class=xl39 style='border-left:none'><rw:field id="stretch2" src="stretch2"> &Field </rw:field></td>
  <td class=xl39 style='border-left:none'><rw:field id="stretch3" src="stretch3"> &Field </rw:field></td>
 </rw:foreach>

  <td colspan=3 style='mso-ignore:colspan'></td>
 </tr>

<rw:foreach id="G_ECP" src="G_ECP">
 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td class=xl26 style='border-top:none'><rw:field id="TIME_PERIOD5" src="TIME_PERIOD5"> &Field </rw:field></td>
  <td class=xl26 style='border-top:none;border-left:none'><rw:field id="SPEED7" src="SPEED7"> &Field </rw:field></td>
  <td class=xl26 style='border-top:none;border-left:none'><rw:field id="SPEED8" src="SPEED8"> &Field </rw:field></td>
  <td class=xl26 style='border-top:none;border-left:none'><rw:field id="AVG_SPEED1" src="AVG_SPEED1"> &Field </rw:field></td>
  <td colspan=3 style='mso-ignore:colspan'></td>
 </tr>
</rw:foreach>

 <tr height=34 style='height:25.5pt;mso-xlrowspan:2'>
  <td height=34 colspan=8 style='height:25.5pt;mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td colspan=7 class=xl44>TABLE 8 - ECP</td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=8 style='height:12.75pt;mso-ignore:colspan'></td>
 </tr>

 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td class=xl29>Time Period</td>
  <td colspan=3 class=xl31 align=center style='mso-ignore:colspan;border-right:
  .5pt solid black'>ECP (Fort Road)</td>
  <td colspan=3 class=xl31 align=center style='mso-ignore:colspan;border-right:
  .5pt solid black'>ECP (Ophir Road)</td>
 </tr>

 <tr height=51 style='height:38.25pt'>
  <td height=51 style='height:38.25pt'></td>
  <td class=xl27>&nbsp;</td>
  <td class=xl37 width=120 style='border-top:none;border-left:none;width:90pt'>Current
  ERP Rates (per PCU)</td>
  <td class=xl37 width=102 style='border-top:none;border-left:none;width:77pt'>Proposed
  Change</td>
  <td class=xl37 width=110 style='border-top:none;border-left:none;width:83pt'>Proposed
  rates (per PCU)</td>
  <td class=xl37 width=119 style='border-top:none;border-left:none;width:89pt'>Current
  ERP rates (per PCU)</td>
  <td class=xl37 width=86 style='border-top:none;border-left:none;width:65pt'>Proposed
  Change</td>
  <td class=xl37 width=109 style='border-top:none;border-left:none;width:82pt'>Proposed
  rates (per PCU)</td>
 </tr>

<rw:foreach id="G_ECP_0" src="G_ECP">

 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td class=xl26><rw:field id="TIME_PERIOD5_0" src="TIME_PERIOD5"> &Field </rw:field></td>
  <td class=xl41 style='border-left:none' x:num><rw:field id="RATE7" src="RATE7"> &Field </rw:field></td>
  <td class=xl41 style='border-left:none'><rw:field id="PROS_CHANGE1_TXT5" src="PROS_CHANGE1_TXT5"> &Field </rw:field></td>
  <td class=xl43 x:num><rw:field id="PROS_RATE7" src="PROS_RATE7"> &Field </rw:field></td>
  <td class=xl41 style='border-left:none' x:num><rw:field id="RATE8" src="RATE8"> &Field </rw:field></td>
  <td class=xl41 style='border-left:none'><rw:field id="PROS_CHANGE2_TXT1" src="PROS_CHANGE2_TXT1"> &Field </rw:field></td>
  <td class=xl43 x:num><rw:field id="PROS_RATE8" src="PROS_RATE8"> &Field </rw:field></td>
 </tr>

</rw:foreach>

 <tr height=34 style='height:25.5pt;mso-xlrowspan:2'>
  <td height=34 colspan=8 style='height:25.5pt;mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td colspan=5 class=xl45>RADIAL ROAD</td>
  <td colspan=2 style='mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=8 style='height:12.75pt;mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td colspan=5 class=xl44>TABLE 9<span style="mso-spacerun: yes">  </span>-
  BENDEMEER ROAD</td>
  <td colspan=2 style='mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=8 style='height:12.75pt;mso-ignore:colspan'></td>
 </tr>
 <tr height=34 style='height:25.5pt'>
  <td height=34 style='height:25.5pt'></td>
  <td class=xl35 width=96 style='width:72pt'>Time Period</td>
  <td class=xl37 width=120 style='border-left:none;width:90pt'>Current ERP
  Rates (per PCU)</td>
  <td class=xl37 width=120 style='border-left:none;width:90pt'>Ave <rw:field id="cf_mmyy_9" src="cf_mmyy"> &Field </rw:field> Speeds(kph)</td>
  <td class=xl37 width=110 style='border-left:none;width:83pt'>Proposed Change</td>
  <td class=xl37 width=119 style='border-left:none;width:89pt'>Proposed
  rates (per PCU)</td>
  <td colspan=2 style='mso-ignore:colspan'></td>
 </tr>

<rw:foreach id="G_BENDEMEER" src="G_BENDEMEER">

 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td class=xl26><rw:field id="TIME_PERIOD6" src="TIME_PERIOD6"> &Field </rw:field></td>
  <td class=xl41 style='border-left:none' x:num><rw:field id="RATE9" src="RATE9"> &Field </rw:field></td>
  <td class=xl43><rw:field id="SPEED9" src="SPEED9"> &Field </rw:field></td>
  <td class=xl41 style='border-left:none'><rw:field id="PROS_CHANGE1_TXT6" src="PROS_CHANGE1_TXT6"> &Field </rw:field></td>
  <td class=xl43 x:num><rw:field id="PROS_RATE9" src="PROS_RATE9"> &Field </rw:field></td>
  <td colspan=2 style='mso-ignore:colspan'></td>
 </tr>

</rw:foreach>

 <tr height=34 style='height:25.5pt;mso-xlrowspan:2'>
  <td height=34 colspan=8 style='height:25.5pt;mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td colspan=5 class=xl44>TABLE 10 - KALLANG ROAD</td>
  <td colspan=2 style='mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=8 style='height:12.75pt;mso-ignore:colspan'></td>
 </tr>
 <tr height=34 style='height:25.5pt'>
  <td height=34 style='height:25.5pt'></td>
  <td class=xl35 width=96 style='width:72pt'>Time Period</td>
  <td class=xl37 width=120 style='border-left:none;width:90pt'>Current ERP
  Rates (per PCU)</td>
  <td class=xl37 width=120 style='border-left:none;width:90pt'>Ave <rw:field id="cf_mmyy_10" src="cf_mmyy"> &Field </rw:field> Speeds(kph)</td>
  <td class=xl37 width=110 style='border-left:none;width:83pt'>Proposed Change</td>
  <td class=xl37 width=119 style='border-left:none;width:89pt'>Proposed
  rates (per PCU)</td>
  <td colspan=2 style='mso-ignore:colspan'></td>
 </tr>

<rw:foreach id="G_KALLANG" src="G_KALLANG">
 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td class=xl26><rw:field id="TIME_PERIOD7" src="TIME_PERIOD7"> &Field </rw:field></td>
  <td class=xl41 style='border-left:none' x:num><rw:field id="RATE10" src="RATE10"> &Field </rw:field></td>
  <td class=xl43><rw:field id="SPEED10" src="SPEED10"> &Field </rw:field></td>
  <td class=xl41 style='border-left:none'><rw:field id="PROS_CHANGE1_TXT7" src="PROS_CHANGE1_TXT7"> &Field </rw:field></td>
  <td class=xl43 x:num><rw:field id="PROS_RATE10" src="PROS_RATE10"> &Field </rw:field></td>
  <td colspan=2 style='mso-ignore:colspan'></td>
 </tr>
</rw:foreach>

 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=8 style='height:12.75pt;mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td colspan=5 class=xl44>TABLE 11 - THOMSON ROAD</td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=3 style='height:12.75pt;mso-ignore:colspan'></td>
  <td class=xl28></td>
  <td colspan=4 style='mso-ignore:colspan'></td>
 </tr>
 <tr height=34 style='height:25.5pt'>
  <td height=34 style='height:25.5pt'></td>
  <td class=xl35 width=96 style='width:72pt'>Time Period</td>
  <td class=xl37 width=120 style='border-left:none;width:90pt'>Current ERP
  Rates (per PCU)</td>
  <td class=xl37 width=120 style='border-left:none;width:90pt'>Ave <rw:field id="cf_mmyy_11" src="cf_mmyy"> &Field </rw:field> Speeds(kph)</td>
  <td class=xl37 width=110 style='border-left:none;width:83pt'>Proposed Change</td>
  <td class=xl37 width=119 style='border-left:none;width:89pt'>Proposed
  rates (per PCU)</td>
  <td colspan=2 style='mso-ignore:colspan'></td>
 </tr>

<rw:foreach id="G_THOMSON" src="G_THOMSON">

 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td class=xl26><rw:field id="TIME_PERIOD8" src="TIME_PERIOD8"> &Field </rw:field></td>
  <td class=xl24 style='border-left:none' x:num> <rw:field id="RATE11" src="RATE11"> &Field </rw:field></td>
  <td class=xl25><rw:field id="SPEED11" src="SPEED11"> &Field </rw:field></td>
  <td class=xl24 style='border-left:none'><rw:field id="PROS_CHANGE1_TXT8" src="PROS_CHANGE1_TXT8"> &Field </rw:field></td>
  <td class=xl25 x:num><rw:field id="RPOS_RATE11" src="PROS_RATE11"> &Field </rw:field></td>
  <td colspan=2 style='mso-ignore:colspan'></td>
 </tr>
</rw:foreach>

 <tr height=34 style='height:25.5pt;mso-xlrowspan:2'>
  <td height=34 colspan=8 style='height:25.5pt;mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td colspan=5 class=xl44>TABLE 12 - DUNEARN ROAD</td>
  <td colspan=2 style='mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=8 style='height:12.75pt;mso-ignore:colspan'></td>
 </tr>
 <tr height=34 style='height:25.5pt'>
  <td height=34 style='height:25.5pt'></td>
  <td class=xl34>Time Period</td>
  <td class=xl37 width=120 style='border-left:none;width:90pt'>Current ERP
  Rates (per PCU)</td>
  <td class=xl37 width=120 style='border-left:none;width:90pt'>Ave <rw:field id="cf_mmyy_12" src="cf_mmyy"> &Field </rw:field> Speeds(kph)</td>
  <td class=xl37 width=110 style='border-left:none;width:83pt'>Proposed Change</td>
  <td class=xl37 width=119 style='border-left:none;width:89pt'>Proposed
  rates (per PCU)</td>
  <td colspan=2 style='mso-ignore:colspan'></td>
 </tr>

<rw:foreach id="G_DUNEARN" src="G_DUNEARN">

 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td class=xl26><rw:field id="TIME_PERIOD9" src="TIME_PERIOD9"> &Field </rw:field></td>
  <td class=xl41 style='border-left:none' x:num><rw:field id="RATE12" src="RATE12"> &Field </rw:field></td>
  <td class=xl43><rw:field id="SPEED12" src="SPEED12"> &Field </rw:field></td>
  <td class=xl41 style='border-left:none'><rw:field id="PROS_CHANGE1_TXT9" src="PROS_CHANGE1_TXT9"> &Field </rw:field></span></td>
  <td class=xl43 x:num><rw:field id="PROS_RATE12" src="PROS_RATE12"> &Field </rw:field></td>
  <td colspan=2 style='mso-ignore:colspan'></td>
 </tr>
</rw:foreach>

 <tr height=34 style='height:25.5pt;mso-xlrowspan:2'>
  <td height=34 colspan=8 style='height:25.5pt;mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td colspan=5 class=xl44>TABLE 13 - RESTRICTED ZONE(CBD) ON WEEKDAYS</td>
  <td colspan=2 style='mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=8 style='height:12.75pt;mso-ignore:colspan'></td>
 </tr>

 <tr height=34 style='height:25.5pt'>
  <td height=34 style='height:25.5pt'></td>
  <td class=xl35 width=96 style='width:72pt'>Time Period</td>
  <td class=xl37 width=120 style='border-left:none;width:90pt'>Current ERP
  Rates (per PCU)</td>
  <td class=xl37 width=120 style='border-left:none;width:90pt'>Ave <rw:field id="cf_mmyy_13" src="cf_mmyy"> &Field </rw:field> Speeds(kph)</td>
  <td class=xl37 width=110 style='border-left:none;width:83pt'>Proposed Change</td>
  <td class=xl37 width=119 style='border-left:none;width:89pt'>Proposed
  rates (per PCU)</td>
  <td colspan=2 style='mso-ignore:colspan'></td>
 </tr>

<rw:foreach id="G_RZ_CBD_W" src="G_RZ_CBD_W">
 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td class=xl26><rw:field id="TIME_PERIOD10" src="TIME_PERIOD10"> &Field </rw:field></td>
  <td class=xl41 style='border-left:none' x:num><rw:field id="RATE13" src="RATE13"> &Field </rw:field></td>
  <td class=xl43><rw:field id="SPEED13" src="SPEED13"> &Field </rw:field></td>
  <td class=xl41 style='border-left:none'><rw:field id="PROS_CHANGE1_TXT10" src="PROS_CHANGE1_TXT10"> &Field </rw:field></td>
  <td class=xl43 x:num><rw:field id="PROS_RATE13" src="PROS_RATE13"> &Field </rw:field></td>
  <td colspan=2 style='mso-ignore:colspan'></td>
 </tr>
</rw:foreach>

<tr height=34 style='height:25.5pt;mso-xlrowspan:2'>
  <td height=34 colspan=8 style='height:25.5pt;mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td colspan=5 class=xl44>TABLE 14 - RESTRICTED ZONE(NIC) ON WEEKDAYS</td>
  <td colspan=2 style='mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=8 style='height:12.75pt;mso-ignore:colspan'></td>
 </tr>

 <tr height=34 style='height:25.5pt'>
  <td height=34 style='height:25.5pt'></td>
  <td class=xl35 width=96 style='width:72pt'>Time Period</td>
  <td class=xl37 width=120 style='border-left:none;width:90pt'>Current ERP
  Rates (per PCU)</td>
  <td class=xl37 width=120 style='border-left:none;width:90pt'>Ave <rw:field id="cf_mmyy_14" src="cf_mmyy"> &Field </rw:field> Speeds(kph)</td>
  <td class=xl37 width=110 style='border-left:none;width:83pt'>Proposed Change</td>
  <td class=xl37 width=119 style='border-left:none;width:89pt'>Proposed
  rates (per PCU)</td>
  <td colspan=2 style='mso-ignore:colspan'></td>
 </tr>

<rw:foreach id="G_RZ_NIC_W" src="G_RZ_NIC_W">
 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td class=xl26><rw:field id="TIME_PERIOD11" src="TIME_PERIOD11"> &Field </rw:field></td>
  <td class=xl41 style='border-left:none' x:num><rw:field id="RATE14" src="RATE14"> &Field </rw:field></td>
  <td class=xl43><rw:field id="SPEED14" src="SPEED14"> &Field </rw:field></td>
  <td class=xl41 style='border-left:none'><rw:field id="PROS_CHANGE1_TXT11" src="PROS_CHANGE1_TXT11"> &Field </rw:field></td>
  <td class=xl43 x:num><rw:field id="PROS_RATE14" src="PROS_RATE14"> &Field </rw:field></td>
  <td colspan=2 style='mso-ignore:colspan'></td>
 </tr>
</rw:foreach>

<tr height=34 style='height:25.5pt;mso-xlrowspan:2'>
  <td height=34 colspan=8 style='height:25.5pt;mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td colspan=5 class=xl44>TABLE 15 - RESTRICTED ZONE(CBD) ON SATURDAYS</td>
  <td colspan=2 style='mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=8 style='height:12.75pt;mso-ignore:colspan'></td>
 </tr>

 <tr height=34 style='height:25.5pt'>
  <td height=34 style='height:25.5pt'></td>
  <td class=xl35 width=96 style='width:72pt'>Time Period</td>
  <td class=xl37 width=120 style='border-left:none;width:90pt'>Current ERP
  Rates (per PCU)</td>
  <td class=xl37 width=120 style='border-left:none;width:90pt'>Ave <rw:field id="cf_mmyy_15" src="cf_mmyy"> &Field </rw:field> Speeds(kph)</td>
  <td class=xl37 width=110 style='border-left:none;width:83pt'>Proposed Change</td>
  <td class=xl37 width=119 style='border-left:none;width:89pt'>Proposed
  rates (per PCU)</td>
  <td colspan=2 style='mso-ignore:colspan'></td>
 </tr>

<rw:foreach id="G_RZ_CBD_S" src="G_RZ_CBD_S">
 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td class=xl26><rw:field id="TIME_PERIOD12" src="TIME_PERIOD12"> &Field </rw:field></td>
  <td class=xl41 style='border-left:none' x:num><rw:field id="RATE15" src="RATE15"> &Field </rw:field></td>
  <td class=xl43><rw:field id="SPEED15" src="SPEED15"> &Field </rw:field></td>
  <td class=xl41 style='border-left:none'><rw:field id="PROS_CHANGE1_TXT12" src="PROS_CHANGE1_TXT12"> &Field </rw:field></td>
  <td class=xl43 x:num><rw:field id="PROS_RATE15" src="PROS_RATE15"> &Field </rw:field></td>
  <td colspan=2 style='mso-ignore:colspan'></td>
 </tr>
</rw:foreach>

<tr height=34 style='height:25.5pt;mso-xlrowspan:2'>
  <td height=34 colspan=8 style='height:25.5pt;mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td colspan=5 class=xl44>TABLE 16 - RESTRICTED ZONE(NIC) ON SATURDAYS</td>
  <td colspan=2 style='mso-ignore:colspan'></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=8 style='height:12.75pt;mso-ignore:colspan'></td>
 </tr>

 <tr height=34 style='height:25.5pt'>
  <td height=34 style='height:25.5pt'></td>
  <td class=xl35 width=96 style='width:72pt'>Time Period</td>
  <td class=xl37 width=120 style='border-left:none;width:90pt'>Current ERP
  Rates (per PCU)</td>
  <td class=xl37 width=120 style='border-left:none;width:90pt'>Ave <rw:field id="cf_mmyy_16" src="cf_mmyy"> &Field </rw:field> Speeds(kph)</td>
  <td class=xl37 width=110 style='border-left:none;width:83pt'>Proposed Change</td>
  <td class=xl37 width=119 style='border-left:none;width:89pt'>Proposed
  rates (per PCU)</td>
  <td colspan=2 style='mso-ignore:colspan'></td>
 </tr>

<rw:foreach id="G_RZ_NIC_S" src="G_RZ_NIC_S">
 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td class=xl26><rw:field id="TIME_PERIOD14" src="TIME_PERIOD14"> &Field </rw:field></td>
  <td class=xl41 style='border-left:none' x:num><rw:field id="RATE16" src="RATE16"> &Field </rw:field></td>
  <td class=xl43><rw:field id="SPEED16" src="SPEED16"> &Field </rw:field></td>
  <td class=xl41 style='border-left:none'><rw:field id="PROS_CHANGE1_TXT13" src="PROS_CHANGE1_TXT13"> &Field </rw:field></td>
  <td class=xl43 x:num><rw:field id="PROS_RATE16" src="PROS_RATE16"> &Field </rw:field></td>
  <td colspan=2 style='mso-ignore:colspan'></td>
 </tr>
</rw:foreach>

 <tr height=51 style='height:38.25pt;mso-xlrowspan:3'>
  <td height=51 colspan=8 style='height:38.25pt;mso-ignore:colspan'></td>
 </tr>

 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td colspan=5 class=xl44>TABLE 17-SUMMARY OF RECOMMENDED CHANGES FOR 
 <rw:field id="cf_mmyy_sum" src="cf_mmyy"> &Field </rw:field> RATE REVIEW</td>
  <td colspan=2 style='mso-ignore:colspan'></td>
 </tr>

 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=8 style='height:12.75pt;mso-ignore:colspan'></td>
 </tr>
 <tr height=51 style='height:38.25pt'>
  <td height=51 style='height:38.25pt'></td>

  <td colspan=3 class=xl37 style='border-top:.5pt solid black'>Gantry Location</td>

  <td class=xl37 style='border-top:.5pt solid black'>Time Period</td>
  
  <td class=xl37 width=102 style='border-left:none;width:77pt'
  x:str="Current ERP Rates ">Current ERP Rates </td>
  <td class=xl37 width=110 style='border-left:none;width:83pt'>Recommended
  Change<span style="mso-spacerun: yes"></span>(per PCU)</td>
  <td class=xl38 width=119 style='width:89pt'>Recommended Rates<span
  style="mso-spacerun: yes"></span>(per PCU)</td>
  <td colspan=2 style='mso-ignore:colspan'></td>
 </tr>

<rw:foreach id="G_GANTRY_SUM" src="G_GANTRY_SUM">
 <tr height=17 style='height:12.75pt'>
  <td height=17 style='height:12.75pt'></td>
  <td colspan=3 class=xl24 align=center 
  style='border-right:.5pt solid black;border-left:.5pt solid black'>
  <rw:field id="GANTRY_LOC" src="GANTRY_LOC"> &Field </rw:field></td>
  <td class=xl24 style='border-left:none'><rw:field id="TIME_PERIOD13" src="TIME_PERIOD13"> &Field </rw:field></td>
  <td class=xl24 style='border-left:none' x:num><rw:field id="RATE" src="RATE"> &Field </rw:field></td>
  <td class=xl24 style='border-left:none'><rw:field id="PROS_CHANGE_TXT" src="PROS_CHANGE_TXT"> &Field </rw:field></td>
  <td class=xl25 x:num><rw:field id="PROS_RATE" src="PROS_RATE"> &Field </rw:field></td>
  <td colspan=2 style='mso-ignore:colspan'></td>
 </tr>
</rw:foreach>

 <![if supportMisalignedColumns]>
 <tr height=0 style='display:none'>
  <td width=64 style='width:48pt'></td>
  <td width=96 style='width:72pt'></td>
  <td width=120 style='width:90pt'></td>
  <td width=102 style='width:77pt'></td>
  <td width=110 style='width:83pt'></td>
  <td width=119 style='width:89pt'></td>
  <td width=86 style='width:65pt'></td>
  <td width=109 style='width:82pt'></td>
 </tr>
 <![endif]>
</table>

</body>

</html>

</rw:report>
