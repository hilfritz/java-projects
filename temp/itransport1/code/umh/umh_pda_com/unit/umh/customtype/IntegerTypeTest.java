package umh.customtype;

import junit.framework.TestCase;

public class IntegerTypeTest extends TestCase {

	public void testIsMutable() {
		IntegerType target = new IntegerType();
		assertFalse(target.isMutable()); // the Integer is never mutable
	}

}
