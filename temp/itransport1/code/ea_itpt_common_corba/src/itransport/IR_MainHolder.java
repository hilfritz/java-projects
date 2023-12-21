package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IR_Main
 * <li> <b>Repository Id</b> IDL:itransport/IR_Main:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct IR_Main {
  ...
};
 * </pre>
 */
public final class IR_MainHolder implements org.omg.CORBA.portable.Streamable {
public itransport.IR_Main value;

public IR_MainHolder () {
}

public IR_MainHolder (final itransport.IR_Main _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.IR_MainHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.IR_MainHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.IR_MainHelper.type();
}
}
