package itransport.oim.intf.kpe.formular;

import itransport.oim.intf.kpe.IEngine;
/**
 * <p>Title: KPE Interface</p>
 * <p>Description: Handing of data transmission</p>
 * <p>Copyright: Copyright (c) 2005</p>
 * <p>Company: ST Electronics(Info-Comm)</p>
 * @author Tao Xuesong
 * @version 1.0
 */

public interface IFormularEngine extends IEngine{
  /**
   * get Template based on the different key passed in
   *
   * @param key String template's key
   * @return Template
   * */
  Template getTemplate(String key);
}