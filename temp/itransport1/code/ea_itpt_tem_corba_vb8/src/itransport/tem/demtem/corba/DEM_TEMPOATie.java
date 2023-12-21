
package itransport.tem.demtem.corba;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/dem_temIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::tem::demtem::corba::DEM_TEM
 * <li> <b>Repository Id</b> IDL:itransport/tem/demtem/corba/DEM_TEM:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * interface DEM_TEM {
  ...
};
 * </pre>
 */
public class DEM_TEMPOATie extends DEM_TEMPOA {
  private itransport.tem.demtem.corba.DEM_TEMOperations _delegate;
  private org.omg.PortableServer.POA _poa;

  public DEM_TEMPOATie (final itransport.tem.demtem.corba.DEM_TEMOperations _delegate) {
    this._delegate = _delegate;
  }

  public DEM_TEMPOATie (final itransport.tem.demtem.corba.DEM_TEMOperations _delegate, 
                              final org.omg.PortableServer.POA _poa) {
    this._delegate = _delegate;
    this._poa = _poa;
  }

  public itransport.tem.demtem.corba.DEM_TEMOperations _delegate () {
    return this._delegate;
  }

  public void _delegate (final itransport.tem.demtem.corba.DEM_TEMOperations the_delegate) {
    this._delegate = the_delegate;
  }

  public org.omg.PortableServer.POA _default_POA () {
    if (_poa != null) {
      return _poa;
    } 
    else {
      return super._default_POA();
    }
  }

  /**
   * <pre>
   *   boolean DI_AppUpgrade (in string destination,
                         in itransport.OctetList appFile);
   * </pre>
   */
  public boolean DI_AppUpgrade (java.lang.String destination, 
                                byte[] appFile) {
    return this._delegate.DI_AppUpgrade(destination, appFile);
  }

  /**
   * <pre>
   *   boolean DI_Get_PptyFile (in string fileName,
                           out itransport.OctetList pptyFile);
   * </pre>
   */
  public boolean DI_Get_PptyFile (java.lang.String fileName, 
                                  itransport.OctetListHolder pptyFile) {
    return this._delegate.DI_Get_PptyFile(fileName, pptyFile);
  }

  /**
   * <pre>
   *   boolean DI_Get_System_Info (in short interval,
                              out itransport.sysaw.corba.SysInfo sysInfo);
   * </pre>
   */
  public boolean DI_Get_System_Info (short interval, 
                                     itransport.SysInfoHolder sysInfo) {
    return this._delegate.DI_Get_System_Info(interval, sysInfo);
  }

  /**
   * <pre>
   *   boolean DI_Reload_Property_File (in string fileName,
                                   in itransport.OctetList pptyFile);
   * </pre>
   */
  public boolean DI_Reload_Property_File (java.lang.String fileName, 
                                          byte[] pptyFile) {
    return this._delegate.DI_Reload_Property_File(fileName, pptyFile);
  }

  /**
   * <pre>
   *   boolean DI_Need_IP (in boolean flag);
   * </pre>
   */
  public boolean DI_Need_IP (boolean flag) {
    return this._delegate.DI_Need_IP(flag);
  }

  /**
   * <pre>
   *   long DI_IP_Manual (in boolean manaul, in long ir_id);
   * </pre>
   */
  public int DI_IP_Manual (boolean manaul, 
                           int ir_id) {
    return this._delegate.DI_IP_Manual(manaul, ir_id);
  }

  /**
   * <pre>
   *   boolean DI_Ping ();
   * </pre>
   */
  public boolean DI_Ping () {
    return this._delegate.DI_Ping();
  }

  /**
   * <pre>
   *   boolean DI_Activated_IP (in long ir_id, in long ip_id,
                           in long long activated_date,
                           in itransport.IPCmdList ap_list);
   * </pre>
   */
  public boolean DI_Activated_IP (int ir_id, 
                                  int ip_id, 
                                  long activated_date, 
                                  itransport.structIPCmd[] ap_list) {
    return this._delegate.DI_Activated_IP(ir_id, ip_id, activated_date, ap_list);
  }

  /**
   * <pre>
   *   boolean DI_IRList_Update (in itransport.TEMIRList inc);
   * </pre>
   */
  public boolean DI_IRList_Update (itransport.structTEMIR[] inc) {
    return this._delegate.DI_IRList_Update(inc);
  }

  /**
   * <pre>
   *   boolean DI_IRList_New (in itransport.TEMIRList inc);
   * </pre>
   */
  public boolean DI_IRList_New (itransport.structTEMIR[] inc) {
    return this._delegate.DI_IRList_New(inc);
  }

  /**
   * <pre>
   *   boolean DI_IR_Finish (in long ir_id);
   * </pre>
   */
  public boolean DI_IR_Finish (int ir_id) {
    return this._delegate.DI_IR_Finish(ir_id);
  }

  /**
   * <pre>
   *   boolean DI_IR_Update (in itransport.structTEMIR inc);
   * </pre>
   */
  public boolean DI_IR_Update (itransport.structTEMIR inc) {
    return this._delegate.DI_IR_Update(inc);
  }

  /**
   * <pre>
   *   boolean DI_IR_New (in itransport.structTEMIR inc);
   * </pre>
   */
  public boolean DI_IR_New (itransport.structTEMIR inc) {
    return this._delegate.DI_IR_New(inc);
  }

  /**
   * <pre>
   *   boolean DI_GLIDE_DS (in long long time, in string region_name,
                       in itransport.IntList sa_no, in itransport.IntList ds);
   * </pre>
   */
  public boolean DI_GLIDE_DS (long time, 
                              java.lang.String region_name, 
                              int[] sa_no, 
                              int[] ds) {
    return this._delegate.DI_GLIDE_DS(time, region_name, sa_no, ds);
  }

}
