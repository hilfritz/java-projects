package itransport.oim.intf.kpe.util;

/**
 * <p>Title: KPE Interface</p>
 * <p>Description: Handing of data transmission</p>
 * <p>Copyright: Copyright (c) 2005</p>
 * <p>Company: ST Electronics(Info-Comm)</p>
 * @author Tao Xuesong
 * @version 1.0
 */

public final class LockFactory {
  private LockFactory(){}
  private final static Object itNamingServiceLock = new Object();
  private final static Object itORBLock = new Object();
  private final static Object lock = new Object();
  private final static Object timerLock = new Object();
  private final static Object bufferLock = new Object();
  private final static Object kpeORBLock = new Object();
  private final static Object kpeTimeoutLock = new Object();
  private final static Object oieTimeoutLock = new Object();

  public static Object getLock(){ return lock; }
  public static Object getTimerLock(){ return timerLock; }
  public static Object getITNamingServiceLock(){ return itNamingServiceLock; }
  public static Object getITORBLock(){ return itORBLock; }
  public static Object getBufferLock(){ return bufferLock; }
  public static Object getKPEORBLock() { return kpeORBLock; }
  public static Object getKPETimeoutLock() { return kpeTimeoutLock; }
  public static Object getOIETimeoutLock(){ return oieTimeoutLock; }
}