package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::VIS_Status
 * <li> <b>Repository Id</b> IDL:itransport/VIS_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct VIS_Status {
  ...
};
 * </pre>
 */
public final class VIS_StatusHolder implements org.omg.CORBA.portable.Streamable {
public itransport.VIS_Status value;

public VIS_StatusHolder () {
}

public VIS_StatusHolder (final itransport.VIS_Status _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.VIS_StatusHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.VIS_StatusHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.VIS_StatusHelper.type();
}
}
