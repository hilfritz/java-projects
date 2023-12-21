package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::HVB_Status
 * <li> <b>Repository Id</b> IDL:itransport/HVB_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct HVB_Status {
  ...
};
 * </pre>
 */
public final class HVB_StatusHolder implements org.omg.CORBA.portable.Streamable {
public itransport.HVB_Status value;

public HVB_StatusHolder () {
}

public HVB_StatusHolder (final itransport.HVB_Status _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.HVB_StatusHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.HVB_StatusHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.HVB_StatusHelper.type();
}
}
