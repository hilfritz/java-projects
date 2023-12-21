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
<report name="EA_Operator_Cmd_Log_IP" DTDVersion="9.0.2.0.10">
  <xmlSettings xmlTag="EA_OPERATOR_CMD_LOG_IP" xmlPrologType="text">
  <![CDATA[<?xml version="1.0" encoding="&Encoding"?>]]>
  </xmlSettings>
  
  <data>
    <userParameter name="time1" datatype="date" width="40"
     initialValue="11/08/2011 0000" inputMask="DD/MM/RRRR HH24MISS"
     defaultWidth="0" defaultHeight="0"/>
    <userParameter name="time2" datatype="date" width="40"
     initialValue="11/08/2011 2359" inputMask="DD/MM/RRRR HH24MISS"
     defaultWidth="0" defaultHeight="0"/>
    <dataSource name="Q_1">
      <select canParse="no">
      <![CDATA[SELECT all to_char(V_HIST_ACTIVATED_IP.ACTIVATED_DATE,'dd/mm/yyyy') c_date, 
to_char(V_HIST_ACTIVATED_IP.ACTIVATED_DATE,'HH24:MI') c_time,  
V_HIST_ACTIVATED_IP.IR_ID, V_HIST_ACTIVATED_IP.IP_ID,V_HIST_ACTIVATED_IP.CMD_ID, decode(V_HIST_ACTIVATED_IP.SYS_ID, 'EM','EMAS', 'KP', 'KPE', 'GL', 'GLIDE', 'EA', 'EMAS Arterial', SYS_ID) SYS_ID, V_HIST_ACTIVATED_IP.EQT_SITE_ID EQUIP_SITE_ID,
 V_HIST_ACTIVATED_IP.CMD_LIST, decode(substr(V_HIST_ACTIVATED_IP.CMD_STATUS,1,1),'O','Original','N','New','M','Modified',CMD_STATUS)||' '||decode(substr(V_HIST_ACTIVATED_IP.CMD_STATUS,2,1),'A','Accept','R','Reject','U','Uncontrollable','L','Link Down','D','Duplicate',CMD_STATUS) CMD_STATUS, 
decode(V_HIST_ACTIVATED_IP.ACK,'-1','NoValue','80','Accepted','81','Rejected','87','NoAction','88','Tagged','89','NoOpe','90','Invalid','99','Timeout', ACK) ACK,       
c.location_description as loc_desc    
FROM   
(
   SELECT t1.ir_id, t1.ip_id, t1.activated_date, t2.cmd_id, t2.sys_id,
          t2.eqt_ctrl_type, t2.eqt_site_id, t2.cmd_list, t2.cmd_status,
          t2.ack
     FROM hist_activated_ip t1, TABLE (t1.activated_ip) t2  
  where  upper(t2.sys_id) = 'EA'    and  
 t1.activated_date between :time1 and :time2 
) V_HIST_ACTIVATED_IP, eac_equipment c     
WHERE upper(V_HIST_ACTIVATED_IP.EQT_SITE_ID) = upper(c.eqpt_code(+))             
ORDER BY IR_ID, IP_ID, ACTIVATED_DATE ASC ]]>
      </select>
      <displayInfo x="2.16675" y="0.15625" width="0.69995" height="0.19995"/>
      <group name="G_date1">
        <displayInfo x="1.82178" y="0.82495" width="1.39001" height="2.99414"
        />
        <dataItem name="loc_desc" datatype="vchar2" columnOrder="24"
         width="80" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Loc Desc">
          <dataDescriptor expression="LOC_DESC"
           descriptiveExpression="LOC_DESC" order="11" width="80"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CMD_ID" oracleDatatype="number" columnOrder="23"
         width="22" defaultWidth="50000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Cmd Id">
          <dataDescriptor expression="CMD_ID" descriptiveExpression="CMD_ID"
           order="5" oracleDatatype="number" width="22" precision="3"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="IR_ID" oracleDatatype="number" columnOrder="18"
         width="22" defaultWidth="110000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Ir Id">
          <dataDescriptor expression="IR_ID" descriptiveExpression="IR_ID"
           order="3" oracleDatatype="number" width="22" precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="IP_ID" oracleDatatype="number" columnOrder="19"
         width="22" defaultWidth="40000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Ip Id">
          <dataDescriptor expression="IP_ID" descriptiveExpression="IP_ID"
           order="4" oracleDatatype="number" width="22" precision="2"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CMD_LIST" datatype="vchar2" columnOrder="20"
         width="2000" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Cmd List">
          <dataDescriptor expression="CMD_LIST"
           descriptiveExpression="CMD_LIST" order="8" width="2000"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CMD_STATUS" datatype="vchar2" columnOrder="21"
         width="23" defaultWidth="20000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Cmd Status">
          <dataDescriptor expression="CMD_STATUS"
           descriptiveExpression="CMD_STATUS" order="9" width="23"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="ACK" datatype="vchar2" columnOrder="22" width="40"
         defaultWidth="40000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Ack">
          <dataDescriptor expression="ACK" descriptiveExpression="ACK"
           order="10" width="40"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="c_date" datatype="vchar2" columnOrder="13"
         defaultWidth="80000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Date1">
          <xmlSettings xmlTag="DATE1"/>
          <dataDescriptor expression="C_DATE" descriptiveExpression="C_DATE"
           order="1" width="10"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="c_time" datatype="vchar2" columnOrder="14" width="5"
         defaultWidth="40000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Time1">
          <xmlSettings xmlTag="TIME1"/>
          <dataDescriptor expression="C_TIME" descriptiveExpression="C_TIME"
           order="2" width="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="SYS_ID" datatype="vchar2" columnOrder="15" width="13"
         defaultWidth="20000" defaultHeight="10000" columnFlags="0"
         defaultLabel="Sys Id" breakOrder="none">
          <dataDescriptor expression="SYS_ID" descriptiveExpression="SYS_ID"
           order="6" width="13"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="EQUIP_SITE_ID" datatype="vchar2" columnOrder="16"
         width="20" defaultWidth="100000" defaultHeight="10000"
         columnFlags="0" defaultLabel="Equip Site Id" breakOrder="none">
          <dataDescriptor expression="EQUIP_SITE_ID"
           descriptiveExpression="EQUIP_SITE_ID" order="7" width="20"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <formula name="CF_LOCATION" source="cf_locationformula"
         datatype="character" width="200" precision="10" defaultWidth="100000"
         defaultHeight="10000" columnFlags="16" defaultLabel="Cf Location"
         breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
      </group>
    </dataSource>
  </data>

  <programUnits>
    <function name="cf_locationformula" returnType="character">
      <textSource>
      <![CDATA[function CF_LOCATIONFormula return Char is
L_EQUIP_TYPE		VARCHAR2(3);		

L_TABLE_NAME		VARCHAR2(50);
L_LOC_DESC			VARCHAR2(100);

--TYPE CUR IS REF CURSOR RETURN GISDBO.GIS_VMS_ATTR.LOC_DESC%TYPE;
--GISDBO.GIS_VMS_ATTR%LOC_DESC;
--L_CUR CUR;
L_CONNID	EXEC_SQL.CONNTYPE;
L_CURSOR	EXEC_SQL.CURSTYPE;
L_RET			PLS_INTEGER;
begin
RETURN('');	
end;]]>
      </textSource>
    </function>
  </programUnits>
  <reportPrivate versionFlags2="0" templateName="rwbeige"/>
</report>
</rw:objects>
-->
  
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
        tr, col
                {mso-height-source:auto;}
        br
                {mso-data-placement:same-cell;}

        td{
            mso-rotate:0;
            mso-pattern:auto;
            mso-ignore:padding;
            mso-style-name:Normal;
            mso-number-format:General;
            mso-background-source:auto;
            mso-protection:unlocked visible;

            font-family:Arial, sans-serif;
            mso-font-charset:0;
            text-align:center;
            vertical-align:middle;

            padding-top:1px;
            padding-right:1px;
            padding-left:1px;
        }

        .cell_border{
            border-top:.5pt solid windowtext;
            border-right:.5pt solid windowtext;
            border-bottom:.5pt solid windowtext;
            border-left:.5pt solid windowtext;
            mso-style-id:0;
            font-weight:700;
        }

        .cell_title{
            white-space:normal;
            font-size:14.0pt;
            font-weight:700;
        }

        .cell_highlight_results{
            border-top:.5pt solid windowtext;
            border-right:.5pt solid windowtext;
            border-bottom:.5pt solid windowtext;
            border-left:.5pt solid windowtext;
            mso-style-id:0;
            background:#FFFFB3; /* Yellow color */
            mso-pattern:auto none;
        }


        .cell_number_format{
            mso-number-format:"0\.0 ";
        }

        .cell_weight_bold{
            font-weight:700;
        }

        .cell_blank{
            height:27.0pt;
            width:48pt;
        }
    -->
    </style>
    
</head>


<body link=blue vlink=purple>

<!-- HEADER TITLE -->
<table x:str border=0 cellpadding=0 cellspacing=0 width=692 style='border-collapse:
 collapse;table-layout:auto;width:519pt'>

 <tr>
  <td class="cell_blank"></td>
  <td colspan="10" class="cell_title">INFERENCE PLAN COMMAND LOG</td>
 </tr>
 
 <tr>
  <td class="cell_blank"></td>
 </tr>
 
  <tr>
  <td class="cell_blank"></td>
  <td colspan="3" rowspan="1" class="cell_weight_bold">Start Date / Time:&nbsp;<rw:field formatMask="DD/MM/RRRR HH24MI" id="TIME1" src="TIME1"> &Field </rw:field></td>
  <td colspan="4" rowspan="1" class="cell_weight_bold"></td>
  <td colspan="3" rowspan="1" class="cell_weight_bold">End Date / Time:&nbsp;<rw:field formatMask="DD/MM/RRRR HH24MI" id="TIME2" src="TIME2"> &Field </rw:field></td>
 </tr>
 
 <tr>
  <td class="cell_blank"></td>
 </tr>
 
 <tr>
  <td class="cell_blank"></td>
  <td colspan="1" rowspan="2" class="cell_border">Date / Time</td>
  <td colspan="1" rowspan="2" class="cell_border">IR_ID</td>
  <td colspan="1" rowspan="2" class="cell_border">IP_ID</td>
  <td colspan="1" rowspan="2" class="cell_border">Cmd_ID</td>
  <td colspan="6" rowspan="1" class="cell_border">Description</td>
 </tr>
 
 <tr>
  <td class="cell_blank"></td>
  <td colspan="1" class="cell_border">Sys_ID</td>
  <td colspan="1" class="cell_border">Equipment No.</td>
  <td colspan="1" class="cell_border">Location</td>
  <td colspan="1" class="cell_border">Message</td>
  <td colspan="1" class="cell_border">Cmd_Status</td>
  <td colspan="1" class="cell_border">ACK</td>
 </tr>
 
 <rw:foreach id="g1_foreach" src="G_date1">
    <tr>
        <td class="cell_blank"></td>
        <td colspan="1" class="cell_highlight_results"><rw:field id="c_date" src="c_date"> &Field </rw:field>&nbsp;<rw:field id="c_time" src="c_time"> &Field </rw:field></td>
        <td colspan="1" class="cell_highlight_results"><rw:field id="IR_ID" src="IR_ID"> &Field </rw:field></td>
        <td colspan="1" class="cell_highlight_results"><rw:field id="IP_ID" src="IP_ID"> &Field </rw:field></td>
        <td colspan="1" class="cell_highlight_results"><rw:field id="CMD_ID" src="CMD_ID"> &Field </rw:field></td>
        <td colspan="1" class="cell_highlight_results"><rw:field id="SYS_ID" src="SYS_ID"> &Field </rw:field></td>
        <td colspan="1" class="cell_highlight_results"><rw:field id="EQUIP_SITE_ID" src="EQUIP_SITE_ID"> &Field </rw:field></td>
        <td colspan="1" class="cell_highlight_results"><rw:field id="loc_desc" src="loc_desc"> &Field </rw:field></td>
        <td colspan="1" class="cell_highlight_results"><rw:field id="CMD_LIST" src="CMD_LIST"> &Field </rw:field></td>
        <td colspan="1" class="cell_highlight_results"><rw:field id="CMD_STATUS" src="CMD_STATUS"> &Field </rw:field></td>
        <td colspan="1" class="cell_highlight_results"><rw:field id="ACK" src="ACK"> &Field </rw:field></td> 
    </tr>   
 </rw:foreach>

</table>

</body>
</html>

<!--
</rw:report> 
-->
