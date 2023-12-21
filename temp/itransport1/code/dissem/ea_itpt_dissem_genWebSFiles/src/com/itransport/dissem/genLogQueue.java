package com.itransport.dissem;

/**
 * <p>Title: </p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) 2003</p>
 * <p>Company: </p>
 * @author not attributable
 * @version 1.0
 */

/**
 * <p>Title: TI-Hub application</p>
 * <p>Description: This class is used for error message queue in TI-Hub module.</p>
 * <p>Copyright: Copyright (c) 2003</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author: Wang Dongyun
 * @version 1.0
 */

import java.util.LinkedList;

public class genLogQueue
{
  private LinkedList _msg = new LinkedList();

  /** default constructor */
  public genLogQueue()
  {
  }

  /** write the message to the buffer */
  public synchronized void write(Object msg)
  {
    _msg.add(msg);
    if (_msg.size()==1)
    {
      notifyAll();
    }
  }

  /** get the message from the buffer */
  public synchronized Object get()
  {
    if (_msg.size()==0)
    {
      try
      {
        wait();
      }
      catch (InterruptedException e)
      {
      }
    }
    return _msg.removeFirst();
  }

  /** remove the message from the buffer */
  public synchronized void remove()
  {
    try
    {
      _msg.removeFirst();
    }
    catch(Exception e)
    {
      e.printStackTrace();
    }
  }
}