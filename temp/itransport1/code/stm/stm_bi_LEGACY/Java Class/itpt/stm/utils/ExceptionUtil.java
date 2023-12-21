package itpt.stm.utils;


import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ResourceBundle;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.htmlparser.Parser;
import org.htmlparser.util.NodeList;
import org.htmlparser.util.ParserException;
import org.htmlparser.visitors.HtmlPage;

import itpt.stm.constants.StaticConstant;

public class ExceptionUtil 
{
	/*public static void main(String[] args) 
	{
		Parser parser = new Parser();
		try {
			//java.net.URL url = new java.net.URL ( "file:///C:\\apache-tomcat-5.5.33\\webapps\\stm\\logs\\a.html" );
			//parser.setConnection(url.openConnection());
			//parser.setInputHTML();
			parser.setInputHTML("<html><head></head><body>a\nasdf\n</body></html>");
		      //parser.setEncoding(parser.getURL());
		      HtmlPage page = new HtmlPage(parser);
		      parser.visitAllNodesWith(page);
		      NodeList list = page.getBody();
		      System.out.println(list.asString());
		      System.out.println(StringUtil.replace(list.asString(), "\n", "<br>"));
		} catch (ParserException e) {
			e.printStackTrace();
		} 
	}*/

	public static String getStackTrace(Exception ex)
	{
		StringWriter sw = new StringWriter();
		ex.printStackTrace(new PrintWriter(sw));
		String stacktrace = sw.toString();

		return stacktrace;
	}
	
	public static void handleException(Exception e, HttpServletRequest request, HttpServletResponse response, 
			                           ResourceBundle resourceBundle, String page) throws IOException, ServletException
	{
    	StringBuffer message = new StringBuffer();
    	if (e.getCause() != null && e.getCause().getClass().getName().indexOf("SQLGrammarException") != -1 ||
    	    e.getClass().getName().indexOf("SQLGrammarException") != -1)
		{
    		message.append(resourceBundle.getString("dbaccesserror.message"));
		}
    	else if (e.getCause() != null && e.getCause().getClass().getName().indexOf("org.hibernate.QueryTimeoutException") != -1 ||
            e.getClass().getName().indexOf("org.hibernate.QueryTimeoutException") != -1)
    	{
        	message.append(resourceBundle.getString("storedprocedureerror.message"));
    	}
    	else
    	{
    		message.append(getStackTrace(e));
    	}

    	String errorMessage = "";
    	Parser parser = new Parser();
		try {
			parser.setInputHTML("<html><head></head><body>"+message.toString()+"</body></html>");
		    HtmlPage htmlpage = new HtmlPage(parser);
		    parser.visitAllNodesWith(htmlpage);
		    NodeList list = htmlpage.getBody();
		    errorMessage = list.asString();
		} 
		catch (ParserException pe) 
		{
			pe.printStackTrace();
		}

	    errorMessage =  StringUtil.replace(errorMessage, "\n", "<br>");
	    errorMessage =  StringUtil.replace(errorMessage, "\r", "<br>");
	    //errorMessage = StringUtil.replace(message.toString(), "'", "''");

    	//if it's not JSP error then display to custom error page
    	if (e.getCause() != null && e.getCause().getClass().getName().indexOf("org.apache.jasper.JasperException") == -1 ||
    	    e.getClass().getName().indexOf("org.apache.jasper.JasperException") == -1)
    	{
    	    errorMessage = errorMessage.replaceAll("<%", "&lt;%");
    	    errorMessage = errorMessage.replaceAll("%>", "%&gt;");
    	    errorMessage = errorMessage.replaceAll("\\<.*?\\>", "");
		}
		request.setAttribute(StaticConstant.CUSTOM_MESSAGE, errorMessage);
		RequestDispatcher dispatcher = request.getRequestDispatcher(page);
		dispatcher.forward(request, response);
	}
}
