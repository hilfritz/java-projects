package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::UPS_Status
 * <li> <b>Repository Id</b> IDL:itransport/UPS_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct UPS_Status {
  ...
};
 * </pre>
 */
public final class UPS_StatusHolder implements org.omg.CORBA.portable.Streamable {
public itransport.UPS_Status value;

public UPS_StatusHolder () {
}

public UPS_StatusHolder (final itransport.UPS_Status _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.UPS_StatusHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.UPS_StatusHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.UPS_StatusHelper.type();
}
}
