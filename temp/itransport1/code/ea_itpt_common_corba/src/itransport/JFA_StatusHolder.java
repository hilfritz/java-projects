package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::JFA_Status
 * <li> <b>Repository Id</b> IDL:itransport/JFA_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct JFA_Status {
  ...
};
 * </pre>
 */
public final class JFA_StatusHolder implements org.omg.CORBA.portable.Streamable {
public itransport.JFA_Status value;

public JFA_StatusHolder () {
}

public JFA_StatusHolder (final itransport.JFA_Status _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.JFA_StatusHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.JFA_StatusHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.JFA_StatusHelper.type();
}
}
