package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::VideoMonitorInfoStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/VideoMonitorInfoStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.VideoMonitorInfoStruct&gt VideoMonitorInfoStructSeq;
 * </pre>
 */
public final class VideoMonitorInfoStructSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.VideoMonitorInfoStruct[] value;

public VideoMonitorInfoStructSeqHolder () {
}

public VideoMonitorInfoStructSeqHolder (final itransport.VideoMonitorInfoStruct[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.VideoMonitorInfoStructSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.VideoMonitorInfoStructSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.VideoMonitorInfoStructSeqHelper.type();
}
}
