package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "oi_ea_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::longSeq
 * <li> <b>Repository Id</b> IDL:itransport/longSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltlong&gt longSeq;
 * </pre>
 */
public final class longSeqHolder implements org.omg.CORBA.portable.Streamable {
public int[] value;

public longSeqHolder () {
}

public longSeqHolder (final int[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.longSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.longSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.longSeqHelper.type();
}
}
