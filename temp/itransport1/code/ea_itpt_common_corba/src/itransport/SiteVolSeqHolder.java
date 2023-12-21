package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SiteVolSeq
 * <li> <b>Repository Id</b> IDL:itransport/SiteVolSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.SiteVolStruct&gt SiteVolSeq;
 * </pre>
 */
public final class SiteVolSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.SiteVolStruct[] value;

public SiteVolSeqHolder () {
}

public SiteVolSeqHolder (final itransport.SiteVolStruct[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.SiteVolSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.SiteVolSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.SiteVolSeqHelper.type();
}
}
