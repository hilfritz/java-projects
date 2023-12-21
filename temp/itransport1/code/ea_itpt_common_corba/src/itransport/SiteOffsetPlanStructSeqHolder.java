package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SiteOffsetPlanStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/SiteOffsetPlanStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.SiteOffsetPlanStruct&gt SiteOffsetPlanStructSeq;
 * </pre>
 */
public final class SiteOffsetPlanStructSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.SiteOffsetPlanStruct[] value;

public SiteOffsetPlanStructSeqHolder () {
}

public SiteOffsetPlanStructSeqHolder (final itransport.SiteOffsetPlanStruct[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.SiteOffsetPlanStructSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.SiteOffsetPlanStructSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.SiteOffsetPlanStructSeqHelper.type();
}
}
