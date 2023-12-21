package itransport.sim.corba;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "ifm_simIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::sim::corba::IFM_SIM
 * <li> <b>Repository Id</b> IDL:itransport/sim/corba/IFM_SIM:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * interface IFM_SIM {
  ...
};
 * </pre>
 */
public final class IFM_SIMHolder implements org.omg.CORBA.portable.Streamable {
public itransport.sim.corba.IFM_SIM value;

public IFM_SIMHolder () {
}

public IFM_SIMHolder (final itransport.sim.corba.IFM_SIM _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.sim.corba.IFM_SIMHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.sim.corba.IFM_SIMHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.sim.corba.IFM_SIMHelper.type();
}
}
