package itransport.tem.ruleengine.emas;

import java.util.Enumeration;
import java.util.Hashtable;
import java.util.StringTokenizer;
import java.util.Vector;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

public class EwayInfo {
	private static final Log LOG = LogFactory.getLog(EwayInfo.class);

	private final Hashtable allEntDir1 = new Hashtable();
	private final Hashtable allEntDir2 = new Hashtable();
	private final Hashtable allExiDir1 = new Hashtable();
	private final Hashtable allExiDir2 = new Hashtable();
	private Hashtable dirDesc = new Hashtable();
	private final Vector lanenumDir1 = new Vector();
	private final Vector lanenumDir2 = new Vector();

	private String name = "";
	private float maxKM = -1.0F;
	private float minKM = -1.0F;
	private Boolean isTunnel = Boolean.FALSE;

	public EwayInfo() {
	}

	public EwayInfo(final String name, final float maxKM, final float minKM) {
		this.name = name;
		this.maxKM = maxKM;
		this.minKM = minKM;
	}

	public void setEwayEntExiIntoTbl(final int loccode, final String locdetail, final String slipdesc, final int dir,
			final float refpt) {
		final String key = locdetail;
		final String obj = String.valueOf(new StringBuffer((String.valueOf(refpt))).append("|").append(slipdesc));
		if (loccode == 2) {
			if (dir == 1) {
				this.allEntDir1.put(key, obj);
			} else if (dir == 2) {
				this.allEntDir2.put(key, obj);
			} else {
				LOG.debug("setEwayEntExiIntoTbl(): Dir unknown");
			}
		} else if (loccode == 1) {
			if (dir == 1) {
				this.allExiDir1.put(key, obj);
			} else if (dir == 2) {
				this.allExiDir2.put(key, obj);
			} else {
				LOG.debug("setEwayEntExiIntoTbl(): Dir unknown");
			}
		} else {
			LOG.debug("setEwayEntExiIntoTbl(): Loc Code unknown");
		}
	}

	public Hashtable getSlipdescTblForEntExi(final int loccode, final int dir) {
		final Hashtable tblSlip = new Hashtable();
		Hashtable tbltmp = new Hashtable();
		if (loccode == 2) {
			if (dir == 1) {
				tbltmp = this.allEntDir1;
			} else if (dir == 2) {
				tbltmp = this.allEntDir2;
			}
		} else if (loccode == 1) {
			if (dir == 1) {
				tbltmp = this.allExiDir1;
			} else if (dir == 2) {
				tbltmp = this.allExiDir2;
			}
		}

		final Enumeration enKey = tbltmp.keys();
		while (enKey.hasMoreElements()) {
			final String locdetail = (String) enKey.nextElement();
			final StringTokenizer tk = new StringTokenizer((String) tbltmp.get(locdetail), "|");
			tk.nextToken();
			final String slipdesc = tk.nextToken();
			tblSlip.put(locdetail, slipdesc);
		}
		return tblSlip;
	}

	public Hashtable getRefPtTblForEntExi(final int loccode, final int dir) {
		final Hashtable tblRef = new Hashtable();
		Hashtable tbltmp = new Hashtable();
		if (loccode == 2) {
			if (dir == 1) {
				tbltmp = this.allEntDir1;
			} else if (dir == 2) {
				tbltmp = this.allEntDir2;
			}
		} else if (loccode == 1) {
			if (dir == 1) {
				tbltmp = this.allExiDir1;
			} else if (dir == 2) {
				tbltmp = this.allExiDir2;
			}
		}
		final Enumeration enKey = tbltmp.keys();

		while (enKey.hasMoreElements()) {
			final String locdetail = (String) enKey.nextElement();
			final StringTokenizer tk = new StringTokenizer((String) tbltmp.get(locdetail), "|");
			final String ref = tk.nextToken();
			tblRef.put(locdetail.trim(), ref);
		}
		return tblRef;
	}

	public Vector getVtrLanenumDir1() {
		return this.lanenumDir1;
	}

	public Vector getVtrLanenumDir2() {
		return this.lanenumDir2;
	}

	public void setLanenumDirInVtr(final int dir, final float km, final int numlanes) {
		final String obj = String.valueOf(new StringBuffer(String.valueOf(km)).append("|").append(
				String.valueOf(numlanes)));

		if (dir == 1) {
			if (!(this.lanenumDir1.contains(obj))) {
				this.lanenumDir1.addElement(obj);
			}

		} else if (dir == 2) {
			if (!(this.lanenumDir2.contains(obj))) {
				this.lanenumDir2.addElement(obj);
			}

		} else {
			LOG.debug("setLanenumDirInVtr(): Dir unknown");
		}
	}

	public Hashtable getDirDesc() {
		return this.dirDesc;
	}

	public String getName() {
		return this.name;
	}

	public float getMaxKM() {
		return this.maxKM;
	}

	public float getMinKm() {
		return this.minKM;
	}

	public Boolean getIsTunnel() {
		return this.isTunnel;
	}

	public void setDirDesc(final Hashtable table) {
		this.dirDesc = table;
	}

	public void setMaxKM(final float max) {
		this.maxKM = max;
	}

	public void setMinKM(final float min) {
		this.minKM = min;
	}

	public void setIsTunnel(final Boolean isTunnel) {
		this.isTunnel = isTunnel;
	}
}