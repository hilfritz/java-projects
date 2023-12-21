package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::WCS_Status
 * <li> <b>Repository Id</b> IDL:itransport/WCS_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct WCS_Status {
  ...
};
 * </pre>
 */
public final class WCS_StatusHolder implements org.omg.CORBA.portable.Streamable {
public itransport.WCS_Status value;

public WCS_StatusHolder () {
}

public WCS_StatusHolder (final itransport.WCS_Status _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.WCS_StatusHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.WCS_StatusHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.WCS_StatusHelper.type();
}
}
