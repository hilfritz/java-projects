package itransport.oim.intf.jeyes;

import java.util.HashMap;
import java.util.Map;

/**
 * <p>Title: </p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) 2004</p>
 * <p>Company: </p>
 * @author Chen Gang
 * @version 1.0
 */

public class AlarmBuffer {
  private Map _map=new HashMap();

  synchronized public void add(AlarmItem alarm){
    _map.put(alarm.getID(),alarm);
  }

  public synchronized void remove(AlarmItem alarm){
    _map.remove(alarm.getID());
  }

  public synchronized AlarmItem[] getAll(){
    return (AlarmItem[])_map.values().toArray(new AlarmItem[0]);
  }

  public AlarmBuffer() {
  }

}
