package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::PFA_Status
 * <li> <b>Repository Id</b> IDL:itransport/PFA_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct PFA_Status {
  ...
};
 * </pre>
 */
public final class PFA_StatusHolder implements org.omg.CORBA.portable.Streamable {
public itransport.PFA_Status value;

public PFA_StatusHolder () {
}

public PFA_StatusHolder (final itransport.PFA_Status _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.PFA_StatusHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.PFA_StatusHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.PFA_StatusHelper.type();
}
}
