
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
public class SIM_TEMPOATie extends SIM_TEMPOA {
  private itransport.tem.temintf.corba.SIM_TEMOperations _delegate;
  private org.omg.PortableServer.POA _poa;

  public SIM_TEMPOATie (final itransport.tem.temintf.corba.SIM_TEMOperations _delegate) {
    this._delegate = _delegate;
  }

  public SIM_TEMPOATie (final itransport.tem.temintf.corba.SIM_TEMOperations _delegate, 
                              final org.omg.PortableServer.POA _poa) {
    this._delegate = _delegate;
    this._poa = _poa;
  }

  public itransport.tem.temintf.corba.SIM_TEMOperations _delegate () {
    return this._delegate;
  }

  public void _delegate (final itransport.tem.temintf.corba.SIM_TEMOperations the_delegate) {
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
   *   boolean SI_IP_request (in itransport.structTEMIR inc);
   * </pre>
   */
  public boolean SI_IP_request (itransport.structTEMIR inc) {
    return this._delegate.SI_IP_request(inc);
  }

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
                                   java.lang.String[] Road_Name) {
    return this._delegate.SI_ActionPlanMOE(sim_id, sim_end_time, ave_speed, ave_delay, 
                                           ave_density, time_restore_los, Road_Name);
  }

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
                                 float[] Q_Length) {
    return this._delegate.SI_EventImpact(sim_id, sim_end_time, ave_speed, ave_delay, 
                                         ave_density, Road_Name, Q_Length);
  }

}
