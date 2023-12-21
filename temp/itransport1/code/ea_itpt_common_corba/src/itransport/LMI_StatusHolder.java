package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::LMI_Status
 * <li> <b>Repository Id</b> IDL:itransport/LMI_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct LMI_Status {
  ...
};
 * </pre>
 */
public final class LMI_StatusHolder implements org.omg.CORBA.portable.Streamable {
public itransport.LMI_Status value;

public LMI_StatusHolder () {
}

public LMI_StatusHolder (final itransport.LMI_Status _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.LMI_StatusHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.LMI_StatusHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.LMI_StatusHelper.type();
}
}
