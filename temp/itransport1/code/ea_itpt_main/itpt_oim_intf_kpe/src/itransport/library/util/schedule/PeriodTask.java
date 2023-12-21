package itransport.library.util.schedule;

import java.util.Date;

/**
 * <p>Title: Itransport library</p>
 * <p>Description: </p>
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
   * return the time when the task should started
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
   * Tell the container if the task is expired. this function will be called
   * before each execution
   * @return boolean
   */
  boolean isExpired();
}
