package itransport.sms.staging.client.dao.entity;

public class CONFIGURATION {
	private String KEY;
	private String VALUE;
	private String TYPE;
	private String DESCRIPTION;
	private String GROUP;
	private int READONLY;
	
	public CONFIGURATION(String kEY, String vALUE, String tYPE, String dESCRIPTION, String gROUP, int rEADONLY) {
		super();
		KEY = kEY;
		VALUE = vALUE;
		TYPE = tYPE;
		DESCRIPTION = dESCRIPTION;
		GROUP = gROUP;
		READONLY = rEADONLY;
	}

	public String getKEY() {
		return KEY;
	}

	public void setKEY(String kEY) {
		KEY = kEY;
	}

	public String getVALUE() {
		return VALUE;
	}

	public void setVALUE(String vALUE) {
		VALUE = vALUE;
	}

	public String getTYPE() {
		return TYPE;
	}

	public void setTYPE(String tYPE) {
		TYPE = tYPE;
	}

	public String getDESCRIPTION() {
		return DESCRIPTION;
	}

	public void setDESCRIPTION(String dESCRIPTION) {
		DESCRIPTION = dESCRIPTION;
	}

	public String getGROUP() {
		return GROUP;
	}

	public void setGROUP(String gROUP) {
		GROUP = gROUP;
	}

	public int getREADONLY() {
		return READONLY;
	}

	public void setREADONLY(int rEADONLY) {
		READONLY = rEADONLY;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((KEY == null) ? 0 : KEY.hashCode());
		result = prime * result + ((VALUE == null) ? 0 : VALUE.hashCode());
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		CONFIGURATION other = (CONFIGURATION) obj;
		if (KEY == null) {
			if (other.KEY != null)
				return false;
		} else if (!KEY.equals(other.KEY))
			return false;
		if (VALUE == null) {
			if (other.VALUE != null)
				return false;
		} else if (!VALUE.equals(other.VALUE))
			return false;
		return true;
	}

	@Override
	public String toString() {
		return "CONFIGURATION [KEY=" + KEY + ", VALUE=" + VALUE + ", TYPE=" + TYPE + ", DESCRIPTION=" + DESCRIPTION
				+ ", GROUP=" + GROUP + ", READONLY=" + READONLY + "]";
	}

}
