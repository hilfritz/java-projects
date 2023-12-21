package itransport.oim.intf.kpe.util.schedule;

/**
 * <p>Title: KPE Interface</p>
 * <p>Description: Handing of data transmission</p>
 * <p>Copyright: Copyright (c) 2005</p>
 * <p>Company: ST Electronics(Info-Comm)</p>
 * @author Tao Xuesong
 * @version 1.0
 */

public interface TaskFactory {
  /**
   * generate PeriodTask based on the passed key
   *
   * @param key Object
   * @return PeriodTask
   * */
  PeriodTask factory(Object key);
}