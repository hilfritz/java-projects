package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SiteSummaryStatusStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/SiteSummaryStatusStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.SiteSummaryStatusStruct&gt SiteSummaryStatusStructSeq;
 * </pre>
 */
public final class SiteSummaryStatusStructSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.SiteSummaryStatusStruct[] value;

public SiteSummaryStatusStructSeqHolder () {
}

public SiteSummaryStatusStructSeqHolder (final itransport.SiteSummaryStatusStruct[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.SiteSummaryStatusStructSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.SiteSummaryStatusStructSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.SiteSummaryStatusStructSeqHelper.type();
}
}
