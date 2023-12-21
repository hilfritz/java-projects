package umh.dao.entity;

import java.io.Serializable;

import org.apache.commons.lang.builder.EqualsBuilder;
import org.apache.commons.lang.builder.HashCodeBuilder;
import org.apache.commons.lang.builder.ToStringBuilder;

import umh.dao.vo.BaseVO;

public class WorkPriority extends BaseVO implements Serializable 
{
	private static final long serialVersionUID = 849505937513739812L;

	private WorkPriorityPK compId;
    private String rowstamp;
    private Integer responsetime;
    private String prrtyDesc;
    private Double aftoRespTm;
    private Double dwntime;
    private Double afroDwntime;
    private Double respTm;

     /** default constructor */
    public WorkPriority() 
    {
    	this.compId = new WorkPriorityPK();
    }

    public WorkPriority(WorkPriorityPK compId) {
    	this.compId = compId;
    }

    public WorkPriorityPK getCompId() {
		return compId;
	}

	public void setCompId(WorkPriorityPK compId) {
		this.compId = compId;
	}

	public String getRowstamp() {
        return this.rowstamp;
    }
    
    public void setRowstamp(String rowstamp) {
        this.rowstamp = rowstamp;
    }

    public Integer getResponsetime() {
        return this.responsetime;
    }
    
    public void setResponsetime(Integer responsetime) {
        this.responsetime = responsetime;
    }

    public String getPrrtyDesc() {
        return this.prrtyDesc;
    }
    
    public void setPrrtyDesc(String prrtyDesc) {
        this.prrtyDesc = prrtyDesc;
    }

    public Double getAftoRespTm() {
        return this.aftoRespTm;
    }
    
    public void setAftoRespTm(Double aftoRespTm) {
        this.aftoRespTm = aftoRespTm;
    }

    public Double getDwntime() {
        return this.dwntime;
    }
    
    public void setDwntime(Double dwntime) {
        this.dwntime = dwntime;
    }

    public Double getAfroDwntime() {
        return this.afroDwntime;
    }
    
    public void setAfroDwntime(Double afroDwntime) {
        this.afroDwntime = afroDwntime;
    }

    public Double getRespTm() {
        return this.respTm;
    }
    
    public void setRespTm(Double respTm) {
        this.respTm = respTm;
    }

	public boolean equals(Object other) 
    {
		if (this == other) {
			return true;
		}
		if (!(other instanceof WorkPriority)) {
			return false;
		}

		WorkPriority castOther = (WorkPriority)other;
		return new EqualsBuilder()
			.append(this.getRowstamp(), castOther.getRowstamp())
			.append(this.getResponsetime(), castOther.getResponsetime())
			.append(this.getPrrtyDesc(), castOther.getPrrtyDesc())
			.append(this.getAftoRespTm(), castOther.getAftoRespTm())
			.append(this.getRespTm(), castOther.getRespTm())
			.isEquals();
    }
    
    public int hashCode() 
    {
		return new HashCodeBuilder()
			.append(getRowstamp())
			.append(getResponsetime())
			.append(getPrrtyDesc())
			.append(getAftoRespTm())
			.append(getRespTm())
			.toHashCode();
    }

	public String toString() 
	{
		return new ToStringBuilder(this)
			.append("responseTime", getResponsetime())
			.append("priorityDesc", getPrrtyDesc())
			.append("aftoRespTm", getAftoRespTm())
			.append("RespTm", getRespTm())
			.toString();
	}
}