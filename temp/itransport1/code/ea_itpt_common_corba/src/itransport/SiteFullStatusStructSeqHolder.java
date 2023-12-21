package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SiteFullStatusStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/SiteFullStatusStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.SiteFullStatusStruct&gt SiteFullStatusStructSeq;
 * </pre>
 */
public final class SiteFullStatusStructSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.SiteFullStatusStruct[] value;

public SiteFullStatusStructSeqHolder () {
}

public SiteFullStatusStructSeqHolder (final itransport.SiteFullStatusStruct[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.SiteFullStatusStructSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.SiteFullStatusStructSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.SiteFullStatusStructSeqHelper.type();
}
}
