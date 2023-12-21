package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IR_SlowTraffic
 * <li> <b>Repository Id</b> IDL:itransport/IR_SlowTraffic:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct IR_SlowTraffic {
  ...
};
 * </pre>
 */
public final class IR_SlowTrafficHolder implements org.omg.CORBA.portable.Streamable {
public itransport.IR_SlowTraffic value;

public IR_SlowTrafficHolder () {
}

public IR_SlowTrafficHolder (final itransport.IR_SlowTraffic _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.IR_SlowTrafficHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.IR_SlowTrafficHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.IR_SlowTrafficHelper.type();
}
}
