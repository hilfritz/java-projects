package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "oi_ea_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SitePhaseStatusStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/SitePhaseStatusStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.SitePhaseStatusStruct&gt SitePhaseStatusStructSeq;
 * </pre>
 */
public final class SitePhaseStatusStructSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.SitePhaseStatusStruct[] value;

public SitePhaseStatusStructSeqHolder () {
}

public SitePhaseStatusStructSeqHolder (final itransport.SitePhaseStatusStruct[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.SitePhaseStatusStructSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.SitePhaseStatusStructSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.SitePhaseStatusStructSeqHelper.type();
}
}
