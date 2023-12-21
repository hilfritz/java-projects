package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::CLS_Status
 * <li> <b>Repository Id</b> IDL:itransport/CLS_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct CLS_Status {
  ...
};
 * </pre>
 */
public final class CLS_StatusHolder implements org.omg.CORBA.portable.Streamable {
public itransport.CLS_Status value;

public CLS_StatusHolder () {
}

public CLS_StatusHolder (final itransport.CLS_Status _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.CLS_StatusHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.CLS_StatusHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.CLS_StatusHelper.type();
}
}
