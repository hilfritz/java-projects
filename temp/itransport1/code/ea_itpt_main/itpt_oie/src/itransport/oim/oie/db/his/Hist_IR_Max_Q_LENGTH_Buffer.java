package itransport.oim.oie.db.his;

import java.util.HashMap;

public class Hist_IR_Max_Q_LENGTH_Buffer {
	private static final HashMap<Integer, Float> buffer = new HashMap<Integer, Float>();

	public static synchronized float getMaxQLength(int irId) {
		Float output = buffer.get(irId);

		if (output == null) {
			return 0;
		} else {
			return output;
		}
	}

	public static synchronized void setMaxQLength(int irId, float maxQLength) {
		buffer.put(irId, maxQLength);
	}
}
