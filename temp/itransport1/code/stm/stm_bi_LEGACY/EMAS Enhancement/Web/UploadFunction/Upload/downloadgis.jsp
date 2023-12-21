<%-- 
    Document    : DownloadGIS.jsp
    Created     : Feb 8, 2012, 10:46:05 AM
    Author      : Harvy Torres
    History     : 

    Date           User        Comments
    15/05/2012      HT         Modified the script.
--%>

<%@ include file="../../websession.jsp"%>

<%
   List accessLevelList = new ArrayList();
   
   accessLevelList.add(AccessLevelCode.ADMINISTRATOR.getKey());
   accessLevelList.add(AccessLevelCode.NORMAL_USER.getKey());
   
   if (!sessionUtil.checkAccessLevel(accessLevelList, true))
     return;
%>

<html>
    
    <head>
        <meta http-equiv="Content-Language" content="en-us">
        <meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
        <meta name="GENERATOR" content="Microsoft FrontPage 4.0">
        <meta name="ProgId" content="FrontPage.Editor.Document">
        <link type="text/css" href="css/jspPages.css" rel="Stylesheet"/>
        <title>Download GIS</title>
    </head>
    
    <%@ include file="../../webspecifics.jsp"%>
    
    <jsp:useBean id="jfile" scope="page" class="itpt.stm.CheckFileDir"></jsp:useBean>

    <body link="#2e4057" vlink="#2e4057" alink="#2e4057">
        <%
            String dwpath="";
            int TotFileInDir=0;
            String FileInDir[];
            String FileDate[];
            String predate1="",predate2="", predate3="";

            try{
                dwpath = "/usr/oracle/bi/j2ee/home/default-web-app/ISM/download/tm/gis/";
            }catch(Exception ex){
                dwpath = "C:\\oracle\\bi\\j2ee\\home\\default-web-app\\ISM\\download\\tm\\gis\\";
            }
            
            jfile.check_filedir(dwpath);
            TotFileInDir = jfile.getTotFileInDir();

            FileInDir = new String[TotFileInDir+2];
            FileDate = new String[TotFileInDir+2];

            FileInDir = jfile.getFileInDir();
            FileDate = jfile.getFileDate();

            for(int m=0; m<=TotFileInDir; m++){
                    if(FileInDir[m] != null){
                            if((FileInDir[m].equals("rc_msvy.dbf"))){
                                    predate1 = FileDate[m];
                            }
                            else if ((FileInDir[m].equals("island.dbf"))){
                                    predate2 = FileDate[m];
                            }
                            else if ((FileInDir[m].equals("rdctrln.dbf"))){
                                    predate3 = FileDate[m];
                            }
                    }
            }
        %>

    <div align="center">

        <div align="center" style="width: 1024px;">

        <br>

            <p>
                <b><font color="#000000" size="3" face="Arial">GIS Files Downloading</font></b>
            </p>


            <h3 style="font-size: 10pt; font-weight: bold"><a href="#">GIS - ISLAND Layer Files</a></h3>
            <div>
                <ul style="font-size: 10pt">
                    <li><a href="<%=STATweb%>GisDownload.jsp?Type=islanddbf" style="text-decoration: none">island.dbf file - <%=predate2%></a></li>
                    <li><a href="<%=STATweb%>GisDownload.jsp?Type=islandshp" style="text-decoration: none">island.shp file - <%=predate2%></a></li>
                    <li><a href="<%=STATweb%>GisDownload.jsp?Type=islandshx" style="text-decoration: none">island.shx file - <%=predate2%></a></li>
                </ul>
            </div>

            <h3 style="font-size: 10pt; font-weight: bold"><a href="#">GIS - Counting Station Layer Files</a></h3>
            <div>
                <ul style="font-size: 10pt">
                    <li><a href="<%=STATweb%>GisDownload.jsp?Type=islanddbf" style="text-decoration: none">rc_msvy.dbf file - <%=predate1%></a></li>
                    <li><a href="<%=STATweb%>GisDownload.jsp?Type=islandshp" style="text-decoration: none">rc_msvy.shp file - <%=predate1%></a></li>
                    <li><a href="<%=STATweb%>GisDownload.jsp?Type=islandshx" style="text-decoration: none">rc_msvy.shx file - <%=predate1%></a></li>
                </ul>
            </div>

            <h3 style="font-size: 10pt; font-weight: bold"><a href="#">GIS - Road Layer Files</a></h3>
            <div>
                <ul style="font-size: 10pt">
                    <li><a href="<%=STATweb%>GisDownload.jsp?Type=islanddbf" style="text-decoration: none">rdctrln.dbf file - <%=predate3%></a></li>
                    <li><a href="<%=STATweb%>GisDownload.jsp?Type=islandshp" style="text-decoration: none">rdctrln.shp file - <%=predate3%></a></li>
                    <li><a href="<%=STATweb%>GisDownload.jsp?Type=islandshx" style="text-decoration: none">rdctrln.shx file - <%=predate3%></a></li>
                </ul>
            </div>
                
        </div>
                
    </div>

    </body>
    
</html>
