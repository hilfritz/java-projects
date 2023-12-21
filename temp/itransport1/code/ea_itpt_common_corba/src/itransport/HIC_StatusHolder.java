package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::HIC_Status
 * <li> <b>Repository Id</b> IDL:itransport/HIC_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct HIC_Status {
  ...
};
 * </pre>
 */
public final class HIC_StatusHolder implements org.omg.CORBA.portable.Streamable {
public itransport.HIC_Status value;

public HIC_StatusHolder () {
}

public HIC_StatusHolder (final itransport.HIC_Status _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.HIC_StatusHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.HIC_StatusHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.HIC_StatusHelper.type();
}
}
