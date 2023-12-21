package itransport.tem.ruleengine.emas;

import java.util.StringTokenizer;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

public class Eway {
	private static final Log LOG = LogFactory.getLog(Eway.class);

	private String name;
	private static final int UNKNOWN_DIR = -1;
	private int dir = 0;
	// private String towards;
	private float startPoint;

	public Eway() {
	}

	public Eway(final String adjEwayNameDirPoint) {
		final StringTokenizer st = new StringTokenizer(adjEwayNameDirPoint, "/");
		while (st.hasMoreTokens()) {
			setName(st.nextToken());
			setDir(Integer.parseInt(st.nextToken()));
			setStartPoint(Float.parseFloat(st.nextToken()));
		}
	}

	public int getDir() {
		return this.dir;
	}

	public float getStartPoint() {
		return this.startPoint;
	}

	public int getDir(final String ewayName, final String towards) {
		if (StringUtils.isEmpty(ewayName)) {
			LOG.error("Invalid parameter: ewayName=" + ewayName);
			return UNKNOWN_DIR;
		}
		if (StringUtils.isEmpty(towards)) {
			LOG.error("Invalid parameter: towards=" + towards);
			return UNKNOWN_DIR;
		}
		int dir = UNKNOWN_DIR;
		if (towards.equals("CHANGI")) {
			dir = 2;
		} else if ((towards.equals("TUAS")) || (towards.equals("W'LANDS"))) {
			dir = 1;
		} else if ((ewayName.equals("AYE")) && (towards.equals("ECP"))) {
			dir = 2;
		} else if ((ewayName.equals("BKE")) && (towards.equals("PIE"))) {
			dir = 2;
		} else if ((((ewayName.equals("CTE")) || (ewayName.equals("TUN")))) && (towards.equals("AYE"))) {
			dir = 2;
		} else if ((((ewayName.equals("CTE")) || (ewayName.equals("TUN")))) && (towards.equals("SLE"))) {
			dir = 1;
		} else if ((ewayName.equals("ECP")) && (towards.equals("AYE"))) {
			dir = 1;
		} else if ((ewayName.equals("KJE")) && (towards.equals("BKE"))) {
			dir = 2;
		} else if ((ewayName.equals("KJE")) && (towards.equals("PIE"))) {
			dir = 1;
		} else if ((ewayName.equals("SLE")) && (towards.equals("BKE"))) {
			dir = 1;
		} else if ((ewayName.equals("SLE")) && (towards.equals("TPE"))) {
			dir = 2;
		} else if ((ewayName.equals("SLE")) && (towards.equals("CTE"))) {
			dir = 2;
		} else if ((ewayName.equals("TPE")) && (towards.equals("PIE"))) {
			dir = 2;
		} else if ((ewayName.equals("TPE")) && (towards.equals("SLE"))) {
			dir = 1;
		}

		return dir;
	}

	public final void setStartPoint(final float startPoint) {
		this.startPoint = startPoint;
	}

	public final void setDir(final int dir) {
		this.dir = dir;
	}

	public final void setName(final String name) {
		this.name = name;
	}

	public String getName() {
		return this.name;
	}
}