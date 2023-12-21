package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::LPA_Status
 * <li> <b>Repository Id</b> IDL:itransport/LPA_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct LPA_Status {
  ...
};
 * </pre>
 */
public final class LPA_StatusHolder implements org.omg.CORBA.portable.Streamable {
public itransport.LPA_Status value;

public LPA_StatusHolder () {
}

public LPA_StatusHolder (final itransport.LPA_Status _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.LPA_StatusHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.LPA_StatusHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.LPA_StatusHelper.type();
}
}
