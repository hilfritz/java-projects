package itransport.oim.oie.ir;

public class IR_Ex {
	public int link_ir_id;
	public boolean important;
	public short nbOfVehicle;
	public float maxqEndPoint;

	public IR_Ex(int _link_ir_id, boolean _important, short _nbOfVehicle, float maxqEndPoint) {
		link_ir_id = _link_ir_id;
		important = _important;
		nbOfVehicle = _nbOfVehicle;
		this.maxqEndPoint = maxqEndPoint;

	}

	public IR_Ex() {
		link_ir_id = -1;
		important = false;
		nbOfVehicle = 0;
		maxqEndPoint = 0;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (obj instanceof IR_Ex) {
			final IR_Ex o = (IR_Ex) obj;
			return ((link_ir_id == o.link_ir_id) && (important == o.important) && (nbOfVehicle == o.nbOfVehicle)
					&& (maxqEndPoint == o.maxqEndPoint));
		} else
			return false;
	}

	@Override
	public String toString() {
		final StringBuilder string = new StringBuilder();
		string.append("int link_ir_id = ");
		string.append(link_ir_id);
		string.append("\nboolean important = ");
		string.append(important);
		string.append("\nshort nbOfVehicle = ");
		string.append(nbOfVehicle);
		string.append("\nfloat maxqEndPoint = ");
		string.append(maxqEndPoint);
		return string.toString();
	}

}
