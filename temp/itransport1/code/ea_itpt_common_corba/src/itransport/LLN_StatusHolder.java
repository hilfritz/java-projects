package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::LLN_Status
 * <li> <b>Repository Id</b> IDL:itransport/LLN_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct LLN_Status {
  ...
};
 * </pre>
 */
public final class LLN_StatusHolder implements org.omg.CORBA.portable.Streamable {
public itransport.LLN_Status value;

public LLN_StatusHolder () {
}

public LLN_StatusHolder (final itransport.LLN_Status _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.LLN_StatusHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.LLN_StatusHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.LLN_StatusHelper.type();
}
}
