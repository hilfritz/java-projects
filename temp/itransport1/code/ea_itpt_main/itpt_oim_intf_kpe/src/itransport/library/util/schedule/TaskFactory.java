package itransport.library.util.schedule;

/**
 * <p>Title: Itransport library</p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) 2005</p>
 * <p>Company: ST Electronics(Info-Comm)</p>
 * @author Tao Xuesong
 * @version 1.0
 */

public interface TaskFactory {
  /**
   * factory method pattern to create PeriodTask
   *
   * @param key Object
   * @return PeriodTask
   * */
  PeriodTask factory(Object key);
}