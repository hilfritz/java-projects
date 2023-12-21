package itransport.tem.test;

import java.util.Hashtable;
import java.util.Vector;

import itransport.tem.ruleengine.TEMEventDetail;
import itransport.tem.ruleengine.TEMRuleContext;

public class TestILOGCtx extends TEMRuleContext {

	/**
	 * 
	 */
	private static final long serialVersionUID = 3881435367235655889L;

	public TestILOGCtx() {
		super();

	}

	public TestILOGCtx(final TEMEventDetail e1, final TEMEventDetail e2, final int count,
			final Hashtable planLockStatusTable) {
		super(e1, e2, count, planLockStatusTable);

	}

	public TestILOGCtx(final TEMEventDetail e1, final TEMEventDetail e2) {
		super(e1, e2, false);

	}

	public TestILOGCtx(final TEMEventDetail e1, final TEMEventDetail e2, int irId) {
		super(e1, e2, irId);

	}

	public TestILOGCtx(final TEMEventDetail event) {
		super(event);

	}

	public TestILOGCtx(final Vector eventVec) {
		super(eventVec);

	}

}
