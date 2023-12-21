package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::HIP_Status
 * <li> <b>Repository Id</b> IDL:itransport/HIP_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct HIP_Status {
  ...
};
 * </pre>
 */
public final class HIP_StatusHolder implements org.omg.CORBA.portable.Streamable {
public itransport.HIP_Status value;

public HIP_StatusHolder () {
}

public HIP_StatusHolder (final itransport.HIP_Status _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.HIP_StatusHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.HIP_StatusHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.HIP_StatusHelper.type();
}
}
