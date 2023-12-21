package itransport.tem.ruleengine;

public class DSSimulator {

	public DSSimulator() {
	}

	public static int getDSSimulatedValue(final int count, final int NumCountsOfHighDS, final int patternNo) {
		int degSat = 0;
		if (patternNo == 1) {
			if (count <= NumCountsOfHighDS) {
				degSat = (int) (97 + Math.random() * 4);
			} else {
				degSat = (int) (95 - Math.random() * 4);
			}
		} else if (patternNo == 2) {
			if ((count <= NumCountsOfHighDS) || (count <= NumCountsOfHighDS + 5)) {
				degSat = (int) (96 + Math.random() * 3);
			} else {
				degSat = (int) (96 - Math.random() * 3);
			}
		} else if (patternNo == 3) {
			if (count == 1) {
				degSat = 98;
			} else if (Math.random() <= 0.5D) {
				degSat = (int) (96 + Math.random() * 3);
			} else {
				degSat = (int) (96 - Math.random() * 3);
			}
		} else if (patternNo == 5) {
			switch (count) {
			case 0: // '\0'
				degSat = 98;
				break;

			case 1: // '\001'
				degSat = 95;
				break;

			case 2: // '\002'
				degSat = 96;
				break;

			case 3: // '\003'
				degSat = 98;
				break;

			case 4: // '\004'
				degSat = 98;
				break;

			case 5: // '\005'
				degSat = 98;
				break;

			case 6: // '\006'
				degSat = 95;
				break;

			case 7: // '\007'
				degSat = 95;
				break;

			case 8: // '\b'
				degSat = 95;
				break;

			case 9: // '\t'
				degSat = 98;
				break;

			case 10: // '\n'
				degSat = 98;
				break;

			case 11: // '\013'
				degSat = 95;
				break;

			case 12: // '\f'
				degSat = 94;
				break;

			case 13: // '\r'
				degSat = 95;
				break;

			case 14: // '\016'
				degSat = 95;
				break;

			case 15: // '\017'
				degSat = 98;
				break;

			case 16: // '\020'
				degSat = 98;
				break;

			case 17: // '\021'
				degSat = 94;
				break;

			case 18: // '\022'
				degSat = 96;
				break;

			case 19: // '\023'
				degSat = 98;
				break;

			case 20: // '\024'
				degSat = 96;
				break;
			}
		}
		return degSat;
	}
}
