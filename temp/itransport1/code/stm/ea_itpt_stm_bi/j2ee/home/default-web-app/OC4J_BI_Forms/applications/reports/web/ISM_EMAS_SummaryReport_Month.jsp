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
<report name="EMAS_SUMMARYREPORT" DTDVersion="9.0.2.0.10"
 beforeReportTrigger="beforereport">
  <xmlSettings xmlTag="EMAS_SUMMARYREPORT" xmlPrologType="text">
  <![CDATA[<?xml version="1.0" encoding="&Encoding"?>]]>
  </xmlSettings>
  <data>
    <userParameter name="P_selectedmonth" datatype="number" precision="10"
     defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_RESPONSE" datatype="number" precision="10"
     defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_CLEARANCE" datatype="number" precision="10"
     defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_EWAY_NAME" datatype="character" width="300"
     precision="10" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="REQUESTOR" datatype="character" width="50"
     precision="10" defaultWidth="0" defaultHeight="0"/>
    <dataSource name="Q_2">
      <select canParse="no">
      <![CDATA[SELECT ALL 

(case  when  STM_EMAS_2721.EWAY_NAME = 'CTE' and STM_EMAS_2721.loc_type = 0 then 'CTE OPEN'   
when STM_EMAS_2721.EWAY_NAME = 'KPE' and STM_EMAS_2721.loc_type = 0 then 'KPE OPEN'   
when STM_EMAS_2721.EWAY_NAME = 'MCE' and STM_EMAS_2721.loc_type = 0 then 'MCE OPEN'   
when  (STM_EMAS_2721.EWAY_NAME = 'TUN' or STM_EMAS_2721.EWAY_NAME = 'CTE') and STM_EMAS_2721.loc_type = 1 then 'CTE TUNNEL'   
when STM_EMAS_2721.EWAY_NAME = 'KPE' and STM_EMAS_2721.loc_type = 1 then 'KPE TUNNEL'   
when STM_EMAS_2721.EWAY_NAME = 'MCE' and STM_EMAS_2721.loc_type = 1 then 'MCE TUNNEL'   
else STM_EMAS_2721.EWAY_NAME end) as EWAY_NAME,     
STM_EMAS_2721.NO_FATAL, 
STM_EMAS_2721.NO_INJURY, STM_EMAS_2721.NO_MINOR, 
STM_EMAS_2721.NO_FATAL+STM_EMAS_2721.NO_INJURY+STM_EMAS_2721.NO_MINOR TOTAL
FROM STM_EMAS_2721 
WHERE YYYYMM=:P_SELECTEDMONTH   
AND INSTR(UPPER(:P_EWAY_NAME)||',',UPPER(
(case  when  STM_EMAS_2721.EWAY_NAME = 'CTE' and STM_EMAS_2721.loc_type = 0 then 'CTE'   
when STM_EMAS_2721.EWAY_NAME = 'KPE' and STM_EMAS_2721.loc_type = 0 then 'KPE'   
when STM_EMAS_2721.EWAY_NAME = 'MCE' and STM_EMAS_2721.loc_type = 0 then 'MCE'   
when  (STM_EMAS_2721.EWAY_NAME = 'TUN' or STM_EMAS_2721.EWAY_NAME = 'CTE') and STM_EMAS_2721.loc_type = 1 then 'CTE TUNNEL'   
when STM_EMAS_2721.EWAY_NAME = 'KPE' and STM_EMAS_2721.loc_type = 1 then 'KPE TUNNEL'   
when STM_EMAS_2721.EWAY_NAME = 'MCE' and STM_EMAS_2721.loc_type = 1 then 'MCE TUNNEL'   
else STM_EMAS_2721.EWAY_NAME end)
)||',') > 0  
--and s_no<11
ORDER BY S_NO]]>
      </select>
      <displayInfo x="1.90625" y="1.26038" width="0.69995" height="0.19995"/>
      <group name="G_EWAY_NAME">
        <displayInfo x="0.95703" y="2.06458" width="2.64709" height="1.28516"
        />
        <dataItem name="EWAY_NAME" datatype="vchar2" columnOrder="16"
         defaultWidth="100000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Eway Name">
          <dataDescriptor expression="EWAY_NAME"
           descriptiveExpression="EWAY_NAME" order="1" width="10"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="NO_FATAL" oracleDatatype="number" columnOrder="17"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="No Fatal">
          <dataDescriptor expression="NO_FATAL"
           descriptiveExpression="NO_FATAL" order="2" oracleDatatype="number"
           width="22" precision="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="NO_INJURY" oracleDatatype="number" columnOrder="18"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="No Injury">
          <dataDescriptor expression="NO_INJURY"
           descriptiveExpression="NO_INJURY" order="3" oracleDatatype="number"
           width="22" precision="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="NO_MINOR" oracleDatatype="number" columnOrder="19"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="No Minor">
          <dataDescriptor expression="NO_MINOR"
           descriptiveExpression="NO_MINOR" order="4" oracleDatatype="number"
           width="22" precision="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="TOTAL" oracleDatatype="number" columnOrder="20"
         width="22" defaultWidth="90000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Total">
          <dataDescriptor expression="TOTAL" descriptiveExpression="TOTAL"
           order="5" oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_3">
      <select canParse="no">
      <![CDATA[SELECT ALL   
(case  when  STM_EMAS_2722.EWAY_NAME = 'CTE' and STM_EMAS_2722.loc_type = 0 then 'CTE OPEN'   
when STM_EMAS_2722.EWAY_NAME = 'KPE' and STM_EMAS_2722.loc_type = 0 then 'KPE OPEN'   
when STM_EMAS_2722.EWAY_NAME = 'MCE' and STM_EMAS_2722.loc_type = 0 then 'MCE OPEN'   
when  (STM_EMAS_2722.EWAY_NAME = 'TUN' or STM_EMAS_2722.EWAY_NAME = 'CTE') and STM_EMAS_2722.loc_type = 1 then 'CTE TUNNEL'   
when STM_EMAS_2722.EWAY_NAME = 'KPE' and STM_EMAS_2722.loc_type = 1 then 'KPE TUNNEL'   
when STM_EMAS_2722.EWAY_NAME = 'MCE' and STM_EMAS_2722.loc_type = 1 then 'MCE TUNNEL'   
else STM_EMAS_2722.EWAY_NAME end) as EWAY_NAME,     

STM_EMAS_2722.NO_BD
FROM STM_EMAS_2722
WHERE STM_EMAS_2722.YYYYMM=:P_SELECTEDMONTH    
AND INSTR(UPPER(:P_EWAY_NAME)||',',UPPER(
(case  when  STM_EMAS_2722.EWAY_NAME = 'CTE' and STM_EMAS_2722.loc_type = 0 then 'CTE'   
when STM_EMAS_2722.EWAY_NAME = 'KPE' and STM_EMAS_2722.loc_type = 0 then 'KPE'   
when STM_EMAS_2722.EWAY_NAME = 'MCE' and STM_EMAS_2722.loc_type = 0 then 'MCE'   
when  (STM_EMAS_2722.EWAY_NAME = 'TUN' or STM_EMAS_2722.EWAY_NAME = 'CTE') and STM_EMAS_2722.loc_type = 1 then 'CTE TUNNEL'   
when STM_EMAS_2722.EWAY_NAME = 'KPE' and STM_EMAS_2722.loc_type = 1 then 'KPE TUNNEL'   
when STM_EMAS_2722.EWAY_NAME = 'MCE' and STM_EMAS_2722.loc_type = 1 then 'MCE TUNNEL'   
else STM_EMAS_2722.EWAY_NAME end) 
)||',') > 0  
--AND S_NO<11
ORDER BY S_NO]]>
      </select>
      <displayInfo x="6.13550" y="1.14575" width="0.69995" height="0.19995"/>
      <group name="G_EWAY_NAME1">
        <displayInfo x="5.81128" y="1.82495" width="2.06372" height="1.28516"
        />
        <dataItem name="EWAY_NAME1" datatype="vchar2" columnOrder="21"
         defaultWidth="100000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Eway Name1">
          <dataDescriptor expression="EWAY_NAME"
           descriptiveExpression="EWAY_NAME" order="1" width="10"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="NO_BD" oracleDatatype="number" columnOrder="22"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="No Bd">
          <dataDescriptor expression="NO_BD" descriptiveExpression="NO_BD"
           order="2" oracleDatatype="number" width="22" precision="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_4">
      <select canParse="no">
      <![CDATA[SELECT ALL 
(case  when  STM_EMAS_2723.EWAY_NAME = 'CTE' and STM_EMAS_2723.loc_type = 0 then 'CTE OPEN'   
when STM_EMAS_2723.EWAY_NAME = 'KPE' and STM_EMAS_2723.loc_type = 0 then 'KPE OPEN'   
when STM_EMAS_2723.EWAY_NAME = 'MCE' and STM_EMAS_2723.loc_type = 0 then 'MCE OPEN'   
when  (STM_EMAS_2723.EWAY_NAME = 'TUN' or STM_EMAS_2723.EWAY_NAME = 'CTE') and STM_EMAS_2723.loc_type = 1 then 'CTE TUNNEL'   
when STM_EMAS_2723.EWAY_NAME = 'KPE' and STM_EMAS_2723.loc_type = 1 then 'KPE TUNNEL'   
when STM_EMAS_2723.EWAY_NAME = 'MCE' and STM_EMAS_2723.loc_type = 1 then 'MCE TUNNEL'   
else STM_EMAS_2723.EWAY_NAME end) as EWAY_NAME,    
STM_EMAS_2723.NO_MIS
FROM STM_EMAS_2723
WHERE STM_EMAS_2723.YYYYMM=:P_SELECTEDMONTH  
AND INSTR(UPPER(:P_EWAY_NAME)||',',UPPER(
(case  when  STM_EMAS_2723.EWAY_NAME = 'CTE' and STM_EMAS_2723.loc_type = 0 then 'CTE'   
when STM_EMAS_2723.EWAY_NAME = 'KPE' and STM_EMAS_2723.loc_type = 0 then 'KPE'   
when STM_EMAS_2723.EWAY_NAME = 'MCE' and STM_EMAS_2723.loc_type = 0 then 'MCE'   
when  (STM_EMAS_2723.EWAY_NAME = 'TUN' or STM_EMAS_2723.EWAY_NAME = 'CTE') and STM_EMAS_2723.loc_type = 1 then 'CTE TUNNEL'   
when STM_EMAS_2723.EWAY_NAME = 'KPE' and STM_EMAS_2723.loc_type = 1 then 'KPE TUNNEL'   
when STM_EMAS_2723.EWAY_NAME = 'MCE' and STM_EMAS_2723.loc_type = 1 then 'MCE TUNNEL'   
else STM_EMAS_2723.EWAY_NAME end)
)||',') > 0  
--AND S_NO<11
ORDER BY S_NO]]>
      </select>
      <displayInfo x="0.04163" y="3.58313" width="0.91675" height="0.19995"/>
      <group name="G_EWAY_NAME2">
        <displayInfo x="0.04028" y="4.28333" width="1.82434" height="0.60156"
        />
        <dataItem name="EWAY_NAME2" datatype="vchar2" columnOrder="23"
         defaultWidth="100000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Eway Name2">
          <dataDescriptor expression="EWAY_NAME"
           descriptiveExpression="EWAY_NAME" order="1" width="10"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="NO_MIS" oracleDatatype="number" columnOrder="24"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="No Mis">
          <dataDescriptor expression="NO_MIS" descriptiveExpression="NO_MIS"
           order="2" oracleDatatype="number" width="22" precision="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_5">
      <select canParse="no">
      <![CDATA[SELECT ALL   
(case  when  STM_EMAS_2724.EWAY_NAME = 'CTE' and STM_EMAS_2724.loc_type = 0 then 'CTE OPEN'   
when STM_EMAS_2724.EWAY_NAME = 'KPE' and STM_EMAS_2724.loc_type = 0 then 'KPE OPEN'   
when STM_EMAS_2724.EWAY_NAME = 'MCE' and STM_EMAS_2724.loc_type = 0 then 'MCE OPEN'   
when  (STM_EMAS_2724.EWAY_NAME = 'TUN' or STM_EMAS_2724.EWAY_NAME = 'CTE') and STM_EMAS_2724.loc_type = 1 then 'CTE TUNNEL'   
when STM_EMAS_2724.EWAY_NAME = 'KPE' and STM_EMAS_2724.loc_type = 1 then 'KPE TUNNEL'   
when STM_EMAS_2724.EWAY_NAME = 'MCE' and STM_EMAS_2724.loc_type = 1 then 'MCE TUNNEL'   
else STM_EMAS_2724.EWAY_NAME end) as EWAY_NAME,   
STM_EMAS_2724.NO_TOTAL
FROM STM_EMAS_2724
WHERE STM_EMAS_2724.YYYYMM=:P_SELECTEDMONTH   
AND INSTR(UPPER(:P_EWAY_NAME)||',',UPPER(
(case  when  STM_EMAS_2724.EWAY_NAME = 'CTE' and STM_EMAS_2724.loc_type = 0 then 'CTE'   
when STM_EMAS_2724.EWAY_NAME = 'KPE' and STM_EMAS_2724.loc_type = 0 then 'KPE'   
when STM_EMAS_2724.EWAY_NAME = 'MCE' and STM_EMAS_2724.loc_type = 0 then 'MCE'   
when  (STM_EMAS_2724.EWAY_NAME = 'TUN' or STM_EMAS_2724.EWAY_NAME = 'CTE') and STM_EMAS_2724.loc_type = 1 then 'CTE TUNNEL'   
when STM_EMAS_2724.EWAY_NAME = 'KPE' and STM_EMAS_2724.loc_type = 1 then 'KPE TUNNEL'   
when STM_EMAS_2724.EWAY_NAME = 'MCE' and STM_EMAS_2724.loc_type = 1 then 'MCE TUNNEL'   
else STM_EMAS_2724.EWAY_NAME end)
)||',') > 0  
--AND S_NO<11
ORDER BY S_NO]]>
      </select>
      <displayInfo x="2.07288" y="3.58325" width="0.69995" height="0.19995"/>
      <group name="G_EWAY_NAME3">
        <displayInfo x="2.06250" y="4.28308" width="1.71875" height="0.60156"
        />
        <dataItem name="EWAY_NAME3" datatype="vchar2" columnOrder="25"
         defaultWidth="100000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Eway Name3">
          <dataDescriptor expression="EWAY_NAME"
           descriptiveExpression="EWAY_NAME" order="1" width="10"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="NO_TOTAL" oracleDatatype="number" columnOrder="26"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="No Total">
          <dataDescriptor expression="NO_TOTAL"
           descriptiveExpression="NO_TOTAL" order="2" oracleDatatype="number"
           width="22" precision="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_7">
      <select canParse="no">
      <![CDATA[SELECT ALL 
(case  when  STM_EMAS_2726.EWAY_NAME = 'CTE' and STM_EMAS_2726.loc_type = 0 then 'CTE OPEN'   
when STM_EMAS_2726.EWAY_NAME = 'KPE' and STM_EMAS_2726.loc_type = 0 then 'KPE OPEN'   
when STM_EMAS_2726.EWAY_NAME = 'MCE' and STM_EMAS_2726.loc_type = 0 then 'MCE OPEN'   
when  (STM_EMAS_2726.EWAY_NAME = 'TUN' or STM_EMAS_2726.EWAY_NAME = 'CTE') and STM_EMAS_2726.loc_type = 1 then 'CTE TUNNEL'   
when STM_EMAS_2726.EWAY_NAME = 'KPE' and STM_EMAS_2726.loc_type = 1 then 'KPE TUNNEL'   
when STM_EMAS_2726.EWAY_NAME = 'MCE' and STM_EMAS_2726.loc_type = 1 then 'MCE TUNNEL'   
else STM_EMAS_2726.EWAY_NAME end) as EWAY_NAME,    
V0,V1,V2,V3,V4,V5,V0+V1+V2+V3+V4+V5 V_TOTAL
FROM STM_EMAS_2726  
WHERE YYYYMM=:P_SELECTEDMONTH   
AND INSTR(UPPER(:P_EWAY_NAME)||',',UPPER(
(case  when  STM_EMAS_2726.EWAY_NAME = 'CTE' and STM_EMAS_2726.loc_type = 0 then 'CTE'   
when STM_EMAS_2726.EWAY_NAME = 'KPE' and STM_EMAS_2726.loc_type = 0 then 'KPE'   
when STM_EMAS_2726.EWAY_NAME = 'MCE' and STM_EMAS_2726.loc_type = 0 then 'MCE'   
when  (STM_EMAS_2726.EWAY_NAME = 'TUN' or STM_EMAS_2726.EWAY_NAME = 'CTE') and STM_EMAS_2726.loc_type = 1 then 'CTE TUNNEL'   
when STM_EMAS_2726.EWAY_NAME = 'KPE' and STM_EMAS_2726.loc_type = 1 then 'KPE TUNNEL'   
when STM_EMAS_2726.EWAY_NAME = 'MCE' and STM_EMAS_2726.loc_type = 1 then 'MCE TUNNEL'   
else STM_EMAS_2726.EWAY_NAME end)
)||',') > 0  
--AND S_NO<11
ORDER BY S_NO]]>
      </select>
      <displayInfo x="0.11450" y="5.38550" width="0.69995" height="0.19995"/>
      <group name="G_EWAY_NAME5">
        <displayInfo x="0.09375" y="5.61487" width="2.86462" height="0.77246"
        />
        <dataItem name="EWAY_NAME5" datatype="vchar2" columnOrder="27"
         defaultWidth="100000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Eway Name5">
          <dataDescriptor expression="EWAY_NAME"
           descriptiveExpression="EWAY_NAME" order="1" width="10"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="V0" oracleDatatype="number" columnOrder="28"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="V0">
          <dataDescriptor expression="V0" descriptiveExpression="V0" order="2"
           oracleDatatype="number" width="22" precision="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="V1" oracleDatatype="number" columnOrder="29"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="V1">
          <dataDescriptor expression="V1" descriptiveExpression="V1" order="3"
           oracleDatatype="number" width="22" precision="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="V2" oracleDatatype="number" columnOrder="30"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="V2">
          <dataDescriptor expression="V2" descriptiveExpression="V2" order="4"
           oracleDatatype="number" width="22" precision="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="V3" oracleDatatype="number" columnOrder="31"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="V3">
          <dataDescriptor expression="V3" descriptiveExpression="V3" order="5"
           oracleDatatype="number" width="22" precision="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="V4" oracleDatatype="number" columnOrder="32"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="V4">
          <dataDescriptor expression="V4" descriptiveExpression="V4" order="6"
           oracleDatatype="number" width="22" precision="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="V5" oracleDatatype="number" columnOrder="33"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="V5">
          <dataDescriptor expression="V5" descriptiveExpression="V5" order="7"
           oracleDatatype="number" width="22" precision="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="V_TOTAL" oracleDatatype="number" columnOrder="34"
         width="22" defaultWidth="90000" defaultHeight="10000" columnFlags="1"
         defaultLabel="V Total">
          <dataDescriptor expression="V_TOTAL" descriptiveExpression="V_TOTAL"
           order="8" oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_8">
      <select canParse="no">
      <![CDATA[SELECT ALL   
(case  when  STM_EMAS_2727.EWAY_NAME = 'CTE' and STM_EMAS_2727.loc_type = 0 then 'CTE OPEN'   
when STM_EMAS_2727.EWAY_NAME = 'KPE' and STM_EMAS_2727.loc_type = 0 then 'KPE OPEN'   
when STM_EMAS_2727.EWAY_NAME = 'MCE' and STM_EMAS_2727.loc_type = 0 then 'MCE OPEN'   
when  (STM_EMAS_2727.EWAY_NAME = 'TUN' or STM_EMAS_2727.EWAY_NAME = 'CTE') and STM_EMAS_2727.loc_type = 1 then 'CTE TUNNEL'   
when STM_EMAS_2727.EWAY_NAME = 'KPE' and STM_EMAS_2727.loc_type = 1 then 'KPE TUNNEL'   
when STM_EMAS_2727.EWAY_NAME = 'MCE' and STM_EMAS_2727.loc_type = 1 then 'MCE TUNNEL'   
else STM_EMAS_2727.EWAY_NAME end) as EWAY_NAME,    
STM_EMAS_2727.ME, STM_EMAS_2727.FT, 
STM_EMAS_2727.NP, STM_EMAS_2727.ACC, STM_EMAS_2727.UNATTEND, STM_EMAS_2727.OTH,
STM_EMAS_2727.ME+ STM_EMAS_2727.FT+STM_EMAS_2727.NP+ STM_EMAS_2727.ACC+ STM_EMAS_2727.UNATTEND+ STM_EMAS_2727.OTH G8_TOTAL  
FROM STM_EMAS_2727  
WHERE STM_EMAS_2727.YYYYMM=:P_SELECTEDMONTH   
AND INSTR(UPPER(:P_EWAY_NAME)||',',UPPER(
(case  when  STM_EMAS_2727.EWAY_NAME = 'CTE' and STM_EMAS_2727.loc_type = 0 then 'CTE'   
when STM_EMAS_2727.EWAY_NAME = 'KPE' and STM_EMAS_2727.loc_type = 0 then 'KPE'   
when STM_EMAS_2727.EWAY_NAME = 'MCE' and STM_EMAS_2727.loc_type = 0 then 'MCE'   
when  (STM_EMAS_2727.EWAY_NAME = 'TUN' or STM_EMAS_2727.EWAY_NAME = 'CTE') and STM_EMAS_2727.loc_type = 1 then 'CTE TUNNEL'   
when STM_EMAS_2727.EWAY_NAME = 'KPE' and STM_EMAS_2727.loc_type = 1 then 'KPE TUNNEL'   
when STM_EMAS_2727.EWAY_NAME = 'MCE' and STM_EMAS_2727.loc_type = 1 then 'MCE TUNNEL'   
else STM_EMAS_2727.EWAY_NAME end)
)||',') > 0  
--AND S_NO<11
ORDER BY S_NO  ]]>
      </select>
      <displayInfo x="3.54175" y="5.36462" width="0.69995" height="0.19995"/>
      <group name="G_EWAY_NAME6">
        <displayInfo x="3.55078" y="5.57495" width="2.68884" height="0.77246"
        />
        <dataItem name="EWAY_NAME6" datatype="vchar2" columnOrder="35"
         defaultWidth="100000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Eway Name6">
          <dataDescriptor expression="EWAY_NAME"
           descriptiveExpression="EWAY_NAME" order="1" width="10"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="ME" oracleDatatype="number" columnOrder="36"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Me">
          <dataDescriptor expression="ME" descriptiveExpression="ME" order="2"
           oracleDatatype="number" width="22" precision="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="FT" oracleDatatype="number" columnOrder="37"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Ft">
          <dataDescriptor expression="FT" descriptiveExpression="FT" order="3"
           oracleDatatype="number" width="22" precision="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="NP" oracleDatatype="number" columnOrder="38"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Np">
          <dataDescriptor expression="NP" descriptiveExpression="NP" order="4"
           oracleDatatype="number" width="22" precision="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="ACC" oracleDatatype="number" columnOrder="39"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Acc">
          <dataDescriptor expression="ACC" descriptiveExpression="ACC"
           order="5" oracleDatatype="number" width="22" precision="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="UNATTEND" oracleDatatype="number" columnOrder="40"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Unattend">
          <dataDescriptor expression="UNATTEND"
           descriptiveExpression="UNATTEND" order="6" oracleDatatype="number"
           width="22" precision="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="OTH" oracleDatatype="number" columnOrder="41"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Oth">
          <dataDescriptor expression="OTH" descriptiveExpression="OTH"
           order="7" oracleDatatype="number" width="22" precision="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="G8_TOTAL" oracleDatatype="number" columnOrder="42"
         width="22" defaultWidth="90000" defaultHeight="10000" columnFlags="1"
         defaultLabel="G8 Total">
          <dataDescriptor expression="G8_TOTAL"
           descriptiveExpression="G8_TOTAL" order="8" oracleDatatype="number"
           width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_9">
      <select canParse="no">
      <![CDATA[SELECT    
STM_EMAS_2731.EWAY_NAME,  
STM_EMAS_2731.NO_VEH_ATTEND, STM_EMAS_2731.NO_VEH_TOWED, 
STM_EMAS_2731.NO_CASE_RESP, STM_EMAS_2731.NO_CASE_CLEARED,

STM_EMAS_2731.AVG_RESP_TIME, STM_EMAS_2731.AVG_CLEAR_TIME, 
STM_EMAS_2731.AVG_RESP_TIME+ STM_EMAS_2731.AVG_CLEAR_TIME as AVG_RECOV_TIME, 

nvl(rspclr.NO_RESP15,0) as NO_RESP15, nvl(rspclr.NO_CLEARED12,0) as NO_CLEARED12, nvl(rspclr.NO_RECOV27,0) as NO_RECOV27, 

decode(STM_EMAS_2731.NO_CASE_RESP, 0, 0,(nvl(rspclr.NO_RESP15,0)/STM_EMAS_2731.NO_CASE_RESP)*100)  as RESP_PERCENT, 

decode(STM_EMAS_2731.NO_CASE_CLEARED, 0, 0,(nvl(rspclr.NO_CLEARED12,0)/STM_EMAS_2731.NO_CASE_CLEARED)*100)  as CLEAR_PERCENT,           

decode(STM_EMAS_2731.NO_CASE_CLEARED, 0, 0,(nvl(rspclr.NO_RECOV27,0)/STM_EMAS_2731.NO_CASE_CLEARED)*100) as RECO_PERCENT    

FROM STM_EMAS_2731  

left outer join 

(select YYYYMM, eway_name,  
count(case when response <= :P_CLEARANCE then 1 else null end)  as NO_RESP15,  
count(case when clearance <= :P_RESPONSE then 1 else null end)  as NO_CLEARED12,  
count(case when response + clearance <= :P_RESPONSE +  :P_CLEARANCE then 1 else null end) as NO_RECOV27            

from STM_EMAS_2731 where  
YYYYMM = :P_SELECTEDMONTH       
AND  (detail_flag is not null and detail_flag = 'Y' )      
AND (response <= :P_CLEARANCE OR clearance <= :P_RESPONSE  OR  (response + clearance) <= (:P_RESPONSE + :P_CLEARANCE) )        
AND eway_name not in ('CTE', 'KPE')        
AND INSTR(UPPER(:P_EWAY_NAME)||',',UPPER(EWAY_NAME)||',') > 0  
group by YYYYMM, eway_name   
)  rspclr on STM_EMAS_2731.YYYYMM = rspclr.YYYYMM and STM_EMAS_2731.eway_name = rspclr.eway_name   

where STM_EMAS_2731.YYYYMM=:p_selectedmonth   
AND (STM_EMAS_2731.detail_flag is null or STM_EMAS_2731.detail_flag <> 'Y' )       
AND STM_EMAS_2731.EWAY_NAME not in ('CTE', 'KPE')          
AND INSTR(UPPER(:P_EWAY_NAME)||',',UPPER(STM_EMAS_2731.EWAY_NAME)||',') > 0  
--AND S_NO<11  
order by s_no   ]]>
      </select>
      <displayInfo x="0.29163" y="7.15625" width="0.69995" height="0.19995"/>
      <group name="G_NO_VEH_ATTEND">
        <displayInfo x="0.07166" y="7.62708" width="2.38672" height="1.62695"
        />
        <dataItem name="NO_VEH_ATTEND" oracleDatatype="number"
         columnOrder="51" width="22" defaultWidth="70000"
         defaultHeight="10000" columnFlags="1" defaultLabel="No Veh Attend">
          <dataDescriptor expression="NO_VEH_ATTEND"
           descriptiveExpression="NO_VEH_ATTEND" order="2"
           oracleDatatype="number" width="22" precision="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="NO_CASE_RESP" oracleDatatype="number" columnOrder="52"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="No Case Resp">
          <dataDescriptor expression="NO_CASE_RESP"
           descriptiveExpression="NO_CASE_RESP" order="4"
           oracleDatatype="number" width="22" precision="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="NO_CASE_CLEARED" oracleDatatype="number"
         columnOrder="53" width="22" defaultWidth="70000"
         defaultHeight="10000" columnFlags="1" defaultLabel="No Case Cleared">
          <dataDescriptor expression="NO_CASE_CLEARED"
           descriptiveExpression="NO_CASE_CLEARED" order="5"
           oracleDatatype="number" width="22" precision="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="NO_RESP15" oracleDatatype="number" columnOrder="54"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="No Resp15">
          <dataDescriptor expression="NO_RESP15"
           descriptiveExpression="NO_RESP15" order="9" oracleDatatype="number"
           width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="NO_CLEARED12" oracleDatatype="number" columnOrder="55"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="No Cleared12">
          <dataDescriptor expression="NO_CLEARED12"
           descriptiveExpression="NO_CLEARED12" order="10"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="NO_RECOV27" oracleDatatype="number" columnOrder="56"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="No Recov27">
          <dataDescriptor expression="NO_RECOV27"
           descriptiveExpression="NO_RECOV27" order="11"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="EWAY_NAME7" datatype="vchar2" columnOrder="50"
         width="50" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Eway Name7">
          <dataDescriptor expression="EWAY_NAME"
           descriptiveExpression="EWAY_NAME" order="1" width="50"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="NO_VEH_TOWED" oracleDatatype="number" columnOrder="43"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="No Veh Towed">
          <dataDescriptor expression="NO_VEH_TOWED"
           descriptiveExpression="NO_VEH_TOWED" order="3"
           oracleDatatype="number" width="22" precision="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="AVG_RESP_TIME" oracleDatatype="number"
         columnOrder="44" width="22" defaultWidth="70000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Avg Resp Time">
          <dataDescriptor expression="AVG_RESP_TIME"
           descriptiveExpression="AVG_RESP_TIME" order="6"
           oracleDatatype="number" width="22" scale="1" precision="7"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="AVG_CLEAR_TIME" oracleDatatype="number"
         columnOrder="45" width="22" defaultWidth="70000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Avg Clear Time">
          <dataDescriptor expression="AVG_CLEAR_TIME"
           descriptiveExpression="AVG_CLEAR_TIME" order="7"
           oracleDatatype="number" width="22" scale="1" precision="7"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="AVG_RECOV_TIME" oracleDatatype="number"
         columnOrder="49" width="22" defaultWidth="90000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Avg Reco Time">
          <xmlSettings xmlTag="AVG_RECO_TIME"/>
          <dataDescriptor expression="AVG_RECOV_TIME"
           descriptiveExpression="AVG_RECOV_TIME" order="8"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="RESP_PERCENT" oracleDatatype="number" columnOrder="46"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Resp Percent">
          <dataDescriptor expression="RESP_PERCENT"
           descriptiveExpression="RESP_PERCENT" order="12"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CLEAR_PERCENT" oracleDatatype="number"
         columnOrder="47" width="22" defaultWidth="70000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Clear Percent">
          <dataDescriptor expression="CLEAR_PERCENT"
           descriptiveExpression="CLEAR_PERCENT" order="13"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="RECO_PERCENT" oracleDatatype="number" columnOrder="48"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Reco Percent">
          <dataDescriptor expression="RECO_PERCENT"
           descriptiveExpression="RECO_PERCENT" order="14"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_10">
      <select canParse="no">
      <![CDATA[SELECT ALL   
STM_EMAS_2732.EWAY_NAME,  
STM_EMAS_2732.NO_VEH_ATTEND, STM_EMAS_2732.NO_VEH_TOWED, 
STM_EMAS_2732.NO_CASE_RESP, STM_EMAS_2732.NO_CASE_CLEARED,

STM_EMAS_2732.AVG_RESP_TIME, STM_EMAS_2732.AVG_CLEAR_TIME, 
STM_EMAS_2732.AVG_RESP_TIME+ STM_EMAS_2732.AVG_CLEAR_TIME as AVG_RECOV_TIME, 

nvl(rspclr.NO_RESP15,0) as NO_RESP15, nvl(rspclr.NO_CLEARED12,0) as NO_CLEARED12, nvl(rspclr.NO_RECOV27,0) as NO_RECOV27, 

decode(STM_EMAS_2732.NO_CASE_RESP, 0, 0,(nvl(rspclr.NO_RESP15,0)/STM_EMAS_2732.NO_CASE_RESP)*100)  as RESP_PERCENT, 

decode(STM_EMAS_2732.NO_CASE_CLEARED, 0, 0,(nvl(rspclr.NO_CLEARED12,0)/STM_EMAS_2732.NO_CASE_CLEARED)*100)  as CLEAR_PERCENT,           

decode(STM_EMAS_2732.NO_CASE_CLEARED, 0, 0,(nvl(rspclr.NO_RECOV27,0)/STM_EMAS_2732.NO_CASE_CLEARED)*100) as RECO_PERCENT    

FROM STM_EMAS_2732  

left outer join 

(select YYYYMM, eway_name,  
count(case when response <= :P_CLEARANCE then 1 else null end)  as NO_RESP15,  
count(case when clearance <= :P_RESPONSE  then 1 else null end)  as NO_CLEARED12,  
count(case when response + clearance <= :P_RESPONSE +  :P_CLEARANCE then 1 else null end) as NO_RECOV27            

from STM_EMAS_2732 where  
YYYYMM = :P_SELECTEDMONTH       
AND  (detail_flag is not null and detail_flag = 'Y' )     
AND (response <= :P_CLEARANCE OR clearance <= :P_RESPONSE  OR  (response + clearance) <= (:P_RESPONSE + :P_CLEARANCE) )         
AND eway_name not in ('CTE', 'KPE')        
AND INSTR(UPPER(:P_EWAY_NAME)||',',UPPER(EWAY_NAME)||',') > 0  
group by YYYYMM, eway_name   
)  rspclr on STM_EMAS_2732.YYYYMM = rspclr.YYYYMM and STM_EMAS_2732.eway_name = rspclr.eway_name   

where STM_EMAS_2732.YYYYMM=:p_selectedmonth   
AND (STM_EMAS_2732.detail_flag is null or STM_EMAS_2732.detail_flag <> 'Y' )       
AND STM_EMAS_2732.EWAY_NAME not in ('CTE', 'KPE')          
AND INSTR(UPPER(:P_EWAY_NAME)||',',UPPER(STM_EMAS_2732.EWAY_NAME)||',') > 0  
--AND S_NO<11  
order by s_no   ]]>
      </select>
      <displayInfo x="1.10425" y="9.64575" width="0.69995" height="0.19995"/>
      <group name="G_NO_VEH_ATTEND1">
        <displayInfo x="0.07288" y="10.01050" width="2.36462" height="1.28516"
        />
        <dataItem name="NO_VEH_ATTEND1" oracleDatatype="number"
         columnOrder="65" width="22" defaultWidth="70000"
         defaultHeight="10000" columnFlags="1" defaultLabel="No Veh Attend1">
          <dataDescriptor expression="NO_VEH_ATTEND"
           descriptiveExpression="NO_VEH_ATTEND" order="2"
           oracleDatatype="number" width="22" precision="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="NO_CASE_RESP1" oracleDatatype="number"
         columnOrder="66" width="22" defaultWidth="70000"
         defaultHeight="10000" columnFlags="1" defaultLabel="No Case Resp1">
          <dataDescriptor expression="NO_CASE_RESP"
           descriptiveExpression="NO_CASE_RESP" order="4"
           oracleDatatype="number" width="22" precision="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="NO_CASE_CLEARED1" oracleDatatype="number"
         columnOrder="67" width="22" defaultWidth="70000"
         defaultHeight="10000" columnFlags="1" defaultLabel="No Case Cleared1">
          <dataDescriptor expression="NO_CASE_CLEARED"
           descriptiveExpression="NO_CASE_CLEARED" order="5"
           oracleDatatype="number" width="22" precision="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="NO_RESP1" oracleDatatype="number" columnOrder="68"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="No Resp1">
          <dataDescriptor expression="NO_RESP15"
           descriptiveExpression="NO_RESP15" order="9" oracleDatatype="number"
           width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="NO_CLEARED1" oracleDatatype="number" columnOrder="69"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="No Cleared1">
          <dataDescriptor expression="NO_CLEARED12"
           descriptiveExpression="NO_CLEARED12" order="10"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="NO_RECOV1" oracleDatatype="number" columnOrder="70"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="No Recov1">
          <dataDescriptor expression="NO_RECOV27"
           descriptiveExpression="NO_RECOV27" order="11"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="EWAY_NAME8" datatype="vchar2" columnOrder="57"
         width="50" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Eway Name8">
          <dataDescriptor expression="EWAY_NAME"
           descriptiveExpression="EWAY_NAME" order="1" width="50"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="NO_VEH_TOWED1" oracleDatatype="number"
         columnOrder="58" width="22" defaultWidth="70000"
         defaultHeight="10000" columnFlags="1" defaultLabel="No Veh Towed1">
          <dataDescriptor expression="NO_VEH_TOWED"
           descriptiveExpression="NO_VEH_TOWED" order="3"
           oracleDatatype="number" width="22" precision="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="AVG_RESP_TIME1" oracleDatatype="number"
         columnOrder="59" width="22" defaultWidth="70000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Avg Resp Time1">
          <dataDescriptor expression="AVG_RESP_TIME"
           descriptiveExpression="AVG_RESP_TIME" order="6"
           oracleDatatype="number" width="22" scale="1" precision="7"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="AVG_CLEAR_TIME1" oracleDatatype="number"
         columnOrder="60" width="22" defaultWidth="70000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Avg Clear Time1">
          <dataDescriptor expression="AVG_CLEAR_TIME"
           descriptiveExpression="AVG_CLEAR_TIME" order="7"
           oracleDatatype="number" width="22" scale="1" precision="7"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="AVG_RECOV_TIME1" oracleDatatype="number"
         columnOrder="61" width="22" defaultWidth="90000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Avg Recov Time1">
          <dataDescriptor expression="AVG_RECOV_TIME"
           descriptiveExpression="AVG_RECOV_TIME" order="8"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="RESP_PERCENT1" oracleDatatype="number"
         columnOrder="62" width="22" defaultWidth="70000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Resp Percent1">
          <dataDescriptor expression="RESP_PERCENT"
           descriptiveExpression="RESP_PERCENT" order="12"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CLEAR_PERCENT1" oracleDatatype="number"
         columnOrder="63" width="22" defaultWidth="70000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Clear Percent1">
          <dataDescriptor expression="CLEAR_PERCENT"
           descriptiveExpression="CLEAR_PERCENT" order="13"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="RECO_PERCENT1" oracleDatatype="number"
         columnOrder="64" width="22" defaultWidth="70000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Reco Percent1">
          <dataDescriptor expression="RECO_PERCENT"
           descriptiveExpression="RECO_PERCENT" order="14"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_11">
      <select canParse="no">
      <![CDATA[SELECT ALL   
STM_EMAS_2733.EWAY_NAME,  
STM_EMAS_2733.NO_VEH_ATTEND, STM_EMAS_2733.NO_VEH_TOWED, 
STM_EMAS_2733.NO_CASE_RESP, STM_EMAS_2733.NO_CASE_CLEARED,

STM_EMAS_2733.AVG_RESP_TIME, STM_EMAS_2733.AVG_CLEAR_TIME, 
STM_EMAS_2733.AVG_RESP_TIME+ STM_EMAS_2733.AVG_CLEAR_TIME as AVG_RECOV_TIME, 

nvl(rspclr.NO_RESP15,0) as NO_RESP15, nvl(rspclr.NO_CLEARED12,0) as NO_CLEARED12, nvl(rspclr.NO_RECOV27,0) as NO_RECOV27, 

decode(STM_EMAS_2733.NO_CASE_RESP, 0, 0,(nvl(rspclr.NO_RESP15,0)/STM_EMAS_2733.NO_CASE_RESP)*100)  as RESP_PERCENT, 

decode(STM_EMAS_2733.NO_CASE_CLEARED, 0, 0,(nvl(rspclr.NO_CLEARED12,0)/STM_EMAS_2733.NO_CASE_CLEARED)*100)  as CLEAR_PERCENT,           

decode(STM_EMAS_2733.NO_CASE_CLEARED, 0, 0,(nvl(rspclr.NO_RECOV27,0)/STM_EMAS_2733.NO_CASE_CLEARED)*100) as RECO_PERCENT    

FROM STM_EMAS_2733  

left outer join 

(select YYYYMM, eway_name,  
count(case when response <= :P_CLEARANCE then 1 else null end)  as NO_RESP15,  
count(case when clearance <= :P_RESPONSE then 1 else null end)  as NO_CLEARED12,  
count(case when response + clearance <= :P_RESPONSE +  :P_CLEARANCE then 1 else null end) as NO_RECOV27            

from STM_EMAS_2733 where  
YYYYMM = :P_SELECTEDMONTH       
AND  (detail_flag is not null and detail_flag = 'Y')      
AND (response <= :P_CLEARANCE OR clearance <= :P_RESPONSE OR  (response + clearance) <= (:P_RESPONSE + :P_CLEARANCE) )      
AND eway_name not in ('CTE', 'KPE')        
AND INSTR(UPPER(:P_EWAY_NAME)||',',UPPER(EWAY_NAME)||',') > 0  
group by YYYYMM, eway_name   
)  rspclr on STM_EMAS_2733.YYYYMM = rspclr.YYYYMM and STM_EMAS_2733.eway_name = rspclr.eway_name   

where STM_EMAS_2733.YYYYMM=:p_selectedmonth   
AND (STM_EMAS_2733.detail_flag is null or STM_EMAS_2733.detail_flag <> 'Y')        
AND STM_EMAS_2733.EWAY_NAME not in ('CTE', 'KPE')         
AND INSTR(UPPER(:P_EWAY_NAME)||',',UPPER(STM_EMAS_2733.EWAY_NAME)||',') > 0   
--AND S_NO<11  
order by s_no   ]]>
      </select>
      <displayInfo x="1.16687" y="11.63513" width="0.69995" height="0.19995"/>
      <group name="G_NO_VEH_ATTEND2">
        <displayInfo x="0.07288" y="12.06445" width="2.85413" height="1.62695"
        />
        <dataItem name="NO_VEH_ATTEND2" oracleDatatype="number"
         columnOrder="79" width="22" defaultWidth="70000"
         defaultHeight="10000" columnFlags="1" defaultLabel="No Veh Attend2">
          <dataDescriptor expression="NO_VEH_ATTEND"
           descriptiveExpression="NO_VEH_ATTEND" order="2"
           oracleDatatype="number" width="22" precision="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="NO_CASE_RESP2" oracleDatatype="number"
         columnOrder="80" width="22" defaultWidth="70000"
         defaultHeight="10000" columnFlags="1" defaultLabel="No Case Resp2">
          <dataDescriptor expression="NO_CASE_RESP"
           descriptiveExpression="NO_CASE_RESP" order="4"
           oracleDatatype="number" width="22" precision="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="NO_CASE_CLEARED2" oracleDatatype="number"
         columnOrder="81" width="22" defaultWidth="70000"
         defaultHeight="10000" columnFlags="1" defaultLabel="No Case Cleared2">
          <dataDescriptor expression="NO_CASE_CLEARED"
           descriptiveExpression="NO_CASE_CLEARED" order="5"
           oracleDatatype="number" width="22" precision="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="NO_RESP2" oracleDatatype="number" columnOrder="82"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="No Resp2">
          <dataDescriptor expression="NO_RESP15"
           descriptiveExpression="NO_RESP15" order="9" oracleDatatype="number"
           width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="NO_CLEARED2" oracleDatatype="number" columnOrder="83"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="No Cleared2">
          <dataDescriptor expression="NO_CLEARED12"
           descriptiveExpression="NO_CLEARED12" order="10"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="NO_RECOV2" oracleDatatype="number" columnOrder="84"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="No Recov2">
          <dataDescriptor expression="NO_RECOV27"
           descriptiveExpression="NO_RECOV27" order="11"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="EWAY_NAME9" datatype="vchar2" columnOrder="71"
         width="50" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Eway Name9">
          <dataDescriptor expression="EWAY_NAME"
           descriptiveExpression="EWAY_NAME" order="1" width="50"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="NO_VEH_TOWED2" oracleDatatype="number"
         columnOrder="72" width="22" defaultWidth="70000"
         defaultHeight="10000" columnFlags="1" defaultLabel="No Veh Towed2">
          <dataDescriptor expression="NO_VEH_TOWED"
           descriptiveExpression="NO_VEH_TOWED" order="3"
           oracleDatatype="number" width="22" precision="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="AVG_RESP_TIME2" oracleDatatype="number"
         columnOrder="73" width="22" defaultWidth="70000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Avg Resp Time2">
          <dataDescriptor expression="AVG_RESP_TIME"
           descriptiveExpression="AVG_RESP_TIME" order="6"
           oracleDatatype="number" width="22" scale="1" precision="7"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="AVG_CLEAR_TIME2" oracleDatatype="number"
         columnOrder="74" width="22" defaultWidth="70000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Avg Clear Time2">
          <dataDescriptor expression="AVG_CLEAR_TIME"
           descriptiveExpression="AVG_CLEAR_TIME" order="7"
           oracleDatatype="number" width="22" scale="1" precision="7"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="AVG_RECOV_TIME2" oracleDatatype="number"
         columnOrder="75" width="22" defaultWidth="90000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Avg Recov Time2">
          <dataDescriptor expression="AVG_RECOV_TIME"
           descriptiveExpression="AVG_RECOV_TIME" order="8"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="RESP_PERCENT2" oracleDatatype="number"
         columnOrder="76" width="22" defaultWidth="70000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Resp Percent2">
          <dataDescriptor expression="RESP_PERCENT"
           descriptiveExpression="RESP_PERCENT" order="12"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CLEAR_PERCENT2" oracleDatatype="number"
         columnOrder="77" width="22" defaultWidth="70000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Clear Percent2">
          <dataDescriptor expression="CLEAR_PERCENT"
           descriptiveExpression="CLEAR_PERCENT" order="13"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="RECO_PERCENT2" oracleDatatype="number"
         columnOrder="78" width="22" defaultWidth="70000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Reco Percent2">
          <dataDescriptor expression="RECO_PERCENT"
           descriptiveExpression="RECO_PERCENT" order="14"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_12">
      <select canParse="no">
      <![CDATA[SELECT ALL   
STM_EMAS_2734.EWAY_NAME,  
STM_EMAS_2734.NO_VEH_ATTEND, STM_EMAS_2734.NO_VEH_TOWED, 
STM_EMAS_2734.NO_CASE_RESP, STM_EMAS_2734.NO_CASE_CLEARED,

STM_EMAS_2734.AVG_RESP_TIME, STM_EMAS_2734.AVG_CLEAR_TIME, 
STM_EMAS_2734.AVG_RESP_TIME+ STM_EMAS_2734.AVG_CLEAR_TIME as AVG_RECOV_TIME, 

nvl(rspclr.NO_RESP10,0) as NO_RESP10, nvl(rspclr.NO_CLEARED8,0) as NO_CLEARED8, nvl(rspclr.NO_RECOV18,0) as NO_RECOV18, 

decode(STM_EMAS_2734.NO_CASE_RESP, 0, 0,(nvl(rspclr.NO_RESP10,0)/STM_EMAS_2734.NO_CASE_RESP)*100)  as RESP_PERCENT, 

decode(STM_EMAS_2734.NO_CASE_CLEARED, 0, 0,(nvl(rspclr.NO_CLEARED8,0)/STM_EMAS_2734.NO_CASE_CLEARED)*100)  as CLEAR_PERCENT,           

decode(STM_EMAS_2734.NO_CASE_CLEARED, 0, 0,(nvl(rspclr.NO_RECOV18,0)/STM_EMAS_2734.NO_CASE_CLEARED)*100) as RECO_PERCENT    

FROM STM_EMAS_2734  

left outer join 

(select YYYYMM, eway_name,  
count(case when response <= :P_CLEARANCE then 1 else null end)  as NO_RESP10,  
count(case when clearance <= :P_RESPONSE  then 1 else null end)  as NO_CLEARED8,  
count(case when response + clearance <= :P_RESPONSE +  :P_CLEARANCE then 1 else null end) as NO_RECOV18            

from STM_EMAS_2734 where  
YYYYMM = :P_SELECTEDMONTH       
AND INSTR(UPPER(:P_EWAY_NAME)||',',UPPER(
(case  when  EWAY_NAME = 'TUN' or EWAY_NAME = 'CTE' then 'CTE TUNNEL'   
when EWAY_NAME = 'KPE' then 'KPE TUNNEL'   
when EWAY_NAME = 'MCE' then 'MCE TUNNEL'   
else EWAY_NAME end)
)||',') > 0  
AND  (detail_flag is not null and detail_flag = 'Y' )     
AND (response <=:P_CLEARANCE OR clearance <= :P_RESPONSE  OR  (response + clearance) <= (:P_RESPONSE + :P_CLEARANCE) )                 
group by YYYYMM, eway_name   
)  rspclr on STM_EMAS_2734.YYYYMM = rspclr.YYYYMM and STM_EMAS_2734.eway_name = rspclr.eway_name   

where STM_EMAS_2734.YYYYMM=:p_selectedmonth   
AND INSTR(UPPER(:P_EWAY_NAME)||',',UPPER(
(case  when  STM_EMAS_2734.EWAY_NAME = 'TUN' or STM_EMAS_2734.EWAY_NAME = 'CTE' then 'CTE TUNNEL'   
when STM_EMAS_2734.EWAY_NAME = 'KPE' then 'KPE TUNNEL'   
when STM_EMAS_2734.EWAY_NAME = 'MCE' then 'MCE TUNNEL'   
else STM_EMAS_2734.EWAY_NAME end)
)||',') > 0  
AND (STM_EMAS_2734.detail_flag is null or STM_EMAS_2734.detail_flag <> 'Y')                   
order by s_no   ]]>
      </select>
      <displayInfo x="0.68762" y="14.19299" width="0.69995" height="0.25232"/>
      <group name="G_NO_RESP10">
        <displayInfo x="0.22766" y="14.83386" width="1.70251" height="1.62695"
        />
        <dataItem name="NO_RESP10" oracleDatatype="number" columnOrder="96"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="No Resp10">
          <dataDescriptor expression="NO_RESP10"
           descriptiveExpression="NO_RESP10" order="9" oracleDatatype="number"
           width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="NO_CLEARED8" oracleDatatype="number" columnOrder="97"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="No Cleared8">
          <dataDescriptor expression="NO_CLEARED8"
           descriptiveExpression="NO_CLEARED8" order="10"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="NO_RECOV18" oracleDatatype="number" columnOrder="98"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="No Recov18">
          <dataDescriptor expression="NO_RECOV18"
           descriptiveExpression="NO_RECOV18" order="11"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="NO_VEH_ATTEND3" oracleDatatype="number"
         columnOrder="93" width="22" defaultWidth="70000"
         defaultHeight="10000" columnFlags="1" defaultLabel="No Veh Attend3">
          <dataDescriptor expression="NO_VEH_ATTEND"
           descriptiveExpression="NO_VEH_ATTEND" order="2"
           oracleDatatype="number" width="22" precision="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="NO_CASE_RESP3" oracleDatatype="number"
         columnOrder="94" width="22" defaultWidth="70000"
         defaultHeight="10000" columnFlags="1" defaultLabel="No Case Resp3">
          <dataDescriptor expression="NO_CASE_RESP"
           descriptiveExpression="NO_CASE_RESP" order="4"
           oracleDatatype="number" width="22" precision="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="NO_CASE_CLEARED3" oracleDatatype="number"
         columnOrder="95" width="22" defaultWidth="70000"
         defaultHeight="10000" columnFlags="1" defaultLabel="No Case Cleared3">
          <dataDescriptor expression="NO_CASE_CLEARED"
           descriptiveExpression="NO_CASE_CLEARED" order="5"
           oracleDatatype="number" width="22" precision="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="EWAY_NAME10" datatype="vchar2" columnOrder="85"
         width="50" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Eway Name10">
          <dataDescriptor expression="EWAY_NAME"
           descriptiveExpression="EWAY_NAME" order="1" width="50"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="NO_VEH_TOWED3" oracleDatatype="number"
         columnOrder="86" width="22" defaultWidth="70000"
         defaultHeight="10000" columnFlags="1" defaultLabel="No Veh Towed3">
          <dataDescriptor expression="NO_VEH_TOWED"
           descriptiveExpression="NO_VEH_TOWED" order="3"
           oracleDatatype="number" width="22" precision="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="AVG_RESP_TIME3" oracleDatatype="number"
         columnOrder="87" width="22" defaultWidth="70000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Avg Resp Time3">
          <dataDescriptor expression="AVG_RESP_TIME"
           descriptiveExpression="AVG_RESP_TIME" order="6"
           oracleDatatype="number" width="22" scale="1" precision="7"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="AVG_CLEAR_TIME3" oracleDatatype="number"
         columnOrder="88" width="22" defaultWidth="70000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Avg Clear Time3">
          <dataDescriptor expression="AVG_CLEAR_TIME"
           descriptiveExpression="AVG_CLEAR_TIME" order="7"
           oracleDatatype="number" width="22" scale="1" precision="7"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="AVG_RECOV_TIME3" oracleDatatype="number"
         columnOrder="89" width="22" defaultWidth="90000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Avg Recov Time3">
          <dataDescriptor expression="AVG_RECOV_TIME"
           descriptiveExpression="AVG_RECOV_TIME" order="8"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="RESP_PERCENT3" oracleDatatype="number"
         columnOrder="90" width="22" defaultWidth="70000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Resp Percent3">
          <dataDescriptor expression="RESP_PERCENT"
           descriptiveExpression="RESP_PERCENT" order="12"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CLEAR_PERCENT3" oracleDatatype="number"
         columnOrder="91" width="22" defaultWidth="70000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Clear Percent3">
          <dataDescriptor expression="CLEAR_PERCENT"
           descriptiveExpression="CLEAR_PERCENT" order="13"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="RECO_PERCENT3" oracleDatatype="number"
         columnOrder="92" width="22" defaultWidth="70000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Reco Percent3">
          <dataDescriptor expression="RECO_PERCENT"
           descriptiveExpression="RECO_PERCENT" order="14"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_13">
      <select canParse="no">
      <![CDATA[SELECT ALL   
STM_EMAS_2735.EWAY_NAME,  
STM_EMAS_2735.NO_VEH_ATTEND, STM_EMAS_2735.NO_VEH_TOWED, 
STM_EMAS_2735.NO_CASE_RESP, STM_EMAS_2735.NO_CASE_CLEARED,

STM_EMAS_2735.AVG_RESP_TIME, STM_EMAS_2735.AVG_CLEAR_TIME, 
STM_EMAS_2735.AVG_RESP_TIME+ STM_EMAS_2735.AVG_CLEAR_TIME as AVG_RECOV_TIME, 

nvl(rspclr.NO_RESP10,0) as NO_RESP10, nvl(rspclr.NO_CLEARED8,0) as NO_CLEARED8, nvl(rspclr.NO_RECOV18,0) as NO_RECOV18, 

decode(STM_EMAS_2735.NO_CASE_RESP, 0, 0,(nvl(rspclr.NO_RESP10,0)/STM_EMAS_2735.NO_CASE_RESP)*100)  as RESP_PERCENT, 

decode(STM_EMAS_2735.NO_CASE_CLEARED, 0, 0,(nvl(rspclr.NO_CLEARED8,0)/STM_EMAS_2735.NO_CASE_CLEARED)*100)  as CLEAR_PERCENT,           

decode(STM_EMAS_2735.NO_CASE_CLEARED, 0, 0,(nvl(rspclr.NO_RECOV18,0)/STM_EMAS_2735.NO_CASE_CLEARED)*100) as RECO_PERCENT    

FROM STM_EMAS_2735  

left outer join 

(select YYYYMM, eway_name,  
count(case when response <= :P_CLEARANCE then 1 else null end)  as NO_RESP10,  
count(case when clearance <= :P_RESPONSE then 1 else null end)  as NO_CLEARED8,  
count(case when response + clearance <= :P_RESPONSE +  :P_CLEARANCE then 1 else null end) as NO_RECOV18            

from STM_EMAS_2735 where  
YYYYMM = :P_SELECTEDMONTH       
AND INSTR(UPPER(:P_EWAY_NAME)||',',UPPER(
(case  when  EWAY_NAME = 'TUN' or EWAY_NAME = 'CTE' then 'CTE TUNNEL'   
when EWAY_NAME = 'KPE' then 'KPE TUNNEL'   
when EWAY_NAME = 'MCE' then 'MCE TUNNEL'   
else EWAY_NAME end)
)||',') > 0  
AND  (detail_flag is not null and detail_flag = 'Y' )    
AND (response <= :P_CLEARANCE OR clearance <= :P_RESPONSE OR  (response + clearance) <= (:P_RESPONSE + :P_CLEARANCE) )                
group by YYYYMM, eway_name   
)  rspclr on STM_EMAS_2735.YYYYMM = rspclr.YYYYMM and STM_EMAS_2735.eway_name = rspclr.eway_name   

where STM_EMAS_2735.YYYYMM=:p_selectedmonth   
AND INSTR(UPPER(:P_EWAY_NAME)||',',UPPER(
(case  when  STM_EMAS_2735.EWAY_NAME = 'TUN' or STM_EMAS_2735.EWAY_NAME = 'CTE' then 'CTE TUNNEL'   
when STM_EMAS_2735.EWAY_NAME = 'KPE' then 'KPE TUNNEL'   
when STM_EMAS_2735.EWAY_NAME = 'MCE' then 'MCE TUNNEL'   
else STM_EMAS_2735.EWAY_NAME end)
)||',') > 0  
AND (STM_EMAS_2735.detail_flag is null or STM_EMAS_2735.detail_flag <> 'Y' )                 
order by s_no   ]]>
      </select>
      <displayInfo x="0.58325" y="16.69312" width="0.69995" height="0.23401"/>
      <group name="G_NO_RESP3">
        <displayInfo x="0.20728" y="17.31128" width="1.70251" height="1.45605"
        />
        <dataItem name="NO_RESP3" oracleDatatype="number" columnOrder="110"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="No Resp3">
          <dataDescriptor expression="NO_RESP10"
           descriptiveExpression="NO_RESP10" order="9" oracleDatatype="number"
           width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="NO_CLEARED3" oracleDatatype="number" columnOrder="111"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="No Cleared3">
          <dataDescriptor expression="NO_CLEARED8"
           descriptiveExpression="NO_CLEARED8" order="10"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="NO_RECOV3" oracleDatatype="number" columnOrder="112"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="No Recov3">
          <dataDescriptor expression="NO_RECOV18"
           descriptiveExpression="NO_RECOV18" order="11"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="NO_VEH_ATTEND4" oracleDatatype="number"
         columnOrder="107" width="22" defaultWidth="70000"
         defaultHeight="10000" columnFlags="1" defaultLabel="No Veh Attend4">
          <dataDescriptor expression="NO_VEH_ATTEND"
           descriptiveExpression="NO_VEH_ATTEND" order="2"
           oracleDatatype="number" width="22" precision="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="NO_CASE_RESP4" oracleDatatype="number"
         columnOrder="108" width="22" defaultWidth="70000"
         defaultHeight="10000" columnFlags="1" defaultLabel="No Case Resp4">
          <dataDescriptor expression="NO_CASE_RESP"
           descriptiveExpression="NO_CASE_RESP" order="4"
           oracleDatatype="number" width="22" precision="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="NO_CASE_CLEARED4" oracleDatatype="number"
         columnOrder="109" width="22" defaultWidth="70000"
         defaultHeight="10000" columnFlags="1" defaultLabel="No Case Cleared4">
          <dataDescriptor expression="NO_CASE_CLEARED"
           descriptiveExpression="NO_CASE_CLEARED" order="5"
           oracleDatatype="number" width="22" precision="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="EWAY_NAME11" datatype="vchar2" columnOrder="99"
         width="50" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Eway Name11">
          <dataDescriptor expression="EWAY_NAME"
           descriptiveExpression="EWAY_NAME" order="1" width="50"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="NO_VEH_TOWED4" oracleDatatype="number"
         columnOrder="100" width="22" defaultWidth="70000"
         defaultHeight="10000" columnFlags="1" defaultLabel="No Veh Towed4">
          <dataDescriptor expression="NO_VEH_TOWED"
           descriptiveExpression="NO_VEH_TOWED" order="3"
           oracleDatatype="number" width="22" precision="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="AVG_RESP_TIME4" oracleDatatype="number"
         columnOrder="101" width="22" defaultWidth="70000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Avg Resp Time4">
          <dataDescriptor expression="AVG_RESP_TIME"
           descriptiveExpression="AVG_RESP_TIME" order="6"
           oracleDatatype="number" width="22" scale="1" precision="7"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="AVG_CLEAR_TIME4" oracleDatatype="number"
         columnOrder="102" width="22" defaultWidth="70000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Avg Clear Time4">
          <dataDescriptor expression="AVG_CLEAR_TIME"
           descriptiveExpression="AVG_CLEAR_TIME" order="7"
           oracleDatatype="number" width="22" scale="1" precision="7"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="AVG_RECOV_TIME4" oracleDatatype="number"
         columnOrder="103" width="22" defaultWidth="90000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Avg Recov Time4">
          <dataDescriptor expression="AVG_RECOV_TIME"
           descriptiveExpression="AVG_RECOV_TIME" order="8"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="RESP_PERCENT4" oracleDatatype="number"
         columnOrder="104" width="22" defaultWidth="70000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Resp Percent4">
          <dataDescriptor expression="RESP_PERCENT"
           descriptiveExpression="RESP_PERCENT" order="12"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CLEAR_PERCENT4" oracleDatatype="number"
         columnOrder="105" width="22" defaultWidth="70000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Clear Percent4">
          <dataDescriptor expression="CLEAR_PERCENT"
           descriptiveExpression="CLEAR_PERCENT" order="13"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="RECO_PERCENT4" oracleDatatype="number"
         columnOrder="106" width="22" defaultWidth="70000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Reco Percent4">
          <dataDescriptor expression="RECO_PERCENT"
           descriptiveExpression="RECO_PERCENT" order="14"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_14">
      <select canParse="no">
      <![CDATA[SELECT ALL   
STM_EMAS_2736.EWAY_NAME,  
STM_EMAS_2736.NO_VEH_ATTEND, STM_EMAS_2736.NO_VEH_TOWED, 
STM_EMAS_2736.NO_CASE_RESP, STM_EMAS_2736.NO_CASE_CLEARED,

STM_EMAS_2736.AVG_RESP_TIME, STM_EMAS_2736.AVG_CLEAR_TIME, 
STM_EMAS_2736.AVG_RESP_TIME+ STM_EMAS_2736.AVG_CLEAR_TIME as AVG_RECOV_TIME, 

nvl(rspclr.NO_RESP10,0) as NO_RESP10, nvl(rspclr.NO_CLEARED8,0) as NO_CLEARED8, nvl(rspclr.NO_RECOV18,0) as NO_RECOV18, 

decode(STM_EMAS_2736.NO_CASE_RESP, 0, 0,(nvl(rspclr.NO_RESP10,0)/STM_EMAS_2736.NO_CASE_RESP)*100)  as RESP_PERCENT, 

decode(STM_EMAS_2736.NO_CASE_CLEARED, 0, 0,(nvl(rspclr.NO_CLEARED8,0)/STM_EMAS_2736.NO_CASE_CLEARED)*100)  as CLEAR_PERCENT,           

decode(STM_EMAS_2736.NO_CASE_CLEARED, 0, 0,(nvl(rspclr.NO_RECOV18,0)/STM_EMAS_2736.NO_CASE_CLEARED)*100) as RECO_PERCENT    

FROM STM_EMAS_2736  

left outer join 

(select YYYYMM, eway_name,  
count(case when response <=:P_CLEARANCE  then 1 else null end)  as NO_RESP10,  
count(case when clearance <= :P_RESPONSE  then 1 else null end)  as NO_CLEARED8,  
count(case when response + clearance <= :P_RESPONSE +  :P_CLEARANCE then 1 else null end) as NO_RECOV18            

from STM_EMAS_2736 where  
YYYYMM = :P_SELECTEDMONTH    
AND INSTR(UPPER(:P_EWAY_NAME)||',',UPPER(
(case  when  EWAY_NAME = 'TUN' or EWAY_NAME = 'CTE' then 'CTE TUNNEL'   
when EWAY_NAME = 'KPE' then 'KPE TUNNEL'   
when EWAY_NAME = 'MCE' then 'MCE TUNNEL'   
else EWAY_NAME end)
)||',') > 0     
AND  (detail_flag is not null and detail_flag = 'Y'  )     
AND (response <=:P_CLEARANCE  OR clearance <= :P_RESPONSE  OR  (response + clearance) <= (:P_RESPONSE + :P_CLEARANCE) )               
group by YYYYMM, eway_name   
)  rspclr on STM_EMAS_2736.YYYYMM = rspclr.YYYYMM and STM_EMAS_2736.eway_name = rspclr.eway_name   

where STM_EMAS_2736.YYYYMM=:p_selectedmonth   
AND INSTR(UPPER(:P_EWAY_NAME)||',',UPPER(
(case  when  STM_EMAS_2736.EWAY_NAME = 'TUN' or STM_EMAS_2736.EWAY_NAME = 'CTE' then 'CTE TUNNEL'   
when STM_EMAS_2736.EWAY_NAME = 'KPE' then 'KPE TUNNEL'   
when STM_EMAS_2736.EWAY_NAME = 'MCE' then 'MCE TUNNEL'   
else STM_EMAS_2736.EWAY_NAME end)
)||',') > 0  
AND (STM_EMAS_2736.detail_flag is null or STM_EMAS_2736.detail_flag <> 'Y'  )                
order by s_no   ]]>
      </select>
      <displayInfo x="0.72888" y="19.03674" width="0.69995" height="0.21960"/>
      <group name="G_NO_RESP4">
        <displayInfo x="0.23840" y="19.67834" width="1.70251" height="1.45605"
        />
        <dataItem name="NO_RESP4" oracleDatatype="number" columnOrder="124"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="No Resp4">
          <dataDescriptor expression="NO_RESP10"
           descriptiveExpression="NO_RESP10" order="9" oracleDatatype="number"
           width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="NO_CLEARED4" oracleDatatype="number" columnOrder="125"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="No Cleared4">
          <dataDescriptor expression="NO_CLEARED8"
           descriptiveExpression="NO_CLEARED8" order="10"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="NO_RECOV4" oracleDatatype="number" columnOrder="126"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="No Recov4">
          <dataDescriptor expression="NO_RECOV18"
           descriptiveExpression="NO_RECOV18" order="11"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="NO_VEH_ATTEND5" oracleDatatype="number"
         columnOrder="121" width="22" defaultWidth="70000"
         defaultHeight="10000" columnFlags="1" defaultLabel="No Veh Attend5">
          <dataDescriptor expression="NO_VEH_ATTEND"
           descriptiveExpression="NO_VEH_ATTEND" order="2"
           oracleDatatype="number" width="22" precision="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="NO_CASE_RESP5" oracleDatatype="number"
         columnOrder="122" width="22" defaultWidth="70000"
         defaultHeight="10000" columnFlags="1" defaultLabel="No Case Resp5">
          <dataDescriptor expression="NO_CASE_RESP"
           descriptiveExpression="NO_CASE_RESP" order="4"
           oracleDatatype="number" width="22" precision="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="NO_CASE_CLEARED5" oracleDatatype="number"
         columnOrder="123" width="22" defaultWidth="70000"
         defaultHeight="10000" columnFlags="1" defaultLabel="No Case Cleared5">
          <dataDescriptor expression="NO_CASE_CLEARED"
           descriptiveExpression="NO_CASE_CLEARED" order="5"
           oracleDatatype="number" width="22" precision="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="EWAY_NAME12" datatype="vchar2" columnOrder="113"
         width="50" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Eway Name12">
          <dataDescriptor expression="EWAY_NAME"
           descriptiveExpression="EWAY_NAME" order="1" width="50"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="NO_VEH_TOWED5" oracleDatatype="number"
         columnOrder="114" width="22" defaultWidth="70000"
         defaultHeight="10000" columnFlags="1" defaultLabel="No Veh Towed5">
          <dataDescriptor expression="NO_VEH_TOWED"
           descriptiveExpression="NO_VEH_TOWED" order="3"
           oracleDatatype="number" width="22" precision="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="AVG_RESP_TIME5" oracleDatatype="number"
         columnOrder="115" width="22" defaultWidth="70000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Avg Resp Time5">
          <dataDescriptor expression="AVG_RESP_TIME"
           descriptiveExpression="AVG_RESP_TIME" order="6"
           oracleDatatype="number" width="22" scale="1" precision="7"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="AVG_CLEAR_TIME5" oracleDatatype="number"
         columnOrder="116" width="22" defaultWidth="70000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Avg Clear Time5">
          <dataDescriptor expression="AVG_CLEAR_TIME"
           descriptiveExpression="AVG_CLEAR_TIME" order="7"
           oracleDatatype="number" width="22" scale="1" precision="7"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="AVG_RECOV_TIME5" oracleDatatype="number"
         columnOrder="117" width="22" defaultWidth="90000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Avg Recov Time5">
          <dataDescriptor expression="AVG_RECOV_TIME"
           descriptiveExpression="AVG_RECOV_TIME" order="8"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="RESP_PERCENT5" oracleDatatype="number"
         columnOrder="118" width="22" defaultWidth="70000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Resp Percent5">
          <dataDescriptor expression="RESP_PERCENT"
           descriptiveExpression="RESP_PERCENT" order="12"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CLEAR_PERCENT5" oracleDatatype="number"
         columnOrder="119" width="22" defaultWidth="70000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Clear Percent5">
          <dataDescriptor expression="CLEAR_PERCENT"
           descriptiveExpression="CLEAR_PERCENT" order="13"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="RECO_PERCENT5" oracleDatatype="number"
         columnOrder="120" width="22" defaultWidth="70000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Reco Percent5">
          <dataDescriptor expression="RECO_PERCENT"
           descriptiveExpression="RECO_PERCENT" order="14"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_13_1">
      <select canParse="no">
      <![CDATA[SELECT to_char(to_date(STM_EMAS_2735.yyyymm,'yyyymm'),'Mon yyyy') G_13_1_yyyymm,    

decode(sum(STM_EMAS_2735.NO_CASE_CLEARED), 0, 0,(sum(nvl(rspclr.NO_RECOV18,0))/sum(STM_EMAS_2735.NO_CASE_CLEARED))*100)  as G_13_1_RECO_PERCENT             

FROM STM_EMAS_2735  

left outer join 

(select YYYYMM, eway_name,  
count(*)  as NO_RECOV18           
from STM_EMAS_2735 where  
(yyyymm between
to_char(add_months(to_date(:p_selectedmonth,'yyyymm'),-2),'yyyymm')
and :p_selectedmonth)                
AND INSTR(UPPER(:P_EWAY_NAME)||',',UPPER(
(case  when  EWAY_NAME = 'TUN' or EWAY_NAME = 'CTE' then 'CTE TUNNEL'   
when EWAY_NAME = 'KPE' then 'KPE TUNNEL'   
when EWAY_NAME = 'MCE' then 'MCE TUNNEL'   
else EWAY_NAME end)
)||',') > 0  
AND  (detail_flag is not null and detail_flag = 'Y' )      
AND  (response + clearance) <= (:P_RESPONSE + :P_CLEARANCE)                    
group by YYYYMM, eway_name   
)  rspclr on STM_EMAS_2735.YYYYMM = rspclr.YYYYMM and STM_EMAS_2735.eway_name = rspclr.eway_name   

where (STM_EMAS_2735.yyyymm between
to_char(add_months(to_date(:p_selectedmonth,'yyyymm'),-2),'yyyymm')
and :p_selectedmonth)           
AND INSTR(UPPER(:P_EWAY_NAME)||',',UPPER(
(case  when  STM_EMAS_2735.EWAY_NAME = 'TUN' or STM_EMAS_2735.EWAY_NAME = 'CTE' then 'CTE TUNNEL'   
when STM_EMAS_2735.EWAY_NAME = 'KPE' then 'KPE TUNNEL'   
when STM_EMAS_2735.EWAY_NAME = 'MCE' then 'MCE TUNNEL'   
else STM_EMAS_2735.EWAY_NAME end)
)||',') > 0  
AND (STM_EMAS_2735.detail_flag is null or STM_EMAS_2735.detail_flag <> 'Y' )       

group by STM_EMAS_2735.yyyymm    
order by STM_EMAS_2735.yyyymm    
]]>
      </select>
      <displayInfo x="2.88550" y="16.74976" width="0.69995" height="0.20483"/>
      <group name="G_G_13_1_yyyymm">
        <displayInfo x="2.35303" y="17.50708" width="1.80322" height="0.60156"
        />
        <dataItem name="G_13_1_yyyymm" datatype="vchar2" columnOrder="127"
         width="8" defaultWidth="80000" defaultHeight="10000" columnFlags="1"
         defaultLabel="To Char To Date Yyyymm Yyyymm">
          <xmlSettings xmlTag="TO_CHAR_TO_DATE_YYYYMM_YYYYMM_"/>
          <dataDescriptor expression="G_13_1_YYYYMM"
           descriptiveExpression="G_13_1_YYYYMM" order="1" width="8"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="G_13_1_RECO_PERCENT" oracleDatatype="number"
         columnOrder="128" width="22" defaultWidth="70000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Reco Percent6">
          <xmlSettings xmlTag="RECO_PERCENT6"/>
          <dataDescriptor expression="G_13_1_RECO_PERCENT"
           descriptiveExpression="G_13_1_RECO_PERCENT" order="2"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_12_1">
      <select canParse="no">
      <![CDATA[SELECT to_char(to_date(STM_EMAS_2734.yyyymm,'yyyymm'),'Mon yyyy') G_12_1_yyyymm,    

decode(sum(STM_EMAS_2734.NO_CASE_RESP), 0, 0,(sum(nvl(rspclr.NO_RESP15,0))/sum(STM_EMAS_2734.NO_CASE_RESP))*100)  as G_12_1_RESP_PERCENT               

FROM STM_EMAS_2734  

left outer join 

(select YYYYMM, eway_name,  
count(*)  as NO_RESP15     
from STM_EMAS_2734 where  
(yyyymm between
to_char(add_months(to_date(:p_selectedmonth,'yyyymm'),-2),'yyyymm')
and :p_selectedmonth)                
AND INSTR(UPPER(:P_EWAY_NAME)||',',UPPER(
(case  when  EWAY_NAME = 'TUN' or EWAY_NAME = 'CTE' then 'CTE TUNNEL'   
when EWAY_NAME = 'KPE' then 'KPE TUNNEL'   
when EWAY_NAME = 'MCE' then 'MCE TUNNEL'   
else EWAY_NAME end)
)||',') > 0  
AND  (detail_flag is not null and detail_flag = 'Y')     
AND response <=  :P_CLEARANCE            
group by YYYYMM, eway_name   
)  rspclr on STM_EMAS_2734.YYYYMM = rspclr.YYYYMM and STM_EMAS_2734.eway_name = rspclr.eway_name   

where (STM_EMAS_2734.yyyymm between
to_char(add_months(to_date(:p_selectedmonth,'yyyymm'),-2),'yyyymm')
and :p_selectedmonth)           
AND INSTR(UPPER(:P_EWAY_NAME)||',',UPPER(
(case  when  STM_EMAS_2734.EWAY_NAME = 'TUN' or STM_EMAS_2734.EWAY_NAME = 'CTE' then 'CTE TUNNEL'   
when STM_EMAS_2734.EWAY_NAME = 'KPE' then 'KPE TUNNEL'   
when STM_EMAS_2734.EWAY_NAME = 'MCE' then 'MCE TUNNEL'   
else STM_EMAS_2734.EWAY_NAME end)
)||',') > 0  
AND (STM_EMAS_2734.detail_flag is null or STM_EMAS_2734.detail_flag <> 'Y' )              

group by STM_EMAS_2734.yyyymm    
order by STM_EMAS_2734.yyyymm    
]]>
      </select>
      <displayInfo x="2.98962" y="14.21680" width="0.69995" height="0.19995"/>
      <group name="G_G_12_1_yyyymm">
        <displayInfo x="2.44141" y="14.73596" width="1.68359" height="0.77246"
        />
        <dataItem name="G_12_1_yyyymm" datatype="vchar2" columnOrder="129"
         width="8" defaultWidth="80000" defaultHeight="10000" columnFlags="1"
         defaultLabel="G 12 1 Yyyymm">
          <dataDescriptor expression="G_12_1_YYYYMM"
           descriptiveExpression="G_12_1_YYYYMM" order="1" width="8"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="G_12_1_RESP_PERCENT" oracleDatatype="number"
         columnOrder="130" width="22" defaultWidth="70000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Resp Percent6">
          <xmlSettings xmlTag="RESP_PERCENT6"/>
          <dataDescriptor expression="G_12_1_RESP_PERCENT"
           descriptiveExpression="G_12_1_RESP_PERCENT" order="2"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_10_2">
      <select canParse="no">
      <![CDATA[SELECT to_char(to_date(STM_EMAS_2732.yyyymm,'yyyymm'),'Mon yyyy') G_10_2_yyyymm,    

decode(sum(STM_EMAS_2732.NO_CASE_CLEARED), 0, 0,(sum(nvl(rspclr.NO_RECOV27,0))/sum(STM_EMAS_2732.NO_CASE_CLEARED))*100)  as G_10_2_RECO_PERCENT             

FROM STM_EMAS_2732  

left outer join 

(select YYYYMM, eway_name,  
count(*) as NO_RECOV27       
from STM_EMAS_2732 where  
(yyyymm between
to_char(add_months(to_date(:p_selectedmonth,'yyyymm'),-2),'yyyymm')
and :p_selectedmonth)                  
AND  (detail_flag is not null and detail_flag = 'Y')     
AND  (response + clearance) <= (:P_RESPONSE + :P_CLEARANCE)       
AND eway_name not in ('CTE', 'KPE')        
AND INSTR(UPPER(:P_EWAY_NAME)||',',UPPER(EWAY_NAME)||',') > 0  
group by YYYYMM, eway_name   
)  rspclr on STM_EMAS_2732.YYYYMM = rspclr.YYYYMM and STM_EMAS_2732.eway_name = rspclr.eway_name   

where (STM_EMAS_2732.yyyymm between
to_char(add_months(to_date(:p_selectedmonth,'yyyymm'),-2),'yyyymm')
and :p_selectedmonth)          
AND (STM_EMAS_2732.detail_flag is null or STM_EMAS_2732.detail_flag <> 'Y')        
AND STM_EMAS_2732.EWAY_NAME not in ('CTE', 'KPE')          
AND INSTR(UPPER(:P_EWAY_NAME)||',',UPPER(STM_EMAS_2732.EWAY_NAME)||',') > 0  

group by STM_EMAS_2732.yyyymm    
order by STM_EMAS_2732.yyyymm  ]]>
      </select>
      <displayInfo x="6.65601" y="10.33313" width="0.69995" height="0.19995"/>
      <group name="G_G_10_2_yyyymm">
        <displayInfo x="6.05078" y="10.78333" width="1.74084" height="0.60156"
        />
        <dataItem name="G_10_2_yyyymm" datatype="vchar2" columnOrder="131"
         width="8" defaultWidth="80000" defaultHeight="10000" columnFlags="1"
         defaultLabel="G 12 2 Yyyymm">
          <xmlSettings xmlTag="G_12_2_YYYYMM"/>
          <dataDescriptor expression="G_10_2_YYYYMM"
           descriptiveExpression="G_10_2_YYYYMM" order="1" width="8"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="G_10_2_RECO_PERCENT" oracleDatatype="number"
         columnOrder="132" width="22" defaultWidth="70000"
         defaultHeight="10000" columnFlags="1"
         defaultLabel="G 10 2 Reco Percent">
          <dataDescriptor expression="G_10_2_RECO_PERCENT"
           descriptiveExpression="G_10_2_RECO_PERCENT" order="2"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_9_2">
      <select canParse="no">
      <![CDATA[SELECT to_char(to_date(STM_EMAS_2731.yyyymm,'yyyymm'),'Mon yyyy') G_9_2_yyyymm,    

decode(sum(STM_EMAS_2731.NO_CASE_RESP), 0, 0,(sum(nvl(rspclr.NO_RESP15,0))/sum(STM_EMAS_2731.NO_CASE_RESP))*100)  as G_9_2_RECO_PERCENT        

FROM STM_EMAS_2731  

left outer join 

(select YYYYMM, eway_name,  
count(*)  as NO_RESP15     
from STM_EMAS_2731 where  
(yyyymm between
to_char(add_months(to_date(:p_selectedmonth,'yyyymm'),-2),'yyyymm') and :p_selectedmonth)              
AND  (detail_flag is not null and detail_flag = 'Y' )     
AND response <= :P_CLEARANCE           
AND eway_name not in ('CTE', 'KPE')        
AND INSTR(UPPER(:P_EWAY_NAME)||',',UPPER(EWAY_NAME)||',') > 0  
group by YYYYMM, eway_name   
)  rspclr on STM_EMAS_2731.YYYYMM = rspclr.YYYYMM and STM_EMAS_2731.eway_name = rspclr.eway_name   

where (STM_EMAS_2731.yyyymm between
to_char(add_months(to_date(:p_selectedmonth,'yyyymm'),-2),'yyyymm')
and :p_selectedmonth)          
AND (STM_EMAS_2731.detail_flag is null or STM_EMAS_2731.detail_flag <> 'Y' )        
AND STM_EMAS_2731.EWAY_NAME not in ('CTE', 'KPE')          
AND INSTR(UPPER(:P_EWAY_NAME)||',',UPPER(STM_EMAS_2731.EWAY_NAME)||',') > 0  

group by STM_EMAS_2731.yyyymm    
order by STM_EMAS_2731.yyyymm   

]]>
      </select>
      <displayInfo x="6.34387" y="7.97925" width="0.69995" height="0.19995"/>
      <group name="G_G_9_2_yyyymm">
        <displayInfo x="5.91553" y="8.35620" width="1.86926" height="0.60156"
        />
        <dataItem name="G_9_2_yyyymm" datatype="vchar2" columnOrder="133"
         width="8" defaultWidth="80000" defaultHeight="10000" columnFlags="1"
         defaultLabel="G 9 2 Yyyymm">
          <dataDescriptor expression="G_9_2_YYYYMM"
           descriptiveExpression="G_9_2_YYYYMM" order="1" width="8"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="G_9_2_RECO_PERCENT" oracleDatatype="number"
         columnOrder="134" width="22" defaultWidth="90000"
         defaultHeight="10000" columnFlags="1"
         defaultLabel="G 9 2 Reco Percent">
          <dataDescriptor expression="G_9_2_RECO_PERCENT"
           descriptiveExpression="G_9_2_RECO_PERCENT" order="2"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_6">
      <select canParse="no">
      <![CDATA[SELECT ALL 
STM_EMAS_2725.EWAY_NAME, 
STM_EMAS_2725.SOS_CASE,
STM_EMAS_2725.SOS_PERCENT
FROM STM_EMAS_2725
WHERE STM_EMAS_2725.YYYYMM=:P_SELECTEDMONTH 
AND ((STM_EMAS_2725.EWAY_NAME = 'TUN' or STM_EMAS_2725.EWAY_NAME = 'CTE' or STM_EMAS_2725.EWAY_NAME = 'KPE') and loc_type = 1)       
AND INSTR(UPPER(:P_EWAY_NAME)||',',UPPER(
(case  when  STM_EMAS_2725.EWAY_NAME = 'CTE' and STM_EMAS_2725.loc_type = 0 then 'CTE'   
when STM_EMAS_2725.EWAY_NAME = 'KPE' and STM_EMAS_2725.loc_type = 0 then 'KPE'   
when STM_EMAS_2725.EWAY_NAME = 'MCE' and STM_EMAS_2725.loc_type = 0 then 'MCE'   
when  (STM_EMAS_2725.EWAY_NAME = 'TUN' or STM_EMAS_2725.EWAY_NAME = 'CTE') and STM_EMAS_2725.loc_type = 1 then 'CTE TUNNEL'   
when STM_EMAS_2725.EWAY_NAME = 'KPE' and STM_EMAS_2725.loc_type = 1 then 'KPE TUNNEL'   
when STM_EMAS_2725.EWAY_NAME = 'MCE' and STM_EMAS_2725.loc_type = 1 then 'MCE TUNNEL'   
else STM_EMAS_2725.EWAY_NAME end)
)||',') > 0  
ORDER BY S_NO]]>
      </select>
      <displayInfo x="5.16663" y="3.53113" width="0.69995" height="0.19995"/>
      <group name="G_EWAY_NAME4">
        <displayInfo x="5.26953" y="4.06445" width="1.41089" height="0.77246"
        />
        <dataItem name="EWAY_NAME4" datatype="vchar2" columnOrder="135"
         defaultWidth="100000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Eway Name4">
          <dataDescriptor expression="EWAY_NAME"
           descriptiveExpression="EWAY_NAME" order="1" width="10"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="SOS_CASE" oracleDatatype="number" columnOrder="136"
         width="22" defaultWidth="70000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Sos Case" valueIfNull="0">
          <dataDescriptor expression="SOS_CASE"
           descriptiveExpression="SOS_CASE" order="2" oracleDatatype="number"
           width="22" precision="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="SOS_PERCENT" oracleDatatype="number" columnOrder="137"
         width="22" defaultWidth="60000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Sos Percent" valueIfNull="0">
          <dataDescriptor expression="SOS_PERCENT"
           descriptiveExpression="SOS_PERCENT" order="3"
           oracleDatatype="number" width="22" scale="1" precision="4"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
    </dataSource>
    <dataSource name="Q_9_1">
      <select canParse="no">
      <![CDATA[SELECT 
sum(STM_EMAS_2731.NO_VEH_ATTEND) as SUMNO_VEH_ATTEND_9_1, 
sum(STM_EMAS_2731.NO_VEH_TOWED) as SUMNO_VEH_TOWED_9_1, 
sum(STM_EMAS_2731.NO_CASE_RESP) as SUMNO_CASE_RESP_9_1, 
sum(STM_EMAS_2731.NO_CASE_CLEARED) as SUMNO_CASE_CLEARED_9_1,

avg(STM_EMAS_2731.AVG_RESP_TIME) as AVGAVG_RESP_TIME_9_1, 
avg(STM_EMAS_2731.AVG_CLEAR_TIME) as  AVGAVG_CLEAR_TIME_9_1,  

sum(nvl(rspclr.NO_RESP15,0)) as SUMNO_RESP_9_1, 
sum(nvl(rspclr.NO_CLEARED12,0)) as SUMNO_CLEARED_9_1, 
sum(nvl(rspclr.NO_RECOV27,0)) as SUMNO_RECOV_9_1         

FROM STM_EMAS_2731  

left outer join 

(select YYYYMM, eway_name,  
count(case when response <= :P_CLEARANCE then 1 else null end)  as NO_RESP15,  
count(case when clearance <= :P_RESPONSE then 1 else null end)  as NO_CLEARED12,  
count(case when response + clearance <= :P_RESPONSE +  :P_CLEARANCE then 1 else null end) as NO_RECOV27            

from STM_EMAS_2731 where  
YYYYMM = to_char(add_months(to_date(:p_selectedmonth,'yyyymm'),-1),'yyyymm')  
AND  (detail_flag is not null and detail_flag = 'Y' )     
AND (response <= :P_CLEARANCE OR clearance <= :P_RESPONSE  OR  (response + clearance) <= (:P_RESPONSE + :P_CLEARANCE) )        
AND eway_name not in ('CTE', 'KPE')        
AND INSTR(UPPER(:P_EWAY_NAME)||',',UPPER(EWAY_NAME)||',') > 0  
group by YYYYMM, eway_name   
)  rspclr on STM_EMAS_2731.YYYYMM = rspclr.YYYYMM and STM_EMAS_2731.eway_name = rspclr.eway_name   

where STM_EMAS_2731.YYYYMM= to_char(add_months(to_date(:p_selectedmonth,'yyyymm'),-1),'yyyymm')     
AND (STM_EMAS_2731.detail_flag is null or STM_EMAS_2731.detail_flag <> 'Y' )        
AND STM_EMAS_2731.EWAY_NAME not in ('CTE', 'KPE')          
AND INSTR(UPPER(:P_EWAY_NAME)||',',UPPER(STM_EMAS_2731.EWAY_NAME)||',') > 0  
group by STM_EMAS_2731.yyyymm    ]]>
      </select>
      <displayInfo x="3.60840" y="7.03113" width="0.69995" height="0.19995"/>
      <group name="G_SUMNO_VEH_ATTEND_9_1">
        <displayInfo x="3.02087" y="7.56458" width="2.20020" height="1.62695"
        />
        <dataItem name="SUMNO_VEH_ATTEND_9_1" oracleDatatype="number"
         columnOrder="138" width="22" defaultWidth="90000"
         defaultHeight="10000" columnFlags="1"
         defaultLabel="Sumno Veh Attend 9 1">
          <dataDescriptor expression="SUMNO_VEH_ATTEND_9_1"
           descriptiveExpression="SUMNO_VEH_ATTEND_9_1" order="1"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="SUMNO_VEH_TOWED_9_1" oracleDatatype="number"
         columnOrder="139" width="22" defaultWidth="90000"
         defaultHeight="10000" columnFlags="1"
         defaultLabel="Sumno Veh Towed 9 1">
          <dataDescriptor expression="SUMNO_VEH_TOWED_9_1"
           descriptiveExpression="SUMNO_VEH_TOWED_9_1" order="2"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="SUMNO_CASE_RESP_9_1" oracleDatatype="number"
         columnOrder="140" width="22" defaultWidth="90000"
         defaultHeight="10000" columnFlags="1"
         defaultLabel="Sumno Case Resp 9 1">
          <dataDescriptor expression="SUMNO_CASE_RESP_9_1"
           descriptiveExpression="SUMNO_CASE_RESP_9_1" order="3"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="SUMNO_CASE_CLEARED_9_1" oracleDatatype="number"
         columnOrder="141" width="22" defaultWidth="90000"
         defaultHeight="10000" columnFlags="1"
         defaultLabel="Sumno Case Cleared 9 1">
          <dataDescriptor expression="SUMNO_CASE_CLEARED_9_1"
           descriptiveExpression="SUMNO_CASE_CLEARED_9_1" order="4"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="AVGAVG_RESP_TIME_9_1" oracleDatatype="number"
         columnOrder="142" width="22" defaultWidth="90000"
         defaultHeight="10000" columnFlags="1"
         defaultLabel="Avgavg Resp Time 9 1">
          <dataDescriptor expression="AVGAVG_RESP_TIME_9_1"
           descriptiveExpression="AVGAVG_RESP_TIME_9_1" order="5"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="AVGAVG_CLEAR_TIME_9_1" oracleDatatype="number"
         columnOrder="143" width="22" defaultWidth="90000"
         defaultHeight="10000" columnFlags="1"
         defaultLabel="Avgavg Clear Time 9 1">
          <dataDescriptor expression="AVGAVG_CLEAR_TIME_9_1"
           descriptiveExpression="AVGAVG_CLEAR_TIME_9_1" order="6"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="SUMNO_RESP_9_1" oracleDatatype="number"
         columnOrder="144" width="22" defaultWidth="90000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Sumno Resp 9 1">
          <dataDescriptor expression="SUMNO_RESP_9_1"
           descriptiveExpression="SUMNO_RESP_9_1" order="7"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="SUMNO_CLEARED_9_1" oracleDatatype="number"
         columnOrder="145" width="22" defaultWidth="90000"
         defaultHeight="10000" columnFlags="1"
         defaultLabel="Sumno Cleared 9 1">
          <dataDescriptor expression="SUMNO_CLEARED_9_1"
           descriptiveExpression="SUMNO_CLEARED_9_1" order="8"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="SUMNO_RECOV_9_1" oracleDatatype="number"
         columnOrder="146" width="22" defaultWidth="90000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Sumno Recov 9 1">
          <dataDescriptor expression="SUMNO_RECOV_9_1"
           descriptiveExpression="SUMNO_RECOV_9_1" order="9"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <formula name="CF_AVGAVG_RECOV_TIME_9_1"
         source="cf_avgavg_recov_time_9_1formul" datatype="number" width="20"
         precision="10" defaultWidth="120000" defaultHeight="10000"
         columnFlags="16" defaultLabel="Cf Avgavg Recov Time 9 1"
         breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_PERCENT_CLR_9_1" source="cf_percent_clr_9_1formula"
         datatype="number" width="20" precision="10" defaultWidth="120000"
         defaultHeight="10000" columnFlags="16"
         defaultLabel="Cf Percent Clr 9 1" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_PERCENT_RECO_9_1"
         source="cf_percent_reco_9_1formula" datatype="number" width="20"
         precision="10" defaultWidth="120000" defaultHeight="10000"
         columnFlags="16" defaultLabel="Cf Percent Reco 9 1" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_PERCENT_RESP_9_1"
         source="cf_percent_resp_9_1formula" datatype="number" width="20"
         precision="10" defaultWidth="120000" defaultHeight="10000"
         columnFlags="16" defaultLabel="Cf Percent Resp 9 1" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
      </group>
    </dataSource>
    <dataSource name="Q_10_1">
      <select canParse="no">
      <![CDATA[
SELECT 
sum(STM_EMAS_2732.NO_VEH_ATTEND) as SUMNO_VEH_ATTEND_10_1, 
sum(STM_EMAS_2732.NO_VEH_TOWED) as SUMNO_VEH_TOWED_10_1, 
sum(STM_EMAS_2732.NO_CASE_RESP) as SUMNO_CASE_RESP_10_1, 
sum(STM_EMAS_2732.NO_CASE_CLEARED) as SUMNO_CASE_CLEARED_10_1,

avg(STM_EMAS_2732.AVG_RESP_TIME) as AVGAVG_RESP_TIME_10_1, 
avg(STM_EMAS_2732.AVG_CLEAR_TIME) as  AVGAVG_CLEAR_TIME_10_1,  

sum(nvl(rspclr.NO_RESP15,0)) as SUMNO_RESP_10_1, 
sum(nvl(rspclr.NO_CLEARED12,0)) as SUMNO_CLEARED_10_1, 
sum(nvl(rspclr.NO_RECOV27,0)) as SUMNO_RECOV_10_1         

FROM STM_EMAS_2732  

left outer join 

(select YYYYMM, eway_name,  
count(case when response <= :P_CLEARANCE then 1 else null end)  as NO_RESP15,  
count(case when clearance <= :P_RESPONSE then 1 else null end)  as NO_CLEARED12,  
count(case when response + clearance <= :P_RESPONSE +  :P_CLEARANCE then 1 else null end) as NO_RECOV27            

from STM_EMAS_2732 where  
YYYYMM = to_char(add_months(to_date(:p_selectedmonth,'yyyymm'),-1),'yyyymm')  
AND  (detail_flag is not null and detail_flag = 'Y' )     
AND (response <= :P_CLEARANCE  OR clearance <= :P_RESPONSE  OR  (response + clearance) <= (:P_RESPONSE + :P_CLEARANCE) )        
AND eway_name not in ('CTE', 'KPE')        
AND INSTR(UPPER(:P_EWAY_NAME)||',',UPPER(EWAY_NAME)||',') > 0  
group by YYYYMM, eway_name   
)  rspclr on STM_EMAS_2732.YYYYMM = rspclr.YYYYMM and STM_EMAS_2732.eway_name = rspclr.eway_name   

where STM_EMAS_2732.YYYYMM= to_char(add_months(to_date(:p_selectedmonth,'yyyymm'),-1),'yyyymm')     
AND (STM_EMAS_2732.detail_flag is null or STM_EMAS_2732.detail_flag <> 'Y' )       
AND STM_EMAS_2732.EWAY_NAME not in ('CTE', 'KPE')          
AND INSTR(UPPER(:P_EWAY_NAME)||',',UPPER(STM_EMAS_2732.EWAY_NAME)||',') > 0  
group by STM_EMAS_2732.yyyymm    ]]>
      </select>
      <displayInfo x="3.76465" y="9.54175" width="0.69995" height="0.19995"/>
      <group name="G_SUMNO_VEH_ATTEND_10_1">
        <displayInfo x="3.06006" y="9.88745" width="2.25464" height="1.45605"
        />
        <dataItem name="SUMNO_VEH_ATTEND_10_1" oracleDatatype="number"
         columnOrder="151" width="22" defaultWidth="90000"
         defaultHeight="10000" columnFlags="1"
         defaultLabel="Sumno Veh Attend 10 1">
          <dataDescriptor expression="SUMNO_VEH_ATTEND_10_1"
           descriptiveExpression="SUMNO_VEH_ATTEND_10_1" order="1"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="SUMNO_VEH_TOWED_10_1" oracleDatatype="number"
         columnOrder="152" width="22" defaultWidth="90000"
         defaultHeight="10000" columnFlags="1"
         defaultLabel="Sumno Veh Towed 10 1">
          <dataDescriptor expression="SUMNO_VEH_TOWED_10_1"
           descriptiveExpression="SUMNO_VEH_TOWED_10_1" order="2"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="SUMNO_CASE_RESP_10_1" oracleDatatype="number"
         columnOrder="153" width="22" defaultWidth="90000"
         defaultHeight="10000" columnFlags="1"
         defaultLabel="Sumno Case Resp 10 1">
          <dataDescriptor expression="SUMNO_CASE_RESP_10_1"
           descriptiveExpression="SUMNO_CASE_RESP_10_1" order="3"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="SUMNO_CASE_CLEARED_10_1" oracleDatatype="number"
         columnOrder="154" width="22" defaultWidth="90000"
         defaultHeight="10000" columnFlags="1"
         defaultLabel="Sumno Case Cleared 10 1">
          <dataDescriptor expression="SUMNO_CASE_CLEARED_10_1"
           descriptiveExpression="SUMNO_CASE_CLEARED_10_1" order="4"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="AVGAVG_RESP_TIME_10_1" oracleDatatype="number"
         columnOrder="155" width="22" defaultWidth="90000"
         defaultHeight="10000" columnFlags="1"
         defaultLabel="Avgavg Resp Time 10 1">
          <dataDescriptor expression="AVGAVG_RESP_TIME_10_1"
           descriptiveExpression="AVGAVG_RESP_TIME_10_1" order="5"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="AVGAVG_CLEAR_TIME_10_1" oracleDatatype="number"
         columnOrder="156" width="22" defaultWidth="90000"
         defaultHeight="10000" columnFlags="1"
         defaultLabel="Avgavg Clear Time 10 1">
          <dataDescriptor expression="AVGAVG_CLEAR_TIME_10_1"
           descriptiveExpression="AVGAVG_CLEAR_TIME_10_1" order="6"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="SUMNO_RESP_10_1" oracleDatatype="number"
         columnOrder="157" width="22" defaultWidth="90000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Sumno Resp 10 1">
          <dataDescriptor expression="SUMNO_RESP_10_1"
           descriptiveExpression="SUMNO_RESP_10_1" order="7"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="SUMNO_CLEARED_10_1" oracleDatatype="number"
         columnOrder="158" width="22" defaultWidth="90000"
         defaultHeight="10000" columnFlags="1"
         defaultLabel="Sumno Cleared 10 1">
          <dataDescriptor expression="SUMNO_CLEARED_10_1"
           descriptiveExpression="SUMNO_CLEARED_10_1" order="8"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="SUMNO_RECOV_10_1" oracleDatatype="number"
         columnOrder="159" width="22" defaultWidth="90000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Sumno Recov 10 1">
          <dataDescriptor expression="SUMNO_RECOV_10_1"
           descriptiveExpression="SUMNO_RECOV_10_1" order="9"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <formula name="CF_AVGAVG_RECOV_TIME_10_1"
         source="cf_avgavg_recov_time_10_1formu" datatype="number" width="20"
         precision="10" defaultWidth="120000" defaultHeight="10000"
         columnFlags="16" defaultLabel="Cf Avgavg Recov Time 10 1"
         breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_PERCENT_CLR_10_1"
         source="cf_percent_clr_10_1formula" datatype="number" width="20"
         precision="10" defaultWidth="120000" defaultHeight="10000"
         columnFlags="16" defaultLabel="Cf Percent Clr 10 1" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_PERCENT_RESP_10_1"
         source="cf_percent_resp_10_1formula" datatype="number" width="20"
         precision="10" defaultWidth="120000" defaultHeight="10000"
         columnFlags="16" defaultLabel="Cf Percent Resp 10 1"
         breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_PERCENT_RECO_10_1"
         source="cf_percent_reco_10_1formula" datatype="number" width="20"
         precision="10" defaultWidth="120000" defaultHeight="10000"
         columnFlags="16" defaultLabel="Cf Percent Reco 10 1"
         breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
      </group>
    </dataSource>
    <dataSource name="Q_11_1">
      <select canParse="no">
      <![CDATA[
SELECT 
sum(STM_EMAS_2733.NO_VEH_ATTEND) as SUMNO_VEH_ATTEND_11_1, 
sum(STM_EMAS_2733.NO_VEH_TOWED) as SUMNO_VEH_TOWED_11_1, 
sum(STM_EMAS_2733.NO_CASE_RESP) as SUMNO_CASE_RESP_11_1, 
sum(STM_EMAS_2733.NO_CASE_CLEARED) as SUMNO_CASE_CLEARED_11_1,

avg(STM_EMAS_2733.AVG_RESP_TIME) as AVGAVG_RESP_TIME_11_1, 
avg(STM_EMAS_2733.AVG_CLEAR_TIME) as  AVGAVG_CLEAR_TIME_11_1,  

sum(nvl(rspclr.NO_RESP15,0)) as SUMNO_RESP_11_1, 
sum(nvl(rspclr.NO_CLEARED12,0)) as SUMNO_CLEARED_11_1, 
sum(nvl(rspclr.NO_RECOV27,0)) as SUMNO_RECOV_11_1         

FROM STM_EMAS_2733  

left outer join 

(select YYYYMM, eway_name,  
count(case when response <= :P_CLEARANCE then 1 else null end)  as NO_RESP15,  
count(case when clearance <= :P_RESPONSE then 1 else null end)  as NO_CLEARED12,  
count(case when response + clearance <= :P_RESPONSE +  :P_CLEARANCE then 1 else null end) as NO_RECOV27            

from STM_EMAS_2733 where  
YYYYMM = to_char(add_months(to_date(:p_selectedmonth,'yyyymm'),-1),'yyyymm')  
AND  (detail_flag is not null and detail_flag = 'Y')      
AND (response <= :P_CLEARANCE  OR clearance <= :P_RESPONSE  OR  (response + clearance) <= (:P_RESPONSE + :P_CLEARANCE) )        
AND eway_name not in ('CTE', 'KPE')        
AND INSTR(UPPER(:P_EWAY_NAME)||',',UPPER(EWAY_NAME)||',') > 0  
group by YYYYMM, eway_name   
)  rspclr on STM_EMAS_2733.YYYYMM = rspclr.YYYYMM and STM_EMAS_2733.eway_name = rspclr.eway_name   

where STM_EMAS_2733.YYYYMM= to_char(add_months(to_date(:p_selectedmonth,'yyyymm'),-1),'yyyymm')     
AND (STM_EMAS_2733.detail_flag is null or STM_EMAS_2733.detail_flag <> 'Y')        
AND STM_EMAS_2733.EWAY_NAME not in ('CTE', 'KPE')          
AND INSTR(UPPER(:P_EWAY_NAME)||',',UPPER(STM_EMAS_2733.EWAY_NAME)||',') > 0  
group by STM_EMAS_2733.yyyymm    ]]>
      </select>
      <displayInfo x="3.99377" y="11.68750" width="0.69995" height="0.19995"/>
      <group name="G_SUMNO_VEH_ATTEND_11_1">
        <displayInfo x="3.27893" y="12.06458" width="2.25464" height="1.62695"
        />
        <dataItem name="SUMNO_VEH_ATTEND_11_1" oracleDatatype="number"
         columnOrder="164" width="22" defaultWidth="90000"
         defaultHeight="10000" columnFlags="1"
         defaultLabel="Sumno Veh Attend 11 1">
          <dataDescriptor expression="SUMNO_VEH_ATTEND_11_1"
           descriptiveExpression="SUMNO_VEH_ATTEND_11_1" order="1"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="SUMNO_VEH_TOWED_11_1" oracleDatatype="number"
         columnOrder="165" width="22" defaultWidth="90000"
         defaultHeight="10000" columnFlags="1"
         defaultLabel="Sumno Veh Towed 11 1">
          <dataDescriptor expression="SUMNO_VEH_TOWED_11_1"
           descriptiveExpression="SUMNO_VEH_TOWED_11_1" order="2"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="SUMNO_CASE_RESP_11_1" oracleDatatype="number"
         columnOrder="166" width="22" defaultWidth="90000"
         defaultHeight="10000" columnFlags="1"
         defaultLabel="Sumno Case Resp 11 1">
          <dataDescriptor expression="SUMNO_CASE_RESP_11_1"
           descriptiveExpression="SUMNO_CASE_RESP_11_1" order="3"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="SUMNO_CASE_CLEARED_11_1" oracleDatatype="number"
         columnOrder="167" width="22" defaultWidth="90000"
         defaultHeight="10000" columnFlags="1"
         defaultLabel="Sumno Case Cleared 11 1">
          <dataDescriptor expression="SUMNO_CASE_CLEARED_11_1"
           descriptiveExpression="SUMNO_CASE_CLEARED_11_1" order="4"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="AVGAVG_RESP_TIME_11_1" oracleDatatype="number"
         columnOrder="168" width="22" defaultWidth="90000"
         defaultHeight="10000" columnFlags="1"
         defaultLabel="Avgavg Resp Time 11 1">
          <dataDescriptor expression="AVGAVG_RESP_TIME_11_1"
           descriptiveExpression="AVGAVG_RESP_TIME_11_1" order="5"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="AVGAVG_CLEAR_TIME_11_1" oracleDatatype="number"
         columnOrder="169" width="22" defaultWidth="90000"
         defaultHeight="10000" columnFlags="1"
         defaultLabel="Avgavg Clear Time 11 1">
          <dataDescriptor expression="AVGAVG_CLEAR_TIME_11_1"
           descriptiveExpression="AVGAVG_CLEAR_TIME_11_1" order="6"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="SUMNO_RESP_11_1" oracleDatatype="number"
         columnOrder="170" width="22" defaultWidth="90000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Sumno Resp 11 1">
          <dataDescriptor expression="SUMNO_RESP_11_1"
           descriptiveExpression="SUMNO_RESP_11_1" order="7"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="SUMNO_CLEARED_11_1" oracleDatatype="number"
         columnOrder="171" width="22" defaultWidth="90000"
         defaultHeight="10000" columnFlags="1"
         defaultLabel="Sumno Cleared 11 1">
          <dataDescriptor expression="SUMNO_CLEARED_11_1"
           descriptiveExpression="SUMNO_CLEARED_11_1" order="8"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="SUMNO_RECOV_11_1" oracleDatatype="number"
         columnOrder="172" width="22" defaultWidth="90000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Sumno Recov 11 1">
          <dataDescriptor expression="SUMNO_RECOV_11_1"
           descriptiveExpression="SUMNO_RECOV_11_1" order="9"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <formula name="CF_AVGAVG_RECOV_TIME_11_1"
         source="cf_avgavg_recov_time_11_1formu" datatype="number" width="20"
         precision="10" defaultWidth="120000" defaultHeight="10000"
         columnFlags="16" defaultLabel="Cf Avgavg Recov Time 11 1"
         breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_PERCENT_CLR_11_1"
         source="cf_percent_clr_11_1formula" datatype="number" width="20"
         precision="10" defaultWidth="120000" defaultHeight="10000"
         columnFlags="16" defaultLabel="Cf Percent Clr 11 1" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_PERCENT_RESP_11_1"
         source="cf_percent_resp_11_1formula" datatype="number" width="20"
         precision="10" defaultWidth="120000" defaultHeight="10000"
         columnFlags="16" defaultLabel="Cf Percent Resp 11 1"
         breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_PERCENT_RECO_11_1"
         source="cf_percent_reco_11_1formula" datatype="number" width="20"
         precision="10" defaultWidth="120000" defaultHeight="10000"
         columnFlags="16" defaultLabel="Cf Percent Reco 11 1"
         breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
      </group>
    </dataSource>
    <dataSource name="Q_12_1_1">
      <select canParse="no">
      <![CDATA[
SELECT 
sum(STM_EMAS_2734.NO_VEH_ATTEND) as SUMNO_VEH_ATTEND_12_1, 
sum(STM_EMAS_2734.NO_VEH_TOWED) as SUMNO_VEH_TOWED_12_1, 
sum(STM_EMAS_2734.NO_CASE_RESP) as SUMNO_CASE_RESP_12_1, 
sum(STM_EMAS_2734.NO_CASE_CLEARED) as SUMNO_CASE_CLEARED_12_1,

avg(STM_EMAS_2734.AVG_RESP_TIME) as AVGAVG_RESP_TIME_12_1, 
avg(STM_EMAS_2734.AVG_CLEAR_TIME) as  AVGAVG_CLEAR_TIME_12_1,  

sum(nvl(rspclr.NO_RESP15,0)) as SUMNO_RESP_12_1, 
sum(nvl(rspclr.NO_CLEARED12,0)) as SUMNO_CLEARED_12_1, 
sum(nvl(rspclr.NO_RECOV27,0)) as SUMNO_RECOV_12_1         

FROM STM_EMAS_2734  

left outer join 

(select YYYYMM, eway_name,  
count(case when response <= :P_CLEARANCE then 1 else null end)  as NO_RESP15,  
count(case when clearance <= :P_RESPONSE then 1 else null end)  as NO_CLEARED12,  
count(case when response + clearance <= :P_RESPONSE +  :P_CLEARANCE then 1 else null end) as NO_RECOV27            

from STM_EMAS_2734 where  
YYYYMM = to_char(add_months(to_date(:p_selectedmonth,'yyyymm'),-1),'yyyymm')  
AND  (detail_flag is not null and detail_flag = 'Y' )     
AND (response <= :P_CLEARANCE OR clearance <= :P_RESPONSE  OR  (response + clearance) <= (:P_RESPONSE + :P_CLEARANCE) )            
AND INSTR(UPPER(:P_EWAY_NAME)||',',UPPER(
(case  when  EWAY_NAME = 'TUN' or EWAY_NAME = 'CTE' then 'CTE TUNNEL'   
when EWAY_NAME = 'KPE' then 'KPE TUNNEL'   
when EWAY_NAME = 'MCE' then 'MCE TUNNEL'   
else EWAY_NAME end)
)||',') > 0  
group by YYYYMM, eway_name   
)  rspclr on STM_EMAS_2734.YYYYMM = rspclr.YYYYMM and STM_EMAS_2734.eway_name = rspclr.eway_name   

where STM_EMAS_2734.YYYYMM= to_char(add_months(to_date(:p_selectedmonth,'yyyymm'),-1),'yyyymm')     
AND (STM_EMAS_2734.detail_flag is null or STM_EMAS_2734.detail_flag <> 'Y'  )            
AND INSTR(UPPER(:P_EWAY_NAME)||',',UPPER(
(case  when  STM_EMAS_2734.EWAY_NAME = 'TUN' or STM_EMAS_2734.EWAY_NAME = 'CTE' then 'CTE TUNNEL'   
when STM_EMAS_2734.EWAY_NAME = 'KPE' then 'KPE TUNNEL'   
when STM_EMAS_2734.EWAY_NAME = 'MCE' then 'MCE TUNNEL'   
else STM_EMAS_2734.EWAY_NAME end)
)||',') > 0  
group by STM_EMAS_2734.yyyymm    ]]>
      </select>
      <displayInfo x="5.11890" y="14.22925" width="0.69995" height="0.19995"/>
      <group name="G_SUMNO_VEH_ATTEND_12_1">
        <displayInfo x="4.50806" y="14.77307" width="2.25464" height="1.62695"
        />
        <dataItem name="SUMNO_VEH_ATTEND_12_1" oracleDatatype="number"
         columnOrder="177" width="22" defaultWidth="90000"
         defaultHeight="10000" columnFlags="1"
         defaultLabel="Sumno Veh Attend 12 1">
          <dataDescriptor expression="SUMNO_VEH_ATTEND_12_1"
           descriptiveExpression="SUMNO_VEH_ATTEND_12_1" order="1"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="SUMNO_VEH_TOWED_12_1" oracleDatatype="number"
         columnOrder="178" width="22" defaultWidth="90000"
         defaultHeight="10000" columnFlags="1"
         defaultLabel="Sumno Veh Towed 12 1">
          <dataDescriptor expression="SUMNO_VEH_TOWED_12_1"
           descriptiveExpression="SUMNO_VEH_TOWED_12_1" order="2"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="SUMNO_CASE_RESP_12_1" oracleDatatype="number"
         columnOrder="179" width="22" defaultWidth="90000"
         defaultHeight="10000" columnFlags="1"
         defaultLabel="Sumno Case Resp 12 1">
          <dataDescriptor expression="SUMNO_CASE_RESP_12_1"
           descriptiveExpression="SUMNO_CASE_RESP_12_1" order="3"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="SUMNO_CASE_CLEARED_12_1" oracleDatatype="number"
         columnOrder="180" width="22" defaultWidth="90000"
         defaultHeight="10000" columnFlags="1"
         defaultLabel="Sumno Case Cleared 12 1">
          <dataDescriptor expression="SUMNO_CASE_CLEARED_12_1"
           descriptiveExpression="SUMNO_CASE_CLEARED_12_1" order="4"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="AVGAVG_RESP_TIME_12_1" oracleDatatype="number"
         columnOrder="181" width="22" defaultWidth="90000"
         defaultHeight="10000" columnFlags="1"
         defaultLabel="Avgavg Resp Time 12 1">
          <dataDescriptor expression="AVGAVG_RESP_TIME_12_1"
           descriptiveExpression="AVGAVG_RESP_TIME_12_1" order="5"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="AVGAVG_CLEAR_TIME_12_1" oracleDatatype="number"
         columnOrder="182" width="22" defaultWidth="90000"
         defaultHeight="10000" columnFlags="1"
         defaultLabel="Avgavg Clear Time 12 1">
          <dataDescriptor expression="AVGAVG_CLEAR_TIME_12_1"
           descriptiveExpression="AVGAVG_CLEAR_TIME_12_1" order="6"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="SUMNO_RESP_12_1" oracleDatatype="number"
         columnOrder="183" width="22" defaultWidth="90000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Sumno Resp 12 1">
          <dataDescriptor expression="SUMNO_RESP_12_1"
           descriptiveExpression="SUMNO_RESP_12_1" order="7"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="SUMNO_CLEARED_12_1" oracleDatatype="number"
         columnOrder="184" width="22" defaultWidth="90000"
         defaultHeight="10000" columnFlags="1"
         defaultLabel="Sumno Cleared 12 1">
          <dataDescriptor expression="SUMNO_CLEARED_12_1"
           descriptiveExpression="SUMNO_CLEARED_12_1" order="8"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="SUMNO_RECOV_12_1" oracleDatatype="number"
         columnOrder="185" width="22" defaultWidth="90000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Sumno Recov 12 1">
          <dataDescriptor expression="SUMNO_RECOV_12_1"
           descriptiveExpression="SUMNO_RECOV_12_1" order="9"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <formula name="CF_AVGAVG_RECOV_TIME_12_1"
         source="cf_avgavg_recov_time_12_1formu" datatype="number" width="20"
         precision="10" defaultWidth="120000" defaultHeight="10000"
         columnFlags="16" defaultLabel="Cf Avgavg Recov Time 12 1"
         breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_PERCENT_CLR_12_1"
         source="cf_percent_clr_12_1formula" datatype="number" width="20"
         precision="10" defaultWidth="120000" defaultHeight="10000"
         columnFlags="16" defaultLabel="Cf Percent Clr 12 1" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_PERCENT_RECO_12_1"
         source="cf_percent_reco_12_1formula" datatype="number" width="20"
         precision="10" defaultWidth="120000" defaultHeight="10000"
         columnFlags="16" defaultLabel="Cf Percent Reco 12 1"
         breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_PERCENT_RESP_12_1"
         source="cf_percent_resp_12_1formula" datatype="number" width="20"
         precision="10" defaultWidth="120000" defaultHeight="10000"
         columnFlags="16" defaultLabel="Cf Percent Resp 12 1"
         breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
      </group>
    </dataSource>
    <dataSource name="Q_13_1_1">
      <select canParse="no">
      <![CDATA[
SELECT 
sum(STM_EMAS_2735.NO_VEH_ATTEND) as SUMNO_VEH_ATTEND_13_1, 
sum(STM_EMAS_2735.NO_VEH_TOWED) as SUMNO_VEH_TOWED_13_1, 
sum(STM_EMAS_2735.NO_CASE_RESP) as SUMNO_CASE_RESP_13_1, 
sum(STM_EMAS_2735.NO_CASE_CLEARED) as SUMNO_CASE_CLEARED_13_1,

avg(STM_EMAS_2735.AVG_RESP_TIME) as AVGAVG_RESP_TIME_13_1, 
avg(STM_EMAS_2735.AVG_CLEAR_TIME) as  AVGAVG_CLEAR_TIME_13_1,  

sum(nvl(rspclr.NO_RESP15,0)) as SUMNO_RESP_13_1, 
sum(nvl(rspclr.NO_CLEARED12,0)) as SUMNO_CLEARED_13_1, 
sum(nvl(rspclr.NO_RECOV27,0)) as SUMNO_RECOV_13_1         

FROM STM_EMAS_2735  

left outer join 

(select YYYYMM, eway_name,  
count(case when response <= :P_CLEARANCE then 1 else null end)  as NO_RESP15,  
count(case when clearance <= :P_RESPONSE then 1 else null end)  as NO_CLEARED12,  
count(case when response + clearance <= :P_RESPONSE +  :P_CLEARANCE then 1 else null end) as NO_RECOV27            

from STM_EMAS_2735 where  
YYYYMM = to_char(add_months(to_date(:p_selectedmonth,'yyyymm'),-1),'yyyymm')  
AND  (detail_flag is not null and detail_flag = 'Y' )      
AND (response <=:P_CLEARANCE OR clearance <= :P_RESPONSE  OR  (response + clearance) <= (:P_RESPONSE + :P_CLEARANCE) )             
AND INSTR(UPPER(:P_EWAY_NAME)||',',UPPER(
(case  when  EWAY_NAME = 'TUN' or EWAY_NAME = 'CTE' then 'CTE TUNNEL'   
when EWAY_NAME = 'KPE' then 'KPE TUNNEL'   
when EWAY_NAME = 'MCE' then 'MCE TUNNEL'   
else EWAY_NAME end)
)||',') > 0  
group by YYYYMM, eway_name   
)  rspclr on STM_EMAS_2735.YYYYMM = rspclr.YYYYMM and STM_EMAS_2735.eway_name = rspclr.eway_name   

where STM_EMAS_2735.YYYYMM= to_char(add_months(to_date(:p_selectedmonth,'yyyymm'),-1),'yyyymm')     
AND (STM_EMAS_2735.detail_flag is null or STM_EMAS_2735.detail_flag <> 'Y')                  
AND INSTR(UPPER(:P_EWAY_NAME)||',',UPPER(
(case  when  STM_EMAS_2735.EWAY_NAME = 'TUN' or STM_EMAS_2735.EWAY_NAME = 'CTE' then 'CTE TUNNEL'   
when STM_EMAS_2735.EWAY_NAME = 'KPE' then 'KPE TUNNEL'   
when STM_EMAS_2735.EWAY_NAME = 'MCE' then 'MCE TUNNEL'   
else STM_EMAS_2735.EWAY_NAME end)
)||',') > 0  
group by STM_EMAS_2735.yyyymm    ]]>
      </select>
      <displayInfo x="5.09790" y="16.71863" width="0.69995" height="0.19995"/>
      <group name="G_SUMNO_VEH_ATTEND_13_1">
        <displayInfo x="4.53931" y="17.22070" width="2.25464" height="1.62695"
        />
        <dataItem name="SUMNO_VEH_ATTEND_13_1" oracleDatatype="number"
         columnOrder="190" width="22" defaultWidth="90000"
         defaultHeight="10000" columnFlags="1"
         defaultLabel="Sumno Veh Attend 13 1">
          <dataDescriptor expression="SUMNO_VEH_ATTEND_13_1"
           descriptiveExpression="SUMNO_VEH_ATTEND_13_1" order="1"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="SUMNO_VEH_TOWED_13_1" oracleDatatype="number"
         columnOrder="191" width="22" defaultWidth="90000"
         defaultHeight="10000" columnFlags="1"
         defaultLabel="Sumno Veh Towed 13 1">
          <dataDescriptor expression="SUMNO_VEH_TOWED_13_1"
           descriptiveExpression="SUMNO_VEH_TOWED_13_1" order="2"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="SUMNO_CASE_RESP_13_1" oracleDatatype="number"
         columnOrder="192" width="22" defaultWidth="90000"
         defaultHeight="10000" columnFlags="1"
         defaultLabel="Sumno Case Resp 13 1">
          <dataDescriptor expression="SUMNO_CASE_RESP_13_1"
           descriptiveExpression="SUMNO_CASE_RESP_13_1" order="3"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="SUMNO_CASE_CLEARED_13_1" oracleDatatype="number"
         columnOrder="193" width="22" defaultWidth="90000"
         defaultHeight="10000" columnFlags="1"
         defaultLabel="Sumno Case Cleared 13 1">
          <dataDescriptor expression="SUMNO_CASE_CLEARED_13_1"
           descriptiveExpression="SUMNO_CASE_CLEARED_13_1" order="4"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="AVGAVG_RESP_TIME_13_1" oracleDatatype="number"
         columnOrder="194" width="22" defaultWidth="90000"
         defaultHeight="10000" columnFlags="1"
         defaultLabel="Avgavg Resp Time 13 1">
          <dataDescriptor expression="AVGAVG_RESP_TIME_13_1"
           descriptiveExpression="AVGAVG_RESP_TIME_13_1" order="5"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="AVGAVG_CLEAR_TIME_13_1" oracleDatatype="number"
         columnOrder="195" width="22" defaultWidth="90000"
         defaultHeight="10000" columnFlags="1"
         defaultLabel="Avgavg Clear Time 13 1">
          <dataDescriptor expression="AVGAVG_CLEAR_TIME_13_1"
           descriptiveExpression="AVGAVG_CLEAR_TIME_13_1" order="6"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="SUMNO_RESP_13_1" oracleDatatype="number"
         columnOrder="196" width="22" defaultWidth="90000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Sumno Resp 13 1">
          <dataDescriptor expression="SUMNO_RESP_13_1"
           descriptiveExpression="SUMNO_RESP_13_1" order="7"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="SUMNO_CLEARED_13_1" oracleDatatype="number"
         columnOrder="197" width="22" defaultWidth="90000"
         defaultHeight="10000" columnFlags="1"
         defaultLabel="Sumno Cleared 13 1">
          <dataDescriptor expression="SUMNO_CLEARED_13_1"
           descriptiveExpression="SUMNO_CLEARED_13_1" order="8"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="SUMNO_RECOV_13_1" oracleDatatype="number"
         columnOrder="198" width="22" defaultWidth="90000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Sumno Recov 13 1">
          <dataDescriptor expression="SUMNO_RECOV_13_1"
           descriptiveExpression="SUMNO_RECOV_13_1" order="9"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <formula name="CF_AVGAVG_RECOV_TIME_13_1"
         source="cf_avgavg_recov_time_13_1formu" datatype="number" width="20"
         precision="10" defaultWidth="120000" defaultHeight="10000"
         columnFlags="16" defaultLabel="Cf Avgavg Recov Time 13 1"
         breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_PERCENT_CLR_13_1"
         source="cf_percent_clr_13_1formula" datatype="number" width="20"
         precision="10" defaultWidth="120000" defaultHeight="10000"
         columnFlags="16" defaultLabel="Cf Percent Clr 13 1" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_PERCENT_RECO_13_1"
         source="cf_percent_reco_13_1formula" datatype="number" width="20"
         precision="10" defaultWidth="120000" defaultHeight="10000"
         columnFlags="16" defaultLabel="Cf Percent Reco 13 1"
         breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_PERCENT_RESP_13_1"
         source="cf_percent_resp_13_1formula" datatype="number" width="20"
         precision="10" defaultWidth="120000" defaultHeight="10000"
         columnFlags="16" defaultLabel="Cf Percent Resp 13 1"
         breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
      </group>
    </dataSource>
    <dataSource name="Q_14_1">
      <select canParse="no">
      <![CDATA[
SELECT 
sum(STM_EMAS_2736.NO_VEH_ATTEND) as SUMNO_VEH_ATTEND_14_1, 
sum(STM_EMAS_2736.NO_VEH_TOWED) as SUMNO_VEH_TOWED_14_1, 
sum(STM_EMAS_2736.NO_CASE_RESP) as SUMNO_CASE_RESP_14_1, 
sum(STM_EMAS_2736.NO_CASE_CLEARED) as SUMNO_CASE_CLEARED_14_1,

avg(STM_EMAS_2736.AVG_RESP_TIME) as AVGAVG_RESP_TIME_14_1, 
avg(STM_EMAS_2736.AVG_CLEAR_TIME) as  AVGAVG_CLEAR_TIME_14_1,  

sum(nvl(rspclr.NO_RESP15,0)) as SUMNO_RESP_14_1, 
sum(nvl(rspclr.NO_CLEARED12,0)) as SUMNO_CLEARED_14_1, 
sum(nvl(rspclr.NO_RECOV27,0)) as SUMNO_RECOV_14_1         

FROM STM_EMAS_2736  

left outer join 

(select YYYYMM, eway_name,  
count(case when response <= :P_CLEARANCE then 1 else null end)  as NO_RESP15,  
count(case when clearance <= :P_RESPONSE then 1 else null end)  as NO_CLEARED12,  
count(case when response + clearance <= :P_RESPONSE +  :P_CLEARANCE then 1 else null end) as NO_RECOV27            

from STM_EMAS_2736 where  
YYYYMM = to_char(add_months(to_date(:p_selectedmonth,'yyyymm'),-1),'yyyymm')  
AND  (detail_flag is not null and detail_flag = 'Y')      
AND (response <= :P_CLEARANCE OR clearance <= :P_RESPONSE  OR  (response + clearance) <= (:P_RESPONSE + :P_CLEARANCE) )             
AND INSTR(UPPER(:P_EWAY_NAME)||',',UPPER(
(case  when  EWAY_NAME = 'TUN' or EWAY_NAME = 'CTE' then 'CTE TUNNEL'   
when EWAY_NAME = 'KPE' then 'KPE TUNNEL'   
when EWAY_NAME = 'MCE' then 'MCE TUNNEL'   
else EWAY_NAME end)
)||',') > 0  
group by YYYYMM, eway_name   
)  rspclr on STM_EMAS_2736.YYYYMM = rspclr.YYYYMM and STM_EMAS_2736.eway_name = rspclr.eway_name   

where STM_EMAS_2736.YYYYMM= to_char(add_months(to_date(:p_selectedmonth,'yyyymm'),-1),'yyyymm')     
AND (STM_EMAS_2736.detail_flag is null or STM_EMAS_2736.detail_flag <> 'Y')                  
AND INSTR(UPPER(:P_EWAY_NAME)||',',UPPER(
(case  when  STM_EMAS_2736.EWAY_NAME = 'TUN' or STM_EMAS_2736.EWAY_NAME = 'CTE' then 'CTE TUNNEL'   
when STM_EMAS_2736.EWAY_NAME = 'KPE' then 'KPE TUNNEL'   
when STM_EMAS_2736.EWAY_NAME = 'MCE' then 'MCE TUNNEL'   
else STM_EMAS_2736.EWAY_NAME end)
)||',') > 0  
group by STM_EMAS_2736.yyyymm    ]]>
      </select>
      <displayInfo x="2.96265" y="18.99988" width="0.69995" height="0.19995"/>
      <group name="G_SUMNO_VEH_ATTEND_14_1">
        <displayInfo x="2.44568" y="19.63745" width="2.55432" height="1.62695"
        />
        <dataItem name="SUMNO_VEH_ATTEND_14_1" oracleDatatype="number"
         columnOrder="203" width="22" defaultWidth="90000"
         defaultHeight="10000" columnFlags="1"
         defaultLabel="Sumno Veh Attend 14 1">
          <dataDescriptor expression="SUMNO_VEH_ATTEND_14_1"
           descriptiveExpression="SUMNO_VEH_ATTEND_14_1" order="1"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="SUMNO_VEH_TOWED_14_1" oracleDatatype="number"
         columnOrder="204" width="22" defaultWidth="90000"
         defaultHeight="10000" columnFlags="1"
         defaultLabel="Sumno Veh Towed 14 1">
          <dataDescriptor expression="SUMNO_VEH_TOWED_14_1"
           descriptiveExpression="SUMNO_VEH_TOWED_14_1" order="2"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="SUMNO_CASE_RESP_14_1" oracleDatatype="number"
         columnOrder="205" width="22" defaultWidth="90000"
         defaultHeight="10000" columnFlags="1"
         defaultLabel="Sumno Case Resp 14 1">
          <dataDescriptor expression="SUMNO_CASE_RESP_14_1"
           descriptiveExpression="SUMNO_CASE_RESP_14_1" order="3"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="SUMNO_CASE_CLEARED_14_1" oracleDatatype="number"
         columnOrder="206" width="22" defaultWidth="90000"
         defaultHeight="10000" columnFlags="1"
         defaultLabel="Sumno Case Cleared 14 1">
          <dataDescriptor expression="SUMNO_CASE_CLEARED_14_1"
           descriptiveExpression="SUMNO_CASE_CLEARED_14_1" order="4"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="AVGAVG_RESP_TIME_14_1" oracleDatatype="number"
         columnOrder="207" width="22" defaultWidth="90000"
         defaultHeight="10000" columnFlags="1"
         defaultLabel="Avgavg Resp Time 14 1">
          <dataDescriptor expression="AVGAVG_RESP_TIME_14_1"
           descriptiveExpression="AVGAVG_RESP_TIME_14_1" order="5"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="AVGAVG_CLEAR_TIME_14_1" oracleDatatype="number"
         columnOrder="208" width="22" defaultWidth="90000"
         defaultHeight="10000" columnFlags="1"
         defaultLabel="Avgavg Clear Time 14 1">
          <dataDescriptor expression="AVGAVG_CLEAR_TIME_14_1"
           descriptiveExpression="AVGAVG_CLEAR_TIME_14_1" order="6"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="SUMNO_RESP_14_1" oracleDatatype="number"
         columnOrder="209" width="22" defaultWidth="90000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Sumno Resp 14 1">
          <dataDescriptor expression="SUMNO_RESP_14_1"
           descriptiveExpression="SUMNO_RESP_14_1" order="7"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="SUMNO_CLEARED_14_1" oracleDatatype="number"
         columnOrder="210" width="22" defaultWidth="90000"
         defaultHeight="10000" columnFlags="1"
         defaultLabel="Sumno Cleared 14 1">
          <dataDescriptor expression="SUMNO_CLEARED_14_1"
           descriptiveExpression="SUMNO_CLEARED_14_1" order="8"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="SUMNO_RECOV_14_1" oracleDatatype="number"
         columnOrder="211" width="22" defaultWidth="90000"
         defaultHeight="10000" columnFlags="1" defaultLabel="Sumno Recov 14 1">
          <dataDescriptor expression="SUMNO_RECOV_14_1"
           descriptiveExpression="SUMNO_RECOV_14_1" order="9"
           oracleDatatype="number" width="22" precision="38"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <formula name="CF_AVGAVG_RECOV_TIME_14_1"
         source="cf_avgavg_recov_time_14_1formu" datatype="number" width="20"
         precision="10" defaultWidth="120000" defaultHeight="10000"
         columnFlags="16" defaultLabel="Cf Avgavg Recov Time 14 1"
         breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_PERCENT_CLR_14_1"
         source="cf_percent_clr_14_1formula" datatype="number" width="20"
         precision="10" defaultWidth="120000" defaultHeight="10000"
         columnFlags="16" defaultLabel="Cf Percent Clr 14 1" breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_PERCENT_RECO_14_1"
         source="cf_percent_reco_14_1formula" datatype="number" width="20"
         precision="10" defaultWidth="120000" defaultHeight="10000"
         columnFlags="16" defaultLabel="Cf Percent Reco 14 1"
         breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <formula name="CF_PERCENT_RESP_14_1"
         source="cf_percent_resp_14_1formula" datatype="number" width="20"
         precision="10" defaultWidth="120000" defaultHeight="10000"
         columnFlags="16" defaultLabel="Cf Percent Resp 14 1"
         breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
      </group>
    </dataSource>
    <summary name="SumNO_VEH_ATTENDPerReport" source="NO_VEH_ATTEND"
     function="sum" width="22" precision="5" reset="report" compute="report"
     defaultWidth="70000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Total:">
      <displayInfo x="0.00000" y="0.38440" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="SumNO_VEH_ATTEND1PerReport" source="NO_VEH_ATTEND1"
     function="sum" width="22" precision="5" reset="report" compute="report"
     defaultWidth="70000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Total:">
      <displayInfo x="0.00000" y="0.62366" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="SumNO_VEH_ATTEND2PerReport" source="NO_VEH_ATTEND2"
     function="sum" width="22" precision="5" reset="report" compute="report"
     defaultWidth="70000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Total:">
      <displayInfo x="0.01050" y="0.13745" width="0.79993" height="0.19995"/>
    </summary>
    <formula name="CF_SELECTEDMONTH" source="cf_selectedmonthformula"
     datatype="character" width="20" precision="10" defaultWidth="100000"
     defaultHeight="10000" columnFlags="16" defaultLabel="Cf Selectedmonth"
     breakOrder="none">
      <displayInfo x="0.06262" y="1.77087" width="1.46875" height="0.19995"/>
    </formula>
    <formula name="CP_V3" source="cp_v3formula" datatype="number" width="20"
     precision="10" defaultWidth="120000" defaultHeight="10000"
     columnFlags="16" defaultLabel="Cp V3" breakOrder="none">
      <displayInfo x="0.09375" y="6.68738" width="0.79993" height="0.19995"/>
    </formula>
    <formula name="CP_V0" source="cp_v0formula" datatype="number" width="20"
     precision="10" defaultWidth="120000" defaultHeight="10000"
     columnFlags="16" defaultLabel="Cp V0" breakOrder="none">
      <displayInfo x="0.10413" y="6.46875" width="0.79993" height="0.20825"/>
    </formula>
    <summary name="CS_V0" source="V0" function="sum" width="20" precision="10"
     reset="report" compute="report" defaultWidth="120000"
     defaultHeight="10000" columnFlags="8" defaultLabel="Cs V0">
      <displayInfo x="0.12500" y="5.14575" width="0.79993" height="0.19995"/>
    </summary>
    <formula name="CP_V4" source="cp_v4formula" datatype="number" width="20"
     precision="10" defaultWidth="120000" defaultHeight="10000"
     columnFlags="16" defaultLabel="Cp V4" breakOrder="none">
      <displayInfo x="0.74988" y="6.68762" width="0.79993" height="0.19995"/>
    </formula>
    <formula name="CP_V1" source="cp_v1formula" datatype="number" width="20"
     precision="10" defaultWidth="120000" defaultHeight="10000"
     columnFlags="16" defaultLabel="Cp V1" breakOrder="none">
      <displayInfo x="0.76038" y="6.46875" width="0.79993" height="0.20837"/>
    </formula>
    <summary name="SumNO_CASE_RESPPerReport" source="NO_CASE_RESP"
     function="sum" width="22" precision="5" reset="report" compute="report"
     defaultWidth="70000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Total:">
      <displayInfo x="0.78064" y="0.37378" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="SumNO_CASE_RESP1PerReport" source="NO_CASE_RESP1"
     function="sum" width="22" precision="5" reset="report" compute="report"
     defaultWidth="70000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Total:">
      <displayInfo x="0.79175" y="0.62573" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="SumNO_CASE_RESP2PerReport" source="NO_CASE_RESP2"
     function="sum" width="22" precision="5" reset="report" compute="report"
     defaultWidth="70000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Total:">
      <displayInfo x="0.80151" y="0.13745" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="CS_V1" source="V1" function="sum" width="20" precision="10"
     reset="report" compute="report" defaultWidth="120000"
     defaultHeight="10000" columnFlags="8" defaultLabel="Cs V1">
      <displayInfo x="0.83313" y="5.15637" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="CS_V3" source="V3" function="sum" width="20" precision="10"
     reset="report" compute="report" defaultWidth="120000"
     defaultHeight="10000" columnFlags="8" defaultLabel="Cs V3">
      <displayInfo x="0.84363" y="5.38538" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="CS_NO_MIS" source="NO_MIS" function="sum" width="20"
     precision="10" reset="report" compute="report" defaultWidth="120000"
     defaultHeight="10000" columnFlags="8" defaultLabel="Cs No Mis">
      <displayInfo x="1.02075" y="3.58350" width="0.79993" height="0.19995"/>
    </summary>
    <formula name="CP_V5" source="cp_v5formula" datatype="number" width="20"
     precision="10" defaultWidth="120000" defaultHeight="10000"
     columnFlags="16" defaultLabel="Cp V5" breakOrder="none">
      <displayInfo x="1.39575" y="6.68750" width="0.79993" height="0.19995"/>
    </formula>
    <formula name="CP_V2" source="cp_v2formula" datatype="number" width="20"
     precision="10" defaultWidth="120000" defaultHeight="10000"
     columnFlags="16" defaultLabel="Cp V2" breakOrder="none">
      <displayInfo x="1.39600" y="6.46875" width="0.79993" height="0.19995"/>
    </formula>
    <summary name="CS_V2" source="V2" function="sum" width="20" precision="10"
     reset="report" compute="report" defaultWidth="120000"
     defaultHeight="10000" columnFlags="8" defaultLabel="Cs V2">
      <displayInfo x="1.42712" y="5.15637" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="CS_V4" source="V4" function="sum" width="20" precision="10"
     reset="report" compute="report" defaultWidth="120000"
     defaultHeight="10000" columnFlags="8" defaultLabel="Cs V4">
      <displayInfo x="1.43750" y="5.38525" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="SumNO_CASE_CLEAREDPerReport" source="NO_CASE_CLEARED"
     function="sum" width="22" precision="5" reset="report" compute="report"
     defaultWidth="70000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Total:">
      <displayInfo x="1.55969" y="0.38428" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="SumNO_CASE_CLEARED2PerReport" source="NO_CASE_CLEARED2"
     function="sum" width="22" precision="5" reset="report" compute="report"
     defaultWidth="70000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Total:">
      <displayInfo x="1.59094" y="0.14795" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="SumNO_CASE_CLEARED1PerReport" source="NO_CASE_CLEARED1"
     function="sum" width="22" precision="5" reset="report" compute="report"
     defaultWidth="70000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Total:">
      <displayInfo x="1.59167" y="0.62573" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="CS_V5" source="V5" function="sum" width="20" precision="10"
     reset="report" compute="report" defaultWidth="120000"
     defaultHeight="10000" columnFlags="8" defaultLabel="Cs V5">
      <displayInfo x="2.11462" y="5.38550" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="CS_G7_TOTAL" source="V_TOTAL" function="sum" width="20"
     precision="10" reset="report" compute="report" defaultWidth="120000"
     defaultHeight="10000" columnFlags="8" defaultLabel="Cs G7 Total">
      <displayInfo x="2.12512" y="5.15637" width="0.79993" height="0.19995"/>
    </summary>
    <formula name="CP_G7_TOTAL" source="cp_totalformula" datatype="number"
     width="20" precision="10" defaultWidth="120000" defaultHeight="10000"
     columnFlags="16" defaultLabel="Cp Total" breakOrder="none">
      <displayInfo x="2.21875" y="6.45837" width="0.79993" height="0.19995"/>
    </formula>
    <summary name="SumNO_RESP15PerReport" source="NO_RESP15" function="sum"
     width="22" precision="38" reset="report" compute="report"
     defaultWidth="90000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Total:">
      <displayInfo x="2.35962" y="0.38428" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="SumNO_RESP2PerReport" source="NO_RESP2" function="sum"
     width="22" precision="38" reset="report" compute="report"
     defaultWidth="90000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Total:">
      <displayInfo x="2.39087" y="0.14795" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="SumNO_RESP1PerReport" source="NO_RESP1" function="sum"
     width="22" precision="38" reset="report" compute="report"
     defaultWidth="90000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Total:">
      <displayInfo x="2.39160" y="0.62573" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="CS_G5_TOTAL" source="NO_TOTAL" function="sum" width="20"
     precision="10" reset="report" compute="report" defaultWidth="120000"
     defaultHeight="10000" columnFlags="8" defaultLabel="Cs No Total">
      <displayInfo x="2.85413" y="3.59387" width="0.87500" height="0.19995"/>
    </summary>
    <summary name="SumNO_CLEARED12PerReport" source="NO_CLEARED12"
     function="sum" width="22" precision="38" reset="report" compute="report"
     defaultWidth="90000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Total:">
      <displayInfo x="3.15955" y="0.38428" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="SumNO_CLEARED2PerReport" source="NO_CLEARED2"
     function="sum" width="22" precision="38" reset="report" compute="report"
     defaultWidth="90000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Total:">
      <displayInfo x="3.19080" y="0.14795" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="SumNO_CLEARED1PerReport" source="NO_CLEARED1"
     function="sum" width="22" precision="38" reset="report" compute="report"
     defaultWidth="90000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Total:">
      <displayInfo x="3.19153" y="0.62573" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="CS_ME" source="ME" function="sum" width="20" precision="10"
     reset="report" compute="report" defaultWidth="120000"
     defaultHeight="10000" columnFlags="8" defaultLabel="Cs Me">
      <displayInfo x="3.54163" y="5.13538" width="0.79993" height="0.19995"/>
    </summary>
    <formula name="CP_ME" source="cp_meformula" datatype="number" width="20"
     precision="10" defaultWidth="120000" defaultHeight="10000"
     columnFlags="16" defaultLabel="Cp Me" breakOrder="none">
      <displayInfo x="3.55200" y="6.38538" width="0.79993" height="0.19995"/>
    </formula>
    <formula name="CP_ACC" source="cp_accformula" datatype="number" width="20"
     precision="10" defaultWidth="120000" defaultHeight="10000"
     columnFlags="16" defaultLabel="Cp Acc" breakOrder="none">
      <displayInfo x="3.55212" y="6.60413" width="0.79993" height="0.19995"/>
    </formula>
    <summary name="CS_INJURY" source="NO_INJURY" function="sum" width="20"
     precision="10" reset="report" compute="report" defaultWidth="120000"
     defaultHeight="10000" columnFlags="8" defaultLabel="Cs Injury">
      <displayInfo x="3.67712" y="2.06250" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="CS_FATAL" source="NO_FATAL" function="sum" width="20"
     precision="10" reset="report" compute="report" defaultWidth="120000"
     defaultHeight="10000" columnFlags="8" defaultLabel="Cs Fatal">
      <displayInfo x="3.67725" y="1.82288" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="SumNO_RECOV27PerReport" source="NO_RECOV27" function="sum"
     width="22" precision="38" reset="report" compute="report"
     defaultWidth="90000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Total:">
      <displayInfo x="3.95947" y="0.38428" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="SumNO_RECOV2PerReport" source="NO_RECOV2" function="sum"
     width="22" precision="38" reset="report" compute="report"
     defaultWidth="90000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Total:">
      <displayInfo x="3.99072" y="0.14795" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="SumNO_RECOV1PerReport" source="NO_RECOV1" function="sum"
     width="22" precision="38" reset="report" compute="report"
     defaultWidth="90000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Total:">
      <displayInfo x="3.99146" y="0.62573" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="CS_FT" source="FT" function="sum" width="20" precision="10"
     reset="report" compute="report" defaultWidth="120000"
     defaultHeight="10000" columnFlags="8" defaultLabel="Cs Ft">
      <displayInfo x="4.26050" y="5.13550" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="CS_UNATTEND" source="UNATTEND" function="sum" width="20"
     precision="10" reset="report" compute="report" defaultWidth="120000"
     defaultHeight="10000" columnFlags="8" defaultLabel="Cs Unattend">
      <displayInfo x="4.28113" y="5.35425" width="0.79993" height="0.19995"/>
    </summary>
    <formula name="CP_UNATTEND" source="cp_unattendformula" datatype="number"
     width="20" precision="10" defaultWidth="120000" defaultHeight="10000"
     columnFlags="16" defaultLabel="Cp Unattend" breakOrder="none">
      <displayInfo x="4.36462" y="6.61462" width="0.79993" height="0.19995"/>
    </formula>
    <formula name="CP_FT" source="cp_ftformula" datatype="number" width="20"
     precision="10" defaultWidth="120000" defaultHeight="10000"
     columnFlags="16" defaultLabel="Cp Ft" breakOrder="none">
      <displayInfo x="4.37500" y="6.38550" width="0.79993" height="0.19995"/>
    </formula>
    <summary name="CS_MINOR" source="NO_MINOR" function="sum" width="20"
     precision="10" reset="report" compute="report" defaultWidth="120000"
     defaultHeight="10000" columnFlags="8" defaultLabel="Cs Minor">
      <displayInfo x="4.55212" y="1.82275" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="CS_TOTAL" source="TOTAL" function="sum" width="20"
     precision="10" reset="report" compute="report" defaultWidth="120000"
     defaultHeight="10000" columnFlags="8" defaultLabel="Cs Total">
      <displayInfo x="4.56250" y="2.06250" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="SumNO_VEH_TOWEDPerReport" source="NO_VEH_TOWED"
     function="sum" width="22" precision="5" reset="report" compute="report"
     defaultWidth="70000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Total:">
      <displayInfo x="4.75940" y="0.38428" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="SumNO_VEH_TOWED2PerReport" source="NO_VEH_TOWED2"
     function="sum" width="22" precision="5" reset="report" compute="report"
     defaultWidth="70000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Total:">
      <displayInfo x="4.79065" y="0.14795" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="SumNO_VEH_TOWED1PerReport" source="NO_VEH_TOWED1"
     function="sum" width="22" precision="5" reset="report" compute="report"
     defaultWidth="70000" defaultHeight="10000" columnFlags="552"
     defaultLabel="Total:">
      <displayInfo x="4.79138" y="0.62573" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="CS_NP" source="NP" function="sum" width="20" precision="10"
     reset="report" compute="report" defaultWidth="120000"
     defaultHeight="10000" columnFlags="8" defaultLabel="Cs Np">
      <displayInfo x="4.88538" y="5.13562" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="CS_OTH" source="OTH" function="sum" width="20"
     precision="10" reset="report" compute="report" defaultWidth="120000"
     defaultHeight="10000" columnFlags="8" defaultLabel="Cs Oth">
      <displayInfo x="4.88550" y="5.35425" width="0.79993" height="0.19995"/>
    </summary>
    <formula name="CP_NP" source="cp_npformula" datatype="number" width="20"
     precision="10" defaultWidth="120000" defaultHeight="10000"
     columnFlags="16" defaultLabel="Cp Np" breakOrder="none">
      <displayInfo x="5.07288" y="6.38538" width="0.79993" height="0.19995"/>
    </formula>
    <formula name="CP_OTH" source="cp_othformula" datatype="number" width="20"
     precision="10" defaultWidth="120000" defaultHeight="10000"
     columnFlags="16" defaultLabel="Cp Oth" breakOrder="none">
      <displayInfo x="5.08337" y="6.61462" width="0.79993" height="0.19995"/>
    </formula>
    <summary name="CS_ACC" source="ACC" function="sum" width="20"
     precision="10" reset="report" compute="report" defaultWidth="120000"
     defaultHeight="10000" columnFlags="8" defaultLabel="Cs Acc">
      <displayInfo x="5.49988" y="5.13550" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="CS_G8_TOTAL" source="G8_TOTAL" function="sum" width="20"
     precision="10" reset="report" compute="report" defaultWidth="120000"
     defaultHeight="10000" columnFlags="8" defaultLabel="Cs G8 Total">
      <displayInfo x="5.49988" y="5.35425" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="AvgAVG_RESP_TIMEPerReport" source="AVG_RESP_TIME"
     function="average" width="22" precision="6" scale="1" reset="report"
     compute="report" defaultWidth="80000" defaultHeight="10000"
     columnFlags="552" defaultLabel="Average:">
      <displayInfo x="5.55933" y="0.38428" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="AvgAVG_RESP_TIME2PerReport" source="AVG_RESP_TIME2"
     function="average" width="22" precision="6" scale="1" reset="report"
     compute="report" defaultWidth="80000" defaultHeight="10000"
     columnFlags="552" defaultLabel="Average:">
      <displayInfo x="5.59058" y="0.14795" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="AvgAVG_RESP_TIME1PerReport" source="AVG_RESP_TIME1"
     function="average" width="22" precision="6" scale="1" reset="report"
     compute="report" defaultWidth="80000" defaultHeight="10000"
     columnFlags="552" defaultLabel="Average:">
      <displayInfo x="5.59131" y="0.62573" width="0.79993" height="0.19995"/>
    </summary>
    <formula name="CP_G8_TOTAL" source="cp_g8_totalformula" datatype="number"
     width="20" precision="10" defaultWidth="120000" defaultHeight="10000"
     columnFlags="16" defaultLabel="Cp G8 Total" breakOrder="none">
      <displayInfo x="5.78125" y="6.61462" width="0.79993" height="0.19995"/>
    </formula>
    <formula name="CP_PERCENT_CLR_PERREPORT"
     source="cp_percent_clr_perreportformul" datatype="number" width="20"
     precision="10" defaultWidth="0" defaultHeight="0" columnFlags="16"
     breakOrder="none">
      <displayInfo x="5.86462" y="7.18762" width="1.69788" height="0.22913"/>
    </formula>
    <formula name="CP_PERCENT_RESP_PERREPORT"
     source="cp_percent_resp_perreportformu" datatype="number" width="20"
     precision="10" defaultWidth="0" defaultHeight="0" columnFlags="16"
     breakOrder="none">
      <displayInfo x="5.86462" y="7.67712" width="1.71875" height="0.23962"/>
    </formula>
    <formula name="CP_PERCENT_RECO_PERREPORT"
     source="cp_percent_reco_perreportformu" datatype="number" width="20"
     precision="10" defaultWidth="0" defaultHeight="0" columnFlags="16"
     breakOrder="none">
      <displayInfo x="5.87500" y="7.44800" width="1.69800" height="0.19995"/>
    </formula>
    <formula name="CP_PERCENT1_CLR_PERREPORT"
     source="cp_percent1_clr_perreportformu" datatype="number" width="20"
     precision="10" defaultWidth="0" defaultHeight="0" columnFlags="16"
     breakOrder="none">
      <displayInfo x="6.03125" y="9.56250" width="1.76038" height="0.22913"/>
    </formula>
    <formula name="CP_PERCENT1_RECO_PERREPORT"
     source="cp_percent1_reco_perreportform" datatype="number" width="20"
     precision="10" defaultWidth="0" defaultHeight="0" columnFlags="16"
     breakOrder="none">
      <displayInfo x="6.03125" y="9.82288" width="1.76038" height="0.21875"/>
    </formula>
    <formula name="CP_PERCENT1_RESP_PERREPORT"
     source="cp_percent1_resp_perreportform" datatype="number" width="20"
     precision="10" defaultWidth="0" defaultHeight="0" columnFlags="16"
     breakOrder="none">
      <displayInfo x="6.04163" y="10.06250" width="1.76038" height="0.20837"/>
    </formula>
    <formula name="CP_PERCENT2_RECO_PERREPORT"
     source="cp_percent2_reco_perreportform" datatype="number" width="20"
     precision="10" defaultWidth="0" defaultHeight="0" columnFlags="16"
     breakOrder="none">
      <displayInfo x="6.19800" y="12.41675" width="2.39575" height="0.22913"/>
    </formula>
    <formula name="CP_PERCENT2_RESP_PERREPORT"
     source="cp_percent2_resp_perreportform" datatype="number" width="20"
     precision="10" defaultWidth="0" defaultHeight="0" columnFlags="16"
     breakOrder="none">
      <displayInfo x="6.19800" y="12.67712" width="2.36450" height="0.25000"/>
    </formula>
    <formula name="CP_PERCENT2_CLR_PERREPORT"
     source="cp_percent2_clr_perreportformu" datatype="number" width="20"
     precision="10" defaultWidth="0" defaultHeight="0" columnFlags="16"
     breakOrder="none">
      <displayInfo x="6.20837" y="12.09375" width="2.33337" height="0.25000"/>
    </formula>
    <summary name="AvgAVG_CLEAR_TIMEPerReport" source="AVG_CLEAR_TIME"
     function="average" width="22" precision="6" scale="1" reset="report"
     compute="report" defaultWidth="80000" defaultHeight="10000"
     columnFlags="552" defaultLabel="Average:">
      <displayInfo x="6.35925" y="0.38428" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="CS_sos_case" source="SOS_CASE" function="sum" width="20"
     precision="10" reset="report" compute="report" defaultWidth="0"
     defaultHeight="0" columnFlags="8" defaultLabel="Cs Sos Case"
     valueIfNull="0">
      <displayInfo x="6.37488" y="3.48962" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="CS_sos_percent" source="SOS_PERCENT" function="sum"
     width="20" precision="10" reset="report" compute="report"
     defaultWidth="0" defaultHeight="0" columnFlags="8"
     defaultLabel="Cs Sos Percent" valueIfNull="0">
      <displayInfo x="6.37488" y="3.73962" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="AvgAVG_CLEAR_TIME2PerReport" source="AVG_CLEAR_TIME2"
     function="average" width="22" precision="6" scale="1" reset="report"
     compute="report" defaultWidth="80000" defaultHeight="10000"
     columnFlags="552" defaultLabel="Average:">
      <displayInfo x="6.39050" y="0.14795" width="0.79993" height="0.19995"/>
    </summary>
    <summary name="AvgAVG_CLEAR_TIME1PerReport" source="AVG_CLEAR_TIME1"
     function="average" width="22" precision="6" scale="1" reset="report"
     compute="report" defaultWidth="80000" defaultHeight="10000"
     columnFlags="552" defaultLabel="Average:">
      <displayInfo x="6.39124" y="0.62573" width="0.79993" height="0.19995"/>
    </summary>
    <formula name="AvgAVG_RECOV_TIMEPerReport"
     source="avgavg_recov_timeperreportform" datatype="number" width="20"
     precision="10" defaultWidth="0" defaultHeight="0" columnFlags="16"
     breakOrder="none">
      <displayInfo x="7.27087" y="0.38538" width="0.83325" height="0.19995"/>
    </formula>
    <formula name="AvgAVG_RECOV_TIME2PerReport"
     source="avgavg_recov_time2perreportfor" datatype="number" width="20"
     precision="10" defaultWidth="0" defaultHeight="0" columnFlags="16"
     breakOrder="none">
      <displayInfo x="7.28125" y="0.15625" width="0.82288" height="0.19995"/>
    </formula>
    <formula name="AvgAVG_RECOV_TIME1PerReport"
     source="avgavg_recov_time1perreportfor" datatype="number" width="20"
     precision="10" defaultWidth="0" defaultHeight="0" columnFlags="16"
     breakOrder="none">
      <displayInfo x="7.28125" y="0.62500" width="0.79993" height="0.19995"/>
    </formula>
    <summary name="CS_NO_DB" source="NO_BD" function="sum" width="20"
     precision="10" reset="report" compute="report" defaultWidth="120000"
     defaultHeight="10000" columnFlags="8" defaultLabel="Cs No Db">
      <displayInfo x="7.95837" y="1.83325" width="0.79993" height="0.19995"/>
    </summary>
  </data>
  <programUnits>
    <function name="cf_selectedmonthformula" returnType="character">
      <textSource>
      <![CDATA[function CF_SELECTEDMONTHFormula return Char is
begin
  RETURN(TO_CHAR(TO_DATE(:P_SELECTEDMONTH,'YYYYMM'),'MON YYYY'));
end;]]>
      </textSource>
    </function>
    <function name="cp_v0formula" returnType="number">
      <textSource>
      <![CDATA[function CP_V0Formula return Number is
begin
	IF :CS_G7_TOTAL >0 THEN
  	RETURN(:CS_V0/:CS_G7_TOTAL*100);
	ELSE
		RETURN(NULL);
	END IF;
end;]]>
      </textSource>
    </function>
    <function name="cp_v1formula" returnType="number">
      <textSource>
      <![CDATA[function CP_V1Formula return Number is
begin
  	IF :CS_G7_TOTAL >0 THEN
  	RETURN(:CS_V1/:CS_G7_TOTAL*100);
	ELSE
		RETURN(NULL);
	END IF;
end;]]>
      </textSource>
    </function>
    <function name="cp_v2formula" returnType="number">
      <textSource>
      <![CDATA[function CP_V2Formula return Number is
begin
  	IF :CS_G7_TOTAL >0 THEN
  	RETURN(:CS_V2/:CS_G7_TOTAL*100);
	ELSE
		RETURN(NULL);
	END IF;
end;]]>
      </textSource>
    </function>
    <function name="cp_v3formula" returnType="number">
      <textSource>
      <![CDATA[function CP_V3Formula return Number is
begin
  	IF :CS_G7_TOTAL >0 THEN
  	RETURN(:CS_V3/:CS_G7_TOTAL*100);
	ELSE
		RETURN(NULL);
	END IF;
end;]]>
      </textSource>
    </function>
    <function name="cp_v4formula" returnType="number">
      <textSource>
      <![CDATA[function CP_V4Formula return Number is
begin
  	IF :CS_G7_TOTAL >0 THEN
  	RETURN(:CS_V4/:CS_G7_TOTAL*100);
	ELSE
		RETURN(NULL);
	END IF;
end;]]>
      </textSource>
    </function>
    <function name="cp_v5formula" returnType="number">
      <textSource>
      <![CDATA[function CP_V5Formula return Number is
begin
  	IF :CS_G7_TOTAL >0 THEN
  	RETURN(:CS_V5/:CS_G7_TOTAL*100);
	ELSE
		RETURN(NULL);
	END IF;
end;]]>
      </textSource>
    </function>
    <function name="cp_totalformula" returnType="number">
      <textSource>
      <![CDATA[function CP_TOTALFormula return Number is
begin
  IF :CS_G7_TOTAL >0 THEN
  	RETURN(100);
	ELSE
		RETURN(NULL);
	END IF;
end;]]>
      </textSource>
    </function>
    <function name="cp_meformula" returnType="number">
      <textSource>
      <![CDATA[function CP_MEFormula return Number is
begin
  IF :CS_G8_TOTAL >0 THEN
  	RETURN(:CS_ME/:CS_G8_TOTAL*100);
	ELSE
		RETURN(NULL);
	END IF;
end;]]>
      </textSource>
    </function>
    <function name="cp_ftformula" returnType="number">
      <textSource>
      <![CDATA[function CP_FTFormula return Number is
begin
  IF :CS_G8_TOTAL >0 THEN
  	RETURN(:CS_FT/:CS_G8_TOTAL*100);
	ELSE
		RETURN(NULL);
	END IF;

end;]]>
      </textSource>
    </function>
    <function name="cp_npformula" returnType="number">
      <textSource>
      <![CDATA[function CP_NPFormula return Number is
begin
  IF :CS_G8_TOTAL >0 THEN
  	RETURN(:CS_NP/:CS_G8_TOTAL*100);
	ELSE
		RETURN(NULL);
	END IF;

end;]]>
      </textSource>
    </function>
    <function name="cp_accformula" returnType="number">
      <textSource>
      <![CDATA[function CP_ACCFormula return Number is
begin
    IF :CS_G8_TOTAL >0 THEN
  	RETURN(:CS_ACC/:CS_G8_TOTAL*100);
	ELSE
		RETURN(NULL);
	END IF;

end;]]>
      </textSource>
    </function>
    <function name="cp_unattendformula" returnType="number">
      <textSource>
      <![CDATA[function CP_UNATTENDFormula return Number is
begin
  IF :CS_G8_TOTAL >0 THEN
  	RETURN(:CS_UNATTEND/:CS_G8_TOTAL*100);
	ELSE
		RETURN(NULL);
	END IF;

end;]]>
      </textSource>
    </function>
    <function name="cp_othformula" returnType="number">
      <textSource>
      <![CDATA[function CP_OTHFormula return Number is
begin
    IF :CS_G8_TOTAL >0 THEN
  	RETURN(:CS_OTH/:CS_G8_TOTAL*100);
	ELSE
		RETURN(NULL);
	END IF;

end;]]>
      </textSource>
    </function>
    <function name="cp_g8_totalformula" returnType="number">
      <textSource>
      <![CDATA[function CP_G8_TOTALFormula return Number is
begin
  IF :CS_G8_TOTAL >0 THEN
  	RETURN(100);
	ELSE
		RETURN(NULL);
	END IF;

end;]]>
      </textSource>
    </function>
    <function name="cp_percent_clr_perreportformul" returnType="number">
      <textSource>
      <![CDATA[function CP_PERCENT_CLR_PERREPORTFormul return Number is
begin
	IF :SumNO_CASE_CLEAREDPerReport > 0 THEN 
  	RETURN((:SumNO_CLEARED12PerReport / :SumNO_CASE_CLEAREDPerReport) * 100); 
	ELSE 
		RETURN(NULL);
	END IF;
end;]]>
      </textSource>
    </function>
    <function name="cp_percent_reco_perreportformu" returnType="number">
      <textSource>
      <![CDATA[function CP_PERCENT_RECO_PERREPORTFormu return Number is
begin
	IF :SumNO_CASE_CLEAREDPerReport > 0 THEN 
  	RETURN((:SumNO_RECOV27PerReport / :SumNO_CASE_CLEAREDPerReport) * 100); 
	ELSE 
		RETURN(NULL);
	END IF;
end;]]>
      </textSource>
    </function>
    <function name="cp_percent_resp_perreportformu" returnType="number">
      <textSource>
      <![CDATA[function CP_PERCENT_RESP_PERREPORTFormu return Number is
begin
	IF :SumNO_CASE_RESPPerReport > 0 THEN 
  	RETURN((:SumNO_RESP15PerReport / :SumNO_CASE_RESPPerReport) * 100); 
	ELSE 
		RETURN(NULL);
	END IF;
end;]]>
      </textSource>
    </function>
    <function name="cp_percent1_clr_perreportformu" returnType="number">
      <textSource>
      <![CDATA[function CP_PERCENT1_CLR_PERREPORTFormu return Number is
begin
	IF :SumNO_CASE_CLEARED1PerReport > 0 THEN 
  	RETURN((:SumNO_CLEARED1PerReport / :SumNO_CASE_CLEARED1PerReport) * 100); 
	ELSE 
		RETURN(NULL);
	END IF;
end;]]>
      </textSource>
    </function>
    <function name="cp_percent1_reco_perreportform" returnType="number">
      <textSource>
      <![CDATA[function CP_PERCENT1_RECO_PERREPORTForm return Number is
begin
	IF :SumNO_CASE_CLEARED1PerReport > 0 THEN 
  	RETURN((:SumNO_RECOV1PerReport / :SumNO_CASE_CLEARED1PerReport) * 100); 
	ELSE 
		RETURN(NULL);
	END IF;
end;]]>
      </textSource>
    </function>
    <function name="cp_percent1_resp_perreportform" returnType="number">
      <textSource>
      <![CDATA[function CP_PERCENT1_RESP_PERREPORTForm return Number is
begin
	IF :SumNO_CASE_RESP1PerReport > 0 THEN 
  	RETURN((:SumNO_RESP1PerReport / :SumNO_CASE_RESP1PerReport) * 100); 
	ELSE 
		RETURN(NULL);
	END IF;
end;]]>
      </textSource>
    </function>
    <function name="cp_percent2_clr_perreportformu" returnType="number">
      <textSource>
      <![CDATA[function CP_PERCENT2_CLR_PERREPORTFormu return Number is
begin
	IF :SumNO_CASE_CLEARED2PerReport > 0 THEN 
  	RETURN((:SumNO_CLEARED2PerReport / :SumNO_CASE_CLEARED2PerReport) * 100); 
	ELSE 
		RETURN(NULL);
	END IF;
end;]]>
      </textSource>
    </function>
    <function name="cp_percent2_reco_perreportform" returnType="number">
      <textSource>
      <![CDATA[function CP_PERCENT2_RECO_PERREPORTForm return Number is
begin
	IF :SumNO_CASE_CLEARED2PerReport > 0 THEN 
  	RETURN((:SumNO_RECOV2PerReport / :SumNO_CASE_CLEARED2PerReport) * 100); 
	ELSE 
		RETURN(NULL);
	END IF;
end;]]>
      </textSource>
    </function>
    <function name="cp_percent2_resp_perreportform" returnType="number">
      <textSource>
      <![CDATA[function CP_PERCENT2_RESP_PERREPORTForm return Number is
begin
	IF :SumNO_CASE_RESP2PerReport > 0 THEN 
  	RETURN((:SumNO_RESP2PerReport / :SumNO_CASE_RESP2PerReport) * 100); 
	ELSE 
		RETURN(NULL);
	END IF;
end;]]>
      </textSource>
    </function>
    <function name="avgavg_recov_timeperreportform" returnType="number">
      <textSource>
      <![CDATA[function AvgAVG_RECOV_TIMEPerReportForm return Number is
begin
		RETURN(:AvgAVG_RESP_TIMEPerReport + :AvgAVG_CLEAR_TIMEPerReport);
end;]]>
      </textSource>
    </function>
    <function name="avgavg_recov_time2perreportfor" returnType="number">
      <textSource>
      <![CDATA[function AvgAVG_RECOV_TIME2PerReportFor return Number is
begin
	RETURN(:AvgAVG_RESP_TIME2PerReport + :AvgAVG_CLEAR_TIME2PerReport);
end;
]]>
      </textSource>
    </function>
    <function name="avgavg_recov_time1perreportfor" returnType="number">
      <textSource>
      <![CDATA[function AvgAVG_RECOV_TIME1PerReportFor return Number is
begin
	  RETURN(:AvgAVG_RESP_TIME1PerReport + :AvgAVG_CLEAR_TIME1PerReport);
end;]]>
      </textSource>
    </function>
    <function name="cf_avgavg_recov_time_9_1formul" returnType="number">
      <textSource>
      <![CDATA[function CF_AVGAVG_RECOV_TIME_9_1Formul return Number is
begin
  RETURN(:AVGAVG_RESP_TIME_9_1 + :AVGAVG_CLEAR_TIME_9_1);
end;]]>
      </textSource>
    </function>
    <function name="cf_percent_clr_9_1formula" returnType="number">
      <textSource>
      <![CDATA[function CF_PERCENT_CLR_9_1Formula return Number is
begin
	IF :SUMNO_CASE_CLEARED_9_1 > 0 THEN 
  	RETURN((:SUMNO_CLEARED_9_1 / :SUMNO_CASE_CLEARED_9_1) * 100); 
	ELSE 
		RETURN(NULL);
	END IF;  
end;]]>
      </textSource>
    </function>
    <function name="cf_percent_reco_9_1formula" returnType="number">
      <textSource>
      <![CDATA[function CF_PERCENT_RECO_9_1Formula return Number is
begin
	IF :SUMNO_CASE_CLEARED_9_1 > 0 THEN 
  		RETURN((:SUMNO_RECOV_9_1 / :SUMNO_CASE_CLEARED_9_1) * 100); 
	ELSE 
		RETURN(NULL);
	END IF;  
end;]]>
      </textSource>
    </function>
    <function name="cf_percent_resp_9_1formula" returnType="number">
      <textSource>
      <![CDATA[function CF_PERCENT_RESP_9_1Formula return Number is
begin
	IF :SUMNO_CASE_RESP_9_1 > 0 THEN 
  		RETURN((:SUMNO_RESP_9_1 / :SUMNO_CASE_RESP_9_1) * 100); 
	ELSE 
		RETURN(NULL);
	END IF; 
end;]]>
      </textSource>
    </function>
    <function name="cf_avgavg_recov_time_10_1formu" returnType="number">
      <textSource>
      <![CDATA[function CF_AVGAVG_RECOV_TIME_10_1Formu return Number is
begin
  RETURN(:AVGAVG_RESP_TIME_10_1 + :AVGAVG_CLEAR_TIME_10_1);
end;]]>
      </textSource>
    </function>
    <function name="cf_percent_clr_10_1formula" returnType="number">
      <textSource>
      <![CDATA[function CF_PERCENT_CLR_10_1Formula return Number is
begin
	IF :SUMNO_CASE_CLEARED_10_1 > 0 THEN 
  		RETURN((:SUMNO_CLEARED_10_1 / :SUMNO_CASE_CLEARED_10_1) * 100); 
	ELSE 
		RETURN(NULL);
	END IF;  
end;]]>
      </textSource>
    </function>
    <function name="cf_percent_reco_10_1formula" returnType="number">
      <textSource>
      <![CDATA[function CF_PERCENT_RECO_10_1Formula return Number is
begin
	IF :SUMNO_CASE_CLEARED_10_1 > 0 THEN 
  		RETURN((:SUMNO_RECOV_10_1 / :SUMNO_CASE_CLEARED_10_1) * 100); 
	ELSE 
		RETURN(NULL);
	END IF; 
end;]]>
      </textSource>
    </function>
    <function name="cf_percent_resp_10_1formula" returnType="number">
      <textSource>
      <![CDATA[function CF_PERCENT_RESP_10_1Formula return Number is
begin
	IF :SUMNO_CASE_RESP_10_1 > 0 THEN 
  		RETURN((:SUMNO_RESP_10_1 / :SUMNO_CASE_RESP_10_1) * 100); 
	ELSE 
		RETURN(NULL);
	END IF; 
end;]]>
      </textSource>
    </function>
    <function name="cf_avgavg_recov_time_11_1formu" returnType="number">
      <textSource>
      <![CDATA[function CF_AVGAVG_RECOV_TIME_11_1Formu return Number is
begin
  RETURN(:AVGAVG_RESP_TIME_11_1 + :AVGAVG_CLEAR_TIME_11_1);
end;]]>
      </textSource>
    </function>
    <function name="cf_percent_clr_11_1formula" returnType="number">
      <textSource>
      <![CDATA[function CF_PERCENT_CLR_11_1Formula return Number is
begin
	IF :SUMNO_CASE_CLEARED_11_1 > 0 THEN 
  		RETURN((:SUMNO_CLEARED_11_1 / :SUMNO_CASE_CLEARED_11_1) * 100); 
	ELSE 
		RETURN(NULL);
	END IF;  
end;]]>
      </textSource>
    </function>
    <function name="cf_percent_reco_11_1formula" returnType="number">
      <textSource>
      <![CDATA[function CF_PERCENT_RECO_11_1Formula return Number is
begin
	IF :SUMNO_CASE_CLEARED_11_1 > 0 THEN 
  		RETURN((:SUMNO_RECOV_11_1 / :SUMNO_CASE_CLEARED_11_1) * 100); 
	ELSE 
		RETURN(NULL);
	END IF;  
end;]]>
      </textSource>
    </function>
    <function name="cf_percent_resp_11_1formula" returnType="number">
      <textSource>
      <![CDATA[function CF_PERCENT_RESP_11_1Formula return Number is
begin
	IF :SUMNO_CASE_RESP_11_1 > 0 THEN 
  		RETURN((:SUMNO_RESP_11_1 / :SUMNO_CASE_RESP_11_1) * 100); 
	ELSE 
		RETURN(NULL);
	END IF; 
end;]]>
      </textSource>
    </function>
    <function name="cf_avgavg_recov_time_12_1formu" returnType="number">
      <textSource>
      <![CDATA[function CF_AVGAVG_RECOV_TIME_12_1Formu return Number is
begin
  RETURN(:AVGAVG_RESP_TIME_12_1 + :AVGAVG_CLEAR_TIME_12_1);
end;]]>
      </textSource>
    </function>
    <function name="cf_percent_clr_12_1formula" returnType="number">
      <textSource>
      <![CDATA[function CF_PERCENT_CLR_12_1Formula return Number is
begin
	IF :SUMNO_CASE_CLEARED_12_1 > 0 THEN 
  		RETURN((:SUMNO_CLEARED_12_1 / :SUMNO_CASE_CLEARED_12_1) * 100); 
	ELSE 
		RETURN(NULL);
	END IF;  
end;]]>
      </textSource>
    </function>
    <function name="cf_percent_reco_12_1formula" returnType="number">
      <textSource>
      <![CDATA[function CF_PERCENT_RECO_12_1Formula return Number is
begin
	IF :SUMNO_CASE_CLEARED_12_1 > 0 THEN 
  		RETURN((:SUMNO_RECOV_12_1 / :SUMNO_CASE_CLEARED_12_1) * 100); 
	ELSE 
		RETURN(NULL);
	END IF;
end;]]>
      </textSource>
    </function>
    <function name="cf_percent_resp_12_1formula" returnType="number">
      <textSource>
      <![CDATA[function CF_PERCENT_RESP_12_1Formula return Number is
begin
	IF :SUMNO_CASE_RESP_12_1 > 0 THEN 
  		RETURN((:SUMNO_RESP_12_1 / :SUMNO_CASE_RESP_12_1) * 100); 
	ELSE 
		RETURN(NULL);
	END IF;
end;]]>
      </textSource>
    </function>
    <function name="cf_avgavg_recov_time_13_1formu" returnType="number">
      <textSource>
      <![CDATA[function CF_AVGAVG_RECOV_TIME_13_1Formu return Number is
begin
  RETURN(:AVGAVG_RESP_TIME_13_1 + :AVGAVG_CLEAR_TIME_13_1);
end;]]>
      </textSource>
    </function>
    <function name="cf_percent_clr_13_1formula" returnType="number">
      <textSource>
      <![CDATA[function CF_PERCENT_CLR_13_1Formula return Number is
begin
	IF :SUMNO_CASE_CLEARED_13_1 > 0 THEN 
  		RETURN((:SUMNO_CLEARED_13_1 / :SUMNO_CASE_CLEARED_13_1) * 100); 
	ELSE 
		RETURN(NULL);
	END IF;  
end;]]>
      </textSource>
    </function>
    <function name="cf_percent_reco_13_1formula" returnType="number">
      <textSource>
      <![CDATA[function CF_PERCENT_RECO_13_1Formula return Number is
begin
	IF :SUMNO_CASE_CLEARED_13_1 > 0 THEN 
  		RETURN((:SUMNO_RECOV_13_1 / :SUMNO_CASE_CLEARED_13_1) * 100); 
	ELSE 
		RETURN(NULL);
	END IF;  
end;]]>
      </textSource>
    </function>
    <function name="cf_percent_resp_13_1formula" returnType="number">
      <textSource>
      <![CDATA[function CF_PERCENT_RESP_13_1Formula return Number is
begin
	IF :SUMNO_CASE_RESP_13_1 > 0 THEN 
  		RETURN((:SUMNO_RESP_13_1 / :SUMNO_CASE_RESP_13_1) * 100); 
	ELSE 
		RETURN(NULL);
	END IF;  
end;]]>
      </textSource>
    </function>
    <function name="cf_avgavg_recov_time_14_1formu" returnType="number">
      <textSource>
      <![CDATA[function CF_AVGAVG_RECOV_TIME_14_1Formu return Number is
begin
  RETURN(:AVGAVG_RESP_TIME_14_1 + :AVGAVG_CLEAR_TIME_14_1);
end;]]>
      </textSource>
    </function>
    <function name="cf_percent_clr_14_1formula" returnType="number">
      <textSource>
      <![CDATA[function CF_PERCENT_CLR_14_1Formula return Number is
begin
	IF :SUMNO_CASE_CLEARED_14_1 > 0 THEN 
  		RETURN((:SUMNO_CLEARED_14_1 / :SUMNO_CASE_CLEARED_14_1) * 100); 
	ELSE 
		RETURN(NULL);
	END IF; 
end;]]>
      </textSource>
    </function>
    <function name="cf_percent_reco_14_1formula" returnType="number">
      <textSource>
      <![CDATA[function CF_PERCENT_RECO_14_1Formula return Number is
begin
	IF :SUMNO_CASE_CLEARED_14_1 > 0 THEN 
  		RETURN((:SUMNO_RECOV_14_1 / :SUMNO_CASE_CLEARED_14_1) * 100); 
	ELSE 
		RETURN(NULL);
	END IF;  
end;]]>
      </textSource>
    </function>
    <function name="cf_percent_resp_14_1formula" returnType="number">
      <textSource>
      <![CDATA[function CF_PERCENT_RESP_14_1Formula return Number is
begin
	IF :SUMNO_CASE_RESP_14_1 > 0 THEN 
  		RETURN((:SUMNO_RESP_14_1 / :SUMNO_CASE_RESP_14_1) * 100); 
	ELSE 
		RETURN(NULL);
	END IF;
end;]]>
      </textSource>
    </function>
    <function name="beforereport">
      <textSource>
      <![CDATA[function BeforeReport return boolean is
begin
  insert into stm_sp_performance_log(sp_report,type,message,startlog,endlog,userid) values ('SP_STM_EMAS_SUM_REPORT','Summary of Expressway Report','PARAMETERS: MONTH: '||:P_SELECTEDMONTH||', EWAY_NAME : '||:P_EWAY_NAME||', CLEARANCE : '||:P_CLEARANCE||', RESPONSE : '||:P_RESPONSE,LOCALTIMESTAMP, LOCALTIMESTAMP,:REQUESTOR);
  return (TRUE);
end;]]>
      </textSource>
    </function>
  </programUnits>
  <colorPalette>
    <color index="190" displayName="TextColor" value="#ff0000"/>
    <color index="191" displayName="TableHeading" value="#999999"/>
    <color index="192" displayName="TableCell" value="#eaeaea"/>
    <color index="193" displayName="Totals" value="#d6d6d6"/>
  </colorPalette>
  <reportPrivate defaultReportType="matrix" versionFlags2="0" templateName=""
  />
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


<style>
<!--table
	{mso-displayed-decimal-separator:"\.";
         mso-displayed-decimal-separator:"\:";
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

.section_total, .section_details, .common_weight, .number_format_percent{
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

.title_heading{
    mso-style-parent:style0;
    font-family:Arial, sans-serif;
    mso-font-charset:0;
    text-align:center;
    vertical-align:middle;
    mso-protection:unlocked visible;
    white-space:normal;
    font-weight:700;
}

.section_heading{
    mso-style-parent:style0;
    font-family:Arial, sans-serif;
    mso-font-charset:0;
    mso-protection:unlocked visible;
    white-space:normal;
    font-weight:700;
}


.section_heading{
    text-decoration: underline;
    text-align:left;
}

.section_details, .number_format_percent{
    background:#FFFFB3;
    mso-pattern:auto none;
}

.section_total{
    background:#64F5BB;
    mso-pattern:auto none;
}

.number_format_percent{
    mso-number-format:General;
}

.common_weight, .section_details{
    font-weight:700;
}

.title_heading{
    font-size:14.0pt;
}


-->
</style>

</head>

<body link=blue vlink=purple>

<!-- HEADER TITLE -->
<table x:str border=0 cellpadding=0 cellspacing=0 width=692 style='border-collapse:
 collapse;table-layout:auto;width:519pt'>

 <tr height=36 style='mso-height-source:userset;height:27.0pt'>
  <td height=36 width=64 style='height:27.0pt;width:48pt'></td>
  <td colspan=16 class=title_heading width=628 style='width:471pt'>SUMMARY OF EMAS REPORT FOR &nbsp;&nbsp;
    <rw:field id="header_date" src="P_selectedmonth"> &Field </rw:field> &nbsp;&nbsp;&nbsp;&nbsp;
    (ACTUAL PERFORMANCE)
  </td>
 </tr>
 <tr height=17 style='height:12.75pt'>
  <td height=17 colspan=8 style='height:12.75pt;mso-ignore:colspan'></td>
 </tr>
</table>

<!-- ACCIDENT STATISTIC -->
<table x:str border=0 cellpadding=0 cellspacing=0 width=692 style='border-collapse:collapse;table-layout:auto;width:519pt'>

     <tr height=17 style='height:12.75pt'>
        <td height=17 colspan=8 style='height:12.75pt;mso-ignore:colspan'></td>
     </tr>

     <tr height=36 style='mso-height-source:userset;height:27.0pt'>
        <td height=57 style='height:42.75pt'></td>
        <td colspan="4" class=noborder width=628 style='width:471pt'>1. ACCIDENT STATISTIC</td>
    </tr>


    <tr height=36 style='mso-height-source:userset;height:27.0pt'>
            <td height=17 style='height:12.75pt;mso-ignore:colspan'></td>
    </tr>


    <tr height=57 style='mso-height-source:userset;height:42.75pt'>
        <td height=57 style='height:42.75pt'></td>
        <td colspan="4" class=common_weight>DESCRIPTION</td>
        <rw:foreach id="g1_eway_name" src="G_EWAY_NAME">
                <td class=section_details><rw:field id="eway_name" src="EWAY_NAME"> &Field </rw:field></td>
        </rw:foreach>	
        <td class=common_weight>TOTAL</td>
                    
    </tr>

    <tr height=57 style='mso-height-source:userset;height:42.75pt'>
        <td height=57 style='height:42.75pt'></td>
        <td colspan="4" class=common_weight>A) MINOR</td>
        <rw:foreach id="g1_no_minor" src="G_EWAY_NAME">
                <td class=section_details x:num><rw:field id="no_minor" src="NO_MINOR"> &Field </rw:field></td>
        </rw:foreach>
        <td class=common_weight><rw:field id="cs_minor" src="CS_MINOR"> &Field </rw:field></td>    
    </tr>

    <tr height=57 style='mso-height-source:userset;height:42.75pt'>
        <td height=57 style='height:42.75pt'></td>
        <td colspan="4" class=common_weight>B) WITH INJURY</td>
        <rw:foreach id="g1_no_injury" src="G_EWAY_NAME">
                <td class=section_details x:num><rw:field id="no_injury" src="NO_INJURY"> &Field </rw:field></td>
        </rw:foreach>	
        <td class=common_weight><rw:field id="cs_injury" src="CS_INJURY"> &Field </rw:field></td>    
    </tr>

    <tr height=57 style='mso-height-source:userset;height:42.75pt'>
        <td height=57 style='height:42.75pt'></td>
        <td colspan="4" class=common_weight>C) FATAL</td>
        <rw:foreach id="g1_no_fatal" src="G_EWAY_NAME">
                <td class=section_details x:num><rw:field id="no_fatal" src="NO_FATAL"> &Field </rw:field></td>
        </rw:foreach>	
        <td class=common_weight><rw:field id="cs_fatal" src="CS_FATAL"> &Field </rw:field></td>  
    </tr>

    <tr height=57 style='mso-height-source:userset;height:42.75pt'>
        <td height=57 style='height:42.75pt'></td>
        <td colspan="4" class=common_weight>SUBTOTAL(A)</td>
        <rw:foreach id="g1_total" src="G_EWAY_NAME">
                <td class=section_details x:num><rw:field id="total" src="TOTAL"> &Field </rw:field></td>
        </rw:foreach>	
        <td class=common_weight><rw:field id="cs_total" src="CS_TOTAL"> &Field </rw:field></td>  
    </tr>



     <tr height=17 style='height:12.75pt'>
        <td height=17 colspan=8 style='height:12.75pt;mso-ignore:colspan'></td>
     </tr>

     <tr height=36 style='mso-height-source:userset;height:27.0pt'>
        <td height=57 style='height:42.75pt'></td>
        <td colspan="4" class=noborder width=628 style='width:471pt'>2. BREAKDOWN STATISTIC</td>
    </tr>


    <tr height=36 style='mso-height-source:userset;height:27.0pt'>
        <td height=17 style='height:12.75pt;mso-ignore:colspan'></td>
    </tr>


    <tr height=57 style='mso-height-source:userset;height:42.75pt'>
        <td height=57 style='height:42.75pt'></td>
        <td colspan="4" class=common_weight>DESCRIPTION</td>
        <rw:foreach id="g1_eway_name1" src="G_EWAY_NAME1">
                <td class=section_details><rw:field id="eway_name1" src="EWAY_NAME1"> &Field </rw:field></td>
        </rw:foreach>	
        <td class=common_weight>TOTAL</td>
    </tr>

    <tr height=57 style='mso-height-source:userset;height:42.75pt'>
        <td height=57 style='height:42.75pt'></td>
        <td colspan="4" class=common_weight>SUBTOTAL(B)</td>
        <rw:foreach id="g1_no_bd" src="G_EWAY_NAME1">
                <td class=section_details x:num><rw:field id="no_bd" src="NO_BD"> &Field </rw:field></td>
        </rw:foreach>	
        <td class=common_weight><rw:field id="cs_no_bd" src="CS_NO_DB"> &Field </rw:field></td>  
    </tr>



     <tr height=17 style='height:12.75pt'>
        <td height=17 colspan=8 style='height:12.75pt;mso-ignore:colspan'></td>
     </tr>

     <tr height=36 style='mso-height-source:userset;height:27.0pt'>
        <td height=57 style='height:42.75pt'></td>
        <td colspan="4" class=noborder width=628 style='width:471pt'>3. MISCELLANEOUS STATISTIC</td>
    </tr>


    <tr height=36 style='mso-height-source:userset;height:27.0pt'>
            <td height=17 style='height:12.75pt;mso-ignore:colspan'></td>
    </tr>


    <tr height=57 style='mso-height-source:userset;height:42.75pt'>
        <td height=57 style='height:42.75pt'></td>
        <td colspan="4" class=common_weight>DESCRIPTION</td>
        <rw:foreach id="g1_eway_name2" src="G_EWAY_NAME2">
                <td class=section_details><rw:field id="eway_name2" src="EWAY_NAME2"> &Field </rw:field></td>
        </rw:foreach>	
        <td class=common_weight>TOTAL</td>
    </tr>

    <tr height=57 style='mso-height-source:userset;height:42.75pt'>
        <td height=57 style='height:42.75pt'></td>
        <td colspan="4" class=common_weight>SUBTOTAL(C)</td>
        <rw:foreach id="g1_no_mis" src="G_EWAY_NAME2">
                <td class=section_details x:num><rw:field id="no_mis" src="NO_MIS"> &Field </rw:field></td>
        </rw:foreach>	
        <td class=common_weight><rw:field id="cs_no_mis" src="CS_NO_MIS"> &Field </rw:field></td>  
    </tr>


     <tr height=17 style='height:12.75pt'>
        <td height=17 colspan=8 style='height:12.75pt;mso-ignore:colspan'></td>
     </tr>

     <tr height=36 style='mso-height-source:userset;height:27.0pt'>
        <td height=57 style='height:42.75pt'></td>
        <td colspan="4" class=noborder width=628 style='width:471pt'>4. TOTAL INCIDENTS STATISTIC</td>
    </tr>


    <tr height=36 style='mso-height-source:userset;height:27.0pt'>
            <td height=17 style='height:12.75pt;mso-ignore:colspan'></td>
    </tr>


    <tr height=57 style='mso-height-source:userset;height:42.75pt'>
        <td height=57 style='height:42.75pt'></td>
        <td colspan="4" class=common_weight>DESCRIPTION</td>
        <rw:foreach id="g1_eway_name3" src="G_EWAY_NAME3">
                <td class=section_details><rw:field id="eway_name3" src="EWAY_NAME3"> &Field </rw:field></td>
        </rw:foreach>	
        <td class=common_weight>TOTAL</td>
    </tr>

    <tr height=57 style='mso-height-source:userset;height:42.75pt'>
        <td height=57 style='height:42.75pt'></td>
        <td colspan="4" class=common_weight>SUBTOTAL(A+B+C)</td>
        <rw:foreach id="g1_no_total" src="G_EWAY_NAME3">
                <td class=section_details x:num><rw:field id="no_total" src="NO_TOTAL"> &Field </rw:field></td>
        </rw:foreach>	
        <td class=common_weight><rw:field id="cs_g5_total" src="CS_G5_TOTAL"> &Field </rw:field></td>  
    </tr>



     <tr height=17 style='height:12.75pt'>
        <td height=17 colspan=8 style='height:12.75pt;mso-ignore:colspan'></td>
     </tr>

     <tr height=36 style='mso-height-source:userset;height:27.0pt'>
        <td height=57 style='height:42.75pt'></td>
        <td colspan="4" class=noborder width=628 style='width:471pt'>5. SOS UTILISATION</td>
    </tr>


    <tr height=36 style='mso-height-source:userset;height:27.0pt'>
            <td height=17 style='height:12.75pt;mso-ignore:colspan'></td>
    </tr>


    <tr height=57 style='mso-height-source:userset;height:42.75pt'>
        <td height=57 style='height:42.75pt'></td>
        <td colspan="4" class=common_weight>DESCRIPTION</td>
        <td class=common_weight>TOTAL</td>	
    </tr>

    <tr height=57 style='mso-height-source:userset;height:42.75pt'>
        <td height=57 style='height:42.75pt'></td>
        <td colspan="4" class=common_weight>NUMBER OF CASES USING SOS PHONES(D)</td>
        <td class=common_weight><rw:field id="cs_sos_case" src="CS_sos_case"> &Field </rw:field></td>  
    </tr>

    <tr height=57 style='mso-height-source:userset;height:42.75pt'>
        <td height=57 style='height:42.75pt'></td>
        <td colspan="4" class=common_weight>% OF TOTAL INCIDENTS[D/(A+B+C)]</td>
        <td class=common_weight><rw:field id="cs_sos_percent" src="CS_sos_percent"> &Field </rw:field>%</td>
    </tr>


     <tr height=17 style='height:12.75pt'>
        <td height=17 colspan=8 style='height:12.75pt;mso-ignore:colspan'></td>
     </tr>

     <tr height=36 style='mso-height-source:userset;height:27.0pt'>
        <td height=57 style='height:42.75pt'></td>
        <td colspan="4" class=noborder width=628 style='width:471pt'>6. DETAILS OF ACCIDENTS AND BREAKDOWN VEHICLES ACCORDING TO VEHICLE CLASSFICATION</td>
    </tr>


    <tr height=36 style='mso-height-source:userset;height:27.0pt'>
            <td height=17 style='height:12.75pt;mso-ignore:colspan'></td>
    </tr>


    <tr height=57 style='mso-height-source:userset;height:42.75pt'>
        <td height=57 style='height:42.75pt'></td>
        <td colspan="4" rowspan="2" class=common_weight>DESCRIPTION</td>
        <rw:foreach id="g1_eway_name5" src="G_EWAY_NAME5">
            <td rowspan="2" class=section_details><rw:field id="eway_name5" src="EWAY_NAME5"> &Field </rw:field></td>
        </rw:foreach>	
        <td colspan="2" class=common_weight>TOTAL</td>
    </tr>
    <tr height=57 style='mso-height-source:userset;height:42.75pt'>
        <td height=57 style='height:42.75pt'></td>
        <td class=common_weight>NO</td>
        <td class=common_weight>%</td>
    </tr>
    <tr height=57 style='mso-height-source:userset;height:42.75pt'>
        <td height=57 style='height:42.75pt'></td>
        <td colspan="4" class=common_weight>Motor Cycles</td>
        <rw:foreach id="g1_v0" src="G_EWAY_NAME5">
            <td class=section_details x:num><rw:field id="v0" src="V0"> &Field </rw:field></td>
        </rw:foreach>	
        <td class=common_weight><rw:field id="cs_v0" src="CS_V0"> &Field </rw:field></td>
        <td class=common_weight><rw:field id="cp_v0" src="CP_V0"> &Field </rw:field>%</td>
    </tr>
    <tr height=57 style='mso-height-source:userset;height:42.75pt'>
        <td height=57 style='height:42.75pt'></td>
        <td colspan="4" class=common_weight>Cars / Taxis</td>
        <rw:foreach id="g1_v1" src="G_EWAY_NAME5">
            <td class=section_details x:num><rw:field id="v1" src="V1"> &Field </rw:field></td>
        </rw:foreach>	
        <td class=common_weight><rw:field id="cs_v1" src="CS_V1"> &Field </rw:field></td>
        <td class=common_weight><rw:field id="cp_v1" src="CP_V1"> &Field </rw:field>%</td>
    </tr>
    <tr height=57 style='mso-height-source:userset;height:42.75pt'>
        <td height=57 style='height:42.75pt'></td>
        <td colspan="4" class=common_weight>Vans / Goods</td>
        <rw:foreach id="g1_v2" src="G_EWAY_NAME5">
            <td class=section_details x:num><rw:field id="v2" src="V2"> &Field </rw:field></td>
        </rw:foreach>	
        <td class=common_weight><rw:field id="cs_v2" src="CS_V2"> &Field </rw:field></td>
        <td class=common_weight><rw:field id="cp_v2" src="CP_V2"> &Field </rw:field>%</td>
    </tr>
    <tr height=57 style='mso-height-source:userset;height:42.75pt'>
        <td height=57 style='height:42.75pt'></td>
        <td colspan="4" class=common_weight>Pickups</td>
        <rw:foreach id="g1_v3" src="G_EWAY_NAME5">
            <td class=section_details x:num><rw:field id="v3" src="V3"> &Field </rw:field></td>
        </rw:foreach>	
        <td class=common_weight><rw:field id="cs_v3" src="CS_V3"> &Field </rw:field></td>
        <td class=common_weight><rw:field id="cp_v3" src="CP_V3"> &Field </rw:field>%</td>
    </tr>
    <tr height=57 style='mso-height-source:userset;height:42.75pt'>
        <td height=57 style='height:42.75pt'></td>
        <td colspan="4" class=common_weight>Heavy Trucks</td>
        <rw:foreach id="g1_v4" src="G_EWAY_NAME5">
            <td class=section_details x:num><rw:field id="v4" src="V4"> &Field </rw:field></td>
        </rw:foreach>	
        <td class=common_weight><rw:field id="cs_v4" src="CS_V4"> &Field </rw:field></td>
        <td class=common_weight><rw:field id="cp_v4" src="CP_V4"> &Field </rw:field>%</td>
    </tr>
    <tr height=57 style='mso-height-source:userset;height:42.75pt'>
        <td height=57 style='height:42.75pt'></td>
        <td colspan="4" class=common_weight>Buses</td>
        <rw:foreach id="g1_v5" src="G_EWAY_NAME5">
            <td class=section_details x:num><rw:field id="v5" src="V5"> &Field </rw:field></td>
        </rw:foreach>	
        <td class=common_weight><rw:field id="cs_v5" src="CS_V5"> &Field </rw:field></td>
        <td class=common_weight><rw:field id="cp_v5" src="CP_V5"> &Field </rw:field>%</td>
    </tr>
    <tr height=57 style='mso-height-source:userset;height:42.75pt'>
        <td height=57 style='height:42.75pt'></td>
        <td colspan="4" class=common_weight>Total</td>
        <rw:foreach id="g1_g7_total" src="G_EWAY_NAME5">
            <td class=section_details x:num><rw:field id="v_total" src="V_TOTAL"> &Field </rw:field></td>
        </rw:foreach>	
        <td class=common_weight><rw:field id="cs_g7_total" src="CS_G7_TOTAL"> &Field </rw:field></td>
        <td class=common_weight><rw:field id="cp_g7_total" src="CP_G7_TOTAL"> &Field </rw:field>%</td>
    </tr>
    


     <tr height=17 style='height:12.75pt'>
        <td height=17 colspan=8 style='height:12.75pt;mso-ignore:colspan'></td>
     </tr>

     <tr height=36 style='mso-height-source:userset;height:27.0pt'>
        <td height=57 style='height:42.75pt'></td>
        <td colspan="4" class=noborder width=628 style='width:471pt'>7. DETAILS OF ACCIDENTS / BREAKDOWN VEHICLES ACCORDING TO CAUSES</td>
    </tr>


    <tr height=36 style='mso-height-source:userset;height:27.0pt'>
            <td height=17 style='height:12.75pt;mso-ignore:colspan'></td>
    </tr>


    <tr height=57 style='mso-height-source:userset;height:42.75pt'>
        <td height=57 style='height:42.75pt'></td>
        <td colspan="4" rowspan="2" class=common_weight>CAUSES</td>
        <rw:foreach id="g1_eway_name6" src="G_EWAY_NAME6">
            <td rowspan="2" class=section_details><rw:field id="eway_name6" src="EWAY_NAME6"> &Field </rw:field></td>
        </rw:foreach>	
        <td colspan="2" class=common_weight>TOTAL</td>
    </tr>
    <tr height=57 style='mso-height-source:userset;height:42.75pt'>
        <td height=57 style='height:42.75pt'></td>
        <td class=common_weight>NO</td>
        <td class=common_weight>%</td>
    </tr>
    <tr height=57 style='mso-height-source:userset;height:42.75pt'>
        <td height=57 style='height:42.75pt'></td>
        <td colspan="4" rowspan="2" class=common_weight>M & E Fault</td>
        <rw:foreach id="g1_me" src="G_EWAY_NAME6">
            <td rowspan="2" class=section_details><rw:field id="me" src="ME"> &Field </rw:field></td>
        </rw:foreach>	
        <td class=common_weight><rw:field id="cs_me" src="CS_ME"> &Field </rw:field></td>
        <td class=common_weight><rw:field id="cp_me" src="CP_ME"> &Field </rw:field>%</td>
    </tr>
    <tr height=57 style='mso-height-source:userset;height:42.75pt'>
        <td height=57 style='height:42.75pt'></td>
        <td colspan="4" rowspan="2" class=common_weight>Flat Tyre</td>
        <rw:foreach id="g1_ft" src="G_EWAY_NAME5">
            <td rowspan="2" class=section_details><rw:field id="ft" src="FT"> &Field </rw:field></td>
        </rw:foreach>	
        <td class=common_weight><rw:field id="cs_ft" src="CS_FT"> &Field </rw:field></td>
        <td class=common_weight><rw:field id="cp_ft" src="CP_FT"> &Field </rw:field>%</td>
    </tr>
    <tr height=57 style='mso-height-source:userset;height:42.75pt'>
        <td height=57 style='height:42.75pt'></td>
        <td colspan="4" rowspan="2" class=common_weight>Out of Fuel</td>
        <rw:foreach id="g1_np" src="G_EWAY_NAME5">
            <td rowspan="2" class=section_details><rw:field id="np" src="NP"> &Field </rw:field></td>
        </rw:foreach>	
        <td class=common_weight><rw:field id="cs_np" src="CS_NP"> &Field </rw:field></td>
        <td class=common_weight><rw:field id="cp_np" src="CP_NP"> &Field </rw:field>%</td>
    </tr>
    <tr height=57 style='mso-height-source:userset;height:42.75pt'>
        <td height=57 style='height:42.75pt'></td>
        <td colspan="4" rowspan="2" class=common_weight>Accident</td>
        <rw:foreach id="g1_acc" src="G_EWAY_NAME5">
            <td rowspan="2" class=section_details><rw:field id="acc" src="ACC"> &Field </rw:field></td>
        </rw:foreach>	
        <td class=common_weight><rw:field id="cs_acc" src="CS_ACC"> &Field </rw:field></td>
        <td class=common_weight><rw:field id="cp_acc" src="CP_ACC"> &Field </rw:field>%</td>
    </tr>
    <tr height=57 style='mso-height-source:userset;height:42.75pt'>
        <td height=57 style='height:42.75pt'></td>
        <td colspan="4" rowspan="2" class=common_weight>Unattended</td>
        <rw:foreach id="g1_unatttend" src="G_EWAY_NAME5">
            <td rowspan="2" class=section_details><rw:field id="unatttend" src="UNATTEND"> &Field </rw:field></td>
        </rw:foreach>	
        <td class=common_weight><rw:field id="cs_unatttend" src="CS_UNATTEND"> &Field </rw:field></td>
        <td class=common_weight><rw:field id="cp_unatttend" src="CP_UNATTEND"> &Field </rw:field>%</td>
    </tr>
    <tr height=57 style='mso-height-source:userset;height:42.75pt'>
        <td height=57 style='height:42.75pt'></td>
        <td colspan="4" rowspan="2" class=common_weight>Others</td>
        <rw:foreach id="g1_oth" src="G_EWAY_NAME5">
            <td rowspan="2" class=section_details><rw:field id="oth" src="OTH"> &Field </rw:field></td>
        </rw:foreach>	
        <td class=common_weight><rw:field id="cs_oth" src="CS_OTH"> &Field </rw:field></td>
        <td class=common_weight><rw:field id="cp_oth" src="CP_OTH"> &Field </rw:field>%</td>
    </tr>
    <tr height=57 style='mso-height-source:userset;height:42.75pt'>
        <td height=57 style='height:42.75pt'></td>
        <td colspan="4" rowspan="2" class=common_weight>Total</td>
        <rw:foreach id="g1_g7_total" src="G_EWAY_NAME5">
            <td rowspan="2" class=section_details><rw:field id="g8_total" src="G8_TOTAL"> &Field </rw:field></td>
        </rw:foreach>	
        <td class=common_weight><rw:field id="cs_g8_total" src="CS_G8_TOTAL"> &Field </rw:field></td>
        <td class=common_weight><rw:field id="cp_g8_total" src="CP_G8_TOTAL"> &Field </rw:field>%</td>
    </tr>






     <tr height=17 style='height:12.75pt'>
        <td height=17 colspan=8 style='height:12.75pt;mso-ignore:colspan'></td>
     </tr>

     <tr height=36 style='mso-height-source:userset;height:27.0pt'>
        <td height=57 style='height:42.75pt'></td>
        <td colspan="4" class=noborder width=628 style='width:471pt'>PERFORMANCE STATISTIC</td>
    </tr>


    <tr height=36 style='mso-height-source:userset;height:27.0pt'>
            <td height=17 style='height:12.75pt;mso-ignore:colspan'></td>
    </tr>

    
    <tr height=17 style='height:12.75pt'>
        <td height=17 colspan=8 style='height:12.75pt;mso-ignore:colspan'></td>
     </tr>

     <tr height=36 style='mso-height-source:userset;height:27.0pt'>
        <td height=57 style='height:42.75pt'></td>
        <td colspan="4" class=noborder width=628 style='width:471pt'>Response threshold <rw:field id="p_response" src="P_RESPONSE"> &Field </rw:field> mins</td>
    </tr>
    
    <tr height=17 style='height:12.75pt'>
        <td height=17 colspan=8 style='height:12.75pt;mso-ignore:colspan'></td>
     </tr>

     <tr height=36 style='mso-height-source:userset;height:27.0pt'>
        <td height=57 style='height:42.75pt'></td>
        <td colspan="4" class=noborder width=628 style='width:471pt'>Response threshold <rw:field id="p_clearance" src="P_CLEARANCE"> &Field </rw:field> mins</td>
    </tr>

    <tr height=36 style='mso-height-source:userset;height:27.0pt'>
            <td height=17 style='height:12.75pt;mso-ignore:colspan'></td>
    </tr>


    
</table>

</body>
</html>

<!--
</rw:report> 
-->
