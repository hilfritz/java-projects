package itransport.oim.intf.kpe.util.schedule;

import itransport.oim.intf.kpe.util.BeanFactory;
import itransport.oim.intf.kpe.util.Constant;
/**
 * <p>Title: KPE Interface</p>
 * <p>Description: Handing of data transmission</p>
 * <p>Copyright: Copyright (c) 2005</p>
 * <p>Company: ST Electronics(Info-Comm)</p>
 * @author Tao Xuesong
 * @version 1.0
 */

public class ScheduleContainer extends AbstractSchedulor{
  private final static ScheduleContainer container = new ScheduleContainer();

  private ScheduleContainer() {
    super(new TaskFactoryImpl());
  }

  public static ScheduleContainer getInstance(){
    return container;
  }

  /**
   * cancel backend timer thread
   * */
  public void cancel(){
    schedulor.cancel();
  }
}

class TaskFactoryImpl implements TaskFactory{
  /**
   * generate PeriodTask
   *
   * @param key Object
   * @return PeriodTask
   * */
  public PeriodTask factory(Object key) {
    int which = ((Integer)key).intValue();
    PeriodTask task = null;

    switch(which){
      case Constant.TRAVEL_TIME_PERIOD_TASK :
        task = BeanFactory.getTravelPeriodTask();
        break;
      case Constant.LINK_MONITOR_PERIOD_TASK :
        task = BeanFactory.getLinkMonitorPeriodTask();
        break;
      case Constant.MAPPING_UPDATE_PERIOD_TASK :
        task = BeanFactory.getMappingTableMonitorPeriodTask();
        break;
      case Constant.NAMING_SERVICE_PERIOD_TASK :
        task = BeanFactory.getNamingServiceMonitorPeriodTask();
        break;
      case Constant.TRAFFIC_DATA_PERIOD_TASK : // traffic data
        task = BeanFactory.getTrafficDataPeriodTask();
        break;

    }

    AbstractSchedulor.tasks.put(key, task);
    return task;
  }
}
