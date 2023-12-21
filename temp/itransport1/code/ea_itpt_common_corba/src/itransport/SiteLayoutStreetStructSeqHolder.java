package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SiteLayoutStreetStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/SiteLayoutStreetStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.SiteLayoutStreetStruct&gt SiteLayoutStreetStructSeq;
 * </pre>
 */
public final class SiteLayoutStreetStructSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.SiteLayoutStreetStruct[] value;

public SiteLayoutStreetStructSeqHolder () {
}

public SiteLayoutStreetStructSeqHolder (final itransport.SiteLayoutStreetStruct[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.SiteLayoutStreetStructSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.SiteLayoutStreetStructSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.SiteLayoutStreetStructSeqHelper.type();
}
}
