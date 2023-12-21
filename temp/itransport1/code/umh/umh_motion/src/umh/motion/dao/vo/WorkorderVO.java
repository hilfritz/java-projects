package umh.motion.dao.vo;

import java.util.ArrayList;
import java.util.List;

public class WorkorderVO extends DBVO {
	private List wonumList = new ArrayList();

	public final List getWonumList() {
		return wonumList;
	}

	public void setWonumList(final List wonumList) {
		this.wonumList = wonumList;
	}

}
