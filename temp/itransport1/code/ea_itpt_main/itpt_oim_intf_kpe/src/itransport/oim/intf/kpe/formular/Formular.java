package itransport.oim.intf.kpe.formular;

import ITransportKPE.IncidentData;
/**
 * <p>Title: KPE Interface</p>
 * <p>Description: Handing of data transmission</p>
 * <p>Copyright: Copyright (c) 2005</p>
 * <p>Company: ST Electronics(Info-Comm)</p>
 * @author Tao Xuesong
 * @version 1.0
 *
 * Modified by Yang xiaobo at  October 2005
 */

public class Formular implements IFormular {

  /**
   * get value based on the object passed in
   *
   * @param incident IncidentData
   * @return float
   * */
  public float getValue(IncidentData incident){
    return Calculator.calculate(incident.locationDetail, incident.congEndPointKm);
  }

  /**
   * get value based on the locationDetail and value passed in
   *
   * @param locationDetail String
   * @param value float
   * @return float
   * */
  public float getValue(String locationDetail, float value){
    return Calculator.calculate(locationDetail, value);
  }
}