package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::TMS_Status
 * <li> <b>Repository Id</b> IDL:itransport/TMS_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct TMS_Status {
  ...
};
 * </pre>
 */
public final class TMS_StatusHolder implements org.omg.CORBA.portable.Streamable {
public itransport.TMS_Status value;

public TMS_StatusHolder () {
}

public TMS_StatusHolder (final itransport.TMS_Status _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.TMS_StatusHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.TMS_StatusHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.TMS_StatusHelper.type();
}
}
