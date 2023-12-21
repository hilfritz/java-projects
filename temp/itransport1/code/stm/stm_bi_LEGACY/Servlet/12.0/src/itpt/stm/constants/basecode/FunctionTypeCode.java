package itpt.stm.constants.basecode;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import itpt.stm.constants.BaseCode;

public class FunctionTypeCode extends BaseCode {
	public static FunctionTypeCode REPORT = new FunctionTypeCode("0", "Report Listing");
	public static FunctionTypeCode UPLOAD_DOWNLOAD = new FunctionTypeCode("1", "Upload/Download");
	public static FunctionTypeCode REPORT_CONFIG = new FunctionTypeCode("2", "Report Configuration");
	public static FunctionTypeCode VIEW_GIS_MAP = new FunctionTypeCode("3", "View GIS map");
	public static FunctionTypeCode ROUTE_EDITING = new FunctionTypeCode("4", "Route Editing");
	public static FunctionTypeCode OTHER = new FunctionTypeCode("5", "Other");

	public FunctionTypeCode() {
		super();
	}

	public FunctionTypeCode(String key, String description) {
		super(key, description);
	}

	protected List listValues() {
		return sortedList();
	}

	public static List sortedList() {
		List list = new ArrayList();
		list.add(REPORT);
		list.add(UPLOAD_DOWNLOAD);
		list.add(REPORT_CONFIG);
		list.add(VIEW_GIS_MAP);
		list.add(ROUTE_EDITING);
		list.add(OTHER);

		Collections.sort(list);

		return list;
	}

	protected String toCompare() {
		return getKey();
	}

	public BaseCode findByKey(String key) {
		return (FunctionTypeCode) super.findByKey(key);
	}

	public BaseCode findByValue(String value) {
		return (FunctionTypeCode) super.findByValue(value);
	}
}
