package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::HVO_Status
 * <li> <b>Repository Id</b> IDL:itransport/HVO_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct HVO_Status {
  ...
};
 * </pre>
 */
public final class HVO_StatusHolder implements org.omg.CORBA.portable.Streamable {
public itransport.HVO_Status value;

public HVO_StatusHolder () {
}

public HVO_StatusHolder (final itransport.HVO_Status _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.HVO_StatusHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.HVO_StatusHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.HVO_StatusHelper.type();
}
}
