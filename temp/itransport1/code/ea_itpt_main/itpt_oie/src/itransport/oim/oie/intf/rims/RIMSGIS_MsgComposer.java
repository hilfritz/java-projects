package itransport.oim.oie.intf.rims;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description: The class is to transfer structured data into formated string
 * required by RIMSGIS
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: CET
 * </p>
 * 
 * @author Chen Gang
 * @version 1.0
 */

public class RIMSGIS_MsgComposer {
	public static String composeAck(int msg_type, int mode, int status) {
		StringBuffer sb = new StringBuffer();
		sb.append("OI2");
		sb.append("|");

		sb.append("MSG_TYPE=");
		sb.append(msg_type);
		sb.append("|");

		sb.append("MODE=");
		sb.append(mode);
		sb.append("|");

		sb.append("STATUS=");
		sb.append(status);
		sb.append("\n");
		return sb.toString();
	}

	public static String composeReq(itransport.structPoint[] points, java.lang.String[] layer_name,
			java.lang.String upload_date) {
		if (points.length == 0 && layer_name.length == 0) {
			// select by whole set of date updates
			return composeReq_whole(upload_date);
		} else if (points.length == 0 && layer_name.length != 0) {
			// select by layer
			return composeReq_layer(layer_name, upload_date);
		} else if (points.length != 0 && layer_name.length == 0) {
			// select by region
			return composeReq_region(points, upload_date);
		} else { // both not 0
			return composeReq_layer_region(layer_name, points, upload_date);
		}
	}

	private static String composeReq_whole(String upload_date) {
		StringBuffer sb = new StringBuffer();
		sb.append("OI1");
		sb.append("|");

		sb.append(composeDate(upload_date));
		return sb.toString();
	}

	private static String composeDate(String upload_date) {
		StringBuffer sb = new StringBuffer();
		sb.append("UPLOAD_DATE=");
		sb.append(upload_date);
		sb.append("\n");
		return sb.toString();
	}

	private static String composeReq_layer(String[] layer_name, String upload_date) {
		StringBuffer sb = new StringBuffer();
		sb.append("OI1");
		sb.append("|");

		sb.append(composeLayer(layer_name));
		sb.append("|");

		sb.append(composeDate(upload_date));
		return sb.toString();
	}

	private static String composeLayer(String[] layer_name) {
		StringBuffer sb = new StringBuffer();
		sb.append("LYR_NAME={");
		sb.append(layer_name[0]);

		for (int i = 1; i < layer_name.length; i++) {
			sb.append(",");
			sb.append(layer_name[i]);
		}
		sb.append("}");
		return sb.toString();
	}

	private static String composeReq_region(itransport.structPoint[] points, String upload_date) {
		StringBuffer sb = new StringBuffer();
		sb.append("OI1");
		sb.append("|");

		sb.append(composeRegion(points));
		sb.append("|");

		sb.append(composeDate(upload_date));
		return sb.toString();
	}

	private static String composeRegion(itransport.structPoint[] points) {
		StringBuffer sb = new StringBuffer();
		sb.append("AREA={");

		sb.append("(");
		sb.append(points[0].x_coor);
		sb.append(",");
		sb.append(points[0].y_corr);
		sb.append(")");

		for (int i = 1; i < points.length; i++) {
			sb.append(",");
			sb.append("(");
			sb.append(points[i].x_coor);
			sb.append(",");
			sb.append(points[i].y_corr);
			sb.append(")");
		}
		sb.append("}");
		return sb.toString();
	}

	private static String composeReq_layer_region(String[] layer_name, itransport.structPoint[] points,
			String upload_date) {
		StringBuffer sb = new StringBuffer();
		sb.append("OI1");
		sb.append("|");

		sb.append(composeRegion(points));
		sb.append("|");

		sb.append(composeLayer(layer_name));
		sb.append("|");

		sb.append(composeDate(upload_date));
		return sb.toString();
	}
}
