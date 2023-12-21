package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "oi_ea_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::LOSDataSeq
 * <li> <b>Repository Id</b> IDL:itransport/LOSDataSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.LOSData&gt LOSDataSeq;
 * </pre>
 */
public final class LOSDataSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.LOSData[] value;

public LOSDataSeqHolder () {
}

public LOSDataSeqHolder (final itransport.LOSData[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.LOSDataSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.LOSDataSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.LOSDataSeqHelper.type();
}
}
