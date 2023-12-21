package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::LinkSAVSeq
 * <li> <b>Repository Id</b> IDL:itransport/LinkSAVSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.LinkSAVStruct&gt LinkSAVSeq;
 * </pre>
 */
public final class LinkSAVSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.LinkSAVStruct[] value;

public LinkSAVSeqHolder () {
}

public LinkSAVSeqHolder (final itransport.LinkSAVStruct[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.LinkSAVSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.LinkSAVSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.LinkSAVSeqHelper.type();
}
}
