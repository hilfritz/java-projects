package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SiteAlarmStatusStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/SiteAlarmStatusStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.SiteAlarmStatusStruct&gt SiteAlarmStatusStructSeq;
 * </pre>
 */
public final class SiteAlarmStatusStructSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.SiteAlarmStatusStruct[] value;

public SiteAlarmStatusStructSeqHolder () {
}

public SiteAlarmStatusStructSeqHolder (final itransport.SiteAlarmStatusStruct[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.SiteAlarmStatusStructSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.SiteAlarmStatusStructSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.SiteAlarmStatusStructSeqHelper.type();
}
}
