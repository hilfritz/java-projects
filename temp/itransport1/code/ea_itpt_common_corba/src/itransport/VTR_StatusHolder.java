package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::VTR_Status
 * <li> <b>Repository Id</b> IDL:itransport/VTR_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct VTR_Status {
  ...
};
 * </pre>
 */
public final class VTR_StatusHolder implements org.omg.CORBA.portable.Streamable {
public itransport.VTR_Status value;

public VTR_StatusHolder () {
}

public VTR_StatusHolder (final itransport.VTR_Status _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.VTR_StatusHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.VTR_StatusHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.VTR_StatusHelper.type();
}
}
