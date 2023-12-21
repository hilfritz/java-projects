package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SOS_Status
 * <li> <b>Repository Id</b> IDL:itransport/SOS_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct SOS_Status {
  ...
};
 * </pre>
 */
public final class SOS_StatusHolder implements org.omg.CORBA.portable.Streamable {
public itransport.SOS_Status value;

public SOS_StatusHolder () {
}

public SOS_StatusHolder (final itransport.SOS_Status _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.SOS_StatusHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.SOS_StatusHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.SOS_StatusHelper.type();
}
}
