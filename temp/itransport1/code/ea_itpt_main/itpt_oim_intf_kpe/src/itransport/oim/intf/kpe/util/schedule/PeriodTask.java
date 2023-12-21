package itransport.oim.intf.kpe.util.schedule;

import java.util.Date;
/**
 * <p>Title: KPE Interface</p>
 * <p>Description: Handing of data transmission</p>
 * <p>Copyright: Copyright (c) 2005</p>
 * <p>Company: ST Electronics(Info-Comm)</p>
 * @author Tao Xuesong
 * @version 1.0
 */

public interface PeriodTask {
  /**
   * Execute the task
   */
  void executeTask();

  /**
   * return the time when the task should be started
   * if the start time equals to null or before the current time
   * the task will started immediately
   * @return Date
   */

  Date startTime();



  /**
   * return the length of repeat period in milliseconds
   * @return long
   */
  long period();

  /**
   * check whether the task is expired or not
   *
   * @return boolean
   * */
  boolean isExpired();
}