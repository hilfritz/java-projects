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
public final class TEM_SIMHolder implements org.omg.CORBA.portable.Streamable {
public itransport.sim.corba.TEM_SIM value;

public TEM_SIMHolder () {
}

public TEM_SIMHolder (final itransport.sim.corba.TEM_SIM _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.sim.corba.TEM_SIMHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.sim.corba.TEM_SIMHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.sim.corba.TEM_SIMHelper.type();
}
}
