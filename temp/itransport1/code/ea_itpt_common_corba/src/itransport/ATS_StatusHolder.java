package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::ATS_Status
 * <li> <b>Repository Id</b> IDL:itransport/ATS_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct ATS_Status {
  ...
};
 * </pre>
 */
public final class ATS_StatusHolder implements org.omg.CORBA.portable.Streamable {
public itransport.ATS_Status value;

public ATS_StatusHolder () {
}

public ATS_StatusHolder (final itransport.ATS_Status _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.ATS_StatusHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.ATS_StatusHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.ATS_StatusHelper.type();
}
}
