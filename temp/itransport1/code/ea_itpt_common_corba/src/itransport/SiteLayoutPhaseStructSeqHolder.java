package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SiteLayoutPhaseStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/SiteLayoutPhaseStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.SiteLayoutPhaseStruct&gt SiteLayoutPhaseStructSeq;
 * </pre>
 */
public final class SiteLayoutPhaseStructSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.SiteLayoutPhaseStruct[] value;

public SiteLayoutPhaseStructSeqHolder () {
}

public SiteLayoutPhaseStructSeqHolder (final itransport.SiteLayoutPhaseStruct[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.SiteLayoutPhaseStructSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.SiteLayoutPhaseStructSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.SiteLayoutPhaseStructSeqHelper.type();
}
}
