package itransport.oim.intf.kpe.formular;

import ITransportKPE.IncidentData;
/**
 * <p>Title: KPE Interface</p>
 * <p>Description: Handing of data transmission</p>
 * This interface is for outside client to use.
 * <p>Copyright: Copyright (c) 2005</p>
 * <p>Company: ST Electronics(Info-Comm)</p>
 * @author Tao Xuesong
 *
 * * Modified by Yang xiaobo at  October 2005
 * @version 1.0
 */

public interface IFormular {
  /**
   * get value based on the object passed in
   *
   * @param incident IncidentData
   * @return float
   * */
  float getValue(IncidentData incident);

  /**
   * get value based on the locationDetail and value passed in
   *
   * @param locationDetail String
   * @param value float
   * @return float
   * */
  float getValue(String locationDetail, float value);
}