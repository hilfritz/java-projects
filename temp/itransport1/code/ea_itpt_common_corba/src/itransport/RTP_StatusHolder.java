package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::RTP_Status
 * <li> <b>Repository Id</b> IDL:itransport/RTP_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct RTP_Status {
  ...
};
 * </pre>
 */
public final class RTP_StatusHolder implements org.omg.CORBA.portable.Streamable {
public itransport.RTP_Status value;

public RTP_StatusHolder () {
}

public RTP_StatusHolder (final itransport.RTP_Status _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.RTP_StatusHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.RTP_StatusHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.RTP_StatusHelper.type();
}
}
