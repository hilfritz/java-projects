package itransport.oim.intf.umh;

import java.util.Vector;

/**
 * <p>Title: UMH Interface - UPersistentThread</p>
 * <p>Description: Base class for all thread classes. Provide functionalities for pausing/resuming a thread</p>
 * <p>Copyright: Copyright (c) 2004</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author Tok Meng Yong
 * @version 6.1.1
 *
 * Version    Date      Author  Remarks
 * ------------------------------------
 * 5.2        20050426  TMY     Log exception stack trace to file
 * 5.5        20050513  TMY     Suppress logging of InterruptedException when thread is notified
 * 5.5.1      20050609  TMY     Ensure thread is null before creating a new instance of the thread
 * 6.1.1      20051111  TMY     Removed 'Synchronized' specifier for stopThread method (to prevent deadlock when attempting to stop a UPersistentThread thd1 from another UPersistentThread thd2 while thd1 is waiting/sleeping)
 */

abstract class UPersistentThread implements Runnable {
    protected ULogger _log = ULogger.getLogger(this.getClass());
    protected String _clName = "";
    protected boolean _ready = false;
    protected boolean _suspended = true;
    protected boolean _pause = false;
    protected boolean _callback = false;
    protected boolean _taskCompleted = false;
    protected boolean _taskStatus = false;  // return true for successful completion of task
    protected long _startMark = 0;
    protected long _endMark = 0;

    protected Thread _thread = null;
    protected Vector _taskQueue = null;

    public UPersistentThread() {
        _clName = this.getClass().getName();
        _taskQueue = new Vector();
    }

    // [20050513] TMY: suppress logging of InterruptedException when thread is notified
    @Override
	public void run() {
        while (_ready) {
            try {
                synchronized (this) {
                    if (_suspended)
                        wait(getWaitTime());
                    _suspended = true;

                    if (! _pause) {
                        _startMark = getCurrentTime();
                        performTask();
                        if (_callback) {
                            _taskCompleted = true;
                            notify();
                        }
                        _endMark = getCurrentTime();
                    }

                    while (_pause)
                        wait();
                }
            }
            catch (InterruptedException ex) {
                // [20050426] TMY: log exception stack trace
                //ULogger.exception(ex);
            }
        }
    }

    public synchronized void startThread(boolean startSuspended) {
        // start thread only if it has not been started yet, or when it is no longer running (thread death)
        if ((_thread == null) || (!_thread.isAlive())) {
            _ready = true;
            _suspended = startSuspended;
            _pause = false;
            _callback = false;
            _taskCompleted = false;

            // [20050609] TMY: ensure thread instance is null before creating new instance
            if (_thread != null) {
                _ready = false;
                _thread.interrupt();
            }
            _thread = null;

            _thread = new Thread(this, _clName);
            _thread.start();
        }
    }

    // [20051111] TMY: Removed 'Synchronized' specifier for method (to prevent deadlock when attempting to stop a UPersistentThread thd1 from another UPersistentThread thd2 while thd1 is waiting/sleeping)
    public /*synchronized*/ void stopThread() {
        // stop thread only if it is still alive
        if ((_thread != null)/* && (_thread.isAlive())*/) {
            _ready = false;
            _suspended = false;
            _pause = false;
            _thread.interrupt();
        }
    }

    public synchronized void pauseThread() {
        // pause will only take effect before/after a task is executed
        // if pause is invoked during task execution, pausing will be deferred to after task execution
        if ((_thread != null) && (_thread.isAlive()))
            _pause = true;
    }

    public synchronized void resumeThread() {
        if ((_thread != null) && (_thread.isAlive()) && (_pause)) {
            _pause = false;
            notify();
        }
    }

    protected long getCurrentTime() {
        return System.currentTimeMillis();
    }

    protected synchronized int addNewTask(Task task, boolean callback) {
        _callback = callback;
        // return index of insertion into the task queue
        _taskQueue.addElement(task);
        return (_taskQueue.size() - 1);
    }

    // [20050513] TMY: suppress logging of InterruptedException when thread is notified
    protected synchronized Task startTask(int queueIndex) {
        if (!_pause) {
            _taskCompleted = false;
            _suspended = false;
            notify();

            if (_callback) {
                try {
                    while (!_taskCompleted) {
                        wait();
                    }
                }
                catch (InterruptedException ex) {
                    // [20050426] TMY: log exception stack trace
                    //ULogger.exception(ex);
                }
                _taskCompleted = true;
            }

            Task task = (Task) _taskQueue.get(queueIndex);
            clearTaskQueue();
            return task;
        }
        else
            return null;
    }

    protected synchronized void clearTaskQueue() {
        for (int i = 0; i < _taskQueue.size(); i++) {
            Task task = (Task) _taskQueue.get(i);
            if (task.taskCompleted)
                _taskQueue.remove(i);
        }
    }

    abstract long getWaitTime();
    abstract long getWaitTime(long startMark, long endMark);
    abstract void performTask();
}


// Structure of task
class Task {
    public int taskCode = 0;
    public String taskDescription = "";

    public boolean taskResultBoolean = false;
    public int taskResultInt = 0;
    public long taskResultLong = 0;
    public short taskResultShort = 0;
    public String taskResultString = "";

    public boolean taskCompleted = false;

    public boolean taskException = false;
    public String taskExceptionDesc = "";

    public Task(int newTaskCode) {
        taskCode = newTaskCode;
    }

    public Task(int newTaskCode, String newTaskDesc) {
        taskCode = newTaskCode;
        taskDescription = newTaskDesc;
    }
}