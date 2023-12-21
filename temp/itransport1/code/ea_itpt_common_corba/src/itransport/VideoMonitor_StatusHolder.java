package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::VideoMonitor_Status
 * <li> <b>Repository Id</b> IDL:itransport/VideoMonitor_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct VideoMonitor_Status {
  ...
};
 * </pre>
 */
public final class VideoMonitor_StatusHolder implements org.omg.CORBA.portable.Streamable {
public itransport.VideoMonitor_Status value;

public VideoMonitor_StatusHolder () {
}

public VideoMonitor_StatusHolder (final itransport.VideoMonitor_Status _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.VideoMonitor_StatusHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.VideoMonitor_StatusHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.VideoMonitor_StatusHelper.type();
}
}
