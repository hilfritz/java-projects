package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::DWP_Status
 * <li> <b>Repository Id</b> IDL:itransport/DWP_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct DWP_Status {
  ...
};
 * </pre>
 */
public final class DWP_StatusHolder implements org.omg.CORBA.portable.Streamable {
public itransport.DWP_Status value;

public DWP_StatusHolder () {
}

public DWP_StatusHolder (final itransport.DWP_Status _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.DWP_StatusHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.DWP_StatusHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.DWP_StatusHelper.type();
}
}
