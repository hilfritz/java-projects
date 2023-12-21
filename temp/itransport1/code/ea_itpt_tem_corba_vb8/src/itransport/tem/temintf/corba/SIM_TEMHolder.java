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
public final class SIM_TEMHolder implements org.omg.CORBA.portable.Streamable {
public itransport.tem.temintf.corba.SIM_TEM value;

public SIM_TEMHolder () {
}

public SIM_TEMHolder (final itransport.tem.temintf.corba.SIM_TEM _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.tem.temintf.corba.SIM_TEMHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.tem.temintf.corba.SIM_TEMHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.tem.temintf.corba.SIM_TEMHelper.type();
}
}
