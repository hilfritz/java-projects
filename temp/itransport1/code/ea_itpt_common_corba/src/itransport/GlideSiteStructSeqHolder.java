package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::GlideSiteStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/GlideSiteStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.GlideSiteStruct&gt GlideSiteStructSeq;
 * </pre>
 */
public final class GlideSiteStructSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.GlideSiteStruct[] value;

public GlideSiteStructSeqHolder () {
}

public GlideSiteStructSeqHolder (final itransport.GlideSiteStruct[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.GlideSiteStructSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.GlideSiteStructSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.GlideSiteStructSeqHelper.type();
}
}
