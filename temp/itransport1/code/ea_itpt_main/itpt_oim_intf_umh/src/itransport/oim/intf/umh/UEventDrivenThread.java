package itransport.oim.intf.umh;

/**
 * <p>Title: UMH Interface - UEventDrivenThread</p>
 * <p>Description: Parent class for UEventThread_UIDupAlarmList, UEventThread_UIFTPRetry, UEventThread_UISMS, UEventThread_UIWO and UPeriodicTaskManager</p>
 * <p>Copyright: Copyright (c) 2004</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author Tok Meng Yong
 * @version 3.2
 */

abstract class UEventDrivenThread extends UPersistentThread {
	
    public UEventDrivenThread() {
        super();
    }

    @Override
	protected long getWaitTime() {
        return 0;
    }

    @Override
	protected long getWaitTime(long startMark, long endMark) {
        return getWaitTime();
    }

    @Override
	abstract void performTask();
}