package itransport.tem.utils;

//import com.esri.sde.sdk.client.SeConnection;
//import com.esri.sde.sdk.client.SeException;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

public class GeoDBConnStructure {
	private static final Log LOG = LogFactory.getLog(GeoDBConnStructure.class);
	private String ipAddr;
	private final String ipAddr2;
	private int serviceNo;
	private String geoUserID;
	private String geoPasswd;

	// public SeConnection arcSDEConn = null;

	public GeoDBConnStructure(final String ipAddr, final int serviceNo, final String geoUserID, final String geoPasswd,
			final String ipAddr2, final int serviceNo2, final String geoUserID2, final String geoPasswd2) {
		this.ipAddr = ipAddr;
		this.serviceNo = serviceNo;
		this.geoUserID = geoUserID;
		this.geoPasswd = geoPasswd;
		this.ipAddr2 = ipAddr2;

	}

	public void connect() throws Exception {
		// TODO: need esri GIS functions
		/*
		 * while (this.arcSDEConn == null) try { this.arcSDEConn = new SeConnection(this.ipAddr, this.serviceNo, "none",
		 * this.geoUserID, this.geoPasswd); log.debug("utils", "GeoDBConnStructure",
		 * "Connection established for ArcSDE Pri server: " .concat(String.valueOf(String.valueOf(this.ipAddr)))); }
		 * catch (SeException se1) { while (true) { this.arcSDEConn = null; try { this.arcSDEConn = new
		 * SeConnection(this.ipAddr2, this.serviceNo2, "none", this.geoUserID2, this.geoPasswd2); log.debug("utils",
		 * "GeoDBConnStructure", "Error in disconnecting from SDE Pri server, Connection established for Sec server: "
		 * .concat (String.valueOf(String.valueOf(this.ipAddr2)))); } catch (SeException se2) { this.arcSDEConn = null;
		 * se2.printStackTrace(); log.error("utils", "GeoDBConnStructure", "Error in connecting to SDE Sec server"); } }
		 * }
		 */
	}

	public void disconnect() throws Exception {
		// TODO: need esri GIS functions
		/*
		 * try { if (this.arcSDEConn != null) { this.arcSDEConn.close(); this.arcSDEConn = null; log.debug("utils",
		 * "GeoDBConnStructure", "Connection closed for ArcSDE server"); } } catch (SeException seee) { see
		 * log.error("utils", "GeoDBConnStructure", "Error in disconnecting from SDE"); }
		 */
	}

	public final void setIPAddr(final String ipAddr) {
		this.ipAddr = ipAddr;
	}

	public final String getIPAddr() {
		return this.ipAddr;
	}

	public final void setServiceNo(final int serviceNo) {
		this.serviceNo = serviceNo;
	}

	public final int getServiceNo() {
		return this.serviceNo;
	}

	public final void setGeoUserID(final String geoUserID) {
		this.geoUserID = geoUserID;
	}

	public final String getGeoUserID() {
		return this.geoUserID;
	}

	public final void setGeoPasswd(final String geoPasswd) {
		this.geoPasswd = geoPasswd;
	}

	public final String getGeoPasswd() {
		return this.geoPasswd;
	}

	public final String toString() {
		String result = String.valueOf(new StringBuffer(" IP Addr=").append(this.ipAddr).append(" IP Addr2=").append(
				this.ipAddr2).append(" Service No=").append(this.serviceNo).append(" User ID=").append(this.geoUserID)
				.append(" Password=").append(this.geoPasswd));
		return result;
	}
}