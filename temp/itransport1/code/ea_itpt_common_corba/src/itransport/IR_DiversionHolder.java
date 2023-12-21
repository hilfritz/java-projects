package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IR_Diversion
 * <li> <b>Repository Id</b> IDL:itransport/IR_Diversion:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct IR_Diversion {
  ...
};
 * </pre>
 */
public final class IR_DiversionHolder implements org.omg.CORBA.portable.Streamable {
public itransport.IR_Diversion value;

public IR_DiversionHolder () {
}

public IR_DiversionHolder (final itransport.IR_Diversion _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.IR_DiversionHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.IR_DiversionHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.IR_DiversionHelper.type();
}
}
