package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::TBF_Status
 * <li> <b>Repository Id</b> IDL:itransport/TBF_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct TBF_Status {
  ...
};
 * </pre>
 */
public final class TBF_StatusHolder implements org.omg.CORBA.portable.Streamable {
public itransport.TBF_Status value;

public TBF_StatusHolder () {
}

public TBF_StatusHolder (final itransport.TBF_Status _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.TBF_StatusHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.TBF_StatusHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.TBF_StatusHelper.type();
}
}
