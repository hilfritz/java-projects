
<%@ include file="../../websession.jsp"%>

<html>
    <head>
    <meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
    <meta name="GENERATOR" content="Microsoft FrontPage 4.0">
    <meta name="ProgId" content="FrontPage.Editor.Document">

    <script language="JavaScript" src="DateSelect.js"></script>
    <script language="JavaScript" src="DateCfg.js"></script>
    <%@ include file = "../../webspecifics2.jsp"%>

    </head>

    <jsp:useBean id="MYdboBean" scope="page" class="itpt.stm.DboBean"></jsp:useBean>
    <%
            String userName = (sessionUtil.getUser() != null && sessionUtil.getUser().getUsername() != null) ? sessionUtil.getUser().getUsername() : "";
            String SelZone = request.getParameter("SelZone");
            String[] selosidArray = request.getParameterValues("selosid");

            String selmpsh = request.getParameter("selmpsh");
            String selmpsm = request.getParameter("selmpsm");
            String selmpeh = request.getParameter("selmpeh");
            String selmpem = request.getParameter("selmpem");  
            String selopsh = request.getParameter("selopsh");
            String selopsm = request.getParameter("selopsm");
            String selopeh = request.getParameter("selopeh");
            String selopem = request.getParameter("selopem");
            String selepsh = request.getParameter("selepsh");
            String selepsm = request.getParameter("selepsm");
            String selepeh = request.getParameter("selepeh");
            String selepem = request.getParameter("selepem");
            String selzone1 = request.getParameter("selzone1");
            String selzone2 = request.getParameter("selzone2");
            String selzone3 = request.getParameter("selzone3");
            String selzone4 = request.getParameter("selzone4");
            String selzone5 = request.getParameter("selzone5");

            String stm = "";
            String sql=""; 

            if (selosidArray != null && selosidArray.length > 0)
            {
                    try{
                            MYdboBean.makeConnection();
                    }
                    catch(Exception e){
                            MYdboBean.takeDown();
                            e.printStackTrace();		
                    }
                    try{
                            sql = "DELETE FROM TMZONE_LIST WHERE USER_NAME='"+userName+"' AND SEGMENT="+SelZone;
                            MYdboBean.setSQLQuery(sql);				
                            if(MYdboBean.checkStatement()){											
                                    if(MYdboBean.RunUpdate()){											
                                            stm = "D";
                                    }
                            }
                    }
                    catch(Exception e){
                            MYdboBean.takeDown();
                            e.printStackTrace();	

                    }
                    try{
                            for(int i =0; i < selosidArray.length; i++)
                            {
                            String selosid = selosidArray[i];
                            String id = "";
                            String desc = "";

                            if (selosid!=null){
                                    int mIndex = selosid.indexOf("|");
                                    id = selosid.substring(0,mIndex).trim();
                                    desc = selosid.substring(mIndex+1,selosid.length()).trim();}
                            else{id="";desc="";}

                            //StringTokenizer st = new StringTokenizer(selosid, "|");
                            //String id = st.next();
                            //String desc = st.next();

                                    sql = "INSERT INTO TMZONE_LIST (ZONE,OSTN_ID,OSTN_LOC,SEGMENT,USER_NAME) values (null, "+id+", '"+desc+"', '"+SelZone+"', '"+userName+"')";
                                    MYdboBean.setSQLQuery(sql);				
                                    if(MYdboBean.checkStatement()){		
                                            if(MYdboBean.RunUpdate()){		
                                                    stm="I";
                                            }
                                    }
                                    if (stm.equals("I"))
                                    {
                                            String src="config";
                                            String redstr= TrafficManagementDir;
                                            redstr=redstr.concat("TM504_TrfResZoneMain.jsp"+ paramStr+"&src=");
                                            redstr=redstr.concat(src);
                                            redstr=redstr.concat("&mpsh=");
                                            redstr=redstr.concat(selmpsh);
                                            redstr=redstr.concat("&mpsm=");
                                            redstr=redstr.concat(selmpsm);
                                            redstr=redstr.concat("&mpeh=");
                                            redstr=redstr.concat(selmpeh);
                                            redstr=redstr.concat("&mpem=");
                                            redstr=redstr.concat(selmpem);
                                            redstr=redstr.concat("&opsh=");
                                            redstr=redstr.concat(selopsh);
                                            redstr=redstr.concat("&opsm=");
                                            redstr=redstr.concat(selopsm);
                                            redstr=redstr.concat("&opeh=");
                                            redstr=redstr.concat(selopeh);
                                            redstr=redstr.concat("&opem=");
                                            redstr=redstr.concat(selopem);
                                            redstr=redstr.concat("&epsh=");
                                            redstr=redstr.concat(selepsh);
                                            redstr=redstr.concat("&epsm=");
                                            redstr=redstr.concat(selepsm);
                                            redstr=redstr.concat("&epeh=");
                                            redstr=redstr.concat(selepeh);
                                            redstr=redstr.concat("&epem=");
                                            redstr=redstr.concat(selepem);
                                            redstr=redstr.concat("&name1=");
                                            redstr=redstr.concat(selzone1);	
                                            redstr=redstr.concat("&name2=");
                                            redstr=redstr.concat(selzone2);	
                                            redstr=redstr.concat("&name3=");
                                            redstr=redstr.concat(selzone3);	
                                            redstr=redstr.concat("&name4=");
                                            redstr=redstr.concat(selzone4);	
                                            redstr=redstr.concat("&name5=");
                                            redstr=redstr.concat(selzone5);

                                            %>
                                                <script>document.location = "<%=redstr%>";</script>
                                            <%
                                    }
                            }

                    }catch(Exception e){
                        MYdboBean.takeDown();
                        e.printStackTrace();
                    }
                    MYdboBean.takeDown();
            }
    %>

</html>