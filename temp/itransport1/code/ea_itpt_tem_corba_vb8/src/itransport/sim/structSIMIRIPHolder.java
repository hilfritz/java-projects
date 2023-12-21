package itransport.sim;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/tem_simIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::sim::structSIMIRIP
 * <li> <b>Repository Id</b> IDL:itransport/sim/structSIMIRIP:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct structSIMIRIP {
  ...
};
 * </pre>
 */
public final class structSIMIRIPHolder implements org.omg.CORBA.portable.Streamable {
public itransport.sim.structSIMIRIP value;

public structSIMIRIPHolder () {
}

public structSIMIRIPHolder (final itransport.sim.structSIMIRIP _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.sim.structSIMIRIPHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.sim.structSIMIRIPHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.sim.structSIMIRIPHelper.type();
}
}
