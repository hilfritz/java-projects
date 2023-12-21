package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::TID_Status
 * <li> <b>Repository Id</b> IDL:itransport/TID_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct TID_Status {
  ...
};
 * </pre>
 */
public final class TID_StatusHolder implements org.omg.CORBA.portable.Streamable {
public itransport.TID_Status value;

public TID_StatusHolder () {
}

public TID_StatusHolder (final itransport.TID_Status _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.TID_StatusHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.TID_StatusHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.TID_StatusHelper.type();
}
}
