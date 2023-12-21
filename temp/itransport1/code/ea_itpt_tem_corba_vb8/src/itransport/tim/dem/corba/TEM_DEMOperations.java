package itransport.tim.dem.corba;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/tem_demIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::tim::dem::corba::TEM_DEM
 * <li> <b>Repository Id</b> IDL:itransport/tim/dem/corba/TEM_DEM:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * interface TEM_DEM {
  ...
};
 * </pre>
 */
public interface TEM_DEMOperations {
  /**
   * <pre>
   *   boolean ID_IP (in long ir_id, in long ip_id, in long long gen_date,
                 in itransport.IPCmdList cmd_list, in long glideRelatedIPFlag);
   * </pre>
   */
  public boolean ID_IP (int ir_id, 
                        int ip_id, 
                        long gen_date, 
                        itransport.structIPCmd[] cmd_list, 
                        int glideRelatedIPFlag);

}
