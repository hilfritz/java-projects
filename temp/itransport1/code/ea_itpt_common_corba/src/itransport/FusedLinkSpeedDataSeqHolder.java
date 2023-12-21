package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "oi_ea_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::FusedLinkSpeedDataSeq
 * <li> <b>Repository Id</b> IDL:itransport/FusedLinkSpeedDataSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.FusedLinkSpeedData&gt FusedLinkSpeedDataSeq;
 * </pre>
 */
public final class FusedLinkSpeedDataSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.FusedLinkSpeedData[] value;

public FusedLinkSpeedDataSeqHolder () {
}

public FusedLinkSpeedDataSeqHolder (final itransport.FusedLinkSpeedData[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.FusedLinkSpeedDataSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.FusedLinkSpeedDataSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.FusedLinkSpeedDataSeqHelper.type();
}
}
