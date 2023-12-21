package umh.dao.vo;

public class PDAParametersVO extends BaseVO 
{
	private Integer loggingLevel;
	private Integer sessionDuration;
	private Integer sendingLoopFreq;

	public Integer getLoggingLevel() {
		return loggingLevel;
	}
	public void setLoggingLevel(Integer loggingLevel) {
		this.loggingLevel = loggingLevel;
	}
	public Integer getSessionDuration() {
		return sessionDuration;
	}
	public void setSessionDuration(Integer sessionDuration) {
		this.sessionDuration = sessionDuration;
	}
	public Integer getSendingLoopFreq() {
		return sendingLoopFreq;
	}
	public void setSendingLoopFreq(Integer sendingLoopFreq) {
		this.sendingLoopFreq = sendingLoopFreq;
	}
	
	
}
