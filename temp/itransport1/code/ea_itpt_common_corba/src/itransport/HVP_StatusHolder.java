package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::HVP_Status
 * <li> <b>Repository Id</b> IDL:itransport/HVP_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct HVP_Status {
  ...
};
 * </pre>
 */
public final class HVP_StatusHolder implements org.omg.CORBA.portable.Streamable {
public itransport.HVP_Status value;

public HVP_StatusHolder () {
}

public HVP_StatusHolder (final itransport.HVP_Status _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.HVP_StatusHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.HVP_StatusHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.HVP_StatusHelper.type();
}
}
