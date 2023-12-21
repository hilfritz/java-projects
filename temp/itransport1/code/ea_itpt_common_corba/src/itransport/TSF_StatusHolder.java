package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::TSF_Status
 * <li> <b>Repository Id</b> IDL:itransport/TSF_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct TSF_Status {
  ...
};
 * </pre>
 */
public final class TSF_StatusHolder implements org.omg.CORBA.portable.Streamable {
public itransport.TSF_Status value;

public TSF_StatusHolder () {
}

public TSF_StatusHolder (final itransport.TSF_Status _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.TSF_StatusHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.TSF_StatusHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.TSF_StatusHelper.type();
}
}
