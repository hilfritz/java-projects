package itpt.dissem.pub.client.util;

public class CoordinateConvertor {
	private static double m1;
	private static double m2;
	private static double m3;
	private static double m4;
	private static double veto;
	private static double T;
	private static double C;
	private static double A;
	private static double M;
	private static double Mo;
	private double lat;
	private double lon;
	private double tlat;
	private double tlon;
	private double latRad;
	private double lonRad;

	static {
		calculateMulti();
		calculateMo();
	}

	public CoordinateConvertor() {
	}

	public void convert(double paramDouble1, double paramDouble2) {
		this.lat = paramDouble1;
		this.lon = paramDouble2;
		this.latRad = Math.toRadians(this.lat);
		this.lonRad = Math.toRadians(this.lon);
		Convert();
	}

	public double getLat() {
		return this.lat;
	}

	public double getLon() {
		return this.lon;
	}

	public double getTlat() {
		return this.tlat;
	}

	public double getTlon() {
		return this.tlon;
	}

	public double getLatRadian() {
		return this.latRad;
	}

	public double getLonRadian() {
		return this.lonRad;
	}

	private static void calculateMulti() {
		m1 = 0.9983264050024655D - Math.pow(0.006694379990137799D, 2.0D) * 3.0D / 64.0D
				- Math.pow(0.006694379990137799D, 3.0D) * 5.0D / 256.0D;
		m2 = 0.002510392496301675D + Math.pow(0.006694379990137799D, 2.0D) * 3.0D / 32.0D
				+ Math.pow(0.006694379990137799D, 3.0D) * 45.0D / 1024.0D;
		m3 = Math.pow(0.006694379990137799D, 2.0D) * 15.0D / 256.0D
				+ Math.pow(0.006694379990137799D, 3.0D) * 45.0D / 1024.0D;
		m4 = Math.pow(0.006694379990137799D, 3.0D) * 35.0D / 3072.0D;
	}

	private void calculateVeto() {
		double d1 = Math.sin(this.latRad);
		double d2 = 1.0D - 0.006694379990137799D * Math.pow(d1, 2.0D);
		double d3 = Math.pow(d2, 0.5D);
		veto = 6378137.0D / d3;
	}

	private void calculateTango() {
		double d = Math.pow(Math.tan(this.latRad), 2.0D);
		T = d;
	}

	private void calculateBigA() {
		double d1 = this.lonRad - Math.toRadians(103.83333333333333D);
		double d2 = d1 * Math.cos(this.latRad);
		A = d2;
	}

	private void calculateCharlie() {
		double d = Math.pow(Math.cos(this.latRad), 2.0D);
		C = 4.481673190180359E-5D * d;
	}

	private static void calculateMo() {
		double d1 = Math.toRadians(1.3666666666666667D);
		double d2 = m1 * d1;
		double d3 = m2 * Math.sin(2.0D * d1);
		double d4 = m3 * Math.sin(4.0D * d1);
		double d5 = m4 * Math.sin(6.0D * d1);
		double d6 = 6378137.0D * (d2 - d3 + d4 - d5);
		Mo = d6;
	}

	private void calculateM() {
		double d1 = m1 * this.latRad;
		double d2 = m2 * Math.sin(2.0D * this.latRad);
		double d3 = m3 * Math.sin(4.0D * this.latRad);
		double d4 = m4 * Math.sin(6.0D * this.latRad);
		double d5 = 6378137.0D * (d1 - d2 + d3 - d4);
		M = d5;
	}

	private void LonToEasting() {
		double d1 = 1.0D - T + C;
		double d2 = Math.pow(A, 3.0D) / 6.0D;
		double d3 = d1 * d2;

		double d4 = 5.0D - 18.0D * T + Math.pow(T, 2.0D) + 72.0D * C - 0.002599370450304608D;
		double d5 = Math.pow(A, 5.0D) / 120.0D;
		double d6 = d4 * d5;

		this.tlon = (28001.642D + 1.0D * veto * (A + d3 + d6));
	}

	private void LatToNorthing() {
		double d1 = Math.pow(A, 2.0D) / 2.0D;

		double d2 = 5.0D - T + 9.0D * C + 4.0D * Math.pow(C, 2.0D);
		double d3 = Math.pow(A, 4.0D) / 24.0D;
		double d4 = d2 * d3;

		double d5 = 61.0D - 58.0D * T + Math.pow(T, 2.0D) + 600.0D * C - 0.014789521527595184D;
		double d6 = Math.pow(A, 6.0D) / 720.0D;
		double d7 = d5 * d6;

		double d8 = veto * Math.tan(this.latRad) * (d1 + d4 + d7);
		double d9 = M - Mo + d8;

		this.tlat = (38744.572D + 1.0D * d9);
	}

	private void Convert() {
		calculateM();
		calculateTango();
		calculateBigA();
		calculateCharlie();
		calculateVeto();
		LonToEasting();
		LatToNorthing();
	}
}
