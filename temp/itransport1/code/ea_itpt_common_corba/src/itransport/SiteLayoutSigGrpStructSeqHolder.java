package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SiteLayoutSigGrpStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/SiteLayoutSigGrpStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.SiteLayoutSigGrpStruct&gt SiteLayoutSigGrpStructSeq;
 * </pre>
 */
public final class SiteLayoutSigGrpStructSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.SiteLayoutSigGrpStruct[] value;

public SiteLayoutSigGrpStructSeqHolder () {
}

public SiteLayoutSigGrpStructSeqHolder (final itransport.SiteLayoutSigGrpStruct[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.SiteLayoutSigGrpStructSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.SiteLayoutSigGrpStructSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.SiteLayoutSigGrpStructSeqHelper.type();
}
}
