package itransport.oim.oie.intf.rims;

import itransport.structroadworkreal;

public class RoadWorksRealTime {
	public static enum OperationStatus {
		NOTIFIED("1"), OVER("4"), UNKNOWN("9");

		private String _value;

		private OperationStatus(String value) {
			this._value = value;
		}

		public static OperationStatus getStatus(String value) {
			OperationStatus[] values = OperationStatus.values();
			for (int i = 0; i < values.length; i++) {
				if (values[i]._value.equals(value)) {
					return values[i];
				}
			}
			return OperationStatus.UNKNOWN;
		}
	};

	private structroadworkreal raw;

	public RoadWorksRealTime() {
		setRaw(null);
	}

	public RoadWorksRealTime(structroadworkreal raw) {
		this.setRaw(raw);
	}

	public void setRaw(structroadworkreal raw) {
		// For RIMS, the status "0" is notified/inProgess, but for Itransport, it is "1"
		// Therefore, we do a conversion here.
		if (raw.state.equals("0")) {
			raw.state = "1";
		}
		this.raw = raw;
	}

	public structroadworkreal getRaw() {
		return raw;
	}

	public String getID() {
		return raw.num;
	}

	public boolean equals(RoadWorksRealTime comparing) {
		return this.equals(comparing.getRaw());
	}

	public boolean equals(structroadworkreal comparing) {
		return comparing.num.equals(raw.num);
	}

	public OperationStatus getOperationStatus() {
		return OperationStatus.getStatus(this.raw.state);
	}

	@Override
	public String toString() {
		return this.raw.toString();
	}
}
