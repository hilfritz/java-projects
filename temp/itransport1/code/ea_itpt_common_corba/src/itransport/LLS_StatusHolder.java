package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::LLS_Status
 * <li> <b>Repository Id</b> IDL:itransport/LLS_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct LLS_Status {
  ...
};
 * </pre>
 */
public final class LLS_StatusHolder implements org.omg.CORBA.portable.Streamable {
public itransport.LLS_Status value;

public LLS_StatusHolder () {
}

public LLS_StatusHolder (final itransport.LLS_Status _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.LLS_StatusHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.LLS_StatusHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.LLS_StatusHelper.type();
}
}
