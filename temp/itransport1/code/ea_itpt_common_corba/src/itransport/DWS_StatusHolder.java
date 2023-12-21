package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::DWS_Status
 * <li> <b>Repository Id</b> IDL:itransport/DWS_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct DWS_Status {
  ...
};
 * </pre>
 */
public final class DWS_StatusHolder implements org.omg.CORBA.portable.Streamable {
public itransport.DWS_Status value;

public DWS_StatusHolder () {
}

public DWS_StatusHolder (final itransport.DWS_Status _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.DWS_StatusHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.DWS_StatusHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.DWS_StatusHelper.type();
}
}
