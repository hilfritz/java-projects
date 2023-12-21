package itransport.sim;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/tem_simIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::sim::SIMIRIPList
 * <li> <b>Repository Id</b> IDL:itransport/sim/SIMIRIPList:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.sim.structSIMIRIP&gt SIMIRIPList;
 * </pre>
 */
public final class SIMIRIPListHolder implements org.omg.CORBA.portable.Streamable {
public itransport.sim.structSIMIRIP[] value;

public SIMIRIPListHolder () {
}

public SIMIRIPListHolder (final itransport.sim.structSIMIRIP[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.sim.SIMIRIPListHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.sim.SIMIRIPListHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.sim.SIMIRIPListHelper.type();
}
}
