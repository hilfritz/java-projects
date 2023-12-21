package itransport.sim;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/tem_simIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::sim::SIMIRList
 * <li> <b>Repository Id</b> IDL:itransport/sim/SIMIRList:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.structSIMIR&gt SIMIRList;
 * </pre>
 */
public final class SIMIRListHolder implements org.omg.CORBA.portable.Streamable {
public itransport.structSIMIR[] value;

public SIMIRListHolder () {
}

public SIMIRListHolder (final itransport.structSIMIR[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.sim.SIMIRListHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.sim.SIMIRListHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.sim.SIMIRListHelper.type();
}
}
