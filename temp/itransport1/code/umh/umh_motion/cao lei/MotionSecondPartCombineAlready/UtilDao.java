import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

public class UtilDao {
 
	public static ArrayList getTable(String tableName, String inputValue[]) {
		JDBCDao dao = new JDBCDao();
		ArrayList passlist = null;
		if (tableName.equalsIgnoreCase("workorder") || tableName.equalsIgnoreCase("locations")
				|| tableName.equalsIgnoreCase("equipment")) {
			XmlServlet readXmlInstance = XmlServlet.getSingletonInstance();
			HashMap map = readXmlInstance.getMap();
			// -------------------------------------------------------
			 ArrayList woColumnList=(ArrayList)map.get(tableName+".xml");
                	// -------------------------------------------------------
			StringBuffer strbuff = createSelectQuery(woColumnList);
			strbuff.append("from " + tableName + " where changeDate> TO_DATE('" + inputValue[0] + "','DD/MM/YY') ");
			System.out.println(strbuff.toString());
			ResultSet resultset = dao.Query(strbuff.toString());

			passlist = combineColumnAndValue(resultset, woColumnList);
		} else if (tableName.equalsIgnoreCase("companies") || tableName.equalsIgnoreCase("labor")
				|| tableName.equalsIgnoreCase("woassignmntparty") || tableName.equalsIgnoreCase("servicecontract")
				|| tableName.equalsIgnoreCase("dyna_list")) {
			XmlServlet readXmlInstance = XmlServlet.getSingletonInstance();
			HashMap map = readXmlInstance.getMap();
			// -------------------------------------------------------
                         ArrayList woColumnList=(ArrayList)map.get(tableName+".xml");
			// -------------------------------------------------------
			StringBuffer strbuff = createSelectQuery(woColumnList);
			if (inputValue[0]==null) {
				if (tableName.equals("dyna_list")) {
					strbuff.append("from " + tableName + " where List_name='EQtype' or List_name='Loctype'");
				} else {
					strbuff.append("from " + tableName);
				}
			} else {
				strbuff.append("from " + tableName + " where siteid='" + inputValue[0] + "'");
			}
			System.out.println(strbuff.toString());
			ResultSet resultset = dao.Query(strbuff.toString());
			passlist = combineColumnAndValue(resultset, woColumnList);

		}

		return passlist;
	}

	public static StringBuffer createSelectQuery(List woColumnList) {
		StringBuffer strbuff = new StringBuffer();
		strbuff.append("SELECT ");
		for (int i = 0; i < woColumnList.size(); i++) {
			NodeForXml node = (NodeForXml) woColumnList.get(i);
			strbuff.append(node.getName());
			if (i != woColumnList.size() - 1)
				strbuff.append(",");
			else
				strbuff.append(" ");
		}
		return strbuff;
	}

	public static ArrayList combineColumnAndValue(ResultSet resultset, List Columnlist) {
		ArrayList toxmlresultlist = new ArrayList();
		try {
			while (resultset.next()) {
				ArrayList oneItemList = new ArrayList();
				for (int j = 0; j < Columnlist.size(); j++) {
					NodeForXml node = (NodeForXml) Columnlist.get(j);
					KeyValueFromDB keyvalue = new KeyValueFromDB();
					keyvalue.setColumnName(node.getName().trim());
					String tmpValue = resultset.getString(node.getName().trim());
                      
					if (tmpValue == null) {
						keyvalue.setValue("");
					} else {

                                         if(tmpValue.indexOf("&")>0){
                                         keyvalue.setValue(removeSpecialCase(tmpValue));
                                         }else{
                                	 keyvalue.setValue(resultset.getString(node.getName()));
                                         }				
					}
                                                          
                                  
                                        

					if (!keyvalue.getValue().equals("") && node.getType().equals("DATE") && node.getFormat() != null
							&& node.getFormat().equals("DD/MM/YYYY HH24:MI:SS")) {
						SimpleDateFormat sdf1 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
						SimpleDateFormat format = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");

						try {
							final Date realDate = sdf1.parse(keyvalue.getValue());
							String finalOutputDate = format.format(realDate);
							keyvalue.setValue(finalOutputDate);
						} catch (ParseException e) {
							e.printStackTrace();
						}
					}

					if (!keyvalue.getValue().equals("") && node.getType().equals("DOUBLE") && node.getFormat() != null
							&& node.getFormat().indexOf("#") != -1) {
						DecimalFormat df = new DecimalFormat(node.getFormat());
						String formatStr = df.format(Double.parseDouble(keyvalue.getValue()));
						if (formatStr.substring(0, formatStr.indexOf(".")).equals(""))
							formatStr = "0" + formatStr;
						double finalDouble = Double.parseDouble(formatStr);
						if (finalDouble == 0)
							formatStr = "0";
						keyvalue.setValue(formatStr);
					}
					oneItemList.add(keyvalue);
				}
				toxmlresultlist.add(oneItemList);
			}

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		resultset = null;
		return toxmlresultlist;
	}
        
        public static String removeSpecialCase(String str){

		StringBuffer newstr=new StringBuffer();
		String afterValue="";
		String preValue="";
		while(str.indexOf("&")>0){
 
			preValue=str.substring(0,str.indexOf("&")+1);
			afterValue=str.substring(str.indexOf("&")+1,str.length());
			str=preValue+"amp;"+afterValue; 
			newstr.append(preValue+"amp;");
			str=afterValue;
		}
		newstr.append(afterValue);
		return newstr.toString();
	}
}
