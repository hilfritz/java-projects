package itransport.oim.intf.ts.server;

import itransport.library.util.AbstractRunnable;
import itransport.oim.intf.ts.cache.BufferTSAlarm;
import itransport.oim.intf.ts.function.IProcessor;
import itransport.oim.intf.ts.util.BeanFactory;
import itransport.oim.intf.ts.util.LogAdapter;

import org.apache.log4j.Logger;

import TS2IT.T_Alarm;

/**
 * <p>Title: RunnableBufferedTSAlarmDispatcher</p>
 * <p>Description: Itransport and TrafficScan 3 Interface</p>
 * RunnableBufferedTSAlarmDispatcher: Runnable interface for checking receive buffer for TS alarms.
 * If the receive buffer is not empty, the first item in the buffer will be retrieved & processed;
 * otherwise, the thread will block until the buffer is not empty</p>
 * <p>Copyright: Copyright (c) 2005</p>
 * <p>Company: CET Singapore Technologies</p>
 * @author Tao Xuesong
 * @version 1.1
 *
 * Version    Date      Author    Remarks
 * --------------------------------------
 * 1.1        20050920  TMY       Renamed CurrentAlarmListener to RunnableBufferedTSAlarmDispatcher
 * 1.1        20050920  TMY       Added description to class
 */

public class RunnableBufferedTSAlarmDispatcher
    extends AbstractRunnable {
    private static Logger log = Logger.getLogger(RunnableBufferedTSAlarmDispatcher.class);

//    private final static String START_MESSAGE = "Start.";
//    private final static String STOP_MESSAGE = "End.";
//    private final static String ERR_MESSAGE = "Error.";
    private BufferTSAlarm _buffer = BufferTSAlarm.getInstance();
    private IProcessor _processor = BeanFactory.getProcessor();
    private long _sleepTime = 1000L;

    public void run() {
        log.info("Thread Start.");

        mainLoop:
        while (true) {
            this.startWaiting();

            T_Alarm alarm = null;
            try {
                alarm = (T_Alarm) _buffer.get();  // thread will block here unless data is available in buffer
                _processor.process(alarm);

                log.debug("Alarm fetched and handled. " + LogAdapter.obj2Str(alarm));

                if (super.isStop()) {
                    break mainLoop;
                }
            }
            catch (Exception ex) {
                log.error("Error.", ex);
                this.rollback(alarm);
            }

            try {
                Thread.sleep(_sleepTime);
            }
            catch (InterruptedException interrupted) {
                log.warn("Sleep interrupted.");
            }
        }
        log.info("Thread End.");
    }

    /**
     * rollback
     *
     * @param alarm T_Alarm
     * */
    private void rollback(T_Alarm alarm) {
        _buffer.addFirst(alarm);
    }
}