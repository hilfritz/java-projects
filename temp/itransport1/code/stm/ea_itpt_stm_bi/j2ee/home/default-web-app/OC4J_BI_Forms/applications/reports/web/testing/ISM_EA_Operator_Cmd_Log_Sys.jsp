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
<report name="EA_Operator_Cmd_Log_Sys" DTDVersion="9.0.2.0.10">
  <xmlSettings xmlTag="EMAS2152_ZCHA" xmlPrologType="text">
  <![CDATA[<?xml version="1.0" encoding="&Encoding"?>]]>
  </xmlSettings>
  
  <data>
    <userParameter name="time1" datatype="date" width="40"
     inputMask="DD/MM/RRRR HH24MISS" defaultWidth="0" defaultHeight="0"/>
    <userParameter name="time2" datatype="date" width="40"
     inputMask="DD/MM/RRRR HH24MISS" defaultWidth="0" defaultHeight="0"/>
    <dataSource name="Q_1">
      <select>
      <![CDATA[SELECT ALL to_char(HIST_OPE_CMD_LOG.DATE_TIME,'dd/mm/yyyy') c_date, to_char(HIST_OPE_CMD_LOG.DATE_TIME,'HH24:MI:SS') c_time, HIST_OPE_CMD_LOG.IW_ID, 
HIST_OPE_CMD_LOG.USER_ID, HIST_OPE_CMD_LOG.USER_PROF, HIST_OPE_CMD_LOG.CMD_TYPE, 
HIST_OPE_CMD_LOG.CMD_KEY||','||HIST_OPE_CMD_LOG.CMD_PARA CMD_DTL, 'SA' LOG_TYPE 
FROM HIST_OPE_CMD_LOG 
WHERE date_time BETWEEN :time1 AND :time2
AND user_id = 'SU']]>
      </select>
      <displayInfo x="1.25134" y="0.74951" width="0.69995" height="0.24121"/>
      <group name="G_date1">
        <displayInfo x="0.96362" y="1.59375" width="1.27551" height="1.79785"
        />
        <dataItem name="CMD_DTL" datatype="vchar2" columnOrder="20"
         width="371" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Cmd Dtl">
          <dataDescriptor
           expression="HIST_OPE_CMD_LOG.CMD_KEY || &apos;,&apos; || HIST_OPE_CMD_LOG.CMD_PARA"
           descriptiveExpression="CMD_DTL" order="7" width="371"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="LOG_TYPE" datatype="character"
         oracleDatatype="aFixedChar" columnOrder="19" width="2"
         defaultWidth="20000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Log Type">
          <dataDescriptor expression="&apos;SA&apos;"
           descriptiveExpression="LOG_TYPE" order="8"
           oracleDatatype="aFixedChar" width="2"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="c_date" datatype="vchar2" columnOrder="13"
         defaultWidth="80000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Date1">
          <xmlSettings xmlTag="DATE1"/>
          <dataDescriptor
           expression="to_char ( HIST_OPE_CMD_LOG.DATE_TIME , &apos;dd/mm/yyyy&apos; )"
           descriptiveExpression="C_DATE" order="1" width="10"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="c_time" datatype="vchar2" columnOrder="14" width="8"
         defaultWidth="40000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Time1">
          <xmlSettings xmlTag="TIME1"/>
          <dataDescriptor
           expression="to_char ( HIST_OPE_CMD_LOG.DATE_TIME , &apos;HH24:MI:SS&apos; )"
           descriptiveExpression="C_TIME" order="2" width="8"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="IW_ID" datatype="vchar2" columnOrder="15" width="3"
         defaultWidth="30000" defaultHeight="10000" columnFlags="1"
         defaultLabel="Iw Id">
          <dataDescriptor expression="HIST_OPE_CMD_LOG.IW_ID"
           descriptiveExpression="IW_ID" order="3" width="3"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="USER_ID" datatype="vchar2" columnOrder="16"
         defaultWidth="100000" defaultHeight="10000" columnFlags="1"
         defaultLabel="User Id">
          <dataDescriptor expression="HIST_OPE_CMD_LOG.USER_ID"
           descriptiveExpression="USER_ID" order="4" width="10"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="USER_PROF" datatype="vchar2" columnOrder="17"
         defaultWidth="100000" defaultHeight="10000" columnFlags="1"
         defaultLabel="User Prof">
          <dataDescriptor expression="HIST_OPE_CMD_LOG.USER_PROF"
           descriptiveExpression="USER_PROF" order="5" width="10"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
        <dataItem name="CMD_TYPE" datatype="vchar2" columnOrder="18"
         width="15" defaultWidth="100000" defaultHeight="10000"
         columnFlags="1" defaultLabel="Cmd Type">
          <dataDescriptor expression="HIST_OPE_CMD_LOG.CMD_TYPE"
           descriptiveExpression="CMD_TYPE" order="6" width="15"/>
          <dataItemPrivate adtName="" schemaName=""/>
        </dataItem>
      </group>
    </dataSource>
  </data>
  
  <reportPrivate versionFlags2="0" templateName="rwbeige"/>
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
  <td colspan="7" class="cell_title">SYSTEM ADMINISTRATOR COMMAND</td>
 </tr>
 
 <tr>
  <td class="cell_blank"></td>
 </tr>
 
  <tr>
  <td class="cell_blank"></td>
  <td colspan="3" rowspan="1" class="cell_weight_bold">Start Date / Time:&nbsp;<rw:field formatMask="DD/MM/RRRR HH24MI" id="TIME1" src="TIME1"> &Field </rw:field></td>
  <td colspan="1" rowspan="1" class="cell_weight_bold"></td>
  <td colspan="3" rowspan="2" class="cell_weight_bold">End Date / Time:&nbsp;<rw:field formatMask="DD/MM/RRRR HH24MI" id="TIME2" src="TIME2"> &Field </rw:field></td>
 </tr>
 
 <tr>
  <td class="cell_blank"></td>
 </tr>
 
 <tr>
  <td class="cell_blank"></td>
  <td colspan="1" class="cell_border">Date</td>
  <td colspan="1" class="cell_border">Time</td>
  <td colspan="1" class="cell_border">Origin</td>
  <td colspan="1" class="cell_border">Profile</td>
  <td colspan="1" class="cell_border">Name of User</td>
  <td colspan="1" class="cell_border">Action</td>
  <td colspan="1" class="cell_border">Action Details</td>
 </tr>
 
 <rw:foreach id="g1_foreach" src="G_date1">
    <tr>
        <td class="cell_blank"></td>
        <td colspan="1" class="cell_highlight_results"><rw:field id="c_date" src="c_date"> &Field </rw:field></td>
        <td colspan="1" class="cell_highlight_results"><rw:field id="c_time" src="c_time"> &Field </rw:field></td>
        <td colspan="1" class="cell_highlight_results"><rw:field id="IW_ID" src="IW_ID"> &Field </rw:field></td>
        <td colspan="1" class="cell_highlight_results"><rw:field id="USER_PROF" src="USER_PROF"> &Field </rw:field></td>
        <td colspan="1" class="cell_highlight_results"><rw:field id="USER_ID" src="USER_ID"> &Field </rw:field></td>
        <td colspan="1" class="cell_highlight_results"><rw:field id="CMD_TYPE" src="CMD_TYPE"> &Field </rw:field></td>
        <td colspan="1" class="cell_highlight_results"><rw:field id="CMD_DTL" src="CMD_DTL"> &Field </rw:field></td>
    </tr>   
 </rw:foreach>

</table>

</body>
</html>

<!--
</rw:report> 
-->
