package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::TMP_Status
 * <li> <b>Repository Id</b> IDL:itransport/TMP_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct TMP_Status {
  ...
};
 * </pre>
 */
public final class TMP_StatusHolder implements org.omg.CORBA.portable.Streamable {
public itransport.TMP_Status value;

public TMP_StatusHolder () {
}

public TMP_StatusHolder (final itransport.TMP_Status _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.TMP_StatusHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.TMP_StatusHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.TMP_StatusHelper.type();
}
}
