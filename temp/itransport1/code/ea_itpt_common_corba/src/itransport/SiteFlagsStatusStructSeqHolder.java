package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SiteFlagsStatusStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/SiteFlagsStatusStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.SiteFlagsStatusStruct&gt SiteFlagsStatusStructSeq;
 * </pre>
 */
public final class SiteFlagsStatusStructSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.SiteFlagsStatusStruct[] value;

public SiteFlagsStatusStructSeqHolder () {
}

public SiteFlagsStatusStructSeqHolder (final itransport.SiteFlagsStatusStruct[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.SiteFlagsStatusStructSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.SiteFlagsStatusStructSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.SiteFlagsStatusStructSeqHelper.type();
}
}
