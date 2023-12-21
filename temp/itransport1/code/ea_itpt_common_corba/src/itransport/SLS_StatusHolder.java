package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SLS_Status
 * <li> <b>Repository Id</b> IDL:itransport/SLS_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct SLS_Status {
  ...
};
 * </pre>
 */
public final class SLS_StatusHolder implements org.omg.CORBA.portable.Streamable {
public itransport.SLS_Status value;

public SLS_StatusHolder () {
}

public SLS_StatusHolder (final itransport.SLS_Status _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.SLS_StatusHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.SLS_StatusHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.SLS_StatusHelper.type();
}
}
