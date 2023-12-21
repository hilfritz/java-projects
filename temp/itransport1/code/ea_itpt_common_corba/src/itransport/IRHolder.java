package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IR
 * <li> <b>Repository Id</b> IDL:itransport/IR:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct IR {
  ...
};
 * </pre>
 */
public final class IRHolder implements org.omg.CORBA.portable.Streamable {
public itransport.IR value;

public IRHolder () {
}

public IRHolder (final itransport.IR _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.IRHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.IRHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.IRHelper.type();
}
}
