package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::UVR_Status
 * <li> <b>Repository Id</b> IDL:itransport/UVR_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct UVR_Status {
  ...
};
 * </pre>
 */
public final class UVR_StatusHolder implements org.omg.CORBA.portable.Streamable {
public itransport.UVR_Status value;

public UVR_StatusHolder () {
}

public UVR_StatusHolder (final itransport.UVR_Status _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.UVR_StatusHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.UVR_StatusHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.UVR_StatusHelper.type();
}
}
