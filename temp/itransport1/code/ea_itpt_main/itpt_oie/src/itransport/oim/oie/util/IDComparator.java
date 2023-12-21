package itransport.oim.oie.util;

import java.util.StringTokenizer;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description: the customized comparator is used to sort AP and IP, which has
 * key as IR_ID+"_"+AP_ID1+"_"+AP_ID2, or IR_ID+"_"+IP_ID, it cannot use default
 * comparator. Sample: supposed order 1_1,1_2,....,1_10,.. will in order as:
 * 1_1,1_10,1_2,...if use default comparator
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

public class IDComparator implements java.util.Comparator<String> {
	@Override
	public int compare(String s1, String s2) {

		StringTokenizer st1 = new StringTokenizer(s1, "_");
		StringTokenizer st2 = new StringTokenizer(s2, "_");

		s1 = "";
		s2 = "";

		while (st1.hasMoreTokens() && st2.hasMoreTokens()) {
			String t1 = st1.nextToken();
			String t2 = st2.nextToken();

			try {
				int i1 = Integer.parseInt(t1);
				int i2 = Integer.parseInt(t2);
				if (i1 < i2) {
					return -1;
				} else if (i1 > i2) {
					return 1;
				}
			} catch (Exception e) {
				e.printStackTrace();
				return t1.compareTo(t2);
			}
		}
		return s1.compareTo(s2);
	}
}
