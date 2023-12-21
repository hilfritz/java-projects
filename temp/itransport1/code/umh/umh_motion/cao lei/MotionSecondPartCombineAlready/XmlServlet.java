import java.io.InputStream;
import java.util.HashMap;
import java.util.List;

import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;

public class XmlServlet extends HttpServlet {

	// create an object of SingleObject
	public static XmlServlet instance = new XmlServlet();
	public HashMap map = new HashMap();

	public static String[] strArray = { "workorder.xml", "equipment.xml", "woassignmntparty.xml",
			"servicecontract.xml", "locations.xml", "labor.xml", "dyna_list.xml", "companies.xml" };

	 public static void main(String args[]) {
	 XmlServlet s = new XmlServlet();
	 s.readXml();
	 }

	public void readXml() {
		for (int i = 0; i < strArray.length; i++) {
			SaxParseService sax = new SaxParseService();
			InputStream input = this.getClass().getClassLoader().getResourceAsStream(strArray[i]);
			try {
				List list = sax.readXml(input);
				map.put(strArray[i], list);
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}

		}
		
		System.out.println("Test: Print out all the content of dyna_list.xml>>>");
		
		List list = (List) map.get("dyna_list.xml");
		for (int i = 0; i < list.size(); i++) {
			NodeForXml node = (NodeForXml) list.get(i);
			System.out.print(node.getName() + " ");
			System.out.print(node.getType() + " ");
			System.out.println(node.getFormat());
		}

	}

	public void init(ServletConfig config) throws ServletException {
			getSingletonInstance();
			System.out.println("Servlet is running...........");
			instance.readXml();

	}

	public static XmlServlet getSingletonInstance() {
		if (null == instance) {
			instance = new XmlServlet();
		}
		return instance;
	}

	public XmlServlet() {
	}
 
	public HashMap getMap() {
		return map;
	}

	public static String[] getStrArray() {
		return strArray;
	}

}
