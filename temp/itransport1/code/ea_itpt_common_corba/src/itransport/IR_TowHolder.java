package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IR_Tow
 * <li> <b>Repository Id</b> IDL:itransport/IR_Tow:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct IR_Tow {
  ...
};
 * </pre>
 */
public final class IR_TowHolder implements org.omg.CORBA.portable.Streamable {
public itransport.IR_Tow value;

public IR_TowHolder () {
}

public IR_TowHolder (final itransport.IR_Tow _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.IR_TowHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.IR_TowHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.IR_TowHelper.type();
}
}
