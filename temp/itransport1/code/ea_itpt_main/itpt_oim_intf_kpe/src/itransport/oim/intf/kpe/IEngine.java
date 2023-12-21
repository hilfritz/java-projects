package itransport.oim.intf.kpe;

/**
 * <p>Title: KPE Interface</p>
 * <p>Description: Handing of data transmission</p>
 * <p>Copyright: Copyright (c) 2005</p>
 * <p>Company: ST Electronics(Info-Comm)</p>
 * @author Tao Xuesong
 * @version 1.0
 */

public interface IEngine {
  /**
   * check whether engine is started
   *
   * @return boolean
   * */
  boolean isStarted();

  /**
   * start engine
   * */
  void start();

  /**
   * stop engine
   * */
  void stop();
}