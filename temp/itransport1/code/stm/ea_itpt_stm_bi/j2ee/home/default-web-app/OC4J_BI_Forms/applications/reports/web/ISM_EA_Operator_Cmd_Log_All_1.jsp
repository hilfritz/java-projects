<%@ taglib uri="/WEB-INF/lib/reports_tld.jar" prefix="rw" %> 
<%@ page language="java" import="java.io.*" errorPage="/rwerror.jsp" session="false" %>
<%@ page contentType="application/vnd.ms-excel" %>

<rw:report id="report"> 
<rw:objects id="objects">
<?xml version="1.0" encoding="WINDOWS-1252" ?>
<report name="EA_Operator_Cmd_Log_All" DTDVersion="9.0.2.0.10">
  <xmlSettings xmlTag="EA_OPERATOR_CMD_LOG" xmlPrologType="text">
  <![CDATA[<?xml version="1.0" encoding="&Encoding"?>]]>
  </xmlSettings>
  <data>
    <userParameter name="time1" datatype="date" width="40"
     inputMask="DD/MM/RRRR HH24MISS" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="time2" datatype="date" width="40"
     inputMask="DD/MM/RRRR HH24MISS" defaultWidth="0" defaultHeight="0"/>
    <dataSource name="Q_1">
      <select canParse="no">
      <![CDATA[SELECT ALL TO_CHAR(V_ALL_CMD_LOG_EA.DATE_TIME, 'dd/mm/yyyy') c_date, 
TO_CHAR(V_ALL_CMD_LOG_EA.DATE_TIME, 'HH24:MI:SS') c_time, 
V_ALL_CMD_LOG_EA.DESCRIPTION, 
V_ALL_CMD_LOG_EA.IR_ID, 
V_ALL_CMD_LOG_EA.ELS_ID,
V_ALL_CMD_LOG_EA.LOG_TYPE, 
V_ALL_CMD_LOG_EA.IW_ID, 
V_ALL_CMD_LOG_EA.USER_PROF, 
V_ALL_CMD_LOG_EA.USER_ID
FROM  
(

 (SELECT distinct date_time, 0 as  els_id, 0 as  ir_id, 'EQP' as log_type, iw_id, user_prof, user_id,
                  equip_site_id|| DECODE (ctrl_type, NULL, NULL, ',' || ctrl_type)|| DECODE (para, NULL, NULL, ',' || para)  as description     
       FROM hist_eqp_cmd_log
       WHERE upper(sys_id) = 'EA'  
       and DATE_TIME BETWEEN :time1 AND :time2)
UNION

 (SELECT distinct date_time, els_id, ir_id, 'IR' as log_type, iw_id, user_prof, user_id, cmd_type || '-' || ir_id as description     
       FROM hist_ir_cmd_log   
       WHERE ir_loc_type = 3  
       and DATE_TIME BETWEEN :time1 AND :time2)
       
UNION

 (SELECT distinct  t1.date_time, 0 as  els_id, 0 as  ir_id, 'PP' as log_type, t1.iw_id, t1.user_prof, t1.user_id,
               t1.cmd_type
            || DECODE (t1.pp_id, NULL, NULL, ',' || t1.pp_id)
            || DECODE (t2.equip_site_id, NULL, NULL, ',' || t2.equip_site_id)
            || DECODE (t2.ctrl_type, NULL, NULL, ',' || t2.ctrl_type)
            || DECODE (t2.para, NULL, NULL, ',' || t2.para) as description     
       FROM dbo.hist_pp_cmd_log t1, TABLE (t1.pp_list) t2    
       WHERE upper(t2.sys_id) = 'EA' 
       and t1.DATE_TIME BETWEEN :time1 AND :time2)
       
    UNION
    
    (SELECT distinct date_time, 0 as  els_id, 0 as  ir_id, 'OPE' as log_type, iw_id, user_prof, user_id,
               cmd_type
            || DECODE (cmd_key, NULL, NULL, ',' || cmd_key)
            || DECODE (cmd_para, NULL, NULL, ',' || cmd_para)  as description     
       FROM hist_ope_cmd_log  
       where DATE_TIME BETWEEN :time1 AND :time2 )   

) V_ALL_CMD_LOG_EA   

ORDER BY V_ALL_CMD_LOG_EA.DATE_TIME ASC  ]]>
      </select>
      <displayInfo x="1.30212" y="1.10413" width="0.69995" height="0.21045"/>
      <group name="G_date1">
        <displayInfo x="0.98840" y="1.81458" width="1.32751" height="1.79785"
        />
        <dataItem name="ELS_ID" oracleDatatype="number" columnOrder="21"
         width="22" defaultWidth="20000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Els Id">
          <dataDescriptor expression="ELS_ID" descriptiveExpression="ELS_ID"
           order="5" width="22" scale="-127"/>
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
        <dataItem name="c_time" datatype="vchar2" columnOrder="14" width="8"
         defaultWidth="50000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Time1">
          <xmlSettings xmlTag="TIME1"/>
          <dataDescriptor expression="C_TIME" descriptiveExpression="C_TIME"
           order="2" width="8"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="IR_ID" oracleDatatype="number" columnOrder="15"
         width="22" defaultWidth="90000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Ir Id">
          <dataDescriptor expression="IR_ID" descriptiveExpression="IR_ID"
           order="4" oracleDatatype="number" width="22" scale="-127"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="LOG_TYPE" datatype="vchar2" columnOrder="16" width="3"
         defaultWidth="30000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Log Type">
          <dataDescriptor expression="LOG_TYPE"
           descriptiveExpression="LOG_TYPE" order="5" width="3"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="IW_ID" datatype="vchar2" columnOrder="17" width="3"
         defaultWidth="30000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Iw Id">
          <dataDescriptor expression="IW_ID" descriptiveExpression="IW_ID"
           order="6" width="3"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="USER_PROF" datatype="vchar2" columnOrder="18"
         defaultWidth="100000" defaultHeight="10000" columnFlags="1"
         defaultLabel="User Prof">
          <dataDescriptor expression="USER_PROF"
           descriptiveExpression="USER_PROF" order="7" width="10"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="USER_ID" datatype="vchar2" columnOrder="19"
         defaultWidth="100000" defaultHeight="10000" columnFlags="1"
         defaultLabel="User Id">
          <dataDescriptor expression="USER_ID" descriptiveExpression="USER_ID"
           order="8" width="10"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="DESCRIPTION" datatype="vchar2" columnOrder="20"
         width="784" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Description">
          <dataDescriptor expression="DESCRIPTION"
           descriptiveExpression="DESCRIPTION" order="3" width="784"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
    </dataSource>
  </data>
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
  <td colspan="9" class="cell_title">OPERATOR COMMAND LOG (ALL SELECTION)</td>
 </tr>
 
 <tr>
  <td class="cell_blank"></td>
 </tr>
 
  <tr>
  <td class="cell_blank"></td>
  <td colspan="3" rowspan="1" class="cell_weight_bold">Start Date / Time:&nbsp;<rw:field formatMask="DD/MM/RRRR HH24MI" id="TIME1" src="TIME1"> &Field </rw:field></td>
  <td colspan="1" rowspan="1" class="cell_weight_bold"></td>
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
        <td colspan="1" class="cell_highlight_results"><rw:field id="els_id" src="ELS_ID"> &Field </rw:field></td>
        <td colspan="1" class="cell_highlight_results"><rw:field id="LOG_TYPE" src="LOG_TYPE"> &Field </rw:field></td>
        <td colspan="1" class="cell_highlight_results"><rw:field id="IW_ID" src="IW_ID"> &Field </rw:field></td>
        <td colspan="1" class="cell_highlight_results"><rw:field id="USER_PROF" src="USER_PROF"> &Field </rw:field></td>
        <td colspan="1" class="cell_highlight_results"><rw:field id="USER_ID" src="USER_ID"> &Field </rw:field></td>
        <td colspan="1" class="cell_highlight_results"><rw:field id="DESCRIPTION" src="DESCRIPTION"> &Field </rw:field></td> 
    </tr>   
 </rw:foreach>

</table>

</body>

</html>

<!--
</rw:report> 
-->
