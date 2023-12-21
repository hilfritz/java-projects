package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "oi_ea_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::PartnerDataSeq
 * <li> <b>Repository Id</b> IDL:itransport/PartnerDataSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.PartnerData&gt PartnerDataSeq;
 * </pre>
 */
public final class PartnerDataSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.PartnerData[] value;

public PartnerDataSeqHolder () {
}

public PartnerDataSeqHolder (final itransport.PartnerData[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.PartnerDataSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.PartnerDataSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.PartnerDataSeqHelper.type();
}
}
