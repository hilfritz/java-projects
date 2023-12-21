<%@ page import="java.util.*,java.io.*"%>
<%

	File f = new File (request.getParameter("filepath") + request.getParameter("file") );

		InputStream in = new FileInputStream(f);
		response.reset();	
		response.setContentType ("application/unknown");
		response.setHeader ("Content-Disposition", "attachment; filename=\""+request.getParameter("file")+"\"");
		ServletOutputStream outs = response.getOutputStream();
		
		int i = 0;
    		try {
        			while ( (i=in.read()) != -1) {        				
        				outs.write(i);
        			}
        		 } catch (IOException ioe) {
            			ioe.printStackTrace(System.out);
            	 }

            		outs.flush();
            		outs.close();
            		in.close();	
            		
            		
            		
%>
            
          