package itransport.oim.intf.umh;

import java.util.Vector;

/**
 * <p>Title: UMH Interface - UMemoryBuffer</p>
 * <p>Description: Base class for non-persistent FIFO storage in memory</p>
 * <p>Copyright: Copyright (c) 2004</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author Tok Meng Yong
 * @version 3.2
 */

public class UMemoryBuffer extends Vector {
    protected static String _clName = "";
    protected static String _pkgName = "";

    public void put(Object obj) {
        this.addElement(obj);
    }

    protected Object getItem() {
        return this.remove(0);
    }

    protected Object peekItem() {
        return this.firstElement();
    }

    @Override
	protected void removeRange(int fromIndex, int toIndex) {
        super.removeRange(fromIndex, toIndex);
    }
}