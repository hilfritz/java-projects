package itpt.stm.dao.vo;

import itpt.stm.commons.dao.hibernate.ResultList;

public class BaseVO {
	private String checksum;

	private ResultList resultList;

	public String getChecksum() {
		return checksum;
	}

	public void setChecksum(String checksum) {
		this.checksum = checksum;
	}

	public ResultList getResultList() {
		return resultList;
	}

	public void setResultList(ResultList resultList) {
		this.resultList = resultList;
	}

}
