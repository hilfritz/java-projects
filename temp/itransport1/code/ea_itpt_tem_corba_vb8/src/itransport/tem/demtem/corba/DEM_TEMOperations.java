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
public interface DEM_TEMOperations {
  /**
   * <pre>
   *   boolean DI_AppUpgrade (in string destination,
                         in itransport.OctetList appFile);
   * </pre>
   */
  public boolean DI_AppUpgrade (java.lang.String destination, 
                                byte[] appFile);

  /**
   * <pre>
   *   boolean DI_Get_PptyFile (in string fileName,
                           out itransport.OctetList pptyFile);
   * </pre>
   */
  public boolean DI_Get_PptyFile (java.lang.String fileName, 
                                  itransport.OctetListHolder pptyFile);

  /**
   * <pre>
   *   boolean DI_Get_System_Info (in short interval,
                              out itransport.sysaw.corba.SysInfo sysInfo);
   * </pre>
   */
  public boolean DI_Get_System_Info (short interval, 
                                     itransport.SysInfoHolder sysInfo);

  /**
   * <pre>
   *   boolean DI_Reload_Property_File (in string fileName,
                                   in itransport.OctetList pptyFile);
   * </pre>
   */
  public boolean DI_Reload_Property_File (java.lang.String fileName, 
                                          byte[] pptyFile);

  /**
   * <pre>
   *   boolean DI_Need_IP (in boolean flag);
   * </pre>
   */
  public boolean DI_Need_IP (boolean flag);

  /**
   * <pre>
   *   long DI_IP_Manual (in boolean manaul, in long ir_id);
   * </pre>
   */
  public int DI_IP_Manual (boolean manaul, 
                           int ir_id);

  /**
   * <pre>
   *   boolean DI_Ping ();
   * </pre>
   */
  public boolean DI_Ping ();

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
                                  itransport.structIPCmd[] ap_list);

  /**
   * <pre>
   *   boolean DI_IRList_Update (in itransport.TEMIRList inc);
   * </pre>
   */
  public boolean DI_IRList_Update (itransport.structTEMIR[] inc);

  /**
   * <pre>
   *   boolean DI_IRList_New (in itransport.TEMIRList inc);
   * </pre>
   */
  public boolean DI_IRList_New (itransport.structTEMIR[] inc);

  /**
   * <pre>
   *   boolean DI_IR_Finish (in long ir_id);
   * </pre>
   */
  public boolean DI_IR_Finish (int ir_id);

  /**
   * <pre>
   *   boolean DI_IR_Update (in itransport.structTEMIR inc);
   * </pre>
   */
  public boolean DI_IR_Update (itransport.structTEMIR inc);

  /**
   * <pre>
   *   boolean DI_IR_New (in itransport.structTEMIR inc);
   * </pre>
   */
  public boolean DI_IR_New (itransport.structTEMIR inc);

  /**
   * <pre>
   *   boolean DI_GLIDE_DS (in long long time, in string region_name,
                       in itransport.IntList sa_no, in itransport.IntList ds);
   * </pre>
   */
  public boolean DI_GLIDE_DS (long time, 
                              java.lang.String region_name, 
                              int[] sa_no, 
                              int[] ds);

}
