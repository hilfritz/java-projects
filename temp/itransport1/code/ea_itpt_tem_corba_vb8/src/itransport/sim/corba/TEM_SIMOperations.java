package itransport.sim.corba;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/tem_simIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::sim::corba::TEM_SIM
 * <li> <b>Repository Id</b> IDL:itransport/sim/corba/TEM_SIM:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * interface TEM_SIM {
  ...
};
 * </pre>
 */
public interface TEM_SIMOperations {
  /**
   * <pre>
   *   boolean IS_IP (in long ir_id, in long ip_id, in long long gen_date,
                 in itransport.IPCmdList cmd_list, in long glideRelatedIPFlag);
   * </pre>
   */
  public boolean IS_IP (int ir_id, 
                        int ip_id, 
                        long gen_date, 
                        itransport.structIPCmd[] cmd_list, 
                        int glideRelatedIPFlag);

  /**
   * <pre>
   *   boolean IS_MSIMRequest (in long req_id, in string req_type,
                          in long long start_time, in long duration,
                          in long Range_length, in string linkid_list,
                          in string irlength_list,
                          in string disttoupnode_list, in string zoneid_list,
                          in itransport.sim.SIMIRList inc_list,
                          in itransport.sim.SIMIRIPList tem_ip_list);
   * </pre>
   */
  public boolean IS_MSIMRequest (int req_id, 
                                 java.lang.String req_type, 
                                 long start_time, 
                                 int duration, 
                                 int Range_length, 
                                 java.lang.String linkid_list, 
                                 java.lang.String irlength_list, 
                                 java.lang.String disttoupnode_list, 
                                 java.lang.String zoneid_list, 
                                 itransport.structSIMIR[] inc_list, 
                                 itransport.sim.structSIMIRIP[] tem_ip_list);

  /**
   * <pre>
   *   boolean IS_SIMRequest (in long req_id, in string req_type,
                         in long long start_time, in long duration,
                         in long Range_length, in string linkid_list,
                         in string irlength_list, in string disttoupnode_list,
                         in string zoneid_list, in itransport.structSIMIR inc,
                         in itransport.IPCmdList tem_ip);
   * </pre>
   */
  public boolean IS_SIMRequest (int req_id, 
                                java.lang.String req_type, 
                                long start_time, 
                                int duration, 
                                int Range_length, 
                                java.lang.String linkid_list, 
                                java.lang.String irlength_list, 
                                java.lang.String disttoupnode_list, 
                                java.lang.String zoneid_list, 
                                itransport.structSIMIR inc, 
                                itransport.structIPCmd[] tem_ip);

}
