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
<report name="EMAS_Histories_ELS_Log" DTDVersion="9.0.2.0.10">
  <xmlSettings xmlTag="EMAS_HISTORIES_ELS_LOG" xmlPrologType="text">
  <![CDATA[<?xml version="1.0" encoding="&Encoding"?>]]>
  </xmlSettings>
  
  <data>
    <userParameter name="P_event_type" datatype="character" precision="10"
     initialValue="14" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_sdate" datatype="date" precision="10"
     initialValue="01/12/2011 00:00" inputMask="dd/mm/yyyy hh24:mi"
     defaultWidth="0" defaultHeight="0"/>
    <userParameter name="P_edate" datatype="date" precision="10"
     initialValue="31/12/2011 00:00" inputMask="dd/mm/yyyy hh24:mi"
     defaultWidth="0" defaultHeight="0"/>
    <dataSource name="Q_1">
      <select canParse="no">
      <![CDATA[SELECT ALL IR_TYPE.TYPE_DESC TYPE_DESC,
HIST_IR.ELS_ID1||', '||HIST_IR.ELS_ID2 ELS_ID, HIST_IR.IR_ID, 
to_char(HIST_IR.START_TIME,'dd/mm/yyyy hh24:mi') start_time, 
to_char(HIST_IR.END_TIME,'dd/mm/yyyy hh24:mi') end_time,  
to_char(to_date('00:00','HH24:MI') + (HIST_IR.END_TIME - HIST_IR.START_TIME), 'HH24:MI') timestamp, 
(case when hist_ir.congt_start_time <= TO_DATE('1971','YYYY') or hist_ir.congt_end_time <= TO_DATE('1971','YYYY') 
then '00:00' else to_char(to_date('00:00','HH24:MI')+(hist_ir.congt_end_time - hist_ir.congt_start_time),'hh24:mi') end) cong_duration, 
decode(HIST_IR.ROAD_NAME,'TUN','CTE TUNNEL',HIST_IR.ROAD_NAME)  ROAD_NAME, 
decode(upper(substr(trim(IR_DIR.DIR_DESC),1,7)),'TOWARDS',
trim(substr(trim(IR_DIR.DIR_DESC),8)),trim(IR_DIR.DIR_DESC)) DIR_DESC,
HIST_IR.UP_POINT,  HIST_IR.Q_END_POINT, 
HIST_IR.DN_POINT, HIST_IR.TYPE,  HIST_IR.UP_LINK_ID, HIST_IR.DN_LINK_ID  

FROM HIST_IR , IR_DIR, IR_TYPE   

where HIST_IR.DIR=IR_DIR.DIR_ID 
and HIST_IR.road_name=IR_DIR.eway_name 
and IR_TYPE.TYPE_ID= HIST_IR.TYPE 
and HIST_IR.loc_type in (0,1)          


and  HIST_IR.START_TIME >= :p_sdate 
and HIST_IR.START_TIME <= :p_edate    
and HIST_IR.TYPE like (decode(:p_event_type,99,'%',:p_event_type)) 

order by HIST_IR.IR_ID, HIST_IR.START_TIME ]]>
      </select>
      <displayInfo x="3.28125" y="0.08325" width="0.69995" height="0.19995"/>
      <group name="G_TYPE">
        <displayInfo x="3.15503" y="0.68945" width="1.53247" height="2.65234"
        />
        <dataItem name="CONG_DURATION" datatype="vchar2" columnOrder="29"
         width="5" defaultWidth="50000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Cong Duration">
          <dataDescriptor expression="CONG_DURATION"
           descriptiveExpression="CONG_DURATION" order="7" width="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="timestamp" datatype="vchar2" columnOrder="28"
         width="5" defaultWidth="50000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Timestamp">
          <dataDescriptor expression="TIMESTAMP"
           descriptiveExpression="TIMESTAMP" order="6" width="5"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="TYPE" oracleDatatype="number" columnOrder="27"
         width="22" defaultWidth="40000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Type">
          <dataDescriptor expression="TYPE" descriptiveExpression="TYPE"
           order="13" oracleDatatype="number" width="22" precision="2"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="Q_END_POINT" oracleDatatype="number" columnOrder="26"
         width="22" defaultWidth="60000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Q End Point">
          <dataDescriptor expression="Q_END_POINT"
           descriptiveExpression="Q_END_POINT" order="11"
           oracleDatatype="number" width="22" scale="2" precision="4"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="ELS_ID" datatype="vchar2" columnOrder="24" width="82"
         defaultWidth="100000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Els Id">
          <dataDescriptor expression="ELS_ID" descriptiveExpression="ELS_ID"
           order="2" width="82"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="TYPE_DESC" datatype="vchar2" columnOrder="23"
         width="50" defaultWidth="90000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Decode Hist Ir Type 0 Acc 1 Ro">
          <xmlSettings xmlTag="DECODE_HIST_IR_TYPE_0_ACC_1_RO"/>
          <dataDescriptor expression="TYPE_DESC"
           descriptiveExpression="TYPE_DESC" order="1" width="50"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="start_time" datatype="vchar2" columnOrder="21"
         width="16" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="To Char Hist Ir Start Time Dd">
          <xmlSettings xmlTag="TO_CHAR_HIST_IR_START_TIME_DD_"/>
          <dataDescriptor expression="START_TIME"
           descriptiveExpression="START_TIME" order="4" width="16"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="end_time" datatype="vchar2" columnOrder="22"
         width="16" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="To Char Hist Ir End Time Dd Mm">
          <xmlSettings xmlTag="TO_CHAR_HIST_IR_END_TIME_DD_MM"/>
          <dataDescriptor expression="END_TIME"
           descriptiveExpression="END_TIME" order="5" width="16"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="DIR_DESC" datatype="vchar2" columnOrder="20"
         width="50" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Dir Desc">
          <dataDescriptor expression="DIR_DESC"
           descriptiveExpression="DIR_DESC" order="9" width="50"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="IR_ID" oracleDatatype="number" columnOrder="14"
         width="22" defaultWidth="110000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Ir Id">
          <dataDescriptor expression="IR_ID" descriptiveExpression="IR_ID"
           order="3" oracleDatatype="number" width="22" precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="ROAD_NAME" datatype="vchar2" columnOrder="15"
         width="50" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Road Name">
          <dataDescriptor expression="ROAD_NAME"
           descriptiveExpression="ROAD_NAME" order="8" width="50"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="UP_POINT" oracleDatatype="number" columnOrder="16"
         width="22" defaultWidth="60000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Up Point">
          <dataDescriptor expression="UP_POINT"
           descriptiveExpression="UP_POINT" order="10" oracleDatatype="number"
           width="22" scale="2" precision="4"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="DN_POINT" oracleDatatype="number" columnOrder="17"
         width="22" defaultWidth="60000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Dn Point">
          <dataDescriptor expression="DN_POINT"
           descriptiveExpression="DN_POINT" order="12" oracleDatatype="number"
           width="22" scale="2" precision="4"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="UP_LINK_ID" oracleDatatype="number" columnOrder="18"
         width="22" defaultWidth="110000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Up Link Id">
          <dataDescriptor expression="UP_LINK_ID"
           descriptiveExpression="UP_LINK_ID" order="14"
           oracleDatatype="number" width="22" precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="DN_LINK_ID" oracleDatatype="number" columnOrder="19"
         width="22" defaultWidth="110000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Dn Link Id">
          <dataDescriptor expression="DN_LINK_ID"
           descriptiveExpression="DN_LINK_ID" order="15"
           oracleDatatype="number" width="22" precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <formula name="CF_Q_Length" source="cf_q_lengthformula"
         datatype="number" width="20" precision="10" defaultWidth="120000"
         defaultHeight="10000" columnFlags="16" defaultLabel="Cf Q Length"
         breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
      </group>
    </dataSource>
  </data>
  
  <programUnits>
    <function name="cf_q_lengthformula" returnType="number">
      <textSource>
      <![CDATA[function CF_Q_LengthFormula return Number is 
QLEN FLOAT;

begin

	CASE 
	WHEN :TYPE=8 THEN 
		QLEN:=(ABS(:UP_POINT - :DN_POINT));
	ELSE 
			CASE  
			WHEN :Q_END_POINT=0 THEN 
				QLEN:=0;
			ELSE 
				QLEN:=(ABS(:Q_END_POINT - :DN_POINT));
			END CASE;
	END CASE;
	
	RETURN QLEN;
end;]]>
      </textSource>
    </function>
  </programUnits>
  <reportPrivate versionFlags2="0" minFontPoints="0" templateName="rwbeige"/>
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
        
.common, .highlight, .number_format, .weight_bold, .date_time_style, .time_style{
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

.date_time_style{
    font-weight:700;
    mso-number-format:"d\/m\/yyyy\ h\:mm";
}

.date_query{
    font-weight:700;
    mso-number-format:"d\/m\/yy\ h\:mm";
}

.time_style{
    font-weight:700;
    mso-number-format:"h\:mm:\ss";
}

.noborder, .date_query, .title_heading{
    mso-style-parent:style0;
    font-family:Arial, sans-serif;
    mso-font-charset:0;
    text-align:center;
    vertical-align:middle;
    mso-protection:unlocked visible;
    white-space:normal;
    font-weight:700;
}

.highlight, .weight_bold{
    background:#FFFFB3;
    mso-pattern:auto none;
}

.number_format{
    mso-number-format:"0\.0 ";
}

.weight_bold, .common{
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
    <td colspan=12 class=title_heading width=628 style='width:471pt'>EXPRESSWAY HISTORIES - IR LOG</td>
 </tr>
 <tr height=17 style='height:12.75pt'>
    <td height=17 colspan=8 style='height:12.75pt;mso-ignore:colspan'></td>
 </tr>
</table>

<table x:str border=0 cellpadding=0 cellspacing=0 width=692 style='border-collapse:
 collapse;table-layout:auto;width:519pt'>
 <tr height=17 style='height:12.75pt'>
    <td height=17 colspan=8 style='height:12.75pt;mso-ignore:colspan'></td>
 </tr>
 <tr height=36 style='mso-height-source:userset;height:27.0pt'>
    <td height=17 style='height:12.75pt;mso-ignore:colspan'></td>
    <td colspan=2 class=noborder width=628 style='width:471pt'>Start Date/Time:</td>
    <td colspan=2 class="date_query" width=628 style='width:471pt'><rw:field id="qStartDate" src="P_sdate"> &Field </rw:field></td>
    <td colspan=2 height=17 style='height:12.75pt;mso-ignore:colspan'></td>
    <td colspan=3 class=noborder width=628 style='width:471pt'>End Date/Time:</td>
    <td colspan=3 class="date_query" width=628 style='width:471pt'><rw:field id="qEndDate" src="P_edate"> &Field </rw:field></td>
 </tr>

</table>

<table x:str border=0 cellpadding=0 cellspacing=0 width=692 style='border-collapse:
 collapse;table-layout:auto;width:519pt'>
 
 <tr height=33 style='mso-height-source:userset;height:24.75pt'>
  <td height=33 style='height:24.75pt'></td>
  <td rowspan=2 class=weight_bold width=130 style='width:50pt'>IR ref No.</td>
  <td rowspan=2 class=weight_bold width=95 style='width:200pt'>Type of IR</td>
  <td rowspan=2 class=weight_bold width=95 style='width:100pt'>ELS_ID</td>
  <td rowspan=2 class=weight_bold width=100 style='width:86pt'>Starting Date/Time</td>
  <td rowspan=2 class=weight_bold width=100 style='border-right:.5pt solid black; width:452pt'>Ending Date/Time</td>
  <td rowspan=2 class=weight_bold width=100 style='border-right:.5pt solid black; width:452pt'>Expressway</td>
  <td rowspan=2 class=weight_bold width=100 style='border-right:.5pt solid black; width:452pt'>Direction</td>
  <td rowspan=2 class=weight_bold width=100 style='border-right:.5pt solid black; width:452pt'>Start Km</td>
  <td rowspan=2 class=weight_bold width=100 style='border-right:.5pt solid black; width:452pt'>End Km</td>
  <!--<td rowspan=2 class=weight_bold width=100 style='border-right:.5pt solid black; width:452pt'>Congestion</td>-->
  <td rowspan=2 class=weight_bold width=100 style='border-right:.5pt solid black; width:452pt'>Congestion Duration</td>
  <td rowspan=2 class=weight_bold width=100 style='border-right:.5pt solid black; width:452pt'>Max Queue</td>
 </tr>
 
  <tr height=36 style='mso-height-source:userset;height:27.0pt'>
    <td height=17 style='height:12.75pt;mso-ignore:colspan'></td>
  </tr>
 
    <rw:foreach id="g1_foreach" src="G_TYPE">

        <tr height=19 style='mso-height-source:userset;height:14.25pt'>
            <td height=19 style='height:14.25pt'></td>
            <td class=common><rw:field id="ir_id" src="IR_ID"> &Field </rw:field>&nbsp;</td>
            <td class=common><rw:field id="type_desc" src="TYPE_DESC"> &Field </rw:field>&nbsp;</td>
            <td class=common><rw:field id="els_id" src="ELS_ID"> &Field </rw:field>&nbsp;</td>
            <td class=date_time_style x:num><rw:field id="start_time" src="start_time"> &Field </rw:field></td>
            <td class=date_time_style x:num><rw:field id="end_time" src="end_time"> &Field </rw:field></td>
            <td class=common x:num><rw:field id="road_name" src="ROAD_NAME"> &Field </rw:field></td>
            <td class=common x:num><rw:field id="dir_desc" src="dir_desc"> &Field </rw:field></td>
            <td class=common x:num><rw:field id="up_point" src="UP_POINT"> &Field </rw:field></td>
            <td class=common x:num><rw:field id="dn_point" src="DN_POINT"> &Field </rw:field></td>
            <!--<td class=time_style x:num><rw:field id="duration" src="Q_END_POINT"> &Field </rw:field></td>-->
            <td class=common x:num><rw:field id="timestamp" src="timestamp"> &Field </rw:field></td>
            <td class=common x:num><rw:field id="CF_Q_Length" src="CF_Q_Length"> &Field </rw:field></td>
        </tr>
        
    </rw:foreach>
 
</table>

</body>

</html>

<!--
</rw:report> 
-->
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          