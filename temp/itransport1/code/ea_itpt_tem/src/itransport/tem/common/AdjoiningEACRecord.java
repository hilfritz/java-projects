package itransport.tem.common;

public class AdjoiningEACRecord {	
	private String _originEAC;
	private int _originDir;
	private float _originKM;
	private boolean _isTotalClosure;
	private String _adjoiningEAC;
	private int _adjoiningDir;
	private float _adjoining_KM;
	private String _affectedEqtID;
	
	public AdjoiningEACRecord(String originEAC, int originDir, float originKM, boolean isTotalClosure, 
			String adjoiningEAC, int adjoiningDir, float adjoining_KM, String affectedEqtID) {
		super();
		this._originEAC = originEAC;
		this._originDir = originDir;
		this._originKM = originKM;
		this._isTotalClosure = isTotalClosure;
		this._adjoiningEAC = adjoiningEAC;
		this._adjoiningDir = adjoiningDir;
		this._adjoining_KM = adjoining_KM;
		this._affectedEqtID = affectedEqtID;
	}

	public String get_originEAC() {
		return _originEAC;
	}
	public void set_originEAC(String _originEAC) {
		this._originEAC = _originEAC;
	}
	public int get_originDir() {
		return _originDir;
	}
	public void set_originDir(int _originDir) {
		this._originDir = _originDir;
	}
	public String get_adjoiningEAC() {
		return _adjoiningEAC;
	}
	public void set_adjoiningEAC(String _adjoiningEAC) {
		this._adjoiningEAC = _adjoiningEAC;
	}
	public int get_adjoiningDir() {
		return _adjoiningDir;
	}
	public void set_adjoiningDir(int _adjoiningDir) {
		this._adjoiningDir = _adjoiningDir;
	}

	public float get_originKM() {
		return _originKM;
	}

	public void set_originKM(float _originKM) {
		this._originKM = _originKM;
	}

	public float get_adjoining_KM() {
		return _adjoining_KM;
	}

	public void set_adjoining_KM(float _adjoining_KM) {
		this._adjoining_KM = _adjoining_KM;
	}

	public String get_affectedEqtID() {
		return _affectedEqtID;
	}

	public void set_affectedEqtID(String _affectedEqtID) {
		this._affectedEqtID = _affectedEqtID;
	}

	public boolean is_isTotalClosure() {
		return _isTotalClosure;
	}

	public void set_isTotalClosure(boolean _isTotalClosure) {
		this._isTotalClosure = _isTotalClosure;
	}

	public String toString() {
		return "AdjoiningEACRecord [_originEAC=" + _originEAC + ", _originDir="
				+ _originDir + ", _originKM=" + _originKM
				+ ", _isTotalClosure=" + _isTotalClosure + ", _adjoiningEAC="
				+ _adjoiningEAC + ", _adjoiningDir=" + _adjoiningDir
				+ ", _adjoining_KM=" + _adjoining_KM + ", _affectedEqtID="
				+ _affectedEqtID + "]";
	}
}
