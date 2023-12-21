package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::STA_Status
 * <li> <b>Repository Id</b> IDL:itransport/STA_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct STA_Status {
  ...
};
 * </pre>
 */
public final class STA_StatusHolder implements org.omg.CORBA.portable.Streamable {
public itransport.STA_Status value;

public STA_StatusHolder () {
}

public STA_StatusHolder (final itransport.STA_Status _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.STA_StatusHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.STA_StatusHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.STA_StatusHelper.type();
}
}
