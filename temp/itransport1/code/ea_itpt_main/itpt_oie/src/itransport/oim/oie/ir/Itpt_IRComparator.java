package itransport.oim.oie.ir;

import java.util.Comparator;

import itransport.Itpt_IR;

public class Itpt_IRComparator implements Comparator<Itpt_IR> {

	@Override
	public int compare(Itpt_IR o1, Itpt_IR o2) {
		return o1.irmain.IR_ID - o2.irmain.IR_ID;
	}

}
