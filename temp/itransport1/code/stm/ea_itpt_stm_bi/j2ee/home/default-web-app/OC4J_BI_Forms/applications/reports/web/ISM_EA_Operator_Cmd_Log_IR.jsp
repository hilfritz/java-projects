<%@ taglib uri="/WEB-INF/lib/reports_tld.jar" prefix="rw" %> 
<%@ page language="java" import="java.io.*" errorPage="/rwerror.jsp" session="false" %>
<%@ page contentType="application/vnd.ms-excel" %>

<rw:report id="report"> 
<rw:objects id="objects">
<?xml version="1.0" encoding="WINDOWS-1252" ?>
<report name="EA_Operator_Cmd_Log_IR" DTDVersion="9.0.2.0.10">
  <xmlSettings xmlTag="MODULE4" xmlPrologType="text">
  <![CDATA[<?xml version="1.0" encoding="&Encoding"?>]]>
  </xmlSettings>
  
  <data>
    <userParameter name="time1" datatype="date" width="40"
     initialValue="03/01/2012 0000" inputMask="DD/MM/RRRR HH24MISS"
     defaultWidth="0" defaultHeight="0"/>
    <userParameter name="time2" datatype="date" width="40"
     initialValue="06/01/2012 2359" inputMask="DD/MM/RRRR HH24MISS"
     defaultWidth="0" defaultHeight="0"/>
    <dataSource name="Q_1">
      <select>
      <![CDATA[SELECT ALL to_char(HIST_IR_CMD_LOG.DATE_TIME,'dd/mm/yyyy') c_date, to_char(HIST_IR_CMD_LOG.DATE_TIME,'HH24:MI:SS') c_time,
HIST_IR_CMD_LOG.USER_ID, HIST_IR_CMD_LOG.IW_ID, HIST_IR_CMD_LOG.USER_PROF, 
HIST_IR_CMD_LOG.CMD_TYPE||'-'||HIST_IR_CMD_LOG.IR_ID CMD_TYPE, HIST_IR_CMD_LOG.IR_ID, HIST_IR_CMD_LOG.ELS_ID, 
HIST_IR_CMD_LOG.IR_LOC_TYPE, HIST_IR_CMD_LOG.IP_ID, 'IR' LOG_TYPE
FROM HIST_IR_CMD_LOG 
WHERE DATE_TIME between :time1 and :time2
and IR_LOC_TYPE=3
ORDER BY DATE_TIME ASC]]>
      </select>
      <displayInfo x="1.40625" y="0.34375" width="0.69995" height="0.19995"/>
      <group name="G_date1">
        <displayInfo x="1.07690" y="1.17908" width="1.35876" height="2.13965"
        />
        <dataItem name="CMD_TYPE" datatype="vchar2" columnOrder="24"
         width="49" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Hist Ir Cmd Log Cmd Type Hist">
          <xmlSettings xmlTag="HIST_IR_CMD_LOG_CMD_TYPE_HIST_"/>
          <dataDescriptor
           expression="HIST_IR_CMD_LOG.CMD_TYPE || &apos;-&apos; || HIST_IR_CMD_LOG.IR_ID"
           descriptiveExpression="CMD_TYPE" order="6" width="49"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="LOG_TYPE" datatype="character"
         oracleDatatype="aFixedChar" columnOrder="22" width="2"
         defaultWidth="20000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Log Type">
          <dataDescriptor expression="&apos;IR&apos;"
           descriptiveExpression="LOG_TYPE" order="11"
           oracleDatatype="aFixedChar" width="2"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="c_date" datatype="vchar2" columnOrder="13"
         defaultWidth="80000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Date1">
          <xmlSettings xmlTag="DATE1"/>
          <dataDescriptor
           expression="to_char ( HIST_IR_CMD_LOG.DATE_TIME , &apos;dd/mm/yyyy&apos; )"
           descriptiveExpression="C_DATE" order="1" width="10"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="c_time" datatype="vchar2" columnOrder="14" width="8"
         defaultWidth="40000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Time1">
          <xmlSettings xmlTag="TIME1"/>
          <dataDescriptor
           expression="to_char ( HIST_IR_CMD_LOG.DATE_TIME , &apos;HH24:MI:SS&apos; )"
           descriptiveExpression="C_TIME" order="2" width="8"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="USER_ID" datatype="vchar2" columnOrder="15"
         defaultWidth="100000" defaultHeight="10000" columnFlags="1"
         defaultLabel="User Id">
          <dataDescriptor expression="HIST_IR_CMD_LOG.USER_ID"
           descriptiveExpression="USER_ID" order="3" width="10"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="IW_ID" datatype="vchar2" columnOrder="16" width="3"
         defaultWidth="30000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Iw Id">
          <dataDescriptor expression="HIST_IR_CMD_LOG.IW_ID"
           descriptiveExpression="IW_ID" order="4" width="3"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="USER_PROF" datatype="vchar2" columnOrder="17"
         defaultWidth="100000" defaultHeight="10000" columnFlags="1"
         defaultLabel="User Prof">
          <dataDescriptor expression="HIST_IR_CMD_LOG.USER_PROF"
           descriptiveExpression="USER_PROF" order="5" width="10"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="IR_ID" oracleDatatype="number" columnOrder="18"
         width="22" defaultWidth="110000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Ir Id">
          <dataDescriptor expression="HIST_IR_CMD_LOG.IR_ID"
           descriptiveExpression="IR_ID" order="7" oracleDatatype="number"
           width="22" precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="ELS_ID" oracleDatatype="number" columnOrder="19"
         width="22" defaultWidth="110000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Els Id">
          <dataDescriptor expression="HIST_IR_CMD_LOG.ELS_ID"
           descriptiveExpression="ELS_ID" order="8" oracleDatatype="number"
           width="22" precision="9"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="IR_LOC_TYPE" oracleDatatype="number" columnOrder="20"
         width="22" defaultWidth="30000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Ir Loc Type">
          <dataDescriptor expression="HIST_IR_CMD_LOG.IR_LOC_TYPE"
           descriptiveExpression="IR_LOC_TYPE" order="9"
           oracleDatatype="number" width="22" precision="1"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <formula name="CF_IR_TYPE" source="cf_ir_typeformula"
         datatype="character" width="20" precision="10" defaultWidth="100000"
         defaultHeight="10000" columnFlags="16" defaultLabel="Cf Ir Type"
         breakOrder="none">
          <displayInfo x="0.00000" y="0.00000" width="0.00000"
           height="0.00000"/>
        </formula>
        <dataItem name="IP_ID" oracleDatatype="number" columnOrder="21"
         width="22" defaultWidth="40000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Ip Id">
          <dataDescriptor expression="HIST_IR_CMD_LOG.IP_ID"
           descriptiveExpression="IP_ID" order="10" oracleDatatype="number"
           width="22" precision="2"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
    </dataSource>
  </data>
 
  <programUnits>
    <function name="cf_ir_typeformula" returnType="character">
      <textSource>
      <![CDATA[function CF_IR_TYPEFormula return Char is
l_type_desc	varchar2(20);
begin
  select TYPE_DESC 
  into l_type_desc
  from IR_TYPE
  where type_id = (select type from hist_ir where ir_id = :IR_ID);
 
 return (l_type_desc);
  
exception
	when NO_DATA_FOUND then
		return ('NULL');
	when OTHERS then
		return ('ERROR');	
  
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
  <td colspan="9" class="cell_title">INCIDENT RECORD AND COMMAND</td>
 </tr>
 
 <tr>
  <td class="cell_blank"></td>
 </tr>
 
  <tr>
  <td class="cell_blank"></td>
  <td colspan="3" rowspan="1" class="cell_weight_bold">Start Date / Time:&nbsp;<rw:field formatMask="DD/MM/RRRR HH24MI" id="TIME1" src="TIME1"> &Field </rw:field></td>
  <td colspan="3" rowspan="1" class="cell_weight_bold"></td>
  <td colspan="3" rowspan="1" class="cell_weight_bold">End Date / Time:&nbsp;<rw:field formatMask="DD/MM/RRRR HH24MI" id="TIME2" src="TIME2"> &Field </rw:field></td>
 </tr>
 
 <tr>
  <td class="cell_blank"></td>
 </tr>
 
 <tr>
  <td class="cell_blank"></td>
  <td colspan="1" rowspan="1" class="cell_border">Date</td>
  <td colspan="1" rowspan="1" class="cell_border">Time</td>
  <td colspan="1" rowspan="1" class="cell_border">IR Ref No.</td>
  <td colspan="1" rowspan="1" class="cell_border">ELS_ID</td>
  <td colspan="1" rowspan="1" class="cell_border">Type</td>
  <td colspan="1" rowspan="1" class="cell_border">Origin</td>
  <td colspan="1" rowspan="1" class="cell_border">Profile</td>
  <td colspan="1" rowspan="1" class="cell_border">Name of User</td>
  <td colspan="1" rowspan="1" class="cell_border">Description</td>
 </tr>

 
 <rw:foreach id="g1_foreach" src="G_date1">
    <tr>
        <td class="cell_blank"></td>
        <td colspan="1" class="cell_highlight_results"><rw:field id="c_date" src="c_date"> &Field </rw:field></td>
        <td colspan="1" class="cell_highlight_results"><rw:field id="c_time" src="c_time"> &Field </rw:field></td>
        <td colspan="1" class="cell_highlight_results"><rw:field id="IR_ID" src="IR_ID"> &Field </rw:field></td>
        <td colspan="1" class="cell_highlight_results"><rw:field id="ELS_ID" src="ELS_ID"> &Field </rw:field></td>
        <td colspan="1" class="cell_highlight_results"><rw:field id="CF_IR_TYPE" src="CF_IR_TYPE"> &Field </rw:field></td>
        <td colspan="1" class="cell_highlight_results"><rw:field id="IW_ID" src="IW_ID"> &Field </rw:field></td>
        <td colspan="1" class="cell_highlight_results"><rw:field id="USER_PROF" src="USER_PROF"> &Field </rw:field></td>
        <td colspan="1" class="cell_highlight_results"><rw:field id="USER_ID" src="USER_ID"> &Field </rw:field></td>
        <td colspan="1" class="cell_highlight_results"><rw:field id="CMD_TYPE" src="CMD_TYPE"> &Field </rw:field></td> 
    </tr>   
 </rw:foreach>

</table>

</body>

</html>

<!--
</rw:report> 
-->
