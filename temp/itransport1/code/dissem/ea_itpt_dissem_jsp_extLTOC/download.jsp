<%@ page trimDirectiveWhitespaces="true"%>
<%@ page import="java.io.*"%>
<%@ page import="java.net.*"%>
<%!
	private boolean isAccessibleFile(String accessingFilename){
		if(accessingFilename.equalsIgnoreCase("ptz_1.txt")){
			return true;
		}
		if(accessingFilename.equalsIgnoreCase("ir_dir.csv")){
			return true;
		}
		if(accessingFilename.equalsIgnoreCase("location_detail.csv")){
			return true;
		}
		if(accessingFilename.equalsIgnoreCase("ROAD_LTA_SEGMENT.txt")){
			return true;
		}
		return false;
	}
%>

<%
	String filepath = "/usr/local/apache-tomcat-8.5.42/webapps/Dissem/extInf/mmfiles/";
	Object objFilename = request.getAttribute("fileName");
	Object objContextType = request.getAttribute("ContextType");
	String filename = "";
	if(objFilename==null){
		out.println("<h1>Invalid File Access:: No file is specified.</h1>");
	}
	else{
		filename = objFilename.toString();
		boolean customContextType = !((objContextType==null) || (objContextType.toString().isEmpty()));
		String contextType = customContextType?objContextType.toString():"APPLICATION/OCTET-STREAM";
		
		boolean isAccessible = isAccessibleFile(filename);
		if(!isAccessible){
			out.println("<h1>Invalid File Access:: "+filename+" access is not permitted.</h1>");
			out.println("<h1>Please contact LTA iTransport team to request the access.</h1>");
		}
		else{
			FileInputStream fileInputStream = null;
			OutputStream o = response.getOutputStream();
			try{
				response.setContentType(contextType);
				response.setHeader("Content-Disposition","attachment; filename=\""+filename+"\"");
				
				fileInputStream = new FileInputStream(filepath+filename);
				
				int i;
				while((i=fileInputStream.read())!=-1){
					o.write(i);
				}
				
			}catch(Exception ex){
				out.println("Error encountered during the download file preparation.");
			}finally{
				if(fileInputStream!=null){
					fileInputStream.close();
					fileInputStream = null;
				}
				
				o.close();
				o.flush();
				o.close();
			}
		}
	}
%>
