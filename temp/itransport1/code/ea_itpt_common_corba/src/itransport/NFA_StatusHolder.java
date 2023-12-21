package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::NFA_Status
 * <li> <b>Repository Id</b> IDL:itransport/NFA_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct NFA_Status {
  ...
};
 * </pre>
 */
public final class NFA_StatusHolder implements org.omg.CORBA.portable.Streamable {
public itransport.NFA_Status value;

public NFA_StatusHolder () {
}

public NFA_StatusHolder (final itransport.NFA_Status _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.NFA_StatusHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.NFA_StatusHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.NFA_StatusHelper.type();
}
}
