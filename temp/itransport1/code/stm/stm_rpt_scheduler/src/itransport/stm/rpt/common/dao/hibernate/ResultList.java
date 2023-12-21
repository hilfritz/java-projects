package itransport.stm.rpt.common.dao.hibernate;

import java.io.Serializable;
import java.util.List;

import org.apache.commons.lang.builder.ToStringBuilder;
import org.apache.commons.lang.builder.ToStringStyle;

public class ResultList implements Serializable 
{
	private static final long serialVersionUID = -3531223881475569352L;
	
	long total;
	List results;

	public ResultList() 
	{
	}
	
	public void setTotal(long total) {
		this.total = total;
	}
	
	public long getTotal() {
		return this.total;
	}
	
	public void setResults(List results) {
		this.results = results;
	}
	
	public List getResults() 
	{
		return this.results;
	}
	
	public String toString() 
	{
		return new ToStringBuilder(this, ToStringStyle.DEFAULT_STYLE)
		.append("total", getTotal())
		.toString();
	}	
}

