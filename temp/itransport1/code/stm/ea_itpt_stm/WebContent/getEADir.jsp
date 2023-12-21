<%
    String corr = request.getParameter("corr").toString();
    String  data ="";    
    data = "<select size=\"1\" name=\"SelDir\" id=\"SelDir\" onchange=\"showEqt(this.value)\">";
    if(corr=="Bukit Timah/Woodlands"){
    	data = data + "<option value=\"1\">Towards Woodlands</option>";
    	data = data + "<option value=\"2\">Towards CITY</option>";
    }
    else if(corr=="Keppel/Westcoast Higway"){
    	data = data + "<option value=\"1\">Towards Buona Vista</option>";
    	data = data + "<option value=\"2\">Towards CITY</option>";
    }
    data = data + "</select>";
    out.println(data);
 %>