package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SiteLayoutArmStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/SiteLayoutArmStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.SiteLayoutArmStruct&gt SiteLayoutArmStructSeq;
 * </pre>
 */
public final class SiteLayoutArmStructSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.SiteLayoutArmStruct[] value;

public SiteLayoutArmStructSeqHolder () {
}

public SiteLayoutArmStructSeqHolder (final itransport.SiteLayoutArmStruct[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.SiteLayoutArmStructSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.SiteLayoutArmStructSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.SiteLayoutArmStructSeqHelper.type();
}
}
