<%
    final MXSession mxsession = (MXSession)session.getValue("MXSession"); 
    final String password = mxsession.getPassword();
			
    String ip = request.getHeader("X-Forwarded-For");  
    if (ip == null || ip.length() == 0 || "unknown".equalsIgnoreCase(ip)) {  
        ip = request.getHeader("Proxy-Client-IP");  
    }  
    if (ip == null || ip.length() == 0 || "unknown".equalsIgnoreCase(ip)) {  
        ip = request.getHeader("WL-Proxy-Client-IP");  
    }  
    if (ip == null || ip.length() == 0 || "unknown".equalsIgnoreCase(ip)) {  
        ip = request.getHeader("HTTP_CLIENT_IP");  
    }  
    if (ip == null || ip.length() == 0 || "unknown".equalsIgnoreCase(ip)) {  
        ip = request.getHeader("HTTP_X_FORWARDED_FOR");  
    }  
    if (ip == null || ip.length() == 0 || "unknown".equalsIgnoreCase(ip)) {  
        ip = request.getRemoteAddr();  
    }  

    if (ip.startsWith("10.8.")) {
       ip = "118.189.117.171"; // production
    } else if ("192.168.10.10".equalsIgnoreCase(ip) || ip.startsWith("192.168.10")) {
       ip = "192.168.207.226"; // production
    } else if ("192.168.30.10".equalsIgnoreCase(ip) || ip.startsWith("192.168.30")) {
       ip = "192.168.30.226"; // development
    } else if ("10.180.8.70".equalsIgnoreCase(ip)) {
       ip = "mydummy";
    }
%>