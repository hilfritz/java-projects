package itransport.oim.oie.intf.ea;

public class EASiteArmDetWrapper {
	public short siteId;
	public short armNo;
	public String[] det;

	public EASiteArmDetWrapper(short siteId, short armNo, String detector) {
		this.siteId = siteId;
		this.armNo = armNo;
		this.det = detector.split(",");

	}

	public boolean detExist(String detector) {
		for (int i = 0; i < det.length; i++) {
			if (detector.equals(det[i])) {
				return true;
			}
		}

		return false;
	}

	@Override
	public String toString() {
		String s = siteId + ", " + armNo + ", ";

		for (String str : det) {
			s += str + "|";
		}

		return s;
	}
}