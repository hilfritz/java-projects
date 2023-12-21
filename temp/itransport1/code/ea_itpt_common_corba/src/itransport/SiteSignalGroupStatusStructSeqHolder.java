package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SiteSignalGroupStatusStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/SiteSignalGroupStatusStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.SiteSignalGroupStatusStruct&gt SiteSignalGroupStatusStructSeq;
 * </pre>
 */
public final class SiteSignalGroupStatusStructSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.SiteSignalGroupStatusStruct[] value;

public SiteSignalGroupStatusStructSeqHolder () {
}

public SiteSignalGroupStatusStructSeqHolder (final itransport.SiteSignalGroupStatusStruct[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.SiteSignalGroupStatusStructSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.SiteSignalGroupStatusStructSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.SiteSignalGroupStatusStructSeqHelper.type();
}
}
