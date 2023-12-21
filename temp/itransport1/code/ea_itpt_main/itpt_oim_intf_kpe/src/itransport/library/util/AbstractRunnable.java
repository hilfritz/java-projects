package itransport.library.util;


/**
 * <p>Title: </p>
 * <p>Description: Itransport and TrafficScan 3 Interface</p>
 * abstract runnable class <p>
 * <p>Copyright: Copyright (c) 2005</p>
 * <p>Company: CET Singapore Technologies</p>
 * @author Tao Xuesong
 * @version 1.0
 */

public abstract class AbstractRunnable implements Runnable{
  private boolean _stop = false;
  private Object lock = new Object();
  private boolean _waiting = false;
  private Object lockWait = new Object();

  /**
   * To stop the current thread by others threads
   * */
  public void stop() {
    synchronized(lock){
      this._stop = true;
    }
  }

  /**
   * make the thread can be restarted
   * */
  public void restart(){
    synchronized(lock){
      this._stop = false;
    }
  }

  /**
   * check the stop status of current thread
   *
   * @return boolean
   * */
  public boolean isStop() {
    synchronized(lock){
      return this._stop;
    }
  }

  /**
   * set the _waiting boolean value
   *
   * @param _wait waiting
   * */
  public void setWaiting(boolean _wait){
    synchronized(lockWait){
      this._waiting = _wait;
    }
  }

  /**
   * get the _waiting boolean value
   *
   * @return boolean
   * */
  public boolean isWaiting(){
    synchronized(lockWait){
      return this._waiting;
    }
  }

  /**
   * make current thread wait
   * */
  public synchronized void startWaiting(){
    if(isWaiting()){
      try {
        wait();
      }catch (InterruptedException ex) {
      }
    }
  }

  /**
   * resume current thread
   * */
  public synchronized void stopWaiting(){
    this.setWaiting(false);
    notifyAll();
  }
}