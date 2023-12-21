package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::ANE_Status
 * <li> <b>Repository Id</b> IDL:itransport/ANE_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct ANE_Status {
  ...
};
 * </pre>
 */
public final class ANE_StatusHolder implements org.omg.CORBA.portable.Streamable {
public itransport.ANE_Status value;

public ANE_StatusHolder () {
}

public ANE_StatusHolder (final itransport.ANE_Status _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.ANE_StatusHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.ANE_StatusHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.ANE_StatusHelper.type();
}
}
