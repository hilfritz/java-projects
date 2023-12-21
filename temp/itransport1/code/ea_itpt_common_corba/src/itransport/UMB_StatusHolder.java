package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::UMB_Status
 * <li> <b>Repository Id</b> IDL:itransport/UMB_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct UMB_Status {
  ...
};
 * </pre>
 */
public final class UMB_StatusHolder implements org.omg.CORBA.portable.Streamable {
public itransport.UMB_Status value;

public UMB_StatusHolder () {
}

public UMB_StatusHolder (final itransport.UMB_Status _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.UMB_StatusHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.UMB_StatusHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.UMB_StatusHelper.type();
}
}
