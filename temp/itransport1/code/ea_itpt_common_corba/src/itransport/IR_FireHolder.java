package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IR_Fire
 * <li> <b>Repository Id</b> IDL:itransport/IR_Fire:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct IR_Fire {
  ...
};
 * </pre>
 */
public final class IR_FireHolder implements org.omg.CORBA.portable.Streamable {
public itransport.IR_Fire value;

public IR_FireHolder () {
}

public IR_FireHolder (final itransport.IR_Fire _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.IR_FireHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.IR_FireHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.IR_FireHelper.type();
}
}
