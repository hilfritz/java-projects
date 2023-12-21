package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SiteLayoutDetectorStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/SiteLayoutDetectorStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.SiteLayoutDetectorStruct&gt SiteLayoutDetectorStructSeq;
 * </pre>
 */
public final class SiteLayoutDetectorStructSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.SiteLayoutDetectorStruct[] value;

public SiteLayoutDetectorStructSeqHolder () {
}

public SiteLayoutDetectorStructSeqHolder (final itransport.SiteLayoutDetectorStruct[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.SiteLayoutDetectorStructSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.SiteLayoutDetectorStructSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.SiteLayoutDetectorStructSeqHelper.type();
}
}
