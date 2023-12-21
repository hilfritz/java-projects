<%-- 
    Document    : EditPCU.jsp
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
        <title>Traffic Plan - Traffic Count Information - Link</title>
        <link type="text/css" href="../../css/jspPages.css" rel="Stylesheet"/>
    </head>
    
    <%@ include file="../../webspecifics.jsp"%>
  
    <jsp:useBean id="MYdboBean" scope="page" class="itpt.stm.DboBean"></jsp:useBean>

    <body>
        
        <div align="center">

            <div align="center" style="width: 700px; margin-top: 2%">
            
            <br><p><b><font color="#000000" size="3" face="Arial">Transport Planning - Edit PCU</font></b></p>
            <br><p><b><font color="#000000" size="2" face="Arial">Traffic Count Information - Link (mid-block) Report</font></b></p>

            <form name="EditPCUFrm" method="POST" action="SavePCU.jsp" target="_self">

            <table border="1" width="80%" cellspacing="0" cellpadding="0" style="border-style:1px ridge #2e4057">
                
                <tr>
                    <td width="10%" align="center" height="30" style="font-size: 10pt"><b><font color="#2e4057" face="Time New Roman">Class</font></b></td>
                    <td width="50%" align="center" height="30" style="font-size: 10pt"><b><font color="#2e4057" face="Time New Roman">Description</font></b></td>
                    <td width="20%" align="center" height="30" style="font-size: 10pt"><b><font color="#2e4057" face="Time New Roman">Current PCU</font></b></td>
                    <td width="20%" align="center" height="30" style="font-size: 10pt"><b><font color="#2e4057" face="Time New Roman">New PCU</font></b></td>
                </tr>

                    <%
                        int i=1;
                        int toggle=1;
                        String veh_class="";
                        String describ="";
                        String curr_rate="";
                        String textname="";
                        String str="";
                        String temp="";

                        MYdboBean.setSQLQuery("SELECT * FROM dbo.TP_PCU order by VEH_CLASS");	// prepare sql
                        try{
                                MYdboBean.makeConnection();												// connect
                                if(MYdboBean.checkStatement()){											// create stmt
                                        if(MYdboBean.RunQuery()){											// exe. query, get rs
                                                while(MYdboBean.getNextRec()){									// while get net rec
                                                        veh_class = MYdboBean.getStrColumn("VEH_CLASS");
                                                        describ = MYdboBean.getStrColumn("DESCRIPTION");
                                                        curr_rate = MYdboBean.getStrColumn("CURR_RATE");
                                                        if(curr_rate.substring(0,1).equals(".")){
                                                                temp = "0";
                                                                temp = temp.concat(curr_rate);
                                                                curr_rate = temp;
                                                        }
                                                        textname = "C";
                                                        str = "" + i;
                                                        textname = textname.concat(str);
                                                        textname = textname.concat("value");
                                                       
                                                        %>
                                                            <tr>
                                                                <td width="10%" align="center" height="30"><font color="#2e4057" size="2"><%=veh_class%></font></td>
                                                                <td width="50%" align="center" height="30"><font color="#2e4057" size="2"><%=describ%></font></td>
                                                                <td width="20%" align="center" height="30"><font color="#2e4057" size="2"><%=curr_rate%></font></td>
                                                                <td width="20%" height="30">
                                                                    <p align="center"><font color="#2e4057" size="2"><input type="text" name="<%=textname%>" size="10" value="<%=curr_rate%>"></font></p>
                                                                </td>
                                                            </tr>
                                                        <%
                                                     
                                                        i++;
                                                }// while
                                        }// if
                                }// if
                            }catch(Exception e){
                                MYdboBean.takeDown();
                                e.printStackTrace();
                            }
                            MYdboBean.takeDown();		
                    %>

                <p align="center">&nbsp;<input type="hidden" value="<%=i-1%>" name="totclass">
                    
            </table>
                    
            <p align="center"><input type="submit" value="Submit" id="jButton" style="font-size: 8pt" name="Btn"></p>
            
            </form>
                
            </div>
                
        </div>

    </body>

</html>
