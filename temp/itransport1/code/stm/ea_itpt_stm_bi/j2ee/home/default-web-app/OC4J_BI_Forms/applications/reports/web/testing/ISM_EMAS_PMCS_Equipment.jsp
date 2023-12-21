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
<report name="PMCS EQUIPMENTS" DTDVersion="9.0.2.0.10"
 beforeReportTrigger="beforereport">
  <xmlSettings xmlTag="PMCS EQUIPMENTS" xmlPrologType="text">
  <![CDATA[<?xml version="1.0" encoding="&Encoding"?>]]>
  </xmlSettings>
  <data>
    <userParameter name="starttime" datatype="character" width="4"
     precision="10" inputMask="DD/MM/RRRR HH24MI" defaultWidth="0"
     defaultHeight="0"/>
    <userParameter name="endtime" datatype="character" width="4"
     precision="10" inputMask="DD/MM/RRRR HH24MI" defaultWidth="0"
     defaultHeight="0"/>
    <userParameter name="startdate" datatype="date" precision="10"
     inputMask="DD/MM/RRRR HH24MI" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="enddate" datatype="date" precision="10"
     inputMask="DD/MM/RRRR HH24MI" validationTrigger="enddatevalidtrigger"
     defaultWidth="0" defaultHeight="0"/>
    <userParameter name="equipIDs" datatype="character" width="300"
     precision="10" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="equipAttribs" datatype="character" width="300"
     precision="10" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="requestor" datatype="character" width="50"
     precision="10" defaultWidth="0" defaultHeight="0"/>
    <dataSource name="Q_1">
      <select>
      <![CDATA[SELECT EQUIP_ID, TO_CHAR(DATE_TIME,'dd/mm/yyy') AS DATE_TIME, TO_CHAR(DATE_TIME,'hh24:mi:ss') AS GETTIME, EQUIP_ATTRIB AS ATTRIBUTE_TYPE, EQUIP_VALUE
FROM EMAS_PMCS_EQUIP_REP
ORDER BY DATE_TIME ASC]]>
      </select>
      <displayInfo x="1.94983" y="0.35266" width="1.13330" height="0.27637"/>
      <group name="G_GETTIME">
        <displayInfo x="1.88342" y="1.12903" width="1.48047" height="1.79785"
        />
        <dataItem name="GETTIME" datatype="vchar2" columnOrder="22" width="8"
         defaultWidth="80000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Gettime">
          <dataDescriptor
           expression="TO_CHAR ( DATE_TIME , &apos;hh24:mi:ss&apos; )"
           descriptiveExpression="GETTIME" order="3" width="8"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="EQUIP_VALUE" datatype="vchar2" columnOrder="21"
         width="200" defaultWidth="30000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Val">
          <xmlSettings xmlTag="VAL"/>
          <dataDescriptor expression="EQUIP_VALUE"
           descriptiveExpression="EQUIP_VALUE" order="5" width="200"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="ATTRIBUTE_TYPE" datatype="vchar2" columnOrder="20"
         width="3" defaultWidth="30000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Attribute Type">
          <dataDescriptor expression="EQUIP_ATTRIB"
           descriptiveExpression="ATTRIBUTE_TYPE" order="4" width="3"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="DATE_TIME" datatype="vchar2" columnOrder="18"
         width="9" defaultWidth="90000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Date Time">
          <dataDescriptor
           expression="TO_CHAR ( DATE_TIME , &apos;dd/mm/yyy&apos; )"
           descriptiveExpression="DATE_TIME" order="2" width="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="EQUIP_ID" datatype="vchar2" columnOrder="19"
         width="20" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Equip Id">
          <dataDescriptor expression="EQUIP_ID"
           descriptiveExpression="EQUIP_ID" order="1" width="20"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <formula name="CF_loc" source="cf_locformula" datatype="character"
         width="200" precision="10" defaultWidth="120000"
         defaultHeight="10000" columnFlags="16" defaultLabel="Cf Loc"
         breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
      </group>
    </dataSource>
    <dataSource name="Q_SUMMARY">
      <select canParse="no">
      <![CDATA[SELECT START_TIME, END_TIME, EQUIP_ID, EQUIP_ATTRIB, (CASE 
WHEN EQUIP_CHANGES IS NULL THEN '0'
ELSE EQUIP_CHANGES
END) AS EQUIP_CHANGES 
FROM EMAS_PMCS_EQUIP_REP_SUM
WHERE EQUIP_ATTRIB NOT LIKE 'ds%'
ORDER BY EQUIP_ID ASC]]>
      </select>
      <displayInfo x="4.29602" y="0.36450" width="1.31873" height="0.19995"/>
      <group name="G_START_TIME">
        <displayInfo x="4.20081" y="1.11658" width="1.53589" height="1.11426"
        />
        <dataItem name="START_TIME" datatype="vchar2" columnOrder="24"
         width="20" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Start Time">
          <dataDescriptor expression="START_TIME"
           descriptiveExpression="START_TIME" order="1" width="20"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="END_TIME" datatype="vchar2" columnOrder="25"
         width="20" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="End Time">
          <dataDescriptor expression="END_TIME"
           descriptiveExpression="END_TIME" order="2" width="20"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="EQUIP_ID1" datatype="vchar2" columnOrder="26"
         width="20" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Equip Id1">
          <dataDescriptor expression="EQUIP_ID"
           descriptiveExpression="EQUIP_ID" order="3" width="20"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="EQUIP_ATTRIB" datatype="vchar2" columnOrder="27"
         width="256" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Equip Attrib">
          <dataDescriptor expression="EQUIP_ATTRIB"
           descriptiveExpression="EQUIP_ATTRIB" order="4" width="256"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="EQUIP_CHANGES" datatype="vchar2" columnOrder="28"
         width="20" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Equip Changes">
          <dataDescriptor expression="EQUIP_CHANGES"
           descriptiveExpression="EQUIP_CHANGES" order="5" width="20"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_TECH_SUMMARY">
      <select canParse="no">
      <![CDATA[SELECT DISTINCT A.START_TIME, A.END_TIME, A.EQUIP_ID, A.EQUIP_ATTRIB, (CASE 
WHEN A.EQUIP_CHANGES IS NULL THEN '0'
ELSE A.EQUIP_CHANGES
END) AS EQUIP_CHANGES 
FROM EMAS_PMCS_EQUIP_REP_SUM A
WHERE A.EQUIP_ATTRIB LIKE 'ds%'
AND A.EQUIP_ATTRIB IN (SELECT B.EQUIP_ATTRIB FROM EMAS_PMCS_EQUIP_REP B WHERE B.EQUIP_VALUE = 'TECH_ALARM')
ORDER BY A.EQUIP_ID ASC]]>
      </select>
      <displayInfo x="4.16040" y="3.22913" width="1.33948" height="0.19995"/>
      <group name="G_START_TIME1">
        <displayInfo x="4.03406" y="4.05420" width="1.59839" height="1.11426"
        />
        <dataItem name="START_TIME1" datatype="vchar2" columnOrder="29"
         width="20" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Start Time1">
          <dataDescriptor expression="START_TIME"
           descriptiveExpression="START_TIME" order="1" width="20"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="END_TIME1" datatype="vchar2" columnOrder="30"
         width="20" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="End Time1">
          <dataDescriptor expression="END_TIME"
           descriptiveExpression="END_TIME" order="2" width="20"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="EQUIP_ID2" datatype="vchar2" columnOrder="31"
         width="20" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Equip Id2">
          <dataDescriptor expression="EQUIP_ID"
           descriptiveExpression="EQUIP_ID" order="3" width="20"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="EQUIP_ATTRIB1" datatype="vchar2" columnOrder="32"
         width="256" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Equip Attrib1">
          <dataDescriptor expression="EQUIP_ATTRIB"
           descriptiveExpression="EQUIP_ATTRIB" order="4" width="256"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="EQUIP_CHANGES1" datatype="vchar2" columnOrder="33"
         width="20" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Equip Changes1">
          <dataDescriptor expression="EQUIP_CHANGES"
           descriptiveExpression="EQUIP_CHANGES" order="5" width="20"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_READ_SUMMARY">
      <select canParse="no">
      <![CDATA[SELECT DISTINCT A.START_TIME, A.END_TIME, A.EQUIP_ID, A.EQUIP_ATTRIB, (CASE 
WHEN A.EQUIP_CHANGES IS NULL THEN '0'
ELSE A.EQUIP_CHANGES
END) AS EQUIP_CHANGES 
FROM EMAS_PMCS_EQUIP_REP_SUM A, EMAS_PMCS_EQUIP_REP B
WHERE A.EQUIP_ATTRIB LIKE 'ds%'
AND A.EQUIP_ATTRIB IN (SELECT B.EQUIP_ATTRIB FROM EMAS_PMCS_EQUIP_REP B WHERE B.EQUIP_VALUE = 'READ_ALARM')
ORDER BY A.EQUIP_ID ASC]]>
      </select>
      <displayInfo x="6.05640" y="3.20813" width="1.24573" height="0.19995"/>
      <group name="G_START_TIME2">
        <displayInfo x="5.88831" y="4.04370" width="1.59839" height="1.11426"
        />
        <dataItem name="START_TIME2" datatype="vchar2" columnOrder="34"
         width="20" defaultWidth="100000" defaultHeight="10000"
         columnFlags="0" defaultLabel="Start Time2" breakOrder="none">
          <dataDescriptor expression="START_TIME"
           descriptiveExpression="START_TIME" order="1" width="20"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="END_TIME2" datatype="vchar2" columnOrder="35"
         width="20" defaultWidth="100000" defaultHeight="10000"
         columnFlags="0" defaultLabel="End Time2" breakOrder="none">
          <dataDescriptor expression="END_TIME"
           descriptiveExpression="END_TIME" order="2" width="20"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="EQUIP_ID3" datatype="vchar2" columnOrder="36"
         width="20" defaultWidth="100000" defaultHeight="10000"
         columnFlags="0" defaultLabel="Equip Id3" breakOrder="none">
          <dataDescriptor expression="EQUIP_ID"
           descriptiveExpression="EQUIP_ID" order="3" width="20"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="EQUIP_ATTRIB2" datatype="vchar2" columnOrder="37"
         width="256" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Equip Attrib2">
          <dataDescriptor expression="EQUIP_ATTRIB"
           descriptiveExpression="EQUIP_ATTRIB" order="4" width="256"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="EQUIP_CHANGES2" datatype="vchar2" columnOrder="38"
         width="20" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Equip Changes2">
          <dataDescriptor expression="EQUIP_CHANGES"
           descriptiveExpression="EQUIP_CHANGES" order="5" width="20"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_LEGEND">
      <select>
      <![CDATA[SELECT ATTR, ATTR_DESC FROM EMAS_PMCS_CLASS_ATTR WHERE CLASS_ID IN (
SELECT DISTINCT SUBSTR(CLASS_ID,3,3) FROM(
SELECT regexp_substr(:EQUIPIDS,'[^,]+',1,level) AS CLASS_ID FROM DUAL
                        CONNECT BY REGEXP_SUBSTR(:EQUIPIDS,'[^,]+',1,level) IS NOT NULL)
) AND ATTR IN (SELECT REGEXP_SUBSTR(:EQUIPATTRIBS,'[^,]+',1,level) AS EQUIP_ATTRIBS FROM DUAL
                            CONNECT BY REGEXP_SUBSTR(:EQUIPATTRIBS,'[^,]+',1,level) IS NOT NULL )]]>
      </select>
      <displayInfo x="1.29565" y="3.68750" width="0.69995" height="0.19995"/>
      <group name="G_ATTR">
        <displayInfo x="1.00818" y="4.37708" width="1.27551" height="0.60156"
        />
        <dataItem name="ATTR" datatype="vchar2" columnOrder="39" width="3"
         defaultWidth="30000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Attr">
          <dataDescriptor expression="ATTR" descriptiveExpression="ATTR"
           order="1" width="3"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="ATTR_DESC" datatype="vchar2" columnOrder="40"
         width="100" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Attr Desc">
          <dataDescriptor expression="ATTR_DESC"
           descriptiveExpression="ATTR_DESC" order="2" width="100"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
    </dataSource>
    <formula name="CF_START_DATE" source="cf_1formula" datatype="character"
     width="20" precision="10" defaultWidth="0" defaultHeight="0"
     columnFlags="16" breakOrder="none">
      <displayInfo x="1.87500" y="3.00012" width="1.47913" height="0.19995"/>
    </formula>
    <formula name="CF_END_DATE" source="cf_1formula0007" datatype="character"
     width="20" precision="10" defaultWidth="0" defaultHeight="0"
     columnFlags="16" breakOrder="none">
      <displayInfo x="1.87500" y="3.23962" width="1.47913" height="0.19995"/>
    </formula>
  </data>
  <layout>
  <section name="main">
    <body>
      <frame name="M_G_DATE_TIME_GRPFR">
        <geometryInfo x="0.06250" y="0.87500" width="7.31250" height="0.31250"
        />
        <generalLayout verticalElasticity="expand"/>
        <visualSettings fillPattern="transparent"
         fillBackgroundColor="r100g100b88" linePattern="solid"/>
        <text name="B_DATE_TIME" minWidowLines="1">
          <textSettings justify="center" spacing="0"/>
          <geometryInfo x="0.12500" y="0.93750" width="0.75000"
           height="0.25000"/>
          <visualSettings fillBackgroundColor="black"/>
          <textSegment>
            <font face="Arial" size="10" bold="yes"/>
            <string>
            <![CDATA[Date]]>
            </string>
          </textSegment>
        </text>
        <text name="B_LOCATION" minWidowLines="1">
          <textSettings justify="center" spacing="0"/>
          <geometryInfo x="2.12500" y="0.93750" width="1.00000"
           height="0.25000"/>
          <visualSettings fillBackgroundColor="r25g50b75"/>
          <textSegment>
            <font face="Arial" size="10" bold="yes"/>
            <string>
            <![CDATA[Equipment ID]]>
            </string>
          </textSegment>
        </text>
        <text name="B_MSG" minWidowLines="1">
          <textSettings justify="center" spacing="0"/>
          <geometryInfo x="5.37500" y="0.93750" width="1.31250"
           height="0.25000"/>
          <visualSettings fillBackgroundColor="r25g50b75"/>
          <textSegment>
            <font face="Arial" size="10" bold="yes"/>
            <string>
            <![CDATA[Values]]>
            </string>
          </textSegment>
        </text>
        <line name="B_2" arrow="none">
          <geometryInfo x="1.81250" y="0.87500" width="0.00000"
           height="0.31250"/>
          <visualSettings linePattern="solid"/>
          <points>
            <point x="1.81250" y="1.18750"/>
            <point x="1.81250" y="0.87500"/>
          </points>
        </line>
        <line name="B_5" arrow="none">
          <geometryInfo x="4.68750" y="0.87500" width="0.00000"
           height="0.31250"/>
          <visualSettings fillBackgroundColor="r25g50b75" linePattern="solid"/>
          <points>
            <point x="4.68750" y="0.87500"/>
            <point x="4.68750" y="1.18750"/>
          </points>
        </line>
        <line name="B_18" arrow="none">
          <geometryInfo x="3.43750" y="0.87500" width="0.00000"
           height="0.31250"/>
          <visualSettings fillBackgroundColor="r25g50b75" linePattern="solid"/>
          <points>
            <point x="3.43750" y="0.87500"/>
            <point x="3.43750" y="1.18750"/>
          </points>
        </line>
        <text name="B_19" minWidowLines="1">
          <textSettings justify="center" spacing="0"/>
          <geometryInfo x="3.75000" y="0.93750" width="0.62500"
           height="0.16663"/>
          <visualSettings fillBackgroundColor="r100g100b88"/>
          <textSegment>
            <font face="Arial" size="10" bold="yes"/>
            <string>
            <![CDATA[Attributes]]>
            </string>
          </textSegment>
        </text>
        <line name="B_20" arrow="none">
          <geometryInfo x="0.93750" y="0.87500" width="0.00000"
           height="0.31250"/>
          <visualSettings linePattern="solid"/>
          <points>
            <point x="0.93750" y="1.18750"/>
            <point x="0.93750" y="0.87500"/>
          </points>
        </line>
        <text name="B_DATE_TIME1" minWidowLines="1">
          <textSettings justify="center" spacing="0"/>
          <geometryInfo x="1.00000" y="0.93750" width="0.75000"
           height="0.25000"/>
          <visualSettings fillBackgroundColor="black"/>
          <textSegment>
            <font face="Arial" size="10" bold="yes"/>
            <string>
            <![CDATA[Time]]>
            </string>
          </textSegment>
        </text>
      </frame>
      <repeatingFrame name="R_G_DATE_TIME" source="G_GETTIME"
       printDirection="down" minWidowRecords="1" columnMode="no">
        <geometryInfo x="0.06250" y="1.18750" width="7.31250" height="0.18750"
        />
        <generalLayout verticalElasticity="expand"/>
        <visualSettings fillBackgroundColor="black" linePattern="solid"/>
        <field name="F_DATE_TIME" source="DATE_TIME" minWidowLines="1"
         formatMask="DD/MM/RR HH24:MI" spacing="0" alignment="center">
          <font face="Arial" size="9"/>
          <geometryInfo x="0.12500" y="1.18750" width="0.75000"
           height="0.18750"/>
          <generalLayout verticalElasticity="expand"/>
        </field>
        <field name="F_EQUIP_ID" source="EQUIP_ID" minWidowLines="1"
         spacing="0" alignment="center">
          <font face="Arial" size="9"/>
          <geometryInfo x="1.81250" y="1.18750" width="1.62500"
           height="0.18750"/>
          <generalLayout verticalElasticity="expand"/>
        </field>
        <line name="B_9" arrow="none" stretchWithFrame="R_G_DATE_TIME">
          <geometryInfo x="1.81250" y="1.18750" width="0.00000"
           height="0.18750"/>
          <visualSettings fillBackgroundColor="r25g50b75" linePattern="solid"/>
          <points>
            <point x="1.81250" y="1.18750"/>
            <point x="1.81250" y="1.37500"/>
          </points>
        </line>
        <line name="B_10" arrow="none" stretchWithFrame="R_G_DATE_TIME">
          <geometryInfo x="1.81250" y="1.18750" width="0.00000"
           height="0.18750"/>
          <visualSettings fillBackgroundColor="r25g50b75" linePattern="solid"/>
          <points>
            <point x="1.81250" y="1.18750"/>
            <point x="1.81250" y="1.37500"/>
          </points>
        </line>
        <field name="F_ATTRIB_VAL" source="EQUIP_VALUE" minWidowLines="1"
         spacing="0" alignment="center">
          <font face="Arial" size="9"/>
          <geometryInfo x="4.68750" y="1.18750" width="2.68750"
           height="0.18750"/>
          <visualSettings linePattern="solid"/>
        </field>
        <field name="F_ATTRIBUTES" source="ATTRIBUTE_TYPE" minWidowLines="1"
         spacing="0" alignment="center">
          <font face="Arial" size="9"/>
          <geometryInfo x="3.43750" y="1.18750" width="1.25000"
           height="0.18750"/>
          <visualSettings fillBackgroundColor="r100g100b88"
           linePattern="solid"/>
        </field>
        <field name="F_DATE_TIME1" source="GETTIME" minWidowLines="1"
         formatMask="DD/MM/RR HH24:MI" spacing="0" alignment="center">
          <font face="Arial" size="9"/>
          <geometryInfo x="1.00000" y="1.18750" width="0.75000"
           height="0.18750"/>
          <generalLayout verticalElasticity="expand"/>
        </field>
        <line name="B_21" arrow="none">
          <geometryInfo x="0.93750" y="1.18750" width="0.00000"
           height="0.18750"/>
          <visualSettings linePattern="solid"/>
          <points>
            <point x="0.93750" y="1.37500"/>
            <point x="0.93750" y="1.18750"/>
          </points>
        </line>
      </repeatingFrame>
      <rectangle name="B_14">
        <geometryInfo x="0.06250" y="2.00000" width="7.31250" height="0.50000"
        />
        <visualSettings fillBackgroundColor="r25g50b75" linePattern="solid"/>
        <points>
          <point x="0.06250" y="2.00000"/>
          <point x="7.31250" y="0.50000"/>
        </points>
      </rectangle>
      <frame name="M_1">
        <geometryInfo x="0.06250" y="2.00000" width="7.31250" height="0.31250"
        />
        <advancedLayout printObjectOnPage="firstPage"
         basePrintingOn="enclosingObject"/>
        <visualSettings fillPattern="transparent"
         fillBackgroundColor="r100g100b88" linePattern="solid"/>
        <text name="B_1" minWidowLines="1">
          <textSettings justify="center" spacing="0"/>
          <geometryInfo x="0.25000" y="2.06250" width="1.07288"
           height="0.20837"/>
          <visualSettings fillBackgroundColor="r100g100b88"/>
          <textSegment>
            <font face="Arial" size="10" bold="yes"/>
            <string>
            <![CDATA[Equipment ID]]>
            </string>
          </textSegment>
        </text>
        <text name="B_3" minWidowLines="1">
          <textSettings justify="center" spacing="0"/>
          <geometryInfo x="1.81250" y="2.06250" width="0.50000"
           height="0.16663"/>
          <visualSettings fillBackgroundColor="r100g100b88"/>
          <textSegment>
            <font face="Arial" size="10" bold="yes"/>
            <string>
            <![CDATA[Start]]>
            </string>
          </textSegment>
        </text>
        <text name="B_4" minWidowLines="1">
          <textSettings justify="center" spacing="0"/>
          <geometryInfo x="3.06250" y="2.06250" width="0.37500"
           height="0.16663"/>
          <visualSettings fillBackgroundColor="r100g100b88"/>
          <textSegment>
            <font face="Arial" size="10" bold="yes"/>
            <string>
            <![CDATA[End]]>
            </string>
          </textSegment>
        </text>
        <text name="B_6" minWidowLines="1">
          <textSettings justify="center" spacing="0"/>
          <geometryInfo x="5.37500" y="2.06250" width="1.63538"
           height="0.16663"/>
          <visualSettings fillBackgroundColor="r100g100b88"/>
          <textSegment>
            <font face="Arial" size="10" bold="yes"/>
            <string>
            <![CDATA[Changes Count]]>
            </string>
          </textSegment>
        </text>
        <line name="B_7" arrow="none">
          <geometryInfo x="1.43750" y="2.00000" width="0.00000"
           height="0.31250"/>
          <visualSettings fillBackgroundColor="r100g100b88"
           linePattern="solid"/>
          <points>
            <point x="1.43750" y="2.00000"/>
            <point x="1.43750" y="2.31250"/>
          </points>
        </line>
        <line name="B_8" arrow="none">
          <geometryInfo x="2.62500" y="2.00000" width="0.00000"
           height="0.31250"/>
          <visualSettings fillBackgroundColor="r100g100b88"
           linePattern="solid"/>
          <points>
            <point x="2.62500" y="2.00000"/>
            <point x="2.62500" y="2.31250"/>
          </points>
        </line>
        <line name="B_11" arrow="none">
          <geometryInfo x="3.81250" y="2.00000" width="0.00000"
           height="0.31250"/>
          <visualSettings fillBackgroundColor="r100g100b88"
           linePattern="solid"/>
          <points>
            <point x="3.81250" y="2.00000"/>
            <point x="3.81250" y="2.31250"/>
          </points>
        </line>
        <line name="B_13" arrow="none">
          <geometryInfo x="5.00000" y="2.00000" width="0.00000"
           height="0.31250"/>
          <visualSettings fillBackgroundColor="r100g100b88"
           linePattern="solid"/>
          <points>
            <point x="5.00000" y="2.31250"/>
            <point x="5.00000" y="2.00000"/>
          </points>
        </line>
        <text name="B_17" minWidowLines="1">
          <textSettings justify="center" spacing="0"/>
          <geometryInfo x="4.06250" y="2.06250" width="0.68750"
           height="0.15625"/>
          <visualSettings fillBackgroundColor="r100g100b88"/>
          <textSegment>
            <font face="Arial" size="10" bold="yes"/>
            <string>
            <![CDATA[Attributes]]>
            </string>
          </textSegment>
        </text>
      </frame>
      <text name="B_12" minWidowLines="1">
        <textSettings justify="center" spacing="0"/>
        <geometryInfo x="0.12500" y="1.81250" width="1.75000" height="0.20837"
        />
        <textSegment>
          <font face="Arial" size="12" bold="yes"/>
          <string>
          <![CDATA[Equipment Summary]]>
          </string>
        </textSegment>
      </text>
      <repeatingFrame name="R_1" source="G_START_TIME" printDirection="down"
       minWidowRecords="1" columnMode="no">
        <geometryInfo x="0.06250" y="2.31250" width="7.31250" height="0.18750"
        />
        <generalLayout verticalElasticity="expand"/>
        <advancedLayout printObjectOnPage="firstPage"
         basePrintingOn="anchoringObject"/>
        <visualSettings fillBackgroundColor="r100g100b88" linePattern="solid"/>
        <field name="F_5" source="EQUIP_ID1" minWidowLines="1" spacing="0"
         alignment="center">
          <font face="Arial" size="9"/>
          <geometryInfo x="0.06250" y="2.31250" width="1.37500"
           height="0.18750"/>
          <generalLayout verticalElasticity="expand"/>
          <visualSettings linePattern="solid"/>
        </field>
        <field name="F_6" source="CF_START_DATE" minWidowLines="1" spacing="0"
         alignment="center">
          <font face="Arial" size="9"/>
          <geometryInfo x="1.43750" y="2.31250" width="1.18750"
           height="0.18750"/>
          <generalLayout verticalElasticity="expand"/>
          <visualSettings fillBackgroundColor="r75g100b0" linePattern="solid"/>
        </field>
        <field name="F_7" source="CF_END_DATE" minWidowLines="1" spacing="0"
         alignment="center">
          <font face="Arial" size="9"/>
          <geometryInfo x="2.62500" y="2.31250" width="1.18750"
           height="0.18750"/>
          <generalLayout verticalElasticity="expand"/>
          <advancedLayout formatTrigger="f_7formattrigger"/>
          <visualSettings linePattern="solid"/>
        </field>
        <field name="F_8" source="EQUIP_CHANGES" minWidowLines="1" spacing="0"
         alignment="center">
          <font face="Arial" size="9"/>
          <geometryInfo x="5.00000" y="2.31250" width="2.37500"
           height="0.18750"/>
          <generalLayout verticalElasticity="expand"/>
          <visualSettings linePattern="solid"/>
        </field>
        <field name="F_9" source="EQUIP_ATTRIB" minWidowLines="1" spacing="0"
         alignment="center">
          <font face="Arial" size="9"/>
          <geometryInfo x="3.81250" y="2.31250" width="1.18750"
           height="0.18750"/>
          <generalLayout verticalElasticity="expand"/>
          <visualSettings linePattern="solid"/>
        </field>
      </repeatingFrame>
      <text name="B_22" minWidowLines="1">
        <textSettings justify="center" spacing="0"/>
        <geometryInfo x="0.00000" y="2.68750" width="2.25000" height="0.20837"
        />
        <textSegment>
          <font face="Arial" size="12" bold="yes"/>
          <string>
          <![CDATA[Technical Alarm Summary]]>
          </string>
        </textSegment>
      </text>
      <repeatingFrame name="R_2" source="G_START_TIME1" printDirection="down"
       minWidowRecords="1" columnMode="no">
        <geometryInfo x="0.06250" y="3.18750" width="7.31250" height="0.18750"
        />
        <generalLayout verticalElasticity="expand"/>
        <advancedLayout printObjectOnPage="firstPage"
         basePrintingOn="anchoringObject"/>
        <visualSettings fillBackgroundColor="r100g100b88" linePattern="solid"/>
        <field name="F_14" source="CF_START_DATE" minWidowLines="1"
         spacing="0" alignment="center">
          <font face="Arial" size="9"/>
          <geometryInfo x="1.43750" y="3.18750" width="1.18750"
           height="0.18750"/>
          <generalLayout verticalElasticity="expand"/>
          <visualSettings fillBackgroundColor="r75g100b0" linePattern="solid"/>
        </field>
        <field name="F_13" source="CF_END_DATE" minWidowLines="1" spacing="0"
         alignment="center">
          <font face="Arial" size="9"/>
          <geometryInfo x="2.62500" y="3.18750" width="1.18750"
           height="0.18750"/>
          <generalLayout verticalElasticity="expand"/>
          <advancedLayout formatTrigger="f_13formattrigger"/>
          <visualSettings linePattern="solid"/>
        </field>
        <field name="F_12" source="EQUIP_ATTRIB1" minWidowLines="1"
         spacing="0" alignment="center">
          <font face="Arial" size="9"/>
          <geometryInfo x="3.81250" y="3.18750" width="1.18750"
           height="0.18750"/>
          <generalLayout verticalElasticity="expand"/>
          <visualSettings linePattern="solid"/>
        </field>
        <field name="F_11" source="EQUIP_CHANGES1" minWidowLines="1"
         spacing="0" alignment="center">
          <font face="Arial" size="9"/>
          <geometryInfo x="5.00000" y="3.18750" width="2.37500"
           height="0.18750"/>
          <generalLayout verticalElasticity="expand"/>
          <visualSettings linePattern="solid"/>
        </field>
        <field name="F_10" source="EQUIP_ID2" minWidowLines="1" spacing="0"
         alignment="center">
          <font face="Arial" size="9"/>
          <geometryInfo x="0.06250" y="3.18750" width="1.37500"
           height="0.18750"/>
          <generalLayout verticalElasticity="expand"/>
          <visualSettings linePattern="solid"/>
        </field>
      </repeatingFrame>
      <text name="B_33" minWidowLines="1">
        <textSettings justify="center" spacing="0"/>
        <geometryInfo x="0.06250" y="3.68750" width="2.06250" height="0.20837"
        />
        <textSegment>
          <font face="Arial" size="12" bold="yes"/>
          <string>
          <![CDATA[Reading Alarm Summary]]>
          </string>
        </textSegment>
      </text>
      <repeatingFrame name="R_3" source="G_START_TIME2" printDirection="down"
       minWidowRecords="1" columnMode="no">
        <geometryInfo x="0.06250" y="4.18750" width="7.31250" height="0.18750"
        />
        <generalLayout verticalElasticity="expand"/>
        <advancedLayout printObjectOnPage="firstPage"
         basePrintingOn="anchoringObject"/>
        <visualSettings fillBackgroundColor="r100g100b88" linePattern="solid"/>
        <field name="F_19" source="CF_START_DATE" minWidowLines="1"
         spacing="0" alignment="center">
          <font face="Arial" size="9"/>
          <geometryInfo x="1.43750" y="4.18750" width="1.18750"
           height="0.18750"/>
          <generalLayout verticalElasticity="expand"/>
          <visualSettings fillBackgroundColor="r75g100b0" linePattern="solid"/>
        </field>
        <field name="F_18" source="CF_END_DATE" minWidowLines="1" spacing="0"
         alignment="center">
          <font face="Arial" size="9"/>
          <geometryInfo x="2.62500" y="4.18750" width="1.18750"
           height="0.18750"/>
          <generalLayout verticalElasticity="expand"/>
          <advancedLayout formatTrigger="f_18formattrigger"/>
          <visualSettings linePattern="solid"/>
        </field>
        <field name="F_17" source="EQUIP_ID3" minWidowLines="1" spacing="0"
         alignment="center">
          <font face="Arial" size="9"/>
          <geometryInfo x="0.06250" y="4.18750" width="1.37500"
           height="0.18750"/>
          <generalLayout verticalElasticity="expand"/>
          <visualSettings linePattern="solid"/>
        </field>
        <line name="B_34" arrow="none">
          <geometryInfo x="5.00000" y="4.18750" width="0.00000"
           height="0.18750"/>
          <visualSettings fillBackgroundColor="r100g100b88"
           linePattern="solid"/>
          <points>
            <point x="5.00000" y="4.37500"/>
            <point x="5.00000" y="4.18750"/>
          </points>
        </line>
        <field name="F_16" source="EQUIP_ATTRIB2" minWidowLines="1"
         spacing="0" alignment="center">
          <font face="Arial" size="9"/>
          <geometryInfo x="3.81250" y="4.18750" width="1.18750"
           height="0.18750"/>
          <generalLayout verticalElasticity="expand"/>
          <visualSettings linePattern="solid"/>
        </field>
        <field name="F_15" source="EQUIP_CHANGES2" minWidowLines="1"
         spacing="0" alignment="center">
          <font face="Arial" size="9"/>
          <geometryInfo x="5.00000" y="4.18750" width="2.37500"
           height="0.18750"/>
          <generalLayout verticalElasticity="expand"/>
          <visualSettings linePattern="solid"/>
        </field>
      </repeatingFrame>
      <text name="B_56" minWidowLines="1">
        <textSettings justify="center" spacing="0"/>
        <geometryInfo x="0.06250" y="4.56250" width="0.62500" height="0.20837"
        />
        <textSegment>
          <font face="Arial" size="12" bold="yes"/>
          <string>
          <![CDATA[Legend]]>
          </string>
        </textSegment>
      </text>
      <repeatingFrame name="R_4" source="G_ATTR" printDirection="down"
       minWidowRecords="1" columnMode="no">
        <geometryInfo x="0.06250" y="5.06250" width="7.31250" height="0.18750"
        />
        <generalLayout verticalElasticity="expand"/>
        <advancedLayout printObjectOnPage="firstPage"
         basePrintingOn="anchoringObject"/>
        <visualSettings fillBackgroundColor="r100g100b88" linePattern="solid"/>
        <field name="F_24" source="ATTR_DESC" minWidowLines="1" spacing="0"
         alignment="center">
          <font face="Arial" size="9"/>
          <geometryInfo x="1.43750" y="5.06250" width="5.93750"
           height="0.18750"/>
          <generalLayout verticalElasticity="expand"/>
          <visualSettings fillBackgroundColor="r75g100b0" linePattern="solid"/>
        </field>
        <field name="F_22" source="ATTR" minWidowLines="1" spacing="0"
         alignment="center">
          <font face="Arial" size="9"/>
          <geometryInfo x="0.06250" y="5.06250" width="1.37500"
           height="0.18750"/>
          <generalLayout verticalElasticity="expand"/>
          <visualSettings linePattern="solid"/>
        </field>
      </repeatingFrame>
      <rectangle name="B_55">
        <geometryInfo x="0.06250" y="4.75000" width="7.31250" height="0.50000"
        />
        <visualSettings fillBackgroundColor="r25g50b75" linePattern="solid"/>
        <points>
          <point x="0.06250" y="4.75000"/>
          <point x="7.31250" y="0.50000"/>
        </points>
      </rectangle>
      <frame name="M_4">
        <geometryInfo x="0.06250" y="4.75000" width="7.31250" height="0.31250"
        />
        <advancedLayout printObjectOnPage="firstPage"
         basePrintingOn="enclosingObject"/>
        <visualSettings fillPattern="transparent"
         fillBackgroundColor="r100g100b88" linePattern="solid"/>
        <text name="B_54" minWidowLines="1">
          <textSettings justify="center" spacing="0"/>
          <geometryInfo x="0.25000" y="4.81250" width="1.07288"
           height="0.20837"/>
          <visualSettings fillBackgroundColor="r100g100b88"/>
          <textSegment>
            <font face="Arial" size="10" bold="yes"/>
            <string>
            <![CDATA[Attribute]]>
            </string>
          </textSegment>
        </text>
        <text name="B_53" minWidowLines="1">
          <textSettings justify="center" spacing="0"/>
          <geometryInfo x="3.25000" y="4.81250" width="2.68750"
           height="0.16663"/>
          <visualSettings fillBackgroundColor="r100g100b88"/>
          <textSegment>
            <font face="Arial" size="10" bold="yes"/>
            <string>
            <![CDATA[Attribute Description]]>
            </string>
          </textSegment>
        </text>
        <line name="B_50" arrow="none">
          <geometryInfo x="1.43750" y="4.75000" width="0.00000"
           height="0.31250"/>
          <visualSettings fillBackgroundColor="r100g100b88"
           linePattern="solid"/>
          <points>
            <point x="1.43750" y="4.75000"/>
            <point x="1.43750" y="5.06250"/>
          </points>
        </line>
      </frame>
      <rectangle name="B_44">
        <geometryInfo x="0.06250" y="3.87500" width="7.31250" height="0.50000"
        />
        <visualSettings fillBackgroundColor="r25g50b75" linePattern="solid"/>
        <points>
          <point x="0.06250" y="3.87500"/>
          <point x="7.31250" y="0.50000"/>
        </points>
      </rectangle>
      <frame name="M_3">
        <geometryInfo x="0.06250" y="3.87500" width="7.31250" height="0.31250"
        />
        <advancedLayout printObjectOnPage="firstPage"
         basePrintingOn="enclosingObject"/>
        <visualSettings fillPattern="transparent"
         fillBackgroundColor="r100g100b88" linePattern="solid"/>
        <text name="B_43" minWidowLines="1">
          <textSettings justify="center" spacing="0"/>
          <geometryInfo x="0.25000" y="3.93750" width="1.07288"
           height="0.20837"/>
          <visualSettings fillBackgroundColor="r100g100b88"/>
          <textSegment>
            <font face="Arial" size="10" bold="yes"/>
            <string>
            <![CDATA[Equipment ID]]>
            </string>
          </textSegment>
        </text>
        <text name="B_42" minWidowLines="1">
          <textSettings justify="center" spacing="0"/>
          <geometryInfo x="1.81250" y="3.93750" width="0.50000"
           height="0.16663"/>
          <visualSettings fillBackgroundColor="r100g100b88"/>
          <textSegment>
            <font face="Arial" size="10" bold="yes"/>
            <string>
            <![CDATA[Start]]>
            </string>
          </textSegment>
        </text>
        <text name="B_41" minWidowLines="1">
          <textSettings justify="center" spacing="0"/>
          <geometryInfo x="3.06250" y="3.93750" width="0.37500"
           height="0.16663"/>
          <visualSettings fillBackgroundColor="r100g100b88"/>
          <textSegment>
            <font face="Arial" size="10" bold="yes"/>
            <string>
            <![CDATA[End]]>
            </string>
          </textSegment>
        </text>
        <text name="B_40" minWidowLines="1">
          <textSettings justify="center" spacing="0"/>
          <geometryInfo x="5.37500" y="3.93750" width="1.63538"
           height="0.16663"/>
          <visualSettings fillBackgroundColor="r100g100b88"/>
          <textSegment>
            <font face="Arial" size="10" bold="yes"/>
            <string>
            <![CDATA[Alarm Count]]>
            </string>
          </textSegment>
        </text>
        <line name="B_39" arrow="none">
          <geometryInfo x="1.43750" y="3.87500" width="0.00000"
           height="0.31250"/>
          <visualSettings fillBackgroundColor="r100g100b88"
           linePattern="solid"/>
          <points>
            <point x="1.43750" y="3.87500"/>
            <point x="1.43750" y="4.18750"/>
          </points>
        </line>
        <line name="B_38" arrow="none">
          <geometryInfo x="2.62500" y="3.87500" width="0.00000"
           height="0.31250"/>
          <visualSettings fillBackgroundColor="r100g100b88"
           linePattern="solid"/>
          <points>
            <point x="2.62500" y="3.87500"/>
            <point x="2.62500" y="4.18750"/>
          </points>
        </line>
        <line name="B_37" arrow="none">
          <geometryInfo x="3.81250" y="3.87500" width="0.00000"
           height="0.31250"/>
          <visualSettings fillBackgroundColor="r100g100b88"
           linePattern="solid"/>
          <points>
            <point x="3.81250" y="3.87500"/>
            <point x="3.81250" y="4.18750"/>
          </points>
        </line>
        <line name="B_36" arrow="none">
          <geometryInfo x="5.00000" y="3.87500" width="0.00000"
           height="0.31250"/>
          <visualSettings fillBackgroundColor="r100g100b88"
           linePattern="solid"/>
          <points>
            <point x="5.00000" y="4.18750"/>
            <point x="5.00000" y="3.87500"/>
          </points>
        </line>
        <text name="B_35" minWidowLines="1">
          <textSettings justify="center" spacing="0"/>
          <geometryInfo x="4.06250" y="3.93750" width="0.68750"
           height="0.15625"/>
          <visualSettings fillBackgroundColor="r100g100b88"/>
          <textSegment>
            <font face="Arial" size="10" bold="yes"/>
            <string>
            <![CDATA[Attributes]]>
            </string>
          </textSegment>
        </text>
      </frame>
      <rectangle name="B_32">
        <geometryInfo x="0.06250" y="2.87500" width="7.31250" height="0.50000"
        />
        <visualSettings fillBackgroundColor="r25g50b75" linePattern="solid"/>
        <points>
          <point x="0.06250" y="2.87500"/>
          <point x="7.31250" y="0.50000"/>
        </points>
      </rectangle>
      <frame name="M_2">
        <geometryInfo x="0.06250" y="2.87500" width="7.31250" height="0.31250"
        />
        <advancedLayout printObjectOnPage="firstPage"
         basePrintingOn="enclosingObject"/>
        <visualSettings fillPattern="transparent"
         fillBackgroundColor="r100g100b88" linePattern="solid"/>
        <text name="B_31" minWidowLines="1">
          <textSettings justify="center" spacing="0"/>
          <geometryInfo x="0.25000" y="2.93750" width="1.07288"
           height="0.20837"/>
          <visualSettings fillBackgroundColor="r100g100b88"/>
          <textSegment>
            <font face="Arial" size="10" bold="yes"/>
            <string>
            <![CDATA[Equipment ID]]>
            </string>
          </textSegment>
        </text>
        <text name="B_30" minWidowLines="1">
          <textSettings justify="center" spacing="0"/>
          <geometryInfo x="1.81250" y="2.93750" width="0.50000"
           height="0.16663"/>
          <visualSettings fillBackgroundColor="r100g100b88"/>
          <textSegment>
            <font face="Arial" size="10" bold="yes"/>
            <string>
            <![CDATA[Start]]>
            </string>
          </textSegment>
        </text>
        <text name="B_29" minWidowLines="1">
          <textSettings justify="center" spacing="0"/>
          <geometryInfo x="3.06250" y="2.93750" width="0.37500"
           height="0.16663"/>
          <visualSettings fillBackgroundColor="r100g100b88"/>
          <textSegment>
            <font face="Arial" size="10" bold="yes"/>
            <string>
            <![CDATA[End]]>
            </string>
          </textSegment>
        </text>
        <text name="B_28" minWidowLines="1">
          <textSettings justify="center" spacing="0"/>
          <geometryInfo x="5.37500" y="2.93750" width="1.63538"
           height="0.16663"/>
          <visualSettings fillBackgroundColor="r100g100b88"/>
          <textSegment>
            <font face="Arial" size="10" bold="yes"/>
            <string>
            <![CDATA[Alarm Count]]>
            </string>
          </textSegment>
        </text>
        <line name="B_27" arrow="none">
          <geometryInfo x="1.43750" y="2.87500" width="0.00000"
           height="0.31250"/>
          <visualSettings fillBackgroundColor="r100g100b88"
           linePattern="solid"/>
          <points>
            <point x="1.43750" y="2.87500"/>
            <point x="1.43750" y="3.18750"/>
          </points>
        </line>
        <line name="B_26" arrow="none">
          <geometryInfo x="2.62500" y="2.87500" width="0.00000"
           height="0.31250"/>
          <visualSettings fillBackgroundColor="r100g100b88"
           linePattern="solid"/>
          <points>
            <point x="2.62500" y="2.87500"/>
            <point x="2.62500" y="3.18750"/>
          </points>
        </line>
        <line name="B_25" arrow="none">
          <geometryInfo x="3.81250" y="2.87500" width="0.00000"
           height="0.31250"/>
          <visualSettings fillBackgroundColor="r100g100b88"
           linePattern="solid"/>
          <points>
            <point x="3.81250" y="2.87500"/>
            <point x="3.81250" y="3.18750"/>
          </points>
        </line>
        <line name="B_24" arrow="none">
          <geometryInfo x="5.00000" y="2.87500" width="0.00000"
           height="0.31250"/>
          <visualSettings fillBackgroundColor="r100g100b88"
           linePattern="solid"/>
          <points>
            <point x="5.00000" y="3.18750"/>
            <point x="5.00000" y="2.87500"/>
          </points>
        </line>
        <text name="B_23" minWidowLines="1">
          <textSettings justify="center" spacing="0"/>
          <geometryInfo x="4.06250" y="2.93750" width="0.68750"
           height="0.15625"/>
          <visualSettings fillBackgroundColor="r100g100b88"/>
          <textSegment>
            <font face="Arial" size="10" bold="yes"/>
            <string>
            <![CDATA[Attributes]]>
            </string>
          </textSegment>
        </text>
      </frame>
      <text name="B_tbp" minWidowLines="1">
        <textSettings justify="center" spacing="0"/>
        <geometryInfo x="0.18750" y="0.00000" width="7.00000" height="0.18750"
        />
        <textSegment>
          <font face="Arial" size="12" bold="yes"/>
          <string>
          <![CDATA[CTE TUNNEL PMCS EQUIPMENT LOG
]]>
          </string>
        </textSegment>
      </text>
      <text name="B_15" minWidowLines="1">
        <textSettings justify="center" spacing="0"/>
        <geometryInfo x="0.43750" y="0.43750" width="1.09338" height="0.17102"
        />
        <visualSettings fillBackgroundColor="r25g50b75"/>
        <textSegment>
          <font face="Arial" size="10"/>
          <string>
          <![CDATA[Start Date/Time:]]>
          </string>
        </textSegment>
      </text>
      <text name="B_16" minWidowLines="1">
        <textSettings justify="center" spacing="0"/>
        <geometryInfo x="4.37500" y="0.43750" width="1.02661" height="0.17102"
        />
        <visualSettings fillBackgroundColor="r25g50b75"/>
        <textSegment>
          <font face="Arial" size="10"/>
          <string>
          <![CDATA[End Date/Time:]]>
          </string>
        </textSegment>
      </text>
      <field name="F_1" source="startdate" minWidowLines="1"
       formatMask="DD-MON-RR" spacing="0" alignment="start">
        <font face="Arial" size="10"/>
        <geometryInfo x="1.56250" y="0.43750" width="0.81250" height="0.25000"
        />
        <visualSettings fillBackgroundColor="r25g50b75"/>
      </field>
      <field name="F_2" source="enddate" minWidowLines="1"
       formatMask="DD-MON-RR" spacing="0" alignment="start">
        <font face="Arial" size="10"/>
        <geometryInfo x="5.43750" y="0.43750" width="0.81250" height="0.25000"
        />
        <visualSettings fillBackgroundColor="r25g50b75"/>
      </field>
      <field name="F_3" source="starttime" minWidowLines="1" spacing="0"
       alignment="start">
        <font face="Arial" size="10"/>
        <geometryInfo x="2.43750" y="0.43750" width="0.56250" height="0.25000"
        />
        <visualSettings fillBackgroundColor="r25g50b75"/>
      </field>
      <field name="F_4" source="endtime" minWidowLines="1" spacing="0"
       alignment="start">
        <font face="Arial" size="10"/>
        <geometryInfo x="6.31250" y="0.43750" width="0.62500" height="0.25000"
        />
        <visualSettings fillBackgroundColor="r25g50b75"/>
      </field>
    </body>
  </section>
  </layout>
  <programUnits>
    <function name="beforereport">
      <textSource>
      <![CDATA[function BeforeReport return boolean is
begin
SP_EMAS_PMCS_EQUIPMENT(:STARTDATE,:ENDDATE,:STARTTIME,:ENDTIME,:EQUIPIDS,:EQUIPATTRIBS,:REQUESTOR);
return (TRUE);
end;]]>
      </textSource>
    </function>
    <function name="cf_locformula" returnType="character">
      <textSource>
      <![CDATA[function CF_locFormula return Char is

/*
begin
l_loc varchar2(200);
	l_loc:=sf_emas29_loc(:equip_id);
	return(l_loc);
end;
*/


L_EQUIP_TYPE		VARCHAR2(3);		

L_TABLE_NAME		VARCHAR2(50);
L_LOC_DESC			VARCHAR2(200);

--TYPE CUR IS REF CURSOR RETURN GISDBO.GIS_VMS_ATTR.LOC_DESC%TYPE;
--GISDBO.GIS_VMS_ATTR%LOC_DESC;
--L_CUR CUR;
L_CONNID	EXEC_SQL.CONNTYPE;
L_CURSOR	EXEC_SQL.CURSTYPE;
L_RET			PLS_INTEGER;
begin

	IF UPPER(SUBSTR(:EQUIP_ID,1,2))='AX' THEN
			RETURN('TUNNEL');
	END IF;
	
	L_EQUIP_TYPE:=UPPER(SUBSTR(:EQUIP_ID,3,3));

	CASE L_EQUIP_TYPE 
		
		WHEN	'TTD'		THEN 
			IF UPPER(SUBSTR(:EQUIP_ID,1,8))='AATTD-V1' then
					L_TABLE_NAME := 'GIS_TUN_VMS_ATTR';
			ELSE
					L_TABLE_NAME := 'GIS_VMS_ATTR';
			END IF;					
		
		WHEN	'TSD'   THEN L_TABLE_NAME := 'GIS_VMS_ATTR';
		WHEN	'TID'		THEN L_TABLE_NAME := 'GIS_VMS_ATTR';
		WHEN	'VMS'		THEN L_TABLE_NAME := 'GIS_VMS_ATTR';
		WHEN	'ASI'		THEN L_TABLE_NAME := 'GIS_VMS_ATTR';

		WHEN	'TMD'		THEN L_TABLE_NAME := 'GIS_TUN_VMS_ATTR';
		WHEN	'TED'		THEN L_TABLE_NAME := 'GIS_TUN_VMS_ATTR';
		
	  WHEN	'SOS'		THEN L_TABLE_NAME := 'GIS_SOS_ATTR';
		WHEN	'LUS'		THEN L_TABLE_NAME := 'GIS_TUN_LUS_ATTR';
		WHEN	'VTR'		THEN L_TABLE_NAME := 'GIS_FELS_TRAFFIC_ATTR';
		WHEN	'DET'		THEN L_TABLE_NAME := 'GIS_FELS_TRAFFIC_ATTR';
		WHEN	'WCS'		THEN L_TABLE_NAME := 'GIS_FELS_TRAFFIC_ATTR';
		WHEN	'PTZ'		THEN L_TABLE_NAME := 'GIS_PTZ_ATTR';
		WHEN	'JFA'		THEN L_TABLE_NAME := 'GIS_PMCS_VENT_FAN';
		WHEN	'TBF'		THEN L_TABLE_NAME := 'GIS_PMCS_VENT_LEVEL';
		WHEN	'TSF'		THEN L_TABLE_NAME := 'GIS_PMCS_VENT_SECTION';

		WHEN	'ANE'		THEN L_TABLE_NAME := 'GIS_PMCS_VENT_AIRQUALITY';
		WHEN	'COE'		THEN L_TABLE_NAME := 'GIS_PMCS_VENT_AIRQUALITY';
		WHEN	'COT'		THEN L_TABLE_NAME := 'GIS_PMCS_VENT_AIRQUALITY';
		WHEN	'VIS'		THEN L_TABLE_NAME := 'GIS_PMCS_VENT_AIRQUALITY';

		WHEN	'FPP'		THEN L_TABLE_NAME := 'GIS_PMCS_VENT_FANPANELPOWER';
		WHEN	'FPE'		THEN L_TABLE_NAME := 'GIS_PMCS_VENT_FANPANELEMGCY';
		WHEN	'AIR'		THEN L_TABLE_NAME := 'GIS_PMCS_AIRCON_FAN';
		WHEN	'RTP'		THEN L_TABLE_NAME := 'GIS_PMCS_AIRCON_TEMP';
		WHEN	'PHO'		THEN L_TABLE_NAME := 'GIS_PMCS_LIGHTING_CONTROL';
		WHEN	'BSW'		THEN L_TABLE_NAME := 'GIS_PMCS_LIGHTING_SWITCHING';
		WHEN	'BLG'		THEN L_TABLE_NAME := 'GIS_PMCS_LIGHTING_SWITCHUNIT';
		WHEN	'LPA'		THEN L_TABLE_NAME := 'GIS_PMCS_LIGHTING_PANEL';
		WHEN	'LLN'		THEN L_TABLE_NAME := 'GIS_PMCS_LIGHTING_LINEBAR';
		WHEN	'LLS'		THEN L_TABLE_NAME := 'GIS_PMCS_LIGHTING_LINEBAR';
		WHEN	'LSW'		THEN L_TABLE_NAME := 'GIS_PMCS_LIGHTING_LINEDIMLVL';
		WHEN	'TMP'		THEN L_TABLE_NAME := 'GIS_PMCS_DRAINAGE_PUMP';
		WHEN	'TMS'		THEN L_TABLE_NAME := 'GIS_PMCS_DRAINAGE_SUMP';
		WHEN	'DWP'		THEN L_TABLE_NAME := 'GIS_PMCS_DRAINAGE_PUMP';
		WHEN	'DWS'		THEN L_TABLE_NAME := 'GIS_PMCS_DRAINAGE_SUMP';
		WHEN	'CLP'		THEN L_TABLE_NAME := 'GIS_PMCS_DRAINAGE_PUMP';
		WHEN	'CLS'		THEN L_TABLE_NAME := 'GIS_PMCS_DRAINAGE_SUMP';
		WHEN	'VDO'		THEN L_TABLE_NAME := 'GIS_PMCS_FIRE_DOOR_STAIRCASE';
		WHEN	'PDO'		THEN L_TABLE_NAME := 'GIS_PMCS_FIRE_DOOR_STAIRCASE';
		WHEN	'BRE'		THEN L_TABLE_NAME := 'GIS_PMCS_FIRE_DOOR_STAIRCASE';
		WHEN	'STA'		THEN L_TABLE_NAME := 'GIS_PMCS_FIRE_DOOR_STAIRCASE';
		WHEN	'PFA'		THEN L_TABLE_NAME := 'GIS_PMCS_FIRE_STAIRCASE_FAN';
		WHEN	'NFA'		THEN L_TABLE_NAME := 'GIS_PMCS_FIRE_STAIRCASE_FAN';

		WHEN	'HIV'		THEN L_TABLE_NAME := 'GIS_PMCS_POWER_EQUIP';
		WHEN	'HIC'		THEN L_TABLE_NAME := 'GIS_PMCS_POWER_EQUIP';
		WHEN	'HIP'		THEN L_TABLE_NAME := 'GIS_PMCS_POWER_EQUIP';
		WHEN	'HVB'		THEN L_TABLE_NAME := 'GIS_PMCS_POWER_EQUIP';
		WHEN	'HVO'		THEN L_TABLE_NAME := 'GIS_PMCS_POWER_EQUIP';
		WHEN	'HIO'		THEN L_TABLE_NAME := 'GIS_PMCS_POWER_EQUIP';
		WHEN	'HVF'		THEN L_TABLE_NAME := 'GIS_PMCS_POWER_EQUIP';
		WHEN	'HVM'		THEN L_TABLE_NAME := 'GIS_PMCS_POWER_EQUIP';
		WHEN	'HVP'		THEN L_TABLE_NAME := 'GIS_PMCS_POWER_EQUIP';
		WHEN	'LMI'		THEN L_TABLE_NAME := 'GIS_PMCS_POWER_EQUIP';
		WHEN	'LMO'		THEN L_TABLE_NAME := 'GIS_PMCS_POWER_EQUIP';
		WHEN	'UVR'		THEN L_TABLE_NAME := 'GIS_PMCS_POWER_EQUIP';
 		WHEN	'DCP'		THEN L_TABLE_NAME := 'GIS_PMCS_POWER_EQUIP';
		WHEN	'GEN'		THEN L_TABLE_NAME := 'GIS_PMCS_POWER_EQUIP';
		WHEN	'ATS'		THEN L_TABLE_NAME := 'GIS_PMCS_POWER_EQUIP';
		WHEN	'MTS'		THEN L_TABLE_NAME := 'GIS_PMCS_POWER_EQUIP';
		WHEN	'EPO'		THEN L_TABLE_NAME := 'GIS_PMCS_POWER_EQUIP';
		WHEN	'UPS'		THEN L_TABLE_NAME := 'GIS_PMCS_POWER_EQUIP';

		WHEN	'UNB'		THEN L_TABLE_NAME := 'GIS_PMCS_POWER_EQUIP';
		WHEN	'UMB'		THEN L_TABLE_NAME := 'GIS_PMCS_POWER_EQUIP';
		WHEN	'UPV'		THEN L_TABLE_NAME := 'GIS_PMCS_POWER_EQUIP';
		WHEN	'ANN'		THEN L_TABLE_NAME := 'GIS_PMCS_POWER_EQUIP';
		WHEN	'EPU'		THEN L_TABLE_NAME := 'GIS_PMCS_POWER_EQUIP';
		WHEN	'BCP'		THEN L_TABLE_NAME := 'GIS_PMCS_POWER_EQUIP';
		WHEN	'STG'		THEN L_TABLE_NAME := 'GIS_PMCS_POWER_EQUIP';
		WHEN	'FIR'		THEN L_TABLE_NAME := 'GIS_PMCS_POWER_EQUIP';
		WHEN	'COM'		THEN L_TABLE_NAME := 'GIS_PMCS_POWER_EQUIP';
		WHEN	'MON'		THEN L_TABLE_NAME := 'GIS_PMCS_POWER_EQUIP';
		WHEN	'UPS'		THEN L_TABLE_NAME := 'GIS_PMCS_POWER_EQUIP';
 
		ELSE L_TABLE_NAME := NULL; RETURN(NULL);

	END CASE;

	BEGIN	
		L_CONNID:=EXEC_SQL.DEFAULT_CONNECTION;
		L_CURSOR:=EXEC_SQL.OPEN_CURSOR(L_CONNID);
	--	EXEC_SQL.PARSE(L_CONNID,L_CURSOR,'SELECT LOC_DESC FROM GISDBO.GIS_VMS_ATTR'||
	--								' WHERE EQT_ID='''||:EQUIP_ID||''''); 
			EXEC_SQL.PARSE(L_CONNID,L_CURSOR,'SELECT LOC_DESC FROM '||L_TABLE_NAME||
									' WHERE EQT_ID='''||:EQUIP_ID||'''');																						
																							
	
	  EXEC_SQL.DEFINE_COLUMN(L_CONNID,L_CURSOR,1,L_LOC_DESC,100);
	  L_RET:=EXEC_SQL.EXECUTE(L_CONNID,L_CURSOR);
	  
	  IF EXEC_SQL.FETCH_ROWS(L_CONNID,L_CURSOR)=1 THEN
	  		EXEC_SQL.COLUMN_VALUE(L_CONNID,L_CURSOR,1,L_LOC_DESC);
	  ELSE
	  		L_LOC_DESC:=NULL;
	  END IF;
		 
   	EXEC_SQL.CLOSE_CURSOR(L_CONNID,L_CURSOR);
		RETURN(L_LOC_DESC);
		
	  EXCEPTION
	  WHEN NO_DATA_FOUND THEN
	  RETURN(NULL);
	  WHEN OTHERS THEN
	  RETURN('No location found');
	  	
	END;
	
end;]]>
      </textSource>
    </function>
    <function name="enddatevalidtrigger">
      <textSource>
      <![CDATA[function enddateValidTrigger return boolean is
begin
  
  return (TRUE);
end;]]>
      </textSource>
    </function>
    <function name="cf_1formula" returnType="character">
      <textSource>
      <![CDATA[function CF_1Formula return Char is
L_START_DATE		VARCHAR2(20);	
begin
  SELECT TO_CHAR(TO_DATE(:STARTDATE||:STARTTIME,'dd-MON-rrhh24mi'),'dd-MON-rr hh24:mi') INTO L_START_DATE FROM DUAL;
  RETURN L_START_DATE;
end;]]>
      </textSource>
    </function>
    <function name="cf_1formula0007" returnType="character">
      <textSource>
      <![CDATA[function CF_1FORMULA0007 return Char is
L_END_DATE		VARCHAR2(20);	
begin
  SELECT TO_CHAR(TO_DATE(:ENDDATE||:ENDTIME,'dd-MON-rrhh24mi'),'dd-MON-rr hh24:mi') INTO L_END_DATE FROM DUAL;
  RETURN L_END_DATE;
end;]]>
      </textSource>
    </function>
    <function name="f_7formattrigger">
      <textSource>
      <![CDATA[function F_7FormatTrigger return boolean is
begin
  
  return (TRUE);
end;]]>
      </textSource>
    </function>
    <function name="f_13formattrigger">
      <textSource>
      <![CDATA[function F_13FormatTrigger return boolean is
begin
  
  return (TRUE);
end;]]>
      </textSource>
    </function>
    <function name="f_18formattrigger">
      <textSource>
      <![CDATA[function F_18FormatTrigger return boolean is
begin
  
  return (TRUE);
end;]]>
      </textSource>
    </function>
  </programUnits>
  <reportPrivate defaultReportType="tabular" versionFlags2="0"
   minFontPoints="0" templateName="rwbeige" sectionTitle="STATUS CHANGE LOG"/>
  <reportWebSettings>
  <![CDATA[]]>
  </reportWebSettings>
</report>
</rw:objects>
-->

<html>

<head>
<meta http-equiv=Content-Type content="text/html; charset=windows-1252">
<meta name=ProgId content=Excel.Sheet>
<meta name=Generator content="Microsoft Excel 10">
<title>CTE TUNNEL PMCS EQUIPMENT LOG</title>


<style>
<!--table
	{mso-displayed-decimal-separator:"\.";
	mso-displayed-thousand-separator:"\,";}
@page
	{margin:1.0in .75in 1.0in .75in;
	mso-header-margin:.5in;
	mso-footer-margin:.5in;}
tr, col
	{mso-height-source:auto;}
br
	{mso-data-placement:same-cell;}

.style0, td{
    mso-number-format:General;
    text-align:general;
    vertical-align:bottom;
    border:none;
    mso-generic-font-family:auto;
    mso-font-charset:0;
    mso-background-source:auto;
    mso-pattern:auto;
    mso-protection:unlocked visible;
    font-size:10.0pt;
    font-weight:400;
    font-style:normal;
    text-decoration:none;
    font-family:Arial;
    color:windowtext;
    white-space:nowrap;
    mso-rotate:0;
}

.style0{
    mso-generic-font-family:auto;
    mso-font-charset:0;
    mso-style-name:Normal;
    mso-style-id:0;}

td{
    mso-style-parent:style0;
    padding-top:1px;
    padding-right:1px;
    padding-left:1px;
    mso-ignore:padding;
}
        
.common, .highlight, .number_format, .highlight_bold, .text_format, .decimal_format{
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

.time_format, .date_format{
    mso-style-parent:style0;
    font-weight:700;
    font-family:Arial, sans-serif;
    mso-font-charset:0;
    text-align:center;
    vertical-align:middle;
    mso-protection:unlocked visible;
    white-space:normal;
}

.title_heading, .summary_heading, .weight_bold{
    mso-style-parent:style0;
    font-family:Arial, sans-serif;
    mso-font-charset:0;
    text-align:center;
    vertical-align:middle;
    mso-protection:unlocked visible;
    white-space:normal;
}

.text_format{
    mso-number-format:"\@";
}

.decimal_format{
    mso-number-format:"0\.0";
}

.date_format{
    mso-number-format:"mm\/dd/yyyy";
}

.highlight, .highlight_bold{
    background:#FFFFB3;
    mso-pattern:auto none;
}


.number_format{
    mso-number-format:"0\.0 ";
}

.time_format{
    mso-number-format:"\#\#0000";
}

.weight_bold, .highlight_bold, .summary_heading{
    font-weight:700;
}

.title_heading{
    font-size:14.0pt;
}

-->
</style>
</head>


<body>

<!-- HEADER TITLE -->
<table x:str border=0 cellpadding=0 cellspacing=0 width=692 style='border-collapse:
 collapse;table-layout:auto;width:519pt'>

 <tr height=36 style='mso-height-source:userset;height:27.0pt'>
  <td height=36 width=64 style='height:27.0pt;width:48pt'></td>
  <td colspan=9 class=title_heading width=628 style='width:471pt'>CTE TUNNEL PMCS EQUIPMENT LOG</td>
 </tr>
 <tr height=17 style='height:12.75pt'><td height=17></td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=33 style='height:24.75pt'></td>
  <td height=17 colspan=1 class="weight_bold">Start Date/Time:</td>
  <td height=17 colspan=1 class="date_format"><rw:field formatMask="DD/MM/RRRR" id="head_start_date" src="STARTDATE"> &Field </rw:field></td>
  <td height=17 colspan=1 class="time_format" x:str><rw:field formatMask="HH24:MI" id="head_start_time" src="STARTTIME"> &Field </rw:field></td>
  <td height=17 colspan=1 ></td>
  <td height=17 colspan=1 class="weight_bold">End Date/Time:</td>
  <td height=17 colspan=1 class="date_format"><rw:field formatMask="DD/MM/RRRR" id="head_end_date" src="ENDDATE"> &Field </rw:field></td>
  <td height=17 colspan=1 class="time_format" x:str><rw:field formatMask="HH24:MI" id="head_end_time" src="ENDTIME"> &Field </rw:field></td>
 </tr>
</table>

<!-- HEADER COLUMNS -->
<table x:str border=0 cellpadding=0 cellspacing=0 width=692 style='border-collapse:
 collapse;table-layout:auto;width:519pt'>
 
 <tr height=33 style='mso-height-source:userset;height:24.75pt'>
  <td height=33 style='height:24.75pt'></td>
  <td rowspan="1" colspan="1" class=highlight_bold width=130 style='width:50pt'>Date</td>
  <td rowspan="1" colspan="1" class=highlight_bold width=130 style='width:50pt'>Time</td>
  <td rowspan="1" colspan="2" class=highlight_bold width=130 style='width:50pt'>Equipment ID</td>
  <td rowspan="1" colspan="2" class=highlight_bold width=130 style='width:50pt'>Attributes</td>
  <td rowspan="1" colspan="2" class=highlight_bold width=130 style='width:50pt'>Values</td>
 </tr>
 
 <rw:foreach id="g1_each_value" src="G_GETTIME">
    <tr height=33 style='mso-height-source:userset;height:24.75pt'>
     <td height=33 style='height:24.75pt'></td>
     <td rowspan="1" colspan="1" class=common width=130 style='width:50pt'><rw:field id="detailed_date" src="DATE_TIME"> &Field </rw:field></td>
     <td rowspan="1" colspan="1" class=text_format width=130 style='width:50pt'><rw:field id="detailed_date" src="GETTIME"> &Field </rw:field></td>
     <td rowspan="1" colspan="2" class=common width=130 style='width:50pt'><rw:field id="detailed_equip_id" src="EQUIP_ID"> &Field </rw:field></td>
     <td rowspan="1" colspan="2" class=common width=130 style='width:50pt'><rw:field id="detailed_attribute_type" src="ATTRIBUTE_TYPE"> &Field </rw:field></td>
     <td rowspan="1" colspan="2" class="decimal_format" width=130 style='width:50pt' x:str><rw:field id="detailed_val" src="EQUIP_VALUE"> &Field </rw:field></td>
    </tr>
 </rw:foreach>

 <tr height=33 style='mso-height-source:userset;height:24.75pt'>
  <td height=33 style='height:24.75pt'></td>
 </tr>
 
 <tr height=33 style='mso-height-source:userset;height:24.75pt'>
  <td height=33 style='height:24.75pt'></td>
 </tr>
 
 <tr height=33 style='mso-height-source:userset;height:24.75pt'>
  <td height=33 style='height:24.75pt'></td>
  <td height=33 class="summary_heading" style='height:24.75pt'>Equipment Summary</td>
 </tr>
 
 <tr height=33 style='mso-height-source:userset;height:24.75pt'>
  <td height=33 style='height:24.75pt'></td>
  <td rowspan="1" colspan="2" class=highlight_bold width=130 style='width:50pt'>Equipment ID</td>
  <td rowspan="1" colspan="2" class=highlight_bold width=130 style='width:50pt'>Start</td>
  <td rowspan="1" colspan="2" class=highlight_bold width=130 style='width:50pt'>End</td>
  <td rowspan="1" colspan="2" class=highlight_bold width=130 style='width:50pt'>Attributes</td>
  <td rowspan="1" colspan="2" class=highlight_bold width=130 style='width:50pt'>Changes Count</td>
 </tr>
 
<rw:foreach id="g1_start_time" src="G_START_TIME">
 <tr height=33 style='mso-height-source:userset;height:24.75pt'>
  <td height=33 style='height:24.75pt'></td>
  <td rowspan="1" colspan="2" class=common width=130 style='width:50pt'><rw:field id="summary_equip_id1" src="EQUIP_ID1"> &Field </rw:field></td>
  <td rowspan="1" colspan="2" class=text_format width=130 style='width:50pt'><rw:field id="summary_start_time" src="CF_START_DATE"> &Field </rw:field></td>
  <td rowspan="1" colspan="2" class=text_format width=130 style='width:50pt'><rw:field id="summary_end_time" src="CF_END_DATE"> &Field </rw:field></td>
  <td rowspan="1" colspan="2" class=common width=130 style='width:50pt'><rw:field id="summary_equip_attrib" src="EQUIP_ATTRIB"> &Field </rw:field></td>
  <td rowspan="1" colspan="2" class=common width=130 style='width:50pt'><rw:field id="summary_equip_changes" src="EQUIP_CHANGES"> &Field </rw:field></td>
 </tr>
</rw:foreach>
 
 
 <tr height=33 style='mso-height-source:userset;height:24.75pt'>
  <td height=33 style='height:24.75pt'></td>
 </tr>
 
 <tr height=33 style='mso-height-source:userset;height:24.75pt'>
  <td height=33 style='height:24.75pt'></td>
  <td height=33 class="summary_heading" style='height:24.75pt'>Technical Alarm Summary</td>
 </tr>
 
 <tr height=33 style='mso-height-source:userset;height:24.75pt'>
  <td height=33 style='height:24.75pt'></td>
  <td rowspan="1" colspan="2" class=highlight_bold width=130 style='width:50pt'>Equipment ID</td>
  <td rowspan="1" colspan="2" class=highlight_bold width=130 style='width:50pt'>Start</td>
  <td rowspan="1" colspan="2" class=highlight_bold width=130 style='width:50pt'>End</td>
  <td rowspan="1" colspan="2" class=highlight_bold width=130 style='width:50pt'>Attributes</td>
  <td rowspan="1" colspan="2" class=highlight_bold width=130 style='width:50pt'>Alarm Count</td>
 </tr>
 
<rw:foreach id="g1_start_time1" src="G_START_TIME1">
 <tr height=33 style='mso-height-source:userset;height:24.75pt'>
  <td height=33 style='height:24.75pt'></td>
  <td rowspan="1" colspan="2" class=common width=130 style='width:50pt'><rw:field id="summary_equip_id2" src="EQUIP_ID2"> &Field </rw:field></td>
  <td rowspan="1" colspan="2" class=text_format width=130 style='width:50pt'><rw:field id="summary_start_time1" src="CF_START_DATE"> &Field </rw:field></td>
  <td rowspan="1" colspan="2" class=text_format width=130 style='width:50pt'><rw:field id="summary_end_time1" src="CF_END_DATE"> &Field </rw:field></td>
  <td rowspan="1" colspan="2" class=common width=130 style='width:50pt'><rw:field id="summary_equip_attrib1" src="EQUIP_ATTRIB1"> &Field </rw:field></td>
  <td rowspan="1" colspan="2" class=common width=130 style='width:50pt'><rw:field id="summary_equip_changes1" src="EQUIP_CHANGES1"> &Field </rw:field></td>
 </tr>
</rw:foreach>
 
 
 <tr height=33 style='mso-height-source:userset;height:24.75pt'>
  <td height=33 style='height:24.75pt'></td>
 </tr>
 
 <tr height=33 style='mso-height-source:userset;height:24.75pt'>
  <td height=33 style='height:24.75pt'></td>
  <td height=33 class="summary_heading" style='height:24.75pt'>Reading Alarm Summary</td>
 </tr>
 
 <tr height=33 style='mso-height-source:userset;height:24.75pt'>
  <td height=33 style='height:24.75pt'></td>
  <td rowspan="1" colspan="2" class=highlight_bold width=130 style='width:50pt'>Equipment ID</td>
  <td rowspan="1" colspan="2" class=highlight_bold width=130 style='width:50pt'>Start</td>
  <td rowspan="1" colspan="2" class=highlight_bold width=130 style='width:50pt'>End</td>
  <td rowspan="1" colspan="2" class=highlight_bold width=130 style='width:50pt'>Attributes</td>
  <td rowspan="1" colspan="2" class=highlight_bold width=130 style='width:50pt'>Alarm Count</td>
 </tr>
 
<rw:foreach id="g1_start_time2" src="G_START_TIME2">
 <tr height=33 style='mso-height-source:userset;height:24.75pt'>
  <td height=33 style='height:24.75pt'></td>
  <td rowspan="1" colspan="2" class=common width=130 style='width:50pt'><rw:field id="summary_equip_id3" src="EQUIP_ID3"> &Field </rw:field></td>
  <td rowspan="1" colspan="2" class=text_format width=130 style='width:50pt'><rw:field id="summary_start_time2" src="CF_START_DATE"> &Field </rw:field></td>
  <td rowspan="1" colspan="2" class=text_format width=130 style='width:50pt'><rw:field id="summary_end_time2" src="CF_END_DATE"> &Field </rw:field></td>
  <td rowspan="1" colspan="2" class=common width=130 style='width:50pt'><rw:field id="summary_equip_attrib2" src="EQUIP_ATTRIB2"> &Field </rw:field></td>
  <td rowspan="1" colspan="2" class=common width=130 style='width:50pt'><rw:field id="summary_equip_changes2" src="EQUIP_CHANGES2"> &Field </rw:field></td>
 </tr>
</rw:foreach>
 
 
 <tr height=33 style='mso-height-source:userset;height:24.75pt'>
  <td height=33 style='height:24.75pt'></td>
 </tr>
 
 <tr height=33 style='mso-height-source:userset;height:24.75pt'>
  <td height=33 style='height:24.75pt'></td>
  <td height=33 class="summary_heading" style='height:24.75pt'>Legend</td>
 </tr>
 
 <tr height=33 style='mso-height-source:userset;height:24.75pt'>
  <td height=33 style='height:24.75pt'></td>
  <td rowspan="1" colspan="3" class=highlight_bold width=130 style='width:50pt'>Attribute</td>
  <td rowspan="1" colspan="7" class=highlight_bold width=130 style='width:50pt'>Attribute Description</td>
 </tr>
 
<rw:foreach id="g_attr" src="G_ATTR">
 <tr height=33 style='mso-height-source:userset;height:24.75pt'>
  <td height=33 style='height:24.75pt'></td>
  <td rowspan="1" colspan="3" class=text_format width=130 style='width:50pt'><rw:field id="legend_attr" src="ATTR"> &Field </rw:field></td>
  <td rowspan="1" colspan="7" class=text_format width=130 style='width:50pt'><rw:field id="legend_attr_desc" src="ATTR_DESC"> &Field </rw:field></td>
 </tr>
</rw:foreach> 
 
</table>

</html>

</rw:report> 

