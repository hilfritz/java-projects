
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
public class TEM_DEMPOATie extends TEM_DEMPOA {
  private itransport.tim.dem.corba.TEM_DEMOperations _delegate;
  private org.omg.PortableServer.POA _poa;

  public TEM_DEMPOATie (final itransport.tim.dem.corba.TEM_DEMOperations _delegate) {
    this._delegate = _delegate;
  }

  public TEM_DEMPOATie (final itransport.tim.dem.corba.TEM_DEMOperations _delegate, 
                              final org.omg.PortableServer.POA _poa) {
    this._delegate = _delegate;
    this._poa = _poa;
  }

  public itransport.tim.dem.corba.TEM_DEMOperations _delegate () {
    return this._delegate;
  }

  public void _delegate (final itransport.tim.dem.corba.TEM_DEMOperations the_delegate) {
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
   *   boolean ID_IP (in long ir_id, in long ip_id, in long long gen_date,
                 in itransport.IPCmdList cmd_list, in long glideRelatedIPFlag);
   * </pre>
   */
  public boolean ID_IP (int ir_id, 
                        int ip_id, 
                        long gen_date, 
                        itransport.structIPCmd[] cmd_list, 
                        int glideRelatedIPFlag) {
    return this._delegate.ID_IP(ir_id, ip_id, gen_date, cmd_list, glideRelatedIPFlag);
  }

}
