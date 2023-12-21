package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "oi_ea_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::octetSeq
 * <li> <b>Repository Id</b> IDL:itransport/octetSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltoctet&gt octetSeq;
 * </pre>
 */
public final class octetSeqHolder implements org.omg.CORBA.portable.Streamable {
public byte[] value;

public octetSeqHolder () {
}

public octetSeqHolder (final byte[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.octetSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.octetSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.octetSeqHelper.type();
}
}
