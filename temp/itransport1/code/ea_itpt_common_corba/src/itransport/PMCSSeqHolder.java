package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas2_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::PMCSSeq
 * <li> <b>Repository Id</b> IDL:itransport/PMCSSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.PMCS&gt PMCSSeq;
 * </pre>
 */
public final class PMCSSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.PMCS[] value;

public PMCSSeqHolder () {
}

public PMCSSeqHolder (final itransport.PMCS[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.PMCSSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.PMCSSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.PMCSSeqHelper.type();
}
}
