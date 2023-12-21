package itransport.oim.intf.ts.bao;

/**
 * <p>Title: IBAOSystemAlarm</p>
 * <p>Description: Itransport and TrafficScan 3 Interface</p>
 * <p>IBAOSystemAlarm: Interface for implementing business logic of system 
 * generated alarms (link status alarm & no traffic measure data alarm)
 * <p>Copyright: Copyright (c) 2005</p>
 * <p>Company: CET Singapore Technologies</p>
 * @author Tao Xuesong
 * @version 1.1
 * 
 * Version    Date      Author    Remarks
 * --------------------------------------
 * 1.1        20050920  TMY       Renamed ISystemAlarmBAO to IBAOSystemAlarm
 * 1.1        20050920  TMY       Added description to class
 */

public interface IBAOSystemAlarm {
    /**
     * release the alarm passed in
     *
     * @param alarm AbstractSystemAlarm
     * */
    void release(AbstractSystemAlarm alarm);

    /**
     * Open alarm passed in
     *
     * @param alarm AbstractSystemAlarm
     * @exception Exception
     * */
    void open(AbstractSystemAlarm alarm) throws Exception;
}