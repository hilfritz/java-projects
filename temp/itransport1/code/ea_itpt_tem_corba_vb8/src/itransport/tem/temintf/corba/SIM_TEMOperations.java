package itransport.tem.temintf.corba;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/sim_temIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::tem::temintf::corba::SIM_TEM
 * <li> <b>Repository Id</b> IDL:itransport/tem/temintf/corba/SIM_TEM:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * interface SIM_TEM {
  ...
};
 * </pre>
 */
public interface SIM_TEMOperations {
  /**
   * <pre>
   *   boolean SI_IP_request (in itransport.structTEMIR inc);
   * </pre>
   */
  public boolean SI_IP_request (itransport.structTEMIR inc);

  /**
   * <pre>
   *   boolean SI_ActionPlanMOE (in long sim_id, in long long sim_end_time,
                            in float ave_speed, in long ave_delay,
                            in long ave_density, in long time_restore_los,
                            in itransport.StringList Road_Name);
   * </pre>
   */
  public boolean SI_ActionPlanMOE (int sim_id, 
                                   long sim_end_time, 
                                   float ave_speed, 
                                   int ave_delay, 
                                   int ave_density, 
                                   int time_restore_los, 
                                   java.lang.String[] Road_Name);

  /**
   * <pre>
   *   boolean SI_EventImpact (in long sim_id, in long long sim_end_time,
                          in float ave_speed, in long ave_delay,
                          in long ave_density,
                          in itransport.StringList Road_Name,
                          in itransport.FloatList Q_Length);
   * </pre>
   */
  public boolean SI_EventImpact (int sim_id, 
                                 long sim_end_time, 
                                 float ave_speed, 
                                 int ave_delay, 
                                 int ave_density, 
                                 java.lang.String[] Road_Name, 
                                 float[] Q_Length);

}
